package cn.ever.cloud.network.entity;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public class NGenericResponse0 extends NResponse {
    @Override // cn.ever.cloud.network.entity.NResponse
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("NGenericResponse0{, detailMessage='");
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
