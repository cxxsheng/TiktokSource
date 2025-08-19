package X;

import com.bytedance.android.livesdk.ktvimpl.chorus.ChorusViewModel;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.live.datacontext.ConstantKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Buv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C307620Buv extends C1627510sLS {
    public static final C269530Aaa f;
    public static final /* synthetic */ KProperty<Object>[] g;
    public final C951570alE b = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE c = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE d = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE e = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));

    public final InterfaceC1162704Zy<List<MusicPanel>> al1() {
        return (InterfaceC1162704Zy) this.d.LIZ(this, g[2]);
    }

    public final InterfaceC1702406ep<ChorusViewModel> bl1() {
        return (InterfaceC1702406ep) this.c.LIZ(this, g[1]);
    }

    public final List<MusicPanel> Zk1() {
        List<MusicPanel> value = al1().getValue();
        if (value != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : value) {
                if (!((MusicPanel) obj).isSelfSeeing()) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return new ArrayList();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C307620Buv.class, "service", "getService()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C307620Buv.class, "chorusViewModel", "getChorusViewModel()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C307620Buv.class, "chorusSelectedSongList", "getChorusSelectedSongList()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C307620Buv.class, "chorusOpenStatus", "getChorusOpenStatus()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl4);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
        f = new C269530Aaa();
    }
}
