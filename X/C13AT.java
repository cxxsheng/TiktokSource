package X;

import com.ss.android.ml.process.bl.MLConfigModel;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;

/* renamed from: X.13AT, reason: invalid class name */
/* loaded from: classes36.dex */
public interface C13AT {
    void closeEngine();

    boolean createEngine(MappedByteBuffer mappedByteBuffer, MLConfigModel mLConfigModel);

    void inference(ByteBuffer byteBuffer, float[][] fArr, MLConfigModel mLConfigModel);
}
