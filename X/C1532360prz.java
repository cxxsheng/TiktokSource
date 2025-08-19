package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0prz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1532360prz {

    @SerializedName("settings_version")
    public int LIZ;

    @SerializedName("close_auth_urls")
    public List<String> LIZIZ = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("is_close_auth")
    public boolean LIZJ;

    @SerializedName("open_config_update")
    public boolean LIZLLL;

    @SerializedName("open_auto_config_request")
    public boolean LJ;

    @SerializedName("auto_request_internal")
    public long LJFF;

    public final long LIZ() {
        return this.LJFF;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LJ;
    }

    public final boolean LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final boolean LJFF() {
        return this.LIZJ;
    }
}
