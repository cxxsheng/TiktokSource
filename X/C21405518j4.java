package X;

import Y.AObjectS181S0100000_44;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.18j4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21405518j4 extends QPresenter implements InterfaceC2335641GNz {
    public C21405618j5 a;
    public InterfaceC1278380jGL b;
    public Context c;
    public Fragment d;
    public FragmentActivity e;
    public ViewModelProvider f;
    public final TransmitHandler g;
    public ViewGroup h;
    public C21393618h9 i;
    public C21406618jF j;
    public boolean k;
    public final RunnableC21405918j8 l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4472m;
    public boolean n;
    public long o;
    public boolean p;
    public final C21405718j6 q;
    public final C21405818j7 r;
    public final AObjectS181S0100000_44 s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS181S0100000_44 f4473t;
    public final AObjectS181S0100000_44 u;
    public final AObjectS181S0100000_44 v;
    public final AObjectS181S0100000_44 w;

    public final void T() {
        List<String> list;
        if (this.i != null) {
            return;
        }
        Context context = this.c;
        LifecycleOwner lifecycleOwner = this.d;
        if (lifecycleOwner == null) {
            lifecycleOwner = this.e;
        }
        ViewGroup viewGroup = this.h;
        C21405618j5 c21405618j5 = this.a;
        if (c21405618j5 != null) {
            list = c21405618j5.g;
        } else {
            list = null;
        }
        this.i = new C21393618h9(context, lifecycleOwner, viewGroup, list, 112);
    }

    public final void V() {
        boolean z;
        C21406618jF c21406618jF;
        View view;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResumePlay, existed, ");
        if (this.j != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        AdALogHelper.LIZIZ("AdAlphaVideoView", StringBuilderCache.release(sb));
        C21406618jF c21406618jF2 = this.j;
        if ((c21406618jF2 == null || (view = c21406618jF2.getView()) == null || view.getParent() == null) && (c21406618jF = this.j) != null) {
            c21406618jF.LIZ(this.h);
        }
        C21406618jF c21406618jF3 = this.j;
        if (c21406618jF3 != null) {
            c21406618jF3.resume();
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.18j8] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.18j6] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.18j7] */
    public C21405518j4() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AdFeed3dVideoPresenter_<init>_handlerMain");
        this.g = transmitHandler;
        this.k = true;
        this.l = new Runnable() { // from class: X.18j8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZLLL();
            }
        };
        this.f4472m = true;
        this.n = true;
        this.q = new InterfaceC21407118jK() { // from class: X.18j6
            @Override // X.InterfaceC21407118jK
            public final void LIZ() {
            }

            @Override // X.InterfaceC21407118jK
            public final void LIZIZ(int i, int i2, DataSource.ScaleType scaleType) {
            }

            @Override // X.InterfaceC21407118jK
            public final void LIZLLL() {
                String str;
                String str2;
                C21405618j5 c21405618j5 = this.LIZ.a;
                String str3 = null;
                if (c21405618j5 != null) {
                    str = c21405618j5.i;
                    str2 = c21405618j5.j;
                    str3 = c21405618j5.k;
                } else {
                    str = null;
                    str2 = null;
                }
                IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
                if (iAppLogDepend != null) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("is_success", 1);
                    eventMapBuilderNewBuilder.appendParam("enter_from", str);
                    eventMapBuilderNewBuilder.appendParam("group_id", str2);
                    eventMapBuilderNewBuilder.appendParam("author_id", str3);
                    iAppLogDepend.onEventV3Map("show_front_gif_layer", eventMapBuilderNewBuilder.builder());
                }
            }
        };
        this.r = new InterfaceC21406918jI() { // from class: X.18j7
            @Override // X.InterfaceC21406918jI
            public final void LIZIZ(Exception exc, String str) {
            }

            @Override // X.InterfaceC21406918jI
            public final /* synthetic */ void LIZJ(Map map) {
            }

            @Override // X.InterfaceC21406918jI
            public final void LIZ(int i, int i2, String str, String str2, boolean z) {
                String str3;
                String str4;
                if (!z) {
                    C21405618j5 c21405618j5 = this.LIZ.a;
                    String str5 = null;
                    if (c21405618j5 != null) {
                        str3 = c21405618j5.i;
                        str4 = c21405618j5.j;
                        str5 = c21405618j5.k;
                    } else {
                        str3 = null;
                        str4 = null;
                    }
                    C1514860pPl.LIZ(str3, str4, str5, str2);
                }
            }
        };
        this.s = new AObjectS181S0100000_44(this, 239);
        this.f4473t = new AObjectS181S0100000_44(this, 236);
        this.u = new AObjectS181S0100000_44(this, 238);
        this.v = new AObjectS181S0100000_44(this, 237);
        this.w = new AObjectS181S0100000_44(this, 235);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        List<String> list;
        Fragment fragment;
        C21401018iL c21401018iL;
        AdALogHelper.LIZIZ("AdAlphaVideoView", "onUnBind");
        C21405618j5 c21405618j5 = this.a;
        if (c21405618j5 != null && (list = c21405618j5.g) != null && (!list.isEmpty())) {
            C21405618j5 c21405618j52 = this.a;
            if (c21405618j52 != null && (fragment = c21405618j52.c) != null) {
                C1673740tY1 c1673740tY1LIZ = C08OV.LIZ(fragment, 6);
                if (c1673740tY1LIZ != null) {
                    c1673740tY1LIZ.d.removeObserver(this.s);
                }
                ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
                if (viewModelProviderLIZ != null && (c21401018iL = (C21401018iL) viewModelProviderLIZ.get(C21401018iL.class)) != null) {
                    c21401018iL.a.removeObserver(this.u);
                    c21401018iL.c.removeObserver(this.f4473t);
                }
            }
            C21393618h9 c21393618h9 = this.i;
            if (c21393618h9 != null) {
                C21406618jF c21406618jF = c21393618h9.LJI;
                if (c21406618jF != null) {
                    c21406618jF.release();
                }
                c21393618h9.LJI = null;
            }
            this.i = null;
            this.n = true;
            this.o = 0L;
            this.p = false;
            this.a = null;
        }
    }

    public final void LIZLLL() {
        String str;
        String str2;
        C21406618jF c21406618jFObtain;
        AdALogHelper.LIZIZ("AdAlphaVideoView", "startPlay");
        boolean z = false;
        this.k = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initPlayerController, existed: ");
        if (this.j != null) {
            z = true;
        }
        sb.append(z);
        AdALogHelper.LIZIZ("AdAlphaVideoView", StringBuilderCache.release(sb));
        String strLIZ = null;
        if (this.j == null) {
            T();
            C21393618h9 c21393618h9 = this.i;
            if (c21393618h9 != null) {
                c21406618jFObtain = c21393618h9.obtain();
            } else {
                c21406618jFObtain = null;
            }
            this.j = c21406618jFObtain;
            if (c21406618jFObtain != null) {
                c21406618jFObtain.e = this.q;
                c21406618jFObtain.f = this.r;
                c21406618jFObtain.LJFF(this, 300L);
            }
        }
        if (this.j != null) {
            C21405618j5 c21405618j5 = this.a;
            if (c21405618j5 != null) {
                String str3 = c21405618j5.a;
                C146D c146d = c21405618j5.f4474m;
                if (c146d != null) {
                    strLIZ = c146d.LIZ();
                }
                if (str3 != null && strLIZ != null && !Intrinsics.areEqual(str3, strLIZ)) {
                    AdALogHelper.LIZIZ("AdAlphaVideoView", "startPlay:: fail, viewHolderAwemeId != showingAwemeId");
                    EnsureManager.ensureNotReachHere("AdAlphaVideoView: startPlay fail, viewHolderAwemeId != showingAwemeId");
                    return;
                }
            }
            AdALogHelper.LIZIZ("AdAlphaVideoView", "startPlay:: ok");
            C21406618jF c21406618jF = this.j;
            if (c21406618jF == null) {
                return;
            }
            c21406618jF.LIZLLL();
            return;
        }
        AdALogHelper.LIZIZ("AdAlphaVideoView", "startPlay:: player not ready");
        C21405618j5 c21405618j52 = this.a;
        if (c21405618j52 != null) {
            str = c21405618j52.i;
            str2 = c21405618j52.j;
            strLIZ = c21405618j52.k;
        } else {
            str = null;
            str2 = null;
        }
        C1514860pPl.LIZ(str, str2, strLIZ, "cache_not_success");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void U() {
        Integer numValueOf;
        C21405618j5 c21405618j5;
        final long jLongValue;
        C21401018iL c21401018iL;
        QArchLiveData qArchLiveData;
        Long l;
        ViewModelProvider viewModelProvider;
        C1673740tY1 c1673740tY1;
        C1673830tYA<Boolean> c1673830tYA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPausePlay: playerController, ");
        C21406618jF c21406618jF = this.j;
        if (c21406618jF != null) {
            numValueOf = Integer.valueOf(c21406618jF.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        AdALogHelper.LIZIZ("AdAlphaVideoView", StringBuilderCache.release(sb));
        if (this.n && (viewModelProvider = this.f) != null && (c1673740tY1 = (C1673740tY1) viewModelProvider.get(C1673740tY1.class)) != null && (c1673830tYA = c1673740tY1.p) != null && Intrinsics.areEqual(c1673830tYA.getValue(), Boolean.TRUE)) {
            this.n = false;
        }
        if (this.n && (c21405618j5 = this.a) != null && c21405618j5.l) {
            this.n = false;
            ViewModelProvider viewModelProvider2 = this.f;
            if (viewModelProvider2 != null && (c21401018iL = (C21401018iL) viewModelProvider2.get(C21401018iL.class)) != null && (qArchLiveData = c21401018iL.c) != null && (l = (Long) qArchLiveData.getValue()) != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            this.g.postDelayed(new Runnable() { // from class: X.18j3
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    long jLongValue2;
                    boolean z;
                    C21406618jF c21406618jF2;
                    C21401018iL c21401018iL2;
                    QArchLiveData qArchLiveData2;
                    Long l2;
                    ViewModelProvider viewModelProvider3 = this.a.f;
                    if (viewModelProvider3 != null && (c21401018iL2 = (C21401018iL) viewModelProvider3.get(C21401018iL.class)) != null && (qArchLiveData2 = c21401018iL2.c) != null && (l2 = (Long) qArchLiveData2.getValue()) != null) {
                        jLongValue2 = l2.longValue();
                    } else {
                        jLongValue2 = 0;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onPausePlay, real pause: ");
                    if (jLongValue == jLongValue2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb2.append(z);
                    AdALogHelper.LIZIZ("AdAlphaVideoView", StringBuilderCache.release(sb2));
                    long j = jLongValue;
                    if (j != 0 && j == jLongValue2 && (c21406618jF2 = this.a.j) != null) {
                        c21406618jF2.pause();
                    }
                }
            }, 500L);
            return;
        }
        C21406618jF c21406618jF2 = this.j;
        if (c21406618jF2 == null) {
            return;
        }
        c21406618jF2.pause();
    }

    public final void W(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startPlayWithDelay:: ");
        sb.append(j);
        AdALogHelper.LIZIZ("AdAlphaVideoView", StringBuilderCache.release(sb));
        if (j <= 0) {
            LIZLLL();
        } else {
            this.g.postDelayed(this.l, j);
        }
    }

    @Override // X.InterfaceC2335641GNz
    public final void onProgress(final long j) {
        this.o = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playerController progress=");
        sb.append(j);
        AdALogHelper.LIZJ("AdAlphaVideoView", StringBuilderCache.release(sb));
        this.g.post(new Runnable() { // from class: X.0i7R
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws NumberFormatException {
                List<String> list;
                C21405518j4 c21405518j4 = this.a;
                long j2 = j;
                c21405518j4.getClass();
                boolean z = false;
                try {
                    C21405618j5 c21405618j5 = c21405518j4.a;
                    if (c21405618j5 != null && (list = c21405618j5.h) != null) {
                        Iterator<String> it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            String next = it.next();
                            if (next != null && next.length() != 0) {
                                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) next, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                                if (listSplit$default.size() >= 2) {
                                    int i = Integer.parseInt((String) listSplit$default.get(0));
                                    int i2 = Integer.parseInt((String) listSplit$default.get(1));
                                    if (i <= j2 && j2 <= i2) {
                                        z = true;
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.ad3.pre.adf16", "shodis4int8bpro2", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("notifyDisableInteraction exception:");
                    sb2.append(e);
                    AdALogHelper.LIZJ("AdAlphaVideoView", StringBuilderCache.release(sb2));
                }
                InterfaceC1278380jGL interfaceC1278380jGL = this.a.b;
                if (interfaceC1278380jGL != null) {
                    interfaceC1278380jGL.LIZ(z);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C21405618j5 c21405618j5;
        List<String> list;
        Context context;
        Fragment fragment;
        FragmentActivity fragmentActivity;
        InterfaceC1278380jGL interfaceC1278380jGL;
        ViewModelProvider viewModelProviderLIZIZ;
        ViewGroup viewGroup;
        Fragment fragment2;
        C21401018iL c21401018iL;
        AdALogHelper.LIZIZ("AdAlphaVideoView", "onBind");
        if (qModel instanceof C21405618j5) {
            c21405618j5 = (C21405618j5) qModel;
        } else {
            c21405618j5 = null;
        }
        this.a = c21405618j5;
        if (c21405618j5 != null && (list = c21405618j5.g) != null && (!list.isEmpty())) {
            C21405618j5 c21405618j52 = this.a;
            if (c21405618j52 != null) {
                context = c21405618j52.b;
            } else {
                context = null;
            }
            this.c = context;
            if (c21405618j52 != null) {
                fragment = c21405618j52.c;
            } else {
                fragment = null;
            }
            this.d = fragment;
            if (c21405618j52 != null) {
                fragmentActivity = c21405618j52.d;
            } else {
                fragmentActivity = null;
            }
            this.e = fragmentActivity;
            if (c21405618j52 != null) {
                interfaceC1278380jGL = c21405618j52.f;
            } else {
                interfaceC1278380jGL = null;
            }
            this.b = interfaceC1278380jGL;
            if (fragment == null || (viewModelProviderLIZIZ = C951690alQ.LIZ(fragment, null, true)) == null) {
                FragmentActivity fragmentActivity2 = this.e;
                if (fragmentActivity2 != null) {
                    viewModelProviderLIZIZ = C951690alQ.LIZIZ(fragmentActivity2, null, true);
                } else {
                    viewModelProviderLIZIZ = null;
                }
            }
            this.f = viewModelProviderLIZIZ;
            View viewRootView = getQContext().getUiManager().rootView();
            if (viewRootView instanceof ViewGroup) {
                viewGroup = (ViewGroup) viewRootView;
            } else {
                viewGroup = null;
            }
            this.h = viewGroup;
            this.f4472m = true;
            T();
            C21405618j5 c21405618j53 = this.a;
            if (c21405618j53 != null && (fragment2 = c21405618j53.c) != null) {
                C1673740tY1 c1673740tY1LIZ = C08OV.LIZ(fragment2, 6);
                if (c1673740tY1LIZ != null) {
                    c1673740tY1LIZ.d.observe(fragment2, this.s, false);
                }
                ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment2, null, true);
                if (viewModelProviderLIZ != null && (c21401018iL = (C21401018iL) viewModelProviderLIZ.get(C21401018iL.class)) != null) {
                    c21401018iL.a.observe(fragment2, this.u, false);
                    c21401018iL.c.observe(fragment2, this.f4473t);
                }
            }
            C21405618j5 c21405618j54 = this.a;
            if (c21405618j54 != null) {
                C21410718ju.LJFF(c21405618j54.g, MapsKt__MapsJVMKt.mapOf(new Pair("GROUP_ID", c21405618j54.j)), C12EN.LIZ);
            }
        }
    }
}
