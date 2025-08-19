package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.entrance.SlideEntranceViewType;

/* renamed from: X.0UAn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public /* synthetic */ class C772140UAn {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SlideEntranceViewType.values().length];
        try {
            iArr[SlideEntranceViewType.POINT_VIEW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ef.sli9.re.bu.ent.InfiniSlideEntranceScene$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SlideEntranceViewType.IMAGE_TEMPLATE_ENTRANCE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.ef.sli9.re.bu.ent.InfiniSlideEntranceScene$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
