package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0AQP, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AQP {

    @SerializedName("SceneCode")
    public int LIZ;

    @SerializedName("AddressLogoUrl")
    public String LIZIZ;

    @SerializedName("AddressText")
    public String LIZJ;

    @SerializedName("AddressTextColor")
    public String LIZLLL;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomIntroPoiStoreData(sceneCode=");
        sb.append(this.LIZ);
        sb.append(", addressLogoUrl=");
        sb.append(this.LIZIZ);
        sb.append(", addressText=");
        sb.append(this.LIZJ);
        sb.append(", addressTextColor=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
