package com.bytedance.android.live.soloktv.karaokestation.viewmodel;

import X.C04OI;
import X.C0C07;
import X.C0CKT;
import X.C12M5;
import X.C1637570sbg;
import X.C1GK6;
import X.C1GK7;
import X.C268710AYg;
import X.C268780AYn;
import X.C269880Ab9;
import X.C270860Acj;
import X.C289910BHu;
import X.C649390PSk;
import X.C652320PbX;
import X.C652340PbZ;
import X.C652510Pbq;
import X.C652520Pbr;
import X.C652710PcA;
import X.C653560PdX;
import X.C653580PdZ;
import X.C655520Pgh;
import X.C945080aal;
import X.InterfaceC270290Abo;
import X.InterfaceC270380Abx;
import X.InterfaceC270730AcW;
import X.InterfaceC270740AcX;
import X.InterfaceC270890Acm;
import X.InterfaceC271390Ada;
import Y.AConsumerS93S0100000_5;
import Y.AObjectS145S0100000_5;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.floatwindow.onlinewindow.LinkmicOnlineFloatWindowManager;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.soloktv.PracticeSongActivity;
import com.bytedance.android.live.soloktv.api.SoloKtvApi;
import com.bytedance.android.live.soloktv.karaokestation.SoloKtvOrderSongDataContext;
import com.bytedance.android.live.soloktv.karaokestation.model.AddSongSourceType;
import com.bytedance.android.live.soloktv.karaokestation.model.PersonalKaraokeStationMode;
import com.bytedance.android.live.soloktv.karaokestation.viewmodel.SoloKtvOrderSongViewModel;
import com.bytedance.android.live.soloktv.model.EnterRtChorusRoomSource;
import com.bytedance.android.live.soloktv.model.PersonalKaraokeKtvLiveRoomRecommendResponse;
import com.bytedance.android.live.soloktv.model.RecommendItem;
import com.bytedance.android.live.soloktv.model.TabInfo;
import com.bytedance.android.live.soloktv.music.download.DownloadServiceImpl;
import com.bytedance.android.live.soloktv.permission.BaseCheckException;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import com.bytedance.android.livehostapi.foundation.depend.NewPluginType;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.PersonalSongInfo;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.TTLiveServiceMiddleware;
import com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowManager;
import com.bytedance.android.livesdkapi.model.ModeType;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.common.utility.Lists;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.ALambdaS22S0200100_5;
import kotlin.jvm.internal.ALambdaS478S0200000_5;
import kotlin.jvm.internal.ALambdaS77S1300000_5;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes51.dex */
public final class SoloKtvOrderSongViewModel extends ViewModel implements InterfaceC270890Acm {
    public static final /* synthetic */ int i = 0;
    public final List<MusicPanel> a = new ArrayList();
    public String b = C655520Pgh.LIZIZ;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(684));
    public final MutableLiveData<List<TabInfo>> d;
    public int e;
    public final MutableLiveData<MusicPanel> f;
    public final MutableLiveData<Boolean> g;
    public List<RecommendItem> h;

    @Override // X.InterfaceC270890Acm
    public final String ev() {
        return this.b;
    }

    @Override // X.InterfaceC270890Acm
    public final int getSungSongCount() {
        return this.e;
    }

    @Override // X.InterfaceC270890Acm
    public final void YI() {
        this.g.setValue(Boolean.TRUE);
    }

    @Override // X.InterfaceC270890Acm
    public final void nz() {
        ((ArrayList) this.a).clear();
    }

    @Override // X.InterfaceC270890Acm
    public final String Wz() {
        C653580PdZ.G.getClass();
        return C652510Pbq.LIZ().l;
    }

    public final CompositeDisposable getCompositeDisposable() {
        return (CompositeDisposable) this.c.getValue();
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        getCompositeDisposable().clear();
        super.onCleared();
    }

    public SoloKtvOrderSongViewModel() {
        MutableLiveData<List<TabInfo>> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(new ArrayList());
        this.d = mutableLiveData;
        this.f = new MutableLiveData<>(null);
        this.g = new MutableLiveData<>(Boolean.FALSE);
    }

    @Override // X.InterfaceC270890Acm
    public final void gf1() {
        PersonalKaraokeStationMode personalKaraokeStationMode = C268780AYn.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C653580PdZ.G.getClass();
        Disposable disposableLIZJ = personalKaraokeStationMode.LIZJ(jCurrentTimeMillis, C652510Pbq.LIZ().f1963m, new ALambdaS889S0100000_5(this, 83), AFLambdaS357S0000000_5.get$arr$(45));
        if (disposableLIZJ != null) {
            RxUtilKt.LIZIZ(disposableLIZJ, getCompositeDisposable());
        }
    }

    @Override // X.InterfaceC270890Acm
    public final void syncPersonalKaraokeTabList() {
        Disposable disposableLIZLLL = C268780AYn.LIZ.LIZLLL(System.currentTimeMillis(), new ALambdaS889S0100000_5(this, 84), AFLambdaS356S0000000_4.get$arr$(78));
        if (disposableLIZLLL != null) {
            RxUtilKt.LIZIZ(disposableLIZLLL, getCompositeDisposable());
        }
    }

    @Override // X.InterfaceC270890Acm
    public final void anchorGetSongInfo(long j) {
        Disposable disposableLIZ = C268780AYn.LIZ.LIZ(System.currentTimeMillis(), j, new ALambdaS889S0100000_5(this, 79), AFLambdaS357S0000000_5.get$arr$(41));
        if (disposableLIZ != null) {
            RxUtilKt.LIZIZ(disposableLIZ, getCompositeDisposable());
        }
    }

    @Override // X.InterfaceC270890Acm
    public final void ch0(Function1<? super List<RecommendItem>, Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        List<RecommendItem> list = this.h;
        if (list == null || list.isEmpty()) {
            CompositeDisposable compositeDisposable = getCompositeDisposable();
            Observable<C12M5<PersonalKaraokeKtvLiveRoomRecommendResponse>> recommendKtvLiveRoom = ((SoloKtvApi) LiveClient.get().getService(SoloKtvApi.class)).getRecommendKtvLiveRoom();
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            compositeDisposable.add(recommendKtvLiveRoom.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS478S0200000_5(this, (SoloKtvOrderSongViewModel) cb, (Function1<? super List<RecommendItem>, Unit>) 9), 12), new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(cb, (Function1<? super IBaseUser, Unit>) 80), 12)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0025 A[PHI: r3
      0x0025: PHI (r3v3 java.lang.String) = (r3v1 java.lang.String), (r3v4 java.lang.String) binds: [B:14:0x0023, B:12:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    @Override // X.InterfaceC270890Acm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIZ(com.bytedance.android.livesdk.message.model.MusicPanel r14) {
        /*
            r13 = this;
            r6 = 0
            r1 = 0
            if (r14 == 0) goto L35
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r14.getMusic()
            java.util.List r0 = r0.LJJIIJ()
            if (r0 == 0) goto Lee
            java.lang.Object r5 = kotlin.collections.CollectionsKt.getOrNull(r0, r1)
            X.0A8m r5 = (X.C262010A8m) r5
        L14:
            java.lang.String r4 = "0"
            if (r5 == 0) goto L22
            java.lang.Long r0 = r5.b
            if (r0 == 0) goto L22
            java.lang.String r3 = r0.toString()
            if (r3 != 0) goto L25
        L22:
            r3 = r4
            if (r5 == 0) goto L30
        L25:
            java.lang.Long r2 = r5.c
            java.lang.String r0 = r5.d
            java.lang.String r0 = X.C2578009wl.LIZLLL(r2, r0)
            if (r0 == 0) goto L30
            r4 = r0
        L30:
            java.lang.String r0 = "chorus"
            X.C652710PcA.LJJIJLIJ(r14, r0, r3, r4)
        L35:
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            if (r0 == 0) goto L7d
            boolean r2 = r0.isAudienceLinkEngineOn()
            r0 = 1
            if (r2 != r0) goto L7d
            X.0PdX r1 = X.C653560PdX.LIZ
            java.lang.Class<com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp> r0 = com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp r0 = (com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp) r0
            if (r0 == 0) goto L56
            android.app.Activity r6 = r0.getTopActivity()
        L56:
            r0 = 2131860828(0x7f119d5c, float:1.9355512E38)
            java.lang.String r7 = X.C1621630sBy.LJJIII(r0)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)
            r0 = 685(0x2ad, float:9.6E-43)
            kotlin.jvm.internal.AFLambdaS301S0000000_5 r11 = kotlin.jvm.internal.AFLambdaS301S0000000_5.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS301S0000000_5 r11 = (kotlin.jvm.internal.AFLambdaS301S0000000_5) r11
            kotlin.jvm.internal.ALambdaS530S0200000_5 r12 = new kotlin.jvm.internal.ALambdaS530S0200000_5
            r0 = 0
            r12.<init>(r14, r13, r0)
            java.lang.String r8 = "取消"
            java.lang.String r9 = "确定"
            java.lang.String r10 = ""
            r1.getClass()
            X.C653560PdX.LJIIJJI(r6, r7, r8, r9, r10, r11, r12)
        L7c:
            return
        L7d:
            com.bytedance.android.live.soloktv.karaokestation.model.PersonalKaraokeStationMode r7 = X.C268780AYn.LIZ
            long r8 = java.lang.System.currentTimeMillis()
            com.bytedance.android.live.soloktv.model.JumpRealTimeChorusRoomParams r10 = new com.bytedance.android.live.soloktv.model.JumpRealTimeChorusRoomParams
            com.bytedance.android.live.soloktv.model.JumpScene r0 = com.bytedance.android.live.soloktv.model.JumpScene.KTV
            int r0 = r0.getValue()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            com.google.gson.Gson r4 = X.C0E5W.LIZJ
            com.bytedance.android.live.soloktv.model.JumpRoomInfo r5 = new com.bytedance.android.live.soloktv.model.JumpRoomInfo
            if (r14 == 0) goto Lea
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r14.getMusic()
            if (r0 == 0) goto Lea
            java.util.List r0 = r0.LJJIIJ()
            if (r0 == 0) goto Lea
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r0, r1)
            X.0A8m r0 = (X.C262010A8m) r0
            if (r0 == 0) goto Lea
            java.lang.Long r0 = r0.b
            if (r0 == 0) goto Lea
            java.lang.String r2 = r0.toString()
        Lb1:
            long r0 = r14.getMusicId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r6 = r0.toString()
        Lbd:
            java.lang.String r0 = ""
            r5.<init>(r2, r6, r0)
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r5)
            java.lang.String r0 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJson(r4, r0)
            r10.<init>(r3, r0)
            kotlin.jvm.internal.ALambdaS889S0100000_5 r11 = new kotlin.jvm.internal.ALambdaS889S0100000_5
            r0 = 82
            r11.<init>(r13, r0)
            r0 = 44
            kotlin.jvm.internal.AFLambdaS357S0000000_5 r12 = kotlin.jvm.internal.AFLambdaS357S0000000_5.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS357S0000000_5 r12 = (kotlin.jvm.internal.AFLambdaS357S0000000_5) r12
            io.reactivex.disposables.Disposable r1 = r7.LIZIZ(r8, r10, r11, r12)
            if (r1 == 0) goto L7c
            io.reactivex.disposables.CompositeDisposable r0 = r13.getCompositeDisposable()
            com.bytedance.android.live.core.utils.rxutils.RxUtilKt.LIZIZ(r1, r0)
            return
        Lea:
            r2 = r6
            if (r14 == 0) goto Lbd
            goto Lb1
        Lee:
            r5 = r6
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.soloktv.karaokestation.viewmodel.SoloKtvOrderSongViewModel.LJJIZ(com.bytedance.android.livesdk.message.model.MusicPanel):void");
    }

    @Override // X.InterfaceC270890Acm
    public final void L00(LifecycleOwner owner, AObjectS145S0100000_5 observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.f.observe(owner, observer);
    }

    @Override // X.InterfaceC270890Acm
    public final void LJJIJIL(MusicPanel musicPanel, InterfaceC270380Abx favoriteCallback) {
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        Intrinsics.checkNotNullParameter(favoriteCallback, "favoriteCallback");
        C652710PcA.LJJIJLIJ(musicPanel, "collect", null, null);
        C649390PSk.LJ(musicPanel);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jLJIILIIL = musicPanel.getMusic().LJIILIIL();
        Disposable disposableLIZ = C268710AYg.LIZ.LIZ(jCurrentTimeMillis, jLJIILIIL, musicPanel.getMusic().LJJIIJZLJL(), new ALambdaS22S0200100_5(jLJIILIIL, musicPanel, favoriteCallback, 3), AFLambdaS357S0000000_5.get$arr$(40));
        if (disposableLIZ != null) {
            RxUtilKt.LIZIZ(disposableLIZ, getCompositeDisposable());
        }
    }

    @Override // X.InterfaceC270890Acm
    public final void LJJJJIZL(MusicPanel musicPanel, InterfaceC270380Abx favoriteCallback) {
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        Intrinsics.checkNotNullParameter(favoriteCallback, "favoriteCallback");
        C652710PcA.LJJIJLIJ(musicPanel, "cancel_collect", null, null);
        C649390PSk.LJ(musicPanel);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jLJIILIIL = musicPanel.getMusic().LJIILIIL();
        Disposable disposableLIZJ = C268710AYg.LIZ.LIZJ(jCurrentTimeMillis, jLJIILIIL, musicPanel.getMusic().LJJIIJZLJL(), new ALambdaS22S0200100_5(jLJIILIIL, musicPanel, favoriteCallback, 4), AFLambdaS357S0000000_5.get$arr$(42));
        if (disposableLIZJ != null) {
            RxUtilKt.LIZIZ(disposableLIZJ, getCompositeDisposable());
        }
    }

    @Override // X.InterfaceC270890Acm
    public final void Dk(String sortType, C270860Acj data) {
        Intrinsics.checkNotNullParameter(sortType, "sortType");
        Intrinsics.checkNotNullParameter(data, "data");
        if (Intrinsics.areEqual(this.b, sortType) && (!((ArrayList) this.a).isEmpty())) {
            return;
        }
        this.b = sortType;
        if (((ArrayList) this.a).isEmpty() && (!data.LJFF.isEmpty())) {
            ((ArrayList) this.a).addAll(data.LJFF);
        }
        if (Intrinsics.areEqual(sortType, C655520Pgh.LIZ)) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(data.LJFF, new Comparator() { // from class: X.0Aa5
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    Number numberValueOf;
                    MusicPanel musicPanel = (MusicPanel) obj;
                    PersonalSongInfo personalSongInfoLJJII = ((MusicPanel) obj2).getMusic().LJJII();
                    Number numberValueOf2 = Float.valueOf(0.0f);
                    if (personalSongInfoLJJII != null) {
                        numberValueOf = Double.valueOf(personalSongInfoLJJII.getMidiScore());
                    } else {
                        numberValueOf = numberValueOf2;
                    }
                    double dDoubleValue = numberValueOf.doubleValue();
                    PersonalSongInfo personalSongInfoLJJII2 = musicPanel.getMusic().LJJII();
                    if (personalSongInfoLJJII2 != null) {
                        numberValueOf2 = Double.valueOf(personalSongInfoLJJII2.getMidiScore());
                    }
                    double dDoubleValue2 = dDoubleValue - numberValueOf2.doubleValue();
                    if (dDoubleValue2 > 0.0d) {
                        return 1;
                    }
                    if (dDoubleValue2 < 0.0d) {
                        return -1;
                    }
                    return 0;
                }
            });
            SoloKtvOrderSongDataContext.e.getClass();
            InterfaceC271390Ada interfaceC271390AdaLIZIZ = SoloKtvOrderSongDataContext.Companion.LIZIZ();
            if (interfaceC271390AdaLIZIZ != null) {
                interfaceC271390AdaLIZIZ.QV0(data);
                return;
            }
            return;
        }
        ArrayList arrayList = (ArrayList) this.a;
        if (!(!arrayList.isEmpty())) {
            return;
        }
        data.LJFF.clear();
        data.LJFF.addAll(arrayList);
        SoloKtvOrderSongDataContext.e.getClass();
        InterfaceC271390Ada interfaceC271390AdaLIZIZ2 = SoloKtvOrderSongDataContext.Companion.LIZIZ();
        if (interfaceC271390AdaLIZIZ2 == null) {
            return;
        }
        interfaceC271390AdaLIZIZ2.QV0(data);
    }

    public static void Zk1(Context context, C652340PbZ node, String str) {
        String str2;
        C270860Acj c270860AcjTj;
        PluginProperty<Integer> pluginProperty = C0C07.LIZJ;
        Integer numLIZ = pluginProperty.LIZ();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        int i2 = calendar.get(6);
        if (numLIZ == null || i2 != numLIZ.intValue()) {
            ToastUtil.centerToast(R.string.__res_0x7f11afa3);
            C289910BHu.LJ(pluginProperty, Integer.valueOf(i2));
        }
        C653580PdZ.G.getClass();
        DownloadServiceImpl downloadServiceImpl = C652510Pbq.LIZ().s;
        if (downloadServiceImpl != null) {
            downloadServiceImpl.LIZJ();
            downloadServiceImpl.LIZ = null;
            Disposable disposable = downloadServiceImpl.LIZIZ;
            if (disposable != null) {
                disposable.dispose();
            }
            downloadServiceImpl.LIZJ = null;
            downloadServiceImpl.LIZLLL = null;
            downloadServiceImpl.LJ = null;
            downloadServiceImpl.LJFF = null;
            downloadServiceImpl.LJI = null;
            downloadServiceImpl.LJII = null;
            downloadServiceImpl.LJIIIIZZ = null;
        }
        DownloadServiceImpl downloadServiceImpl2 = C652510Pbq.LIZ().s;
        if (downloadServiceImpl2 != null) {
            SoloKtvOrderSongDataContext.e.getClass();
            InterfaceC271390Ada interfaceC271390AdaLIZIZ = SoloKtvOrderSongDataContext.Companion.LIZIZ();
            if (interfaceC271390AdaLIZIZ == null || (c270860AcjTj = interfaceC271390AdaLIZIZ.Tj(FirstLevelTab.OrderSongTab.getValue())) == null || (str2 = c270860AcjTj.LIZ) == null) {
                str2 = "recommend";
            }
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(node, "node");
            downloadServiceImpl2.LJFF = context;
            downloadServiceImpl2.LJI = node;
            downloadServiceImpl2.LJII = str;
            downloadServiceImpl2.LJIIIIZZ = str2;
        }
        C653560PdX.LIZ.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, (Class<?>) PracticeSongActivity.class);
        intent.setFlags(268435456);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        C652520Pbr.LIZ.LJIILIIL(0);
    }

    public final void Yk1(long j, List list, boolean z) {
        Activity topActivity;
        IMiddlewareLiveService liveService;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://webcast_room?room_id=");
        sb.append(j);
        sb.append("&enter_from_merge=");
        EnterRtChorusRoomSource enterRtChorusRoomSource = EnterRtChorusRoomSource.SOLO_KTV_PAGE;
        sb.append(enterRtChorusRoomSource.getPair().getFirst());
        sb.append("&enter_method=");
        sb.append(enterRtChorusRoomSource.getPair().getSecond());
        String strRelease = StringBuilderCache.release(sb);
        if (z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append("&auto_link_mic=");
            sb2.append(z);
            sb2.append("&action=join_chorus");
            strRelease = StringBuilderCache.release(sb2);
        }
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(j);
        if (Lists.notEmpty(list) && list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(((Number) it.next()).longValue());
            }
        }
        String string = jSONArray.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append("&enable_feed_drawer=1&room_id_list=");
        sb3.append(string);
        String strRelease2 = StringBuilderCache.release(sb3);
        IMiddlewareHostApp iMiddlewareHostApp = (IMiddlewareHostApp) ServiceManager.getService(IMiddlewareHostApp.class);
        if (iMiddlewareHostApp != null && (topActivity = iMiddlewareHostApp.getTopActivity()) != null && (liveService = TTLiveServiceMiddleware.getLiveService()) != null) {
            liveService.handleSchema(topActivity, Uri.parse(strRelease2));
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [X.0Acb] */
    @Override // X.InterfaceC270890Acm
    public final void TQ(final Context context, MusicPanel musicPanel, RecyclerView.ViewHolder viewHolder, AddSongSourceType addSongSourceType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        Intrinsics.checkNotNullParameter(addSongSourceType, "addSongSourceType");
        C652520Pbr c652520Pbr = C652520Pbr.LIZ;
        c652520Pbr.getClass();
        JSONObject jSONObject = new JSONObject();
        c652520Pbr.LJIIL(jSONObject);
        C0CKT c0ckt = C0CKT.LIZ;
        LinkMonitorData linkMonitorData = LinkMonitorData.BusinessSoloKtvOrderSongClick;
        C0CKT.LJIJJLI(c0ckt, linkMonitorData, jSONObject, LiveTracingMonitor.EventModule.SOLO_KTV, 0, null, false, null, 120);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("api call fail:");
        sb.append(linkMonitorData.getEventTypeValue());
        sb.append(", extra:");
        sb.append(jSONObject);
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SoloKtvFullLinkMonitor");
        sb2.append(" :");
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(C652520Pbr.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        if (addSongSourceType.getValue() != AddSongSourceType.SCHEME.getValue()) {
            C653580PdZ.G.getClass();
            C652510Pbq.LIZ().f1964t = true;
        }
        final C652320PbX c652320PbX = new C652320PbX(musicPanel, ModeType.SOLO_KTV);
        InterfaceC270740AcX<LinkCheckResult> interfaceC270740AcXLIZ = null;
        if (viewHolder != null) {
            C652710PcA.LJJIJLIJ(c652320PbX.LIZ, "sing", null, null);
        }
        final ?? r2 = new InterfaceC270730AcW() { // from class: X.0Acb
            @Override // X.InterfaceC270730AcW
            public final void onFailed() {
                C652520Pbr.LIZ.LJIILIIL(1);
            }

            @Override // X.InterfaceC270730AcW
            public final void onSuccess() {
                String idString;
                boolean z;
                boolean zLIZ;
                ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
                Collection<ILinkPlayerInfoBridge> onlineUserList;
                String idString2;
                IMiddlewareUserCenter iMiddlewareUserCenterUser;
                IBaseUser currentUser;
                final SoloKtvOrderSongViewModel soloKtvOrderSongViewModel = this.LIZ;
                final Context context2 = context;
                final C652320PbX c652320PbX2 = c652320PbX;
                soloKtvOrderSongViewModel.getClass();
                C652510Pbq c652510Pbq = C653580PdZ.G;
                c652510Pbq.getClass();
                final String str = C652510Pbq.LIZ().l;
                c652510Pbq.getClass();
                InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
                if (interfaceC1162704ZyAl1 != null) {
                    interfaceC1162704ZyAl1.setValue(c652320PbX2.LIZ);
                }
                final IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (currentUser = iMiddlewareUserCenterUser.getCurrentUser()) != null) {
                    idString = currentUser.getIdString();
                } else {
                    idString = null;
                }
                if (iInteractService != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null && (onlineUserList = linkUserInfoCenter.getOnlineUserList()) != null) {
                    z = false;
                    for (ILinkPlayerInfoBridge iLinkPlayerInfoBridge : onlineUserList) {
                        if (idString != null) {
                            IBaseUser user = iLinkPlayerInfoBridge.getUser();
                            if (user != null) {
                                idString2 = user.getIdString();
                            } else {
                                idString2 = null;
                            }
                            if (Intrinsics.areEqual(idString2, idString)) {
                                z = true;
                            }
                        }
                    }
                } else {
                    z = false;
                }
                Intrinsics.checkNotNull(iInteractService);
                C04NE interactFloatWindowService = iInteractService.getInteractFloatWindowService();
                if (interactFloatWindowService != null) {
                    zLIZ = ((C0CAZ) interactFloatWindowService).LIZ();
                } else {
                    zLIZ = false;
                }
                boolean zIsInAvCallFloatWindow = ((IMiddlewareHostBusiness) ServiceManager.LJIIJ(IMiddlewareHostBusiness.class)).isInAvCallFloatWindow();
                NewPluginType newPluginType = NewPluginType.IESVideoClipLibPlugin;
                if (newPluginType.isInstalled() && newPluginType.checkLoaded()) {
                    if (z) {
                        C653560PdX c653560PdX = C653560PdX.LIZ;
                        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11af9b);
                        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11af9d);
                        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                        ALambdaS77S1300000_5 aLambdaS77S1300000_5 = new ALambdaS77S1300000_5(soloKtvOrderSongViewModel, context2, c652320PbX2, str, 0);
                        c653560PdX.getClass();
                        C653560PdX.LJIIJJI(context2, strLJJIII, "取消", strLJJIII2, "", null, aLambdaS77S1300000_5);
                        return;
                    }
                    if (zIsInAvCallFloatWindow) {
                        ToastUtil.centerToast(R.string.__res_0x7f11af89);
                        C652520Pbr.LIZ.LJIILIIL(3);
                        return;
                    }
                    if (zLIZ) {
                        C653560PdX c653560PdX2 = C653560PdX.LIZ;
                        String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f11af9b);
                        Intrinsics.checkNotNullExpressionValue(strLJJIII3, "getString(...)");
                        String strLJJIII4 = C1621630sBy.LJJIII(R.string.__res_0x7f11af9d);
                        Intrinsics.checkNotNullExpressionValue(strLJJIII4, "getString(...)");
                        AFLambdaS301S0000000_5 aFLambdaS301S0000000_5 = AFLambdaS301S0000000_5.get$arr$(686);
                        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.live.soloktv.karaokestation.viewmodel.SoloKtvOrderSongViewModel$realOrderSong$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                IInteractService iInteractService2 = iInteractService;
                                Intrinsics.checkNotNull(iInteractService2);
                                if (iInteractService2.getInteractFloatWindowService() != null) {
                                    String str2 = LinkmicOnlineFloatWindowManager.W;
                                    C04OI.LIZ().LLLLJI();
                                    C04OI.LIZ().LLJZIJLIL("small_window_close");
                                    IInnerFloatWindowManager.DefaultImpls.dismissFloatWindow$default(C04OI.LIZ(), 0L, null, false, 6, null);
                                }
                                SoloKtvOrderSongViewModel soloKtvOrderSongViewModel2 = soloKtvOrderSongViewModel;
                                Context context3 = context2;
                                C652340PbZ c652340PbZ = c652320PbX2;
                                String str3 = str;
                                soloKtvOrderSongViewModel2.getClass();
                                SoloKtvOrderSongViewModel.Zk1(context3, c652340PbZ, str3);
                                return Unit.INSTANCE;
                            }
                        };
                        c653560PdX2.getClass();
                        C653560PdX.LJIIJJI(context2, strLJJIII3, "取消", strLJJIII4, "", aFLambdaS301S0000000_5, function0);
                        return;
                    }
                    SoloKtvOrderSongViewModel.Zk1(context2, c652320PbX2, str);
                    return;
                }
                ToastUtil.centerToast(R.string.__res_0x7f11afa4);
                C652520Pbr.LIZ.LJIILIIL(9999);
            }
        };
        ArrayList arrayList = new ArrayList();
        arrayList.add(new InterfaceC270290Abo(context) { // from class: X.0Abq
            public final Context LIZ;

            @Override // X.InterfaceC270290Abo
            public final InterfaceC270740AcX<LinkCheckResult> LIZ(InterfaceC270740AcX<LinkCheckResult> interfaceC270740AcX) {
                return new C1I6F(this.LIZ, interfaceC270740AcX);
            }

            {
                Intrinsics.checkNotNullParameter(context, "context");
                this.LIZ = context;
            }
        });
        arrayList.add(new InterfaceC270290Abo(context) { // from class: X.0Abp
            public final Context LIZ;

            @Override // X.InterfaceC270290Abo
            public final InterfaceC270740AcX<LinkCheckResult> LIZ(InterfaceC270740AcX<LinkCheckResult> interfaceC270740AcX) {
                return new C1I6E(this.LIZ, interfaceC270740AcX);
            }

            {
                Intrinsics.checkNotNullParameter(context, "context");
                this.LIZ = context;
            }
        });
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            interfaceC270740AcXLIZ = ((InterfaceC270290Abo) it.next()).LIZ(interfaceC270740AcXLIZ);
        }
        new C1GK6(interfaceC270740AcXLIZ).LIZIZ(new C1GK7<LinkCheckResult>() { // from class: X.0AcV
            @Override // X.C1GK7
            public final void LIZJ() {
                r2.onSuccess();
                String strLIZIZ2 = C269880Ab9.LIZIZ();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("SoloKtvOrderSongViewModel");
                sb3.append(" :");
                sb3.append("permission check success");
                sb3.append(", invoke class :");
                sb3.append(C270720AcV.class.getSimpleName());
                ALogger.i(strLIZIZ2, StringBuilderCache.release(sb3));
            }

            @Override // X.C1GK7
            public final void LIZ(BaseCheckException exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                r2.onFailed();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("permission check failed, exception: ");
                sb3.append(exception.getDetailMessage());
                String strRelease2 = StringBuilderCache.release(sb3);
                String strLIZIZ2 = C269880Ab9.LIZIZ();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("SoloKtvOrderSongViewModel");
                sb4.append(" :");
                sb4.append(strRelease2);
                sb4.append(", invoke class :");
                sb4.append(C270720AcV.class.getSimpleName());
                ALogger.i(strLIZIZ2, StringBuilderCache.release(sb4));
            }
        });
    }
}
