package com.bytedance.android.live.profit.redpacket;

import X.C1486800ogV;
import X.C1588280rKB;
import X.C1641000shD;
import X.C1641610siC;
import X.C17AI;
import X.C17MI;
import X.C17NE;
import X.C17NL;
import X.C17NM;
import X.C17NN;
import X.C17PU;
import X.C17R6;
import X.C17RI;
import X.C17RK;
import X.C17RL;
import X.C17RM;
import X.C17RP;
import X.C17S1;
import X.C17SK;
import X.C17ST;
import X.C21092817Zj;
import X.C21092917Zk;
import X.C21198317qk;
import X.C21248617yr;
import X.InterfaceC1486810ogW;
import X.InterfaceC1642330sjM;
import X.InterfaceC21071517Re;
import X.InterfaceC21093617Zr;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS130S0100000_43;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.redpacket.RedpacketClientIconModel;
import com.bytedance.android.live.revenue.platform.container.api.CenterServiceType;
import com.bytedance.android.live.revenue.platform.hybrid.api.shareview.LoadFailCode;
import com.bytedance.android.livesdk.revenue.sti.RevStiElementType;
import com.bytedance.android.livesdk.revenue.user.RevVcdAuthorizationSource;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class RedpacketClientIconModel extends C17S1<C17RL> {

    /* renamed from: m, reason: collision with root package name */
    public static final boolean f6057m = ((Boolean) C17ST.LJIIZILJ.getValue(null, C17ST.LIZ[15])).booleanValue();
    public final InterfaceC21093617Zr f;
    public final InterfaceC1642330sjM g;
    public final LuckyBoxClientService h;
    public boolean i;
    public C17MI j;
    public C17MI k;
    public C17NL l;

    @Override // X.C17S1
    public final void LJJII() {
        LuckyBoxClientService luckyBoxClientService = this.h;
        luckyBoxClientService.getClass();
        luckyBoxClientService.b = this;
        Iterator it = ((ArrayList) luckyBoxClientService.a).iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(this);
        }
        ((ArrayList) luckyBoxClientService.a).clear();
        Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(C1588280rKB.class).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 230), 133));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        LJIJI(disposableSubscribe);
    }

    @Override // X.C17S1, com.bytedance.android.livesdk.revenue.sti.IRevIconModel
    public final void onDestroy() {
        String simpleName;
        View viewMd;
        ALogger.i("RedpacketClientIconModel", "RedpacketClientIconModel.onDestroy");
        C17MI c17mi = this.j;
        if (c17mi != null) {
            c17mi.dispose();
        }
        C17MI c17mi2 = this.k;
        if (c17mi2 != null) {
            c17mi2.dispose();
        }
        C17NL c17nl = this.l;
        if (c17nl != null) {
            c17nl.LIZJ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shortTouchCard ");
        C17MI c17mi3 = this.j;
        if (c17mi3 != null && (viewMd = c17mi3.Md()) != null) {
            simpleName = viewMd.getClass().getSimpleName();
        } else {
            simpleName = null;
        }
        sb.append(simpleName);
        ALogger.i("RedpacketClientIconModel", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.livesdk.revenue.sti.IRevIconModel
    public final void onClick() {
        LJIJI(RxUtilKt.LJIIJJI(RedPacketApiDataSource.LIZ(this.g.getRoom()), "RedpacketClientIconModel", AFLambdaS402S0000000_43.get$arr$(17)));
        if (!((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).isLogin()) {
            ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).i1(getContext(), AFLambdaS388S0000000_30.get$arr$(253));
        } else {
            if (LJJIIJ(false)) {
                ((C17RI) this.f.LJIIJ(Reflection.getOrCreateKotlinClass(C17RI.class), CenterServiceType.BUSINESS_SERVICE)).openGrabLuckyBoxView();
                return;
            }
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            LJIJI(RxUtilKt.LJIIJJI(new C17PU((FragmentActivity) context).LIZ(RevVcdAuthorizationSource.RedPacketRush), "RedpacketClientIconModel", new ALambdaS927S0100000_43(this, 232)));
        }
    }

    @Override // X.C17S1, com.bytedance.android.livesdk.revenue.sti.IRevIconModel
    public final void LJIJ(int i) {
        if (i == 1) {
            C17SK c17sk = (C17SK) C21248617yr.LIZLLL(C17SK.class);
            c17sk.setTempStatus(1);
            this.h.c.onNext(c17sk);
        }
    }

    public final boolean LJJIIJ(boolean z) {
        IBaseUser owner;
        if (!C1641000shD.LIZ() || C17R6.LIZJ() == null || !C17R6.LIZJ().LIZJ() || (owner = this.g.getRoom().getOwner()) == null || !owner.isVcdAdversaryContentAuthorized()) {
            return false;
        }
        if (!((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().isVcdAdversaryContentAuthorized() && !this.i && z) {
            C21198317qk.LIZLLL(C17R6.LIZJ().LIZIZ());
            this.i = true;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.revenue.sti.IRevIconModel
    public final InterfaceC21071517Re LJIIIIZZ(Object obj) {
        final C17RL state = (C17RL) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        if (!(state instanceof C17RK)) {
            return null;
        }
        InterfaceC21071517Re interfaceC21071517ReLJIIIZ = LJIIIZ(C17RP.class);
        final C17RP c17rp = (C17RP) interfaceC21071517ReLJIIIZ;
        c17rp.setRotated(Boolean.FALSE);
        c17rp.setResizeContentView(Boolean.TRUE);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ReadOnlyProperty readOnlyProperty = C17ST.LJIJ;
        KProperty<?>[] kPropertyArr = C17ST.LIZ;
        if (!((Boolean) readOnlyProperty.getValue(null, kPropertyArr[16])).booleanValue()) {
            LJJIIJZLJL(jCurrentTimeMillis, this, state, c17rp);
            return interfaceC21071517ReLJIIIZ;
        }
        C17NL c17nl = new C17NL(getContext());
        c17rp.setContentView(c17nl.LIZIZ);
        View contentView = c17rp.getContentView();
        if (contentView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(contentView, new ACListenerS40S0100000_2(this, 488));
        }
        Uri uri = Uri.parse((String) C17ST.LJIILJJIL.getValue(null, kPropertyArr[12]));
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        c17nl.LIZ(new C17NM(uri, MapsKt__MapsKt.mapOf(TuplesKt.to("timestamp", String.valueOf(jCurrentTimeMillis)), TuplesKt.to("data", ((C17RK) state).LIZJ)), new C17NN() { // from class: X.17RH
            @Override // X.C17NN
            public final void LIZ() {
            }

            @Override // X.C17NN
            public final void LIZLLL() {
            }

            @Override // X.C17NN
            public final void onFallback() {
            }

            @Override // X.C17NN
            public final void LIZJ(C17RU sharer) {
                Intrinsics.checkNotNullParameter(sharer, "sharer");
            }

            @Override // X.C17NN
            public final void LIZIZ(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                RedpacketClientIconModel.LJJIIJZLJL(jCurrentTimeMillis, this, state, c17rp);
            }

            @Override // X.C17NN
            public final void LJ(LoadFailCode code, String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(code, "code");
            }
        }, true, 16));
        this.l = c17nl;
        return interfaceC21071517ReLJIIIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00ed A[Catch: Exception -> 0x0145, TryCatch #0 {Exception -> 0x0145, blocks: (B:15:0x0064, B:17:0x0082, B:18:0x008e, B:21:0x00a8, B:22:0x00b1, B:24:0x00bb, B:25:0x00bf, B:27:0x00c5, B:31:0x00d3, B:33:0x00d9, B:38:0x00f3, B:40:0x0113, B:42:0x0119, B:43:0x011d, B:45:0x0123, B:47:0x0141, B:34:0x00e0, B:36:0x00e6, B:37:0x00ed), top: B:68:0x0064 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0123 A[Catch: Exception -> 0x0145, TryCatch #0 {Exception -> 0x0145, blocks: (B:15:0x0064, B:17:0x0082, B:18:0x008e, B:21:0x00a8, B:22:0x00b1, B:24:0x00bb, B:25:0x00bf, B:27:0x00c5, B:31:0x00d3, B:33:0x00d9, B:38:0x00f3, B:40:0x0113, B:42:0x0119, B:43:0x011d, B:45:0x0123, B:47:0x0141, B:34:0x00e0, B:36:0x00e6, B:37:0x00ed), top: B:68:0x0064 }] */
    @Override // com.bytedance.android.livesdk.revenue.sti.IRevIconModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1627830sLy LJIJJ(java.lang.Object r12, java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 535
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profit.redpacket.RedpacketClientIconModel.LJIJJ(java.lang.Object, java.lang.Object):X.0sLy");
    }

    @Override // com.bytedance.android.livesdk.revenue.sti.IRevIconModel
    public final void LJJIFFI(Object obj, Object curState, InterfaceC21071517Re interfaceC21071517Re) {
        Intrinsics.checkNotNullParameter(curState, "curState");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedpacketClientIconModel(InterfaceC21093617Zr rpcService, InterfaceC1642330sjM roomDataService, LuckyBoxClientService clientService) {
        super(C17RM.LIZ, RevStiElementType.RegularLuckyBox.getTypeId());
        Intrinsics.checkNotNullParameter(rpcService, "rpcService");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(clientService, "clientService");
        this.f = rpcService;
        this.g = roomDataService;
        this.h = clientService;
        new PropertyOwner(Unit.INSTANCE);
    }

    public static final void LJJIIJZLJL(long j, RedpacketClientIconModel redpacketClientIconModel, C17RL c17rl, C17RP c17rp) {
        C21092917Zk c21092917Zk = null;
        C1641610siC c1641610siC = new C1641610siC((String) C17ST.LJIILIIL.getValue(null, C17ST.LIZ[11]));
        c1641610siC.LIZLLL("url").LIZIZ("timestamp", String.valueOf(j));
        C21092917Zk c21092917ZkIC0 = ((C17AI) C1486800ogV.LIZ(C17AI.class)).IC0(redpacketClientIconModel.getContext(), c1641610siC.LIZJ(), AFLambdaS402S0000000_43.get$arr$(73));
        if (c21092917ZkIC0 != null) {
            String str = ((C17RK) c17rl).LIZIZ;
            C17NE<View> c17neM8 = c21092917ZkIC0.m8();
            if (c17neM8 != null) {
                c17neM8.updateGlobalProps(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("data_from_native", str)));
            }
            c17rp.setContentView(c21092917ZkIC0.d);
            View contentView = c17rp.getContentView();
            if (contentView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(contentView, new ACListenerS40S0100000_2(redpacketClientIconModel, 484));
            }
            C21092817Zj c21092817Zj = c21092917ZkIC0.e;
            if (c21092817Zj != null) {
                c21092817Zj.load(null, null);
            }
            c21092917Zk = c21092917ZkIC0;
        }
        redpacketClientIconModel.j = c21092917Zk;
    }
}
