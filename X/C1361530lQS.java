package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.face2face.net.Face2FaceUser;

/* renamed from: X.0lQS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1361530lQS {

    @SerializedName("item_type")
    public int LIZ;

    @SerializedName("nearby_user")
    public Face2FaceUser LIZIZ;

    @SerializedName("nearby_group")
    public C1361240lPz LIZJ;

    public final Face2FaceUser LIZ() {
        return this.LIZIZ;
    }

    public final C1361240lPz LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final void LIZLLL(int i) {
        this.LIZ = i;
    }
}
