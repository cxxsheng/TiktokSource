package X;

import com.ss.android.ml.process.bl.MLConfigModel;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.plugin.IToolsByteNNHolder;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;

/* renamed from: X.13AO, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13AO implements C13AT, C13AV {
    public IToolsByteNNHolder LIZ;
    public String LIZIZ = "ml#bytenn";
    public String LIZJ = "";

    @Override // X.C13AT
    public final void closeEngine() {
        IToolsByteNNHolder iToolsByteNNHolder = this.LIZ;
        if (iToolsByteNNHolder != null) {
            iToolsByteNNHolder.closeEngine();
        }
    }

    @Override // X.C13AV
    public final void setLogTag(String str) {
        this.LIZIZ = str;
        IToolsByteNNHolder iToolsByteNNHolder = this.LIZ;
        if (iToolsByteNNHolder != null) {
            iToolsByteNNHolder.setLogTag(str);
        }
    }

    @Override // X.C13AV
    public final void setScene(String str) {
        this.LIZJ = str;
        IToolsByteNNHolder iToolsByteNNHolder = this.LIZ;
        if (iToolsByteNNHolder != null) {
            iToolsByteNNHolder.setScene(str);
        }
    }

    @Override // X.C13AT
    public final boolean createEngine(MappedByteBuffer mappedByteBuffer, MLConfigModel mLConfigModel) {
        IExternalService orNull;
        if (this.LIZ == null && (orNull = IExternalService.Companion.getOrNull()) != null) {
            this.LIZ = orNull.vePluginService().getToolsByteNNHolder();
        }
        IToolsByteNNHolder iToolsByteNNHolder = this.LIZ;
        if (iToolsByteNNHolder != null) {
            iToolsByteNNHolder.setLogTag(this.LIZIZ);
            this.LIZ.setScene(this.LIZJ);
            return this.LIZ.createEngine(mappedByteBuffer, mLConfigModel);
        }
        return false;
    }

    @Override // X.C13AT
    public final void inference(ByteBuffer byteBuffer, float[][] fArr, MLConfigModel mLConfigModel) {
        IToolsByteNNHolder iToolsByteNNHolder = this.LIZ;
        if (iToolsByteNNHolder != null) {
            iToolsByteNNHolder.inference(byteBuffer, fArr, mLConfigModel);
        }
    }
}
