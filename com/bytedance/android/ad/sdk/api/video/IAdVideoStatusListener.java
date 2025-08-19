package com.bytedance.android.ad.sdk.api.video;

/* loaded from: classes40.dex */
public interface IAdVideoStatusListener {

    public static class Base implements IAdVideoStatusListener {
        @Override // com.bytedance.android.ad.sdk.api.video.IAdVideoStatusListener
        public void onBufferEnd(int i) {
        }

        @Override // com.bytedance.android.ad.sdk.api.video.IAdVideoStatusListener
        public void onBufferStart(int i, int i2, int i3) {
        }

        @Override // com.bytedance.android.ad.sdk.api.video.IAdVideoStatusListener
        public void onComplete() {
        }

        @Override // com.bytedance.android.ad.sdk.api.video.IAdVideoStatusListener
        public void onError(Integer num, String str) {
        }

        @Override // com.bytedance.android.ad.sdk.api.video.IAdVideoStatusListener
        public void onFirstFrame(long j) {
        }

        @Override // com.bytedance.android.ad.sdk.api.video.IAdVideoStatusListener
        public void onLoadFinish() {
        }

        @Override // com.bytedance.android.ad.sdk.api.video.IAdVideoStatusListener
        public void onLoadStart() {
        }

        @Override // com.bytedance.android.ad.sdk.api.video.IAdVideoStatusListener
        public void onPause() {
        }

        @Override // com.bytedance.android.ad.sdk.api.video.IAdVideoStatusListener
        public void onPlay() {
        }

        @Override // com.bytedance.android.ad.sdk.api.video.IAdVideoStatusListener
        public void onProgress(int i, int i2) {
        }

        @Override // com.bytedance.android.ad.sdk.api.video.IAdVideoStatusListener
        public void onRelease() {
        }
    }

    void onBufferEnd(int i);

    void onBufferStart(int i, int i2, int i3);

    void onComplete();

    void onError(Integer num, String str);

    void onFirstFrame(long j);

    void onLoadFinish();

    void onLoadStart();

    void onPause();

    void onPlay();

    void onProgress(int i, int i2);

    void onRelease();
}
