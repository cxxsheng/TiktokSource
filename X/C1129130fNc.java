package X;

import android.graphics.PointF;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0fNc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1129130fNc {
    public static final /* synthetic */ KProperty<Object>[] LJI;
    public final InterfaceC1129240fNn<Object> LIZ;
    public final InterfaceC1129060fNV LIZIZ;
    public final Set<C1127460fKv> LIZJ;
    public final Set<String> LIZLLL;
    public final C1129170fNg LJ;
    public final C1129160fNf LJFF;

    public final PointF LIZ() {
        return getValue(this, LJI[1]);
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C1129130fNc.class, "draggableViewConfig", "getDraggableViewConfig()Lcom/ss/android/ugc/campaign/float_pendant/FloatViewConfig;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C1129130fNc.class, "position", "getPosition()Landroid/graphics/PointF;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        LJI = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2};
    }

    public final void LIZIZ(PointF pointF) {
        Intrinsics.checkNotNullParameter(pointF, "<set-?>");
        setValue(this, LJI[1], pointF);
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0fNf] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0fNg] */
    public C1129130fNc(final InterfaceC1129060fNV floatLayerConfig, InterfaceC1129240fNn<Object> valueChangeListener) {
        Intrinsics.checkNotNullParameter(floatLayerConfig, "floatLayerConfig");
        Intrinsics.checkNotNullParameter(valueChangeListener, "valueChangeListener");
        this.LIZ = valueChangeListener;
        this.LIZIZ = floatLayerConfig;
        this.LIZJ = floatLayerConfig.LJFF();
        this.LIZLLL = floatLayerConfig.LJIIIZ();
        final C1130450fPk c1130450fPkLJIIIIZZ = floatLayerConfig.LJIIIIZZ();
        this.LJ = new ObservableProperty<C1130450fPk>(c1130450fPkLJIIIIZZ) { // from class: X.0fNg
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, C1130450fPk c1130450fPk, C1130450fPk c1130450fPk2) {
                Intrinsics.checkNotNullParameter(property, "property");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Config changed from ");
                sb.append(c1130450fPk);
                sb.append(" to ");
                sb.append(c1130450fPk2);
                C1102220egD.LIZJ("FloatLayerInfo", StringBuilderCache.release(sb));
                this.LIZ.LIZ(c1130450fPk, c1130450fPk2, "draggableViewConfig");
            }
        };
        final PointF pointF = new PointF(floatLayerConfig.LJII().getFirst().floatValue(), floatLayerConfig.LJII().getSecond().floatValue());
        this.LJFF = new ObservableProperty<PointF>(pointF) { // from class: X.0fNf
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, PointF pointF2, PointF pointF3) {
                Intrinsics.checkNotNullParameter(property, "property");
                if (!Intrinsics.areEqual(pointF2, pointF3)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(floatLayerConfig.getName());
                    sb.append(" Config changed from ");
                    sb.append(pointF2);
                    sb.append(" to ");
                    sb.append(pointF3);
                    C1102220egD.LIZJ("FloatLayerInfo", StringBuilderCache.release(sb));
                    C1129130fNc c1129130fNc = this;
                    c1129130fNc.getClass();
                    c1129130fNc.LIZ.LIZ(pointF2, pointF3, "positionChange");
                }
            }
        };
    }
}
