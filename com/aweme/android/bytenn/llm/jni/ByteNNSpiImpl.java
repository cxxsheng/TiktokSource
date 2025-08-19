package com.aweme.android.bytenn.llm.jni;

import com.aweme.android.bytenn.llm.IByteNNSpi;
import com.ugc.android.clientai.lang.model.engine.ILangEngineReflect;

/* loaded from: classes36.dex */
public final class ByteNNSpiImpl implements IByteNNSpi {
    public static volatile ByteNNSpiImpl LIZ;

    public static ByteNNSpiImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (ByteNNSpiImpl.class) {
                if (LIZ == null) {
                    LIZ = new ByteNNSpiImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.aweme.android.bytenn.llm.IByteNNSpi
    public final Class<? extends ILangEngineReflect> LIZ() {
        return ByteNNLLMLoader.class;
    }
}
