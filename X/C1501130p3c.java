package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0p3c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1501130p3c implements InterfaceC1501050p3U {
    public final /* synthetic */ CompletionBlock<InterfaceC1501140p3d> LIZ;
    public final /* synthetic */ C1501180p3h LIZIZ;
    public final /* synthetic */ String LIZJ;
    public final /* synthetic */ InterfaceC1501170p3g LIZLLL;

    public final void LIZIZ(String requestId) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        CompletionBlock<InterfaceC1501140p3d> completionBlock = this.LIZ;
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1501140p3d.class);
        ((InterfaceC1501140p3d) xBaseModelCreateXModel).setRequestId(requestId);
        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
    }

    @Override // X.InterfaceC1501050p3U
    public final void onComplete(String requestId) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        IMModuleTag iMModuleTag = IMModuleTag.PETAI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("im.openSSE onComplete, requestId=");
        sb.append(requestId);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        C1501180p3h c1501180p3h = this.LIZIZ;
        String str = this.LIZJ;
        String uniqueId = this.LIZLLL.getUniqueId();
        c1501180p3h.getClass();
        C1501180p3h.LIZ(str, uniqueId, requestId, "done", null, null);
    }

    @Override // X.InterfaceC1501050p3U
    public final void LIZ(String requestId, List<String> dataList) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        IMModuleTag iMModuleTag = IMModuleTag.PETAI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("im.openSSE onStream, requestId=");
        sb.append(requestId);
        sb.append(", dataList.size = ");
        sb.append(dataList.size());
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        C1501180p3h c1501180p3h = this.LIZIZ;
        String str = this.LIZJ;
        String uniqueId = this.LIZLLL.getUniqueId();
        c1501180p3h.getClass();
        C1501180p3h.LIZ(str, uniqueId, requestId, "data", dataList, null);
    }

    @Override // X.InterfaceC1501050p3U
    public final void onError(String requestId, int i, String str) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        IMModuleTag iMModuleTag = IMModuleTag.PETAI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("im.openSSE onError, requestId=");
        sb.append(requestId);
        sb.append(", errorCode = ");
        sb.append(i);
        sb.append(", errorMsg = ");
        sb.append(str);
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        C1501180p3h c1501180p3h = this.LIZIZ;
        String str2 = this.LIZJ;
        String uniqueId = this.LIZLLL.getUniqueId();
        Integer numValueOf = Integer.valueOf(i);
        c1501180p3h.getClass();
        C1501180p3h.LIZ(str2, uniqueId, requestId, "error", null, numValueOf);
    }

    public C1501130p3c(CompletionBlock<InterfaceC1501140p3d> completionBlock, C1501180p3h c1501180p3h, String str, InterfaceC1501170p3g interfaceC1501170p3g) {
        this.LIZ = completionBlock;
        this.LIZIZ = c1501180p3h;
        this.LIZJ = str;
        this.LIZLLL = interfaceC1501170p3g;
    }
}
