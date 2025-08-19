package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;

@SettingsKey("exposed_audio_comment_interactive_list")
/* renamed from: X.0173, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0173 {

    @Group(isDefault = true, value = "默认外漏可交互白名单场景")
    public static final String[] LIZ;
    public static final String[] LIZIZ;

    static {
        Object objCreateFailure;
        String[] strArr = {"cmt_inflow_tagfeed"};
        LIZ = strArr;
        try {
            objCreateFailure = (String[]) SettingsManager.getInstance().getValueSafely("exposed_audio_comment_interactive_list", String[].class, strArr);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com4.ex.ExposedAuidoCommentInteractiveSettings", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String[] strArr2 = (String[]) objCreateFailure;
        if (strArr2 == null) {
            strArr2 = LIZ;
        }
        LIZIZ = strArr2;
    }
}
