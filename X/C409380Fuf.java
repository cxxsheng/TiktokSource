package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fuf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409380Fuf {

    @SerializedName(alternate = {MiPushMessage.KEY_TITLE}, value = "name")
    public String LIZ;

    @SerializedName("key")
    public String LIZIZ;

    @SerializedName(alternate = {"data"}, value = "item")
    public List<Object> LIZJ;

    @SerializedName("aid")
    public String LIZLLL;
    public int LJ;
    public String LJFF = "";
    public int LJI;

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        String str = this.LIZ;
        int iHashCode4 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.LIZIZ;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        List<Object> list = this.LIZJ;
        if (list != null) {
            iHashCode3 = list.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        String str3 = this.LIZLLL;
        if (str3 != null) {
            iHashCode4 = str3.hashCode();
        }
        return ((((((i3 + iHashCode4) * 31) + this.LJ) * 31) + this.LJFF.hashCode()) * 31) + this.LJI;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C409380Fuf.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.mixfeed.SearchTopic");
        C409380Fuf c409380Fuf = (C409380Fuf) obj;
        if (Intrinsics.areEqual(this.LIZ, c409380Fuf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c409380Fuf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c409380Fuf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c409380Fuf.LIZLLL) && this.LJ == c409380Fuf.LJ && Intrinsics.areEqual(this.LJFF, c409380Fuf.LJFF) && this.LJI == c409380Fuf.LJI) {
            return true;
        }
        return false;
    }
}
