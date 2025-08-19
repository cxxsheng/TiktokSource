package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ml.process.bl.MLConfigModel;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;

/* renamed from: X.13AN, reason: invalid class name */
/* loaded from: classes36.dex */
public class C13AN implements C13AT, C13AV {
    public C13AO LIZ;
    public String LIZIZ = "ml#bytenn";
    public String LIZJ = "";

    @Override // X.C13AT
    public final void closeEngine() {
        C13AO c13ao = this.LIZ;
        if (c13ao != null) {
            c13ao.closeEngine();
        }
    }

    @Override // X.C13AV
    public final void setLogTag(String str) {
        this.LIZIZ = str;
        C13AO c13ao = this.LIZ;
        if (c13ao != null) {
            c13ao.setLogTag(str);
        }
    }

    @Override // X.C13AV
    public final void setScene(String str) {
        this.LIZJ = str;
        C13AO c13ao = this.LIZ;
        if (c13ao != null) {
            c13ao.setScene(str);
        }
    }

    @Override // X.C13AT
    public final boolean createEngine(MappedByteBuffer mappedByteBuffer, MLConfigModel mLConfigModel) {
        boolean z;
        if (C13AG.LIZ()) {
            C13AO c13ao = new C13AO();
            this.LIZ = c13ao;
            c13ao.setLogTag(this.LIZIZ);
            this.LIZ.setScene(this.LIZJ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" createEngine ByteNNHolderInner holder not null: ");
        if (this.LIZ != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
        C13AO c13ao2 = this.LIZ;
        if (c13ao2 == null) {
            return false;
        }
        return c13ao2.createEngine(mappedByteBuffer, mLConfigModel);
    }

    @Override // X.C13AT
    public final void inference(ByteBuffer byteBuffer, float[][] fArr, MLConfigModel mLConfigModel) {
        C13AO c13ao = this.LIZ;
        if (c13ao != null) {
            c13ao.inference(byteBuffer, fArr, mLConfigModel);
        }
    }
}
