package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0jG4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1278210jG4 {

    @SerializedName("debug")
    public boolean LIZIZ;

    @SerializedName("enable")
    public boolean LIZ = true;

    @SerializedName("disable_activities")
    public List<String> LIZJ = new ArrayList();

    @SerializedName("save_serializable")
    public boolean LIZLLL = false;

    @SerializedName("short_string_length")
    public int LJ = 4096;

    @SerializedName("message_digest")
    public String LJFF = "md5";

    @SerializedName("save_root_bundle")
    public boolean LJI = false;

    @SerializedName("save_root_bundle_size")
    public int LJII = 460800;

    @SerializedName("clear_bundle")
    public boolean LJIIIIZZ = false;

    @SerializedName("skip_on_save_instance_state")
    public boolean LJIIIZ = false;

    @SerializedName("forceClear")
    public boolean LJIIJ = false;

    @SerializedName("restartOnRestore")
    public boolean LJIIJJI = false;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TransactionTooLargeOptParam{enable=");
        sb.append(this.LIZ);
        sb.append(", debug=");
        sb.append(this.LIZIZ);
        sb.append(", disableActivities=");
        sb.append(this.LIZJ);
        sb.append(", saveSerializable=");
        sb.append(this.LIZLLL);
        sb.append(", shortStringLength=");
        sb.append(this.LJ);
        sb.append(", messageDigest='");
        sb.append(this.LJFF);
        sb.append('\'');
        sb.append(", saveRootBundle=");
        sb.append(this.LJI);
        sb.append(", saveRootBundleSize=");
        sb.append(this.LJII);
        sb.append(", clearBundle=");
        sb.append(this.LJIIIIZZ);
        sb.append(", skipOnSaveInstanceState=");
        sb.append(this.LJIIIZ);
        sb.append(", forceClear=");
        sb.append(this.LJIIJ);
        sb.append(", restartOnRestore=");
        sb.append(this.LJIIJJI);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
