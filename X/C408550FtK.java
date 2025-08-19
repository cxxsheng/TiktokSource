package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FtK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408550FtK {

    @SerializedName("selected_icon")
    public final UrlStruct LIZ;

    @SerializedName("unselected_icon")
    public final UrlStruct LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C408550FtK)) {
            return false;
        }
        C408550FtK c408550FtK = (C408550FtK) obj;
        return Intrinsics.areEqual(this.LIZ, c408550FtK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c408550FtK.LIZIZ);
    }

    public final int hashCode() {
        UrlStruct urlStruct = this.LIZ;
        int iHashCode = (urlStruct == null ? 0 : urlStruct.hashCode()) * 31;
        UrlStruct urlStruct2 = this.LIZIZ;
        return iHashCode + (urlStruct2 != null ? urlStruct2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiCollectionMapIconStruct(selectedIcon=");
        sb.append(this.LIZ);
        sb.append(", unselectedIcon=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C408550FtK() {
        this(null, null);
    }

    public C408550FtK(UrlStruct urlStruct, UrlStruct urlStruct2) {
        this.LIZ = urlStruct;
        this.LIZIZ = urlStruct2;
    }
}
