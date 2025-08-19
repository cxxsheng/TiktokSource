package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.123w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197369123w {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("legal_domain")
    public List<String> LIZIZ;

    @SerializedName("block_launch")
    public boolean LIZJ;

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public C197369123w() {
        this(true, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"https://p3-webcast-game-sign.byteimg.com/", "https://p6-webcast-game-sign.byteimg.com/", "https://p9-webcast-game-sign.byteimg.com/", "https://lf3-cgp.dailygn.com/", "https://lf6-cgp.dailygn.com/", "https://lf9-cgp.dailygn.com/"}), false);
    }

    public C197369123w(boolean z, List<String> list, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = z2;
    }
}
