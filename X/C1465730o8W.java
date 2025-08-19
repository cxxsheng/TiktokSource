package X;

import com.bytedance.android.live.broadcastgame.api.model.InteractID;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o8W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1465730o8W {

    @SerializedName("interact_id")
    public final int LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("icon_url_list")
    public final List<String> LIZJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LIZLLL;

    public final Object[] LJ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1465730o8W) {
            return CheckNpe.checkEqual(((C1465730o8W) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XplayApi$InteractEntranceItem:%s,%s,%s,%s", LJ());
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final List<String> LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C1465730o8W() {
        this(InteractID.Unknown.getValue(), "", new ArrayList(), "");
    }

    public C1465730o8W(int i, String name, List<String> iconUrl, String extra) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = i;
        this.LIZIZ = name;
        this.LIZJ = iconUrl;
        this.LIZLLL = extra;
    }
}
