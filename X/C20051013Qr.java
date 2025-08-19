package X;

import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;

/* renamed from: X.13Qr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20051013Qr {
    public static final Boolean LIZ;
    public static final boolean LIZIZ;
    public static final Boolean LIZJ;
    public static final Boolean LIZLLL;
    public static final Long LJ;
    public static final Long LJFF;

    static {
        boolean z;
        Boolean boolIsExecPlayerCallbackTogether = PlayerSettingCenter.isExecPlayerCallbackTogether();
        LIZ = boolIsExecPlayerCallbackTogether;
        if (PlayerSettingCenter.isPostPlayerCallbackAtFront().booleanValue() && boolIsExecPlayerCallbackTogether.booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        LIZJ = PlayerSettingCenter.isPostPlayerCallbackAtFrontOnlyColdBoot();
        LIZLLL = PlayerSettingCenter.isExecPlayerCallbackTogetherOnlyColdBoot();
        LJ = PlayerSettingCenter.getLastVideoCallbackSleep();
        LJFF = PlayerSettingCenter.getCurVideoCallbackSleep();
    }
}
