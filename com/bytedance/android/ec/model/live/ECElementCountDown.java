package com.bytedance.android.ec.model.live;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ECElementCountDown {

    @SerializedName("countdown")
    public final ECCountDown LIZ;

    @SerializedName("color")
    public final String LIZIZ;

    @SerializedName("size")
    public final int LIZJ;

    @SerializedName("fallback")
    public final List<ECCustomizedElement> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECElementCountDown)) {
            return false;
        }
        ECElementCountDown eCElementCountDown = (ECElementCountDown) obj;
        return Intrinsics.areEqual(this.LIZ, eCElementCountDown.LIZ) && Intrinsics.areEqual(this.LIZIZ, eCElementCountDown.LIZIZ) && this.LIZJ == eCElementCountDown.LIZJ && Intrinsics.areEqual(this.LIZLLL, eCElementCountDown.LIZLLL);
    }

    public final int hashCode() {
        ECCountDown eCCountDown = this.LIZ;
        int iHashCode = (eCCountDown == null ? 0 : eCCountDown.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ) * 31;
        List<ECCustomizedElement> list = this.LIZLLL;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECElementCountDown(countDown=");
        sb.append(this.LIZ);
        sb.append(", color=");
        sb.append(this.LIZIZ);
        sb.append(", size=");
        sb.append(this.LIZJ);
        sb.append(", fallbackBlocks=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getColor() {
        return this.LIZIZ;
    }

    public final ECCountDown getCountDown() {
        return this.LIZ;
    }

    public final List<ECCustomizedElement> getFallbackBlocks() {
        return this.LIZLLL;
    }

    public final int getSize() {
        return this.LIZJ;
    }

    public ECElementCountDown() {
        this(null, null, 12, null);
    }

    public ECElementCountDown(ECCountDown eCCountDown, String str, int i, List<ECCustomizedElement> list) {
        this.LIZ = eCCountDown;
        this.LIZIZ = str;
        this.LIZJ = i;
        this.LIZLLL = list;
    }
}
