package com.bytedance.android.ec.common.api.card;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.ec.common.api.card.anim.IBottomRightAnimController;

/* loaded from: classes48.dex */
public interface IExternalCardControllerProvider {

    /* loaded from: classes7.dex */
    public interface ICardViewProvider {
        ViewGroup getRootView();

        void onExternalCardFinished();

        void setBottomAreaVisibility(boolean z);
    }

    IExternalCardController provideExternalCardController(Context context, int i, String str, IBottomRightAnimController iBottomRightAnimController, ICardViewProvider iCardViewProvider, ICardManager iCardManager);
}
