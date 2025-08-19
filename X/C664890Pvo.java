package X;

import com.bytedance.android.live.liveinteract.linkbase.api.SeatItemId;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pvo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C664890Pvo extends C665270PwQ {

    @SerializedName("background_color")
    public final String LJ;

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String LJFF;

    @Override // X.C665270PwQ
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.toString());
        sb.append(", backgroundColor = ");
        sb.append(this.LJ);
        sb.append(", description = ");
        sb.append(this.LJFF);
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
        if (c665270PwQ == null || !Intrinsics.areEqual(C664890Pvo.class, c665270PwQ.getClass())) {
            return false;
        }
        C664890Pvo c664890Pvo = (C664890Pvo) c665270PwQ;
        if (!Intrinsics.areEqual(this.LJ, c664890Pvo.LJ) || !Intrinsics.areEqual(this.LJFF, c664890Pvo.LJFF)) {
            return false;
        }
        return true;
    }

    public C664890Pvo(String str, String str2) {
        super(SeatItemId.UNKNOWN, 0, "", -1);
        this.LJ = str;
        this.LJFF = str2;
    }
}
