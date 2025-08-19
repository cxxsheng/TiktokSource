package com.bytedance.android.livehostapi.business.depend.xplay;

/* loaded from: classes25.dex */
public interface IXplayApi {

    public static final class DefaultImpls {
    }

    /* loaded from: classes35.dex */
    public interface IXplayInitCallback {
        void onFailure(int i);

        void onSuccess();
    }

    IXplayInstanceApi createInstance(XplayEnvParams xplayEnvParams);

    void initializeAsync(IXplayInitCallback iXplayInitCallback, boolean z);

    /* renamed from: com.bytedance.android.livehostapi.business.depend.xplay.IXplayApi$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static /* synthetic */ void initializeAsync$default(IXplayApi iXplayApi, IXplayInitCallback iXplayInitCallback, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    z = false;
                }
                iXplayApi.initializeAsync(iXplayInitCallback, z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initializeAsync");
        }
    }
}
