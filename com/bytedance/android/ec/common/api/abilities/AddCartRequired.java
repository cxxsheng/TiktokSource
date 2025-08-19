package com.bytedance.android.ec.common.api.abilities;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AddCartRequired {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AddCartRequired) {
            return CheckNpe.checkEqual(((AddCartRequired) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AddCartRequired:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final int getAddToastType() {
        return this.LIZIZ;
    }

    public final String getOriginId() {
        return this.LIZLLL;
    }

    public final String getOriginType() {
        return this.LIZJ;
    }

    public final String getProductId() {
        return this.LJFF;
    }

    public final String getPromotionId() {
        return this.LJ;
    }

    public final int getSceneType() {
        return this.LIZ;
    }

    public final String getTrackExtra() {
        return this.LJI;
    }

    public AddCartRequired(int i, int i2, String originType, String originId, String promotionId, String productId, String trackExtra) {
        Intrinsics.checkNotNullParameter(originType, "originType");
        Intrinsics.checkNotNullParameter(originId, "originId");
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(trackExtra, "trackExtra");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = originType;
        this.LIZLLL = originId;
        this.LJ = promotionId;
        this.LJFF = productId;
        this.LJI = trackExtra;
    }
}
