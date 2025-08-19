package com.bytedance.android.live.broadcast.widget;

import X.C0PM4;
import X.C1295704vQ;
import X.C1430690nE0;
import X.C1441490nVQ;
import X.C1443250nYG;
import X.C1443270nYI;
import X.C1621630sBy;
import X.C1713006gX;
import X.C1773706qK;
import X.C2397981InJ;
import X.C289910BHu;
import X.C941030aUE;
import Y.AConsumerS117S0100000_30;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.broadcast.api.model.CategoryNode;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.tools.ToolAreaItem;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.utility.StringUtils;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.AFLambdaS413S0000000_53;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

@ToolAreaItem(key = "SETTING")
/* loaded from: classes25.dex */
public final class PreviewSettingWidget extends AbsPreviewWidget {
    public static final /* synthetic */ KProperty<Object>[] w;
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 307));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 309));
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 308));
    public final Lazy s = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveViewModel.class);

    /* renamed from: t, reason: collision with root package name */
    public int f5695t;
    public boolean u;
    public boolean v;

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "PreviewSettingWidget";
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final void dc() {
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d38a4;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a118";
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreviewSettingWidget.class, "startLiveViewModel", "getStartLiveViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        w = new KProperty[]{propertyReference1Impl};
    }

    public static boolean Ah() {
        Integer numLIZ = LivePluginProperties.LIVE_SETTING_GIFT_OPEN.LIZ();
        if (numLIZ != null && numLIZ.intValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            TimonTransmit.android_view_View_removeCallbacks(viewGroup, (Runnable) this.r.getValue());
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        Jg().nl1().LIZ(new C1443250nYG("SETTING", false, ""));
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_START_SETTTING_TIPS_SHOW;
        Boolean bool = Boolean.FALSE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        super.onPause();
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void xh() {
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_GEN_PLAY_SHOW;
        Boolean boolLIZ = LivePluginProperties.LIVE_GEN_PLAY_BACKUP_SHOW.LIZ();
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolLIZ);
        if (!LivePluginProperties.LIVE_RECORD_SHOW.LIZ().booleanValue() && !pluginProperty.LIZ().booleanValue() && !this.u && !Ah()) {
            C1773706qK.LIZJ();
        }
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            UtilityKotlinExtentionsKt.LJIL(viewGroup);
        }
    }

    public final boolean zh() {
        if (Jg().gl1().getValue() != LiveMode.MEDIA) {
            return false;
        }
        View view = (View) this.p.getValue();
        if (view != null) {
            view.setVisibility(8);
        }
        C1441490nVQ c1441490nVQ = this.h;
        if (c1441490nVQ != null) {
            c1441490nVQ.LJIILL(false, false);
            return true;
        }
        return true;
    }

    public final void Bh() {
        if (zh()) {
            return;
        }
        boolean z = true;
        if (!LivePluginProperties.LIVE_START_SETTTING_DOT_SHOW.LIZ().booleanValue() || !this.v) {
            if (LivePluginProperties.LIVE_START_SETTING_FORENOTICE_DOT_SHOW.LIZ().booleanValue() && this.u) {
                this.f5695t = 1;
            } else if ((!C1773706qK.LIZJ() || LivePluginProperties.HAS_SHOW_ANCHOR_BACKTRACK_SETTING_DOT_PRE_LIVE.LIZ().booleanValue()) && ((!Ah() || !LivePluginProperties.LIVE_START_SETTTING_DOT_SHOW_FOR_GIFT.LIZ().booleanValue()) && (!C0PM4.LIZ.getValue().getLive_anchor_guide_clarity_open() || LivePluginProperties.LIVE_ANCHOR_RESOLUTION_ONE_OFF_KEYS.LIZ().getDot_preview_used()))) {
                Boolean boolLIZ = LivePluginProperties.LIVE_PREVIEW_AUDIENCE_SEE_OTHERS_PROFILE_DOT_SHOW.LIZ();
                Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
                if (!boolLIZ.booleanValue()) {
                    PluginProperty<Integer> pluginProperty = LivePluginProperties.LIVE_PREVIEW_CHOOSE_BETTER_CDN_DOT_SHOW;
                    Integer numLIZ = pluginProperty.LIZ();
                    if (numLIZ != null && numLIZ.intValue() == 0) {
                        C289910BHu.LJ(pluginProperty, 1);
                    } else {
                        z = false;
                    }
                }
            }
        }
        View view = (View) this.p.getValue();
        if (view != null) {
            UtilityKotlinExtentionsKt.LJJIFFI(view, z);
        }
        C1441490nVQ c1441490nVQ = this.h;
        if (c1441490nVQ != null) {
            c1441490nVQ.LJIILL(z, false);
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        Observable<C941030aUE<C2397981InJ>> observableFetchAudioChatSwitch;
        Observable<C941030aUE<C2397981InJ>> observableSubscribeOn;
        Observable<C941030aUE<C2397981InJ>> observableObserveOn;
        super.onCreate();
        ALambdaS861S0100000_30 aLambdaS861S0100000_30 = new ALambdaS861S0100000_30(this, 312);
        this.k = new ALambdaS888S0100000_4(aLambdaS861S0100000_30, (Function0<Unit>) 27);
        this.l = new ALambdaS861S0100000_30(aLambdaS861S0100000_30, (Function0<Unit>) 310);
        IPreviewWidget.DefaultImpls.LJ(this, new ALambdaS861S0100000_30(this, 311));
        C1713006gX.LIZLLL().getClass();
        RoomRetrofitApi roomRetrofitApi = (RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class);
        if (roomRetrofitApi != null && (observableFetchAudioChatSwitch = roomRetrofitApi.fetchAudioChatSwitch(0L)) != null && (observableSubscribeOn = observableFetchAudioChatSwitch.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            observableObserveOn.subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS413S0000000_53.get$arr$(0), 202), new AConsumerS117S0100000_30((Function1) AFLambdaS355S0000000_3.get$arr$(22), 202));
        }
        LiveAccessibilityHelper.LIZ(this.contentView, C1621630sBy.LJJIII(R.string.__res_0x7f11af1b));
        IPreviewWidget.DefaultImpls.LIZ(this, DataContextExtensionKt.LIZ(Jg().ol1(), new ALambdaS914S0100000_30(this, 453)));
        Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(C1443270nYI.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 456), 202));
        if (disposableSubscribe != null) {
            IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
        }
        Disposable disposableSubscribe2 = RxBus.LIZJ().LIZIZ(C1430690nE0.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 456), 202));
        if (disposableSubscribe2 != null) {
            IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe2);
        }
    }

    public final void onEvent(C1443270nYI c1443270nYI) {
        if (zh() || !StringUtils.equal(c1443270nYI.LIZ, "SETTING")) {
            return;
        }
        View view = (View) this.p.getValue();
        if (view != null) {
            view.setVisibility(0);
        }
        C1441490nVQ c1441490nVQ = this.h;
        if (c1441490nVQ != null) {
            c1441490nVQ.LJIILL(false, false);
        }
    }

    public final void onEvent(C1430690nE0 c1430690nE0) {
        long jLongValue;
        Long l;
        LiveMode value = Jg().gl1().getValue();
        Lazy lazy = this.s;
        KProperty<Object>[] kPropertyArr = w;
        CategoryNode value2 = ((StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(lazy, this, kPropertyArr[0])).kl1().getValue();
        if (value2 != null && (l = value2.categoryId) != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        if (c1430690nE0.LIZ == 4) {
            ((IMiddlewareBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).openRoomIntroDialog(C1295704vQ.LIZIZ(this.context), null, value, Long.valueOf(jLongValue), ((StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.s, this, kPropertyArr[0])).Hl1().getValue(), new ALambdaS914S0100000_30(this, 454), new ALambdaS914S0100000_30(this, 455));
        }
    }
}
