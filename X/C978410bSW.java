package X;

import Y.AConsumerS110S0100000_23;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyPageLifecycleType;
import com.bytedance.locallife.aweme.groupon.container.impl.components.NoActionCheckConfig;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2HomepageInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.basic.monitor.NearbyBaseMonitorType;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper;
import com.ss.android.ugc.aweme.bizmodule.common.tabnotice.TabNoticeApi;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS50S0100100_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bSW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C978410bSW extends AbstractC981210bX2 implements InterfaceC973700bKv, InterfaceC10854046f, InterfaceC978330bSO {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f2759t = 0;
    public boolean i;
    public long j;
    public C785240UkR k;
    public NoActionCheckConfig l;

    /* renamed from: m, reason: collision with root package name */
    public int f2760m;
    public boolean n;
    public Disposable o;
    public boolean p;
    public C978470bSc q;
    public final TransmitHandler r;
    public final RunnableC978400bSV s;

    @Override // X.InterfaceC978330bSO
    public final boolean Go0() {
        return this.i;
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onCreate() {
        this.n = true;
        InterfaceC975600bNz interfaceC975600bNzLJIIIIZZ = this.a.LJIIIIZZ();
        if (interfaceC975600bNzLJIIIIZZ != null) {
            interfaceC975600bNzLJIIIIZZ.LJIIIIZZ(this);
        }
        this.j = SystemClock.uptimeMillis();
        this.i = false;
        this.f2760m = 1;
        this.q = new C978470bSc("groupon_enter_no_action_monitor", NearbyBaseMonitorType.REPORT_TEA);
        LJIIZILJ(false);
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onDestroy() {
        InterfaceC981130bWu interfaceC981130bWuLJ;
        QmiHandler.removeCallbacks2(this.r, this.s);
        InterfaceC975600bNz interfaceC975600bNzLJIIIIZZ = this.a.LJIIIIZZ();
        if (interfaceC975600bNzLJIIIIZZ != null) {
            interfaceC975600bNzLJIIIIZZ.LIZIZ(this);
        }
        InterfaceC981650bXk interfaceC981650bXkLIZ = this.a.LIZ();
        if (interfaceC981650bXkLIZ != null && (interfaceC981130bWuLJ = interfaceC981650bXkLIZ.LJ()) != null) {
            interfaceC981130bWuLJ.LJ(this);
        }
    }

    @Override // X.InterfaceC973700bKv
    public final void LJJII(final C973460bKX data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.r.post(new Runnable() { // from class: X.0bST
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C785240UkR c785240UkR;
                Object objCreateFailure;
                String strLIZIZ;
                List<C785240UkR> asyncUpdateModules;
                Object next;
                C978410bSW c978410bSW = this.a;
                NearbyC2HomepageInfo nearbyC2HomepageInfo = data.s;
                Object obj = null;
                if (nearbyC2HomepageInfo != null && (asyncUpdateModules = nearbyC2HomepageInfo.getAsyncUpdateModules()) != null) {
                    Iterator<T> it = asyncUpdateModules.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((C785240UkR) next).LIZJ(), "groupon_no_action_inner_push")) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    c785240UkR = (C785240UkR) next;
                } else {
                    c785240UkR = null;
                }
                c978410bSW.k = c785240UkR;
                C978410bSW c978410bSW2 = this.a;
                try {
                    C785240UkR c785240UkR2 = c978410bSW2.k;
                    if (c785240UkR2 != null && (strLIZIZ = c785240UkR2.LIZIZ()) != null) {
                        objCreateFailure = (NoActionCheckConfig) C021T.LIZ(strLIZIZ, NoActionCheckConfig.class);
                    } else {
                        objCreateFailure = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.con.im.com7.NearbyC2EnterNoActionComponent$onHomepageRequestEnd$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                c978410bSW2.l = (NoActionCheckConfig) obj;
                C978410bSW c978410bSW3 = this.a;
                if (c978410bSW3.k != null && c978410bSW3.l != null) {
                    c978410bSW3.p = true;
                    c978410bSW3.LJIIZILJ(true);
                } else {
                    c978410bSW3.p = false;
                    c978410bSW3.f2760m = 0;
                }
            }
        });
    }

    @Override // X.InterfaceC973700bKv
    public final void LJJLL(final C973590bKk<C975700bO9> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.r.post(new Runnable() { // from class: X.0bSU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Integer pullType;
                Integer pullType2 = params.LIZJ.LIZ.getPullType();
                if ((pullType2 != null && pullType2.intValue() == 1) || ((pullType = params.LIZJ.LIZ.getPullType()) != null && pullType.intValue() == 0)) {
                    C978410bSW c978410bSW = this;
                    QmiHandler.removeCallbacks2(c978410bSW.r, c978410bSW.s);
                    C978410bSW c978410bSW2 = this;
                    c978410bSW2.k = null;
                    c978410bSW2.l = null;
                }
            }
        });
    }

    @Override // X.InterfaceC10854046f
    public final void LIZLLL(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 0) {
            LJIJ("touch");
            this.i = true;
            QmiHandler.removeCallbacks2(this.r, this.s);
            this.f2760m = 0;
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC989880bl1
    public final void LJI(View view) {
        InterfaceC981130bWu interfaceC981130bWuLJ;
        InterfaceC981650bXk interfaceC981650bXkLIZ = this.a.LIZ();
        if (interfaceC981650bXkLIZ != null && (interfaceC981130bWuLJ = interfaceC981650bXkLIZ.LJ()) != null) {
            interfaceC981130bWuLJ.LIZJ(this);
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void LIZIZ(C981220bX3 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.LIZIZ(params);
        NearbyPageLifecycleType nearbyPageLifecycleType = params.LIZ;
        if (nearbyPageLifecycleType != NearbyPageLifecycleType.BOTTOM_TAB && nearbyPageLifecycleType != NearbyPageLifecycleType.TOP_TAB) {
            LJIJ("leave_page");
        } else {
            this.i = false;
            this.p = false;
            LJIJ("change_tab");
        }
        QmiHandler.removeCallbacks2(this.r, this.s);
        this.f2760m = 0;
        Disposable disposable = this.o;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
            this.o = null;
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void LIZJ(C981220bX3 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.LIZJ(params);
        NearbyPageLifecycleType nearbyPageLifecycleType = params.LIZ;
        if ((nearbyPageLifecycleType == NearbyPageLifecycleType.BOTTOM_TAB || nearbyPageLifecycleType == NearbyPageLifecycleType.TOP_TAB) && !this.n) {
            this.j = SystemClock.uptimeMillis();
            this.i = false;
            this.f2760m = 1;
            this.q = new C978470bSc("groupon_enter_no_action_monitor", NearbyBaseMonitorType.REPORT_TEA);
            LJIIZILJ(true);
        }
        this.n = false;
    }

    public final void LJIJ(String str) {
        C978470bSc c978470bSc = this.q;
        if (c978470bSc == null || c978470bSc.LJFF) {
            return;
        }
        c978470bSc.LIZLLL(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("page_type", String.valueOf(this.e.getServerCode())), TuplesKt.to("action", str), TuplesKt.to("duration_init", String.valueOf(Math.max(SystemClock.uptimeMillis() - this.j, 0L)))), NearbyMonitorParameterType.CATEGORY);
        c978470bSc.LJ();
    }

    public final void LJIIZILJ(boolean z) {
        int seconds;
        String str;
        final String strLIZ;
        if (this.f2760m == 1) {
            if (this.i) {
                this.f2760m = 0;
                return;
            }
            if ((C980830bWQ.LIZJ(this.e) && this.g) || !z) {
                if (this.k != null && this.l != null) {
                    NoActionCheckConfig noActionCheckConfig = this.l;
                    if (noActionCheckConfig != null) {
                        seconds = noActionCheckConfig.getSeconds();
                    } else {
                        seconds = 2;
                    }
                    long jMax = Math.max(0L, (seconds * 1000) - (SystemClock.uptimeMillis() - this.j));
                    if (jMax <= 0) {
                        C785240UkR c785240UkR = this.k;
                        if (c785240UkR == null) {
                            this.f2760m = 0;
                            return;
                        }
                        if (this.f2760m == 2) {
                            return;
                        }
                        this.f2760m = 2;
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        NearbyPageType nearbyPageType = this.e;
                        long j = this.j;
                        Pair[] pairArr = new Pair[1];
                        if (this.p) {
                            str = ProfileManager.VERSION;
                        } else {
                            str = "0";
                        }
                        pairArr[0] = TuplesKt.to("after_homepage_refresh", str);
                        C978320bSN.LIZIZ(nearbyPageType, j, "request", "groupon_no_action_inner_push", MapsKt__MapsKt.mutableMapOf(pairArr));
                        boolean z2 = NearbyEnterStatusHelper.LIZLLL;
                        NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ = C975750bOE.LIZ(this.e);
                        final String name = null;
                        if (nearbyEnterStatusHelperLIZ != null) {
                            strLIZ = nearbyEnterStatusHelperLIZ.LIZ().LIZ();
                        } else {
                            strLIZ = null;
                        }
                        NearbyCities.CityBean cityBeanLIZIZ = C1006140cBF.LIZIZ(this.e);
                        if (cityBeanLIZIZ != null) {
                            name = cityBeanLIZIZ.getName();
                        }
                        List<Interceptor> list = TabNoticeApi.LIZ;
                        final Integer numValueOf = Integer.valueOf(this.e.getServerCode());
                        final String strLIZIZ = C979750bUg.LIZIZ(this.e);
                        boolean zIsLocationEnabled = SimpleLocationHelper.Companion.isLocationEnabled();
                        final String strLIZ2 = c785240UkR.LIZ();
                        if (strLIZ2 == null) {
                            strLIZ2 = "";
                        }
                        boolean z3 = this.p;
                        final int i = zIsLocationEnabled ? 1 : 0;
                        final int i2 = z3 ? 1 : 0;
                        new Object(numValueOf, strLIZIZ, i, strLIZ2, strLIZ, name, i2) { // from class: X.0UUl
                            public final Integer LIZ;
                            public final String LIZIZ;
                            public final int LIZJ;
                            public final String LIZLLL;
                            public final String LJ;
                            public final String LJFF;
                            public final int LJI;

                            public final boolean equals(Object obj) {
                                if (this == obj) {
                                    return true;
                                }
                                if (!(obj instanceof C777320UUl)) {
                                    return false;
                                }
                                C777320UUl c777320UUl = (C777320UUl) obj;
                                return Intrinsics.areEqual(this.LIZ, c777320UUl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c777320UUl.LIZIZ) && this.LIZJ == c777320UUl.LIZJ && Intrinsics.areEqual(this.LIZLLL, c777320UUl.LIZLLL) && Intrinsics.areEqual(this.LJ, c777320UUl.LJ) && Intrinsics.areEqual(this.LJFF, c777320UUl.LJFF) && this.LJI == c777320UUl.LJI;
                            }

                            public final int hashCode() {
                                Integer num = this.LIZ;
                                int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
                                String str2 = this.LIZIZ;
                                int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZJ) * 31;
                                String str3 = this.LIZLLL;
                                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                                String str4 = this.LJ;
                                int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
                                String str5 = this.LJFF;
                                return ((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.LJI;
                            }

                            public final String toString() {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("InnerPushRequestParams(pageType=");
                                sb.append(this.LIZ);
                                sb.append(", cityCode=");
                                sb.append(this.LIZIZ);
                                sb.append(", locationPermission=");
                                sb.append(this.LIZJ);
                                sb.append(", apiParams=");
                                sb.append(this.LIZLLL);
                                sb.append(", enterFrom=");
                                sb.append(this.LJ);
                                sb.append(", tabCity=");
                                sb.append(this.LJFF);
                                sb.append(", afterHomepageRefresh=");
                                sb.append(this.LJI);
                                sb.append(')');
                                return StringBuilderCache.release(sb);
                            }

                            {
                                this.LIZ = numValueOf;
                                this.LIZIZ = strLIZIZ;
                                this.LIZJ = i;
                                this.LIZLLL = strLIZ2;
                                this.LJ = strLIZ;
                                this.LJFF = name;
                                this.LJI = i2;
                            }
                        };
                        this.o = C978420bSX.LIZ().requestInnerPush(numValueOf, strLIZIZ, zIsLocationEnabled ? 1 : 0, strLIZ2, strLIZ, name, z3 ? 1 : 0).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS50S0100100_23(this, jUptimeMillis, 0), 15), new AConsumerS110S0100000_23((Function1) new ALambdaS907S0100000_23(this, 116), 15));
                        return;
                    }
                    this.r.postDelayed(this.s, jMax);
                    return;
                }
                return;
            }
            this.f2760m = 0;
            return;
        }
        this.f2760m = 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0bSV] */
    public C978410bSW(InterfaceC973680bKt nearbyC2Context, InterfaceC980940bWb pageAbility) {
        super(nearbyC2Context, pageAbility);
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        this.n = true;
        pageAbility.Ok(InterfaceC978330bSO.class, this);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NearbyC2EnterNoActionComponent_<init>_handler");
        this.r = transmitHandler;
        this.s = new Runnable() { // from class: X.0bSV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIZILJ(true);
            }
        };
    }
}
