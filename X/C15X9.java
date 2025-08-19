package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15X9, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15X9 {

    @SerializedName("poi_media")
    public final C20577015Wz LIZ;

    @SerializedName("track_data")
    public final JsonObject LIZIZ;

    @SerializedName("interactor_container")
    public final C0G00 LIZJ;

    @SerializedName("lynx_update_data")
    public final C14QA LIZLLL;

    @SerializedName("body_container")
    public final C0G00 LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15X9)) {
            return false;
        }
        C15X9 c15x9 = (C15X9) obj;
        return Intrinsics.areEqual(this.LIZ, c15x9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c15x9.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c15x9.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c15x9.LIZLLL) && Intrinsics.areEqual(this.LJ, c15x9.LJ);
    }

    public final int hashCode() {
        C20577015Wz c20577015Wz = this.LIZ;
        int iHashCode = (c20577015Wz == null ? 0 : c20577015Wz.hashCode()) * 31;
        JsonObject jsonObject = this.LIZIZ;
        int iHashCode2 = (iHashCode + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
        C0G00 c0g00 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c0g00 == null ? 0 : c0g00.hashCode())) * 31;
        C14QA c14qa = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c14qa == null ? 0 : c14qa.hashCode())) * 31;
        C0G00 c0g002 = this.LJ;
        return iHashCode4 + (c0g002 != null ? c0g002.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayItem(poiMedia=");
        sb.append(this.LIZ);
        sb.append(", trackData=");
        sb.append(this.LIZIZ);
        sb.append(", interactorContainer=");
        sb.append(this.LIZJ);
        sb.append(", lynxUpdateData=");
        sb.append(this.LIZLLL);
        sb.append(", bodyContainer=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0G00 LIZ() {
        return this.LJ;
    }

    public final C0G00 LIZIZ() {
        return this.LIZJ;
    }

    public final C14QA LIZJ() {
        return this.LIZLLL;
    }

    public final C20577015Wz LIZLLL() {
        return this.LIZ;
    }

    public final JsonObject LJ() {
        return this.LIZIZ;
    }

    public C15X9() {
        this(null, null, null, null, null);
    }

    public C15X9(C20577015Wz c20577015Wz, JsonObject jsonObject, C0G00 c0g00, C14QA c14qa, C0G00 c0g002) {
        this.LIZ = c20577015Wz;
        this.LIZIZ = jsonObject;
        this.LIZJ = c0g00;
        this.LIZLLL = c14qa;
        this.LJ = c0g002;
    }
}
