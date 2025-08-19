package com.bytedance.android.live.revlink.impl.multianchor.match;

import X.AbstractC20964916uC;
import X.C0AHR;
import X.C0AX5;
import X.C0AYM;
import X.C0QIV;
import X.C1408090mdY;
import X.C1486680ogJ;
import X.C1486800ogV;
import X.C14OD;
import X.C15979067i;
import X.C1614380s0H;
import X.C1621630sBy;
import X.C1631590sS2;
import X.C1637570sbg;
import X.C1639270seQ;
import X.C183P;
import X.C183Q;
import X.C1990107k8;
import X.C20868716eg;
import X.C20871516f8;
import X.C20877616g7;
import X.C20878916gK;
import X.C20881216gh;
import X.C20881916go;
import X.C20887516hi;
import X.C20900116jk;
import X.C20901916k2;
import X.C20902216k5;
import X.C20902916kC;
import X.C20903316kG;
import X.C20926216nx;
import X.C20934316pG;
import X.C20939416q5;
import X.C20939916qA;
import X.C20948816rb;
import X.C20951416s1;
import X.C20954616sX;
import X.C20954716sY;
import X.C20964416u7;
import X.C20964516u8;
import X.C20965016uD;
import X.C20965116uE;
import X.C20965316uG;
import X.C20981116wo;
import X.C20982016wx;
import X.C20983016x7;
import X.C20986916xk;
import X.C210137174y;
import X.C21198317qk;
import X.C21223317um;
import X.C21248617yr;
import X.C2482709hO;
import X.C2482809hP;
import X.C268230AWk;
import X.C270180Abd;
import X.C658270Pl8;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1419010mvA;
import X.InterfaceC1487320ohL;
import X.InterfaceC15980067j;
import X.InterfaceC1616790s4A;
import X.InterfaceC1641590siA;
import X.InterfaceC1642330sjM;
import X.InterfaceC1647280srL;
import X.InterfaceC20887716hk;
import X.InterfaceC20896516jA;
import X.InterfaceC20901816k1;
import X.InterfaceC20906416kl;
import X.InterfaceC20907116ks;
import X.InterfaceC20919816mv;
import X.InterfaceC20920216mz;
import X.InterfaceC20938116ps;
import X.InterfaceC20941316qO;
import X.InterfaceC20961816th;
import X.InterfaceC20964616u9;
import X.InterfaceC20983116x8;
import X.InterfaceC20983416xB;
import X.InterfaceC20983916xG;
import X.InterfaceC20984116xI;
import X.InterfaceC20984416xL;
import X.InterfaceC20984616xN;
import X.InterfaceC210069172i;
import X.InterfaceC210086172z;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS14S0102000_43;
import Y.AObjectS180S0100000_43;
import Y.AObjectS204S0200000_43;
import Y.AObjectS25S0210000_43;
import Y.AObjectS332S0100000_43;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.aio.impl.AutoMatchService;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.live.revlink.impl.model.BizType;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.pk.MultiAnchorRandomLinkMatchingDialog;
import com.bytedance.android.live.revlink.impl.pk.service.RingDrawable;
import com.bytedance.android.live.revlink.impl.pk.service.ToolBarPic;
import com.bytedance.android.live.revlink.impl.pk.utils.AutoMatchSource;
import com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkAutoMatchDataContext;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IAutoMatchPreviewUser;
import com.bytedance.android.livesdk.link.model.IBattleAttachedInfo;
import com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra;
import com.bytedance.android.livesdk.link.model.IBattleMultiMatchMessage;
import com.bytedance.android.livesdk.link.model.IClientAttachedInfo;
import com.bytedance.android.livesdk.link.model.ILinkAutoMatchModel;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.IRecommendAutoMatchInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class MultiPkMatchWidget extends LiveWidget implements InterfaceC20964616u9, InterfaceC20983116x8 {
    public final CompositeDisposable a = new CompositeDisposable();
    public Disposable b;
    public Disposable c;
    public Disposable d;
    public int e;
    public boolean f;
    public C20981116wo g;
    public C20881916go h;
    public final String i;
    public boolean j;
    public final InterfaceC20920216mz k;
    public MultiAnchorRandomLinkMatchingDialog l;

    /* renamed from: m, reason: collision with root package name */
    public final C20951416s1 f6098m;
    public final AObjectS180S0100000_43 n;
    public final AObjectS180S0100000_43 o;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC20964616u9
    public final boolean Wa() {
        return this.j;
    }

    @Override // X.InterfaceC20964616u9
    public final long E4() {
        C20981116wo c20981116wo = this.g;
        if (c20981116wo != null) {
            return c20981116wo.LJIIL;
        }
        return 0L;
    }

    @Override // X.InterfaceC20983116x8
    public final void Q1() {
        if (Jg() instanceof C20965316uG) {
            return;
        }
        Ig();
    }

    @Override // X.InterfaceC20964616u9
    public final long Qd() {
        C20981116wo c20981116wo = this.g;
        if (c20981116wo != null) {
            return c20981116wo.LJIIJJI;
        }
        return 0L;
    }

    @Override // X.InterfaceC20964616u9
    public final ArrayList<InterfaceC20983116x8> getListeners() {
        C20981116wo c20981116wo = this.g;
        if (c20981116wo != null) {
            return c20981116wo.LJIIJ;
        }
        return null;
    }

    @Override // X.InterfaceC20964616u9
    public final boolean isMatching() {
        C20981116wo c20981116wo = this.g;
        if (c20981116wo != null) {
            return c20981116wo.LJIIJ();
        }
        return false;
    }

    public final AbstractC20964916uC Jg() {
        InterfaceC1162204Zt<AbstractC20964916uC> interfaceC1162204ZtCl1;
        AbstractC20964916uC value;
        C20881916go c20881916go = this.h;
        if (c20881916go == null || (interfaceC1162204ZtCl1 = c20881916go.cl1()) == null || (value = interfaceC1162204ZtCl1.getValue()) == null) {
            return new C20871516f8();
        }
        return value;
    }

    @Override // X.InterfaceC20964616u9
    public final void S2() {
        MultiAnchorRandomLinkMatchingDialog multiAnchorRandomLinkMatchingDialog = this.l;
        if (multiAnchorRandomLinkMatchingDialog != null && multiAnchorRandomLinkMatchingDialog.isShowing()) {
            return;
        }
        MultiAnchorRandomLinkMatchingDialog multiAnchorRandomLinkMatchingDialog2 = new MultiAnchorRandomLinkMatchingDialog();
        this.l = multiAnchorRandomLinkMatchingDialog2;
        C1408090mdY.LIZ(this.context, multiAnchorRandomLinkMatchingDialog2);
    }

    @Override // X.InterfaceC20964616u9
    public final boolean be() {
        C20981116wo c20981116wo = this.g;
        if (c20981116wo == null || !c20981116wo.LJIIJ() || !C20964416u7.LJI(Jg().LIZIZ)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC20964616u9
    public final InterfaceC20984416xL y5() {
        InterfaceC1162704Zy<InterfaceC20984416xL> interfaceC1162704ZyFl1;
        C20881916go c20881916go = this.h;
        if (c20881916go != null && (interfaceC1162704ZyFl1 = c20881916go.fl1()) != null) {
            return interfaceC1162704ZyFl1.getValue();
        }
        return null;
    }

    @Override // X.InterfaceC20964616u9
    public final boolean I6() {
        C20981116wo c20981116wo = this.g;
        if ((c20981116wo == null || !c20981116wo.LJIIJ() || !C20964416u7.LIZLLL(Jg().LIZIZ)) && !(Jg() instanceof C20965316uG)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC20964616u9
    public final Map<String, String> getLogMap() {
        String value;
        String traceID;
        String str;
        InterfaceC1162704Zy<String> interfaceC1162704ZyAl1;
        HashMap map = new HashMap();
        C268230AWk c268230AWk = IBattleAttachedInfo.Companion;
        C20881916go c20881916go = this.h;
        if (c20881916go != null && (interfaceC1162704ZyAl1 = c20881916go.al1()) != null) {
            value = interfaceC1162704ZyAl1.getValue();
        } else {
            value = null;
        }
        IBattleAttachedInfo iBattleAttachedInfoLJ = C20948816rb.LJ(c268230AWk, value);
        if (iBattleAttachedInfoLJ == null || (traceID = iBattleAttachedInfoLJ.getTraceID()) == null) {
            traceID = "";
        }
        map.put("request_id", traceID);
        C20981116wo c20981116wo = this.g;
        if (c20981116wo != null && c20981116wo.LJIILIIL) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("if_strategy_invite", str);
        return map;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.16s1] */
    public MultiPkMatchWidget() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(C14OD.LIZ);
        sb.append("/obj/live-android/ttlive_anim_pk_random_point.webp");
        this.i = StringBuilderCache.release(sb);
        this.k = C20901916k2.LIZ();
        this.f6098m = new C20934316pG() { // from class: X.16s1
            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void x0(C20987116xm params, Throwable th, long j, AbstractC20957716t2 abstractC20957716t2) {
                Intrinsics.checkNotNullParameter(params, "params");
                C20981116wo c20981116wo = this.a.g;
                if (c20981116wo != null) {
                    c20981116wo.LIZLLL();
                }
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void Ub(C20986916xk params, Throwable th, long j, C20960016tP c20960016tP) {
                Intrinsics.checkNotNullParameter(params, "params");
                if (C20964416u7.LJ(params.LJ) && params.LJIILIIL == 2) {
                    this.a.j = false;
                }
                C20981116wo c20981116wo = this.a.g;
                if (c20981116wo != null) {
                    c20981116wo.LIZLLL();
                }
            }
        };
        this.n = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 110);
        this.o = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 111);
    }

    public final void Ig() {
        int iLIZJ;
        InterfaceC20983416xB interfaceC20983416xBLJJL;
        InterfaceC20983416xB interfaceC20983416xBLJJL2;
        C21223317um.LJ("ttlive_anchor_link_match", "clearMatchingStatus", null);
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.c;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        Disposable disposable3 = this.d;
        if (disposable3 != null) {
            disposable3.dispose();
        }
        InterfaceC20983416xB interfaceC20983416xBLJJL3 = C20901916k2.LJJL();
        if (interfaceC20983416xBLJJL3 != null) {
            interfaceC20983416xBLJJL3.z3(!C20982016wx.LIZJ());
        }
        InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
        if (interfaceC20887716hkLJIILIIL != null) {
            iLIZJ = interfaceC20887716hkLJIILIIL.LIZJ();
        } else {
            iLIZJ = 0;
        }
        if (C270180Abd.LIZ(iLIZJ, 64) && (interfaceC20983416xBLJJL2 = C20901916k2.LJJL()) != null) {
            interfaceC20983416xBLJJL2.onMultiAnchorStateChange(2);
        }
        if (this.f) {
            InterfaceC20983416xB interfaceC20983416xBLJJL4 = C20901916k2.LJJL();
            if (interfaceC20983416xBLJJL4 != null) {
                interfaceC20983416xBLJJL4.LIZJ();
            }
            this.f = false;
        }
        InterfaceC20887716hk interfaceC20887716hkLJIILIIL2 = C20901916k2.LJIILIIL();
        if (interfaceC20887716hkLJIILIIL2 != null && interfaceC20887716hkLJIILIIL2.LJLJJLL(4) && (interfaceC20983416xBLJJL = C20901916k2.LJJL()) != null) {
            interfaceC20983416xBLJJL.LJJI(5);
        }
        this.j = false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        MutableLiveData mutableLiveDataCg;
        super.onDestroy();
        C20981116wo c20981116wo = this.g;
        if (c20981116wo != null) {
            c20981116wo.LJIIJ.clear();
            c20981116wo.LJI.dispose();
            Disposable disposable = c20981116wo.LJII;
            if (disposable != null) {
                disposable.dispose();
            }
            Disposable disposable2 = c20981116wo.LJIIIIZZ;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            Disposable disposable3 = c20981116wo.LJIIIZ;
            if (disposable3 != null) {
                disposable3.dispose();
            }
        }
        this.a.dispose();
        InterfaceC20920216mz interfaceC20920216mz = this.k;
        if (interfaceC20920216mz != null) {
            interfaceC20920216mz.tG0(7, this.f6098m);
        }
        InterfaceC20920216mz interfaceC20920216mz2 = this.k;
        if (interfaceC20920216mz2 != null && (mutableLiveDataCg = interfaceC20920216mz2.Cg()) != null) {
            mutableLiveDataCg.removeObserver(this.o);
        }
        Ig();
        InterfaceC1647280srL pkService = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getPkService();
        if (pkService != null) {
            pkService.LJIIJJI(this.n);
        }
    }

    @Override // X.InterfaceC20964616u9
    public final void K2() {
        if (Jg().LIZJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("speedUpMatch: already speedingUp, ");
            sb.append(Jg());
            C21223317um.LJ("ttlive_anchor_link_match", StringBuilderCache.release(sb), null);
            return;
        }
        C20981116wo c20981116wo = this.g;
        if (c20981116wo != null) {
            if (C20954616sX.LIZ) {
                JSONObject jSONObject = new JSONObject();
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC210086172z.class);
                if (objLJFF != null) {
                    ((InterfaceC210086172z) objLJFF).sendEventToAllJsBridges("H5_didTapSpeedUp", jSONObject);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.hybrid.api.ICommonHybridService");
                }
            }
            c20981116wo.LJIILJJIL(new C20965016uD(c20981116wo.LJI().LIZIZ, c20981116wo.LJI().LJ));
            c20981116wo.LJIIL = System.currentTimeMillis();
            long jLongValue = c20981116wo.LIZ.bl1().getValue().longValue();
            InterfaceC20984416xL value = c20981116wo.LIZ.fl1().getValue();
            if (value != null) {
                Long lValueOf = Long.valueOf(value.getAccelerateLimit());
                if (lValueOf.longValue() > 0) {
                    long jLongValue2 = lValueOf.longValue();
                    c20981116wo.LIZJ(Math.max(jLongValue + jLongValue2, jLongValue2), "speedUp");
                }
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        NextLiveData<C20881216gh> nextLiveDataSk1;
        Observable observableLIZ;
        Disposable disposableSubscribe;
        MutableLiveData mutableLiveDataCg;
        Disposable disposableSubscribe2;
        Observable observableI91;
        Disposable disposableSubscribe3;
        Disposable disposableSubscribe4;
        Disposable disposableSubscribe5;
        super.onCreate();
        Pair pairLIZ = C183P.LIZ(MultiPkMatchWidget$onCreate$pair$1.INSTANCE);
        C20881916go c20881916go = (C20881916go) pairLIZ.getFirst();
        c20881916go.gl1().LIZLLL(this);
        C183Q.LIZ(Reflection.getOrCreateKotlinClass(C20881916go.class), c20881916go);
        this.a.add((Disposable) pairLIZ.getSecond());
        this.h = c20881916go;
        InterfaceC15980067j.LJJLIL.getClass();
        C20981116wo c20981116wo = new C20981116wo(c20881916go, (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class), C20901916k2.LJIIJ(), (InterfaceC1641590siA) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1641590siA.class), C20901916k2.LJIIIIZZ());
        this.g = c20981116wo;
        c20981116wo.LJIIJ.add(this);
        C20981116wo c20981116wo2 = this.g;
        if (c20981116wo2 != null) {
            InterfaceC1641590siA interfaceC1641590siA = c20981116wo2.LIZLLL;
            if (interfaceC1641590siA != null) {
                C2482709hO c2482709hO = C2482709hO.LJFF;
                Lazy lazy = C2482809hP.LIZ;
                Intrinsics.checkNotNullParameter(c2482709hO, "<this>");
                Observable observableI912 = interfaceC1641590siA.i91((C0AHR) C2482809hP.LJIIL.getValue(), false, null);
                if (observableI912 != null && (disposableSubscribe5 = observableI912.subscribe(new AConsumerS130S0100000_43((Function1) new MultiPkMatchManager$attach$1(c20981116wo2), 657))) != null) {
                    c20981116wo2.LIZIZ(disposableSubscribe5);
                }
            }
            InterfaceC1641590siA interfaceC1641590siA2 = c20981116wo2.LIZLLL;
            if (interfaceC1641590siA2 != null) {
                C2482709hO c2482709hO2 = C2482709hO.LJFF;
                Lazy lazy2 = C2482809hP.LIZ;
                Intrinsics.checkNotNullParameter(c2482709hO2, "<this>");
                Observable observableI913 = interfaceC1641590siA2.i91((C0AHR) C2482809hP.LJIJJLI.getValue(), false, null);
                if (observableI913 != null && (disposableSubscribe4 = observableI913.subscribe(new AConsumerS130S0100000_43((Function1) new MultiPkMatchManager$attach$2(c20981116wo2), 658))) != null) {
                    c20981116wo2.LIZIZ(disposableSubscribe4);
                }
            }
            InterfaceC1641590siA interfaceC1641590siA3 = c20981116wo2.LIZLLL;
            if (interfaceC1641590siA3 != null && (observableI91 = interfaceC1641590siA3.i91(C2482809hP.LIZ(C2482709hO.LJFF), false, null)) != null && (disposableSubscribe3 = observableI91.subscribe(new AConsumerS130S0100000_43((Function1) new MultiPkMatchManager$attach$3(c20981116wo2), 659))) != null) {
                c20981116wo2.LIZIZ(disposableSubscribe3);
            }
            InterfaceC1641590siA interfaceC1641590siA4 = c20981116wo2.LIZLLL;
            if (interfaceC1641590siA4 != null) {
                C2482709hO c2482709hO3 = C2482709hO.LJFF;
                Lazy lazy3 = C2482809hP.LIZ;
                Intrinsics.checkNotNullParameter(c2482709hO3, "<this>");
                Observable observableI914 = interfaceC1641590siA4.i91((C0AHR) C2482809hP.LJIL.getValue(), false, null);
                if (observableI914 != null && (disposableSubscribe2 = observableI914.subscribe(new AConsumerS130S0100000_43((Function1) new MultiPkMatchManager$attach$4(c20981116wo2), 660))) != null) {
                    c20981116wo2.LIZIZ(disposableSubscribe2);
                }
            }
        }
        InterfaceC20920216mz interfaceC20920216mz = this.k;
        if (interfaceC20920216mz != null) {
            interfaceC20920216mz.gx0(7, this.f6098m);
        }
        InterfaceC20920216mz interfaceC20920216mz2 = this.k;
        if (interfaceC20920216mz2 != null && (mutableLiveDataCg = interfaceC20920216mz2.Cg()) != null) {
            mutableLiveDataCg.observeForever(this.o);
        }
        ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getPkService().LJIILL(this.n);
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataSk1 = interfaceC20896516jALIZ.sk1()) != null && (observableLIZ = C1614380s0H.LIZ(nextLiveDataSk1)) != null && (disposableSubscribe = observableLIZ.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 344), 650))) != null) {
            this.a.add(disposableSubscribe);
        }
    }

    @Override // X.InterfaceC20983116x8
    public final void F6(IBattleMultiMatchMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        C21223317um.LJ("ttlive_anchor_link_match", "MatchWidget onPassiveMatchEnd", null);
        Ig();
    }

    @Override // X.InterfaceC20964616u9
    public final void M6(IRecommendAutoMatchInfo autoMatchInfo) {
        InterfaceC1162704Zy<InterfaceC20984416xL> interfaceC1162704ZyFl1;
        Intrinsics.checkNotNullParameter(autoMatchInfo, "autoMatchInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update self ");
        sb.append(C20983016x7.LIZIZ(autoMatchInfo));
        sb.append(" status=");
        sb.append(Jg());
        C21223317um.LJ("ttlive_anchor_link_match", StringBuilderCache.release(sb), null);
        C20881916go c20881916go = this.h;
        if (c20881916go != null && (interfaceC1162704ZyFl1 = c20881916go.fl1()) != null) {
            interfaceC1162704ZyFl1.setValue(autoMatchInfo);
        }
    }

    @Override // X.InterfaceC20983116x8
    public final void H3(IBattleMultiMatchMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        C21223317um.LJ("ttlive_anchor_link_match", "MatchWidget onPassiveMatchStart", null);
        ILinkAutoMatchModel iLinkAutoMatchModel = (ILinkAutoMatchModel) ((FlexModel) C21248617yr.LIZLLL(ILinkAutoMatchModel.class));
        List<IBattleMultiMatchMessage.IPreviewUser> previewUsers = message.getPreviewUsers();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(previewUsers, 10));
        for (IBattleMultiMatchMessage.IPreviewUser iPreviewUser : previewUsers) {
            IAutoMatchPreviewUser iAutoMatchPreviewUser = (IAutoMatchPreviewUser) ((FlexModel) C21248617yr.LIZLLL(IAutoMatchPreviewUser.class));
            iAutoMatchPreviewUser.setNickName(iPreviewUser.getNickName());
            iAutoMatchPreviewUser.setAvatar(iPreviewUser.getAvatar());
            arrayList.add(iAutoMatchPreviewUser);
        }
        iLinkAutoMatchModel.setPreviewUserList(arrayList);
        Kg(iLinkAutoMatchModel);
        A8(null);
        InterfaceC20906416kl interfaceC20906416klLJJIFFI = C20901916k2.LJJIFFI();
        if (interfaceC20906416klLJJIFFI != null) {
            interfaceC20906416klLJJIFFI.W1();
        }
    }

    @Override // X.InterfaceC20983116x8
    public final void Rc(boolean z) {
        if (z) {
            if (Jg().LIZIZ == 9) {
                C21198317qk.LIZ(R.string.__res_0x7f11a6f7, 1);
            } else if (Jg().LIZIZ == 10) {
                C21198317qk.LIZ(R.string.__res_0x7f11a712, 1);
            } else if (Jg().LIZIZ == 11) {
                C21198317qk.LIZ(R.string.__res_0x7f11a731, 1);
            } else {
                C21198317qk.LIZ(R.string.__res_0x7f11aae4, 1);
            }
            C20964516u8 c20964516u8LJJIJIIJIL = C20901916k2.LJJIJIIJIL();
            if (c20964516u8LJJIJIIJIL != null) {
                c20964516u8LJJIJIIJIL.LJI(Jg().LIZIZ, Jg().LIZJ);
            }
            C20964516u8 c20964516u8LJJIJIIJIL2 = C20901916k2.LJJIJIIJIL();
            if (c20964516u8LJJIJIIJIL2 != null) {
                c20964516u8LJJIJIIJIL2.LJII(Jg().LIZIZ, AutoMatchSource.MaxWaitTimeOut);
            }
        }
        Ig();
    }

    @Override // X.InterfaceC20964616u9
    public final void A8(String str) {
        if (str == null || str.length() == 0) {
            if (Jg().LIZJ) {
                str = C1621630sBy.LJJIII(R.string.__res_0x7f11a74d);
            } else if (C20964416u7.LJI(Jg().LIZIZ)) {
                str = C1621630sBy.LJJIII(R.string.__res_0x7f11a759);
            } else if (C20964416u7.LIZLLL(Jg().LIZIZ)) {
                str = C1621630sBy.LJJIII(R.string.__res_0x7f11a72c);
            } else {
                str = C1621630sBy.LJJIII(R.string.__res_0x7f11a748);
            }
        }
        InterfaceC20983416xB interfaceC20983416xBLJJL = C20901916k2.LJJL();
        if (interfaceC20983416xBLJJL != null) {
            Intrinsics.checkNotNull(str);
            interfaceC20983416xBLJJL.u3(str);
        }
        this.f = true;
        ((InterfaceC1419010mvA) Single.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(autoDispose())).LIZ(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 341), 648));
    }

    public final void Kg(ILinkAutoMatchModel iLinkAutoMatchModel) {
        long waitSec;
        IAutoMatchPreviewUser iAutoMatchPreviewUser;
        IImageModel avatar;
        InterfaceC20983416xB interfaceC20983416xBLJJL;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtBl1;
        InterfaceC20984416xL interfaceC20984416xLZk1;
        C20881916go c20881916go = this.h;
        if (c20881916go != null && (interfaceC20984416xLZk1 = c20881916go.Zk1()) != null) {
            waitSec = interfaceC20984416xLZk1.getWaitSec();
        } else {
            waitSec = 30;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MatchWidget startMatchCountDown waitSec=");
        sb.append(waitSec);
        C21223317um.LJ("ttlive_anchor_link_match", StringBuilderCache.release(sb), null);
        if (waitSec >= 60) {
            InterfaceC20983416xB interfaceC20983416xBLJJL2 = C20901916k2.LJJL();
            if (interfaceC20983416xBLJJL2 != null) {
                interfaceC20983416xBLJJL2.setText("");
            }
            InterfaceC20983416xB interfaceC20983416xBLJJL3 = C20901916k2.LJJL();
            if (interfaceC20983416xBLJJL3 != null) {
                interfaceC20983416xBLJJL3.w3(this.i);
            }
        } else {
            InterfaceC20983416xB interfaceC20983416xBLJJL4 = C20901916k2.LJJL();
            if (interfaceC20983416xBLJJL4 != null) {
                interfaceC20983416xBLJJL4.setText(String.valueOf(waitSec));
            }
        }
        C20881916go c20881916go2 = this.h;
        if (c20881916go2 != null && (interfaceC1162204ZtBl1 = c20881916go2.bl1()) != null) {
            interfaceC1162204ZtBl1.setValue(Long.valueOf(waitSec));
        }
        InterfaceC20983416xB interfaceC20983416xBLJJL5 = C20901916k2.LJJL();
        if (interfaceC20983416xBLJJL5 != null) {
            interfaceC20983416xBLJJL5.v3(RingDrawable.ttlive_ic_pk_random_normal_circle);
        }
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        Observable<Long> observableLIZLLL = C1631590sS2.LIZLLL(1L, TimeUnit.SECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.b = observableLIZLLL.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 345), 653));
        Disposable disposable2 = this.c;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        List<IAutoMatchPreviewUser> previewUserList = iLinkAutoMatchModel.getPreviewUserList();
        if (previewUserList != null && !previewUserList.isEmpty()) {
            List<IAutoMatchPreviewUser> previewUserList2 = iLinkAutoMatchModel.getPreviewUserList();
            if (previewUserList2 != null && (iAutoMatchPreviewUser = previewUserList2.get(0)) != null && (avatar = iAutoMatchPreviewUser.getAvatar()) != null && (interfaceC20983416xBLJJL = C20901916k2.LJJL()) != null) {
                interfaceC20983416xBLJJL.D3(avatar);
            }
            this.c = C1631590sS2.LIZLLL(2300L, TimeUnit.MILLISECONDS).compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(this, previewUserList2, 56), 646));
            return;
        }
        C21223317um.LJ("ttlive_anchor_link_match", "previewUserList is empty", null);
    }

    @Override // X.InterfaceC20964616u9
    public final void ld(int i, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        C20981116wo c20981116wo = this.g;
        if (c20981116wo != null) {
            C20981116wo.LJIILL(c20981116wo, i, reason);
        }
    }

    @Override // X.InterfaceC20983116x8
    public final void x1(ILinkAutoMatchModel matchModel, boolean z) {
        Intrinsics.checkNotNullParameter(matchModel, "matchModel");
        if (z) {
            Kg(matchModel);
        }
    }

    @Override // X.InterfaceC20983116x8
    public final void LLIIIJ(int i, int i2) {
        AbstractC20964916uC abstractC20964916uCLJI;
        C20900116jk c20900116jkLJIIL;
        if (i == AutoMatchService.AutoMatchEvent.START.ordinal()) {
            C20981116wo c20981116wo = this.g;
            if (c20981116wo != null) {
                c20981116wo.LJIILJJIL(new C20965116uE(i2, 0));
            }
            InterfaceC20983416xB interfaceC20983416xBLJJL = C20901916k2.LJJL();
            if (interfaceC20983416xBLJJL != null) {
                interfaceC20983416xBLJJL.v3(RingDrawable.ttlive_ic_pk_random_normal_circle);
                return;
            }
            return;
        }
        if (i == AutoMatchService.AutoMatchEvent.MATCHED.ordinal() && i2 == 10) {
            C20981116wo c20981116wo2 = this.g;
            if (c20981116wo2 != null) {
                c20981116wo2.LJIILJJIL(new C20965316uG(Jg().LJ));
                return;
            }
            return;
        }
        C20981116wo c20981116wo3 = this.g;
        if (c20981116wo3 != null) {
            abstractC20964916uCLJI = c20981116wo3.LJI();
        } else {
            abstractC20964916uCLJI = null;
        }
        if (abstractC20964916uCLJI instanceof C20965316uG) {
            return;
        }
        C20981116wo c20981116wo4 = this.g;
        if (c20981116wo4 != null) {
            c20981116wo4.LJIILJJIL(new C20871516f8());
        }
        InterfaceC20983416xB interfaceC20983416xBLJJL2 = C20901916k2.LJJL();
        if (interfaceC20983416xBLJJL2 != null) {
            interfaceC20983416xBLJJL2.z3(!C20982016wx.LIZIZ());
        }
        if (!C20982016wx.LIZIZ()) {
            return;
        }
        C20900116jk c20900116jkLJIIL2 = C20901916k2.LJIIL();
        if ((c20900116jkLJIIL2 != null && c20900116jkLJIIL2.LJI()) || ((c20900116jkLJIIL = C20901916k2.LJIIL()) != null && c20900116jkLJIIL.LJ())) {
            InterfaceC20983416xB interfaceC20983416xBLJJL3 = C20901916k2.LJJL();
            if (interfaceC20983416xBLJJL3 == null) {
                return;
            }
            interfaceC20983416xBLJJL3.B3(ToolBarPic.PK_CLOSE_BROADCAST);
            return;
        }
        InterfaceC20983416xB interfaceC20983416xBLJJL4 = C20901916k2.LJJL();
        if (interfaceC20983416xBLJJL4 == null) {
            return;
        }
        interfaceC20983416xBLJJL4.onMultiAnchorStateChange(2);
    }

    @Override // X.InterfaceC20964616u9
    public final void l5(int i, ILinkerMessage linkerMessage) {
        C20902916kC c20902916kCN;
        InterfaceC1616790s4A<C1990107k8> interfaceC1616790s4ADl1;
        Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceiveMatchInvite, matchType=");
        sb.append(i);
        sb.append(' ');
        sb.append(Jg());
        C21223317um.LIZJ(4, "ttlive_anchor_link_match", StringBuilderCache.release(sb), null);
        C20881916go c20881916go = this.h;
        if (c20881916go != null && (interfaceC1616790s4ADl1 = c20881916go.dl1()) != null) {
            interfaceC1616790s4ADl1.LIZ(new C1990107k8(false));
        }
        IBattleLinkerInviteMessageExtra iBattleLinkerInviteMessageExtraLIZ = C20887516hi.LIZ(linkerMessage);
        if (iBattleLinkerInviteMessageExtraLIZ != null && ((int) iBattleLinkerInviteMessageExtraLIZ.getInviteType()) == 13) {
            C20964516u8 c20964516u8LJJIJIIJIL = C20901916k2.LJJIJIIJIL();
            if (c20964516u8LJJIJIIJIL != null) {
                C20964516u8.LJFF(c20964516u8LJJIJIIJIL, i, "inviter", Jg().LIZJ, false, true, C20948816rb.LIZ(linkerMessage), 8);
            }
        } else {
            C20964516u8 c20964516u8LJJIJIIJIL2 = C20901916k2.LJJIJIIJIL();
            if (c20964516u8LJJIJIIJIL2 != null) {
                C20964516u8.LJFF(c20964516u8LJJIJIIJIL2, i, "invitee", Jg().LIZJ, false, false, C20948816rb.LIZ(linkerMessage), 24);
            }
        }
        if (C20964416u7.LJI(i)) {
            C21198317qk.LIZ(R.string.__res_0x7f11a76c, 0);
        } else if (i == 9) {
            C21198317qk.LIZIZ("匹配成功，开启主播连线", 0);
        } else if (i == 10) {
            C21198317qk.LIZIZ("已为你成功匹配1位主播，继续为你匹配中", 0);
        } else {
            C21198317qk.LIZ(R.string.__res_0x7f11a750, 0);
        }
        ld(1, "matchInvited");
        InterfaceC20901816k1 interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ();
        if (interfaceC20901816k1LJIIJ != null && (c20902916kCN = interfaceC20901816k1LJIIJ.n()) != null && c20902916kCN.LIZJ() && c20902916kCN.LIZIZ().getMultiMatchOpt() && i != 10) {
            Ig();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    @Override // X.InterfaceC20983116x8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLIILIL(long r4, long r6, com.bytedance.android.livesdk.link.model.IAutoMatchPreviewUser r8) {
        /*
            r3 = this;
            java.lang.String r0 = "previewUser"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            long r4 = r4 - r6
            r1 = 0
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 >= 0) goto L43
            r4 = 0
        Le:
            X.16xB r1 = X.C20901916k2.LJJL()
            if (r1 == 0) goto L19
            java.lang.String r0 = ""
            r1.setText(r0)
        L19:
            X.16xB r1 = X.C20901916k2.LJJL()
            if (r1 == 0) goto L24
            java.lang.String r0 = r3.i
            r1.w3(r0)
        L24:
            X.16xB r1 = X.C20901916k2.LJJL()
            if (r1 == 0) goto L31
            com.bytedance.android.live.api.IImageModel r0 = r8.getAvatar()
            r1.D3(r0)
        L31:
            X.16go r0 = r3.h
            if (r0 == 0) goto L42
            X.04Zt r1 = r0.bl1()
            if (r1 == 0) goto L42
            java.lang.Long r0 = java.lang.Long.valueOf(r4)
            r1.setValue(r0)
        L42:
            return
        L43:
            r1 = 1
            int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r0 > 0) goto Le
            r1 = 60
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 >= 0) goto Le
            X.16xB r1 = X.C20901916k2.LJJL()
            if (r1 == 0) goto L5c
            java.lang.String r0 = java.lang.String.valueOf(r4)
            r1.setText(r0)
        L5c:
            X.16xB r0 = X.C20901916k2.LJJL()
            if (r0 == 0) goto L24
            r0.E3()
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.multianchor.match.MultiPkMatchWidget.LLLIILIL(long, long, com.bytedance.android.livesdk.link.model.IAutoMatchPreviewUser):void");
    }

    @Override // X.InterfaceC20983116x8
    public final void C0(InterfaceC20984116xI matchModel, int i, List<String> list) {
        int i2;
        boolean z;
        InterfaceC1616790s4A<C1990107k8> interfaceC1616790s4ADl1;
        IRoom rivalRoom;
        int i3;
        IClientAttachedInfo iClientAttachedInfoLIZ;
        InterfaceC20961816th interfaceC20961816thB9;
        long id;
        String strLIZ;
        String secUid;
        int iLJ;
        C20986916xk c20986916xk;
        IRoom room;
        long id2;
        String strLIZ2;
        String secUid2;
        int iLJ2;
        IRoom room2;
        String requestId;
        Intrinsics.checkNotNullParameter(matchModel, "matchModel");
        if (i != 10) {
            Ig();
        }
        ld(1, "matchSuccess");
        IRoom rivalRoom2 = matchModel.getRivalRoom();
        if (rivalRoom2 != null && rivalRoom2.getOwner() != null && (rivalRoom = matchModel.getRivalRoom()) != null) {
            Map<String, Long> mapLIZ = C0AX5.LIZ(rivalRoom);
            if (mapLIZ != null && mapLIZ.containsKey(ProfileManager.VERSION)) {
                i3 = 1;
            } else {
                Map<String, Long> mapLIZ2 = C0AX5.LIZ(rivalRoom);
                if (mapLIZ2 != null && mapLIZ2.containsKey("7")) {
                    i3 = 7;
                } else {
                    i3 = 0;
                }
            }
            if (C20901916k2.LJII() != null) {
                InterfaceC20919816mv interfaceC20919816mvLJFF = C20901916k2.LJFF();
                if (interfaceC20919816mvLJFF != null) {
                    requestId = interfaceC20919816mvLJFF.getRequestId();
                } else {
                    requestId = null;
                }
                iClientAttachedInfoLIZ = C20939916qA.LIZ("", requestId, null, "", "", "");
            } else {
                iClientAttachedInfoLIZ = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("matchInvite matchType=");
            sb.append(i);
            sb.append(" inviteeUserIds=");
            sb.append(list);
            sb.append(" inviteeScene=");
            sb.append(i3);
            C21223317um.LJ("ttlive_anchor_link_match", StringBuilderCache.release(sb), null);
            InterfaceC20907116ks interfaceC20907116ksLJIJI = C20901916k2.LJIJI();
            if (interfaceC20907116ksLJIJI != null && (interfaceC20961816thB9 = interfaceC20907116ksLJIJI.B9()) != null) {
                String battleAttachedInfo = matchModel.getBattleAttachedInfo();
                String strLIZ3 = "";
                if (i != 9 && i != 10) {
                    InterfaceC15980067j.LJJLIL.getClass();
                    InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
                    if (interfaceC1642330sjM != null && (room2 = interfaceC1642330sjM.k6()) != null) {
                        id2 = room2.getId();
                    } else {
                        id2 = 0;
                    }
                    long roomId = rivalRoom.getRoomId();
                    IBaseUser owner = rivalRoom.getOwner();
                    if (owner != null) {
                        strLIZ2 = C1639270seQ.LIZ(owner);
                    } else {
                        strLIZ2 = null;
                    }
                    IBaseUser owner2 = rivalRoom.getOwner();
                    if (owner2 != null) {
                        secUid2 = owner2.getSecUid();
                    } else {
                        secUid2 = null;
                    }
                    int iOrdinal = BizType.AnchorLink.ordinal();
                    C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
                    if (c20903316kGLJJJJIZL != null) {
                        iLJ2 = c20903316kGLJJJJIZL.LJ();
                    } else {
                        iLJ2 = 0;
                    }
                    if (iClientAttachedInfoLIZ != null) {
                        strLIZ3 = C20877616g7.LIZ(iClientAttachedInfoLIZ);
                    }
                    i2 = 0;
                    c20986916xk = new C20986916xk(7, id2, roomId, 0, i, strLIZ2, secUid2, rivalRoom, iOrdinal, "", 300, "", 0L, 2, 0, i3, list, null, null, battleAttachedInfo, iLJ2, 0, 0L, null, strLIZ3, null, null, null, 518389760);
                } else {
                    i2 = 0;
                    InterfaceC15980067j.LJJLIL.getClass();
                    InterfaceC1642330sjM interfaceC1642330sjM2 = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
                    if (interfaceC1642330sjM2 != null && (room = interfaceC1642330sjM2.k6()) != null) {
                        id = room.getId();
                    } else {
                        id = 0;
                    }
                    long roomId2 = rivalRoom.getRoomId();
                    IBaseUser owner3 = rivalRoom.getOwner();
                    if (owner3 != null) {
                        strLIZ = C1639270seQ.LIZ(owner3);
                    } else {
                        strLIZ = null;
                    }
                    IBaseUser owner4 = rivalRoom.getOwner();
                    if (owner4 != null) {
                        secUid = owner4.getSecUid();
                    } else {
                        secUid = null;
                    }
                    int iOrdinal2 = BizType.AnchorLink.ordinal();
                    C20903316kG c20903316kGLJJJJIZL2 = C20901916k2.LJJJJIZL();
                    if (c20903316kGLJJJJIZL2 != null) {
                        iLJ = c20903316kGLJJJJIZL2.LJ();
                    } else {
                        iLJ = 0;
                    }
                    if (iClientAttachedInfoLIZ != null) {
                        strLIZ3 = C20877616g7.LIZ(iClientAttachedInfoLIZ);
                    }
                    c20986916xk = new C20986916xk(7, id, roomId2, 0, i, strLIZ, secUid, rivalRoom, iOrdinal2, "", 300, "", 0L, 0, 0, i3, list, null, null, battleAttachedInfo, iLJ, 0, 0L, null, strLIZ3, null, null, null, 518389760);
                }
                interfaceC20961816thB9.LJIIIIZZ(c20986916xk, null);
                z = true;
            } else {
                i2 = 0;
                z = true;
            }
            this.j = z;
            Disposable disposable = this.d;
            if (disposable != null) {
                disposable.dispose();
            }
            this.d = Observable.timer(20L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 342), 647));
        } else {
            i2 = 0;
            z = true;
        }
        if (i != 6) {
            if (i != 9) {
                if (i != 10) {
                    C21198317qk.LIZ(R.string.__res_0x7f11a750, i2);
                } else {
                    C21198317qk.LIZIZ("已为你成功匹配1位主播，继续为你匹配中", i2);
                }
            } else {
                C21198317qk.LIZIZ("匹配成功，开启主播连线", i2);
            }
        } else {
            C21198317qk.LIZ(R.string.__res_0x7f11a76c, i2);
        }
        C20881916go c20881916go = this.h;
        if (c20881916go != null && (interfaceC1616790s4ADl1 = c20881916go.dl1()) != null) {
            interfaceC1616790s4ADl1.LIZ(new C1990107k8(z));
        }
    }

    @Override // X.InterfaceC20964616u9
    public final void sg(InterfaceC20983916xG matchInfo, int i, boolean z, int i2, String activityType, Function1<? super C20954716sY, Unit> function1) throws JSONException {
        boolean z2;
        C210137174y c210137174yNj;
        boolean z3;
        long waitSec;
        long defaultWaitLimit;
        long id;
        long waitSec2;
        long accelerateLimit;
        C20926216nx c20926216nxLJIIJJI;
        InterfaceC20941316qO interfaceC20941316qOLIZ;
        List<IAnchorLinkUser> onlineUserList;
        InterfaceC210069172i interfaceC210069172iLLLZIIL;
        InterfaceC20941316qO linkUserCenter;
        List<IAnchorLinkUser> listLIZ;
        InterfaceC1162704Zy<InterfaceC20984416xL> interfaceC1162704ZyFl1;
        Intrinsics.checkNotNullParameter(matchInfo, "matchInfo");
        Intrinsics.checkNotNullParameter(activityType, "activityType");
        InterfaceC20984416xL matchInfo2 = (InterfaceC20984416xL) matchInfo;
        C20881916go c20881916go = this.h;
        if (c20881916go != null && (interfaceC1162704ZyFl1 = c20881916go.fl1()) != null) {
            interfaceC1162704ZyFl1.setValue(matchInfo2);
        }
        InterfaceC20941316qO interfaceC20941316qOLJ = C20901916k2.LJ();
        if (interfaceC20941316qOLJ != null && (listLIZ = interfaceC20941316qOLJ.LIZ()) != null && (!listLIZ.isEmpty())) {
            z2 = true;
        } else {
            z2 = false;
        }
        List<IBaseUser> list = null;
        if (z2 && !(Jg() instanceof C20965316uG)) {
            C21223317um.LIZJ(4, "ttlive_anchor_link_match", "startMatch intercepted, LinkerInvitingRival", null);
            if (C20964416u7.LIZLLL(i)) {
                C21198317qk.LIZIZ(C1621630sBy.LJJIII(R.string.__res_0x7f11b00e), 0);
            } else {
                C21198317qk.LIZIZ(C1621630sBy.LJJIII(R.string.__res_0x7f11a746), 0);
            }
            C20939416q5 c20939416q5LJJIIZI = C20901916k2.LJJIIZI();
            if (c20939416q5LJJIIZI != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                InterfaceC20901816k1 interfaceC20901816k1 = c20939416q5LJJIIZI.d;
                if (interfaceC20901816k1 != null && (interfaceC210069172iLLLZIIL = interfaceC20901816k1.LLLZIIL()) != null && (linkUserCenter = interfaceC210069172iLLLZIIL.getLinkUserCenter()) != null) {
                    linkedHashMap.put("pk_waiting_list", C0AYM.LIZJ(linkUserCenter.LIZ()));
                    List<IBaseUser> listLLILII = linkUserCenter.LLILII();
                    if (!listLLILII.isEmpty()) {
                        list = listLLILII;
                    }
                    linkedHashMap.put("pk_invitee_list", String.valueOf(list));
                }
                c20939416q5LJJIIZI.LIZ(linkedHashMap);
                c20939416q5LJJIIZI.LJFF(linkedHashMap);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("intercept_multi_match_when_inviting: ");
                sb.append(linkedHashMap);
                C20878916gK.LJIIIIZZ("ttlive_anchor_link_match", StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        C20902216k5 c20902216k5LJJIIZ = C20901916k2.LJJIIZ();
        if (c20902216k5LJJIIZ != null && c20902216k5LJJIIZ.LJII()) {
            C21223317um.LIZJ(4, "ttlive_anchor_link_match", "startMatch intercepted, PkWithAudience", null);
            C21198317qk.LIZIZ(C1621630sBy.LJJIII(R.string.__res_0x7f11a743), 0);
            return;
        }
        if (C20982016wx.LIZJ() && (interfaceC20941316qOLIZ = C20982016wx.LIZ()) != null && (onlineUserList = interfaceC20941316qOLIZ.getOnlineUserList()) != null && onlineUserList.size() >= 3) {
            C21223317um.LIZJ(4, "ttlive_anchor_link_match", "startMatch intercepted, isLinkerCountOverLimit", null);
            C21198317qk.LIZIZ(C1621630sBy.LJJIII(R.string.__res_0x7f11a747), 0);
            return;
        }
        C0QIV interactAudienceService = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).getInteractAudienceService();
        if ((interactAudienceService != null && interactAudienceService.LIZ()) || ((c210137174yNj = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).nj()) != null && c210137174yNj.LJIILLIIL() > 0)) {
            C21198317qk.LIZIZ(C1621630sBy.LJJIII(R.string.__res_0x7f11a75b), 0);
            return;
        }
        InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
        if (interfaceC20887716hkLJIILIIL != null) {
            interfaceC20887716hkLJIILIIL.LJIILL();
        }
        if (!C20964416u7.LIZLLL(i) && (c20926216nxLJIIJJI = C20901916k2.LJIIJJI()) != null) {
            c20926216nxLJIIJJI.LIZIZ();
        }
        C20981116wo c20981116wo = this.g;
        if (c20981116wo != null) {
            AObjectS25S0210000_43 aObjectS25S0210000_43 = new AObjectS25S0210000_43(this, z, function1, 1);
            Intrinsics.checkNotNullParameter(matchInfo2, "matchInfo");
            long j = 0;
            if (C20954616sX.LIZ) {
                IRoom iRoom = c20981116wo.LJFF;
                if (iRoom != null) {
                    iRoom.getId();
                }
                long j2 = i;
                c20981116wo.LJI();
                if (c20981116wo.LJI().LIZJ) {
                    j = 1;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("match_type", j2);
                jSONObject.put("game_id", "");
                jSONObject.put("sub_type", 2L);
                InterfaceC20984416xL value = c20981116wo.LIZ.fl1().getValue();
                if (value != null) {
                    waitSec2 = value.getWaitSec();
                } else {
                    waitSec2 = 60;
                }
                jSONObject.put("default_limit_time", waitSec2);
                InterfaceC20984416xL value2 = c20981116wo.LIZ.fl1().getValue();
                if (value2 != null) {
                    accelerateLimit = value2.getAccelerateLimit();
                } else {
                    accelerateLimit = 15;
                }
                jSONObject.put("accelerate_limit_time", accelerateLimit);
                jSONObject.put("invite_limit_time", 10);
                jSONObject.put("wait_time_level", j);
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC210086172z.class);
                if (objLJFF != null) {
                    ((InterfaceC210086172z) objLJFF).sendEventToAllJsBridges("H5_startAutoMatch", jSONObject);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.hybrid.api.ICommonHybridService");
            }
            if (c20981116wo.LJIIJ()) {
                C21223317um.LIZJ(4, "ttlive_anchor_link_match", "startRandomMatch intercepted, already matching", null);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("startRandomMatch matchType=");
            sb2.append(i);
            sb2.append(' ');
            sb2.append(C20983016x7.LIZIZ(matchInfo2));
            C21223317um.LJ("ttlive_anchor_link_match", StringBuilderCache.release(sb2), null);
            Disposable disposable = c20981116wo.LJIIIIZZ;
            if (disposable != null) {
                disposable.dispose();
            }
            Disposable disposable2 = c20981116wo.LJII;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            Scheduler schedulerComputation = Schedulers.computation();
            Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation()");
            Observable<Long> observableInterval = Observable.interval(PageSessionHandleDelay.DEFAULT, PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS, schedulerComputation);
            Intrinsics.checkNotNullExpressionValue(observableInterval, "interval(startDelayMilli….MILLISECONDS, scheduler)");
            Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
            Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
            c20981116wo.LJII = observableInterval.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS14S0102000_43(i, i2, c20981116wo, 1), 649));
            InterfaceC20984616xN config = matchInfo2.getConfig();
            if (config != null && ((int) config.getPkAutoMatchIndex()) == PkAutoMatchDataContext.PKAutoMatchType.AUTO_MATCH_TYPE_SLOW.getValue()) {
                z3 = true;
                waitSec = matchInfo2.getWaitSec();
                defaultWaitLimit = matchInfo2.getAccelerateLimit();
            } else {
                z3 = false;
                waitSec = matchInfo2.getWaitSec();
                defaultWaitLimit = matchInfo2.getDefaultWaitLimit();
            }
            c20981116wo.LIZJ(waitSec + defaultWaitLimit, "startMatchSpeedUp");
            IRoom iRoom2 = c20981116wo.LJFF;
            if (iRoom2 != null) {
                id = iRoom2.getId();
            } else {
                id = 0;
            }
            c20981116wo.LJ(id, i, true, i2, z3, matchInfo2, aObjectS25S0210000_43);
        }
    }
}
