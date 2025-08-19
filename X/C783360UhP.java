package X;

import android.app.Activity;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UhP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C783360UhP {

    @SerializedName("page")
    public final String LIZ;

    @SerializedName("on")
    public final String LIZIZ;

    @SerializedName("preload")
    public final String LIZJ;

    @SerializedName("item_count")
    public final int LIZLLL;

    @SerializedName("delay")
    public final int LJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final int LJFF;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C783360UhP) {
            return CheckNpe.checkEqual(((C783360UhP) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentInflateConfig:%s,%s,%s,%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LJFF;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final boolean LJFF(Activity activity, String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (activity == null) {
            return false;
        }
        if (Intrinsics.areEqual(this.LIZ, "ALL")) {
            return Intrinsics.areEqual(action, this.LIZIZ);
        }
        if (!Intrinsics.areEqual(activity.getClass().getSimpleName(), this.LIZ) || !Intrinsics.areEqual(action, this.LIZIZ)) {
            return false;
        }
        return true;
    }

    public C783360UhP(String page, String on, String preload, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(on, "on");
        Intrinsics.checkNotNullParameter(preload, "preload");
        this.LIZ = page;
        this.LIZIZ = on;
        this.LIZJ = preload;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = i3;
    }
}
