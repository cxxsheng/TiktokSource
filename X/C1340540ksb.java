package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.shortvideo.model.MvModel;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ksb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1340540ksb {
    public static final Map<String, String> LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "<this>");
        if (feedParam.logExtra == null) {
            feedParam.logExtra = new HashMap<>();
        }
        HashMap<String, String> logExtra = feedParam.logExtra;
        Intrinsics.checkNotNullExpressionValue(logExtra, "logExtra");
        return logExtra;
    }

    public static final String LIZLLL(MvModel mvModel) {
        boolean z;
        String extra = mvModel.getExtra();
        if (extra != null && extra.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            try {
                return new JSONObject(mvModel.getExtra()).optString("welfare_activity_id");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.too2.com.ut.ext14", "welacid", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public static final String LJ(NewFaceStickerBean newFaceStickerBean) {
        boolean z;
        String str = newFaceStickerBean.extra;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            try {
                return new JSONObject(newFaceStickerBean.extra).optString("welfare_activity_id");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.too2.com.ut.ext14", "welacid", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public static final int LIZJ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), i);
    }

    public static final void LIZIZ(int i, View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        }
    }
}
