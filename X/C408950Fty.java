package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fty, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408950Fty {

    @SerializedName("date")
    public final Long LIZ;

    @SerializedName("diamond_resource")
    public final C408940Ftx LIZIZ;

    @SerializedName("banner_resource")
    public final C408930Ftw LIZJ;

    @SerializedName("background_resource")
    public final C408930Ftw LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C408950Fty)) {
            return false;
        }
        C408950Fty c408950Fty = (C408950Fty) obj;
        return Intrinsics.areEqual(this.LIZ, c408950Fty.LIZ) && Intrinsics.areEqual(this.LIZIZ, c408950Fty.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c408950Fty.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c408950Fty.LIZLLL);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        C408940Ftx c408940Ftx = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c408940Ftx == null ? 0 : c408940Ftx.hashCode())) * 31;
        C408930Ftw c408930Ftw = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c408930Ftw == null ? 0 : c408930Ftw.hashCode())) * 31;
        C408930Ftw c408930Ftw2 = this.LIZLLL;
        return iHashCode3 + (c408930Ftw2 != null ? c408930Ftw2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadStaticResource(date=");
        sb.append(this.LIZ);
        sb.append(", diamondResource=");
        sb.append(this.LIZIZ);
        sb.append(", bannerResource=");
        sb.append(this.LIZJ);
        sb.append(", backgroundResource=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C408930Ftw LIZ() {
        return this.LIZLLL;
    }

    public final C408930Ftw LIZIZ() {
        return this.LIZJ;
    }

    public final Long LIZJ() {
        return this.LIZ;
    }

    public final C408940Ftx LIZLLL() {
        return this.LIZIZ;
    }

    public C408950Fty() {
        this(null, null, null, null);
    }

    public C408950Fty(Long l, C408940Ftx c408940Ftx, C408930Ftw c408930Ftw, C408930Ftw c408930Ftw2) {
        this.LIZ = l;
        this.LIZIZ = c408940Ftx;
        this.LIZJ = c408930Ftw;
        this.LIZLLL = c408930Ftw2;
    }
}
