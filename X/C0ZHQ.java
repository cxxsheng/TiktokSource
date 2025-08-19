package X;

import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0ZHQ, reason: invalid class name */
/* loaded from: classes15.dex */
public abstract class C0ZHQ extends C0ZHT implements InterfaceC901380ZHp<C898510Z6o> {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final C0ZHV e;
    public final C0ZHV f;

    public C0ZHQ() {
        this(null, null);
    }

    @Override // X.C901390ZHq, X.C0ZHN
    public void LJFF() {
        this.c = false;
        EventBusWrapper.unregister(this);
    }

    public final C0YI7 LJIJI() {
        C0ZHV c0zhv = this.f;
        KProperty<Object> property = g[1];
        c0zhv.getClass();
        Intrinsics.checkNotNullParameter(property, "property");
        return (C0YI7) c0zhv.LIZ;
    }

    public final InterfaceC884600YgJ<C898510Z6o> LJIJJ() {
        C0ZHV c0zhv = this.e;
        KProperty<Object> property = g[0];
        c0zhv.getClass();
        Intrinsics.checkNotNullParameter(property, "property");
        return (InterfaceC884600YgJ) c0zhv.LIZ;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C0ZHQ.class, "pageJumpModule", "getPageJumpModule()Lcom/ss/android/ugc/aweme/discover/ui/feedcontainer/modules/base/proto/IPageJumpModule;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C0ZHQ.class, "autoPlayModule", "getAutoPlayModule()Lcom/ss/android/ugc/aweme/discover/ui/feedcontainer/modules/base/proto/IAutoPlayModule;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        g = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2};
    }

    @Override // X.C901390ZHq, X.C0ZHN
    public void LJIIJJI(C901330ZHk moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LJIIJJI(moduleContext);
        EventBusWrapper.register(this);
    }

    @Override // X.InterfaceC901380ZHp
    /* renamed from: LJIJJLI, reason: merged with bridge method [inline-methods] */
    public void LJJIZ(C898510Z6o data) {
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC884600YgJ<C898510Z6o> interfaceC884600YgJLJIJJ = LJIJJ();
        if (interfaceC884600YgJLJIJJ != null) {
            interfaceC884600YgJLJIJJ.setData(data);
        }
    }

    @Subscribe
    public final void onEvent(C21629419e5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC884600YgJ<C898510Z6o> interfaceC884600YgJLJIJJ = LJIJJ();
        if (interfaceC884600YgJLJIJJ != null) {
            interfaceC884600YgJLJIJJ.LIZJ(event);
        }
    }

    public C0ZHQ(InterfaceC884600YgJ<C898510Z6o> interfaceC884600YgJ, C0YI7 c0yi7) {
        C0ZHV c0zhv = new C0ZHV(this);
        this.e = c0zhv;
        C0ZHV c0zhv2 = new C0ZHV(this);
        this.f = c0zhv2;
        KProperty<Object>[] kPropertyArr = g;
        KProperty<Object> property = kPropertyArr[0];
        Intrinsics.checkNotNullParameter(property, "property");
        c0zhv.LIZ = interfaceC884600YgJ;
        if (interfaceC884600YgJ != null) {
            this.d.add(interfaceC884600YgJ);
        }
        KProperty<Object> property2 = kPropertyArr[1];
        Intrinsics.checkNotNullParameter(property2, "property");
        c0zhv2.LIZ = c0yi7;
        if (c0yi7 != null) {
            this.d.add(c0yi7);
        }
    }
}
