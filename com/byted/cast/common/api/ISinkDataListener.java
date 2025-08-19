package com.byted.cast.common.api;

import com.byted.cast.common.api.CodecType;
import java.util.HashMap;

/* loaded from: classes43.dex */
public interface ISinkDataListener {

    /* renamed from: com.byted.cast.common.api.ISinkDataListener$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$onAudioOutput(ISinkDataListener iSinkDataListener, String str, CodecType.ACODEC_ID acodec_id, byte[] bArr, int i, int i2, int i3, int i4, long j) {
        }

        public static void $default$onNotifyLatency(ISinkDataListener iSinkDataListener, String str, Long l, HashMap map) {
        }

        public static void $default$onVideoOutput(ISinkDataListener iSinkDataListener, String str, CodecType.VCODEC_ID vcodec_id, byte[] bArr, int i, int i2, long j, int i3) {
        }
    }

    void onAudioOutput(String str, CodecType.ACODEC_ID acodec_id, byte[] bArr, int i, int i2, int i3, int i4, long j);

    void onNotifyLatency(String str, Long l, HashMap<String, Long> map);

    void onVideoOutput(String str, CodecType.VCODEC_ID vcodec_id, byte[] bArr, int i, int i2, long j, int i3);
}
