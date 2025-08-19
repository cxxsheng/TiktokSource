package com.bytedance.android.annie.service.protobuf;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public interface IExternalProtobufDecoder {
    boolean LIZ(String str, String str2);

    JSONObject LIZIZ(String str, byte[] bArr);

    JSONObject createResponseObject(byte[] bArr, String str, String str2, String str3, String str4, boolean z, boolean z2, String str5);
}
