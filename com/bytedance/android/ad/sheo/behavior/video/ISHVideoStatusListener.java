package com.bytedance.android.ad.sheo.behavior.video;

/* loaded from: classes40.dex */
public interface ISHVideoStatusListener {

    public static final class DefaultImpls {
        public static void onAppear(ISHVideoStatusListener iSHVideoStatusListener) {
        }

        public static void onDisappear(ISHVideoStatusListener iSHVideoStatusListener) {
        }

        public static void onRedirected(ISHVideoStatusListener iSHVideoStatusListener) {
        }

        public static void onSrcChanged(ISHVideoStatusListener iSHVideoStatusListener) {
        }
    }

    void onAppear();

    void onDisappear();

    void onEnded();

    void onError(int i, String str);

    void onFirstFrame();

    void onPause();

    void onPlay();

    void onPrepared();

    void onRedirected();

    void onSeek();

    void onSrcChanged();

    void onStop();

    void onTimeUpdate(int i, int i2);
}
