package com.bytedance.android.livesdk.drawer.history;

import X.C04YA;
import X.C0XF0;
import X.C0XNL;
import X.C1413605Yl;
import X.C1485580oeX;
import X.C1621630sBy;
import X.C1713006gX;
import X.C285650B1k;
import X.C286110B3e;
import X.C286850B6a;
import X.C286870B6c;
import X.C286880B6d;
import X.C286900B6f;
import X.C286910B6g;
import X.C849740XEz;
import X.InterfaceC1485280oe3;
import X.InterfaceC285760B1v;
import Y.ACListenerS19S0200000_6;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS94S0100000_6;
import Y.AFunctionS440S0100000_6;
import Y.AObjectS146S0100000_6;
import Y.ASListenerS0S0200000_6;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.follow.PlaceHolder;
import com.bytedance.android.live.base.model.follow.ScheduledLiveItem;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.feed.FeedApi;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.ui.FadingEdgeRecyclerview;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.bytedance.android.livesdk.overscroll.RecycleVerticalOverScrollBounceEffectDecorator;
import com.bytedance.android.livesdk.overscroll.adapters.RecyclerViewOverScrollDecorAdapter;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import me.drakeet.multitype.Items;

/* loaded from: classes52.dex */
public final class LiveHistoryFragment extends C04YA {
    public static boolean x;
    public static int y;
    public View c;
    public FadingEdgeRecyclerview d;
    public FeedExtra g;
    public boolean h;
    public DouyinLoadingLayout j;
    public InterfaceC285760B1v k;
    public FrameLayout l;

    /* renamed from: m, reason: collision with root package name */
    public ViewGroup f6429m;
    public View n;
    public final NextLiveData<Boolean> p;
    public boolean q;
    public int r;
    public TextView s;

