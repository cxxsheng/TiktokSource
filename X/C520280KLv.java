package X;

import android.content.Context;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiCommentDraftHelper;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiCommentImgKevaHelper;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS41S0300100_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0KLv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C520280KLv extends AbstractC520290KLw implements StatefulMethod {
    public final CoroutineScope d = CoroutineScopeKt.MainScope();

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        Object obj;
        C0KLP c0klp;
        AVPublishInfo aVPublishInfoN;
        ContextProviderFactory contextProviderFactory;
        InterfaceC520300KLx params = (InterfaceC520300KLx) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        long jCurrentTimeMillis = System.currentTimeMillis();
        XContextProviderFactory contextProviderFactory2 = getContextProviderFactory();
        if (contextProviderFactory2 == null || (contextProviderFactory = (ContextProviderFactory) contextProviderFactory2.provideInstance(ContextProviderFactory.class)) == null || (obj = (Context) contextProviderFactory.provideInstance(Context.class)) == null) {
            XContextProviderFactory contextProviderFactory3 = getContextProviderFactory();
            if (contextProviderFactory3 != null) {
                obj = (Context) contextProviderFactory3.provideInstance(Context.class);
            } else {
                obj = null;
            }
        }
        if ((obj instanceof C0KLP) && (c0klp = (C0KLP) obj) != null && (aVPublishInfoN = c0klp.N()) != null) {
            String toCommentId = params.getToCommentId();
            if (toCommentId == null) {
                toCommentId = aVPublishInfoN.getCreationId();
            }
            if (toCommentId.length() == 0) {
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "toCommentId is empty", null, 4, null);
                return;
            }
            int iIntValue = params.getFromIndex().intValue();
            int iIntValue2 = params.getToIndex().intValue();
            if (iIntValue == iIntValue2) {
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC520310KLy.class), null, 2, null);
                return;
            }
            if (Intrinsics.areEqual(params.getUseOpenCreation(), Boolean.TRUE)) {
                List<C520490KMq> imageList = aVPublishInfoN.getImageList();
                if (imageList.isEmpty()) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "更新失败", null, 4, null);
                    return;
                }
                if (iIntValue >= 0 && iIntValue < imageList.size() && iIntValue2 >= 0 && iIntValue2 < imageList.size()) {
                    imageList.add(iIntValue2, imageList.remove(iIntValue));
                    PoiCommentImgKevaHelper.LIZ(aVPublishInfoN);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC520310KLy.class), null, 2, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "更新失败", null, 4, null);
                return;
            }
            Lazy lazy = PoiCommentDraftHelper.LIZ;
            PoiCommentDraftHelper.LIZLLL(aVPublishInfoN, toCommentId, iIntValue, iIntValue2, new ALambdaS41S0300100_12(jCurrentTimeMillis, (long) this, (C520280KLv) aVPublishInfoN, (AVPublishInfo) callback, (CompletionBlock<InterfaceC520310KLy>) 1));
            return;
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "publish info is null", null, 4, null);
    }
}
