package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3;

/* renamed from: X.1AAW, reason: invalid class name */
/* loaded from: classes42.dex */
public /* synthetic */ class C1AAW {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BaseTextStickerInputLayoutV3.TabState.values().length];
        try {
            iArr[BaseTextStickerInputLayoutV3.TabState.STYLE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.tex.TextStickerInputLayoutV3$MentionHash$initView$8$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BaseTextStickerInputLayoutV3.TabState.MENTION_SUG.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.st.tex.TextStickerInputLayoutV3$MentionHash$initView$8$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BaseTextStickerInputLayoutV3.TabState.HASH_SUG.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.st.tex.TextStickerInputLayoutV3$MentionHash$initView$8$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BaseTextStickerInputLayoutV3.TabState.NEW_STYLE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.st.tex.TextStickerInputLayoutV3$MentionHash$initView$8$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BaseTextStickerInputLayoutV3.TabState.FONT.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.st.tex.TextStickerInputLayoutV3$MentionHash$initView$8$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BaseTextStickerInputLayoutV3.TabState.TEMPLATE.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.st.tex.TextStickerInputLayoutV3$MentionHash$initView$8$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
