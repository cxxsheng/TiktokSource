package X;

import com.bytedance.ies.bullet.base.settings.LegacyWebcastConfig;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0pd9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1523160pd9 {

    @SerializedName("jsb_auth")
    public C1523140pd7 LIZ = new C1523140pd7();

    @SerializedName("lynx_sign_verify")
    public C969910bEo LIZIZ = new C969910bEo();

    @SerializedName("sec_link")
    public C01IN LIZJ = new Object() { // from class: X.01IN

        @SerializedName("enable_builtin_sec_link")
        public boolean LIZ;

        @SerializedName("enable_sec_link")
        public boolean LIZIZ = true;

        @SerializedName("domain_white_list")
        public List<String> LIZJ = CollectionsKt__CollectionsKt.emptyList();
    };

    @SerializedName("gecko_loader_secure")
    public C1523210pdE LIZLLL = new C1523210pdE();

    @SerializedName("monitor_config")
    public C2078207yL LJ = new C2078207yL();

    @SerializedName("legacy_webcast")
    public LegacyWebcastConfig LJFF = new LegacyWebcastConfig();

    public final C1523210pdE LIZ() {
        return this.LIZLLL;
    }

    public final C1523140pd7 LIZIZ() {
        return this.LIZ;
    }

    public final C969910bEo LIZJ() {
        return this.LIZIZ;
    }

    public final C2078207yL LIZLLL() {
        return this.LJ;
    }

    public final LegacyWebcastConfig LJ() {
        return this.LJFF;
    }
}
