package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;

@SettingsKey("mini_diversion_enhance")
/* renamed from: X.017i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3239017i {

    @Group(isDefault = true)
    public static final AnonymousClass0205 LIZ = new AnonymousClass0205();

    public static AnonymousClass0205 LIZ() {
        Object objCreateFailure;
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            objCreateFailure = LIZ;
            AnonymousClass0205 anonymousClass0205 = (AnonymousClass0205) settingsManager.getValueSafely("mini_diversion_enhance", AnonymousClass0205.class, objCreateFailure);
            if (anonymousClass0205 != null) {
                objCreateFailure = anonymousClass0205;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.set1.MiniDefaultGuideUseLunaDialogSceneSettings", "g", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = LIZ;
        }
        return (AnonymousClass0205) objCreateFailure;
    }
}
