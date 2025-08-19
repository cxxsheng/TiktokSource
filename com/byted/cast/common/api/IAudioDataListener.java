package com.byted.cast.common.api;

/* loaded from: classes43.dex */
public interface IAudioDataListener {

    /* renamed from: com.byted.cast.common.api.IAudioDataListener$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$onAudioOutput(IAudioDataListener iAudioDataListener, String str, byte[] bArr, int i, int i2, int i3, int i4, long j) {
        }
    }

    void onAudioOutput(String str, byte[] bArr, int i, int i2, int i3, int i4, long j);
}
