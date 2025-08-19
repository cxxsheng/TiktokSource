package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.tag.TagPanelApi;

/* renamed from: X.0Sps, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public /* synthetic */ class C737650Sps {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TagPanelApi.TagStickerGestureEventType.values().length];
        try {
            iArr[TagPanelApi.TagStickerGestureEventType.MOVE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.tag.InfiniTagPanelComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TagPanelApi.TagStickerGestureEventType.REMOVE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.tag.InfiniTagPanelComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
