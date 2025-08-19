package com.bytedance.android.ec.model.response.anchorv3;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes53.dex */
public final class ProductSpecInfoStruct implements Serializable {

    @SerializedName("num")
    public final Long num = 0L;

    @SerializedName("spec_list")
    public final List<SpecDetail> specList;

    @SerializedName("spec_seqs")
    public final List<String> specSeqs;

    @SerializedName("spec_title")
    public final String specTitle;

    @SerializedName("total_spec")
    public final String totalSpec;

    @SerializedName("total_spec_list")
    public final HashMap<String, List<SpecDetail>> totalSpecList;

    public final Long getNum() {
        return this.num;
    }

    public final List<SpecDetail> getSpecList() {
        return this.specList;
    }

    public final List<String> getSpecSeqs() {
        return this.specSeqs;
    }

    public final String getSpecTitle() {
        return this.specTitle;
    }

    public final String getTotalSpec() {
        return this.totalSpec;
    }

    public final HashMap<String, List<SpecDetail>> getTotalSpecList() {
        return this.totalSpecList;
    }
}
