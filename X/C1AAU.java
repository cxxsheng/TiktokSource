package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3;

/* renamed from: X.1AAU, reason: invalid class name */
/* loaded from: classes42.dex */
public /* synthetic */ class C1AAU {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BaseTextStickerInputLayoutV3.TabState.values().length];
        try {
            iArr[BaseTextStickerInputLayoutV3.TabState.TEMPLATE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.tex.TextStickerInputLayoutV3$TabTitle$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BaseTextStickerInputLayoutV3.TabState.STYLE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.st.tex.TextStickerInputLayoutV3$TabTitle$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
