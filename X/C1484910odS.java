package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0odS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1484910odS {

    @SerializedName("uri")
    public String LIZ;

    @SerializedName("url_list")
    public List<String> LIZIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final IImageModel LJ() {
        IImageModel iImageModel = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
        iImageModel.setUri(this.LIZ);
        iImageModel.setUrls(this.LIZIZ);
        return iImageModel;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UrlStruct{uri='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", urlList=");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LIZJ(String str) {
        this.LIZ = str;
    }

    public final void LIZLLL(List<String> list) {
        this.LIZIZ = list;
    }
}
