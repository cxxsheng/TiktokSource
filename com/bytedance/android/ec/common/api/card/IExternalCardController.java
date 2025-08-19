package com.bytedance.android.ec.common.api.card;

/* loaded from: classes7.dex */
public interface IExternalCardController {
    void cancelExternalCard(boolean z, boolean z2);

    void createExternalCard();

    ExternalCardPriority getExternalCardPriority();

    ExternalCardStatus getExternalCardStatus();

    void onDestroy();

    void pendingExternalCard();

    public static final class DefaultImpls {
        public static /* synthetic */ void onDestroy$default(IExternalCardController iExternalCardController, boolean z, int i, Object obj) {
            if (obj == null) {
                iExternalCardController.onDestroy();
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onDestroy");
        }
    }
}
