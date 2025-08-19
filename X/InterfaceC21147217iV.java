package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.17iV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21147217iV extends InterfaceC21248317yo<InterfaceC21147217iV> {
    public static final C21147517iY LJJLI = C21147517iY.LIZ;

    int getCacheReqEntrance();

    long getCacheTimeLimit();

    boolean getEnable();

    boolean getEnableCache();

    boolean getEnableRefreshCacheAfterRechargeSuccess();

    boolean getEnableRefreshCacheOnEnterPanel();

    String getScheme();
}
