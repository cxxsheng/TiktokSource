package com.bytedance.android.ec.model.entity;

import com.google.gson.annotations.SerializedName;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class ShopAIData {

    @SerializedName("do_attribution")
    public Boolean LIZ;

    @SerializedName("should_prefetch")
    public Boolean LIZIZ;

    @SerializedName("timestamp")
    public Long LIZJ;

    @SerializedName("valid_dur")
    public Integer LIZLLL;

    @SerializedName("invalid_sec")
    public Integer LJ;

    @SerializedName("reinit_valid_dur")
    public Integer LJFF;

    @SerializedName("enable_reinit_valid")
    public Boolean LJI;

    @SerializedName("pty_alg_info")
    public JSONObject LJII;

    @SerializedName("code")
    public Integer LJIIIIZZ;

    public final Integer LIZ() {
        return this.LJIIIIZZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZ;
    }

    public final JSONObject LIZJ() {
        return this.LJII;
    }

    public final Boolean getEnableReinitValid() {
        return this.LJI;
    }

    public final Integer getInvalidSec() {
        return this.LJ;
    }

    public final Integer getReinitValidDur() {
        return this.LJFF;
    }

    public final Boolean getShouldPrefetch() {
        return this.LIZIZ;
    }

    public final Integer getValidDur() {
        return this.LIZLLL;
    }

    public final void LIZLLL(Integer num) {
        this.LJIIIIZZ = num;
    }

    public final void LJ(Boolean bool) {
        this.LIZ = bool;
    }

    public final void LJFF(Integer num) {
        this.LJ = num;
    }

    public final void LJI(JSONObject jSONObject) {
        this.LJII = jSONObject;
    }

    public final void LJII(Integer num) {
        this.LJFF = num;
    }

    public final void LJIIIIZZ(Boolean bool) {
        this.LIZIZ = bool;
    }

    public final void LJIIIZ(Long l) {
        this.LIZJ = l;
    }

    public final void setEnableReinitValid(Boolean bool) {
        this.LJI = bool;
    }

    public final void setValidDur(Integer num) {
        this.LIZLLL = num;
    }
}
