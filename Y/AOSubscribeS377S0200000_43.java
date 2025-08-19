package Y;

import X.C1148580fsz;
import X.C1148680ft9;
import X.C1486800ogV;
import X.C1757940vjp;
import X.C17A1;
import X.C17A2;
import X.C17A3;
import X.C17AI;
import X.C17AP;
import X.C17MI;
import X.C17NE;
import X.C17NF;
import X.C20868716eg;
import X.C20900016jj;
import X.C20901916k2;
import X.C20936016pX;
import X.C210139175a;
import X.C21092817Zj;
import X.C21092917Zk;
import X.InterfaceC1630620sQT;
import X.InterfaceC20867216eR;
import X.InterfaceC20896516jA;
import X.InterfaceC20996416zH;
import X.InterfaceC212565180i;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.widget.GameHonorEffectWidget;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.behavior.IvPkId;
import com.bytedance.android.live.revlink.impl.behavior.PkPanelType;
import com.bytedance.android.live.revlink.impl.behavior.ToolbarPkIdleHolder;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.link.model.IAnchorLinkmicEntranceInfo;
import com.bytedance.android.livesdk.revenue.datacenter.DataCenterEnvImpl;
import com.bytedance.android.livesdk.revenue.datacenter.LinkDataCenterEnvImpl;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;

