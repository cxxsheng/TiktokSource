package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.edit.nlehelper.timeline.bean.SlotBean;

/* renamed from: X.0eem, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public /* synthetic */ class C1101330eem {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SlotBean.Type.values().length];
        try {
            iArr[SlotBean.Type.AUDIO.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.nlehelper.ti.plu1.cli22.SlotView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SlotBean.Type.STICKER.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.edi.nlehelper.ti.plu1.cli22.SlotView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SlotBean.Type.FILTER.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sho.edi.nlehelper.ti.plu1.cli22.SlotView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SlotBean.Type.VIDEO.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.sho.edi.nlehelper.ti.plu1.cli22.SlotView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SlotBean.Type.IMAGE.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.sho.edi.nlehelper.ti.plu1.cli22.SlotView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SlotBean.Type.EFFECT.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.sho.edi.nlehelper.ti.plu1.cli22.SlotView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SlotBean.Type.IMAGE_TEMPLATE.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.sho.edi.nlehelper.ti.plu1.cli22.SlotView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
