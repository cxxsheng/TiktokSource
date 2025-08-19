package X;

import com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody;
import com.bytedance.retrofit2.mime.TypedOutput;
import java.io.OutputStream;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12kW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19885712kW implements TypedOutput {
    public final boolean LIZ;
    public final BdpRequestBody LIZIZ;

    @Override // com.bytedance.retrofit2.mime.TypedOutput
    public final String fileName() {
        return this.LIZIZ.fileName();
    }

    @Override // com.bytedance.retrofit2.mime.TypedOutput
    public final long length() {
        return this.LIZIZ.length();
    }

    @Override // com.bytedance.retrofit2.mime.TypedOutput, com.bytedance.retrofit2.mime.TypedInput
    public final String mimeType() {
        return this.LIZIZ.contentType();
    }

    @Override // com.bytedance.retrofit2.mime.TypedOutput
    public final String md5Stub() {
        if (this.LIZ) {
            return this.LIZIZ.md5();
        }
        return null;
    }

    @Override // com.bytedance.retrofit2.mime.TypedOutput
    public final void writeTo(OutputStream out) {
        Intrinsics.checkNotNullParameter(out, "out");
        this.LIZIZ.writeTo(out);
    }

    public C19885712kW(boolean z, BdpRequestBody requestBody) {
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        this.LIZ = z;
        this.LIZIZ = requestBody;
    }
}
