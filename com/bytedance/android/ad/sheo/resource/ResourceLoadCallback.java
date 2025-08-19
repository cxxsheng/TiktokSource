package com.bytedance.android.ad.sheo.resource;

/* loaded from: classes26.dex */
public interface ResourceLoadCallback {

    public static final class DefaultImpls {
        public static void onFailGetFromGeckoThenTryCdn(ResourceLoadCallback resourceLoadCallback) {
        }

        public static void onFailGetResultFromCdn(ResourceLoadCallback resourceLoadCallback, String str) {
        }

        public static void onFailGetResultFromGecko(ResourceLoadCallback resourceLoadCallback, String str) {
        }

        public static void onStartGetResultFromCdn(ResourceLoadCallback resourceLoadCallback) {
        }

        public static void onStartGetResultFromGecko(ResourceLoadCallback resourceLoadCallback) {
        }

        public static void onSuccessGetResultFromCdn(ResourceLoadCallback resourceLoadCallback) {
        }

        public static void onSuccessGetResultFromGecko(ResourceLoadCallback resourceLoadCallback) {
        }
    }

    void onFailGetFromGeckoThenTryCdn();

    void onFailGetResultFromCdn(String str);

    void onFailGetResultFromGecko(String str);

    void onResult(ResourceResult resourceResult);

    void onStartGetResultFromCdn();

    void onStartGetResultFromGecko();

    void onSuccessGetResultFromCdn();

    void onSuccessGetResultFromGecko();
}
