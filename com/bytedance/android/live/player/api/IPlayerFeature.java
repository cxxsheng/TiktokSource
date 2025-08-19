package com.bytedance.android.live.player.api;

import X.C0ZYH;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public abstract class IPlayerFeature<T> {
    public static final Companion LIZ = new Companion();

    public abstract int LIZ();

    public abstract String LIZIZ();

    public abstract T LIZJ();

    public static final class Companion {
        public static C0ZYH LIZ(String feature) {
            Intrinsics.checkNotNullParameter(feature, "feature");
            return new C0ZYH(feature, 0, Boolean.TRUE);
        }

        public static C0ZYH LIZIZ(String feature) {
            Intrinsics.checkNotNullParameter(feature, "feature");
            return new C0ZYH(feature, 1, Boolean.TRUE);
        }

        public final IPlayerFeature<Integer> featureIntValue(String feature, int i, int i2) {
            Intrinsics.checkNotNullParameter(feature, "feature");
            return new C0ZYH(feature, i, Integer.valueOf(i2));
        }
    }
}
