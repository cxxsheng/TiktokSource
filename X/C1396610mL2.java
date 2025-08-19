package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mL2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1396610mL2 {

    @SerializedName("id")
    public String LIZ;

    @SerializedName("type")
    public int LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZJ;

    @SerializedName("image")
    public UrlModel LIZLLL;

    @SerializedName("category")
    public List<String> LJ;

    @SerializedName("schema")
    public String LJFF;
    public boolean LJI;

    public final List<String> LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final UrlModel LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public C1396610mL2(String id, int i, String title, UrlModel urlModel, List<String> list, String schema) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZ = id;
        this.LIZIZ = i;
        this.LIZJ = title;
        this.LIZLLL = urlModel;
        this.LJ = list;
        this.LJFF = schema;
    }
}
