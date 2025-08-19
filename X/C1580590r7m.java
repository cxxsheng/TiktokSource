package X;

import Y.AActionS592S0100000_32;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPageChangeSource;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPageType;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0r7m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1580590r7m extends C1627510sLS implements InterfaceC1579360r5n {
    public static final C1580580r7l f;
    public static final /* synthetic */ KProperty<Object>[] g;
    public static final C1578920r55 h;
    public final RoomContext b;
    public final C951570alE c;
    public final PublishSubject<C1579320r5j> d;
    public final CompositeDisposable e;

    @Override // X.InterfaceC1579360r5n
    public final PublishSubject<C1579320r5j> Cg0() {
        return this.d;
    }

    @Override // X.InterfaceC1579360r5n
    public final InterfaceC1162204Zt<C1578920r55> getState() {
        return (InterfaceC1162204Zt) this.c.LIZ(this, g[0]);
    }

    public final InterfaceC1579000r5D al1() {
        InterfaceC1702406ep<InterfaceC1579000r5D> interfaceC1702406epMS;
        InterfaceC1580710r7y interfaceC1580710r7yLIZ = C1578490r4O.LIZ(this.b);
        if (interfaceC1580710r7yLIZ != null && (interfaceC1702406epMS = interfaceC1580710r7yLIZ.MS()) != null) {
            return interfaceC1702406epMS.getValue();
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0r7l] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1580590r7m.class, "state", "getState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        g = new KProperty[]{propertyReference1Impl};
        f = new Object() { // from class: X.0r7l
        };
        h = new C1578920r55(PublicScreenAreaPageType.Empty, 0L, PublicScreenAreaPageChangeSource.Init);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1579360r5n
    public final void gf0() {
        Pair pair;
        InterfaceC1579000r5D interfaceC1579000r5DAl1;
        PropertyOwner propertyOwnerX3;
        AbstractC1443570nYm abstractC1443570nYm;
        InterfaceC1579180r5V interfaceC1579180r5V;
        PublicScreenAreaPageChangeSource publicScreenAreaPageChangeSource = getState().getValue().LIZJ;
        PublicScreenAreaPageChangeSource publicScreenAreaPageChangeSource2 = PublicScreenAreaPageChangeSource.Init;
        if (publicScreenAreaPageChangeSource != publicScreenAreaPageChangeSource2) {
            return;
        }
        InterfaceC1579000r5D interfaceC1579000r5DAl12 = al1();
        if (interfaceC1579000r5DAl12 != null && (propertyOwnerX3 = interfaceC1579000r5DAl12.x3()) != null && (abstractC1443570nYm = (AbstractC1443570nYm) propertyOwnerX3.c) != null && (interfaceC1579180r5V = (InterfaceC1579180r5V) C1579790r6U.LIZIZ(abstractC1443570nYm)) != null) {
            pair = new Pair(PublicScreenAreaPageType.ChatChannel, Long.valueOf(interfaceC1579180r5V.getChannelId()));
        } else {
            pair = new Pair(PublicScreenAreaPageType.Empty, 0L);
        }
        Object first = pair.getFirst();
        long jLongValue = ((Number) pair.getSecond()).longValue();
        PublicScreenAreaPageType publicScreenAreaPageType = PublicScreenAreaPageType.ChatChannel;
        if (first == publicScreenAreaPageType && (interfaceC1579000r5DAl1 = al1()) != null && interfaceC1579000r5DAl1.PB(jLongValue) != null) {
            DQ(publicScreenAreaPageType, jLongValue, publicScreenAreaPageChangeSource2);
        }
    }

    @Override // X.InterfaceC1579360r5n
    public final void Ge1(PublicScreenAreaPageChangeSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        Zk1(new C1578920r55(PublicScreenAreaPageType.Empty, 0L, source));
    }

    public C1580590r7m(RoomContext roomContext) {
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        this.b = roomContext;
        this.c = C1606420rnR.LIZ(this, h, AFLambdaS390S0000000_32.get$arr$(332));
        PublishSubject<C1579320r5j> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.d = publishSubjectCreate;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.e = compositeDisposable;
        RxUtilKt.LIZIZ(Yk1().subscribe(new AActionS592S0100000_32(this, 45)), compositeDisposable);
    }

    public final void Zk1(C1578920r55 c1578920r55) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("multitab pager state change from ");
        sb.append(getState().getValue());
        sb.append(" to ");
        sb.append(c1578920r55);
        C1578850r4y.LIZIZ(StringBuilderCache.release(sb));
        getState().setValue(c1578920r55);
    }

    @Override // X.InterfaceC1579360r5n
    public final void DQ(PublicScreenAreaPageType pageType, long j, PublicScreenAreaPageChangeSource source) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(source, "source");
        if (pageType == getState().getValue().LIZ) {
            return;
        }
        if (C1576790r1e.LIZ[pageType.ordinal()] == 1) {
            InterfaceC1579000r5D interfaceC1579000r5DAl1 = al1();
            if (interfaceC1579000r5DAl1 != null && interfaceC1579000r5DAl1.PB(j) != null) {
                Zk1(new C1578920r55(pageType, j, source));
                return;
            }
            return;
        }
        Zk1(new C1578920r55(PublicScreenAreaPageType.Empty, 0L, source));
    }
}
