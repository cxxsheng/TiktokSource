package X;

import com.bytedance.android.live.broadcastgame.api.xplay.LiveCoreUtilsKt;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ovf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C639320Ovf {

    @SerializedName("width")
    public Integer LIZ;

    @SerializedName("height")
    public Integer LIZIZ;

    @SerializedName("videoCaptureWidth")
    public Integer LIZJ;

    @SerializedName("videoCaptureHeight")
    public Integer LIZLLL;

    @SerializedName("cap_adapted_quirks")
    public Integer LJ;

    @SerializedName("cap_adapted_width")
    public Integer LJFF;

    @SerializedName("cap_adapted_height")
    public Integer LJI;

    public final Integer LIZ() {
        return this.LJI;
    }

    public final Integer LIZIZ() {
        return this.LJ;
    }

    public final Integer LIZJ() {
        return this.LJFF;
    }

    public final Integer LIZLLL() {
        return this.LIZ;
    }

    public final String toString() {
        String json = GsonProtectorUtils.toJson((Gson) LiveCoreUtilsKt.LIZ.getValue(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public final void LJ(Integer num) {
        this.LJI = num;
    }

    public final void LJFF(Integer num) {
        this.LJ = num;
    }

    public final void LJI(Integer num) {
        this.LJFF = num;
    }

    public final void LJII(Integer num) {
        this.LIZIZ = num;
    }

    public final void LJIIIIZZ(Integer num) {
        this.LIZLLL = num;
    }

    public final void LJIIIZ(Integer num) {
        this.LIZJ = num;
    }

    public final void LJIIJ(Integer num) {
        this.LIZ = num;
    }
}
