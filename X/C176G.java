package X;

import com.bytedance.android.live.revlink.impl.constants.RandomMatchCheckSource;
import com.bytedance.android.live.revlink.impl.pk.randompkcheck.RandomPKCheckFragment;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.176G, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C176G {
    @JvmStatic
    public static RandomPKCheckFragment LIZ(RandomMatchCheckSource source, RandomMatchCheckSource randomMatchCheckSource, Boolean bool, String str) {
        Intrinsics.checkNotNullParameter(source, "source");
        RandomPKCheckFragment randomPKCheckFragment = new RandomPKCheckFragment();
        randomPKCheckFragment.source = source;
        if (randomMatchCheckSource != null) {
            source = randomMatchCheckSource;
        }
        randomPKCheckFragment.launchSource = source;
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        randomPKCheckFragment.fromJsb = bool;
        if (str == null) {
            str = "";
        }
        randomPKCheckFragment.jsbMatchInfo = str;
        return randomPKCheckFragment;
    }
}
