package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;

/* renamed from: X.0SZb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public /* synthetic */ class C727560SZb {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[EditStickerAdaptApi.StickerEventType.values().length];
        try {
            iArr[EditStickerAdaptApi.StickerEventType.POSITION_CHANGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.tex.InfiniEditTextPanelBottomAreaComponent$onCreate$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[EditStickerAdaptApi.StickerEventType.STICKER_REMOVE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.tex.InfiniEditTextPanelBottomAreaComponent$onCreate$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
