package com.bytedance.android.live.network.api;

import android.util.Pair;
import java.util.List;

/* loaded from: classes.dex */
public interface INetworkServiceForSaas {

    /* renamed from: com.bytedance.android.live.network.api.INetworkServiceForSaas$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static List $default$getBdTicketParams(INetworkServiceForSaas iNetworkServiceForSaas, String str, String str2) {
            return null;
        }
    }

    List<Pair<String, String>> getBdTicketParams(String str, String str2);
}
