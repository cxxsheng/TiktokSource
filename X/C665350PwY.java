package X;

import com.bytedance.android.live.liveinteract.linkbase.api.SeatItemId;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PwY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C665350PwY extends C665270PwQ {

    @SerializedName("user_nick_name")
    public final String LJ;

    @Override // X.C665270PwQ
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.toString());
        sb.append(", userNickName = ");
        sb.append(this.LJ);
        return StringBuilderCache.release(sb);
    }

    public C665350PwY(String str) {
        super(SeatItemId.UNKNOWN, 0, "", -1);
        this.LJ = str;
    }

    @Override // X.C665270PwQ
    public final boolean LJ(C665270PwQ c665270PwQ) {
        if (!super.LJ(c665270PwQ)) {
            return false;
        }
        if (this == c665270PwQ) {
            return true;
        }
        if (c665270PwQ == null || !Intrinsics.areEqual(C665350PwY.class, c665270PwQ.getClass())) {
            return false;
        }
        return Intrinsics.areEqual(this.LJ, ((C665350PwY) c665270PwQ).LJ);
    }
}
