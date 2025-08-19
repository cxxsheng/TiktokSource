package com.bytedance.android.live.broadcast.widget;

import X.C1444670naY;
import X.C1445270nbW;
import X.C1447330neq;
import X.C1447340ner;
import X.C1447350nes;
import X.C2359291HGy;
import X.InterfaceC1162204Zt;
import X.InterfaceC1438650nQq;
import X.InterfaceC1445080nbD;
import X.InterfaceC1485280oe3;
import Y.AConsumerS117S0100000_30;
import Y.ASListenerS0S0300000_6;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearSnapHelper;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesource.broadcast.preview.widget.focus.CardScrollerView;
import com.bytedance.android.livesource.broadcast.preview.widget.focus.ScrollerItemType;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public final class PreviewDailyPlayScrollerWidget extends AbsPreviewWidget {
    public static final /* synthetic */ KProperty<Object>[] u;
    public CardScrollerView r;
    public C1447350nes s;
    public final String p = "PreviewDailyPlayScrollerWidget";
    public final Lazy q = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveViewModel.class);

    /* renamed from: t, reason: collision with root package name */
    public final List<C1447340ner> f5679t = CollectionsKt__CollectionsKt.mutableListOf(new C1447340ner(ScrollerItemType.Empty, R.drawable.__res_0x7f087024), new C1447340ner(ScrollerItemType.Stick, R.drawable.__res_0x7f086939));

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3881;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return this.p;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreviewDailyPlayScrollerWidget.class, "startLiveViewModel", "getStartLiveViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        u = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        CardScrollerView cardScrollerView;
        super.onCreate();
        InterfaceC1445080nbD interfaceC1445080nbD = this.f;
        if (interfaceC1445080nbD != null) {
            cardScrollerView = (CardScrollerView) interfaceC1445080nbD.findViewById(R.id.jaw);
        } else {
            cardScrollerView = null;
        }
        this.r = cardScrollerView;
        C1447350nes c1447350nes = new C1447350nes(this.f5679t, new ALambdaS914S0100000_30(this, 381), new ALambdaS914S0100000_30(this, 382));
        this.s = c1447350nes;
        CardScrollerView cardScrollerView2 = this.r;
        if (cardScrollerView2 != null) {
            cardScrollerView2.setAdapter(c1447350nes);
        }
        CardScrollerView cardScrollerView3 = this.r;
        if (cardScrollerView3 != null) {
            ALambdaS914S0100000_30 aLambdaS914S0100000_30 = new ALambdaS914S0100000_30(this, 383);
            LinearSnapHelper linearSnapHelper = new LinearSnapHelper();
            linearSnapHelper.attachToRecyclerView(cardScrollerView3.a);
            cardScrollerView3.a.addOnScrollListener(new ASListenerS0S0300000_6(cardScrollerView3, linearSnapHelper, aLambdaS914S0100000_30, 1));
        }
        Disposable disposableSubscribe = Jg().el1().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 384), 188));
        if (disposableSubscribe != null) {
            getCompositeDisposable().add(disposableSubscribe);
        }
    }

    public final void zh(int i) {
        InterfaceC1438650nQq interfaceC1438650nQq;
        InterfaceC1445080nbD interfaceC1445080nbD;
        InterfaceC1438650nQq interfaceC1438650nQq2;
        int i2 = C1447330neq.LIZ[this.f5679t.get(i).LIZ.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                if (new SettingKey<Boolean>() { // from class: X.080c
                    {
                        Boolean bool = Boolean.TRUE;
                    }
                }.getValue().booleanValue() && (interfaceC1445080nbD = this.f) != null && (interfaceC1438650nQq2 = (InterfaceC1438650nQq) interfaceC1445080nbD.getAbility(InterfaceC1438650nQq.class)) != null) {
                    interfaceC1438650nQq2.DO0();
                    return;
                }
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        InterfaceC1445080nbD interfaceC1445080nbD2 = this.f;
        if (interfaceC1445080nbD2 == null || (interfaceC1438650nQq = (InterfaceC1438650nQq) interfaceC1445080nbD2.getAbility(InterfaceC1438650nQq.class)) == null) {
            return;
        }
        interfaceC1438650nQq.Bj0(this.p);
    }

    public final void Ah(int i, String str) {
        IUser currentUser;
        LiveMode value;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtGl1;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        String logName = this.f5679t.get(i).LIZ.getLogName();
        LiveMode value2 = Jg().gl1().getValue();
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        String userId = null;
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUser = interfaceC1485280oe3User.getCurrentUser();
        } else {
            currentUser = null;
        }
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("shoot_way", C1445270nbW.LIZIZ(value2));
        pairArr[1] = TuplesKt.to("live_take_page_type", ((StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.q, this, u[0])).wl1());
        pairArr[2] = TuplesKt.to("event_page", "live_take_page");
        pairArr[3] = TuplesKt.to("entrance_name", logName);
        pairArr[4] = TuplesKt.to("module_name", "playmode_entrance_show");
        PreviewWidgetContext previewWidgetContextJg = Jg();
        if (previewWidgetContextJg != null && (interfaceC1162204ZtGl1 = previewWidgetContextJg.gl1()) != null) {
            value = interfaceC1162204ZtGl1.getValue();
        } else {
            value = null;
        }
        pairArr[5] = TuplesKt.to("live_type", C1444670naY.LIZJ(value));
        if (currentUser != null) {
            userId = currentUser.getUserId();
        }
        pairArr[6] = TuplesKt.to("anchor_id", userId);
        C2359291HGy.LIZLLL().sendLogAsync(str, MapsKt__MapsKt.hashMapOf(pairArr), new Object[0]);
    }
}
