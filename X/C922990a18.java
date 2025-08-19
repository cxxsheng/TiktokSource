package X;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Part;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0a18, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C922990a18 {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZIZ(int i) {
        return (int) ((i * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density) + 0.5f);
    }

    public static boolean LIZ(PreviewExtendArea previewExtendArea) {
        if (previewExtendArea == null) {
            return false;
        }
        if (!Intrinsics.areEqual(previewExtendArea.getUseJson(), Boolean.TRUE)) {
            return true;
        }
        try {
            JSONObject jSONObject = new JSONObject(previewExtendArea.getPassThroughJson());
            if (jSONObject.has("timestamp")) {
                if (jSONObject.optLong("timestamp") <= System.currentTimeMillis() / 1000) {
                    return false;
                }
            }
            return true;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ext4.ext16", "cansgoltaare", "org/json/JSONException", ProfileManager.VERSION);
            return false;
        }
    }

    @JvmStatic
    public static final int LIZJ(Context context, Part part) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(part, "part");
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.white);
        String fontColor = part.getFontColor();
        if (fontColor != null && fontColor.length() != 0) {
            try {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(part.getFontColor());
                return iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ext4.ext16", "gcon2col", "java/lang/Exception", ProfileManager.VERSION);
                return iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
            }
        }
        return iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
    }
}
