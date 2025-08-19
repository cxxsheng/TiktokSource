package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.hybrid.IECAnnieXHostService;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.feed.cardlist.framework.model.InflowListItem;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DUr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C344220DUr extends JediSimpleViewHolder<InflowListItem> {
    public final C344240DUt a;
    public final Set<String> b;

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(InflowListItem inflowListItem) {
        String strLIZJ;
        IECAnnieXHostService eCAnnieXHostService;
        InterfaceC344250DUu interfaceC344250DUu;
        InflowListItem item = inflowListItem;
        Intrinsics.checkNotNullParameter(item, "item");
        if (!this.b.contains(item.LIZLLL())) {
            this.b.add(item.LIZLLL());
        } else {
            item.LJ.put("has_showed", Boolean.TRUE);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C344260DUv c344260DUvLIZJ = item.LIZJ();
        if (c344260DUvLIZJ != null) {
            C344240DUt c344240DUt = this.a;
            Map<String, Object> extraData = item.LJ;
            c344240DUt.getClass();
            Intrinsics.checkNotNullParameter(extraData, "extraData");
            String strLIZJ2 = c344260DUvLIZJ.LIZJ();
            if (strLIZJ2 != null) {
                C344260DUv c344260DUv = c344240DUt.b;
                C595600NHn c595600NHnLJII = null;
                if (c344260DUv != null) {
                    strLIZJ = c344260DUv.LIZJ();
                } else {
                    strLIZJ = null;
                }
                if (Intrinsics.areEqual(strLIZJ2, strLIZJ) && c344240DUt.c != null) {
                    String strLIZIZ = c344260DUvLIZJ.LIZIZ();
                    if (strLIZIZ != null && (interfaceC344250DUu = c344240DUt.c) != null) {
                        interfaceC344250DUu.updateData(MapsKt__MapsKt.mapOf(TuplesKt.to("server_data", strLIZIZ), TuplesKt.to("extra_data", ECHybridGsonUtilKt.toJSONString(extraData))));
                    }
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c344240DUt);
                    InterfaceC344250DUu interfaceC344250DUu2 = c344240DUt.c;
                    if (interfaceC344250DUu2 != null) {
                        interfaceC344250DUu2.release();
                    }
                    IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
                    if (iECHostService != null && (eCAnnieXHostService = iECHostService.getECAnnieXHostService()) != null) {
                        Context context = c344240DUt.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        c595600NHnLJII = eCAnnieXHostService.LJII(context, strLIZJ2, MapsKt__MapsKt.mapOf(TuplesKt.to("server_data", c344260DUvLIZJ.LIZIZ()), TuplesKt.to("extra_data", ECHybridGsonUtilKt.toJSONString(extraData))), c344240DUt, linkedHashMap);
                    }
                    InterfaceC344280DUx interfaceC344280DUx = c344240DUt.a;
                    if (interfaceC344280DUx != null && c595600NHnLJII != null) {
                        c595600NHnLJII.LIZ(interfaceC344280DUx);
                    }
                    c344240DUt.c = c595600NHnLJII;
                }
            }
            c344240DUt.b = c344260DUvLIZJ;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C344220DUr(C344240DUt containerView, Set<String> hasShowedItems, Integer num) {
        super(containerView);
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(hasShowedItems, "hasShowedItems");
        this.a = containerView;
        this.b = hasShowedItems;
        if (num != null) {
            num.intValue();
            containerView.setBackgroundColor(num.intValue());
        }
    }
}
