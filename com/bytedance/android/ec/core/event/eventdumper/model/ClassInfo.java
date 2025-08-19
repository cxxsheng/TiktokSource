package com.bytedance.android.ec.core.event.eventdumper.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes3.dex */
public final class ClassInfo implements Serializable {

    @SerializedName("class_file_name")
    public String classFileName;

    @SerializedName("line")
    public Integer line;

    @SerializedName("pk_name")
    public String pkName;

    public final String getClassFileName() {
        return this.classFileName;
    }

    public final Integer getLine() {
        return this.line;
    }

    public final String getPkName() {
        return this.pkName;
    }

    public final void setClassFileName(String str) {
        this.classFileName = str;
    }

    public final void setLine(Integer num) {
        this.line = num;
    }

    public final void setPkName(String str) {
        this.pkName = str;
    }
}
