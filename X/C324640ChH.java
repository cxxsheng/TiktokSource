package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.model.ProductPriceInfoKt;
import com.bytedance.android.ec.model.sku.SkuProductDetailInfo;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.ecom.arch.slice.action.ActionContext;
import com.bytedance.android.ecom.arch.slice.action.ActionExtensionKt;
import com.bytedance.android.ecom.arch.slice.action.ActionUIContext;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.shopping.anchorv4.dto.business.SkuSpecInfo;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ChH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C324640ChH extends AbstractC333690Cvs implements InterfaceC324660ChJ, InterfaceC317730CQu, Function1<SkuProductDetailInfo, Unit> {
    public final RecyclerView c;
    public final AnchorV4VM d;

    @Override // X.InterfaceC317730CQu
    public final void LJJJJJL(int i) {
    }

    @Override // X.AbstractC333690Cvs, X.InterfaceC333860Cw9
    public final void onCreate() {
        this.d.um1(this);
    }

    @Override // X.InterfaceC317730CQu
    public final void LJJJJJ() {
        AnchorV4VM anchorV4VM = this.d;
        CommonMeta commonMetaBl1 = anchorV4VM.bl1();
        Boolean boolValueOf = null;
        if (commonMetaBl1 != null) {
            boolValueOf = Boolean.valueOf(commonMetaBl1.getEnablePDPOptimize());
        }
        if (C337620D5h.LJIIIIZZ(boolValueOf)) {
            anchorV4VM.bm1(this);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(SkuProductDetailInfo skuProductDetailInfo) {
        RecyclerView.Adapter adapter;
        SlcContext slcContext;
        RecyclerView.Adapter adapter2;
        AnchorV4Adapter anchorV4Adapter;
        SlcContext slcContext2;
        String[] selectSkuKeys;
        String str;
        boolean z;
        String skuName;
        CommonMeta commonMetaBl1;
        String[] selectSkuKeys2;
        Boolean boolValueOf;
        List<SkuSpecInfo> skuSpecInfo;
        AnchorV4Adapter anchorV4Adapter2;
        SkuProductDetailInfo skuProductDetailInfo2 = skuProductDetailInfo;
        AnchorV4VM anchorV4VM = this.d;
        RecyclerView recyclerView = this.c;
        if (recyclerView != null) {
            adapter = recyclerView.getAdapter();
        } else {
            adapter = null;
        }
        if ((adapter instanceof AnchorV4Adapter) && (anchorV4Adapter2 = (AnchorV4Adapter) adapter) != null) {
            slcContext = anchorV4Adapter2.I;
        } else {
            slcContext = null;
        }
        String str2 = "";
        if (slcContext != null) {
            if (skuProductDetailInfo2 != null && skuProductDetailInfo2.isSkuInfo()) {
                z = true;
            } else {
                z = false;
            }
            if (!z || ((commonMetaBl1 = anchorV4VM.bl1()) != null && (skuSpecInfo = commonMetaBl1.getSkuSpecInfo()) != null && skuSpecInfo.isEmpty())) {
                ActionContext actionContext = slcContext.getActionContext();
                if (actionContext != null) {
                    C324500Ch3 c324500Ch3 = C0CXH.LIZLLL;
                    if (skuProductDetailInfo2 == null || !ProductPriceInfoKt.isPriceValid(skuProductDetailInfo2.getSkuPrice()) || (skuName = skuProductDetailInfo2.getSkuName()) == null) {
                        skuName = "";
                    }
                    Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("selected_specification", skuName));
                    c324500Ch3.getClass();
                    SlcCommonAction slcCommonActionLIZ = C324500Ch3.LIZ("SkuSpecifications", null, mapMapOf);
                    ActionUIContext actionUIContext = new ActionUIContext(null, null, null, 4, null);
                    ActionExtensionKt.setSlcContext(actionUIContext, slcContext);
                    actionContext.handleAction(slcCommonActionLIZ, actionUIContext, null);
                }
            } else {
                CommonMeta commonMetaBl12 = anchorV4VM.bl1();
                if (commonMetaBl12 != null) {
                    SkuRestoreState skuRestoreState = anchorV4VM.k;
                    if (skuRestoreState != null) {
                        selectSkuKeys2 = skuRestoreState.getSelectSkuKeys();
                    } else {
                        selectSkuKeys2 = null;
                    }
                    String strLJ = C328180Cmz.LJ(commonMetaBl12, selectSkuKeys2);
                    if (strLJ != null) {
                        SkuRestoreState skuRestoreState2 = anchorV4VM.k;
                        if (skuRestoreState2 != null) {
                            boolValueOf = Boolean.valueOf(skuRestoreState2.hasSelectedSku());
                        } else {
                            boolValueOf = null;
                        }
                        ActionContext actionContext2 = slcContext.getActionContext();
                        if (actionContext2 != null) {
                            C324500Ch3 c324500Ch32 = C0CXH.LIZLLL;
                            if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                                strLJ = "";
                            }
                            Map mapMapOf2 = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("selected_specification", strLJ));
                            c324500Ch32.getClass();
                            SlcCommonAction slcCommonActionLIZ2 = C324500Ch3.LIZ("SkuSpecifications", null, mapMapOf2);
                            ActionUIContext actionUIContext2 = new ActionUIContext(null, null, null, 4, null);
                            ActionExtensionKt.setSlcContext(actionUIContext2, slcContext);
                            actionContext2.handleAction(slcCommonActionLIZ2, actionUIContext2, null);
                        }
                    }
                }
            }
        }
        AnchorV4VM anchorV4VM2 = this.d;
        RecyclerView recyclerView2 = this.c;
        if (recyclerView2 != null) {
            adapter2 = recyclerView2.getAdapter();
        } else {
            adapter2 = null;
        }
        if ((adapter2 instanceof AnchorV4Adapter) && (anchorV4Adapter = (AnchorV4Adapter) adapter2) != null && (slcContext2 = anchorV4Adapter.I) != null) {
            SkuRestoreState skuRestoreState3 = anchorV4VM2.k;
            if (skuRestoreState3 != null && (selectSkuKeys = skuRestoreState3.getSelectSkuKeys()) != null && (str = (String) ArraysKt___ArraysKt.firstOrNull(selectSkuKeys)) != null) {
                str2 = str;
            }
            ActionContext actionContext3 = slcContext2.getActionContext();
            if (actionContext3 != null) {
                C324500Ch3 c324500Ch33 = C0CXH.LIZLLL;
                Map mapMapOf3 = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("spec_id", str2));
                c324500Ch33.getClass();
                SlcCommonAction slcCommonActionLIZ3 = C324500Ch3.LIZ("SkuPreview", null, mapMapOf3);
                ActionUIContext actionUIContext3 = new ActionUIContext(null, null, null, 4, null);
                ActionExtensionKt.setSlcContext(actionUIContext3, slcContext2);
                actionContext3.handleAction(slcCommonActionLIZ3, actionUIContext3, null);
            }
            InterfaceC330420Cqb interfaceC330420CqbMl1 = anchorV4VM2.ml1();
            if (interfaceC330420CqbMl1 != null) {
                interfaceC330420CqbMl1.notifyGallerySkuPreviewChange(str2);
            }
        }
        return Unit.INSTANCE;
    }

    public C324640ChH(RecyclerView recyclerView, AnchorV4VM anchorV4VM) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.c = recyclerView;
        this.d = anchorV4VM;
    }
}
