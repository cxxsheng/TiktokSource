package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0x4K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1809090x4K extends AbsAsyncApiHandler {
    public BdpAppContext mContext;

    public abstract void handleApi(C1809100x4L c1809100x4L, ApiInvokeInfo apiInvokeInfo);

    public BdpAppContext getContext() {
        return this.mContext;
    }

    public final void callbackIamgeSizeInvalid() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "The image aspect ratio must be 2:1", 21101, 1, "D").build());
    }

    public final void callbackNoValidContent() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "Title and content can't be both empty.", 20000, 99, "D").build());
    }

    public final void callbackNoValidImageSrc() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "imageSrc is invalid", 21102, 2, "D").build());
    }

    public final void callbackUnsupportedImageType() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "unsupported image type", 21103, 3, "D").build());
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        handleApi(new C1809100x4L(apiInvokeInfo), apiInvokeInfo);
    }

    public AbstractC1809090x4K(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }
}
