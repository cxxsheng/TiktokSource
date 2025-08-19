package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;

/* renamed from: X.02I9, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02I9 {

    @SerializedName("text")
    public final String LIZ = "";

    @SerializedName("wish_members")
    public final List<UrlModel> LIZIZ;

    public final String toString() {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("title ");
        sb.append(this.LIZ);
        sb.append(" urlList.size ");
        List<UrlModel> list = this.LIZIZ;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        return StringBuilderCache.release(sb);
    }
}
