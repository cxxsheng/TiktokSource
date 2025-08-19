package com.bytedance.android.ec.yata.common.biz.ability;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes45.dex */
public final class YataBtmChain implements Serializable {

    @SerializedName("btm")
    public String btm;

    public final YataBtmChain copy(String str) {
        return new YataBtmChain(str);
    }

    public YataBtmChain() {
        this("");
    }

    public final String getBtm() {
        String str = this.btm;
        if (str == null) {
            return "";
        }
        return str;
    }

    public int hashCode() {
        return Objects.hash(this.btm);
    }

    public String toString() {
        return CheckNpe.toStringFormat("YataBtmChain:%s", this.btm);
    }

    public YataBtmChain(String str) {
        this.btm = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YataBtmChain)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((YataBtmChain) obj).btm}, new Object[]{this.btm});
    }
}
