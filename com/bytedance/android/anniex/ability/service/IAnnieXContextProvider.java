package com.bytedance.android.anniex.ability.service;

import X.C790200UsR;
import android.content.Context;
import com.bytedance.android.anniex.base.service.IAnnieXService;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.api.IBulletService;
import com.bytedance.sdk.xbridge.cn.service.IContainerInstance;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public interface IAnnieXContextProvider extends IBulletService, IAnnieXService {
    JSONObject LJII(int i, boolean z);

    void LJIIIIZZ(ContextProviderFactory contextProviderFactory, String str);

    boolean LJIIJ(String str);

    HashSet<String> LJIIJJI(String str);

    void LJJIII(StringBuilder sb);

    void LJJIL(IContainerInstance iContainerInstance, Context context, ContextProviderFactory contextProviderFactory);

    C790200UsR LJJL();
}
