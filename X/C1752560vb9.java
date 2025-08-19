package X;

import com.ss.android.ugc.aweme.emoji.experiment.LoadEmojiMonitorSetting;
import java.util.Random;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vb9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1752560vb9 {
    public static final Random LIZ = new Random();

    public static C1752580vbB LIZ(C1752590vbC params) {
        Intrinsics.checkNotNullParameter(params, "params");
        params.LJFF = System.currentTimeMillis();
        return new C1752580vbB(params);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static boolean LIZIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Lazy lazy = LoadEmojiMonitorSetting.LIZIZ;
        if (!((C1752570vbA) lazy.getValue()).LIZIZ()) {
            return false;
        }
        switch (scene.hashCode()) {
            case -1856077862:
                if (!scene.equals("card_preload")) {
                }
                if (LIZ.nextFloat() > ((C1752570vbA) lazy.getValue()).LIZ()) {
                }
                break;
            case -982898751:
                if (!scene.equals("emoji_search") || LIZ.nextFloat() > ((C1752570vbA) lazy.getValue()).LJ()) {
                }
                break;
            case 3046160:
                if (scene.equals("card")) {
                    if (LIZ.nextFloat() > ((C1752570vbA) lazy.getValue()).LIZ()) {
                    }
                }
                break;
            case 1766531275:
                if (!scene.equals("emoji_panel") || LIZ.nextFloat() > ((C1752570vbA) lazy.getValue()).LIZJ()) {
                }
                break;
            case 1768499633:
                if (!scene.equals("emoji_reply") || LIZ.nextFloat() > ((C1752570vbA) lazy.getValue()).LIZLLL()) {
                }
                break;
        }
        return false;
    }
}
