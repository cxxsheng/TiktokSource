package com.bytedance.android.live.broadcast.preview.container;

import X.AbstractC1443570nYm;
import X.C07Y1;
import X.C0B9B;
import X.C1388505Ou;
import X.C1440740nUD;
import X.C1440760nUF;
import X.C1463540o4z;
import X.C1579790r6U;
import X.C2359291HGy;
import X.C289880BHr;
import X.C289890BHs;
import X.C635680Opn;
import X.C785640Ul5;
import X.C944130aZE;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1485280oe3;
import X.InterfaceC1616790s4A;
import Y.ACListenerS16S0200000_2;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.LiveGroupData;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.api.model.StartLiveVisibilityRange;
import com.bytedance.android.live.broadcast.api.model.component.AudienceLimitSubComponent;
import com.bytedance.android.live.broadcast.api.model.component.TopAreaComponent;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext;
import com.bytedance.android.live.broadcast.utils.PaidLiveBroadcastUtils;
import com.bytedance.android.live.browser.jsbridge.base.PaidPreviewVisibilityOptionsResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.common.LiveViewStub;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS174S0101000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.ALambdaS967S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public final class PreviewVisibilityContainerDialog extends LiveDialogFragment {
    public static final C1440760nUF Companion = new Object() { // from class: X.0nUF
    };
    public PreviewWidgetContext dataContext;
    public boolean isSecretUser;
    public boolean isShowNotPreviewOption;
    public Function1<? super PaidPreviewVisibilityOptionsResultModel, Unit> paidLiveCallBack;
    public PaidLiveTryDurationSelectView paidLiveTryDurationSelectView;
    public int paidLiveVisibilityRange;
    public View rootView;
    public Disposable showLimitFragmentDisposable;
    public StartLiveViewModel startLiveViewModel;
    public StartLiveVisibilityContext visibilityContext;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final CompositeDisposable compositeDisposable = new CompositeDisposable();
    public final Map<Integer, PreviewVisibilityContainerItemView> containerItemMap = new LinkedHashMap();
    public boolean isOriginPanel = true;
    public final Lazy subTitle$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 166));
    public final Lazy topExtendStub$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 167));
    public final Lazy containerItemPublic$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 163));
    public final Lazy containerItemCanSee$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 158));
    public final Lazy containerItemCannotSee$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 159));
    public final Lazy containerItemFriend$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 161));
    public final Lazy containerItemCountLimit$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, BalanceExecutionNormalLow.ID));
    public final Lazy containerItemTrial$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 164));
    public final Lazy containerItemPaidLive$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 162));
    public final Lazy containerItemVip$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 165));
    public final Function2<Integer, PreviewVisibilityContainerItemView, Unit> mItemClickListener = new ALambdaS967S0100000_30(this, 30);
    public final Function1<Integer, Unit> mItemEditClickListener = new ALambdaS914S0100000_30(this, 191);
    public final Function1<Integer, Unit> mItemPaidEditListener = new ALambdaS914S0100000_30(this, 192);
    public final Function2<Integer, PreviewVisibilityContainerItemView, Unit> mPaidLiveItemClickListener = new ALambdaS967S0100000_30(this, 31);
    public final Function1<Integer, Unit> mPaidLiveItemEditClickListener = new ALambdaS914S0100000_30(this, 193);

    /* renamed from: com.bytedance.android.live.broadcast.preview.container.PreviewVisibilityContainerDialog$showChooseLimitDialog$1, reason: invalid class name */
    /* loaded from: classes50.dex */
    public static final class AnonymousClass1 extends Lambda implements Function0<Unit> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            return Unit.INSTANCE;
        }
    }

    public final Function1<PaidPreviewVisibilityOptionsResultModel, Unit> getPaidLiveCallBack() {
        return this.paidLiveCallBack;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        sendOnResumeLog();
    }

    private final PreviewVisibilityContainerItemView getContainerItemCanSee() {
        return (PreviewVisibilityContainerItemView) this.containerItemCanSee$delegate.getValue();
    }

    private final PreviewVisibilityContainerItemView getContainerItemCannotSee() {
        return (PreviewVisibilityContainerItemView) this.containerItemCannotSee$delegate.getValue();
    }

    private final PreviewVisibilityContainerItemView getContainerItemCountLimit() {
        return (PreviewVisibilityContainerItemView) this.containerItemCountLimit$delegate.getValue();
    }

    private final PreviewVisibilityContainerItemView getContainerItemFriend() {
        return (PreviewVisibilityContainerItemView) this.containerItemFriend$delegate.getValue();
    }

    private final PreviewVisibilityContainerItemView getContainerItemPaidLive() {
        return (PreviewVisibilityContainerItemView) this.containerItemPaidLive$delegate.getValue();
    }

    private final PreviewVisibilityContainerItemView getContainerItemPublic() {
        return (PreviewVisibilityContainerItemView) this.containerItemPublic$delegate.getValue();
    }

    private final PreviewVisibilityContainerItemView getContainerItemTrial() {
        return (PreviewVisibilityContainerItemView) this.containerItemTrial$delegate.getValue();
    }

    private final PreviewVisibilityContainerItemView getContainerItemVip() {
        return (PreviewVisibilityContainerItemView) this.containerItemVip$delegate.getValue();
    }

    private final TextView getSubTitle() {
        return (TextView) this.subTitle$delegate.getValue();
    }

    private final LiveViewStub getTopExtendStub() {
        return (LiveViewStub) this.topExtendStub$delegate.getValue();
    }

    private final String getMCurrentUserId() {
        return ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        super.dismiss();
        if (!this.isOriginPanel && PaidLiveBroadcastUtils.LIZIZ()) {
            invokePaidLiveCallback(this.paidLiveVisibilityRange);
        }
    }

    public final boolean isPaidLive() {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtFl1;
        StartLiveViewModel startLiveViewModel = this.startLiveViewModel;
        if (startLiveViewModel == null || (interfaceC1162204ZtFl1 = startLiveViewModel.Fl1()) == null || interfaceC1162204ZtFl1.getValue().intValue() != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.compositeDisposable.dispose();
        Disposable disposable = this.showLimitFragmentDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        _$_clearFindViewByIdCache();
    }

    private final List<User> getCurrentPaidLiveSelectedUserList() {
        InterfaceC1162204Zt<List<User>> interfaceC1162204ZtLl1;
        InterfaceC1162204Zt<List<User>> interfaceC1162204ZtKl1;
        if (this.paidLiveVisibilityRange == 12) {
            StartLiveVisibilityContext startLiveVisibilityContext = this.visibilityContext;
            if (startLiveVisibilityContext == null || (interfaceC1162204ZtKl1 = startLiveVisibilityContext.kl1()) == null) {
                return null;
            }
            return interfaceC1162204ZtKl1.getValue();
        }
        StartLiveVisibilityContext startLiveVisibilityContext2 = this.visibilityContext;
        if (startLiveVisibilityContext2 == null || (interfaceC1162204ZtLl1 = startLiveVisibilityContext2.ll1()) == null) {
            return null;
        }
        return interfaceC1162204ZtLl1.getValue();
    }

    private final void initPaidLiveTryDurationItem() {
        Context context = getContext();
        if (context != null) {
            boolean z = false;
            PaidLiveTryDurationSelectView paidLiveTryDurationSelectView = new PaidLiveTryDurationSelectView(context, null, 0);
            LiveViewStub topExtendStub = getTopExtendStub();
            if (topExtendStub != null) {
                topExtendStub.inflateWithView(paidLiveTryDurationSelectView);
            }
            this.paidLiveTryDurationSelectView = paidLiveTryDurationSelectView;
            if (this.paidLiveVisibilityRange != 6) {
                z = true;
            }
            paidLiveTryDurationSelectView.setPanelEnable(z);
        }
    }

    private final void initPaidLiveVisibility() {
        if (PaidLiveBroadcastUtils.LIZIZ()) {
            TextView textView = (TextView) _$_findCachedViewById(R.id.title);
            if (textView != null) {
                textView.setText("观众试看");
            }
            TextView subTitle = getSubTitle();
            if (subTitle != null) {
                UtilityKotlinExtentionsKt.LJIL(subTitle);
            }
            TextView subTitle2 = getSubTitle();
            if (subTitle2 != null) {
                subTitle2.setText("试看范围");
            }
            initPaidLiveTryDurationItem();
        } else {
            TextView textView2 = (TextView) _$_findCachedViewById(R.id.title);
            if (textView2 != null) {
                textView2.setText("试看范围");
            }
        }
        initPaidLiveItem();
        setPaidLiveStatus();
    }

    private final boolean isGroupVisible() {
        StartLiveViewModel startLiveViewModel;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtRl1;
        if (!C635680Opn.LIZ().booleanValue() || (startLiveViewModel = this.startLiveViewModel) == null || (interfaceC1162204ZtRl1 = startLiveViewModel.Rl1()) == null || interfaceC1162204ZtRl1.getValue().intValue() != 15) {
            return false;
        }
        return true;
    }

    private final void logPaidLiveEntranceShow() {
        C2359291HGy.LIZLLL().sendLog("livesdk_live_visible_range_paid_show", MapsKt__MapsKt.mapOf(TuplesKt.to("user_id", getMCurrentUserId()), TuplesKt.to("event_page", "live_take_page")), new Object[0]);
    }

    public final void cancelPaidLiveStatus() {
        StartLiveViewModel startLiveViewModel;
        InterfaceC1616790s4A interfaceC1616790s4A;
        PreviewVisibilityContainerItemView containerItemPaidLive = getContainerItemPaidLive();
        if (containerItemPaidLive != null && containerItemPaidLive.f && (startLiveViewModel = this.startLiveViewModel) != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) startLiveViewModel.v4.LIZ(startLiveViewModel, StartLiveViewModel.B4[95])) != null) {
            interfaceC1616790s4A.LIZ(Unit.INSTANCE);
        }
    }

    public final void logPaidLiveEntranceClick() {
        C2359291HGy.LIZLLL().sendLog("livesdk_live_visible_range_paid_click", MapsKt__MapsKt.mapOf(TuplesKt.to("user_id", getMCurrentUserId()), TuplesKt.to("event_page", "live_take_page")), new Object[0]);
    }

    private final void initPaidLiveItem() {
        this.containerItemMap.clear();
        if (this.isSecretUser) {
            addPaidLiveItem(this.containerItemMap, 1, getContainerItemPublic());
        } else {
            addPaidLiveItem(this.containerItemMap, 0, getContainerItemPublic());
        }
        addPaidLiveItem(this.containerItemMap, 13, getContainerItemCannotSee());
        addPaidLiveItem(this.containerItemMap, 12, getContainerItemCanSee());
        if (PaidLiveBroadcastUtils.LIZIZ()) {
            Map<Integer, PreviewVisibilityContainerItemView> map = this.containerItemMap;
            PreviewVisibilityContainerItemView containerItemFriend = getContainerItemFriend();
            if (containerItemFriend != null) {
                containerItemFriend.setEnable(this.isShowNotPreviewOption);
            } else {
                containerItemFriend = null;
            }
            addPaidLiveItem(map, 6, containerItemFriend);
        } else if (this.isShowNotPreviewOption) {
            addPaidLiveItem(this.containerItemMap, 6, getContainerItemFriend());
        }
        setRootViewClickListener(this.containerItemMap, this.mPaidLiveItemClickListener);
        PreviewVisibilityContainerItemView containerItemCanSee = getContainerItemCanSee();
        if (containerItemCanSee != null) {
            containerItemCanSee.setOnEditIconClickListener(this.mPaidLiveItemEditClickListener);
        }
        PreviewVisibilityContainerItemView containerItemCannotSee = getContainerItemCannotSee();
        if (containerItemCannotSee != null) {
            containerItemCannotSee.setOnEditIconClickListener(this.mPaidLiveItemEditClickListener);
        }
    }

    public final void refreshSetStatus() {
        StartLiveViewModel startLiveViewModel = this.startLiveViewModel;
        if (startLiveViewModel != null) {
            int iIntValue = startLiveViewModel.Rl1().getValue().intValue();
            if (isPaidLive()) {
                iIntValue = 7;
            }
            if (isGroupVisible()) {
                iIntValue = 3;
            }
            if (isPaidLive()) {
                PreviewVisibilityContainerItemView previewVisibilityContainerItemView = this.containerItemMap.get(999);
                if (previewVisibilityContainerItemView != null) {
                    previewVisibilityContainerItemView.setEnable(false);
                }
            } else {
                PreviewVisibilityContainerItemView previewVisibilityContainerItemView2 = this.containerItemMap.get(999);
                if (previewVisibilityContainerItemView2 != null) {
                    previewVisibilityContainerItemView2.setEnable(true);
                }
            }
            PreviewVisibilityContainerItemView previewVisibilityContainerItemView3 = this.containerItemMap.get(Integer.valueOf(iIntValue));
            if (previewVisibilityContainerItemView3 != null) {
                previewVisibilityContainerItemView3.setSelect(true);
                Map<Integer, PreviewVisibilityContainerItemView> map = this.containerItemMap;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<Integer, PreviewVisibilityContainerItemView> entry : map.entrySet()) {
                    if (entry.getKey().intValue() != iIntValue) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                Iterator it = linkedHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    ((PreviewVisibilityContainerItemView) ((Map.Entry) it.next()).getValue()).setSelect(false);
                }
            }
        }
    }

    public final void sendOnResumeLog() {
        LiveMode value;
        Object obj;
        Integer value2;
        InterfaceC1162704Zy<RoomCreateInfo> interfaceC1162704ZyKl1;
        RoomCreateInfo value3;
        TopAreaComponent topAreaComponent;
        AudienceLimitSubComponent audienceLimitSubComponent;
        Integer num;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtRl1;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtRl12;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1;
        Pair[] pairArr = new Pair[4];
        StartLiveViewModel startLiveViewModel = this.startLiveViewModel;
        Integer value4 = null;
        if (startLiveViewModel != null && (interfaceC1162204ZtVl1 = startLiveViewModel.vl1()) != null) {
            value = interfaceC1162204ZtVl1.getValue();
        } else {
            value = null;
        }
        String string = "0";
        if (value != LiveMode.MEDIA) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[0] = TuplesKt.to("is_media_room", obj);
        pairArr[1] = TuplesKt.to("user_id", getMCurrentUserId());
        pairArr[2] = TuplesKt.to("event_page", "live_take_page");
        StartLiveViewModel startLiveViewModel2 = this.startLiveViewModel;
        if (startLiveViewModel2 != null && (interfaceC1162204ZtRl12 = startLiveViewModel2.Rl1()) != null) {
            value2 = interfaceC1162204ZtRl12.getValue();
        } else {
            value2 = null;
        }
        pairArr[3] = TuplesKt.to("visible_range", StartLiveVisibilityRange.LIZIZ(value2, this.isSecretUser));
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (isPaidLive()) {
            mapMutableMapOf.put("visible_range", "paid");
            StartLiveViewModel startLiveViewModel3 = this.startLiveViewModel;
            if (startLiveViewModel3 != null && (interfaceC1162204ZtRl1 = startLiveViewModel3.Rl1()) != null) {
                value4 = interfaceC1162204ZtRl1.getValue();
            }
            mapMutableMapOf.put("preview_range", StartLiveVisibilityRange.LIZ(value4));
        }
        if (!this.isOriginPanel) {
            mapMutableMapOf.put("is_ticket", ProfileManager.VERSION);
            mapMutableMapOf.put("visible_range", "paid");
            mapMutableMapOf.put("preview_range", StartLiveVisibilityRange.LIZ(Integer.valueOf(this.paidLiveVisibilityRange)));
            return;
        }
        mapMutableMapOf.put("is_ticket", "0");
        PreviewWidgetContext previewWidgetContext = this.dataContext;
        if (previewWidgetContext != null && (interfaceC1162704ZyKl1 = previewWidgetContext.kl1()) != null && (value3 = interfaceC1162704ZyKl1.getValue()) != null && (topAreaComponent = value3.g2) != null && (audienceLimitSubComponent = topAreaComponent.audienceLimitSubComponent) != null && (num = audienceLimitSubComponent.maxAudienceCnt) != null && num.intValue() != -1) {
            string = num.toString();
        }
        mapMutableMapOf.put("limit_range", string);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_visible_range_setting_show", mapMutableMapOf, new Object[0]);
        if (!this.containerItemMap.containsKey(7)) {
            return;
        }
        logPaidLiveEntranceShow();
    }

    public final void setPaidLiveStatus() {
        int size;
        int size2;
        PreviewVisibilityContainerItemView previewVisibilityContainerItemView = this.containerItemMap.get(Integer.valueOf(this.paidLiveVisibilityRange));
        if (previewVisibilityContainerItemView != null) {
            if (PaidLiveBroadcastUtils.LIZIZ()) {
                int i = this.paidLiveVisibilityRange;
                List<User> currentPaidLiveSelectedUserList = getCurrentPaidLiveSelectedUserList();
                if (currentPaidLiveSelectedUserList != null) {
                    size2 = currentPaidLiveSelectedUserList.size();
                } else {
                    size2 = 0;
                }
                previewVisibilityContainerItemView.E1(i, i, size2);
            }
            previewVisibilityContainerItemView.setSelect(true);
            Map<Integer, PreviewVisibilityContainerItemView> map = this.containerItemMap;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<Integer, PreviewVisibilityContainerItemView> entry : map.entrySet()) {
                if (entry.getKey().intValue() != this.paidLiveVisibilityRange) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                if (PaidLiveBroadcastUtils.LIZIZ()) {
                    PreviewVisibilityContainerItemView previewVisibilityContainerItemView2 = (PreviewVisibilityContainerItemView) entry2.getValue();
                    int iIntValue = ((Number) entry2.getKey()).intValue();
                    int i2 = this.paidLiveVisibilityRange;
                    List<User> currentPaidLiveSelectedUserList2 = getCurrentPaidLiveSelectedUserList();
                    if (currentPaidLiveSelectedUserList2 != null) {
                        size = currentPaidLiveSelectedUserList2.size();
                    } else {
                        size = 0;
                    }
                    previewVisibilityContainerItemView2.E1(iIntValue, i2, size);
                }
                ((PreviewVisibilityContainerItemView) entry2.getValue()).setSelect(false);
            }
        }
    }

    private final void initOriginVisibility() {
        InterfaceC1616790s4A interfaceC1616790s4A;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        Disposable disposableSubscribe2;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtRl1;
        Observable<Integer> observableOnValueChanged;
        Disposable disposableSubscribe3;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtRl12;
        Observable<Integer> observableOnValueChanged2;
        Integer value;
        Disposable disposableSubscribe4;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtRl13;
        TextView subTitle = getSubTitle();
        if (subTitle != null) {
            UtilityKotlinExtentionsKt.LJIJI(subTitle);
        }
        StartLiveViewModel startLiveViewModel = this.startLiveViewModel;
        if (startLiveViewModel != null && (interfaceC1162204ZtRl12 = startLiveViewModel.Rl1()) != null && (observableOnValueChanged2 = interfaceC1162204ZtRl12.onValueChanged()) != null) {
            StartLiveViewModel startLiveViewModel2 = this.startLiveViewModel;
            if (startLiveViewModel2 != null && (interfaceC1162204ZtRl13 = startLiveViewModel2.Rl1()) != null) {
                value = interfaceC1162204ZtRl13.getValue();
            } else {
                value = null;
            }
            Observable<Integer> observableStartWith = observableOnValueChanged2.startWith((Observable<Integer>) value);
            if (observableStartWith != null && (disposableSubscribe4 = observableStartWith.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 183), 116))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe4, this.compositeDisposable);
            }
        }
        StartLiveViewModel startLiveViewModel3 = this.startLiveViewModel;
        if (startLiveViewModel3 != null && (interfaceC1162204ZtRl1 = startLiveViewModel3.Rl1()) != null && (observableOnValueChanged = interfaceC1162204ZtRl1.onValueChanged()) != null && (disposableSubscribe3 = observableOnValueChanged.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 184), 116))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe3, this.compositeDisposable);
        }
        StartLiveVisibilityContext startLiveVisibilityContext = this.visibilityContext;
        if (startLiveVisibilityContext != null) {
            Disposable disposableSubscribe5 = startLiveVisibilityContext.rl1().onValueChanged().startWith((Observable<List<User>>) startLiveVisibilityContext.rl1().getValue()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 185), 116));
            if (disposableSubscribe5 != null) {
                RxUtilKt.LIZIZ(disposableSubscribe5, this.compositeDisposable);
            }
            if (C635680Opn.LIZ().booleanValue() && (disposableSubscribe2 = startLiveVisibilityContext.ql1().onValueChanged().startWith((Observable<AbstractC1443570nYm<List<LiveGroupData>>>) C1579790r6U.LIZ(startLiveVisibilityContext.ql1().getValue())).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 186), 116))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe2, this.compositeDisposable);
            }
            Disposable disposableSubscribe6 = startLiveVisibilityContext.tl1().onValueChanged().startWith((Observable<List<User>>) startLiveVisibilityContext.tl1().getValue()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 187), 116));
            if (disposableSubscribe6 != null) {
                RxUtilKt.LIZIZ(disposableSubscribe6, this.compositeDisposable);
            }
            Disposable disposableSubscribe7 = startLiveVisibilityContext.vl1().onValueChanged().startWith((Observable<List<User>>) startLiveVisibilityContext.vl1().getValue()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 188), 116));
            if (disposableSubscribe7 != null) {
                RxUtilKt.LIZIZ(disposableSubscribe7, this.compositeDisposable);
            }
            C951570alE c951570alE = startLiveVisibilityContext.S;
            KProperty<?>[] kPropertyArr = StartLiveVisibilityContext.T;
            Disposable disposableSubscribe8 = ((InterfaceC1616790s4A) c951570alE.LIZ(startLiveVisibilityContext, kPropertyArr[24])).onEvent().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 189), 116));
            if (disposableSubscribe8 != null) {
                RxUtilKt.LIZIZ(disposableSubscribe8, this.compositeDisposable);
            }
            StartLiveVisibilityContext startLiveVisibilityContext2 = this.visibilityContext;
            if (startLiveVisibilityContext2 != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) startLiveVisibilityContext2.B.LIZ(startLiveVisibilityContext2, kPropertyArr[19])) != null && (publishSubjectOnEvent = interfaceC1616790s4A.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, BuildConfig.VERSION_CODE), 116))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.compositeDisposable);
            }
        }
    }

    public final void initItemMap() {
        boolean z;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
        View view_$_findCachedViewById;
        LiveMode value;
        InterfaceC1162204Zt<Pair<LiveMode, List<RoomCreateInfo.ConfigItem>>> interfaceC1162204ZtDm1;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1;
        InterfaceC1162704Zy<RoomCreateInfo> interfaceC1162704ZyKl1;
        RoomCreateInfo value2;
        C1463540o4z c1463540o4z;
        PreviewWidgetContext previewWidgetContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLl1;
        this.containerItemMap.clear();
        if (this.isSecretUser) {
            addItem(this.containerItemMap, 1, getContainerItemPublic());
        } else {
            addItem(this.containerItemMap, 0, getContainerItemPublic());
        }
        addItem(this.containerItemMap, 4, getContainerItemCannotSee());
        addItem(this.containerItemMap, 3, getContainerItemCanSee());
        addItem(this.containerItemMap, 2, getContainerItemFriend());
        if (Intrinsics.areEqual(C785640Ul5.LIZ.getValue().LIZ(), Boolean.TRUE) && (previewWidgetContext = this.dataContext) != null && (interfaceC1162204ZtLl1 = previewWidgetContext.ll1()) != null && interfaceC1162204ZtLl1.getValue().booleanValue()) {
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.wgj);
            if (view_$_findCachedViewById2 != null) {
                view_$_findCachedViewById2.setVisibility(0);
            }
            addItem(this.containerItemMap, 999, getContainerItemCountLimit());
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id._07o_res_0x7f0ab0c4);
        if (view_$_findCachedViewById3 != null) {
            view_$_findCachedViewById3.setVisibility(0);
        }
        addItem(this.containerItemMap, 11, getContainerItemTrial());
        PreviewWidgetContext previewWidgetContext2 = this.dataContext;
        if (previewWidgetContext2 != null && (interfaceC1162704ZyKl1 = previewWidgetContext2.kl1()) != null && (value2 = interfaceC1162704ZyKl1.getValue()) != null && (c1463540o4z = value2.u1) != null && c1463540o4z.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            StartLiveViewModel startLiveViewModel = this.startLiveViewModel;
            Pair<LiveMode, List<RoomCreateInfo.ConfigItem>> value3 = null;
            if (startLiveViewModel != null && (interfaceC1162204ZtVl1 = startLiveViewModel.vl1()) != null) {
                value = interfaceC1162204ZtVl1.getValue();
            } else {
                value = null;
            }
            if (value == LiveMode.VIDEO || value == LiveMode.AUDIO || value == LiveMode.SCREEN_RECORD) {
                StartLiveViewModel startLiveViewModel2 = this.startLiveViewModel;
                if (startLiveViewModel2 != null && (interfaceC1162204ZtDm1 = startLiveViewModel2.dm1()) != null) {
                    value3 = interfaceC1162204ZtDm1.getValue();
                }
                if (PaidLiveBroadcastUtils.LIZLLL(value3)) {
                    View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.s0q);
                    if (view_$_findCachedViewById4 != null) {
                        view_$_findCachedViewById4.setVisibility(0);
                    }
                    View view_$_findCachedViewById5 = _$_findCachedViewById(R.id.e0o);
                    if (view_$_findCachedViewById5 != null) {
                        view_$_findCachedViewById5.setVisibility(8);
                    }
                    addItem(this.containerItemMap, 7, getContainerItemPaidLive());
                }
            }
        }
        StartLiveViewModel startLiveViewModel3 = this.startLiveViewModel;
        if (startLiveViewModel3 != null && (interfaceC1162204ZtQl1 = startLiveViewModel3.ql1()) != null && interfaceC1162204ZtQl1.getValue().booleanValue()) {
            View view_$_findCachedViewById6 = _$_findCachedViewById(R.id.s0q);
            if (view_$_findCachedViewById6 != null) {
                view_$_findCachedViewById6.setVisibility(0);
            }
            addItem(this.containerItemMap, 5, getContainerItemVip());
            if (this.containerItemMap.containsKey(7) && this.containerItemMap.containsKey(5) && (view_$_findCachedViewById = _$_findCachedViewById(R.id.e0o)) != null) {
                view_$_findCachedViewById.setVisibility(0);
            }
        }
        setRootViewClickListener(this.containerItemMap, this.mItemClickListener);
        PreviewVisibilityContainerItemView containerItemCanSee = getContainerItemCanSee();
        if (containerItemCanSee != null) {
            containerItemCanSee.setOnEditIconClickListener(this.mItemEditClickListener);
        }
        PreviewVisibilityContainerItemView containerItemCannotSee = getContainerItemCannotSee();
        if (containerItemCannotSee != null) {
            containerItemCannotSee.setOnEditIconClickListener(this.mItemEditClickListener);
        }
        PreviewVisibilityContainerItemView containerItemTrial = getContainerItemTrial();
        if (containerItemTrial != null) {
            containerItemTrial.setOnEditIconClickListener(this.mItemEditClickListener);
        }
        PreviewVisibilityContainerItemView containerItemPaidLive = getContainerItemPaidLive();
        if (containerItemPaidLive != null) {
            containerItemPaidLive.setOnEditIconClickListener(this.mItemPaidEditListener);
        }
        PreviewVisibilityContainerItemView containerItemCountLimit = getContainerItemCountLimit();
        if (containerItemCountLimit != null) {
            containerItemCountLimit.setOnEditIconClickListener(this.mItemEditClickListener);
        }
    }

    public final void setPaidLiveCallBack(Function1<? super PaidPreviewVisibilityOptionsResultModel, Unit> function1) {
        this.paidLiveCallBack = function1;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120b79);
        setShouldUseNewPanel(true);
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invokePaidLiveCallback(int r5) {
        /*
            r4 = this;
            com.bytedance.android.live.browser.jsbridge.base.PaidPreviewVisibilityOptionsResultModel r1 = new com.bytedance.android.live.browser.jsbridge.base.PaidPreviewVisibilityOptionsResultModel
            r1.<init>()
            X.0nUI r2 = new X.0nUI
            r2.<init>()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            r2.LJFF(r0)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r0 = 12
            if (r5 == r0) goto La5
            r0 = 13
            if (r5 != r0) goto L33
            com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext r0 = r4.visibilityContext
            if (r0 == 0) goto L9f
            X.04Zt r0 = r0.ll1()
            if (r0 == 0) goto L9f
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L9f
        L30:
            r3.addAll(r0)
        L33:
            r2.LJ(r3)
            boolean r0 = com.bytedance.android.live.broadcast.utils.PaidLiveBroadcastUtils.LIZIZ()
            if (r0 == 0) goto L9d
            com.bytedance.android.live.broadcast.preview.container.PaidLiveTryDurationSelectView r0 = r4.paidLiveTryDurationSelectView
            if (r0 == 0) goto L9b
            int r0 = r0.getCurrentSelectDuration()
        L44:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L48:
            r2.LIZLLL(r0)
            r1.LIZIZ(r2)
            kotlin.jvm.functions.Function1<? super com.bytedance.android.live.browser.jsbridge.base.PaidPreviewVisibilityOptionsResultModel, kotlin.Unit> r0 = r4.paidLiveCallBack
            if (r0 == 0) goto L55
            r0.invoke(r1)
        L55:
            com.bytedance.android.live.broadcast.preview.StartLiveViewModel r0 = r4.startLiveViewModel
            if (r0 == 0) goto L6e
            X.04Zt r1 = r0.El1()
            if (r1 == 0) goto L6e
            com.bytedance.android.live.broadcast.preview.container.PaidLiveTryDurationSelectView r0 = r4.paidLiveTryDurationSelectView
            if (r0 == 0) goto L99
            int r0 = r0.getCurrentSelectDuration()
        L67:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.setValue(r0)
        L6e:
            com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext r0 = r4.visibilityContext
            if (r0 == 0) goto L83
            X.04Zt r0 = r0.kl1()
            if (r0 == 0) goto L83
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L83
            r0.clear()
        L83:
            com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext r0 = r4.visibilityContext
            if (r0 == 0) goto L98
            X.04Zt r0 = r0.ll1()
            if (r0 == 0) goto L98
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L98
            r0.clear()
        L98:
            return
        L99:
            r0 = -1
            goto L67
        L9b:
            r0 = 0
            goto L48
        L9d:
            r0 = 0
            goto L44
        L9f:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L30
        La5:
            com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext r0 = r4.visibilityContext
            if (r0 == 0) goto Lbc
            X.04Zt r0 = r0.kl1()
            if (r0 == 0) goto Lbc
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto Lbc
        Lb7:
            r3.addAll(r0)
            goto L33
        Lbc:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto Lb7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.preview.container.PreviewVisibilityContainerDialog.invokePaidLiveCallback(int):void");
    }

    public final void logVisibilityRangeClick(int i) {
        LiveMode value;
        Object obj;
        Integer numValueOf;
        InterfaceC1162704Zy<RoomCreateInfo> interfaceC1162704ZyKl1;
        RoomCreateInfo value2;
        TopAreaComponent topAreaComponent;
        AudienceLimitSubComponent audienceLimitSubComponent;
        Integer num;
        String strLIZIZ;
        String string;
        InterfaceC1162204Zt<List<User>> interfaceC1162204ZtLl1;
        List<User> value3;
        InterfaceC1162204Zt<List<User>> interfaceC1162204ZtKl1;
        List<User> value4;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtRl1;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1;
        Pair[] pairArr = new Pair[4];
        StartLiveViewModel startLiveViewModel = this.startLiveViewModel;
        if (startLiveViewModel != null && (interfaceC1162204ZtVl1 = startLiveViewModel.vl1()) != null) {
            value = interfaceC1162204ZtVl1.getValue();
        } else {
            value = null;
        }
        String string2 = "0";
        if (value != LiveMode.MEDIA) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[0] = TuplesKt.to("is_media_room", obj);
        pairArr[1] = TuplesKt.to("user_id", getMCurrentUserId());
        pairArr[2] = TuplesKt.to("event_page", "live_take_page");
        if (i == 999) {
            StartLiveViewModel startLiveViewModel2 = this.startLiveViewModel;
            if (startLiveViewModel2 != null && (interfaceC1162204ZtRl1 = startLiveViewModel2.Rl1()) != null) {
                numValueOf = interfaceC1162204ZtRl1.getValue();
            } else {
                numValueOf = null;
            }
        } else {
            numValueOf = Integer.valueOf(i);
        }
        String str = "visible_range";
        pairArr[3] = TuplesKt.to("visible_range", StartLiveVisibilityRange.LIZIZ(numValueOf, this.isSecretUser));
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (!this.isOriginPanel) {
            String strLIZ = StartLiveVisibilityRange.LIZ(Integer.valueOf(i));
            mapMutableMapOf.put("is_ticket", ProfileManager.VERSION);
            mapMutableMapOf.put("visible_range", "paid");
            mapMutableMapOf.put("preview_range", strLIZ);
            ArrayList arrayList = new ArrayList();
            StartLiveVisibilityContext startLiveVisibilityContext = this.visibilityContext;
            if (startLiveVisibilityContext != null && (interfaceC1162204ZtKl1 = startLiveVisibilityContext.kl1()) != null && (value4 = interfaceC1162204ZtKl1.getValue()) != null) {
                arrayList.addAll(value4);
            }
            ArrayList arrayList2 = new ArrayList();
            StartLiveVisibilityContext startLiveVisibilityContext2 = this.visibilityContext;
            if (startLiveVisibilityContext2 != null && (interfaceC1162204ZtLl1 = startLiveVisibilityContext2.ll1()) != null && (value3 = interfaceC1162204ZtLl1.getValue()) != null) {
                arrayList2.addAll(value3);
            }
            String str2 = "";
            if (Intrinsics.areEqual(strLIZ, "visible")) {
                strLIZIZ = C944130aZE.LIZIZ(null, arrayList);
            } else if (!Intrinsics.areEqual(strLIZ, "invisible")) {
                strLIZIZ = "";
            } else {
                strLIZIZ = C944130aZE.LIZIZ(null, arrayList2);
            }
            if (!Intrinsics.areEqual(strLIZ, "visible") ? !(!Intrinsics.areEqual(strLIZ, "invisible") || (string = Integer.valueOf(arrayList2.size()).toString()) == null) : (string = String.valueOf(arrayList.size())) != null) {
                str2 = string;
            }
            mapMutableMapOf.put("all_uid_list", strLIZIZ);
            mapMutableMapOf.put("list_length", str2);
            mapMutableMapOf.put("list_type", strLIZ);
            C2359291HGy.LIZLLL().sendLog("livesdk_live_visible_range_paid_setting_click", mapMutableMapOf, new Object[0]);
        } else {
            mapMutableMapOf.put("is_ticket", "0");
        }
        PreviewWidgetContext previewWidgetContext = this.dataContext;
        if (previewWidgetContext != null && (interfaceC1162704ZyKl1 = previewWidgetContext.kl1()) != null && (value2 = interfaceC1162704ZyKl1.getValue()) != null && (topAreaComponent = value2.g2) != null && (audienceLimitSubComponent = topAreaComponent.audienceLimitSubComponent) != null && (num = audienceLimitSubComponent.maxAudienceCnt) != null && num.intValue() != -1) {
            string2 = num.toString();
        }
        mapMutableMapOf.put("limit_range", string2);
        Integer numValueOf2 = Integer.valueOf(i);
        if (numValueOf2 != null && numValueOf2.intValue() == 999) {
            str = "access_limit";
        }
        mapMutableMapOf.put("click_area", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_visible_range_setting_click", mapMutableMapOf, new Object[0]);
    }

    public final void logVisibilityListGet(int i) {
        String strValueOf;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtHl1;
        List<User> listEmptyList;
        String str;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtSl1;
        String string;
        StartLiveVisibilityContext startLiveVisibilityContext;
        InterfaceC1162704Zy<List<LiveGroupData>> interfaceC1162704ZyQl1;
        List<LiveGroupData> value;
        InterfaceC1162704Zy<List<LiveGroupData>> interfaceC1162704ZyQl12;
        List<LiveGroupData> value2;
        String strJoinToString$default;
        InterfaceC1162204Zt<List<User>> interfaceC1162204ZtRl1;
        InterfaceC1162304Zu interfaceC1162304Zu;
        String strValueOf2;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtHl12;
        List<User> listEmptyList2;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtUl1;
        String string2;
        InterfaceC1162204Zt<List<User>> interfaceC1162204ZtTl1;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        String strValueOf3;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtHl13;
        List<User> listEmptyList3;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtWl1;
        String string3;
        InterfaceC1162204Zt<List<User>> interfaceC1162204ZtVl1;
        InterfaceC1162304Zu interfaceC1162304Zu3;
        String strValueOf4;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtHl14;
        List<User> listEmptyList4;
        LiveMode value3;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        String currentUserIdStr;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl12;
        InterfaceC1162204Zt<List<User>> interfaceC1162204ZtOl1;
        List<User> value4;
        String string4;
        InterfaceC1162204Zt<List<User>> interfaceC1162204ZtOl12;
        InterfaceC1162304Zu interfaceC1162304Zu4;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str2 = "";
        String str3 = "0";
        long jLongValue = 0;
        if (i != 3) {
            if (i != 4) {
                if (i != 11) {
                    if (i != 999) {
                        return;
                    }
                    StartLiveVisibilityContext startLiveVisibilityContext2 = this.visibilityContext;
                    if (startLiveVisibilityContext2 == null || (interfaceC1162304Zu4 = (InterfaceC1162304Zu) startLiveVisibilityContext2.v.LIZ(startLiveVisibilityContext2, StartLiveVisibilityContext.T[12])) == null || (strValueOf4 = Long.valueOf(((Number) interfaceC1162304Zu4.getValue()).longValue()).toString()) == null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        StartLiveViewModel startLiveViewModel = this.startLiveViewModel;
                        if (startLiveViewModel != null && (interfaceC1162204ZtHl14 = startLiveViewModel.hl1()) != null) {
                            jLongValue = interfaceC1162204ZtHl14.getValue().longValue();
                        }
                        strValueOf4 = String.valueOf(jCurrentTimeMillis + jLongValue);
                    }
                    linkedHashMap.put("server_time", strValueOf4);
                    StartLiveVisibilityContext startLiveVisibilityContext3 = this.visibilityContext;
                    if (startLiveVisibilityContext3 == null || (interfaceC1162204ZtOl12 = startLiveVisibilityContext3.ol1()) == null || (listEmptyList4 = interfaceC1162204ZtOl12.getValue()) == null) {
                        listEmptyList4 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    linkedHashMap.put("all_uid_list", C944130aZE.LIZIZ(null, listEmptyList4));
                    StartLiveVisibilityContext startLiveVisibilityContext4 = this.visibilityContext;
                    if (startLiveVisibilityContext4 != null && (interfaceC1162204ZtOl1 = startLiveVisibilityContext4.ol1()) != null && (value4 = interfaceC1162204ZtOl1.getValue()) != null && (string4 = Integer.valueOf(value4.size()).toString()) != null) {
                        str3 = string4;
                    }
                    linkedHashMap.put("list_length", str3);
                    StartLiveViewModel startLiveViewModel2 = this.startLiveViewModel;
                    if (startLiveViewModel2 == null || (interfaceC1162204ZtVl12 = startLiveViewModel2.vl1()) == null || (value3 = interfaceC1162204ZtVl12.getValue()) == null) {
                        value3 = LiveMode.VIDEO;
                    }
                    String strConvertLiveModeToString = LiveMode.convertLiveModeToString(value3);
                    Intrinsics.checkNotNullExpressionValue(strConvertLiveModeToString, "convertLiveModeToString(...)");
                    linkedHashMap.put("live_type", strConvertLiveModeToString);
                    linkedHashMap.put("list_type", "exemption");
                    IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                    if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) != null) {
                        str2 = currentUserIdStr;
                    }
                    linkedHashMap.put("anchor_id", str2);
                    linkedHashMap.put("event_page", "live_take_page_limit");
                    linkedHashMap.put("request_page", "live_start");
                    str = "livesdk_live_exemption_range_uidlist_get";
                } else {
                    StartLiveVisibilityContext startLiveVisibilityContext5 = this.visibilityContext;
                    if (startLiveVisibilityContext5 == null || (interfaceC1162304Zu3 = (InterfaceC1162304Zu) startLiveVisibilityContext5.f5637t.LIZ(startLiveVisibilityContext5, StartLiveVisibilityContext.T[10])) == null || (strValueOf3 = Long.valueOf(((Number) interfaceC1162304Zu3.getValue()).longValue()).toString()) == null) {
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        StartLiveViewModel startLiveViewModel3 = this.startLiveViewModel;
                        if (startLiveViewModel3 != null && (interfaceC1162204ZtHl13 = startLiveViewModel3.hl1()) != null) {
                            jLongValue = interfaceC1162204ZtHl13.getValue().longValue();
                        }
                        strValueOf3 = String.valueOf(jCurrentTimeMillis2 + jLongValue);
                    }
                    linkedHashMap.put("server_time", strValueOf3);
                    StartLiveVisibilityContext startLiveVisibilityContext6 = this.visibilityContext;
                    if (startLiveVisibilityContext6 == null || (interfaceC1162204ZtVl1 = startLiveVisibilityContext6.vl1()) == null || (listEmptyList3 = interfaceC1162204ZtVl1.getValue()) == null) {
                        listEmptyList3 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    linkedHashMap.put("all_uid_list", C944130aZE.LIZIZ(null, listEmptyList3));
                    StartLiveVisibilityContext startLiveVisibilityContext7 = this.visibilityContext;
                    if (startLiveVisibilityContext7 != null && (interfaceC1162204ZtWl1 = startLiveVisibilityContext7.wl1()) != null && (string3 = Integer.valueOf(interfaceC1162204ZtWl1.getValue().intValue()).toString()) != null) {
                        str3 = string3;
                    }
                    linkedHashMap.put("list_length", str3);
                    linkedHashMap.put("list_type", "moke_live");
                    str = "livesdk_live_moke_live_uidlist_get";
                }
            } else {
                StartLiveVisibilityContext startLiveVisibilityContext8 = this.visibilityContext;
                if (startLiveVisibilityContext8 == null || (interfaceC1162304Zu2 = (InterfaceC1162304Zu) startLiveVisibilityContext8.q.LIZ(startLiveVisibilityContext8, StartLiveVisibilityContext.T[7])) == null || (strValueOf2 = Long.valueOf(((Number) interfaceC1162304Zu2.getValue()).longValue()).toString()) == null) {
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    StartLiveViewModel startLiveViewModel4 = this.startLiveViewModel;
                    if (startLiveViewModel4 != null && (interfaceC1162204ZtHl12 = startLiveViewModel4.hl1()) != null) {
                        jLongValue = interfaceC1162204ZtHl12.getValue().longValue();
                    }
                    strValueOf2 = String.valueOf(jCurrentTimeMillis3 + jLongValue);
                }
                linkedHashMap.put("server_time", strValueOf2);
                StartLiveVisibilityContext startLiveVisibilityContext9 = this.visibilityContext;
                if (startLiveVisibilityContext9 == null || (interfaceC1162204ZtTl1 = startLiveVisibilityContext9.tl1()) == null || (listEmptyList2 = interfaceC1162204ZtTl1.getValue()) == null) {
                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                }
                linkedHashMap.put("all_uid_list", C944130aZE.LIZIZ(null, listEmptyList2));
                StartLiveVisibilityContext startLiveVisibilityContext10 = this.visibilityContext;
                if (startLiveVisibilityContext10 != null && (interfaceC1162204ZtUl1 = startLiveVisibilityContext10.ul1()) != null && (string2 = Integer.valueOf(interfaceC1162204ZtUl1.getValue().intValue()).toString()) != null) {
                    str3 = string2;
                }
                linkedHashMap.put("list_length", str3);
                linkedHashMap.put("list_type", "invisible");
                str = "livesdk_live_invisible_range_uidlist_get";
            }
        } else {
            StartLiveVisibilityContext startLiveVisibilityContext11 = this.visibilityContext;
            if (startLiveVisibilityContext11 == null || (interfaceC1162304Zu = (InterfaceC1162304Zu) startLiveVisibilityContext11.l.LIZ(startLiveVisibilityContext11, StartLiveVisibilityContext.T[2])) == null || (strValueOf = Long.valueOf(((Number) interfaceC1162304Zu.getValue()).longValue()).toString()) == null) {
                long jCurrentTimeMillis4 = System.currentTimeMillis();
                StartLiveViewModel startLiveViewModel5 = this.startLiveViewModel;
                if (startLiveViewModel5 != null && (interfaceC1162204ZtHl1 = startLiveViewModel5.hl1()) != null) {
                    jLongValue = interfaceC1162204ZtHl1.getValue().longValue();
                }
                strValueOf = String.valueOf(jCurrentTimeMillis4 + jLongValue);
            }
            linkedHashMap.put("server_time", strValueOf);
            StartLiveVisibilityContext startLiveVisibilityContext12 = this.visibilityContext;
            if (startLiveVisibilityContext12 == null || (interfaceC1162204ZtRl1 = startLiveVisibilityContext12.rl1()) == null || (listEmptyList = interfaceC1162204ZtRl1.getValue()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            linkedHashMap.put("all_uid_list", C944130aZE.LIZIZ(null, listEmptyList));
            if (C635680Opn.LIZ().booleanValue() && (startLiveVisibilityContext = this.visibilityContext) != null && (interfaceC1162704ZyQl1 = startLiveVisibilityContext.ql1()) != null && (value = interfaceC1162704ZyQl1.getValue()) != null && (!value.isEmpty())) {
                StartLiveVisibilityContext startLiveVisibilityContext13 = this.visibilityContext;
                if (startLiveVisibilityContext13 != null && (interfaceC1162704ZyQl12 = startLiveVisibilityContext13.ql1()) != null && (value2 = interfaceC1162704ZyQl12.getValue()) != null && (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(value2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)) != null) {
                    str2 = strJoinToString$default;
                }
                linkedHashMap.put("group_id_list", str2);
            }
            StartLiveVisibilityContext startLiveVisibilityContext14 = this.visibilityContext;
            if (startLiveVisibilityContext14 != null && (interfaceC1162204ZtSl1 = startLiveVisibilityContext14.sl1()) != null && (string = Integer.valueOf(interfaceC1162204ZtSl1.getValue().intValue()).toString()) != null) {
                str3 = string;
            }
            linkedHashMap.put("list_length", str3);
            linkedHashMap.put("list_type", "visible");
            str = "livesdk_live_visible_range_uidlist_get";
        }
        C2359291HGy.LIZLLL().sendLog(str, linkedHashMap, new Object[0]);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.isOriginPanel) {
            initOriginVisibility();
        } else {
            initPaidLiveVisibility();
        }
    }

    private final void setRootViewClickListener(Map<Integer, PreviewVisibilityContainerItemView> map, Function2<? super Integer, ? super PreviewVisibilityContainerItemView, Unit> function2) {
        for (Map.Entry<Integer, PreviewVisibilityContainerItemView> entry : map.entrySet()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(entry.getValue(), new ACListenerS16S0200000_2(function2, entry, 60));
        }
    }

    public final void itemClickEvent(int i, PreviewVisibilityContainerItemView previewVisibilityContainerItemView) {
        StartLiveViewModel startLiveViewModel;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtRl1;
        StartLiveViewModel startLiveViewModel2;
        InterfaceC1162204Zt<C1440740nUD> interfaceC1162204ZtDl1;
        C1440740nUD value;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtRl12;
        InterfaceC1616790s4A<C0B9B> interfaceC1616790s4AHl1;
        if (showChooseLimitDialog(i, new ALambdaS174S0101000_30(this, i, 2))) {
            return;
        }
        if (i == 7) {
            logPaidLiveEntranceClick();
            logVisibilityRangeClick(i);
            PreviewWidgetContext previewWidgetContext = this.dataContext;
            if (previewWidgetContext != null && (interfaceC1616790s4AHl1 = previewWidgetContext.hl1()) != null) {
                interfaceC1616790s4AHl1.LIZ(new C0B9B("take_visible", "visibility"));
                return;
            }
            return;
        }
        if (C1388505Ou.LIZ.getValue().booleanValue() && i == 5) {
            String mCurrentUserId = getMCurrentUserId();
            Intrinsics.checkNotNullExpressionValue(mCurrentUserId, "<get-mCurrentUserId>(...)");
            String value2 = new SettingKey<String>() { // from class: X.0UnX
            }.getValue();
            Intrinsics.checkNotNull(value2);
            C07Y1 c07y1 = new C07Y1(value2);
            C07Y1 c07y1LIZLLL = c07y1.LIZLLL("url");
            c07y1LIZLLL.LIZIZ("anchor_id", mCurrentUserId);
            c07y1LIZLLL.LIZIZ("author_id", mCurrentUserId);
            String string = c07y1.toString();
            IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
            if (iBaseLiveActionHandler != null) {
                iBaseLiveActionHandler.handle(getContext(), string);
            }
        } else {
            if (i != 999) {
            }
            logVisibilityRangeClick(i);
            logVisibilityListGet(i);
            dismiss();
        }
        cancelPaidLiveStatus();
        if (C635680Opn.LIZ().booleanValue() && 3 == i && (startLiveViewModel2 = this.startLiveViewModel) != null && (interfaceC1162204ZtDl1 = startLiveViewModel2.dl1()) != null && (value = interfaceC1162204ZtDl1.getValue()) != null && value.LIZ == 1) {
            StartLiveViewModel startLiveViewModel3 = this.startLiveViewModel;
            if (startLiveViewModel3 != null && (interfaceC1162204ZtRl12 = startLiveViewModel3.Rl1()) != null) {
                interfaceC1162204ZtRl12.setValue(15);
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startLiveViewModel selectedType: ");
            sb.append(i);
            ALogger.d("PreviewVisibilityContainerDialog", StringBuilderCache.release(sb));
            if (i != 5 && (startLiveViewModel = this.startLiveViewModel) != null && (interfaceC1162204ZtRl1 = startLiveViewModel.Rl1()) != null) {
                interfaceC1162204ZtRl1.setValue(Integer.valueOf(i));
            }
        }
        logVisibilityRangeClick(i);
        logVisibilityListGet(i);
        dismiss();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00e8 A[Catch: Exception -> 0x00f0, PHI: r3
      0x00e8: PHI (r3v7 android.net.Uri) = (r3v6 android.net.Uri), (r3v6 android.net.Uri), (r3v8 android.net.Uri) binds: [B:16:0x0061, B:36:0x00e0, B:38:0x00e6] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x00f0, blocks: (B:14:0x0057, B:17:0x0063, B:19:0x007a, B:21:0x0080, B:23:0x0086, B:25:0x008c, B:27:0x0098, B:29:0x009e, B:30:0x00a4, B:31:0x00ba, B:33:0x00c0, B:35:0x00d8, B:37:0x00e2, B:39:0x00e8), top: B:56:0x0057 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean showChooseLimitDialog(int r11, kotlin.jvm.functions.Function0<kotlin.Unit> r12) {
        /*
            Method dump skipped, instructions count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.preview.container.PreviewVisibilityContainerDialog.showChooseLimitDialog(int, kotlin.jvm.functions.Function0):boolean");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3e27, viewGroup, false);
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    private final void addPaidLiveItem(Map<Integer, PreviewVisibilityContainerItemView> map, int i, PreviewVisibilityContainerItemView previewVisibilityContainerItemView) {
        int size;
        if (previewVisibilityContainerItemView == null) {
            return;
        }
        map.put(Integer.valueOf(i), previewVisibilityContainerItemView);
        UtilityKotlinExtentionsKt.LJIL(previewVisibilityContainerItemView);
        if (!PaidLiveBroadcastUtils.LIZIZ()) {
            int i2 = this.paidLiveVisibilityRange;
            List<User> currentPaidLiveSelectedUserList = getCurrentPaidLiveSelectedUserList();
            if (currentPaidLiveSelectedUserList != null) {
                size = currentPaidLiveSelectedUserList.size();
            } else {
                size = 0;
            }
            previewVisibilityContainerItemView.E1(i, i2, size);
        }
    }

    private final void addItem(Map<Integer, PreviewVisibilityContainerItemView> map, int i, PreviewVisibilityContainerItemView previewVisibilityContainerItemView) {
        int iIntValue;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtOm1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtOm12;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtOm13;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtRl1;
        if (previewVisibilityContainerItemView == null) {
            return;
        }
        map.put(Integer.valueOf(i), previewVisibilityContainerItemView);
        UtilityKotlinExtentionsKt.LJIL(previewVisibilityContainerItemView);
        StartLiveViewModel startLiveViewModel = this.startLiveViewModel;
        if (startLiveViewModel != null && (interfaceC1162204ZtRl1 = startLiveViewModel.Rl1()) != null) {
            iIntValue = interfaceC1162204ZtRl1.getValue().intValue();
        } else {
            iIntValue = 0;
        }
        boolean zBooleanValue = true;
        if (i == 5 && C289890BHs.LIZ.getValue().booleanValue()) {
            zBooleanValue = C289880BHr.LIZ();
            StartLiveViewModel startLiveViewModel2 = this.startLiveViewModel;
            if (startLiveViewModel2 == null || (interfaceC1162204ZtOm13 = startLiveViewModel2.om1()) == null || interfaceC1162204ZtOm13.getValue().booleanValue() != zBooleanValue) {
                StartLiveViewModel startLiveViewModel3 = this.startLiveViewModel;
                if (startLiveViewModel3 != null && (interfaceC1162204ZtOm12 = startLiveViewModel3.om1()) != null) {
                    interfaceC1162204ZtOm12.setValue(Boolean.valueOf(zBooleanValue));
                }
                ALogger.e("PreviewVisibilityContainerDialog", "viewmodel value not equal sp value");
            }
        }
        StartLiveViewModel startLiveViewModel4 = this.startLiveViewModel;
        if (startLiveViewModel4 != null && (interfaceC1162204ZtOm1 = startLiveViewModel4.om1()) != null) {
            zBooleanValue = interfaceC1162204ZtOm1.getValue().booleanValue();
        }
        previewVisibilityContainerItemView.H1(i, this.visibilityContext, isPaidLive(), iIntValue, this.isSecretUser, zBooleanValue);
    }
}
