package com.bytedance.android.live.liveinteract.linkpanel.widget;

import X.C0B3Z;
import X.C0BYJ;
import X.C0BYK;
import X.C0BYL;
import X.C0BYM;
import X.C0BZ7;
import X.C0CIP;
import X.C0Q6W;
import X.C0XF0;
import X.C1621630sBy;
import X.C294130BYa;
import X.C294150BYc;
import X.C294700Ba5;
import X.C294710Ba6;
import X.C294740Ba9;
import X.C294930BaS;
import X.C309360Bxj;
import X.C315150CGw;
import X.C671040QDr;
import X.C849740XEz;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702406ep;
import X.InterfaceC294680Ba3;
import X.InterfaceC294690Ba4;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS94S0100000_6;
import Y.AObjectS146S0100000_6;
import Y.ASListenerS2S0100000_6;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.banner.BannerWidget;
import com.bytedance.android.live.liveinteract.linkpanel.util.HighScoreSongBadgeProvider;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.linkpanel.viewholder.SimpleGuestApplyViewHolder;
import com.bytedance.android.live.liveinteract.linkpanel.widget.GuestApplyContentWidget;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingListType;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public final class GuestApplyContentWidget extends LiveWidget implements OnMessageListener {
    public final C294740Ba9 a;
    public final IRoom b;
    public final C0B3Z c;
    public WidgetManager d;
    public BannerWidget e;
    public RecyclerView f;
    public FrameLayout g;
    public TextView h;
    public HSImageView i;
    public TextView j;
    public TextView k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f5902m;
    public TextView n;
    public boolean o;
    public boolean p;
    public int q;
    public final C849740XEz r;
    public final CompositeDisposable s;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d398c;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        C315150CGw.LIZJ("apply_panel");
    }

    public final int Kg() {
        if (LinkPanelUtilKt.LJJ(this.b) && LinkPanelUtilKt.LJJI()) {
            return 1;
        }
        if (LinkPanelUtilKt.LJIL()) {
            return 3;
        }
        return 0;
    }

    public final long Ig() {
        C294740Ba9 c294740Ba9;
        MutableLiveData<IWaitingListUser> mutableLiveData;
        IWaitingListUser value;
        C294740Ba9 c294740Ba92;
        MutableLiveData<IWaitingListUser> mutableLiveData2;
        IWaitingListUser value2;
        C294740Ba9 c294740Ba93;
        MutableLiveData<IWaitingListUser> mutableLiveData3;
        IWaitingListUser value3;
        MutableLiveData<IWaitingListUser> mutableLiveData4;
        IWaitingListUser value4;
        if (this.q == WaitingListType.NORMAL.ordinal() && (c294740Ba93 = this.a) != null && (mutableLiveData3 = c294740Ba93.l) != null && (value3 = mutableLiveData3.getValue()) != null && value3.getPaidAmount() == 0) {
            C294740Ba9 c294740Ba94 = this.a;
            if (c294740Ba94 == null || (mutableLiveData4 = c294740Ba94.l) == null || (value4 = mutableLiveData4.getValue()) == null) {
                return 0L;
            }
            return value4.getOffset();
        }
        if (this.q != WaitingListType.PAID.ordinal() || (c294740Ba9 = this.a) == null || (mutableLiveData = c294740Ba9.l) == null || (value = mutableLiveData.getValue()) == null || value.getPaidAmount() <= 0 || (c294740Ba92 = this.a) == null || (mutableLiveData2 = c294740Ba92.l) == null || (value2 = mutableLiveData2.getValue()) == null) {
            return 0L;
        }
        return value2.getOffset();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        IMessageManager value;
        MutableLiveData<List<Object>> mutableLiveData;
        super.onDestroy();
        this.o = false;
        C294740Ba9 c294740Ba9 = this.a;
        if (c294740Ba9 != null && (mutableLiveData = c294740Ba9.f1414m) != null) {
            mutableLiveData.removeObservers(this);
        }
        C0CIP c0cipLIZIZ = C309360Bxj.LIZIZ();
        if (c0cipLIZIZ != null && (interfaceC1702406epLJIIL = c0cipLIZIZ.LJIIL()) != null && (value = interfaceC1702406epLJIIL.getValue()) != null) {
            value.removeMessageListener(this);
        }
        this.s.clear();
        C0BZ7 c0bz7LIZ = C671040QDr.LIZ();
        if (c0bz7LIZ != null && c0bz7LIZ.LJI()) {
            WidgetManager widgetManager = this.d;
            if (widgetManager != null) {
                widgetManager.unload(this.e);
            }
            WidgetManager widgetManager2 = this.d;
            if (widgetManager2 != null) {
                widgetManager2.contentView = null;
            }
            this.d = null;
            this.e = null;
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        C294740Ba9 c294740Ba9;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDR;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        MutableLiveData<List<Object>> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3;
        MutableLiveData<IWaitingListUser> mutableLiveData4;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAe1;
        Observable<Integer> observableOnValueChanged2;
        Disposable disposableSubscribe2;
        NextLiveData<C294930BaS> nextLiveDataDf;
        InterfaceC294690Ba4 interfaceC294690Ba4PaidLinkMicService;
        NextLiveData<C294930BaS> nextLiveDataDf2;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        IMessageManager value;
        long jLIZ;
        super.onCreate();
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.d = WidgetManager.of((FragmentActivity) context, this.contentView);
        this.e = new BannerWidget(this.b);
        C0BZ7 c0bz7LIZ = C671040QDr.LIZ();
        if (c0bz7LIZ != null && c0bz7LIZ.LIZIZ()) {
            View view = this.contentView;
            if (view != null) {
                Runnable runnable = new Runnable() { // from class: X.0Ba2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        WidgetManager widgetManager;
                        GuestApplyContentWidget guestApplyContentWidget = this.a;
                        if (guestApplyContentWidget.contentView != null && (widgetManager = guestApplyContentWidget.d) != null) {
                            widgetManager.load(R.id.iu__res_0x7f0a3cdd, guestApplyContentWidget.e);
                        }
                    }
                };
                C0BZ7 c0bz7LIZ2 = C671040QDr.LIZ();
                if (c0bz7LIZ2 != null) {
                    jLIZ = c0bz7LIZ2.LIZ();
                } else {
                    jLIZ = 1000;
                }
                TimonTransmit.android_view_View_postDelayed(view, runnable, jLIZ);
            }
        } else {
            WidgetManager widgetManager = this.d;
            if (widgetManager != null) {
                widgetManager.load(R.id.iu__res_0x7f0a3cdd, this.e);
            }
        }
        this.f = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._475_res_0x7f0aca0c);
        this.g = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._474_res_0x7f0aca0b);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._123_res_0x7f0ab652);
        this.i = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.iv_avatar);
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.tv_user_name);
        this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._3iy_res_0x7f0abfbf);
        this.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.siv);
        this.f5902m = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.fw2);
        this.n = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.fw3);
        C0CIP c0cipLIZIZ = C309360Bxj.LIZIZ();
        if (c0cipLIZIZ != null && (interfaceC1702406epLJIIL = c0cipLIZIZ.LJIIL()) != null && (value = interfaceC1702406epLJIIL.getValue()) != null) {
            value.addMessageListener(MessageType.LINKER.getKey(), this);
        }
        InterfaceC294690Ba4 interfaceC294690Ba4PaidLinkMicService2 = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).paidLinkMicService();
        if (interfaceC294690Ba4PaidLinkMicService2 != null && (nextLiveDataDf = interfaceC294690Ba4PaidLinkMicService2.Df()) != null && nextLiveDataDf.getValue() != null && ((Boolean) C0Q6W.LLJILJIL.getValue(null, C0Q6W.LIZ[133])).booleanValue() && (interfaceC294690Ba4PaidLinkMicService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).paidLinkMicService()) != null && (nextLiveDataDf2 = interfaceC294690Ba4PaidLinkMicService.Df()) != null) {
            nextLiveDataDf2.observe(this, new AObjectS146S0100000_6(this, 20));
        }
        InterfaceC294680Ba3 interfaceC294680Ba3PaidLinkMicContext = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).paidLinkMicContext();
        if (interfaceC294680Ba3PaidLinkMicContext != null && (interfaceC1162204ZtAe1 = interfaceC294680Ba3PaidLinkMicContext.ae1()) != null && (observableOnValueChanged2 = interfaceC1162204ZtAe1.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 244), 111))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.s);
        }
        C849740XEz c849740XEz = this.r;
        final ALambdaS890S0100000_6 aLambdaS890S0100000_6 = new ALambdaS890S0100000_6(this, 245);
        c849740XEz.LLLLJI(IWaitingListUser.class, new C0XF0<IWaitingListUser, SimpleGuestApplyViewHolder>(aLambdaS890S0100000_6) { // from class: X.0Bby
            public final Function1<IWaitingListUser, Integer> b;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aLambdaS890S0100000_6, "getItemPosition");
                this.b = aLambdaS890S0100000_6;
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, IWaitingListUser iWaitingListUser) throws Resources.NotFoundException {
                SimpleGuestApplyViewHolder holder = (SimpleGuestApplyViewHolder) viewHolder;
                IWaitingListUser item = iWaitingListUser;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.h2(item, this.b);
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3cc9, parent, false);
                List<InterfaceC295990BcA> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC295990BcA[]{C295920Bc3.LIZ, HighScoreSongBadgeProvider.LIZ, C295910Bc2.LIZ, C295930Bc4.LIZ, C296120BcN.LIZ});
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10)), 16));
                for (InterfaceC295990BcA interfaceC295990BcA : listListOf) {
                    AbstractC296050BcG abstractC296050BcGLIZIZ = interfaceC295990BcA.LIZIZ();
                    Context context2 = inflater.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    Pair pair = new Pair(abstractC296050BcGLIZIZ, interfaceC295990BcA.LIZ(context2, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rx5)));
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new SimpleGuestApplyViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, linkedHashMap);
            }
        });
        this.r.LLLLJI(C0BYJ.class, new C0BYK(null, null));
        this.r.LLLLJI(C294150BYc.class, new C294130BYa());
        this.r.LLLLJI(C0BYL.class, new C0BYM(new AnonymousClass3(this), null, 4));
        this.r.LLLLJI(C294710Ba6.class, new C0XF0<C294710Ba6, C294700Ba5>() { // from class: X.0Ba1
            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder holder, C294710Ba6 item) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3cf2, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0Ba5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "view");
                    }
                };
            }
        });
        C294740Ba9 c294740Ba92 = this.a;
        if (c294740Ba92 != null && (mutableLiveData4 = c294740Ba92.l) != null) {
            mutableLiveData4.observe(this, new AObjectS146S0100000_6(this, 16));
        }
        C294740Ba9 c294740Ba93 = this.a;
        if (c294740Ba93 != null && (mutableLiveData3 = c294740Ba93.p) != null) {
            mutableLiveData3.observe(this, new AObjectS146S0100000_6(this, 21));
        }
        C294740Ba9 c294740Ba94 = this.a;
        if (c294740Ba94 != null && (mutableLiveData2 = c294740Ba94.r) != null) {
            mutableLiveData2.observe(this, new AObjectS146S0100000_6(this, 22));
        }
        C294740Ba9 c294740Ba95 = this.a;
        if (c294740Ba95 != null && (mutableLiveData = c294740Ba95.f1414m) != null) {
            mutableLiveData.observe(this, new AObjectS146S0100000_6(this, 17));
        }
        RecyclerView recyclerView = this.f;
        if (recyclerView != null) {
            recyclerView.setAdapter(this.r);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            recyclerView.addOnScrollListener(new ASListenerS2S0100000_6(this, 4));
        }
        TextView textView = this.l;
        if (textView != null) {
            UtilityKotlinExtentionsKt.LJIJJ(textView);
        }
        TextView textView2 = this.f5902m;
        if (textView2 != null) {
            UtilityKotlinExtentionsKt.LJIJJ(textView2);
        }
        TextView textView3 = this.n;
        if (textView3 != null) {
            UtilityKotlinExtentionsKt.LJIJJ(textView3);
        }
        if (LinkPanelUtilKt.LJJ(this.b) && LinkPanelUtilKt.LJJI()) {
            TextView textView4 = this.l;
            if (textView4 != null) {
                textView4.setBackgroundResource(R.drawable.__res_0x7f08633b);
            }
            TextView textView5 = this.l;
            if (textView5 != null) {
                textView5.setClickable(true);
            }
            TextView textView6 = this.l;
            if (textView6 != null) {
                textView6.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a21f));
            }
            TextView textView7 = this.l;
            if (textView7 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView7, new ACListenerS43S0100000_6(this, 150));
            }
        } else if (LinkPanelUtilKt.LJIL()) {
            TextView textView8 = this.l;
            if (textView8 != null) {
                textView8.setBackgroundResource(R.drawable.__res_0x7f08633b);
            }
            TextView textView9 = this.l;
            if (textView9 != null) {
                textView9.setClickable(true);
            }
            TextView textView10 = this.l;
            if (textView10 != null) {
                textView10.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a18f));
            }
            TextView textView11 = this.l;
            if (textView11 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView11, new ACListenerS43S0100000_6(this, BalanceExecutionNormalLow.ID));
            }
            TextView textView12 = this.f5902m;
            if (textView12 != null) {
                UtilityKotlinExtentionsKt.LJIJI(textView12);
            }
            TextView textView13 = this.n;
            if (textView13 != null) {
                UtilityKotlinExtentionsKt.LJIJI(textView13);
            }
        } else {
            TextView textView14 = this.l;
            if (textView14 != null) {
                textView14.setBackgroundResource(R.drawable.__res_0x7f08633b);
            }
            TextView textView15 = this.l;
            if (textView15 != null) {
                textView15.setClickable(true);
            }
            TextView textView16 = this.l;
            if (textView16 != null) {
                textView16.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119bcf));
            }
            TextView textView17 = this.l;
            if (textView17 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView17, new ACListenerS43S0100000_6(this, 151));
            }
        }
        HSImageView hSImageView = this.i;
        if (hSImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageView, new ACListenerS43S0100000_6(this, 152));
        }
        C0BZ7 c0bz7LIZ3 = C671040QDr.LIZ();
        if ((c0bz7LIZ3 == null || !c0bz7LIZ3.LIZIZ()) && (c294740Ba9 = this.a) != null) {
            C294740Ba9.Zk1(c294740Ba9, true, this.b, null, this.q, false, 52);
        }
        InterfaceC294680Ba3 interfaceC294680Ba3PaidLinkMicContext2 = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).paidLinkMicContext();
        if (interfaceC294680Ba3PaidLinkMicContext2 != null && (interfaceC1162204ZtDR = interfaceC294680Ba3PaidLinkMicContext2.dR()) != null && (observableOnValueChanged = interfaceC1162204ZtDR.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 246), 111))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.s);
        }
    }

    /* renamed from: com.bytedance.android.live.liveinteract.linkpanel.widget.GuestApplyContentWidget$onCreate$3, reason: invalid class name */
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
        public AnonymousClass3(Object obj) {
            super(1, obj, GuestApplyContentWidget.class, "paidQueueTabChanged", "paidQueueTabChanged(I)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            GuestApplyContentWidget guestApplyContentWidget = (GuestApplyContentWidget) this.receiver;
            guestApplyContentWidget.q = i;
            C294740Ba9 c294740Ba9 = guestApplyContentWidget.a;
            if (c294740Ba9 != null) {
                C294740Ba9.Zk1(c294740Ba9, true, guestApplyContentWidget.b, null, i, true, 20);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("paidQueueTabChanged, tabIndex: ");
            sb.append(i);
            ALogger.d("GuestApplyDialog", StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        C294740Ba9 c294740Ba9;
        if (iMessage != null && (iMessage instanceof ILinkerMessageBridge) && ((ILinkerMessageBridge) iMessage).getMType() == 55 && (c294740Ba9 = this.a) != null) {
            C294740Ba9.Zk1(c294740Ba9, true, this.b, null, this.q, false, 52);
        }
    }

    public final int Lg(IWaitingListUser iWaitingListUser) {
        String idString;
        IBaseUser userFlex;
        String idString2;
        List<IWaitingListUser> list;
        ArrayList arrayList = new ArrayList();
        C294740Ba9 c294740Ba9 = this.a;
        if (c294740Ba9 != null && (list = c294740Ba9.h) != null) {
            Iterator<IWaitingListUser> it = list.iterator();
            while (it.hasNext()) {
                FlexModel flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(it.next());
                Intrinsics.checkNotNull(flexOriginInstance, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser");
                arrayList.add(flexOriginInstance);
            }
        }
        Iterator it2 = arrayList.iterator();
        int i = 0;
        while (it2.hasNext()) {
            i++;
            IWaitingListUser iWaitingListUser2 = (IWaitingListUser) it2.next();
            IBaseUser userFlex2 = iWaitingListUser2.getUserFlex();
            String idString3 = null;
            if (userFlex2 != null) {
                idString = userFlex2.getIdString();
            } else {
                idString = null;
            }
            IBaseUser userFlex3 = iWaitingListUser.getUserFlex();
            if (userFlex3 != null) {
                idString3 = userFlex3.getIdString();
            }
            if (Intrinsics.areEqual(idString, idString3) && (userFlex = iWaitingListUser2.getUserFlex()) != null && (idString2 = userFlex.getIdString()) != null && IsNotNullOrEmptyKt.isNotNullOrEmpty(idString2)) {
                return i;
            }
        }
        return 0;
    }

    public static String Jg(IWaitingListUser iWaitingListUser, String str) {
        if (iWaitingListUser != null) {
            long paidAmount = iWaitingListUser.getPaidAmount();
            if (paidAmount > 0) {
                String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a9a1, Long.valueOf(paidAmount));
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLJJIIJ);
                sb.append(' ');
                sb.append(str);
                return StringBuilderCache.release(sb);
            }
        }
        return str;
    }

    public GuestApplyContentWidget(C294740Ba9 c294740Ba9, IRoom iRoom, C0B3Z guestApply) {
        Intrinsics.checkNotNullParameter(guestApply, "guestApply");
        this.a = c294740Ba9;
        this.b = iRoom;
        this.c = guestApply;
        this.q = WaitingListType.UNKNOWN.ordinal();
        this.r = new C849740XEz();
        this.s = new CompositeDisposable();
    }
}
