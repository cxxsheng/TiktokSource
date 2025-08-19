package X;

import com.bytedance.android.chunkstreamprediction.network.IThreadPriority;
import com.bytedance.retrofit2.Converter;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N2x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C591800N2x implements InterfaceC591810N2y {
    public static final C591800N2x LIZIZ = new C591800N2x();
    public final /* synthetic */ InterfaceC591810N2y LIZ = C591760N2t.LIZIZ.getIHybridHostNetService();

    @Override // X.InterfaceC591810N2y
    public final Map<String, String> LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // X.InterfaceC591810N2y
    public final void LIZIZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ.LIZIZ(url);
    }

    @Override // X.InterfaceC591810N2y
    public final String LIZJ(String apiKey) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        return this.LIZ.LIZJ(apiKey);
    }

    @Override // X.InterfaceC591810N2y
    public final Map<String, String> commonParams() {
        return this.LIZ.commonParams();
    }

    @Override // X.InterfaceC591810N2y
    public final <T> T create(String str, Class<T> cls, Converter.Factory factory) {
        return (T) this.LIZ.create(str, cls, factory);
    }

    @Override // X.InterfaceC591810N2y
    public final IThreadPriority getChunkThreadPriority() {
        return this.LIZ.getChunkThreadPriority();
    }
}
