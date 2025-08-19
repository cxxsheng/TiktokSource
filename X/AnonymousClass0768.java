package X;

import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.config.CacheConfig;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0768, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0768 {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("preload_size")
    public long LIZIZ = 512000;

    @SerializedName("adfeedslive_config")
    public int LIZJ;

    @SerializedName("topview_config")
    public int LIZLLL;

    @SerializedName("douyinopen_config")
    public int LJ;

    @SerializedName("feeddecoration_config")
    public int LJFF;

    public final long LIZ() {
        return this.LIZIZ;
    }

    public AnonymousClass0768() {
        CacheConfig cacheConfig = CacheConfig.CACHE_API_AND_VIDEO;
        this.LIZJ = cacheConfig.getValue();
        this.LIZLLL = cacheConfig.getValue();
        this.LJ = cacheConfig.getValue();
        this.LJFF = cacheConfig.getValue();
    }
}
