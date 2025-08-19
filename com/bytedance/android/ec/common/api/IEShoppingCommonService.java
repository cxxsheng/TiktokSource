package com.bytedance.android.ec.common.api;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ec.common.api.order.IOrderSchemaService;
import java.util.Map;

/* loaded from: classes53.dex */
public interface IEShoppingCommonService {
    void asyncInflate(Context context, Map<Integer, Integer> map);

    boolean asyncInflateViewRes(Context context, int i);

    View asyncInflateViewResult(Context context, int i, ViewGroup viewGroup, boolean z);

    Class<? extends IOrderSchemaService> getOrderSchemaService(long j);
}
