package X;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.im.utils.specialemoji.check.SpecialEmojiType;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vAk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1736190vAk {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, String str2, boolean z) {
        int i;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, "magic_text");
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        c1849320y7D.LJIL(i, "success");
        c1849320y7D.LJJIFFI("text", str);
        if (!z) {
            c1849320y7D.LJJIFFI("error_reason", str2);
        }
        C1866710yZG.LJFF("im_speicalemoji_res_resolve", c1849320y7D.builder());
    }

    public static void LIZJ(boolean z, SpecialEmojiType specialEmojiType, String str, String str2) {
        int i;
        Intrinsics.checkNotNullParameter(specialEmojiType, "specialEmojiType");
        if (specialEmojiType == SpecialEmojiType.SINGLE) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, "single_video");
            c1849320y7D.LJIL(z ? 1 : 0, "success");
            c1849320y7D.LJJIFFI("display_name", str);
            if (!z) {
                if (str2 != null && str2.length() != 0) {
                    i = 0;
                } else {
                    i = 1;
                }
                c1849320y7D.LJIL(1 ^ i, "res_exist");
            }
            C1866710yZG.LJFF("im_speicalemoji_res_resolve", c1849320y7D.builder());
        }
    }

    public static void LIZIZ(int i, int i2, String scene, String str, String str2, boolean z) {
        int i3;
        Intrinsics.checkNotNullParameter(scene, "scene");
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (z) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJIL(i3, "success");
        c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, scene);
        c1849320y7D.LJJIFFI("playerType", str);
        c1849320y7D.LJIL(i, "what");
        c1849320y7D.LJIL(i2, MiPushMessage.KEY_EXTRA);
        if (!z) {
            c1849320y7D.LJJIFFI("errorInfo", str2);
        }
        C1866710yZG.LJFF("im_speicalemoji_play", c1849320y7D.builder());
    }
}
