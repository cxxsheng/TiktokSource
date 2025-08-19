package com.byted.mgl.merge.service.api.pay;

/* loaded from: classes35.dex */
public interface GameClientPayListener {

    public static final class DefaultImpls {
        public static void onCancel(GameClientPayListener gameClientPayListener) {
        }
    }

    void onCancel();

    void onFailed(String str);

    void onSuccess();
}
