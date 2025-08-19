package X;

import com.bytedance.geckox.buffer.stream.BufferOutputStream;
import com.bytedance.geckox.net.INetWork;
import com.bytedance.geckox.net.Response;
import java.util.Map;

/* renamed from: X.0qbS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1560550qbS extends INetWork {
    void LIZ(String str, long j, BufferOutputStream bufferOutputStream, Map<String, String> map);

    Response doPost(String str, String str2, Map<String, String> map);
}
