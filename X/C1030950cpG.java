package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.collection.data.CompassInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cpG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1030950cpG {

    @SerializedName("type")
    public final int LIZ;

    @SerializedName("medium")
    public final C1031050cpQ LIZIZ;

    @SerializedName("compass")
    public final CompassInfo LIZJ;

    @SerializedName("format")
    public final C960340azN LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1030950cpG)) {
            return false;
        }
        C1030950cpG c1030950cpG = (C1030950cpG) obj;
        return this.LIZ == c1030950cpG.LIZ && Intrinsics.areEqual(this.LIZIZ, c1030950cpG.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1030950cpG.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1030950cpG.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        C1031050cpQ c1031050cpQ = this.LIZIZ;
        int iHashCode = (i + (c1031050cpQ == null ? 0 : c1031050cpQ.hashCode())) * 31;
        CompassInfo compassInfo = this.LIZJ;
        int iHashCode2 = (iHashCode + (compassInfo == null ? 0 : compassInfo.hashCode())) * 31;
        C960340azN c960340azN = this.LIZLLL;
        return iHashCode2 + (c960340azN != null ? c960340azN.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LvideoCollectionStruct(type=");
        sb.append(this.LIZ);
        sb.append(", medium=");
        sb.append(this.LIZIZ);
        sb.append(", compass=");
        sb.append(this.LIZJ);
        sb.append(", format=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CompassInfo LIZ() {
        return this.LIZJ;
    }

    public final C960340azN LIZIZ() {
        return this.LIZLLL;
    }

    public final C1031050cpQ LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public C1030950cpG() {
        this(-1, null, null, null);
    }

    public C1030950cpG(int i, C1031050cpQ c1031050cpQ, CompassInfo compassInfo, C960340azN c960340azN) {
        this.LIZ = i;
        this.LIZIZ = c1031050cpQ;
        this.LIZJ = compassInfo;
        this.LIZLLL = c960340azN;
    }
}
