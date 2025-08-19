package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.TextTemplateParams;
import com.ss.android.vesdk.VEEditor;

/* renamed from: X.0Sfu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public /* synthetic */ class C731470Sfu {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[TextTemplateParams.TextTemplateBizDataKey.values().length];
        try {
            iArr[TextTemplateParams.TextTemplateBizDataKey.TEXT_TEMPLATE_BIZ_KEY_HAS_READ_TEXT_AUDIO.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.st.del.InfiniASVEEditorDelegate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TextTemplateParams.TextTemplateBizDataKey.TEXT_TEMPLATE_BIZ_KEY_READ_TEXT_AUDIO_TRACK_UUID.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.st.del.InfiniASVEEditorDelegate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TextTemplateParams.TextTemplateBizDataKey.TEXT_TEMPLATE_BIZ_KEY_READ_TEXT_AUDIO_DURATION.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.inf.st.del.InfiniASVEEditorDelegate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TextTemplateParams.TextTemplateBizDataKey.TEXT_TEMPLATE_BIZ_KEY_TEMPLATE_TAB_ID.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.t.inf.st.del.InfiniASVEEditorDelegate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TextTemplateParams.TextTemplateBizDataKey.TEXT_TEMPLATE_BIZ_KEY_TEMPLATE_TTS_BIND_ID.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.t.inf.st.del.InfiniASVEEditorDelegate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TextTemplateParams.TextTemplateBizDataKey.TEXT_TEMPLATE_BIZ_KEY_TEMPLATE_SLOT_ID.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.t.inf.st.del.InfiniASVEEditorDelegate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TextTemplateParams.TextTemplateBizDataKey.TEXT_TEMPLATE_BIZ_KEY_NLE_TRACK_AUDIO_FILE_PATH.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.t.inf.st.del.InfiniASVEEditorDelegate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TextTemplateParams.TextTemplateBizDataKey.TEXT_TEMPLATE_BIZ_KEY_READ_TEXT_AUDIO_SPEAKER_ID.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.t.inf.st.del.InfiniASVEEditorDelegate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TextTemplateParams.TextTemplateBizDataKey.TEXT_TEMPLATE_BIZ_KEY_READ_TEXT_AUDIO_VOICE_EFFECT_ID.ordinal()] = 9;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.s.a.u.aw.t.inf.st.del.InfiniASVEEditorDelegate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[VEEditor.SEEK_MODE.values().length];
        try {
            iArr2[VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_OnGoing.ordinal()] = 1;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.s.a.u.aw.t.inf.st.del.InfiniASVEEditorDelegate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek.ordinal()] = 2;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.s.a.u.aw.t.inf.st.del.InfiniASVEEditorDelegate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LAST_UpdateInOut.ordinal()] = 3;
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.s.a.u.aw.t.inf.st.del.InfiniASVEEditorDelegate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
