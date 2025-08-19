package X;

import com.bytedance.android.live.liveinteract.plantform.dynamic.DynamicGetType;
import com.bytedance.android.live.liveinteract.plantform.dynamic.DynamicUpdateType;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.AnimUpdateType;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.LayerIndex;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.PlayModeUpdateType;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.StageUpdateType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Q25, reason: invalid class name */
/* loaded from: classes8.dex */
public /* synthetic */ class C0Q25 {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;
    public static final /* synthetic */ int[] LIZJ;
    public static final /* synthetic */ int[] LIZLLL;
    public static final /* synthetic */ int[] LJ;
    public static final /* synthetic */ int[] LJFF;

    static {
        int[] iArr = new int[DynamicUpdateType.values().length];
        try {
            iArr[DynamicUpdateType.LAYER_ELEMENT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.dyn.MultiLinkBizHybridCardController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.ANIM.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.liv1.pla4.dyn.MultiLinkBizHybridCardController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[DynamicGetType.values().length];
        try {
            iArr2[DynamicGetType.PLAYMODE.ordinal()] = 1;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.liv1.pla4.dyn.MultiLinkBizHybridCardController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
        int[] iArr3 = new int[LayerIndex.values().length];
        try {
            iArr3[LayerIndex.Background.ordinal()] = 1;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.l.liv1.pla4.dyn.MultiLinkBizHybridCardController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr3[LayerIndex.Seat.ordinal()] = 2;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.l.liv1.pla4.dyn.MultiLinkBizHybridCardController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr3[LayerIndex.Biz.ordinal()] = 3;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.a.l.liv1.pla4.dyn.MultiLinkBizHybridCardController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZJ = iArr3;
        int[] iArr4 = new int[StageUpdateType.values().length];
        try {
            iArr4[StageUpdateType.INSERT.ordinal()] = 1;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.a.l.liv1.pla4.dyn.MultiLinkBizHybridCardController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr4[StageUpdateType.UPDATE.ordinal()] = 2;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.b.a.l.liv1.pla4.dyn.MultiLinkBizHybridCardController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr4[StageUpdateType.REMOVE.ordinal()] = 3;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.b.a.l.liv1.pla4.dyn.MultiLinkBizHybridCardController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZLLL = iArr4;
        int[] iArr5 = new int[AnimUpdateType.values().length];
        try {
            iArr5[AnimUpdateType.START_WEBP_ANIM.ordinal()] = 1;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.b.a.l.liv1.pla4.dyn.MultiLinkBizHybridCardController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr5[AnimUpdateType.SEAT.ordinal()] = 2;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.b.a.l.liv1.pla4.dyn.MultiLinkBizHybridCardController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LJ = iArr5;
        int[] iArr6 = new int[PlayModeUpdateType.values().length];
        try {
            iArr6[PlayModeUpdateType.ADD_PLAYMODE.ordinal()] = 1;
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.b.a.l.liv1.pla4.dyn.MultiLinkBizHybridCardController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr6[PlayModeUpdateType.REMOVE_PLAYMODE.ordinal()] = 2;
        } catch (NoSuchFieldError e13) {
            CatcherTrace.reportThrowable(e13, "c.b.a.l.liv1.pla4.dyn.MultiLinkBizHybridCardController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LJFF = iArr6;
    }
}
