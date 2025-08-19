package com.bytedance.android.livesdk.chatroom.vs_host.impl;

import X.C07VH;
import X.C0AKA;
import X.C1578100r3l;
import X.C1597370rYq;
import X.C15B4;
import X.C268590AXu;
import X.InterfaceC1585630rFu;
import X.InterfaceC1608120rqB;
import X.InterfaceC1702406ep;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.data.TemplatePhotoJumpDetail;
import com.bytedance.android.live.room.api.ILiveShareService;
import com.bytedance.android.live.room.api.share.ILiveMiddlewareShareService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class VSInjectLiveEggService implements InterfaceC1608120rqB, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1608120rqB
    public final void preloadTemplateResource(String str) {
        ((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).preloadTemplateResource(str);
    }

    @Override // X.InterfaceC1608120rqB
    public final void LIZJ(DataCenter dataCenter, Function1<? super C1597370rYq, Unit> action) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC1702406ep<InterfaceC1585630rFu> interfaceC1702406epLIZ = C1578100r3l.LIZ(dataCenter);
        if (interfaceC1702406epLIZ != null) {
            interfaceC1702406epLIZ.LIZ(new ALambdaS916S0100000_32((Function1) action, 245));
        }
    }

    @Override // X.InterfaceC1608120rqB
    public final void getQrCodeInfo(int i, String roomId, Function1<? super String, Unit> action) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(action, "action");
        ((ILiveMiddlewareShareService) ServiceManager.LJIIJ(ILiveShareService.class)).getQrCodeInfo(5, roomId, new ALambdaS888S0100000_4((Function1) action, 45));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1608120rqB
    public final Map<String, String> LIZ(C268590AXu msg, int i, String photoType) {
        TemplatePhotoJumpDetail templatePhotoJumpDetail;
        List<TemplatePhotoJumpDetail.TemplateInfo> validTemplates;
        TemplatePhotoJumpDetail.TemplateInfo templateInfo;
        List<String> urls;
        Object objFirstOrNull;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(photoType, "photoType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C0AKA c0aka = msg.g;
        if (c0aka != null && (templatePhotoJumpDetail = c0aka.c) != null && (validTemplates = templatePhotoJumpDetail.getValidTemplates()) != null && (templateInfo = (TemplatePhotoJumpDetail.TemplateInfo) CollectionsKt___CollectionsKt.getOrNull(validTemplates, i)) != null) {
            String str = templateInfo.templateTitle;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            linkedHashMap.put("template_title", str);
            linkedHashMap.put("template_number", String.valueOf(i + 1));
            IImageModel iImageModel = templateInfo.templatePhoto;
            if (iImageModel != null && (urls = iImageModel.getUrls()) != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urls)) != 0) {
                str2 = objFirstOrNull;
            }
            linkedHashMap.put("template_url", str2);
            linkedHashMap.put("photo_type", photoType);
        }
        return linkedHashMap;
    }

    @Override // X.InterfaceC1608120rqB
    public final void LIZIZ(String templateId, String path, Map<String, String> map, final Function1<? super String, Unit> onSuccess, final Function0<Unit> onFail) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        ((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).applyImageTemplateToLocal(templateId, path, map, new C15B4() { // from class: X.0rqD
            @Override // X.C15B4
            public final void onLoadFailed() {
                onFail.invoke();
            }

            @Override // X.C15B4
            public final void onLoadSuccess(String path2) {
                Intrinsics.checkNotNullParameter(path2, "path");
                onSuccess.invoke(path2);
            }
        });
    }
}
