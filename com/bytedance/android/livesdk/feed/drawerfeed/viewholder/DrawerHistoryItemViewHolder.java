package com.bytedance.android.livesdk.feed.drawerfeed.viewholder;

import X.C0BF6;
import X.C0BIY;
import X.C0XF0;
import X.C1280504sy;
import X.C1621630sBy;
import X.C2359291HGy;
import X.C289970BIa;
import X.C290020BIf;
import X.C849740XEz;
import X.InterfaceC1485280oe3;
import X.InterfaceC2283991ELi;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS94S0100000_6;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.follow.ScheduledLiveItem;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livesdk.feed.LiveHistoryViewModel;
import com.bytedance.android.livesdk.feed.drawerfeed.utils.WrapperLinearLayoutManager;
import com.bytedance.android.livesdk.feed.drawerfeed.viewholder.DrawerLiveHistoryViewHolder;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.utils.LiveBlurProcessor;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import me.drakeet.multitype.Items;

/* loaded from: classes52.dex */
public final class DrawerHistoryItemViewHolder extends C0BF6<FeedItem> implements ByteXGenericLifecycleObserver {
    public final View c;
    public final Lifecycle d;
    public final CompositeDisposable e;
    public final RecyclerView f;
    public final C849740XEz g;
    public FeedItem h;
    public final Items i;
    public final View j;
    public final TextView k;
    public final TextView l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6443m;
    public final C289970BIa n;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.d.removeObserver(this);
        this.e.dispose();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        IHostBusiness iHostBusiness;
        FeedItem feedItem = this.h;
        if (feedItem != null && feedItem.historyStatus == FeedItem.HistoryStatus.NO_PERiMISSION && (iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class)) != null && iHostBusiness.hasLiveHistoryPermission()) {
            l2();
        }
    }

    public final void l2() {
        this.e.add(LiveHistoryViewModel.LIZ().observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 565), 332), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(212), 332)));
    }

    /* renamed from: com.bytedance.android.livesdk.feed.drawerfeed.viewholder.DrawerHistoryItemViewHolder$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<FeedItem, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, DrawerHistoryItemViewHolder.class, "onItemDelete", "onItemDelete(Lcom/bytedance/android/live/base/model/feed/FeedItem;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FeedItem feedItem) {
            invoke2(feedItem);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(FeedItem feedItem) {
            RecyclerView recyclerView;
            FeedItem feedItem2;
            List<FeedItem> list;
            FeedItem feedItem3;
            List<FeedItem> list2;
            List<FeedItem> list3;
            final DrawerHistoryItemViewHolder drawerHistoryItemViewHolder = (DrawerHistoryItemViewHolder) this.receiver;
            drawerHistoryItemViewHolder.getClass();
            if (feedItem != null) {
                final Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = -1;
                FeedItem feedItem4 = drawerHistoryItemViewHolder.h;
                if (feedItem4 != null && (list3 = feedItem4.liveHistoryItems) != null) {
                    int i = 0;
                    for (Object obj : list3) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        ScheduledLiveItem scheduledLiveItem = ((FeedItem) obj).scheduledLive;
                        if (scheduledLiveItem != null && scheduledLiveItem.equals(feedItem.scheduledLive)) {
                            intRef.element = i;
                        }
                        i = i2;
                    }
                }
                int i3 = intRef.element;
                if (i3 >= 0 && (feedItem2 = drawerHistoryItemViewHolder.h) != null && (list = feedItem2.liveHistoryItems) != null && i3 < list.size() && (feedItem3 = drawerHistoryItemViewHolder.h) != null && (list2 = feedItem3.liveHistoryItems) != null) {
                    list2.remove(intRef.element);
                }
                drawerHistoryItemViewHolder.j2(drawerHistoryItemViewHolder.h);
                drawerHistoryItemViewHolder.m2(drawerHistoryItemViewHolder.h);
                if (feedItem.historyStatus == FeedItem.HistoryStatus.NORMAL) {
                    RecyclerView recyclerView2 = drawerHistoryItemViewHolder.f;
                    if (recyclerView2 != null && !recyclerView2.isComputingLayout() && (recyclerView = drawerHistoryItemViewHolder.f) != null && recyclerView.getScrollState() == 0) {
                        drawerHistoryItemViewHolder.g.notifyItemRangeRemoved(intRef.element, 1);
                        return;
                    }
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "DrawerHistoryItemViewHolder_onItemDelete");
                    transmitHandler.post(new Runnable() { // from class: X.0BIb
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            drawerHistoryItemViewHolder.g.notifyItemRangeRemoved(intRef.element, 1);
                        }
                    });
                }
            }
        }
    }

    public static void k2(String str) {
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from_merge", "drawer_hot");
        linkedHashMap.put("enter_method", "live_history_card");
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "";
        }
        linkedHashMap.put("user_id", currentUserIdStr);
        linkedHashMap.put("empty_reason", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_history_empty", linkedHashMap, new Object[0]);
    }

    public final void j2(FeedItem feedItem) {
        int size;
        int size2;
        if (feedItem == null || feedItem.historyStatus != FeedItem.HistoryStatus.NORMAL) {
            return;
        }
        this.i.clear();
        List<FeedItem> list = feedItem.liveHistoryItems;
        if (list != null) {
            long size3 = list.size();
            C0BIY c0biy = C0BIY.LIZ;
            if (size3 > c0biy.getValue().LIZ()) {
                size2 = (int) c0biy.getValue().LIZ();
            } else {
                size2 = list.size();
            }
            this.i.addAll(list.subList(0, size2));
        }
        if (this.i.size() == 0 && !feedItem.hasMoreHistoryItems) {
            feedItem.historyStatus = FeedItem.HistoryStatus.EMPTY;
            this.f6443m = false;
        } else {
            int size4 = this.i.size();
            List<FeedItem> list2 = feedItem.liveHistoryItems;
            if (list2 != null) {
                size = list2.size();
            } else {
                size = 0;
            }
            if (size4 < size) {
                this.f6443m = true;
            } else {
                List<FeedItem> list3 = feedItem.liveHistoryItems;
                if (list3 != null && this.i.size() == list3.size()) {
                    this.f6443m = false;
                }
            }
        }
        if (feedItem.hasMoreHistoryItems || this.f6443m) {
            this.i.add(C290020BIf.LIZ);
        }
    }

    public final void m2(FeedItem feedItem) {
        if (feedItem == null) {
            return;
        }
        FeedItem.HistoryStatus historyStatus = feedItem.historyStatus;
        if (historyStatus == FeedItem.HistoryStatus.NO_LOGIN) {
            View view = this.j;
            if (view != null) {
                view.setVisibility(0);
            }
            TextView textView = this.l;
            if (textView != null) {
                textView.setVisibility(0);
            }
            RecyclerView recyclerView = this.f;
            if (recyclerView != null) {
                recyclerView.setVisibility(8);
            }
            TextView textView2 = this.k;
            if (textView2 != null) {
                textView2.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f1196b8, C1621630sBy.LJJIII(R.string.__res_0x7f1196ba)));
            }
            TextView textView3 = this.l;
            if (textView3 != null) {
                textView3.setText(C1621630sBy.LJJIII(R.string.__res_0x7f1196b4));
            }
            k2("no_register");
            return;
        }
        if (historyStatus == FeedItem.HistoryStatus.EMPTY) {
            View view2 = this.j;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            TextView textView4 = this.l;
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
            RecyclerView recyclerView2 = this.f;
            if (recyclerView2 != null) {
                recyclerView2.setVisibility(8);
            }
            TextView textView5 = this.k;
            if (textView5 != null) {
                textView5.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f1196b8, C1621630sBy.LJJIII(R.string.__res_0x7f1196b9)));
            }
            k2("no_record");
            return;
        }
        if (historyStatus == FeedItem.HistoryStatus.NO_PERiMISSION) {
            View view3 = this.j;
            if (view3 != null) {
                view3.setVisibility(0);
            }
            TextView textView6 = this.l;
            if (textView6 != null) {
                textView6.setVisibility(0);
            }
            RecyclerView recyclerView3 = this.f;
            if (recyclerView3 != null) {
                recyclerView3.setVisibility(8);
            }
            TextView textView7 = this.k;
            if (textView7 != null) {
                textView7.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f1196b8, C1621630sBy.LJJIII(R.string.__res_0x7f1196bb)));
            }
            TextView textView8 = this.l;
            if (textView8 != null) {
                textView8.setText(C1621630sBy.LJJIII(R.string.__res_0x7f1196b5));
            }
            k2("no_authority");
            return;
        }
        if (historyStatus != FeedItem.HistoryStatus.NORMAL) {
            return;
        }
        View view4 = this.j;
        if (view4 != null) {
            view4.setVisibility(8);
        }
        TextView textView9 = this.l;
        if (textView9 != null) {
            textView9.setVisibility(8);
        }
        RecyclerView recyclerView4 = this.f;
        if (recyclerView4 == null) {
            return;
        }
        recyclerView4.setVisibility(0);
    }

    @Override // X.C0BF6
    public final void bind(FeedItem feedItem, int i) {
        RecyclerView recyclerView;
        FeedItem feedItem2 = feedItem;
        if (feedItem2 != null) {
            this.h = feedItem2;
            j2(feedItem2);
            m2(feedItem2);
            if (feedItem2.historyStatus == FeedItem.HistoryStatus.NORMAL) {
                RecyclerView recyclerView2 = this.f;
                if (recyclerView2 != null && !recyclerView2.isComputingLayout() && (recyclerView = this.f) != null && recyclerView.getScrollState() == 0) {
                    this.g.notifyDataSetChanged();
                    return;
                }
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "DrawerHistoryItemViewHolder_bind");
                transmitHandler.post(new Runnable() { // from class: X.0BIc
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.g.notifyDataSetChanged();
                    }
                });
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0BIa] */
    public DrawerHistoryItemViewHolder(View view, Lifecycle lifecycle, final InterfaceC2283991ELi interfaceC2283991ELi) {
        RecyclerView recyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView;
        super(view);
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.c = view;
        this.d = lifecycle;
        this.e = new CompositeDisposable();
        C849740XEz c849740XEz = new C849740XEz();
        this.g = c849740XEz;
        Items items = new Items();
        this.i = items;
        if (view != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.history_container);
        } else {
            recyclerView = null;
        }
        this.f = recyclerView;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vvk);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (view != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._18w_res_0x7f0ab73b);
        } else {
            textView = null;
        }
        this.k = textView;
        TextView textView2 = view != null ? (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s0) : null;
        this.l = textView2;
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1(this);
        c849740XEz.LLLLJI(FeedItem.class, new C0XF0<FeedItem, DrawerLiveHistoryViewHolder>(anonymousClass1, interfaceC2283991ELi) { // from class: X.0B1f
            public final Function1<FeedItem, Unit> b;
            public final InterfaceC2283991ELi c;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(anonymousClass1, "deleteAction");
                this.b = anonymousClass1;
                this.c = interfaceC2283991ELi;
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3b52, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new DrawerLiveHistoryViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b, this.c);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, FeedItem feedItem) {
                ImageModel imageModel;
                String str;
                String currentUserIdStr;
                String uidStr;
                ScheduledLiveItem scheduledLiveItem;
                ScheduledLiveItem scheduledLiveItem2;
                Room room;
                String idStr;
                ScheduledLiveItem scheduledLiveItem3;
                InterfaceC1485280oe3 interfaceC1485280oe3User;
                ScheduledLiveItem scheduledLiveItem4;
                String str2;
                String str3;
                DrawerLiveHistoryViewHolder holder = (DrawerLiveHistoryViewHolder) viewHolder;
                FeedItem item = feedItem;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.getClass();
                holder.i = item;
                HSImageView hSImageView = holder.f;
                ScheduledLiveItem scheduledLiveItem5 = item.scheduledLive;
                ImageModel imageModel2 = null;
                if (scheduledLiveItem5 != null) {
                    imageModel = scheduledLiveItem5.avatar;
                } else {
                    imageModel = null;
                }
                ImageUtil.LJIIL(hSImageView, imageModel);
                HSImageView hSImageView2 = holder.f;
                if (hSImageView2 != null) {
                    hSImageView2.setImportantForAccessibility(2);
                }
                TextView textView3 = holder.g;
                String str4 = "";
                if (textView3 != null) {
                    ScheduledLiveItem scheduledLiveItem6 = item.scheduledLive;
                    if (scheduledLiveItem6 == null || (str3 = scheduledLiveItem6.nickName) == null) {
                        str3 = "";
                    }
                    textView3.setText(str3);
                }
                TextView textView4 = holder.h;
                if (textView4 != null) {
                    ScheduledLiveItem scheduledLiveItem7 = item.scheduledLive;
                    if (scheduledLiveItem7 == null || (str2 = scheduledLiveItem7.nickName) == null) {
                        str2 = "";
                    }
                    textView4.setText(str2);
                }
                ScheduledLiveItem scheduledLiveItem8 = item.scheduledLive;
                if (scheduledLiveItem8 != null && scheduledLiveItem8.room != null) {
                    ImageLoader.LJFF(holder.e, scheduledLiveItem8.avatar);
                    View view2 = holder.c;
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                    View view3 = holder.b;
                    if (view3 != null) {
                        view3.setVisibility(0);
                    }
                } else {
                    HSImageView hSImageView3 = holder.e;
                    if (scheduledLiveItem8 != null) {
                        imageModel2 = scheduledLiveItem8.avatar;
                    }
                    ImageLoader.LJIIIZ(hSImageView3, imageModel2, new LiveBlurProcessor(15));
                    View view4 = holder.c;
                    if (view4 != null) {
                        view4.setVisibility(0);
                    }
                    View view5 = holder.b;
                    if (view5 != null) {
                        view5.setVisibility(8);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                FeedItem feedItem2 = holder.i;
                if (feedItem2 != null && (scheduledLiveItem4 = feedItem2.scheduledLive) != null && scheduledLiveItem4.room != null) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                linkedHashMap.put("history_is_on_live", str);
                linkedHashMap.put("enter_from_merge", "drawer_hot");
                linkedHashMap.put("enter_method", "live_history_card");
                IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
                    currentUserIdStr = "";
                }
                linkedHashMap.put("user_id", currentUserIdStr);
                FeedItem feedItem3 = holder.i;
                if (feedItem3 == null || (scheduledLiveItem3 = feedItem3.scheduledLive) == null || (uidStr = scheduledLiveItem3.getUidStr()) == null) {
                    uidStr = "";
                }
                linkedHashMap.put("anchor_id", uidStr);
                FeedItem feedItem4 = holder.i;
                if (feedItem4 != null && (scheduledLiveItem2 = feedItem4.scheduledLive) != null && (room = scheduledLiveItem2.room) != null && (idStr = room.getIdStr()) != null) {
                    str4 = idStr;
                }
                linkedHashMap.put("room_id", str4);
                C2359291HGy.LIZLLL().sendLog("livesdk_history_anchor_show", linkedHashMap, new Object[0]);
                FeedItem feedItem5 = holder.i;
                if (feedItem5 != null && (scheduledLiveItem = feedItem5.scheduledLive) != null && scheduledLiveItem.room != null) {
                    String strCreateBtmId = ((IMiddlewareHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).createBtmId(((IMiddlewareHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).getBtmIdByWidget("livesdk_live_drawer_widget"), holder.itemView);
                    if (!TextUtils.isEmpty(strCreateBtmId)) {
                        linkedHashMap.put("btm_id", strCreateBtmId);
                    }
                    C2359291HGy.LIZLLL().sendLog("livesdk_live_show", linkedHashMap, new Object[0]);
                }
            }
        });
        c849740XEz.LLLLJI(C290020BIf.class, new C0XF0<C290020BIf, C1280504sy>(interfaceC2283991ELi) { // from class: X.04sz
            public final InterfaceC2283991ELi b;

            {
                this.b = interfaceC2283991ELi;
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder holder, C290020BIf item) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.getClass();
                C1280504sy.j2();
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new C1280504sy(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3b57, parent, false), this.b);
            }
        });
        if (recyclerView != null) {
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Ss
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int itemCount = state.getItemCount() - 1;
                    if (parent.getChildAdapterPosition(view2) == 0) {
                        outRect.left = C1621630sBy.LIZJ(10.0f);
                    } else if (parent.getChildAdapterPosition(view2) == itemCount) {
                        outRect.left = C1621630sBy.LIZJ(8.0f);
                        outRect.right = C1621630sBy.LIZJ(10.0f);
                    } else {
                        outRect.left = C1621630sBy.LIZJ(8.0f);
                    }
                }
            });
            recyclerView.setLayoutManager(new WrapperLinearLayoutManager(recyclerView.getContext()));
            c849740XEz.a = items;
            recyclerView.setAdapter(c849740XEz);
        }
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS43S0100000_6(this, 239));
        }
        lifecycle.addObserver(this);
        this.n = new LiveEmptyObserver<IBaseUser>() { // from class: X.0BIa
            @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                this.a.e.add(d);
            }
        };
    }
}
