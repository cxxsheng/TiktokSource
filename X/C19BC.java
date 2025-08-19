package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.19BC, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19BC implements InterfaceC938890aQm {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("business_name")
    public final String LIZIZ;

    @SerializedName("interval")
    public final Integer LIZJ;

    @SerializedName("max_count")
    public final Integer LIZLLL;

    @Override // X.InterfaceC938890aQm
    public final String LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZJ;
    }

    public final Integer LIZJ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC938890aQm
    public final boolean isEnable() {
        return this.LIZ;
    }

    public C19BC() {
        this(false, null, null, null);
    }

    public C19BC(boolean z, String str, Integer num, Integer num2) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = num;
        this.LIZLLL = num2;
    }
}
