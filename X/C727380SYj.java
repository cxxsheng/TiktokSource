package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;

/* renamed from: X.0SYj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public /* synthetic */ class C727380SYj {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[EditStickerAdaptApi.StickerEventType.values().length];
        try {
            iArr[EditStickerAdaptApi.StickerEventType.POSITION_CHANGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.adv.v2.tex34.ADVEditorStickerComponent$initEvent$7$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
