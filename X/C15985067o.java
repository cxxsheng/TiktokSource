package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.067o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C15985067o implements InterfaceC15965066u<C1567205y7> {
    public final C1624870sHC LIZ;
    public final InterfaceC15989067s LIZIZ;

    @Override // X.InterfaceC15965066u
    public final Widget LIZ(LayerContext layerContext) {
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        InterfaceC15989067s interfaceC15989067s = this.LIZIZ;
        C1555905wI c1555905wI = C1641106Ny.f;
        DataCenter dataCenter = layerContext2.getDataCenter();
        c1555905wI.getClass();
        C1641106Ny c1641106NyLIZ = C1555905wI.LIZ(dataCenter);
        if (c1641106NyLIZ != null) {
            Map<InterfaceC15989067s, InterfaceC1939807c1> value = c1641106NyLIZ.bl1().getValue();
            if (value.containsKey(interfaceC15989067s)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("add placeholder widget  for ");
                sb.append(interfaceC15989067s);
                sb.append(" twice");
                C15990067t.LIZ(StringBuilderCache.release(sb));
            } else {
                Map<InterfaceC15989067s, InterfaceC1939807c1> mapPlus = MapsKt__MapsKt.plus(value, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(interfaceC15989067s, this.LIZ)));
                c1641106NyLIZ.bl1().setValue(mapPlus);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("attachPlaceHolderForPlace is ");
                sb2.append(mapPlus);
                sb2.append(", roomPlaceHolders = ");
                sb2.append(c1641106NyLIZ.bl1().hashCode());
                ALogger.i("SingleViewPlaceHolderWidgetFactory", StringBuilderCache.release(sb2));
            }
        }
        return this.LIZ;
    }

    public C15985067o(C1624870sHC widget, InterfaceC15989067s place) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(place, "place");
        this.LIZ = widget;
        this.LIZIZ = place;
    }
}
