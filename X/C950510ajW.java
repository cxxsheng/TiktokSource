package X;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.live.soloktv.model.CardType;
import kotlin.jvm.internal.Intrinsics;

@ProtoMessage("webcast.api.ktv_profit.ImCardBuilderResponse.ResponseData")
/* renamed from: X.0ajW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C950510ajW {

    @SerializedName("card_data_str")
    public final String LIZ;

    @SerializedName("card_type")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C950510ajW)) {
            return false;
        }
        C950510ajW c950510ajW = (C950510ajW) obj;
        return Intrinsics.areEqual(this.LIZ, c950510ajW.LIZ) && Intrinsics.areEqual(this.LIZIZ, c950510ajW.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImCardBuilderResponse(cardDataStr=");
        sb.append(this.LIZ);
        sb.append(", cardType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C950510ajW() {
        this(null, Integer.valueOf(CardType.UNKNOWN.getValue()));
    }

    public C950510ajW(String str, Integer num) {
        this.LIZ = str;
        this.LIZIZ = num;
    }
}
