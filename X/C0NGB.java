package X;

import O.O;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.commerce.sdk.mall.util.MallPopupPageStraightOutHandler;
import com.ss.android.ugc.aweme.interfaces.IBootInfo;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NGB, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NGB {
    public static Map LIZJ() {
        String str;
        int bootType;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IBootInfo value = MallPopupPageStraightOutHandler.LJJI.getValue();
        if (value != null && (bootType = value.getBootType()) != 0) {
            if (bootType != 1 && bootType != 5) {
                str = "2";
            } else {
                str = ProfileManager.VERSION;
            }
        } else {
            str = "unknown";
        }
        linkedHashMap.put("native_mall_launch_type", str);
        linkedHashMap.put("native_mall_launch_time", MallPopupPageStraightOutHandler.LJJIFFI.getValue());
        return linkedHashMap;
    }

    public static MallPopupPageStraightOutHandler LIZ(Fragment fragment) {
        Intent intent;
        Bundle extras;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FragmentActivity activity = fragment.getActivity();
        if (activity != null && (intent = activity.getIntent()) != null && (extras = intent.getExtras()) != null) {
            String string = extras.getString("schema");
            if (string == null) {
                string = "";
            }
            MallPopupPageStraightOutHandler mallPopupPageStraightOutHandlerLIZIZ = LIZIZ(fragment.getContext(), string);
            if (mallPopupPageStraightOutHandlerLIZIZ != null) {
                mallPopupPageStraightOutHandlerLIZIZ.LJII = PageFinder.via(fragment);
            }
            return mallPopupPageStraightOutHandlerLIZIZ;
        }
        return null;
    }

    public static MallPopupPageStraightOutHandler LIZIZ(Context context, String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        ALog.i("[BigTotoro]", O.C("create schema ==> ", schema));
        try {
            Uri uri = Uri.parse(schema);
            Intrinsics.checkNotNull(uri);
            return new MallPopupPageStraightOutHandler(context, C626502Ps.LJI(uri));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.uti.mal43", "cfsc", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
