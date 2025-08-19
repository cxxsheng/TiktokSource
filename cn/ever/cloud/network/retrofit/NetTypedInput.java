package cn.ever.cloud.network.retrofit;

import java.io.InputStream;

/* loaded from: classes6.dex */
public interface NetTypedInput {
    InputStream in();

    long length();

    String mimeType();
}
