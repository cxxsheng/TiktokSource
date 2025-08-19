package X;

import com.bytedance.android.live.liveinteract.linkbase.api.SeatItemId;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PwZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C665360PwZ extends C665270PwQ {

    @SerializedName("icon_url")
    public final String LJ;

    @SerializedName("empty_tips")
    public final String LJFF;

    @SerializedName("tips_color")
    public final String LJI;

    @SerializedName("empty_bg")
    public final String LJII;

    public final String LJI() {
        return this.LJII;
    }

    public final String LJII() {
        return this.LJFF;
    }

    public final String LJIIIIZZ() {
        return this.LJ;
    }

    public final String LJIIIZ() {
        return this.LJI;
    }

    @Override // X.C665270PwQ
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.toString());
        sb.append(", iconUrl = ");
        sb.append(this.LJ);
        sb.append(", emptyTips = ");
        sb.append(this.LJFF);
        sb.append(", tipsColor=");
        sb.append(this.LJI);
        sb.append(", emptyBg=");
        sb.append(this.LJII);
        return StringBuilderCache.release(sb);
    }

    @Override // X.C665270PwQ
    public final boolean LJ(C665270PwQ c665270PwQ) {
        if (!super.LJ(c665270PwQ)) {
            return false;
        }
        if (this == c665270PwQ) {
            return true;
        }
        if (c665270PwQ == null || !Intrinsics.areEqual(C665360PwZ.class, c665270PwQ.getClass())) {
            return false;
        }
        C665360PwZ c665360PwZ = (C665360PwZ) c665270PwQ;
        if (!Intrinsics.areEqual(this.LJ, c665360PwZ.LJ) || !Intrinsics.areEqual(this.LJFF, c665360PwZ.LJFF) || !Intrinsics.areEqual(this.LJI, c665360PwZ.LJI) || !Intrinsics.areEqual(this.LJII, c665360PwZ.LJII)) {
            return false;
        }
        return true;
    }

    public C665360PwZ(String str, String str2, String str3, String str4) {
        super(SeatItemId.UNKNOWN, 0, "", -1);
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = str4;
    }
}
