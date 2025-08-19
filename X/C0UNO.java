package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.pad_impl.channel.child.config.GridVajraInteractType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.SectionInteractType;

/* renamed from: X.0UNO, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UNO {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[GridVajraInteractType.values().length];
        try {
            iArr[GridVajraInteractType.HORIZONTAL_SCROLL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.com.sec4.gen6.vajra.PadChannelVajraSection$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GridVajraInteractType.NESTED_GRID.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pad.cha1.com.sec4.gen6.vajra.PadChannelVajraSection$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[SectionInteractType.values().length];
        try {
            iArr2[SectionInteractType.PAD_CHANNEL_HEAD_SLIDE_HORIZONTAL.ordinal()] = 1;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pad.cha1.com.sec4.gen6.vajra.PadChannelVajraSection$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[SectionInteractType.PAD_CHANNEL_HEAD_STABLE_NUM.ordinal()] = 2;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.pad.cha1.com.sec4.gen6.vajra.PadChannelVajraSection$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
