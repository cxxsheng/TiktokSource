package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.aweme.profile.util.ProfileSchemaKey;
import java.util.Iterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0abw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C945810abw {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZ(AbsFragment fragment) {
        BasePandaFragment basePandaFragment;
        C19290610Sf c19290610Sf;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (!(fragment instanceof BasePandaFragment) || (basePandaFragment = (BasePandaFragment) fragment) == null || (c19290610Sf = basePandaFragment.n) == null) {
            return null;
        }
        return c19290610Sf.LIZLLL(ProfileSchemaKey.LIVE_IM_LOG_PRAMS);
    }

    @JvmStatic
    public static final void LIZIZ(String sourceJson, JSONObject target) {
        Intrinsics.checkNotNullParameter(sourceJson, "sourceJson");
        Intrinsics.checkNotNullParameter(target, "target");
        try {
            LIZJ(new JSONObject(sourceJson), target);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.uti.liv259", "pual", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static final void LIZJ(JSONObject source, JSONObject target) throws JSONException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        if (source.length() > 0) {
            Iterator<String> itKeys = source.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = source.opt(next);
                if (next != null && next.length() != 0 && objOpt != null) {
                    try {
                        target.put(next, objOpt);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.uti.liv259", "safpu", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        }
    }
}
