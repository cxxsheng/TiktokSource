package X;

import android.content.Context;
import com.bytedance.caijing.sdk.infra.base.api.container.ICJPayAnnieService;
import com.bytedance.caijing.sdk.infra.base.api.container.ttpay_container.ITTPayAnnieContainer;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManagerKt;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.lynx.tasm.behavior.Behavior;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ps6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1532430ps6 implements InterfaceC1532480psB {
    public final String LIZLLL() {
        String bid;
        ICJPayAnnieService iCJPayAnnieService = (ICJPayAnnieService) CJServiceManager.INSTANCE.getService(ICJPayAnnieService.class);
        if (iCJPayAnnieService == null || (bid = iCJPayAnnieService.getBid()) == null) {
            return "cjpay";
        }
        return bid;
    }

    public final String LJ() {
        String bid;
        ITTPayAnnieContainer iTTPayAnnieContainer = (ITTPayAnnieContainer) CJServiceManagerKt.getCJService(ITTPayAnnieContainer.class);
        if (iTTPayAnnieContainer == null || (bid = iTTPayAnnieContainer.getBid()) == null) {
            return "";
        }
        return bid;
    }

    @Override // X.InterfaceC1532480psB
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ICJPayAnnieService iCJPayAnnieService = (ICJPayAnnieService) CJServiceManager.INSTANCE.getService(ICJPayAnnieService.class);
        if (iCJPayAnnieService != null) {
            iCJPayAnnieService.init(context);
        }
    }

    @Override // X.InterfaceC1532480psB
    public final void LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ITTPayAnnieContainer iTTPayAnnieContainer = (ITTPayAnnieContainer) CJServiceManagerKt.getCJService(ITTPayAnnieContainer.class);
        if (iTTPayAnnieContainer != null) {
            iTTPayAnnieContainer.init(context);
        }
    }

    public final List<Behavior> LIZJ(ContextProviderFactory contextProviderFactory) {
        List<Object> xElement;
        ICJPayAnnieService iCJPayAnnieService = (ICJPayAnnieService) CJServiceManager.INSTANCE.getService(ICJPayAnnieService.class);
        if (iCJPayAnnieService != null && (xElement = iCJPayAnnieService.getXElement(contextProviderFactory)) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : xElement) {
                if ((obj instanceof Behavior) && obj != null) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
