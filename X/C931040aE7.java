package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.episode.AlbumItem;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0aE7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C931040aE7 {

    @SerializedName("dark_cover")
    public ImageModel LIZ;

    @SerializedName("light_cover")
    public ImageModel LIZIZ;

    @SerializedName("data")
    public List<? extends AlbumItem> LIZJ;

    @SerializedName("cursor")
    public long LIZLLL;

    public final long LIZ() {
        return this.LIZLLL;
    }

    public final List<AlbumItem> LIZIZ() {
        return this.LIZJ;
    }
}
