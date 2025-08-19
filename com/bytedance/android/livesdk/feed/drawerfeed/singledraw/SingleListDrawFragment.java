package com.bytedance.android.livesdk.feed.drawerfeed.singledraw;

import X.AbstractC285920B2l;
import X.AbstractC286040B2x;
import X.C04YA;
import X.C06MN;
import X.C0XF0;
import X.C1141304Rs;
import X.C1485580oeX;
import X.C1EUQ;
import X.C2284211EMe;
import X.C285840B2d;
import X.C285910B2k;
import X.C285990B2s;
import X.C286010B2u;
import X.C286030B2w;
import X.C286050B2y;
import X.C286060B2z;
import X.C849740XEz;
import Y.ACListenerS19S0200000_6;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS41S0100000_3;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS94S0100000_6;
import Y.AObjectS146S0100000_6;
import Y.ASListenerS0S0200000_6;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.ui.CenterScrollLayoutManager;
import com.bytedance.android.live.ui.FadingEdgeRecyclerview;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.pullrefresh.DoubleBallSwipeRefreshLayout;
import com.bytedance.android.livesdk.feed.drawerfeed.singledraw.SingleListDrawFragment;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS35S0100100_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import me.drakeet.multitype.Items;

/* loaded from: classes52.dex */
public final class SingleListDrawFragment extends C04YA {
    public C285840B2d B;
    public ViewGroup C;
    public TextView D;
    public LambdaSubscriber F;
    public View d;
    public C286050B2y e;
    public C286060B2z g;
    public ViewGroup h;
    public DoubleBallSwipeRefreshLayout j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f6441m;
    public View n;
    public View o;
    public ViewGroup p;
    public FadingEdgeRecyclerview q;
    public FadingEdgeRecyclerview r;
    public CenterScrollLayoutManager s;

