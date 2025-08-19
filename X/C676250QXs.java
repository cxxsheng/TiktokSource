package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.network.HashtagNetworkState;

/* renamed from: X.0QXs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public /* synthetic */ class C676250QXs {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[HashtagNetworkState.values().length];
        try {
            iArr[HashtagNetworkState.Loading.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.int9.bu.st.hashtagv2.edi.HashtagStickerEditSceneV2$initObserver$12$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[HashtagNetworkState.Error.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.ga.ed.v2.st.int9.bu.st.hashtagv2.edi.HashtagStickerEditSceneV2$initObserver$12$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[HashtagNetworkState.Empty.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.ga.ed.v2.st.int9.bu.st.hashtagv2.edi.HashtagStickerEditSceneV2$initObserver$12$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[HashtagNetworkState.InitEmpty.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.ga.ed.v2.st.int9.bu.st.hashtagv2.edi.HashtagStickerEditSceneV2$initObserver$12$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
