package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.GalleryMediaModel;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.ecom.arch.slice.action.ActionContext;
import com.bytedance.android.ecom.arch.slice.action.ActionExtensionKt;
import com.bytedance.android.ecom.arch.slice.action.ActionUIContext;
import com.bytedance.android.ecom.arch.slice.action.CheckParamResult;
import com.bytedance.android.ecom.arch.slice.action.CommonActionHandler;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.detailimages.AnchorV4DetailImageGalleryViewer;
import com.bytedance.android.shopping.gallery2.GalleryViewer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cgq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C324370Cgq extends CommonActionHandler<C0CXU> {
    public C324370Cgq(AnchorV4VM anchorV4VM) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0CXU] */
    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public final CheckParamResult<C0CXU> checkParam(SlcCommonAction action, Map<String, ? extends Object> map, ActionUIContext actionUIContext) {
        Number number;
        Intrinsics.checkNotNullParameter(action, "action");
        List<String> c0cxu = null;
        if (map != null) {
            Object obj = map.get("index");
            if (!(obj instanceof Number) || (number = (Number) obj) == null) {
                number = -1;
            }
            int iIntValue = number.intValue();
            Object obj2 = map.get("image_list");
            if (obj2 != null) {
                c0cxu = C0DZ4.LJIILLIIL(obj2);
            }
            c0cxu = new C0CXU(iIntValue, c0cxu);
        }
        return CheckParamResult.Companion.normalResult(c0cxu);
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public final void onHandle(ActionContext actionContext, SlcCommonAction action, C0CXU c0cxu, ActionUIContext actionUIContext) {
        int i;
        Object obj;
        List<String> listEmptyList;
        SlcContext slcContext;
        Context context;
        SlcContext slcContext2;
        Map<String, Object> globalData;
        C0CXU c0cxu2 = c0cxu;
        Intrinsics.checkNotNullParameter(actionContext, "actionContext");
        Intrinsics.checkNotNullParameter(action, "action");
        if (c0cxu2 != null && (i = c0cxu2.LIZ) >= 0) {
            if (actionUIContext != null && (slcContext2 = ActionExtensionKt.getSlcContext(actionUIContext)) != null && (globalData = slcContext2.getGlobalData()) != null) {
                obj = globalData.get("detail_image_list");
            } else {
                obj = null;
            }
            if (obj instanceof List) {
                listEmptyList = (List) obj;
            } else {
                listEmptyList = null;
            }
            List<String> list = c0cxu2.LIZIZ;
            if (list != null && !list.isEmpty()) {
                listEmptyList = c0cxu2.LIZIZ;
            } else if (listEmptyList == null || listEmptyList.isEmpty() || listEmptyList.size() <= c0cxu2.LIZ) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (!listEmptyList.isEmpty() && actionUIContext != null && (slcContext = ActionExtensionKt.getSlcContext(actionUIContext)) != null && (context = slcContext.getContext()) != null) {
                AnchorV4DetailImageGalleryViewer anchorV4DetailImageGalleryViewer = new AnchorV4DetailImageGalleryViewer(context);
                anchorV4DetailImageGalleryViewer.setOpenLocation(2);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listEmptyList) {
                    GalleryMediaModel.Companion companion = GalleryMediaModel.Companion;
                    ECUrlModel eCUrlModel = new ECUrlModel();
                    eCUrlModel.setUrlList(CollectionsKt__CollectionsKt.mutableListOf(String.valueOf(obj2)));
                    arrayList.add(companion.fromECUrlModel(eCUrlModel, false, null, null));
                }
                GalleryViewer.setMedias$default(anchorV4DetailImageGalleryViewer, arrayList, false, 2, null);
                View view = actionUIContext.getView();
                if (view != null) {
                    anchorV4DetailImageGalleryViewer.showAnimated(i, view);
                }
            }
        }
    }
}
