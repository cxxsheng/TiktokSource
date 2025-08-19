package X;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.memory.MemoryContextService;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0oDN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1468740oDN extends AbstractC1468920oDf {
    public final PreviewSourceParam p;
    public final String q;
    public final InterfaceC1468860oDZ r;
    public String s;

    @Override // com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext
    public final boolean LJ() {
        return false;
    }

    public final void LJIILJJIL() {
        C908080Zd5 payLoadArray;
        Map<String, C908070Zd4> map;
        C908070Zd4 c908070Zd4;
        Map<String, String> map2;
        Map<String, String> map3;
        Map<String, String> map4;
        Map<String, String> map5;
        PreviewSourceParam previewSourceParam = this.p;
        if (previewSourceParam != null) {
            payLoadArray = previewSourceParam.getPayLoadArray();
        } else {
            payLoadArray = null;
        }
        if (payLoadArray != null && (map = payLoadArray.LIZ) != null && (c908070Zd4 = (C908070Zd4) ((LinkedHashMap) map).get("open_platform")) != null && (map2 = c908070Zd4.LIZIZ) != null && map2.containsKey("from_open_taskbox")) {
            C908070Zd4 c908070Zd42 = (C908070Zd4) ((LinkedHashMap) payLoadArray.LIZ).get("commerce");
            if (c908070Zd42 != null && (map5 = c908070Zd42.LIZIZ) != null) {
                map5.remove("star_order_id");
            }
            C908070Zd4 c908070Zd43 = (C908070Zd4) ((LinkedHashMap) payLoadArray.LIZ).get("commerce");
            if (c908070Zd43 != null && (map4 = c908070Zd43.LIZIZ) != null) {
                map4.remove("star_demand_id");
            }
            C908070Zd4 c908070Zd44 = (C908070Zd4) ((LinkedHashMap) payLoadArray.LIZ).get("open_platform");
            if (c908070Zd44 != null && (map3 = c908070Zd44.LIZIZ) != null) {
                map3.remove("from_open_taskbox");
            }
        }
    }

    @Override // X.AbstractC1468920oDf, com.bytedance.android.live.openplatform.impl.miniappcommon.context.MiniAppContext, com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext
    public final void LJFF() {
        Object objLIZ;
        InterfaceC639530Ow0 interfaceC639530Ow0StartLiveManager;
        Integer value;
        PreviewSourceParam previewSourceParam;
        super.LJFF();
        C268930AZc.LIZJ("PreviewAnchorMiniAppContext", "onCreate");
        C1454270nq2 c1454270nq2 = C1454270nq2.LIZIZ;
        c1454270nq2.getClass();
        ScopeManager.LIZ.registerModule(c1454270nq2);
        LJIILIIL(this.q);
        if (C1654106Sy.LIZ.getValue().booleanValue() && (((value = new SSettingKey<Integer>() { // from class: X.04Uf
        }.getValue()) == null || value.intValue() != 1) && (previewSourceParam = this.p) != null)) {
            previewSourceParam.getPayLoadArray().LIZIZ(ProfileManager.VERSION, "open_platform", "microapp_list_up");
        }
        MemoryContextService memoryContextService = (MemoryContextService) LIZIZ(MemoryContextService.class);
        IBroadcastService iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
        if (iBroadcastService != null && (interfaceC639530Ow0StartLiveManager = iBroadcastService.startLiveManager()) != null) {
            ((C639520Ovz) interfaceC639530Ow0StartLiveManager).LIZJ(memoryContextService);
        }
        Object obj = "";
        ((MemoryContextService) LIZIZ(MemoryContextService.class)).LJI("");
        PreviewSourceParam previewSourceParam2 = this.p;
        if (previewSourceParam2 != null) {
            C908070Zd4 c908070Zd4 = (C908070Zd4) ((LinkedHashMap) previewSourceParam2.getPayLoadArray().LIZ).get("commerce");
            if (c908070Zd4 != null && (objLIZ = c908070Zd4.LIZ(String.class, "", "star_order_id")) != null) {
                obj = objLIZ;
            }
            this.s = (String) obj;
            C1470640oGR openPlatform = previewSourceParam2.getOpenPlatform();
            if (openPlatform != null) {
                openPlatform.LJII("mp_taskset_center");
                ((ExplainCardSettingContextService) LIZIZ(ExplainCardSettingContextService.class)).LJI(openPlatform);
                LJIILIIL("mp_record");
                return;
            }
        }
        ((MemoryContextService) LIZIZ(MemoryContextService.class)).LJII();
    }

    public final void LJIILIIL(String str) {
        String str2;
        String payLoad;
        PreviewSourceParam previewSourceParam = this.p;
        if (previewSourceParam != null) {
            C908080Zd5 payLoadArray = previewSourceParam.getPayLoadArray();
            PreviewSourceParam previewSourceParam2 = this.p;
            if (previewSourceParam2 != null && (payLoad = previewSourceParam2.getPayLoad()) != null && StringsKt__StringsKt.contains$default((CharSequence) payLoad, (CharSequence) "star_app_id", false, 2, (Object) null)) {
                str2 = "task_platform";
            } else {
                str2 = "mp_record";
                if (!Intrinsics.areEqual(str, "mp_record")) {
                    str2 = "direct_shoot";
                }
            }
            payLoadArray.LIZIZ(str2, "open_platform", "mp_shoot_way");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1468740oDN(Context context, ViewGroup viewGroup, PreviewSourceParam previewSourceParam, String shootWay, InterfaceC1468860oDZ previewMiniAppWidget) {
        super(context, viewGroup, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(previewMiniAppWidget, "previewMiniAppWidget");
        this.p = previewSourceParam;
        this.q = shootWay;
        this.r = previewMiniAppWidget;
    }
}
