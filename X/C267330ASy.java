package X;

import com.bytedance.android.live.base.model.ShortTouchArea;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ASy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267330ASy {

    @SerializedName("room_id")
    public final Long LIZ;

    @SerializedName(PushMessageHelper.MESSAGE_TYPE)
    public final int LIZIZ;

    @SerializedName("shortTouchArea")
    public ShortTouchArea LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C267330ASy)) {
            return false;
        }
        C267330ASy c267330ASy = (C267330ASy) obj;
        return Intrinsics.areEqual(this.LIZ, c267330ASy.LIZ) && this.LIZIZ == c267330ASy.LIZIZ && Intrinsics.areEqual(this.LIZJ, c267330ASy.LIZJ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (((l == null ? 0 : l.hashCode()) * 31) + this.LIZIZ) * 31;
        ShortTouchArea shortTouchArea = this.LIZJ;
        return iHashCode + (shortTouchArea != null ? shortTouchArea.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Params(roomId=");
        sb.append(this.LIZ);
        sb.append(", actionType=");
        sb.append(this.LIZIZ);
        sb.append(", shortTouchArea=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final Long LIZIZ() {
        return this.LIZ;
    }

    public final ShortTouchArea LIZJ() {
        return this.LIZJ;
    }

    public C267330ASy() {
        this(null, 0, null);
    }

    public C267330ASy(Long l, int i, ShortTouchArea shortTouchArea) {
        this.LIZ = l;
        this.LIZIZ = i;
        this.LIZJ = shortTouchArea;
    }
}
