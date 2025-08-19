package com.bytedance.android.livesdk.interactivity.api;

import X.AbstractC1588240rK7;
import X.AbstractC1588420rKP;
import X.C0UVR;
import X.C1587030rIA;
import X.C1587860rJV;
import X.C1588490rKW;
import X.C1588500rKX;
import X.C1588710rKs;
import X.C1589640rMN;
import X.C1594360rTz;
import X.C1606420rnR;
import X.C1627510sLS;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1585630rFu;
import X.InterfaceC1588520rKZ;
import X.InterfaceC1588540rKb;
import X.InterfaceC1588610rKi;
import X.InterfaceC1588880rL9;
import X.InterfaceC1702306eo;
import X.InterfaceC1702406ep;
import X.InterfaceC1702506eq;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageHeatState;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.PublicScreenConfig$ViewBinderType;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.model.PublicScreenHeatState;
import com.bytedance.android.livesdk.interactivity.publicscreen.panel.ChatLikeLinkedHashMap;
import com.bytedance.android.livesdk.interactivity.publicscreen.plugin.featureplugin.PublicScreenFeaturePluginStore;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.live.datacontext.ConstantKt;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class PublicScreenContext extends C1627510sLS implements InterfaceC1585630rFu, Observer<KVData> {
    public static final /* synthetic */ KProperty<Object>[] x;
    public final C951570alE b;
    public final C951570alE c;
    public final C951570alE d;
    public final C951570alE e;
    public final C951570alE f;
    public final C951570alE g;
    public final C951570alE h;
    public final C951570alE i;
    public final C951570alE j;
    public final C951570alE k;
    public final C951570alE l;

    /* renamed from: m, reason: collision with root package name */
    public final C951570alE f6571m;
    public final C951570alE n;
    public final C951570alE o;
    public final C951570alE p;
    public final C951570alE q;
    public final C951570alE r;
    public final C951570alE s;

    /* renamed from: t, reason: collision with root package name */
    public final C951570alE f6572t;
    public final C951570alE u;
    public final C951570alE v;
    public final C951570alE w;

    @Override // X.InterfaceC1585630rFu
    public final InterfaceC1162204Zt<PublicScreenHeatState> IL0() {
        return (InterfaceC1162204Zt) this.f.LIZ(this, x[4]);
    }

    @Override // X.InterfaceC1585630rFu
    public final InterfaceC1588880rL9 LLJI() {
        return Zk1().getValue();
    }

    @Override // X.InterfaceC1585630rFu
    public final InterfaceC1702406ep<InterfaceC1588610rKi> Pz0() {
        return (InterfaceC1702406ep) this.u.LIZ(this, x[19]);
    }

    @Override // X.InterfaceC1585630rFu
    public final InterfaceC1162204Zt<C1594360rTz> S3() {
        return (InterfaceC1162204Zt) this.g.LIZ(this, x[5]);
    }

    public final InterfaceC1702406ep<C1589640rMN> Zk1() {
        return (InterfaceC1702406ep) this.q.LIZ(this, x[15]);
    }

    public final InterfaceC1702306eo<CopyOnWriteArrayList<InterfaceC1588520rKZ>> al1() {
        return (InterfaceC1702306eo) this.n.LIZ(this, x[12]);
    }

    public final InterfaceC1702306eo<ChatLikeLinkedHashMap> bl1() {
        return (InterfaceC1702306eo) this.v.LIZ(this, x[20]);
    }

    public final InterfaceC1702306eo<C1588500rKX> cl1() {
        return (InterfaceC1702306eo) this.p.LIZ(this, x[14]);
    }

    @Override // X.InterfaceC1585630rFu
    public final InterfaceC1702406ep<List<IMessage>> dY() {
        return (InterfaceC1702406ep) this.o.LIZ(this, x[13]);
    }

    @Override // X.InterfaceC1585630rFu
    public final InterfaceC1162204Zt<Boolean> lc() {
        return (InterfaceC1162204Zt) this.l.LIZ(this, x[10]);
    }

    @Override // X.InterfaceC1585630rFu
    public final InterfaceC1162204Zt<Boolean> qQ() {
        return (InterfaceC1162204Zt) this.b.LIZ(this, x[0]);
    }

    @Override // X.InterfaceC1585630rFu
    public final InterfaceC1702406ep<Object> xX() {
        return (InterfaceC1702406ep) this.w.LIZ(this, x[21]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PublicScreenContext.class, "isMessageListEmpty", "isMessageListEmpty()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PublicScreenContext.class, "isHotState", "isHotState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(PublicScreenContext.class, "waitMessageCount", "getWaitMessageCount()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(PublicScreenContext.class, "messageShowDelay", "getMessageShowDelay()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(PublicScreenContext.class, "messageHeat", "getMessageHeat()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(PublicScreenContext.class, "waitMessageState", "getWaitMessageState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(PublicScreenContext.class, "messageHeatState", "getMessageHeatState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(PublicScreenContext.class, "modelFactoryStore", "getModelFactoryStore()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(PublicScreenContext.class, "pinManager", "getPinManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(PublicScreenContext.class, "viewBinderStore", "getViewBinderStore()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(PublicScreenContext.class, "hasChangeOrientation", "getHasChangeOrientation()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(PublicScreenContext.class, "interceptorStore", "getInterceptorStore()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(PublicScreenContext.class, "listeners", "getListeners()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(PublicScreenContext.class, "historyMentionChat", "getHistoryMentionChat()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(PublicScreenContext.class, "repository", "getRepository()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(PublicScreenContext.class, "config", "getConfig()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl16);
        PropertyReference1Impl propertyReference1Impl17 = new PropertyReference1Impl(PublicScreenContext.class, "messageRepoManager", "getMessageRepoManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl17);
        PropertyReference1Impl propertyReference1Impl18 = new PropertyReference1Impl(PublicScreenContext.class, "pluginStore", "getPluginStore()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl18);
        PropertyReference1Impl propertyReference1Impl19 = new PropertyReference1Impl(PublicScreenContext.class, "featurePluginStore", "getFeaturePluginStore()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl19);
        PropertyReference1Impl propertyReference1Impl20 = new PropertyReference1Impl(PublicScreenContext.class, "messageLogicFacade", "getMessageLogicFacade()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl20);
        PropertyReference1Impl propertyReference1Impl21 = new PropertyReference1Impl(PublicScreenContext.class, "localLikeStatusInfoMap", "getLocalLikeStatusInfoMap()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl21);
        PropertyReference1Impl propertyReference1Impl22 = new PropertyReference1Impl(PublicScreenContext.class, "likeEggSyncModel", "getLikeEggSyncModel()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl22);
        x = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16, propertyReference1Impl17, propertyReference1Impl18, propertyReference1Impl19, propertyReference1Impl20, propertyReference1Impl21, propertyReference1Impl22};
    }

    @Override // X.InterfaceC1585630rFu
    public final void Y8(AbstractC1588420rKP messageModel) {
        Intrinsics.checkNotNullParameter(messageModel, "messageModel");
        cl1().getValue().Y8(messageModel);
    }

    public final void dl1(C0UVR plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        ((InterfaceC1588540rKb) ((InterfaceC1702506eq) this.f6572t.LIZ(this, x[18])).getValue()).pZ0(plugin);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            key = kVData.getKey();
        } else {
            key = null;
        }
        if (Intrinsics.areEqual("data_screen_change_status", key)) {
            lc().setValue(Boolean.TRUE);
        }
    }

    public final void tb0(InterfaceC1588520rKZ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        al1().getValue().remove(listener);
    }

    public final void zh0(InterfaceC1588520rKZ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        al1().getValue().add(listener);
    }

    @Override // X.InterfaceC1585630rFu
    public final void OD0(AbstractC1588240rK7 plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        C1588490rKW c1588490rKW = (C1588490rKW) ((InterfaceC1702506eq) this.s.LIZ(this, x[17])).getValue();
        Class<?> uniqueId = plugin.getClass();
        c1588490rKW.getClass();
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        if (!c1588490rKW.c && !c1588490rKW.b.containsKey(uniqueId)) {
            c1588490rKW.b.put(uniqueId, plugin);
            plugin.a = c1588490rKW;
            plugin.LJIILL(c1588490rKW.a);
        }
    }

    public PublicScreenContext(DataCenter dc) {
        Intrinsics.checkNotNullParameter(dc, "dc");
        this.b = C1606420rnR.LIZ(this, Boolean.TRUE, AFLambdaS390S0000000_32.get$arr$(332));
        Boolean bool = Boolean.FALSE;
        this.c = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.d = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.e = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        this.f = C1606420rnR.LIZ(this, PublicScreenHeatState.DEFAULT, AFLambdaS390S0000000_32.get$arr$(332));
        this.g = C1606420rnR.LIZ(this, new C1594360rTz(0), AFLambdaS390S0000000_32.get$arr$(332));
        this.h = C1606420rnR.LIZ(this, PSMessageHeatState.NORMAL, AFLambdaS390S0000000_32.get$arr$(332));
        this.i = ConstantKt.LIZ(this, new C1588710rKs(), AFLambdaS390S0000000_32.get$arr$(328));
        this.j = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        C1588710rKs c1588710rKs = new C1588710rKs();
        c1588710rKs.Yk1(PublicScreenConfig$ViewBinderType.COMMON_TEXT, C1587030rIA.LIZ);
        this.k = ConstantKt.LIZ(this, c1588710rKs, AFLambdaS390S0000000_32.get$arr$(328));
        this.l = C1606420rnR.LIZ(this, bool, new ALambdaS505S0200000_32(dc, this, 146));
        this.f6571m = ConstantKt.LIZ(this, new C1588710rKs(), AFLambdaS390S0000000_32.get$arr$(328));
        this.n = ConstantKt.LIZ(this, new CopyOnWriteArrayList(), AFLambdaS390S0000000_32.get$arr$(235));
        this.o = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.p = ConstantKt.LIZ(this, new C1588500rKX(), AFLambdaS390S0000000_32.get$arr$(328));
        this.q = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.r = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.s = ConstantKt.LIZ(this, new C1588490rKW(this), AFLambdaS390S0000000_32.get$arr$(328));
        this.f6572t = ConstantKt.LIZ(this, new PublicScreenFeaturePluginStore(), AFLambdaS390S0000000_32.get$arr$(328));
        this.u = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.v = ConstantKt.LIZ(this, new ChatLikeLinkedHashMap(C1587860rJV.LIZ.getValue().LIZJ(), 10, 0.75f, true), AFLambdaS390S0000000_32.get$arr$(328));
        this.w = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    }
}
