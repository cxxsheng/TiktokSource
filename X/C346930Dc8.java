package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0Dc8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C346930Dc8 {

    @SerializedName("enable_applog_upload")
    public final int LIZ;

    @SerializedName("enable_server_upload")
    public final int LIZJ;

    @SerializedName("applog_enabled_features")
    public final List<String> LIZIZ = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("server_enabled_features")
    public final List<String> LIZLLL = CollectionsKt__CollectionsKt.emptyList();

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final List<String> LIZLLL() {
        return this.LIZLLL;
    }
}
