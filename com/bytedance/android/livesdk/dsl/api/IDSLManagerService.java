package com.bytedance.android.livesdk.dsl.api;

import X.C06MW;
import X.C2323751Fqs;
import X.InterfaceC1896740zLh;
import X.InterfaceC956410at2;
import android.content.Context;
import android.view.View;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.ies.sdk.widgets.DataCenter;

@ServiceLookup("com.bytedance.android.livesdk.dslservice.DSLServiceImpl")
/* loaded from: classes16.dex */
public interface IDSLManagerService extends IService {
    InterfaceC956410at2 createDSLManager(Context context, DataCenter dataCenter);

    C06MW createDSLTemplateCenter(DataCenter dataCenter);

    InterfaceC956410at2 createDummy();

    LayerDescriptor<? extends LayerContext> getDescriptor();

    boolean hasLocalGlobalCache(C2323751Fqs c2323751Fqs);

    void onClear();

    <T extends View> void registerCustomViewManger(String str, InterfaceC1896740zLh<T> interfaceC1896740zLh, String str2);
}
