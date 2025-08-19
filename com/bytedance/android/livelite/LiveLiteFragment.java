package com.bytedance.android.livelite;

import X.AbstractC279990ArS;
import X.AbstractC280870Ass;
import X.C08V1;
import X.C277250An2;
import X.C280020ArV;
import X.C280240Arr;
import X.C280340As1;
import X.C280460AsD;
import X.C280470AsE;
import X.C280580AsP;
import X.C280780Asj;
import X.C280910Asw;
import X.C280950At0;
import X.C437480Gyt;
import X.C903750ZQs;
import X.InterfaceC1643206Ot;
import X.InterfaceC280480AsF;
import X.InterfaceC280590AsQ;
import X.InterfaceC280790Ask;
import Y.ACListenerS18S0200000_4;
import Y.AObjectS146S0100000_6;
import android.app.Activity;
import android.content.Context;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.collection.RenamedArrayMap;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.livelite.LiveLiteFragment;
import com.bytedance.android.livelite.event.LiveLiteEvent;
import com.bytedance.android.livelite.network.NetworkUtils;
import com.bytedance.android.livelite.progress.ProgressViewHolderImpl;
import com.bytedance.android.livelite.room.LiveLiteRoomListProvider;
import com.bytedance.android.livelite.utils.ALogger;
import com.bytedance.android.livelite.view.LiveLiteCoverView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS419S0000000_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public abstract class LiveLiteFragment extends C280470AsE {
    public static final /* synthetic */ int B = 0;
    public int A;
    public final TransmitHandler e;
    public LiveVerticalViewPager f;
    public FrameLayout g;
    public C280460AsD h;
    public LiveLiteRoomListProvider j;
    public C280240Arr k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC280480AsF f6214m;
    public final C437480Gyt n;
    public Pair<String, String> o;
    public final Lazy p;
    public long q;
    public boolean r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public int f6215t;
    public final CopyOnWriteArraySet<InterfaceC280790Ask> u;
    public final C280580AsP v;
    public final C280780Asj w;
    public final Function2<? super View, ? super AbstractC280870Ass, Unit> x;
    public final C280340As1 y;
    public boolean z;

    @Override // X.C280470AsE, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livelite/LiveLiteFragment";
    }

    @Override // X.C280470AsE, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LiveLiteFragment";
    }

    public abstract void wV(Function1<? super Long, Unit> function1);

    public final boolean BV() {
        if (this.c && this.z) {
            return true;
        }
        return false;
    }

    @Override // X.C280470AsE, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        InterfaceC280480AsF interfaceC280480AsF = this.f6214m;
        if (interfaceC280480AsF != null) {
            interfaceC280480AsF.release();
        }
        this.f6214m = null;
    }

    @Override // X.C280470AsE, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        ALogger.LIZJ("LiveLiteFragment", "onPause");
        AV();
    }

    @Override // X.C280470AsE, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        ALogger.LIZJ("LiveLiteFragment", "onResume");
        AV();
    }

    public final void CV() {
        ALogger.LIZJ("LiveLiteFragment", "resetViews");
        LiveVerticalViewPager liveVerticalViewPager = this.f;
        if (liveVerticalViewPager != null) {
            liveVerticalViewPager.setAdapter(null);
        }
        C280460AsD c280460AsD = this.h;
        if (c280460AsD != null) {
            GV();
            AbstractC279990ArS abstractC279990ArS = c280460AsD.a;
            ((HashSet) abstractC279990ArS.LIZ).remove(c280460AsD.b);
            c280460AsD.c.clear();
            this.h = null;
        }
        C280240Arr c280240Arr = this.k;
        if (c280240Arr != null) {
            c280240Arr.c = null;
            this.k = null;
        }
        LiveLiteRoomListProvider liveLiteRoomListProvider = this.j;
        if (liveLiteRoomListProvider != null) {
            liveLiteRoomListProvider.LIZ();
            this.j = null;
        }
    }

    public final void EV() {
        LiveData<Boolean> enterRoom;
        if (!this.d || this.l) {
            return;
        }
        this.l = true;
        InterfaceC280480AsF interfaceC280480AsF = this.f6214m;
        if (interfaceC280480AsF != null) {
            interfaceC280480AsF.init();
        }
        InterfaceC280480AsF interfaceC280480AsF2 = this.f6214m;
        if (interfaceC280480AsF2 != null && (enterRoom = interfaceC280480AsF2.getEnterRoom()) != null) {
            enterRoom.observe(this, new AObjectS146S0100000_6(this, 65));
        }
    }

    public final void GV() {
        LiveVerticalViewPager liveVerticalViewPager = this.f;
        if (liveVerticalViewPager == null) {
            return;
        }
        int currentItem = liveVerticalViewPager.getCurrentItem();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryStopCurrentStream: ");
        sb.append(currentItem);
        ALogger.LIZJ("LiveLiteFragment", StringBuilderCache.release(sb));
        LiveLiteCoverView liveLiteCoverViewZV = zV(currentItem);
        if (liveLiteCoverViewZV == null) {
            return;
        }
        liveLiteCoverViewZV.LJIIIZ();
    }

    public final void tryLoadMore() {
        LiveVerticalViewPager liveVerticalViewPager;
        int currentItem;
        C280460AsD c280460AsD;
        LiveLiteRoomListProvider liveLiteRoomListProvider;
        if (C280950At0.LIZ().enableSlideUpDown() && (liveVerticalViewPager = this.f) != null && (currentItem = liveVerticalViewPager.getCurrentItem()) >= 0 && (c280460AsD = this.h) != null && c280460AsD.getCount() - currentItem <= 5 && (liveLiteRoomListProvider = this.j) != null) {
            liveLiteRoomListProvider.LJI();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final LiveLiteCoverView xV() {
        C280460AsD c280460AsD = this.h;
        LiveVerticalViewPager liveVerticalViewPager = this.f;
        if (c280460AsD != null && c280460AsD.getCount() != 0 && liveVerticalViewPager != null) {
            int currentItem = liveVerticalViewPager.getCurrentItem();
            RenamedArrayMap renamedArrayMap = c280460AsD.c;
            Bundle bundle = ((LiveLiteRoomListProvider) c280460AsD.a).LJ.get(currentItem);
            Intrinsics.checkNotNullExpressionValue(bundle, "get(...)");
            return (LiveLiteCoverView) renamedArrayMap.get(C277250An2.LIZ(bundle));
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0AsP] */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0As1] */
    public LiveLiteFragment() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LiveLiteFragment_<init>_handler");
        this.e = transmitHandler;
        this.n = new C437480Gyt();
        this.o = TuplesKt.to("", "");
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 171));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 172));
        this.f6215t = -1;
        this.u = new CopyOnWriteArraySet<>();
        this.v = new InterfaceC280590AsQ() { // from class: X.0AsP
            @Override // X.InterfaceC280590AsQ
            public final void LIZ(NetworkUtils.NetworkType networkType) {
                FragmentActivity activity = this.LIZ.getActivity();
                if (activity == null) {
                    return;
                }
                if (networkType == NetworkUtils.NetworkType.NONE) {
                    C0BUO.LIZ(activity, activity.getString(R.string.__res_0x7f119ff6), 0);
                }
                NetworkUtils.NetworkType networkTypeLIZ = NetworkUtils.LIZ(activity);
                if (NetworkUtils.NetworkType.MOBILE_2G == networkTypeLIZ || NetworkUtils.NetworkType.MOBILE_3G == networkTypeLIZ || NetworkUtils.NetworkType.MOBILE_4G == networkTypeLIZ || NetworkUtils.NetworkType.MOBILE_5G == networkTypeLIZ || NetworkUtils.NetworkType.MOBILE == networkTypeLIZ) {
                    String string = activity.getString(R.string.__res_0x7f119fee);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    C0BUO.LIZIZ(1, activity, string);
                }
            }
        };
        this.w = new C280780Asj(this);
        this.x = AFLambdaS419S0000000_6.get$arr$(1);
        this.y = new InterfaceC1643206Ot() { // from class: X.0As1
            @Override // X.InterfaceC1643206Ot
            public final void LIZJ() {
                ALogger.LIZJ("LiveLiteFragment", "roomActionCallback#onStream tryShowLivePluginInfo");
                this.LIZ.EV();
            }

            @Override // X.InterfaceC1643206Ot
            public final void onClose() {
                ALogger.LIZJ("LiveLiteFragment", "roomActionCallback#onClose finish activity");
                this.LIZ.f6215t = 1;
                ALogger.LIZJ("LiveLiteFragment", "click close button to finish");
                Activity activityLIZ = C280860Asr.LIZ(this.LIZ.getContext());
                if (activityLIZ != null) {
                    activityLIZ.finish();
                }
            }

            @Override // X.InterfaceC1643206Ot
            public final void LIZ(long j) {
                LiveLiteRoomListProvider liveLiteRoomListProvider;
                Long roomId;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("roomActionCallback#onRoomFinish onRoomFinished roomId: ");
                sb.append(j);
                ALogger.LIZJ("LiveLiteFragment", StringBuilderCache.release(sb));
                final LiveLiteFragment liveLiteFragment = this.LIZ;
                liveLiteFragment.getClass();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onRoomFinished, roomId: ");
                sb2.append(j);
                ALogger.LIZJ("LiveLiteFragment", StringBuilderCache.release(sb2));
                FragmentActivity activity = liveLiteFragment.getActivity();
                if (activity != null && (liveLiteRoomListProvider = liveLiteFragment.j) != null) {
                    LiveLiteCoverView liveLiteCoverViewXV = liveLiteFragment.xV();
                    if (liveLiteCoverViewXV != null && (roomId = liveLiteCoverViewXV.getRoomId()) != null && roomId.longValue() == j) {
                        int iLJFF = liveLiteRoomListProvider.LJFF(j);
                        if (iLJFF < 0) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("onRoomFinished remove: ");
                            sb3.append(false);
                            ALogger.LIZJ("LiveLiteFragment", StringBuilderCache.release(sb3));
                            return;
                        }
                        liveLiteRoomListProvider.LIZLLL.remove(iLJFF);
                        liveLiteRoomListProvider.LJ.remove(iLJFF);
                        liveLiteRoomListProvider.LJFF.remove(iLJFF);
                        Iterator it = ((HashSet) liveLiteRoomListProvider.LIZ).iterator();
                        while (it.hasNext()) {
                            ((InterfaceC279980ArR) it.next()).onChange();
                        }
                        if (C280950At0.LIZ().enableSlideUpDown()) {
                            ALogger.LIZJ("LiveLiteFragment", "onRoomFinished slide to next room");
                            C0BUO.LIZ(activity, activity.getResources().getString(R.string.__res_0x7f119fec), 0);
                            liveLiteFragment.e.post(new Runnable() { // from class: X.0As0
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    liveLiteFragment.tryLoadMore();
                                }
                            });
                            return;
                        }
                        liveLiteFragment.f6215t = 2;
                        ALogger.LIZJ("LiveLiteFragment", "onRoomFinished close this room");
                        C0BUO.LIZ(activity, activity.getResources().getString(R.string.__res_0x7f119ff5), 0);
                        FragmentActivity activity2 = liveLiteFragment.getActivity();
                        if (activity2 == null) {
                            return;
                        }
                        activity2.finish();
                        return;
                    }
                    ALogger.LIZJ("LiveLiteFragment", "onRoomFinished not current room finish");
                }
            }

            @Override // X.InterfaceC1643206Ot
            public final boolean LIZIZ(long j, Bundle baseBundle, Bundle extraBundle) {
                Intrinsics.checkNotNullParameter(baseBundle, "baseBundle");
                Intrinsics.checkNotNullParameter(extraBundle, "extraBundle");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("roomActionCallback#enterRoom doEnterRoom roomId: ");
                sb.append(j);
                ALogger.LIZJ("LiveLiteFragment", StringBuilderCache.release(sb));
                return this.LIZ.vV(j, baseBundle, extraBundle);
            }
        };
        this.A = 1;
    }

    public final void AV() {
        if (BV() && this.A == 0) {
            ALogger.LIZJ("LiveLiteFragment", "handleVisibleChanged 1");
            return;
        }
        if (!BV() && this.A == 1) {
            ALogger.LIZJ("LiveLiteFragment", "handleVisibleChanged 2");
            return;
        }
        if (BV()) {
            ALogger.LIZJ("LiveLiteFragment", "handleVisibleChanged 3");
            this.A = 0;
            LiveVerticalViewPager liveVerticalViewPager = this.f;
            if (liveVerticalViewPager != null) {
                int currentItem = liveVerticalViewPager.getCurrentItem();
                ALogger.LIZJ("LiveLiteFragment", "doOnRealResume pullStream(true)");
                FV(currentItem, true);
                return;
            }
            return;
        }
        ALogger.LIZJ("LiveLiteFragment", "handleVisibleChanged 4");
        this.A = 1;
        GV();
    }

    @Override // X.C280470AsE, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        CV();
        LiveLiteEvent.LIZ.LIZJ(this.f6215t, this.q);
        C437480Gyt c437480Gyt = this.n;
        WeakReference<Context> weakReference = c437480Gyt.LIZ;
        if (weakReference != null && weakReference.get() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(c437480Gyt.LIZ.get(), c437480Gyt);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv12.liv626", "unbi", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        C437480Gyt c437480Gyt2 = this.n;
        C280580AsP c280580AsP = this.v;
        Iterator it = ((ArrayList) c437480Gyt2.LIZJ).iterator();
        while (it.hasNext()) {
            Reference reference = (Reference) it.next();
            if (reference != null && reference.get() == c280580AsP) {
                ((ArrayList) c437480Gyt2.LIZJ).remove(reference);
                return;
            }
        }
    }

    /* renamed from: com.bytedance.android.livelite.LiveLiteFragment$onActivityCreated$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Long, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, LiveLiteFragment.class, "onGetInitRoomId", "onGetInitRoomId(J)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Long l) throws Resources.NotFoundException {
            invoke(l.longValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Removed duplicated region for block: B:151:0x03e6  */
        /* JADX WARN: Type inference failed for: r3v38, types: [X.0AsD] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void invoke(long r29) throws android.content.res.Resources.NotFoundException {
            /*
                Method dump skipped, instructions count: 1004
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livelite.LiveLiteFragment.AnonymousClass1.invoke(long):void");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        CV();
        EV();
        wV(new AnonymousClass1(this));
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        this.z = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setUserVisibleHint: ");
        sb.append(z);
        ALogger.LIZJ("LiveLiteFragment", StringBuilderCache.release(sb));
        AV();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final LiveLiteCoverView zV(int i) {
        C280460AsD c280460AsD = this.h;
        LiveVerticalViewPager liveVerticalViewPager = this.f;
        if (c280460AsD != null && c280460AsD.getCount() != 0 && liveVerticalViewPager != null && c280460AsD.getCount() > i && i >= 0) {
            RenamedArrayMap renamedArrayMap = c280460AsD.c;
            Bundle bundle = ((LiveLiteRoomListProvider) c280460AsD.a).LJ.get(i);
            Intrinsics.checkNotNullExpressionValue(bundle, "get(...)");
            return (LiveLiteCoverView) renamedArrayMap.get(C277250An2.LIZ(bundle));
        }
        return null;
    }

    @Override // X.C280470AsE, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C437480Gyt c437480Gyt = this.n;
            c437480Gyt.getClass();
            c437480Gyt.LIZ = new WeakReference<>(activity);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(activity, c437480Gyt, intentFilter);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.liv12.liv626", "bi", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            c437480Gyt.LIZIZ = NetworkUtils.LIZ(activity);
        }
        C437480Gyt c437480Gyt2 = this.n;
        C280580AsP c280580AsP = this.v;
        ((ArrayList) c437480Gyt2.LIZJ).add(new WeakReference(c280580AsP));
    }

    public final boolean uV(Bundle extraBundle) {
        Context context = getContext();
        if (context == null) {
            return false;
        }
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        ALogger.LIZJ("LiveLiteFragment", "startLive with enterRoomId");
        Intrinsics.checkNotNullParameter(extraBundle, "extraBundle");
        long j = arguments.getLong("LiveLiteFragment_room_id", 0L);
        String string = arguments.getString("LiveLiteFragment_origin_url", null);
        if (string != null && string.length() != 0) {
            C280950At0.LIZ().startLive(context, j, string, extraBundle);
            return true;
        }
        Bundle bundle = arguments.getBundle("LiveLiteFragment_origin_bundle");
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putAll(extraBundle);
        C280950At0.LIZ().startLiveByBundle(context, j, bundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("companion startLiveByBundle, roomId: ");
        sb.append(j);
        ALogger.LIZJ("LiveLiteFragment", StringBuilderCache.release(sb));
        return true;
    }

    public final void FV(int i, boolean z) {
        Room room;
        C280910Asw c280910Asw;
        LiveLiteRoomListProvider liveLiteRoomListProvider = this.j;
        if (liveLiteRoomListProvider == null || i < 0 || i >= liveLiteRoomListProvider.LJ.size() || (room = liveLiteRoomListProvider.LIZLLL.get(i)) == null || room.getRoomId() <= 0 || room.getOwner() == null) {
            room = null;
        }
        if (room == null) {
            ALogger.LIZJ("LiveLiteFragment", "tryStartPullStream no valid room");
            return;
        }
        LiveLiteCoverView liveLiteCoverViewZV = zV(i);
        if (liveLiteCoverViewZV == null) {
            ALogger.LIZJ("LiveLiteFragment", "tryStartPullStream no valid CoverView");
            return;
        }
        IRenderView.RenderViewType renderViewType = IRenderView.RenderViewType.KEEP_TEXTURE_RENDER_VIEW;
        LivePlayerScene.LIZ.getClass();
        if (liveLiteCoverViewZV.LJIILJJIL(room, room.buildPullUrl(), new C903750ZQs(LivePlayerScene.LIZJ, String.valueOf(room.getRoomId()), null, true, false, false, renderViewType, false, 1908), false)) {
            liveLiteCoverViewZV.LIZLLL();
        }
        InterfaceC280480AsF interfaceC280480AsF = this.f6214m;
        if ((interfaceC280480AsF instanceof C280910Asw) && (c280910Asw = (C280910Asw) interfaceC280480AsF) != null) {
            c280910Asw.LJIILL = room;
            c280910Asw.LIZ();
        }
        if (z) {
            liveLiteCoverViewZV.LJIIIIZZ();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        InterfaceC280480AsF progressViewHolderImpl;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3f07, viewGroup, false);
        this.f = (LiveVerticalViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.viewpager);
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.container);
        this.g = frameLayout;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06206a));
        }
        C08V1 c08v1 = C280950At0.LIZJ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.o_t_res_0x7f0a658f);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        if (c08v1 == null) {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            progressViewHolderImpl = new C280910Asw(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this);
        } else {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            progressViewHolderImpl = new ProgressViewHolderImpl(c08v1, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, viewLifecycleOwner);
        }
        this.f6214m = progressViewHolderImpl;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS18S0200000_4(c08v1, this, 23));
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public boolean vV(long j, Bundle baseBundle, Bundle extraBundle) {
        Bundle bundle;
        Intrinsics.checkNotNullParameter(baseBundle, "baseBundle");
        Intrinsics.checkNotNullParameter(extraBundle, "extraBundle");
        Context context = getContext();
        if (context == null) {
            return false;
        }
        Bundle arguments = getArguments();
        if (arguments == null) {
            ALogger.LIZ("LiveLiteFragment", "enterRoom args is null");
            return false;
        }
        this.f6215t = 0;
        Bundle arguments2 = getArguments();
        if (arguments2 != null && (bundle = arguments2.getBundle("LiveLiteFragment_origin_bundle")) != null) {
            boolean z = bundle.getBoolean("live_lite_overlap_status_bar", false);
            extraBundle.putBoolean("live_lite_overlap_status_bar", z);
            if (z) {
                boolean z2 = bundle.getBoolean("enter_preview_smooth", false);
                Bundle bundleLIZ = C280020ArV.LIZ(bundle);
                int i = -1;
                if (bundleLIZ != null) {
                    i = bundleLIZ.getInt("live.intent.extra.EXTRA_INTERACTION_LAYER_MARGIN_TOP", -1);
                }
                extraBundle.putBoolean("enter_preview_smooth", z2);
                Bundle bundleLIZ2 = C280020ArV.LIZ(baseBundle);
                if (bundleLIZ2 != null) {
                    bundleLIZ2.putInt("live.intent.extra.EXTRA_INTERACTION_LAYER_MARGIN_TOP", i);
                }
            }
        }
        if (j == arguments.getLong("LiveLiteFragment_room_id")) {
            return uV(extraBundle);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putAll(baseBundle);
        bundle2.putAll(extraBundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startLive with otherRoomId roomId: ");
        sb.append(j);
        ALogger.LIZJ("LiveLiteFragment", StringBuilderCache.release(sb));
        C280950At0.LIZ().startLiveByBundle(context, j, bundle2);
        return true;
    }
}
