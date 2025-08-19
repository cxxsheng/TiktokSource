package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.familiar.notice.FTDSimpleUser;
import com.ss.android.ugc.aweme.message.model.SimpleUser;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.1D3x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2253981D3x implements InterfaceC2253951D3u {
    public static final C2253981D3x a;
    public static final /* synthetic */ KProperty<Object>[] b;
    public static final C1024190ceM c;
    public static final C1024190ceM d;
    public static final C1D41 e;

    @Override // X.InterfaceC2253951D3u
    public final int vB() {
        return d.LIZ(this, b[1]);
    }

    @Override // X.InterfaceC2253951D3u
    public final boolean AF0() {
        InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && topTabAbility.getBadgeStyle("homepage_familiar") == 2) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2253951D3u
    public final void Uy0() {
        ITopTabAbility topTabAbility;
        String strLIZIZ = C2208711BPu.LIZIZ("FAMILIAR");
        if (strLIZIZ != null && (topTabAbility = EzHomePage.getTopTabAbility()) != null) {
            topTabAbility.removeBadgeStateListener(strLIZIZ, e);
        }
    }

    @Override // X.InterfaceC2253951D3u
    public final boolean ZU() {
        if (!eE0() && !AF0() && !QU()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2253951D3u
    public final boolean eE0() {
        InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && topTabAbility.getBadgeStyle("homepage_familiar") == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2253951D3u
    public final void i4() {
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            String strLIZIZ = C2208711BPu.LIZIZ("FAMILIAR");
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            topTabAbility.hideRedPointOrBadge(strLIZIZ, 0, false);
        }
    }

    @Override // X.InterfaceC2253951D3u
    public final void k51() {
        ITopTabAbility topTabAbility;
        String strLIZIZ = C2208711BPu.LIZIZ("FAMILIAR");
        if (strLIZIZ != null && (topTabAbility = EzHomePage.getTopTabAbility()) != null) {
            topTabAbility.observeBadgeStateChange(strLIZIZ, e);
        }
    }

    @Override // X.InterfaceC2253951D3u
    public final boolean QU() {
        ITopTabAbility topTabAbility;
        ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
        if ((topTabAbility2 == null || !topTabAbility2.isAvatarShowing(C2208711BPu.LIZIZ("FAMILIAR"))) && ((topTabAbility = EzHomePage.getTopTabAbility()) == null || !topTabAbility.isAvatarAnimShowing(C2208711BPu.LIZIZ("FAMILIAR")))) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1D41] */
    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C2253981D3x.class, "familiarLastRealCount", "getFamiliarLastRealCount()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C2253981D3x.class, "familiarLastShowCount", "getFamiliarLastShowCount()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        b = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2};
        a = new C2253981D3x();
        c = new C1024190ceM(10, "familiar_last_real_count", null, true);
        d = new C1024190ceM(10, "familiar_last_show_count", null, true);
        e = new InterfaceC2210711BXm() { // from class: X.1D41
            @Override // X.InterfaceC2210711BXm
            public final void LIZ(Integer num, String tabId, int i, String componentId, String type, int i2) {
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(componentId, "componentId");
                Intrinsics.checkNotNullParameter(type, "type");
                if (Intrinsics.areEqual(C2208711BPu.LIZIZ("FAMILIAR"), tabId) && num != null && 2 == num.intValue()) {
                    C1D4G c1d4g = new C1D4G();
                    c1d4g.LIZ = "hide";
                    c1d4g.LJI = "hide";
                    C2254131D4m.LIZ.getClass();
                    C2254131D4m.LJII(c1d4g);
                }
            }
        };
    }

    @Override // X.InterfaceC2253951D3u
    public final void f4(String componentID, Function1 function1, boolean z) {
        C1BS0 c1bs0;
        Intrinsics.checkNotNullParameter(componentID, "componentID");
        InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && (c1bs0 = (C1BS0) topTabAbility.getTabAbility(C1BS0.class)) != null) {
            c1bs0.f4(componentID, function1, z);
        }
    }

    @Override // X.InterfaceC2253951D3u
    public final void sO(boolean z, final FTDSimpleUser fTDSimpleUser, String componentID, final Function1 function1, boolean z2) {
        boolean z3;
        Intrinsics.checkNotNullParameter(componentID, "componentID");
        if (!z && function1 != null) {
            function1.invoke("hide");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeAvatar: show = ");
        sb.append(z);
        sb.append(" start");
        C1D4H.LIZLLL(this, StringBuilderCache.release(sb));
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            if (fTDSimpleUser != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            topTabAbility.changeAvatar(z3, C2208711BPu.LIZIZ("FAMILIAR"), fTDSimpleUser, new InterfaceC2308021FFt() { // from class: X.1D3z
                public String LIZIZ;

                @Override // X.InterfaceC2308021FFt
                public final void onComplete() {
                    String uid;
                    String uid2;
                    SimpleUser simpleUser = fTDSimpleUser;
                    if (simpleUser == null || (uid = simpleUser.getUid()) == null) {
                        uid = "";
                    }
                    C1D4H.LIZLLL(this, "头像展示成功回调");
                    if (!Intrinsics.areEqual(this.LIZIZ, uid)) {
                        C2254131D4m.LIZ.getClass();
                        C2254131D4m.LJIIIIZZ(uid, "show");
                        SimpleUser simpleUser2 = fTDSimpleUser;
                        if (simpleUser2 != null) {
                            uid2 = simpleUser2.getUid();
                        } else {
                            uid2 = null;
                        }
                        this.LIZIZ = uid2;
                    }
                    Function1<String, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke("show");
                    }
                }

                @Override // X.InterfaceC2308021FFt
                public final void onFailed(Integer num) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("头像展示失败: ");
                    sb2.append(num);
                    C1D4H.LIZLLL(this, StringBuilderCache.release(sb2));
                }
            }, componentID, "", null, z2);
        }
    }

    @Override // X.InterfaceC2253951D3u
    public final void xM(int i, int i2, boolean z, String componentID, boolean z2, Function1<? super Integer, Unit> function1) {
        C1BS0 c1bs0;
        Intrinsics.checkNotNullParameter(componentID, "componentID");
        if (z) {
            c.LIZIZ(this, b[0], i);
        }
        d.LIZIZ(this, b[1], i2);
        InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && (c1bs0 = (C1BS0) topTabAbility.getTabAbility(C1BS0.class)) != null) {
            c1bs0.YZ0(i2, componentID, function1, z2);
        }
    }
}
