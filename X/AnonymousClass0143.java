package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("search_ai_markdown_typing_opt")
/* renamed from: X.0143, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0143 {

    @Group(isDefault = true, value = "默认配置")
    public static final C0LS0 LIZ;
    public static final C0LS0 LIZIZ;

    static {
        C0LS0 c0ls0 = new C0LS0(false, 30, 10, 3, 1000, 12);
        LIZ = c0ls0;
        try {
            C0LS0 c0ls02 = (C0LS0) ABManager.getInstance().getValueSafely(true, "search_ai_markdown_typing_opt", 31744, C0LS0.class, c0ls0);
            if (c0ls02 != null) {
                c0ls0 = c0ls02;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.ab.AiMarkdownTypingOpt", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            c0ls0 = LIZ;
        }
        LIZIZ = c0ls0;
    }
}
