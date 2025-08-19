package cn.ever.cloud.network.retrofit;

import java.io.OutputStream;

/* loaded from: classes41.dex */
public interface NetTypedOutput {
    String fileName();

    long length();

    String mimeType();

    void writeTo(OutputStream outputStream);
}