    /* renamed from: t, reason: collision with root package name */
    public View f6442t;
    public View u;
    public View v;
    public View w;
    public View x;
    public View y;
    public final String c = "yellow_keva";
    public final C285990B2s f = new AbstractC286040B2x() { // from class: X.0B2s
        public Disposable LIZLLL;

        @Override // X.AbstractC286040B2x
        public final void LIZ() {
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x001a  */
        @Override // X.AbstractC286040B2x
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZIZ(long r10) {
            /*
                r9 = this;
                r2 = r9
                X.0B2y r1 = r2.LIZIZ
                if (r1 == 0) goto L1a
                r0 = 2
                r1.i = r0
                X.0B2l r0 = r1.d
                if (r0 == 0) goto L1a
                com.bytedance.android.live.base.model.feed.FeedExtra r0 = r0.LJ
                if (r0 == 0) goto L1a
                long r4 = r0.g
            L12:
                java.lang.String r8 = "feed_loadmore"
                r3 = 2
                r6 = r10
                r2.LJ(r3, r4, r6, r8)
                return
            L1a:
                r4 = 0
                goto L12
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C285990B2s.LIZIZ(long):void");
        }

        @Override // X.AbstractC286040B2x
        public final void LIZJ(long j) {
            C286050B2y c286050B2y = this.LIZIZ;
            if (c286050B2y != null) {
                c286050B2y.i = 1;
            }
            LJ(1, 0L, j, "enter_auto");
        }

        @Override // X.AbstractC286040B2x
        public final void LIZLLL(long j) {
            AbstractC285920B2l abstractC285920B2l;
            LinkedList<FeedItem> linkedList;
            NextLiveData<C285910B2k> nextLiveData;
            List listEmptyList;
            AbstractC285920B2l abstractC285920B2l2;
            C286050B2y c286050B2y = this.LIZIZ;
            if (c286050B2y != null) {
                c286050B2y.i = 0;
                if (c286050B2y != null && (abstractC285920B2l = c286050B2y.d) != null && (linkedList = abstractC285920B2l.LIZLLL) != null && (!linkedList.isEmpty())) {
                    C286060B2z c286060B2z = this.LIZ;
                    if (c286060B2z != null && (nextLiveData = c286060B2z.c) != null) {
                        C286050B2y c286050B2y2 = this.LIZIZ;
                        if (c286050B2y2 == null || (abstractC285920B2l2 = c286050B2y2.d) == null || (listEmptyList = abstractC285920B2l2.LIZLLL) == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        nextLiveData.postValue(new C285910B2k(listEmptyList, true));
                        return;
                    }
                    return;
                }
            }
            LJ(0, 0L, j, "enter_auto");
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x002a  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x008c  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x014d  */
        /* JADX WARN: Removed duplicated region for block: B:78:0x01b5  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LJ(final int r20, long r21, final long r23, java.lang.String r25) {
            /*
                Method dump skipped, instructions count: 446
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C285990B2s.LJ(int, long, long, java.lang.String):void");
        }
    };
    public final Keva z = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("draw_history", 0);
    public final C849740XEz A = new C849740XEz();
    public final CompositeDisposable E = new CompositeDisposable();
    public final C06MN G = new LiveEmptyObserver<IBaseUser>() { // from class: X.06MN
        @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.Observer
        public final void onSubscribe(Disposable d) {
            Intrinsics.checkNotNullParameter(d, "d");
            this.a.E.add(d);
        }
    };

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/feed/drawerfeed/singledraw/SingleListDrawFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SingleListDrawFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
    }

    public final void wV() {
        IRoomService iRoomService = (IRoomService) ServiceManager.LJIIJ(IRoomService.class);
        FragmentActivity activity = getActivity();
        Bundle bundle = new Bundle();
        bundle.putBoolean("LIVE_DRAW_DIALOG_OPEN_SEARCH", true);
        iRoomService.openDrawer(activity, true, bundle, null);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        Disposable disposableSubscribe;
        super.onDestroy();
        C286050B2y c286050B2y = this.e;
        if (c286050B2y != null) {
            Observable<Long> observableTimer = Observable.timer(5L, TimeUnit.MINUTES);
            if (observableTimer != null) {
                disposableSubscribe = observableTimer.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(c286050B2y, 562), 331));
            } else {
                disposableSubscribe = null;
            }
            c286050B2y.e = disposableSubscribe;
        }
        C286060B2z c286060B2z = this.g;
        if (c286060B2z != null) {
            c286060B2z.Yk1(this);
        }
        CompositeDisposable compositeDisposable = this.E;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
        CompositeDisposable compositeDisposable2 = this.E;
        if (compositeDisposable2 != null) {
            compositeDisposable2.dispose();
        }
    }

    public final void vV() {
        this.z.storeBoolean(this.c, true);
        View view = this.y;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.v;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        IRoomService iRoomService = (IRoomService) ServiceManager.LJIIJ(IRoomService.class);
        FragmentActivity activity = getActivity();
        Bundle bundle = new Bundle();
        bundle.putBoolean("LIVE_DRAW_DIALOG_OPEN_HISTORY", true);
        iRoomService.openDrawer(activity, true, bundle, null);
    }

    public static void zV(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            if (view != null) {
                int i = 0;
                if (view.getVisibility() != 8) {
                    i = 8;
                }
                view.setVisibility(i);
            }
        }
    }

    public final void xV(long j) {
        List<C2284211EMe> list;
        C849740XEz c849740XEz = this.A;
        Items items = new Items();
        C286050B2y c286050B2y = this.e;
        if (c286050B2y != null && (list = c286050B2y.a) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((C2284211EMe) obj).LJFF() != j) {
                    arrayList.add(obj);
                }
            }
            items.addAll(arrayList);
        }
        c849740XEz.a = items;
        this.A.notifyDataSetChanged();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        NextLiveData<C286030B2w> nextLiveData;
        NextLiveData<C285910B2k> nextLiveData2;
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.g = (C286060B2z) ViewModelProviders.of(activity).get(C286060B2z.class);
            this.e = (C286050B2y) ViewModelProviders.of(activity).get(C286050B2y.class);
        }
        C286060B2z c286060B2z = this.g;
        if (c286060B2z != null && (nextLiveData2 = c286060B2z.c) != null) {
            nextLiveData2.observe(this, new AObjectS146S0100000_6(this, 94));
        }
        C286060B2z c286060B2z2 = this.g;
        if (c286060B2z2 != null && (nextLiveData = c286060B2z2.g) != null) {
            nextLiveData.observe(this, new AObjectS146S0100000_6(this, 95));
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        FadingEdgeRecyclerview fadingEdgeRecyclerview;
        long jLJFF;
        C2284211EMe c2284211EMe;
        C2284211EMe c2284211EMe2;
        FadingEdgeRecyclerview fadingEdgeRecyclerview2;
        long jLJFF2;
        C2284211EMe c2284211EMe3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Context context = getContext();
        if (context != null && (fadingEdgeRecyclerview2 = this.r) != null) {
            CenterScrollLayoutManager centerScrollLayoutManager = new CenterScrollLayoutManager(context);
            centerScrollLayoutManager.setOrientation(1);
            this.B = new C285840B2d(fadingEdgeRecyclerview2, centerScrollLayoutManager, this.g, this, this.e);
            C286050B2y c286050B2y = this.e;
            if (c286050B2y != null && (c2284211EMe3 = c286050B2y.c) != null) {
                jLJFF2 = c2284211EMe3.LJFF();
            } else {
                jLJFF2 = 0;
            }
            uV(jLJFF2, false);
            this.s = centerScrollLayoutManager;
            fadingEdgeRecyclerview2.setLayoutManager(centerScrollLayoutManager);
            fadingEdgeRecyclerview2.setAdapter(this.B);
            fadingEdgeRecyclerview2.addOnScrollListener(new ASListenerS0S0200000_6(centerScrollLayoutManager, this, 1));
        }
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.j;
        if (doubleBallSwipeRefreshLayout != null) {
            doubleBallSwipeRefreshLayout.setOnRefreshListener(new C1EUQ() { // from class: X.0B30
                @Override // X.C1EUQ
                public final void onRefresh() {
                    NextLiveData<Long> nextLiveData;
                    long jLJFF3;
                    AbstractC285920B2l abstractC285920B2l;
                    C2284211EMe c2284211EMe4;
                    SingleListDrawFragment singleListDrawFragment = this.LIZ;
                    C286060B2z c286060B2z = singleListDrawFragment.g;
                    if (c286060B2z != null && (nextLiveData = c286060B2z.a) != null) {
                        C286050B2y c286050B2y2 = singleListDrawFragment.e;
                        if (c286050B2y2 != null && (abstractC285920B2l = c286050B2y2.d) != null && (c2284211EMe4 = abstractC285920B2l.LIZ) != null) {
                            jLJFF3 = c2284211EMe4.LJFF();
                        } else {
                            jLJFF3 = -1;
                        }
                        nextLiveData.setValue(Long.valueOf(jLJFF3));
                    }
                }
            });
        }
        if (this.z.getBoolean(this.c, false)) {
            View view2 = this.v;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            View view3 = this.y;
            if (view3 != null) {
                view3.setVisibility(8);
            }
        }
        C286050B2y c286050B2y2 = this.e;
        if (c286050B2y2 != null && c286050B2y2.b) {
            View view4 = this.d;
            String strLJIIIIZZ = null;
            if (view4 != null) {
                fadingEdgeRecyclerview = (FadingEdgeRecyclerview) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.yd__res_0x7f0a9f72);
            } else {
                fadingEdgeRecyclerview = null;
            }
            this.q = fadingEdgeRecyclerview;
            View view5 = this.k;
            if (view5 != null) {
                view5.setVisibility(0);
            }
            View view6 = this.l;
            if (view6 != null) {
                view6.setVisibility(8);
            }
            TextView textView = this.f6441m;
            if (textView != null) {
                C286050B2y c286050B2y3 = this.e;
                if (c286050B2y3 != null && (c2284211EMe2 = c286050B2y3.c) != null) {
                    strLJIIIIZZ = c2284211EMe2.LJIIIIZZ();
                }
                textView.setText(strLJIIIIZZ);
            }
            View view7 = this.n;
            if (view7 != null) {
                view7.setVisibility(8);
            }
            View view8 = this.o;
            if (view8 != null) {
                view8.setVisibility(0);
            }
            FadingEdgeRecyclerview fadingEdgeRecyclerview3 = this.q;
            if (fadingEdgeRecyclerview3 != null) {
                fadingEdgeRecyclerview3.setLayoutManager(new LinearLayoutManager(fadingEdgeRecyclerview3.getContext(), 1, false));
                C849740XEz c849740XEz = this.A;
                final C286060B2z c286060B2z = this.g;
                c849740XEz.LLLLJI(C2284211EMe.class, new C0XF0<C2284211EMe, C286010B2u>(c286060B2z) { // from class: X.0B2v
                    public final C286060B2z b;

                    {
                        this.b = c286060B2z;
                    }

                    @Override // X.C0XF0
                    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                        Intrinsics.checkNotNullParameter(inflater, "inflater");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3b6c, parent, false);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        return new C286010B2u(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
                    }

                    @Override // X.C0XF0
                    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C2284211EMe c2284211EMe4) {
                        C286010B2u holder = (C286010B2u) viewHolder;
                        C2284211EMe item = c2284211EMe4;
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        Intrinsics.checkNotNullParameter(item, "item");
                        holder.getClass();
                        holder.c.setText(item.LJIIIIZZ());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.a, new ACListenerS19S0200000_6(holder, item, 152));
                    }
                });
                C286050B2y c286050B2y4 = this.e;
                if (c286050B2y4 != null && (c2284211EMe = c286050B2y4.c) != null) {
                    jLJFF = c2284211EMe.LJFF();
                } else {
                    jLJFF = -1;
                }
                xV(jLJFF);
                fadingEdgeRecyclerview3.setAdapter(this.A);
                fadingEdgeRecyclerview3.c = true;
                fadingEdgeRecyclerview3.b = true;
            }
        } else {
            View view9 = this.k;
            if (view9 != null) {
                view9.setVisibility(8);
            }
            View view10 = this.l;
            if (view10 != null) {
                view10.setVisibility(0);
            }
        }
        ViewGroup viewGroup = this.p;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        View view11 = this.f6442t;
        if (view11 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view11, new ACListenerS40S0100000_2(this, 678));
        }
        View view12 = this.u;
        if (view12 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view12, new ACListenerS40S0100000_2(this, 679));
        }
        View view13 = this.w;
        if (view13 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view13, new ACListenerS40S0100000_2(this, 680));
        }
        View view14 = this.x;
        if (view14 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view14, new ACListenerS40S0100000_2(this, 681));
        }
        View view15 = this.k;
        if (view15 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view15, new ACListenerS43S0100000_6(this, 238));
        }
    }

    public final void uV(long j, boolean z) {
        NextLiveData<Long> nextLiveData;
        LinkedList<FeedItem> linkedList;
        C286050B2y c286050B2y;
        AbstractC285920B2l abstractC285920B2l;
        C2284211EMe c2284211EMe;
        String strLJIIIIZZ;
        List<C2284211EMe> list;
        Object next;
        List<C2284211EMe> list2;
        Object next2;
        String strLJIIIIZZ2;
        AbstractC285920B2l abstractC285920B2l2;
        C2284211EMe c2284211EMe2;
        LinkedList<FeedItem> linkedList2;
        AbstractC285920B2l abstractC285920B2l3;
        AbstractC285920B2l next3;
        C286050B2y c286050B2y2 = this.e;
        String strLJIIIIZZ3 = null;
        if (c286050B2y2 != null) {
            ArrayList<AbstractC285920B2l> arrayList = c286050B2y2.f;
            if (arrayList != null) {
                Iterator<AbstractC285920B2l> it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next3 = it.next();
                        if (next3.LJI() == j) {
                            break;
                        }
                    } else {
                        next3 = null;
                        break;
                    }
                }
                abstractC285920B2l3 = next3;
            } else {
                abstractC285920B2l3 = null;
            }
            c286050B2y2.d = abstractC285920B2l3;
        }
        C285840B2d c285840B2d = this.B;
        if (c285840B2d != null && (linkedList2 = c285840B2d.e) != null) {
            linkedList2.clear();
        }
        if (z) {
            C286050B2y c286050B2y3 = this.e;
            String str = "";
            if (c286050B2y3 == null || (abstractC285920B2l2 = c286050B2y3.d) == null || (c2284211EMe2 = abstractC285920B2l2.LIZ) == null || (strLJIIIIZZ = c2284211EMe2.LJIIIIZZ()) == null) {
                strLJIIIIZZ = "";
            }
            C286050B2y c286050B2y4 = this.e;
            if (c286050B2y4 != null && (list2 = c286050B2y4.a) != null) {
                Iterator<T> it2 = list2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        if (((C2284211EMe) next2).LJFF() == j) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                C2284211EMe c2284211EMe3 = (C2284211EMe) next2;
                if (c2284211EMe3 != null && (strLJIIIIZZ2 = c2284211EMe3.LJIIIIZZ()) != null) {
                    str = strLJIIIIZZ2;
                }
            }
            C1141304Rs.LIZIZ(strLJIIIIZZ, str);
            zV(CollectionsKt__CollectionsKt.mutableListOf(this.p, this.h, this.n, this.o));
            TextView textView = this.f6441m;
            if (textView != null) {
                C286050B2y c286050B2y5 = this.e;
                if (c286050B2y5 != null && (list = c286050B2y5.a) != null) {
                    Iterator<T> it3 = list.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            next = it3.next();
                            if (((C2284211EMe) next).LJFF() == j) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C2284211EMe c2284211EMe4 = (C2284211EMe) next;
                    if (c2284211EMe4 != null) {
                        strLJIIIIZZ3 = c2284211EMe4.LJIIIIZZ();
                    }
                }
                textView.setText(strLJIIIIZZ3);
            }
            xV(j);
            ViewGroup viewGroup = this.C;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
        }
        if (!((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isLogin() && (c286050B2y = this.e) != null && (abstractC285920B2l = c286050B2y.d) != null && (c2284211EMe = abstractC285920B2l.LIZ) != null && c2284211EMe.LJIILIIL() == 2) {
            ViewGroup viewGroup2 = this.C;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(0);
            }
            LambdaSubscriber lambdaSubscriber = this.F;
            if (lambdaSubscriber != null) {
                lambdaSubscriber.dispose();
            }
            Flowable<C1485580oeX> flowableCurrentUserStateChange = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().currentUserStateChange();
            final AFLambdaS358S0000000_6 aFLambdaS358S0000000_6 = AFLambdaS358S0000000_6.get$arr$(208);
            Disposable disposableLJJIJ = flowableCurrentUserStateChange.LJIILJJIL(new Predicate(aFLambdaS358S0000000_6) { // from class: X.0B31
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS358S0000000_6, "function");
                    this.a = aFLambdaS358S0000000_6;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).LJJIJ(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(this, j, 98), 329));
            this.F = (LambdaSubscriber) disposableLJJIJ;
            this.E.add(disposableLJJIJ);
            TextView textView2 = this.D;
            if (textView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS41S0100000_3(this, 181));
            }
        } else {
            C285840B2d c285840B2d2 = this.B;
            if (c285840B2d2 != null && (linkedList = c285840B2d2.e) != null) {
                FeedItem feedItem = new FeedItem();
                feedItem.type = 10000;
                linkedList.add(feedItem);
            }
            C286060B2z c286060B2z = this.g;
            if (c286060B2z != null && (nextLiveData = c286060B2z.d) != null) {
                nextLiveData.setValue(Long.valueOf(j));
            }
        }
        C285840B2d c285840B2d3 = this.B;
        if (c285840B2d3 != null) {
            c285840B2d3.notifyDataSetChanged();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02d0 A[EDGE_INSN: B:222:0x02d0->B:169:0x02d0 BREAK  A[LOOP:2: B:155:0x029c->B:224:?]] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02fd A[EDGE_INSN: B:250:0x02fd->B:182:0x02fd BREAK  A[LOOP:6: B:176:0x02e7->B:252:?]] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0334 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0340  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r13, android.view.ViewGroup r14, android.os.Bundle r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 855
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.drawerfeed.singledraw.SingleListDrawFragment.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}
