package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.card.CardLifeCycle;

/* renamed from: X.0Xlh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public /* synthetic */ class C862460Xlh {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CardLifeCycle.CARD_LIFE_STATE.values().length];
        try {
            iArr[CardLifeCycle.CARD_LIFE_STATE.CARD_ATTACH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.com7.he.ava.pre.AvatarMobEventPresenter$cardStateObserver$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CardLifeCycle.CARD_LIFE_STATE.CARD_DETACH.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.mix.com7.he.ava.pre.AvatarMobEventPresenter$cardStateObserver$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
