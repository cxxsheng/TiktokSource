package X;

import com.bytedance.android.livesdkapi.depend.model.IChargeDeal;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17iL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21146217iL {

    @SerializedName("data")
    public List<IChargeDeal> LIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public C21164617lJ LIZIZ;

    @SerializedName("timestamp")
    public long LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21146217iL) {
            return CheckNpe.checkEqual(((C21146217iL) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LocalDealSetCache:%s,%s,%s", LIZJ());
    }

    public final List<IChargeDeal> LIZ() {
        return this.LIZ;
    }

    public final C21164617lJ LIZIZ() {
        return this.LIZIZ;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public C21146217iL() {
        this(new ArrayList(), new C21164617lJ(), System.currentTimeMillis());
    }

    public final void LJ(List<IChargeDeal> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.LIZ = list;
    }

    public C21146217iL(List<IChargeDeal> data, C21164617lJ extra, long j) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = data;
        this.LIZIZ = extra;
        this.LIZJ = j;
    }
}
