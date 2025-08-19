package com.bytedance.android.live.schema;

import X.InterfaceC1449530niO;
import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.bytedance.android.livesdk.schema.interfaces.IMiddlewareHandlerWithCallback;
import com.bytedance.android.livesdk.schema.interfaces.ISchemaHandler;
import com.bytedance.android.livesdk.schema.model.RedirectSchemaModel;

/* loaded from: classes25.dex */
public interface IHybridSchemaHandlerService extends IService {
    IMiddlewareHandlerWithCallback<BaseSchemaModel> getCommerceWebViewSchemaHandler();

    IMiddlewareHandlerWithCallback<BaseSchemaModel> getLynxViewSchemaHandler();

    ISchemaHandler<RedirectSchemaModel> getRedirectSchemaHandler();

    InterfaceC1449530niO getWebViewHandler();

    IMiddlewareHandlerWithCallback<BaseSchemaModel> getWebViewSchemaHandler();

    boolean show(Context context, LiveDialogFragment liveDialogFragment);
}
