package X;

import com.bytedance.android.xr.business.chat.controller.XrEmojiController;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xDP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1814720xDP {
    @JvmStatic
    public static XrEmojiController LIZ() {
        if (XrEmojiController.LJIIIZ == null) {
            synchronized (XrEmojiController.class) {
                if (XrEmojiController.LJIIIZ == null) {
                    XrEmojiController.LJIIIZ = new XrEmojiController();
                }
            }
        }
        XrEmojiController xrEmojiController = XrEmojiController.LJIIIZ;
        Intrinsics.checkNotNull(xrEmojiController);
        return xrEmojiController;
    }
}
