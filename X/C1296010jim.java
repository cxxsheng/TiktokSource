package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0jim, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1296010jim {

    @SerializedName("start_time")
    public String LIZ;

    @SerializedName("end_time")
    public String LIZIZ;

    @SerializedName("label")
    public String LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Period{startTime='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", endTime='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", type='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final C1296020jin LIZ() throws NumberFormatException {
        int i;
        int i2;
        int i3;
        int i4 = 0;
        if (!TextUtils.isEmpty(this.LIZ)) {
            String[] strArrSplit = this.LIZ.split(Constants.COLON_SEPARATOR);
            i2 = Integer.parseInt(strArrSplit[0]);
            i = Integer.parseInt(strArrSplit[1]);
        } else {
            i = 0;
            i2 = 0;
        }
        if (!TextUtils.isEmpty(this.LIZIZ)) {
            String[] strArrSplit2 = this.LIZIZ.split(Constants.COLON_SEPARATOR);
            i4 = Integer.parseInt(strArrSplit2[0]);
            i3 = Integer.parseInt(strArrSplit2[1]);
        } else {
            i3 = 0;
        }
        return new C1296020jin((i2 * 3600) + (i * 60), (i4 * 3600) + (i3 * 60));
    }
}
