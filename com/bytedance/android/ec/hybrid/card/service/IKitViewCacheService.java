package com.bytedance.android.ec.hybrid.card.service;

import android.content.Context;
import com.bytedance.android.ec.hybrid.card.api.ECKitViewCacheParams;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes7.dex */
public interface IKitViewCacheService extends IECHybridService {
    ECKitViewCacheParams LIZ(String str);

    void LIZIZ(Context context, String str);

    ECKitViewCacheParams LIZJ(Context context, String str, String str2);

    CopyOnWriteArraySet<Integer> LIZLLL(String str);

    void saveKitView(Context context, String str, String str2, ECKitViewCacheParams eCKitViewCacheParams);
}
