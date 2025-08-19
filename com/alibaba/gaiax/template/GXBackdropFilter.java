package com.alibaba.gaiax.template;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes46.dex */
public abstract class GXBackdropFilter {
    public static final Companion Companion = new Companion();

    public static final class Blur extends GXBackdropFilter {
        public static final Blur INSTANCE = new Blur();
    }

    public static final class None extends GXBackdropFilter {
        public static final None INSTANCE = new None();
    }

    public static final class Companion {
        public final GXBackdropFilter create(String backdropFilter) {
            Intrinsics.checkNotNullParameter(backdropFilter, "backdropFilter");
            if (Intrinsics.areEqual(backdropFilter, "none")) {
                return None.INSTANCE;
            }
            if (!StringsKt__StringsKt.contains$default((CharSequence) backdropFilter, (CharSequence) "blur", false, 2, (Object) null)) {
                return null;
            }
            return Blur.INSTANCE;
        }
    }
}
