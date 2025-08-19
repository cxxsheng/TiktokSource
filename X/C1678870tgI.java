package X;

import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.DirectCardClickEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0tgI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public /* synthetic */ class C1678870tgI {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DirectCardClickEvent.values().length];
        try {
            iArr[DirectCardClickEvent.ENTER_GAME.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.clo1.fee7.ins2.pre.DirectPlayCGCardPresenter$clickEventObserver$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DirectCardClickEvent.ENTER_GAME_BUTTON.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.gam3.se.clo1.fee7.ins2.pre.DirectPlayCGCardPresenter$clickEventObserver$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DirectCardClickEvent.DISLIKE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.gam3.se.clo1.fee7.ins2.pre.DirectPlayCGCardPresenter$clickEventObserver$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DirectCardClickEvent.UNSUBSCRIBE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.gam3.se.clo1.fee7.ins2.pre.DirectPlayCGCardPresenter$clickEventObserver$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
