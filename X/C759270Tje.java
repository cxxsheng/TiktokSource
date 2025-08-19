package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.TitleModule;

/* renamed from: X.0Tje, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public /* synthetic */ class C759270Tje {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TitleModule.BeforeOnClickListener.ViewType.values().length];
        try {
            iArr[TitleModule.BeforeOnClickListener.ViewType.HASHTAG.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.exp6.IndependentCaptionModuleForVideo$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TitleModule.BeforeOnClickListener.ViewType.MENTION.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.exp6.IndependentCaptionModuleForVideo$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
