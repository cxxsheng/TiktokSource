package X;

import com.bytedance.forest.model.ResourceConfig;
import com.bytedance.forest.pollyfill.NetWorker;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0g5o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1156530g5o {

    @SerializedName("enableMemoryCache")
    public boolean LIZIZ;

    @SerializedName("disableCDN")
    public boolean LIZLLL;

    @SerializedName("url")
    public String LIZ = "";

    @SerializedName("size")
    public Long LIZJ = 0L;

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final ResourceConfig LIZ() {
        String str = this.LIZ;
        if (str == null) {
            str = "";
        }
        return new ResourceConfig(str, this.LIZIZ, this.LIZJ, this.LIZLLL, NetWorker.TTNet);
    }
}
