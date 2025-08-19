package com.bytedance.android.ec.adapter.api.handler;

import com.bytedance.android.ec.adapter.api.message.wrapper.IWrapperMessage;

/* loaded from: classes48.dex */
public interface IECExternalMessageListener {
    void onMessage(IWrapperMessage iWrapperMessage, boolean z);

    public static final class DefaultImpls {
        public static /* synthetic */ void onMessage$default(IECExternalMessageListener iECExternalMessageListener, IWrapperMessage iWrapperMessage, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    z = false;
                }
                iECExternalMessageListener.onMessage(iWrapperMessage, z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onMessage");
        }
    }
}