    /* renamed from: t, reason: collision with root package name */
    public ImageView f6430t;
    public TextView u;
    public LinearLayout v;
    public final C286910B6g w;
    public final C849740XEz e = new C849740XEz();
    public final Items f = new Items();
    public final CompositeDisposable o = new CompositeDisposable();

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/drawer/history/LiveHistoryFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveHistoryFragment";
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f.clear();
        this.o.clear();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0B6g] */
    public LiveHistoryFragment() {
        NextLiveData<Boolean> nextLiveData = new NextLiveData<>();
        nextLiveData.setValue(Boolean.FALSE);
        this.p = nextLiveData;
        this.w = new LiveEmptyObserver<IBaseUser>() { // from class: X.0B6g
            @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                this.a.o.add(d);
            }
        };
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        int iHashCode;
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            iHashCode = activity.hashCode();
        } else {
            iHashCode = 0;
        }
        y = iHashCode;
    }

    public final void uV(Object item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (!this.f.isEmpty() && (CollectionsKt___CollectionsKt.last((List) this.f) instanceof C286880B6d)) {
            this.f.add(r1.size() - 1, item);
        } else {
            this.f.add(item);
        }
    }

    public final void vV(long j) {
        FeedExtra feedExtra = this.g;
        if ((feedExtra != null && !feedExtra.hasMore) || this.q) {
            return;
        }
        this.p.postValue(Boolean.TRUE);
        this.q = true;
        C1713006gX.LIZLLL().getClass();
        this.o.add(((FeedApi) LiveClient.get().getService(FeedApi.class)).feed(j, 1L, "drawer_hot_live_history", "drawer_hot-live_history").map(new AFunctionS440S0100000_6(AFLambdaS358S0000000_6.get$arr$(203), 31)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 559), 327), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 560), 327)));
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        final boolean zLJIIL;
        final boolean zLJIIL2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C849740XEz c849740XEz = this.e;
        final InterfaceC285760B1v interfaceC285760B1v = this.k;
        if (!C286110B3e.LIZIZ()) {
            zLJIIL = false;
        } else {
            zLJIIL = OrientationUtils.LJIIL();
        }
        c849740XEz.LLLLJI(ScheduledLiveItem.class, new C0XF0<ScheduledLiveItem, C285650B1k>(interfaceC285760B1v, zLJIIL) { // from class: X.0B1j
            public final InterfaceC285760B1v b;
            public final boolean c;

            @Override // X.C0XF0
            public final void LJFF(RecyclerView.ViewHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
            }

            {
                this.b = interfaceC285760B1v;
                this.c = zLJIIL;
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3c4d, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                return new C285650B1k(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, context, this.b, this.c);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, ScheduledLiveItem scheduledLiveItem) {
                String idString;
                C285650B1k holder = (C285650B1k) viewHolder;
                ScheduledLiveItem item = scheduledLiveItem;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.getClass();
                ImageUtil.LJIIL(holder.d, item.avatar);
                holder.g.setText(item.nickName);
                Room room = item.room;
                if (room != null) {
                    C1ELP c1elp = holder.i;
                    c1elp.getClass();
                    c1elp.LIZJ = true;
                    C1ELP c1elp2 = holder.i;
                    c1elp2.LIZJ(0);
                    c1elp2.LIZLLL();
                    holder.f.setVisibility(0);
                    holder.e.setVisibility(0);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    User owner = room.getOwner();
                    String str = "";
                    if (owner == null || (idString = owner.getIdString()) == null) {
                        idString = "";
                    }
                    linkedHashMap.put("anchor_id", idString);
                    String idStr = room.getIdStr();
                    if (idStr == null) {
                        idStr = "";
                    }
                    linkedHashMap.put("room_id", idStr);
                    linkedHashMap.put("enter_from_merge", "drawer_hot");
                    linkedHashMap.put("enter_method", "live_history");
                    linkedHashMap.put("action_type", "click");
                    String requestId = room.getRequestId();
                    if (requestId == null) {
                        requestId = "";
                    }
                    linkedHashMap.put("request_id", requestId);
                    String log_pb = room.getLog_pb();
                    if (log_pb != null) {
                        str = log_pb;
                    }
                    linkedHashMap.put("log_pb", str);
                    C2359291HGy.LIZLLL().sendLog("livesdk_live_show", linkedHashMap, new Object[0]);
                    holder.h.setText(room.getTitle());
                } else {
                    C1ELP c1elp3 = holder.i;
                    c1elp3.getClass();
                    c1elp3.LIZJ = false;
                    C1ELP c1elp4 = holder.i;
                    c1elp4.LIZ();
                    c1elp4.LIZJ(8);
                    holder.f.setVisibility(8);
                    holder.e.setVisibility(8);
                    StringBuilder sb = new StringBuilder();
                    String str2 = item.scheduledText;
                    if (str2 != null && str2.length() != 0) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(item.scheduledText);
                        sb2.append('\n');
                        sb.append(StringBuilderCache.release(sb2));
                    }
                    String str3 = item.announcementContent;
                    if (str3 != null && str3.length() != 0) {
                        sb.append(item.announcementContent);
                    }
                    holder.h.setText(sb);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.a, new ACListenerS19S0200000_6(item, holder, 32));
            }
        });
        C849740XEz c849740XEz2 = this.e;
        if (!C286110B3e.LIZIZ()) {
            zLJIIL2 = false;
        } else {
            zLJIIL2 = OrientationUtils.LJIIL();
        }
        c849740XEz2.LLLLJI(PlaceHolder.class, new C0XF0<PlaceHolder, C1413605Yl>(zLJIIL2) { // from class: X.05Ym
            public final boolean b;

            {
                this.b = zLJIIL2;
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, PlaceHolder placeHolder) {
                C1413605Yl holder = (C1413605Yl) viewHolder;
                PlaceHolder item = placeHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.getClass();
                holder.a.setText(item.msg);
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3c4c, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C1413605Yl(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
            }
        });
        this.e.LLLLJI(C286870B6c.class, new C0XF0<C286870B6c, C286850B6a>() { // from class: X.0B6Y
            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder holder, C286870B6c item) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d38f0, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0B6a
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                    }
                };
            }
        });
        this.e.LLLLJI(C286880B6d.class, new C0XF0<C286880B6d, C286900B6f>() { // from class: X.0B6e
            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3c4b, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C286900B6f(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C286880B6d c286880B6d) {
                C286900B6f holder = (C286900B6f) viewHolder;
                C286880B6d item = c286880B6d;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.getClass();
                if (Intrinsics.areEqual(item.LIZ.getValue(), Boolean.TRUE)) {
                    holder.a.setVisibility(0);
                    holder.a.startAnimate();
                } else {
                    holder.a.setVisibility(8);
                    holder.a.stopAnimate();
                }
                item.LIZ.observe(item.LIZIZ, new AObjectS146S0100000_6(holder, 93));
            }
        });
        FadingEdgeRecyclerview fadingEdgeRecyclerview = this.d;
        ViewGroup.LayoutParams layoutParams = null;
        if (fadingEdgeRecyclerview != null) {
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(fadingEdgeRecyclerview.getContext(), 1, false);
            fadingEdgeRecyclerview.setLayoutManager(linearLayoutManager);
            fadingEdgeRecyclerview.setAdapter(this.e);
            if (fadingEdgeRecyclerview.a == null) {
                fadingEdgeRecyclerview.a = new RecycleVerticalOverScrollBounceEffectDecorator(new RecyclerViewOverScrollDecorAdapter(fadingEdgeRecyclerview));
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(fadingEdgeRecyclerview, null);
            }
            fadingEdgeRecyclerview.addOnScrollListener(new ASListenerS0S0200000_6(linearLayoutManager, this, 0));
        }
        View view2 = this.c;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS43S0100000_6(this, 237));
        }
        if (!((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isLogin()) {
            View view3 = this.n;
            if (view3 != null) {
                view3.setVisibility(0);
            }
            FadingEdgeRecyclerview fadingEdgeRecyclerview2 = this.d;
            if (fadingEdgeRecyclerview2 != null) {
                fadingEdgeRecyclerview2.setVisibility(8);
            }
            View view4 = this.n;
            if (view4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.gj9)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: com.bytedance.android.livesdk.drawer.history.LiveHistoryFragment.onViewCreated.3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view5) {
                        ViewEventTracker.onViewClick(view5);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view5);
                        } else {
                            OperateMonitor.onClick(view5, AnonymousClass3.class.getName());
                            LIZ(this, view5);
                        }
                    }

                    public static void LIZ(AnonymousClass3 anonymousClass3, View view5) {
                        String simpleName;
                        anonymousClass3.getClass();
                        InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
                        Context context = LiveHistoryFragment.this.getContext();
                        MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
                        builder.setFromType(-1);
                        interfaceC1485280oe3User.login(context, builder.build()).subscribe(LiveHistoryFragment.this.w);
                        Flowable<C1485580oeX> flowableCurrentUserStateChange = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().currentUserStateChange();
                        final AFLambdaS358S0000000_6 aFLambdaS358S0000000_6 = AFLambdaS358S0000000_6.get$arr$(204);
                        LiveHistoryFragment.this.o.add(flowableCurrentUserStateChange.LJIILJJIL(new Predicate(aFLambdaS358S0000000_6) { // from class: X.0B6Z
                            public final /* synthetic */ Function1 a;

                            {
                                Intrinsics.checkNotNullParameter(aFLambdaS358S0000000_6, "function");
                                this.a = aFLambdaS358S0000000_6;
                            }

                            @Override // io.reactivex.functions.Predicate
                            public final /* synthetic */ boolean test(Object obj) {
                                return ((Boolean) this.a.invoke(obj)).booleanValue();
                            }
                        }).LJJIJ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(LiveHistoryFragment.this, 561), 327)));
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(anonymousClass3.toString());
                                sb.append(',');
                                if (view5 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view5.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.dra6.hi.LiveHistoryFragment$onViewCreated$3", "com_bytedance_android_livesdk_drawer_history_LiveHistoryFragment$onViewCreated$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
        } else {
            DouyinLoadingLayout douyinLoadingLayout = this.j;
            if (douyinLoadingLayout != null) {
                douyinLoadingLayout.setVisibility(0);
            }
            DouyinLoadingLayout douyinLoadingLayout2 = this.j;
            if (douyinLoadingLayout2 != null) {
                douyinLoadingLayout2.LIZIZ();
            }
            View view5 = this.n;
            if (view5 != null) {
                view5.setVisibility(8);
            }
            FadingEdgeRecyclerview fadingEdgeRecyclerview3 = this.d;
            if (fadingEdgeRecyclerview3 != null) {
                fadingEdgeRecyclerview3.setVisibility(0);
            }
            vV(0L);
        }
        if (C286110B3e.LIZIZ() && OrientationUtils.LJIIL()) {
            View view6 = this.c;
            int iLIZJ = C1621630sBy.LIZJ(40.0f);
            if (view6 != null) {
                ViewGroup.LayoutParams layoutParams2 = view6.getLayoutParams();
                layoutParams2.width = layoutParams2.width;
                if (iLIZJ == -1) {
                    iLIZJ = layoutParams2.height;
                }
                layoutParams2.height = iLIZJ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view6, layoutParams2);
            }
            TextView textView = this.s;
            int iLIZJ2 = C1621630sBy.LIZJ(40.0f);
            if (textView != null) {
                ViewGroup.LayoutParams layoutParams3 = textView.getLayoutParams();
                layoutParams3.width = layoutParams3.width;
                if (iLIZJ2 == -1) {
                    iLIZJ2 = layoutParams3.height;
                }
                layoutParams3.height = iLIZJ2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams3);
            }
            TextView textView2 = this.s;
            if (textView2 != null) {
                textView2.setTextSize(0, C1621630sBy.LIZJ(14.0f));
            }
            TextView textView3 = this.s;
            if (textView3 != null) {
                textView3.setTypeface(Typeface.defaultFromStyle(1));
            }
            ImageView imageView = this.f6430t;
            int iLIZJ3 = C1621630sBy.LIZJ(120.0f);
            int iLIZJ4 = C1621630sBy.LIZJ(80.0f);
            if (imageView != null) {
                ViewGroup.LayoutParams layoutParams4 = imageView.getLayoutParams();
                if (iLIZJ3 == -1) {
                    iLIZJ3 = layoutParams4.width;
                }
                layoutParams4.width = iLIZJ3;
                if (iLIZJ4 == -1) {
                    iLIZJ4 = layoutParams4.height;
                }
                layoutParams4.height = iLIZJ4;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams4);
            }
            TextView textView4 = this.u;
            if (textView4 != null) {
                textView4.setTextSize(0, C1621630sBy.LIZJ(12.0f));
            }
            LinearLayout linearLayout = this.v;
            if (linearLayout != null) {
                LayoutParamExtensionsKt.LJIILJJIL(C1621630sBy.LIZJ(20.0f), linearLayout);
            }
            ImageView imageView2 = this.f6430t;
            if (imageView2 != null) {
                layoutParams = imageView2.getLayoutParams();
            }
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams5.topMargin = C1621630sBy.LIZJ(120.0f);
            ImageView imageView3 = this.f6430t;
            if (imageView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView3, layoutParams5);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        LinearLayout linearLayout;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3c4a, viewGroup, false);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.history_back);
        this.d = (FadingEdgeRecyclerview) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.history_recyclerview);
        this.j = (DouyinLoadingLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.history_loading_view);
        this.l = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.history_swipe_refresh);
        this.f6429m = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.history_no_history_background);
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.history_login);
        this.s = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.history_title);
        this.f6430t = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hn__res_0x7f0a357d);
        this.u = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hn9);
        View view = this.n;
        if (view != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p1f);
        } else {
            linearLayout = null;
        }
        this.v = linearLayout;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
