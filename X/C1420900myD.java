package X;

import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0myD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public /* synthetic */ class C1420900myD {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LiveEffectScene.values().length];
        try {
            iArr[LiveEffectScene.Live.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.st.ui.stickerdialogv2.LiveStickerDialogListAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
