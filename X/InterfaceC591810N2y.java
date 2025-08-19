package X;

import com.bytedance.android.chunkstreamprediction.network.IThreadPriority;
import com.bytedance.retrofit2.Converter;
import java.util.Map;

/* renamed from: X.0N2y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public interface InterfaceC591810N2y {
    Map<String, String> LIZ();

    void LIZIZ(String str);

    String LIZJ(String str);

    Map<String, String> commonParams();

    <T> T create(String str, Class<T> cls, Converter.Factory factory);

    IThreadPriority getChunkThreadPriority();
}
