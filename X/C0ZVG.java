package X;

import android.graphics.drawable.TransitionDrawable;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition;
import com.bytedance.android.live.platformplayer.layout.LivePlayerEvent;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0ZVG, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZVG extends C1627510sLS {
    public static final /* synthetic */ KProperty<Object>[] y;
    public LivePlayerView b;
    public ILivePlayerClient c;
    public InterfaceC927730a8m d;
    public View e;
    public C2134008Hn f;
    public int g;
    public int h;
    public boolean l;
    public C0ZOG n;
    public C0ZOG o;
    public TransitionDrawable p;
    public C903150ZOk q;
    public ILivePlayerLayoutManager r;
    public ILivePlayerPosition s;
    public boolean w;
    public final C951570alE i = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
    public int j = -1;
    public long k = System.currentTimeMillis();

    /* renamed from: m, reason: collision with root package name */
    public final C951570alE f2668m = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<LivePlayerEvent> f2669t = new MutableLiveData<>();
    public boolean u = true;
    public final MutableLiveData<Pair<Integer, Integer>> v = new MutableLiveData<>(TuplesKt.to(-1, -1));
    public final C951570alE x = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));

    public final ILivePlayerClient Zk1() {
        return this.c;
    }

    public final int al1() {
        if (this.l) {
            return this.j;
        }
        return -1;
    }

    public final InterfaceC1616790s4A<C0ZO6> bl1() {
        return (InterfaceC1616790s4A) this.f2668m.LIZ(this, y[1]);
    }

    public final InterfaceC1616790s4A<Unit> cl1() {
        return (InterfaceC1616790s4A) this.i.LIZ(this, y[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0ZVG.class, "startStreamEvent", "getStartStreamEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0ZVG.class, "playerEvent", "getPlayerEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C0ZVG.class, "layoutEvent", "getLayoutEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl3);
        y = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }
}
