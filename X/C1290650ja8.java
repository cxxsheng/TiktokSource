package X;

import com.bytedance.frameworks.baselib.netx.chunk.NetXChunkSource;
import com.bytedance.retrofit2.mime.TypedInput;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ja8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1290650ja8 extends NetXChunkSource implements InterfaceC1290660ja9, InterfaceC1331780keT {

    @SerializedName("rid")
    public String d;

    @SerializedName("provider")
    public String e;

    @Override // X.InterfaceC1290660ja9
    public final void setNetworkInfoKey(Long l) {
    }

    public final String LIZ() {
        return this.e;
    }

    @Override // X.InterfaceC1331780keT
    public final String getRequestId() {
        return this.d;
    }

    @Override // X.InterfaceC1331780keT
    public final void setRequestId(String str) {
        this.d = str;
    }

    public final void LIZIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.e = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1290650ja8(TypedInput value) {
        super(value);
        Intrinsics.checkNotNullParameter(value, "value");
        this.e = "";
    }
}
