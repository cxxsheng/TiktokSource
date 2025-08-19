package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.storage.StorageIntercepterManager;
import com.tt.miniapphost.AppbrandHostConstants;

/* renamed from: X.0iyB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1267120iyB {

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public String LIZ = "/(sdcard|storage)/.+.(jpg|jpeg|png|webp|gif|bmp|mp4|flv|mpg|mpeg|mov|webm|avi|wmv)";

    @SerializedName("mounted")
    public int LIZIZ = StorageIntercepterManager.MountedType.ROOT.ordinal();

    @SerializedName("operate")
    public int LIZJ = 4;

    @SerializedName("rule")
    public int LIZLLL = StorageIntercepterManager.OperateRule.REGEXP.ordinal();

    @SerializedName("pass_reg_exp")
    public String LJ = "/.*(/aweme|/tt_video|com.ss.android.ugc.aweme|com.ss.android.ugc.live|com.bytedance.realx).*";

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[path=");
        sb.append(this.LIZ);
        sb.append(" mounted=");
        sb.append(this.LIZIZ);
        sb.append(" operate=");
        sb.append(this.LIZJ);
        sb.append(" rule=");
        sb.append(this.LIZLLL);
        sb.append(" passRegExp=");
        sb.append(this.LJ);
        sb.append("]");
        return StringBuilderCache.release(sb);
    }
}
