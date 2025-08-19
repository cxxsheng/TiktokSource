package com.bytedance.android.ec.model.promotion;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ECUIPromotionBubble {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ECUIPromotionBubble) {
            return CheckNpe.checkEqual(((ECUIPromotionBubble) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECUIPromotionBubble:%s,%s,%s,%s", LIZ());
    }

    public final int getMaxShowTimes() {
        return this.LIZLLL;
    }

    public final String getName() {
        return this.LIZ;
    }

    public final int getPriority() {
        return this.LIZJ;
    }

    public final String getText() {
        return this.LIZIZ;
    }

    public ECUIPromotionBubble(String name, String text, int i, int i2) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = name;
        this.LIZIZ = text;
        this.LIZJ = i;
        this.LIZLLL = i2;
    }
}
