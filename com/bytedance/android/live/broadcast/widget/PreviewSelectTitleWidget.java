package com.bytedance.android.live.broadcast.widget;

import X.C07NN;
import X.C1303204wd;
import X.C1420910myE;
import X.C1441520nVT;
import X.C1442510nX4;
import X.C1444670naY;
import X.C1621630sBy;
import X.C261070A4w;
import X.C303170Bnk;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1442760nXT;
import X.InterfaceC1485280oe3;
import Y.AConsumerS117S0100000_30;
import Y.AObjectS167S0100000_30;
import android.content.res.Resources;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.BroadcastSecurityApi;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.StartLiveEventViewModel;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.widget.PreviewSelectTitleWidget;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.widget.TextCorrectionEditText;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public class PreviewSelectTitleWidget extends AbsRecyclablePreviewWidget {
    public static final /* synthetic */ KProperty<Object>[] u;
    public int r;
    public final Lazy o = IPreviewWidget.DefaultImpls.LIZIZ(this, C1420910myE.class);
    public final Lazy p = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveViewModel.class);
    public final Lazy q = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveEventViewModel.class);
    public final int s = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070d07);

    /* renamed from: t, reason: collision with root package name */
    public String f5694t = "";

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "PreviewSelectTitleWidget";
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public int getLayoutId() {
        return R.layout.__res_0x7f0d38aa;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a243";
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    public final C1420910myE uh() {
        return (C1420910myE) IPreviewWidget.DefaultImpls.LIZLLL(this.o, this, u[0]);
    }

    public final StartLiveViewModel vh() {
        return (StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.p, this, u[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreviewSelectTitleWidget.class, "previewSelectTitleContext", "getPreviewSelectTitleContext()Lcom/bytedance/android/live/broadcast/viewmodel/PreviewSelectTitleContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PreviewSelectTitleWidget.class, "startLiveViewModel", "getStartLiveViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveViewModel;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(PreviewSelectTitleWidget.class, "eventViewModel", "getEventViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveEventViewModel;", 0);
        Reflection.property1(propertyReference1Impl3);
        u = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public final void Dh() {
        C261070A4w c261070A4w;
        RoomCreateInfo value = Ig().kl1().getValue();
        if (value != null && (c261070A4w = value.V) != null && c261070A4w.a && c261070A4w.c.length() > 0) {
            ToastUtil.centerToast(c261070A4w.c);
        }
    }

    public String wh() throws Resources.NotFoundException {
        LiveMode value;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1 = vh().vl1();
        if (interfaceC1162204ZtVl1 != null) {
            value = interfaceC1162204ZtVl1.getValue();
        } else {
            value = null;
        }
        if (value == LiveMode.MEDIA) {
            String string = this.context.getResources().getString(R.string.__res_0x7f1196e4);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        String string2 = this.context.getResources().getString(R.string.__res_0x7f1196e3);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    public final void Ah() throws Resources.NotFoundException {
        LiveMode value;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1 = vh().vl1();
        IUser currentUser = null;
        if (interfaceC1162204ZtVl1 != null) {
            value = interfaceC1162204ZtVl1.getValue();
        } else {
            value = null;
        }
        if (value == LiveMode.MEDIA) {
            return;
        }
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUser = interfaceC1485280oe3User.getCurrentUser();
        }
        if (currentUser instanceof User) {
            String nickName = ((User) currentUser).getNickName();
            if (nickName == null) {
                nickName = "";
            }
            if (this.f5694t.length() == 0 && !TextUtils.isEmpty(nickName)) {
                if (nickName.length() >= 8) {
                    StringBuilder sb = StringBuilderCache.get();
                    String strSubstring = nickName.substring(0, 8);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    sb.append(strSubstring);
                    sb.append(this.context.getResources().getString(R.string.__res_0x7f1193e3));
                    nickName = StringBuilderCache.release(sb);
                }
                String string = this.context.getResources().getString(R.string.__res_0x7f11ab5d, nickName);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._1b9_res_0x7f0ab219)).setHint("");
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._1b9_res_0x7f0ab219)).setText(string);
                Editable text = ((AppCompatEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._1b9_res_0x7f0ab219)).getText();
                if (text != null) {
                    ((EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._1b9_res_0x7f0ab219)).setSelection(text.length());
                }
                vh().cm1().setValue(string);
                this.f5694t = string;
                uh().al1().setValue(0);
            }
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget
    public final void Jg(LiveMode liveMode) {
        zh(liveMode);
    }

    public final void Ch(int i) {
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._1b9_res_0x7f0ab219)).setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
    }

    public void Bh(View it) {
        C261070A4w c261070A4w;
        Intrinsics.checkNotNullParameter(it, "it");
        RoomCreateInfo value = Ig().kl1().getValue();
        if (value == null || ((c261070A4w = value.V) != null && c261070A4w.a)) {
            Dh();
            return;
        }
        EditText editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(it, R.id._1b9_res_0x7f0ab219);
        if (editText != null) {
            editText.requestFocus();
            C1303204wd.LIZIZ(editText.getContext(), editText);
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onLoad(Object[] objArr) {
        long jLongValue;
        StartLiveViewModel startLiveViewModelVh;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtAl1;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtAl12;
        super.onLoad(objArr);
        long jCurrentTimeMillis = System.currentTimeMillis();
        StartLiveViewModel startLiveViewModelVh2 = vh();
        if (startLiveViewModelVh2 != null && (interfaceC1162204ZtAl12 = startLiveViewModelVh2.Al1()) != null) {
            jLongValue = interfaceC1162204ZtAl12.getValue().longValue();
        } else {
            jLongValue = 0;
        }
        if (jCurrentTimeMillis > jLongValue && (startLiveViewModelVh = vh()) != null && (interfaceC1162204ZtAl1 = startLiveViewModelVh.Al1()) != null) {
            interfaceC1162204ZtAl1.setValue(Long.valueOf(System.currentTimeMillis()));
        }
    }

    public void xh(RoomCreateInfo roomCreateInfo) {
        C261070A4w c261070A4w;
        View view = this.contentView;
        if (view != null) {
            if (roomCreateInfo == null || ((c261070A4w = roomCreateInfo.V) != null && c261070A4w.a)) {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1b9_res_0x7f0ab219)).setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061d0a));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.caq);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(0.2f);
                }
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1b9_res_0x7f0ab219)).setEnabled(false);
                return;
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1b9_res_0x7f0ab219)).setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061d0b));
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.caq);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setAlpha(1.0f);
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1b9_res_0x7f0ab219)).setEnabled(true);
        }
    }

    public void zh(LiveMode liveMode) {
        int iIntValue = vh().Fl1().getValue().intValue();
        if (C1441520nVT.LIZJ().booleanValue()) {
            if (iIntValue != 0 && C1441520nVT.LIZ(liveMode)) {
                ViewGroup viewGroup = this.containerView;
                if (viewGroup != null) {
                    UtilityKotlinExtentionsKt.LJIJJ(viewGroup);
                    return;
                }
                return;
            }
            ViewGroup viewGroup2 = this.containerView;
            if (viewGroup2 == null) {
                return;
            }
            UtilityKotlinExtentionsKt.LJIL(viewGroup2);
            return;
        }
        if (iIntValue != 0 && C07NN.LIZLLL(this.dataCenter).LIZJ().LJFF(liveMode)) {
            ViewGroup viewGroup3 = this.containerView;
            if (viewGroup3 == null) {
                return;
            }
            UtilityKotlinExtentionsKt.LJIJJ(viewGroup3);
            return;
        }
        ViewGroup viewGroup4 = this.containerView;
        if (viewGroup4 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIL(viewGroup4);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onInit(Object[] objArr) throws Resources.NotFoundException {
        LiveMode value;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtGl1;
        Observable<LiveMode> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1;
        super.onInit(objArr);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._1b9_res_0x7f0ab219)).setMinWidth(UtilityKotlinExtentionsKt.LJIIJ(1));
        int i = this.r;
        if (i != 0) {
            Ch(i);
        } else {
            Ch(this.s);
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._1b9_res_0x7f0ab219)).setHint(wh());
        this.h = new ALambdaS914S0100000_30(this, 447);
        if (Ig().tl1().getValue().booleanValue()) {
            Ah();
        }
        IPreviewWidget.DefaultImpls.LIZ(this, Ig().bl1(new ALambdaS914S0100000_30(this, 448)));
        if (C1441520nVT.LJIIIIZZ(Ig().tl1().getValue().booleanValue(), Ig().sl1().getValue().booleanValue())) {
            IPreviewWidget.DefaultImpls.LIZ(this, Ig().al1(new ALambdaS914S0100000_30(this, 449)));
        }
        C1420910myE c1420910myEUh = uh();
        C951570alE c951570alE = c1420910myEUh.e;
        KProperty<?>[] kPropertyArr = C1420910myE.g;
        Disposable disposableSubscribe2 = ((InterfaceC1162204Zt) c951570alE.LIZ(c1420910myEUh, kPropertyArr[0])).onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 450), 201));
        if (disposableSubscribe2 != null) {
            IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe2);
        }
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl12 = vh().vl1();
        LiveMode value2 = null;
        if (interfaceC1162204ZtVl12 != null) {
            value = interfaceC1162204ZtVl12.getValue();
        } else {
            value = null;
        }
        if (value == LiveMode.MEDIA) {
            C1420910myE c1420910myEUh2 = uh();
            ((InterfaceC1162304Zu) c1420910myEUh2.e.LIZ(c1420910myEUh2, kPropertyArr[0])).setValue(30);
        }
        DataContextExtensionKt.LIZ(vh().Fl1(), new ALambdaS890S0100000_6(this, 51));
        ((LiveData) ((StartLiveEventViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.q, this, u[2])).k.getValue()).observe(this, new AObjectS167S0100000_30(this, 29));
        if (!Ig().tl1().getValue().booleanValue()) {
            Ah();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._1b9_res_0x7f0ab219).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0nXV
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                if (z) {
                    View view2 = this.a.contentView;
                    if (view2 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.caq);
                    }
                    ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    if (imageView != null) {
                        imageView.setVisibility(8);
                        return;
                    }
                    return;
                }
                View view3 = this.a.contentView;
                if (view3 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.caq);
                }
                ImageView imageView2 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                if (imageView2 == null) {
                    return;
                }
                imageView2.setVisibility(0);
            }
        });
        if (C1442510nX4.LIZ.getValue().booleanValue()) {
            TextCorrectionEditText textCorrectionEditText = (TextCorrectionEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._1b9_res_0x7f0ab219);
            StartLiveViewModel startLiveViewModelVh = vh();
            if (startLiveViewModelVh != null && (interfaceC1162204ZtVl1 = startLiveViewModelVh.vl1()) != null) {
                value2 = interfaceC1162204ZtVl1.getValue();
            }
            textCorrectionEditText.setLiveType(C1444670naY.LIZJ(value2));
            PreviewWidgetContext.H.getClass();
            PreviewWidgetContext previewWidgetContextLIZ = C303170Bnk.LIZ();
            if (previewWidgetContextLIZ != null && (interfaceC1162204ZtGl1 = previewWidgetContextLIZ.gl1()) != null && (observableOnValueChanged = interfaceC1162204ZtGl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 451), 201))) != null) {
                IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
            }
            ((TextCorrectionEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._1b9_res_0x7f0ab219)).setCurrentUserId(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
            ((TextCorrectionEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._1b9_res_0x7f0ab219)).setListener(new InterfaceC1442760nXT() { // from class: X.0nWz
                @Override // X.InterfaceC1442760nXT
                public final void ignoreCorrection(String errorWord) {
                    Intrinsics.checkNotNullParameter(errorWord, "errorWord");
                    this.LIZ.getClass();
                    if (errorWord.length() != 0) {
                        ((BroadcastSecurityApi) LiveClient.get().getService(BroadcastSecurityApi.class)).ignoreCorrection(errorWord).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(87), 201), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(45), 201), new Action() { // from class: X.0nX8
                            @Override // io.reactivex.functions.Action
                            public final void run() {
                            }
                        });
                    }
                }
            });
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._1b9_res_0x7f0ab219)).addTextChangedListener(new TextWatcher() { // from class: X.0nX0
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    if (((TextCorrectionEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.contentView, R.id._1b9_res_0x7f0ab219)).getAutomaticChanged()) {
                        ((TextCorrectionEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.contentView, R.id._1b9_res_0x7f0ab219)).setAutomaticChanged(false);
                        return;
                    }
                    PreviewSelectTitleWidget previewSelectTitleWidget = this.a;
                    TextCorrectionEditText textCorrectionEditText2 = (TextCorrectionEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(previewSelectTitleWidget.contentView, R.id._1b9_res_0x7f0ab219);
                    previewSelectTitleWidget.getClass();
                    Editable text = textCorrectionEditText2.getText();
                    if (text != null && text.length() != 0) {
                        ((BroadcastSecurityApi) LiveClient.get().getService(BroadcastSecurityApi.class)).textCorrection(String.valueOf(textCorrectionEditText2.getText())).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(textCorrectionEditText2, 452), 201), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(46), 201), new Action() { // from class: X.0nX9
                            @Override // io.reactivex.functions.Action
                            public final void run() {
                            }
                        });
                    }
                }
            });
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._1b9_res_0x7f0ab219)).addTextChangedListener(new TextWatcher() { // from class: X.0nXU
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                if (TextUtils.isEmpty(String.valueOf(editable))) {
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.contentView, R.id._1b9_res_0x7f0ab219)).setHint(this.a.wh());
                    this.a.uh().al1().setValue(2);
                } else {
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.contentView, R.id._1b9_res_0x7f0ab219)).setHint("");
                    if (!Intrinsics.areEqual(this.a.f5694t, String.valueOf(editable))) {
                        this.a.uh().al1().setValue(1);
                    }
                }
                this.a.vh().cm1().setValue(String.valueOf(editable));
            }
        });
    }
}
