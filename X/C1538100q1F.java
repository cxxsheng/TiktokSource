package X;

import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.resource.AnnieResType;
import com.bytedance.android.annie.lynx.LynxComponent;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q1F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1538100q1F implements InterfaceC1537990q14 {
    public boolean LIZ;
    public final /* synthetic */ LynxComponent LIZIZ;

    @Override // X.InterfaceC1537990q14
    public final void LIZ(String url, AnnieResType resType, IHybridComponent.HybridType type, Map<String, Long> performanceInfo) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(resType, "resType");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(performanceInfo, "performanceInfo");
    }

    public C1538100q1F(LynxComponent lynxComponent) {
        this.LIZIZ = lynxComponent;
    }

    @Override // X.InterfaceC1537990q14
    public final void LIZIZ(String url, AnnieResType resType, IHybridComponent.HybridType type, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(resType, "resType");
        Intrinsics.checkNotNullParameter(type, "type");
        map.put("use_ttnet", Boolean.valueOf(this.LIZ));
        Iterator<C1538050q1A> it = this.LIZIZ.mLifecycleCallbacks.iterator();
        while (it.hasNext()) {
            it.next().onBeforeLoadRequest(url, resType, type, map);
        }
    }
}
