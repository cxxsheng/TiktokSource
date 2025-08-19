package cn.ever.cloud.network.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public class NGenericResponse1<Data> extends NResponse {

    @SerializedName("data")
    public final Data data;

    public final Data getData() {
        return this.data;
    }

    @Override // cn.ever.cloud.network.entity.NResponse
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("NGenericResponse1{data=");
        stringBuffer.append(this.data);
        stringBuffer.append(", detailMessage='");
        stringBuffer.append(this.message);
        stringBuffer.append("', code=");
        stringBuffer.append(this.code);
        stringBuffer.append(", timestamp=");
        stringBuffer.append(this.timestamp);
        stringBuffer.append('}');
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }
}
