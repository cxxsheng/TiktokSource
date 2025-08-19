package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1A0o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2176671A0o {
    public static final /* synthetic */ int LJ = 0;

    @SerializedName("avatar")
    public String LIZ = "";

    @SerializedName("name")
    public String LIZIZ = "";

    @SerializedName("digg_count")
    public String LIZJ = "1000";

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String LIZLLL = "";

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final void LJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZ = str;
    }

    public final void LJFF(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZLLL = str;
    }

    public final void LJI(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZJ = str;
    }

    public final void LJII(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }
}
