package com.bytedance.android.livesdk.interactivity.api;

import X.C0AOS;
import X.C1585780rG9;
import X.C269600Aah;
import X.C309320Bxf;
import X.InterfaceC1595520rVr;
import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.livesdk.interactivity.api.highlight.container.HighlightPsId;
import com.bytedance.android.livesdk.interactivity.pin.business.comment.PinCommentProcessor;
import com.bytedance.android.livesdk.interactivity.pin.container.v2.PSPinWidget;
import com.bytedance.android.livesdk.interactivity.pin.container.v2.PinContainerHighlightProcessor;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class PinService implements IPinService {
    @Override // com.bytedance.android.livesdk.interactivity.api.IPinService
    public InterfaceC1595520rVr getPSPinContainerHighlightProcessor() {
        return new PinContainerHighlightProcessor() { // from class: X.0rVg

            /* renamed from: t, reason: collision with root package name */
            public final String f3480t = HighlightPsId.PSHighlightPin.getKey();
            public final C1595510rVq u = new C06LK() { // from class: X.0rVq
                @Override // X.C06LK
                public final Class<? extends Widget> LIZIZ() {
                    return null;
                }

                @Override // X.C06LK
                public final /* synthetic */ Object[] getArgs() {
                    return null;
                }

                @Override // X.C06LK
                public final boolean isHighPriorityAsyncLoad() {
                    return false;
                }

                @Override // X.C06LK
                public final boolean isServiceWidget() {
                    return true;
                }

                @Override // X.C06LK
                public final boolean loadAsync() {
                    return true;
                }

                @Override // X.C06LK
                public final /* synthetic */ boolean needBuildContainer() {
                    return true;
                }

                @Override // X.C06LK
                public final ViewGroup widgetContainer(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return null;
                }

                @Override // X.C06LK
                public final InterfaceC15965066u<? extends LayerContext> widgetFactory() {
                    final C1595410rVg c1595410rVg = this.LIZ;
                    return new InterfaceC15965066u<LayerContext>() { // from class: X.0rVt
                        @Override // X.InterfaceC15965066u
                        public final Widget LIZ(LayerContext layerContext) {
                            Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                            return new PSPinWidget(c1595410rVg);
                        }
                    };
                }
            };

            @Override // com.bytedance.android.livesdk.interactivity.pin.container.v2.PinContainerHighlightProcessor, com.bytedance.android.livesdk.interactivity.api.highlight.container.WidgetHighlightProcessor
            public final C06LK LJIILLIIL() {
                return this.u;
            }

            @Override // com.bytedance.android.livesdk.interactivity.pin.container.v2.PinContainerHighlightProcessor, X.AbstractC1595480rVn, X.InterfaceC1595520rVr
            public final String getId() {
                return this.f3480t;
            }

            @Override // com.bytedance.android.livesdk.interactivity.pin.container.v2.PinContainerHighlightProcessor
            public final List<InterfaceC1595400rVf> LJIJJ() {
                return CollectionsKt__CollectionsKt.mutableListOf(new PinCommentProcessor());
            }

            @Override // com.bytedance.android.livesdk.interactivity.pin.container.v2.PinContainerHighlightProcessor
            public final void LJIJ(InterfaceC1595400rVf processor, HighlightItem item) {
                AbstractC1595250rVQ abstractC1595250rVQ;
                Intrinsics.checkNotNullParameter(processor, "processor");
                Intrinsics.checkNotNullParameter(item, "item");
                long jCurrentTimeMillis = System.currentTimeMillis();
                InterfaceC1595370rVc interfaceC1595370rVcLJIIJJI = processor.LJIIJJI(item);
                if (interfaceC1595370rVcLJIIJJI != null && (interfaceC1595370rVcLJIIJJI instanceof AbstractC1595250rVQ) && (abstractC1595250rVQ = (AbstractC1595250rVQ) interfaceC1595370rVcLJIIJJI) != null) {
                    abstractC1595250rVQ.setReviewing(true);
                    abstractC1595250rVQ.setReviewingTime(jCurrentTimeMillis);
                }
                String strLIZ = processor.LIZ(item);
                this.i.put(strLIZ, new C1595560rVv(item, jCurrentTimeMillis));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addReviewingItem key=");
                sb.append(strLIZ);
                C267290ASu.LIZ(StringBuilderCache.release(sb));
                LJIJI(item);
                this.j.put(strLIZ, item);
                Map<String, HighlightItem> map = this.j;
                ArrayList arrayList = new ArrayList(map.size());
                Iterator it = ((LinkedHashMap) map).entrySet().iterator();
                while (it.hasNext()) {
                    arrayList.add(((Map.Entry) it.next()).getValue());
                }
                List<? extends HighlightItem> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                if (mutableList.size() >= 2) {
                    mutableList.remove(item);
                    mutableList.add(0, item);
                }
                LJJIFFI(mutableList);
            }
        };
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IPinService
    public InterfaceC1595520rVr getPinContainerHighlightProcessor() {
        return new PinContainerHighlightProcessor();
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IPinService
    public boolean hasPinPermission(boolean z) {
        return C309320Bxf.LIZIZ(z);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IPinService
    public void pinComment(C0AOS commentPinContent) {
        Intrinsics.checkNotNullParameter(commentPinContent, "commentPinContent");
        C269600Aah.LIZ(new C1585780rG9(commentPinContent));
    }
}
