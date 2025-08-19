package X;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.1HkR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2370721HkR extends C2370731HkS {

    @SerializedName("maxQuietTime")
    @Expose
    public long LIZJ;

    @SerializedName("fromBootProtected")
    @Expose
    public boolean LIZLLL;

    @SerializedName("reachType")
    @Expose
    public int LJ;

    @SerializedName("smartEnterTimeStamp")
    @Expose
    public long LJFF;

    public C2370721HkR(long j, boolean z, int i, long j2) {
        this.LIZJ = j;
        this.LIZLLL = z;
        this.LJ = i;
        this.LJFF = j2;
    }
}
