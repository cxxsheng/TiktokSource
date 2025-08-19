package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Xf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C391201Xf {

    @SerializedName("index")
    public final int LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String LIZJ;

    @SerializedName("gift_choices")
    public final List<C2594809zT> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C391201Xf) {
            return CheckNpe.checkEqual(((C391201Xf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Rule:%s,%s,%s,%s", LIZ());
    }

    public C391201Xf() {
        this(0, "", "", CollectionsKt__CollectionsKt.emptyList());
    }

    public C391201Xf(int i, String name, String description, List<C2594809zT> giftChoices) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(giftChoices, "giftChoices");
        this.LIZ = i;
        this.LIZIZ = name;
        this.LIZJ = description;
        this.LIZLLL = giftChoices;
    }
}
