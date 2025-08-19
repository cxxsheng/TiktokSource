package X;

import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPageChangeSource;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPageType;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0r7n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1580600r7n extends C1627510sLS implements InterfaceC1579360r5n {
    public static final /* synthetic */ KProperty<Object>[] d;
    public static final C1578920r55 e;
    public final C951570alE b;
    public final PublishSubject<C1579320r5j> c;

    @Override // X.InterfaceC1579360r5n
    public final void gf0() {
    }

    @Override // X.InterfaceC1579360r5n
    public final PublishSubject<C1579320r5j> Cg0() {
        return this.c;
    }

    @Override // X.InterfaceC1579360r5n
    public final InterfaceC1162204Zt<C1578920r55> getState() {
        return (InterfaceC1162204Zt) this.b.LIZ(this, d[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1580600r7n.class, "state", "getState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
        e = new C1578920r55(PublicScreenAreaPageType.PublicScreen, 0L, PublicScreenAreaPageChangeSource.Init);
    }

    @Override // X.InterfaceC1579360r5n
    public final void Ge1(PublicScreenAreaPageChangeSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        Zk1(new C1578920r55(PublicScreenAreaPageType.PublicScreen, 0L, source));
    }

    public C1580600r7n(RoomContext roomContext) {
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        this.b = C1606420rnR.LIZ(this, e, AFLambdaS390S0000000_32.get$arr$(332));
        PublishSubject<C1579320r5j> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.c = publishSubjectCreate;
    }

    public final void Zk1(C1578920r55 c1578920r55) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("public screen pager state change from ");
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
        if (pageType == getState().getValue().LIZ && j == getState().getValue().LIZIZ) {
            return;
        }
        int i = C1576780r1d.LIZ[pageType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                Zk1(new C1578920r55(PublicScreenAreaPageType.PublicScreen, 0L, source));
                return;
            } else {
                Zk1(new C1578920r55(pageType, j, source));
                return;
            }
        }
        Zk1(new C1578920r55(pageType, 0L, source));
    }
}
