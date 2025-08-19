package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorState;

/* renamed from: X.0Tiq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public /* synthetic */ class C758770Tiq {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TitleEditorState.values().length];
        try {
            iArr[TitleEditorState.EXPAND.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.com7.tit3.TitleEditorComponent$refreshIsSmallEditorWhenExpand$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TitleEditorState.FLOAT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.ui.com.com7.tit3.TitleEditorComponent$refreshIsSmallEditorWhenExpand$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TitleEditorState.EXPAND_SMALL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sho.ui.com.com7.tit3.TitleEditorComponent$refreshIsSmallEditorWhenExpand$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TitleEditorState.FLOAT_SMALL.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.sho.ui.com.com7.tit3.TitleEditorComponent$refreshIsSmallEditorWhenExpand$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
