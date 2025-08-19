package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerAbilityApi;

/* renamed from: X.0SYi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public /* synthetic */ class C727370SYi {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ADVEditorTextStickerAbilityApi.CopyStickerFrom.values().length];
        try {
            iArr[ADVEditorTextStickerAbilityApi.CopyStickerFrom.STICKER_BOX.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.VideoEditPageMobHelper$mobAdvTextStickerCopy$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ADVEditorTextStickerAbilityApi.CopyStickerFrom.BOTTOM_BTN.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.edi.VideoEditPageMobHelper$mobAdvTextStickerCopy$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
