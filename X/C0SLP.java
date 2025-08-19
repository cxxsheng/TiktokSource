package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DiffType;

/* renamed from: X.0SLP, reason: invalid class name */
/* loaded from: classes10.dex */
public /* synthetic */ class C0SLP {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;
    public static final /* synthetic */ int[] LIZJ;
    public static final /* synthetic */ int[] LIZLLL;

    static {
        int[] iArr = new int[ADVEditorLegacyApi.QuitFrom.values().length];
        try {
            iArr[ADVEditorLegacyApi.QuitFrom.SAVE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.adv.v2.logiccomponent.ADVEditorLegacyLogicComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ADVEditorLegacyApi.QuitFrom.CANCEL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.adv.v2.logiccomponent.ADVEditorLegacyLogicComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ADVEditorLegacyApi.QuitFrom.RESHOOT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.inf.adv.v2.logiccomponent.ADVEditorLegacyLogicComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[BaseStickerParams.Type.values().length];
        try {
            iArr2[BaseStickerParams.Type.INFO.ordinal()] = 1;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.t.inf.adv.v2.logiccomponent.ADVEditorLegacyLogicComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[BaseStickerParams.Type.AUTO_SUBTITLE.ordinal()] = 2;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.t.inf.adv.v2.logiccomponent.ADVEditorLegacyLogicComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[BaseStickerParams.Type.NATIVE_COMPILE.ordinal()] = 3;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.t.inf.adv.v2.logiccomponent.ADVEditorLegacyLogicComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[BaseStickerParams.Type.TEXT_TEMPLATE.ordinal()] = 4;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.t.inf.adv.v2.logiccomponent.ADVEditorLegacyLogicComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[BaseStickerParams.Type.IMAGE.ordinal()] = 5;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.t.inf.adv.v2.logiccomponent.ADVEditorLegacyLogicComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
        int[] iArr3 = new int[NLETrackType.values().length];
        try {
            iArr3[NLETrackType.STICKER.ordinal()] = 1;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.s.a.u.aw.t.inf.adv.v2.logiccomponent.ADVEditorLegacyLogicComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr3[NLETrackType.AUDIO.ordinal()] = 2;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.s.a.u.aw.t.inf.adv.v2.logiccomponent.ADVEditorLegacyLogicComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr3[NLETrackType.VIDEO.ordinal()] = 3;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.s.a.u.aw.t.inf.adv.v2.logiccomponent.ADVEditorLegacyLogicComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr3[NLETrackType.EFFECT.ordinal()] = 4;
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.s.a.u.aw.t.inf.adv.v2.logiccomponent.ADVEditorLegacyLogicComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZJ = iArr3;
        int[] iArr4 = new int[DiffType.values().length];
        try {
            iArr4[DiffType.DELETE.ordinal()] = 1;
        } catch (NoSuchFieldError e13) {
            CatcherTrace.reportThrowable(e13, "c.s.a.u.aw.t.inf.adv.v2.logiccomponent.ADVEditorLegacyLogicComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr4[DiffType.ADD.ordinal()] = 2;
        } catch (NoSuchFieldError e14) {
            CatcherTrace.reportThrowable(e14, "c.s.a.u.aw.t.inf.adv.v2.logiccomponent.ADVEditorLegacyLogicComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr4[DiffType.UPDATE.ordinal()] = 3;
        } catch (NoSuchFieldError e15) {
            CatcherTrace.reportThrowable(e15, "c.s.a.u.aw.t.inf.adv.v2.logiccomponent.ADVEditorLegacyLogicComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZLLL = iArr4;
    }
}
