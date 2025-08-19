package com.bytedance.android.ec.live.api.commerce;

import android.view.View;

/* loaded from: classes7.dex */
public interface IECExternalWidget {

    public static final class DefaultImpls {
        public static boolean onTriggerAnimation(IECExternalWidget iECExternalWidget, long j) {
            return false;
        }
    }

    View getView();

    void onHide();

    void onLoad();

    void onShow();

    boolean onTriggerAnimation(long j);

    void onUnload();

    void onViewAttached(ECRect eCRect);

    void onViewDetached();

    void onViewWillAttach(ECRect eCRect);

    void onViewWillDetach();
}
