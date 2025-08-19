package X;

import java.util.HashMap;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12vk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19955312vk extends C19939112t8 {
    public static final C19955312vk LJIIL = new C19955312vk();
    public static final HashMap<String, String> LJIILIIL = MapsKt__MapsKt.hashMapOf(new Pair("r_1", "play_duration"), new Pair("r_2", "skip_for_bias"), new Pair("r_3", "play_complete_for_bias"), new Pair("r_4", "finish_for_bias"), new Pair("r_5", "click_comment_for_bias"), new Pair("r_6", "comment_for_bias"), new Pair("r_7", "like_for_bias"), new Pair("r_8", "dislike_for_bias"), new Pair("r_9", "follow_for_bias"), new Pair("r_10", "share_for_bias"), new Pair("r_11", "head_for_bias"));

    public static HashMap LJIIIZ() {
        return LJIILIIL;
    }

    public C19955312vk() {
        super("f_bias", "bias_", 12, 10000, true);
    }

    public static float LJIIIIZZ(float f, float f2, String cloudScoreKey) {
        Intrinsics.checkNotNullParameter(cloudScoreKey, "cloudScoreKey");
        if (Intrinsics.areEqual(cloudScoreKey, "r_1")) {
            f *= 10;
            f2 /= 1000;
        }
        return f - f2;
    }
}
