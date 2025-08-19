package X;

import com.bytedance.locallife.dito.common.request.ChunkHandler;
import com.bytedance.locallife.dito.common.request.DitoChunkData;
import com.bytedance.retrofit2.mime.TypedInput;
import java.io.InputStream;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jet, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1293600jet implements ChunkHandler {
    public static final C1293600jet LIZIZ = new C1293600jet();

    @Override // com.bytedance.locallife.dito.common.request.ChunkHandler
    public final C1293570jeq LIZ(TypedInput typedInput) {
        return new C1293570jeq(typedInput);
    }

    @Override // com.bytedance.locallife.dito.common.request.ChunkHandler
    public final DitoChunkData LIZIZ(int i, InputStream originStream, String str, Map extraMap) {
        Intrinsics.checkNotNullParameter(originStream, "originStream");
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        return new DitoChunkData(i, originStream, str, extraMap);
    }
}