/* loaded from: classes39.dex */
public class AOSubscribeS377S0200000_43 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Boolean> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
            case 3:
                subscribe$3(this, observableEmitter);
                break;
            case 4:
                subscribe$4(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$1(AOSubscribeS377S0200000_43 aOSubscribeS377S0200000_43, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        final AObjectS142S0100000_2 aObjectS142S0100000_2 = new AObjectS142S0100000_2(emitter, 54);
        final DataCenterEnvImpl dataCenterEnvImpl = (DataCenterEnvImpl) aOSubscribeS377S0200000_43.l0;
        final KProperty1 kProperty1 = (KProperty1) aOSubscribeS377S0200000_43.l1;
        emitter.setCancellable(new InterfaceC1630620sQT() { // from class: X.17zb
            @Override // X.InterfaceC1630620sQT
            public final void cancel() {
                DataCenterEnvImpl dataCenterEnvImpl2 = dataCenterEnvImpl;
                dataCenterEnvImpl2.LIZ.LIZJ(kProperty1, aObjectS142S0100000_2);
            }
        });
        DataCenterEnvImpl dataCenterEnvImpl2 = (DataCenterEnvImpl) aOSubscribeS377S0200000_43.l0;
        dataCenterEnvImpl2.LIZ.LIZIZ((KProperty1) aOSubscribeS377S0200000_43.l1, aObjectS142S0100000_2);
    }

    public static final void subscribe$2(AOSubscribeS377S0200000_43 aOSubscribeS377S0200000_43, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        final AObjectS142S0100000_2 aObjectS142S0100000_2 = new AObjectS142S0100000_2(emitter, 55);
        final LinkDataCenterEnvImpl linkDataCenterEnvImpl = (LinkDataCenterEnvImpl) aOSubscribeS377S0200000_43.l0;
        final KProperty1 kProperty1 = (KProperty1) aOSubscribeS377S0200000_43.l1;
        emitter.setCancellable(new InterfaceC1630620sQT() { // from class: X.17ze
            @Override // X.InterfaceC1630620sQT
            public final void cancel() {
                LinkDataCenterEnvImpl linkDataCenterEnvImpl2 = linkDataCenterEnvImpl;
                linkDataCenterEnvImpl2.LIZ.LIZJ(kProperty1, aObjectS142S0100000_2);
            }
        });
        LinkDataCenterEnvImpl linkDataCenterEnvImpl2 = (LinkDataCenterEnvImpl) aOSubscribeS377S0200000_43.l0;
        linkDataCenterEnvImpl2.LIZ.LIZIZ((KProperty1) aOSubscribeS377S0200000_43.l1, aObjectS142S0100000_2);
    }

    public static final void subscribe$0(AOSubscribeS377S0200000_43 aOSubscribeS377S0200000_43, ObservableEmitter emitter) {
        boolean z;
        C17NE<?> c17neM8;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C17NF c17nf = (C17NF) aOSubscribeS377S0200000_43.l0;
        if (c17nf.b != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update data ");
            sb.append((Map) aOSubscribeS377S0200000_43.l1);
            ALogger.i("GameHonorEffectWidget", StringBuilderCache.release(sb));
            C17MI c17mi = ((C17NF) aOSubscribeS377S0200000_43.l0).b;
            if (c17mi != null && (c17neM8 = c17mi.m8()) != null) {
                c17neM8.updateData((Map) aOSubscribeS377S0200000_43.l1);
            }
            emitter.onNext(Boolean.TRUE);
            return;
        }
        String value = new SSettingKey<String>() { // from class: X.0Oo0
        }.getValue();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("create LynxView, schema ");
        sb2.append(value);
        ALogger.i("GameHonorEffectWidget", StringBuilderCache.release(sb2));
        if (value != null && value.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        C21092917Zk c21092917Zk = null;
        if (!z) {
            Uri uri = Uri.parse(value);
            C17AI c17ai = (C17AI) C1486800ogV.LIZ(C17AI.class);
            Context context = c17nf.c.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            C21092917Zk c21092917ZkIC0 = c17ai.IC0(context, uri, new ALambdaS916S0100000_32(emitter, (ObservableEmitter<Boolean>) 11));
            if (c21092917ZkIC0 != null) {
                GameHonorEffectWidget gameHonorEffectWidget = c17nf.c;
                c17nf.b = c21092917ZkIC0;
                LayoutParamExtensionsKt.LJIILL(c21092917ZkIC0.d, -1);
                LayoutParamExtensionsKt.LJIIJ(c21092917ZkIC0.d, -1);
                RxUtilKt.LIZIZ(c21092917ZkIC0, gameHonorEffectWidget.a);
                C17NF c17nf2 = (C17NF) aOSubscribeS377S0200000_43.l0;
                Map<String, ? extends Object> map = (Map) aOSubscribeS377S0200000_43.l1;
                UtilityKotlinExtentionsKt.LJJIFFI(c17nf2.a, true);
                c17nf2.a.addView(c21092917ZkIC0.d);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("load data ");
                sb3.append(map);
                ALogger.i("GameHonorEffectWidget", StringBuilderCache.release(sb3));
                C21092817Zj c21092817Zj = c21092917ZkIC0.e;
                if (c21092817Zj != null) {
                    c21092817Zj.LIZ(map);
                }
                c21092917Zk = c21092917ZkIC0;
            }
        }
        c17nf.b = c21092917Zk;
        if (((C17NF) aOSubscribeS377S0200000_43.l0).b != null) {
            return;
        }
        emitter.onNext(Boolean.FALSE);
    }

    public static final void subscribe$3(AOSubscribeS377S0200000_43 aOSubscribeS377S0200000_43, ObservableEmitter emitter) {
        String strLIZ;
        IAnchorLinkmicEntranceInfo iAnchorLinkmicEntranceInfoLIZJ;
        IImageModel leadPkImage;
        C17AP c17apLJII;
        Function0 function0 = (Function0) aOSubscribeS377S0200000_43.l0;
        ToolbarPkIdleHolder toolbarPkIdleHolder = (ToolbarPkIdleHolder) aOSubscribeS377S0200000_43.l1;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        function0.invoke();
        final C17A3 c17a3 = toolbarPkIdleHolder.LIZIZ;
        IvPkId ivPkId = IvPkId.BAK;
        final AObjectS521S0100000_43 aObjectS521S0100000_43 = new AObjectS521S0100000_43(toolbarPkIdleHolder, 221);
        final AObjectS521S0100000_43 aObjectS521S0100000_432 = new AObjectS521S0100000_43(toolbarPkIdleHolder, 222);
        final AObjectS520S0100000_42 aObjectS520S0100000_42 = new AObjectS520S0100000_42(emitter, 1);
        c17a3.getClass();
        Intrinsics.checkNotNullParameter(ivPkId, "ivPkId");
        InterfaceC212565180i interfaceC212565180i = new InterfaceC212565180i() { // from class: X.17AB
            @Override // X.InterfaceC212565180i
            public final void LIZ() {
                c17a3.LIZIZ(0.0f);
            }

            @Override // X.InterfaceC212565180i
            public final void LIZIZ() {
                aObjectS520S0100000_42.invoke();
            }

            @Override // X.InterfaceC212565180i
            public final void LIZLLL() {
                aObjectS521S0100000_432.invoke();
            }

            @Override // X.InterfaceC212565180i
            public final void LIZJ() {
                c17a3.LIZ.LJFF();
                c17a3.LIZIZ(1.0f);
                aObjectS521S0100000_43.invoke();
            }
        };
        c17a3.LIZIZ.getClass();
        if (C17A1.LJIIIZ() && (iAnchorLinkmicEntranceInfoLIZJ = C17A1.LIZJ()) != null && (leadPkImage = iAnchorLinkmicEntranceInfoLIZJ.getLeadPkImage()) != null) {
            C17A2 c17a2LIZ = c17a3.LIZ();
            if (c17a2LIZ != null) {
                c17a2LIZ.LJIIIZ();
            }
            C17A2 c17a2LIZ2 = c17a3.LIZ();
            if (c17a2LIZ2 != null && (c17apLJII = c17a2LIZ2.LJII(leadPkImage, interfaceC212565180i)) != null) {
                toolbarPkIdleHolder.LJ.add(c17apLJII);
            }
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        c1148680ft9.LIZ("flash_type", "pk_implication");
        C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI == null || (strLIZ = c20900016jjLJJJJZI.LIZ()) == null) {
            strLIZ = "";
        }
        c1148680ft9.LIZ("anchor_connect_status", strLIZ);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_interact_icon_change_flash_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static final void subscribe$4(AOSubscribeS377S0200000_43 aOSubscribeS377S0200000_43, ObservableEmitter emitter) {
        NextLiveData<String> nextLiveDataCt0;
        NextLiveData<Integer> nextLiveDataMV;
        int i;
        PkPanelType pkPanelType = (PkPanelType) aOSubscribeS377S0200000_43.l0;
        ToolbarPkIdleHolder toolbarPkIdleHolder = (ToolbarPkIdleHolder) aOSubscribeS377S0200000_43.l1;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataMV = interfaceC20896516jALIZ.MV()) != null) {
            if (pkPanelType == PkPanelType.PK) {
                i = 2;
            } else {
                i = 1;
            }
            nextLiveDataMV.setValue(i);
        }
        InterfaceC20996416zH interfaceC20996416zHLIZ = C210139175a.LIZ();
        toolbarPkIdleHolder.LIZ.getClass();
        interfaceC20996416zHLIZ.LJIIIIZZ(C17A1.LJ(pkPanelType));
        InterfaceC20896516jA interfaceC20896516jALIZ2 = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ2 != null && (nextLiveDataCt0 = interfaceC20896516jALIZ2.Ct0()) != null) {
            toolbarPkIdleHolder.LIZ.getClass();
            nextLiveDataCt0.setValue(C17A1.LJFF(pkPanelType));
        }
        toolbarPkIdleHolder.LIZLLL(pkPanelType, IvPkId.MAIN, false);
        Observable observableJust = Observable.just(1);
        C1757940vjp c1757940vjp = ToolbarPkIdleHolder.LJI;
        c1757940vjp.getClass();
        toolbarPkIdleHolder.LJ.add(observableJust.delay(ToolbarPkIdleHolder.LJII.getValue(c1757940vjp, C1757940vjp.LIZ[0]).longValue(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Object) new AObjectS331S0100000_42(emitter, 15), 117)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AOSubscribeS377S0200000_43(Object obj, C17NF c17nf, Map<String, ? extends Object> map) {
        this.$t = map;
        this.l0 = obj;
        this.l1 = c17nf;
    }
}
