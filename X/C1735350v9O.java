package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.AutoEmojiFetchStatus;

/* renamed from: X.0v9O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public /* synthetic */ class C1735350v9O {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AutoEmojiFetchStatus.values().length];
        try {
            iArr[AutoEmojiFetchStatus.FETCH_LOADING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.searchemoji.DiscoverEmoticonFragment$dataListener$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AutoEmojiFetchStatus.FETCH_FAIL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.cha.fea.searchemoji.DiscoverEmoticonFragment$dataListener$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AutoEmojiFetchStatus.FETCH_SUCCESS.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.bu.cha.fea.searchemoji.DiscoverEmoticonFragment$dataListener$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
