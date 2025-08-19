package com.bytedance.android.livesdk.chatroom.viewmodule;

import X.AbstractC1480480oWJ;
import X.AbstractC1480540oWP;
import X.C06H6;
import X.C1480490oWK;
import X.C1480580oWT;
import X.C1611140rv3;
import X.C1633706Lc;
import X.C2359291HGy;
import X.C262390A9y;
import X.InterfaceC1480520oWN;
import X.InterfaceC290460BJx;
import Y.AConsumerS117S0100000_30;
import Y.AObjectS167S0100000_30;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService;
import com.bytedance.android.live.room.api.experience.service.ILiveExpOptService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.livesticker.utils.LiveStickerTtfUtil;
import com.bytedance.android.livesdk.chatroom.viewmodule.AudienceStickerWrapperWidget;
import com.bytedance.android.livesdk.chatroom.widget.DecorationView;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.DecorationDetail;
import com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration;
import com.bytedance.android.livesdkapi.depend.model.live.RoomOthersData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS99S0110000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AudienceStickerWrapperWidget extends AbstractC1480540oWP implements InterfaceC1480520oWN, InterfaceC290460BJx {
    public boolean k;
    public C1480580oWT l;

    /* renamed from: m, reason: collision with root package name */
    public final int f6374m;
    public final CompositeDisposable n;
    public long o;
    public String p;
    public long q;
    public String r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f6375t;
    public long u;
    public long v;
    public boolean w;
    public boolean x;
    public Disposable y;
    public Disposable z;

    @Override // X.AbstractC1480540oWP, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4387;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a109";
    }

    @Override // X.AbstractC1480540oWP, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1480540oWP, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        this.n.dispose();
    }

    public AudienceStickerWrapperWidget() {
        Integer value = new SSettingKey<Integer>() { // from class: X.04To
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.f6374m = value.intValue();
        this.n = new CompositeDisposable();
        this.s = true;
        this.w = true;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        if (Intrinsics.areEqual(Build.BRAND, "HUAWEI")) {
            if (this.k) {
                this.k = false;
            }
            this.l = null;
            View view = this.contentView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) view);
        }
    }

    public final void Ah() {
        Iterator it = ((ArrayList) this.e).iterator();
        while (it.hasNext()) {
            DecorationView decorationView = (DecorationView) it.next();
            if (decorationView.getRoomDecoration().isTextSticker()) {
                this.o = 0L;
                this.p = null;
                this.q = decorationView.getRoomDecoration().getId();
                this.r = decorationView.getRoomDecoration().getContent();
                UtilityKotlinExtentionsKt.LJIL(decorationView);
                this.s = true;
                decorationView.LJIIIIZZ();
            } else {
                this.u = 0L;
                this.v = decorationView.getRoomDecoration().getId();
                UtilityKotlinExtentionsKt.LJIL(decorationView);
                this.w = true;
                decorationView.LJIIIIZZ();
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        RoomOthersData roomOthersData;
        DecorationDetail decoDetail;
        super.onResume();
        if (Intrinsics.areEqual(Build.BRAND, "HUAWEI") && !this.k && (roomOthersData = this.i.others) != null && (decoDetail = roomOthersData.getDecoDetail()) != null) {
            DecorationDetail decorationDetail = new DecorationDetail();
            RoomDecoration textDecoration = decoDetail.getTextDecoration();
            if (textDecoration != null) {
                decorationDetail.setTextDecoration(new RoomDecoration(textDecoration));
            }
            RoomDecoration imageDecoration = decoDetail.getImageDecoration();
            if (imageDecoration != null) {
                decorationDetail.setImageDecoration(new RoomDecoration(imageDecoration));
            }
            p51(decorationDetail);
        }
    }

    @Override // X.AbstractC1480540oWP, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        Disposable disposableRegisterExpBizListener;
        DecorationDetail decoDetail;
        String content;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        this.g = new C1480490oWK();
        Kg().attachView(this);
        RoomOthersData roomOthersData = this.i.others;
        if (roomOthersData != null && (decoDetail = roomOthersData.getDecoDetail()) != null) {
            DecorationDetail decorationDetail = new DecorationDetail();
            RoomDecoration textDecoration = decoDetail.getTextDecoration();
            if (textDecoration != null) {
                decorationDetail.setTextDecoration(new RoomDecoration(textDecoration));
                AbstractC1480480oWJ abstractC1480480oWJKg = Kg();
                Intrinsics.checkNotNull(abstractC1480480oWJKg, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.presenter.AudienceStickerPresenter");
                RoomDecoration textDecoration2 = decorationDetail.getTextDecoration();
                if (textDecoration2 == null || (content = textDecoration2.getContent()) == null) {
                    content = "";
                }
                abstractC1480480oWJKg.LJJJJZ(content);
            }
            RoomDecoration imageDecoration = decoDetail.getImageDecoration();
            if (imageDecoration != null) {
                decorationDetail.setImageDecoration(new RoomDecoration(imageDecoration));
            }
            p51(decorationDetail);
            this.k = true;
        }
        LiveStickerTtfUtil.LIZJ.observe(this, new AObjectS167S0100000_30(this, 85), true);
        ILiveExpMiddlewareService iLiveExpMiddlewareService = (ILiveExpMiddlewareService) ServiceManager.getService(ILiveExpOptService.class);
        if (iLiveExpMiddlewareService != null && (disposableRegisterExpBizListener = iLiveExpMiddlewareService.registerExpBizListener(C1611140rv3.LJ, new C06H6() { // from class: X.063R
            @Override // X.C06H6, X.InterfaceC1620800sAd
            public final boolean LIZJ() {
                final AudienceStickerWrapperWidget audienceStickerWrapperWidget = this.LIZ;
                Function0<Void> function0 = audienceStickerWrapperWidget.b;
                if (function0 != null) {
                    function0.invoke();
                } else {
                    MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.063Q
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            InterfaceC1554905w8 interfaceC1554905w8LIZ;
                            ElementType elementType = audienceStickerWrapperWidget.getElementType();
                            if (elementType != null && (interfaceC1554905w8LIZ = C063P.LIZ(audienceStickerWrapperWidget.getComponentContext())) != null) {
                                interfaceC1554905w8LIZ.rE(elementType);
                            }
                        }
                    });
                }
                return super.LIZJ();
            }
        })) != null) {
            this.n.add(disposableRegisterExpBizListener);
        }
    }

    @Override // X.InterfaceC290460BJx
    public final boolean Q0(boolean z) {
        if (z) {
            return this.f6375t;
        }
        return this.x;
    }

    @Override // X.InterfaceC290460BJx
    public final boolean j1(boolean z) {
        if (z) {
            return this.s;
        }
        return this.w;
    }

    @Override // X.AbstractC1480540oWP
    public final int Lg(int i) {
        int i2 = this.c[1];
        if (i2 != 0) {
            return i2;
        }
        return i;
    }

    @Override // X.InterfaceC290460BJx
    public final void T7(boolean z) {
        if (z) {
            zh(true);
        } else {
            xh(true);
        }
    }

    @Override // X.InterfaceC290460BJx
    public final void y1(boolean z) {
        if (z) {
            this.s = false;
        } else {
            this.w = false;
        }
    }

    public final void xh(boolean z) {
        this.x = z;
        if (z) {
            Disposable disposable = this.z;
            if (disposable != null) {
                this.n.remove(disposable);
            }
            Disposable disposableWh = wh(false);
            this.z = disposableWh;
            if (disposableWh != null) {
                RxUtilKt.LIZIZ(disposableWh, this.n);
            }
        }
    }

    public final void zh(boolean z) {
        this.f6375t = z;
        if (z) {
            Disposable disposable = this.y;
            if (disposable != null) {
                this.n.remove(disposable);
            }
            Disposable disposableWh = wh(true);
            this.y = disposableWh;
            if (disposableWh != null) {
                RxUtilKt.LIZIZ(disposableWh, this.n);
            }
        }
    }

    public final Disposable wh(boolean z) {
        Disposable disposableSubscribe = Single.timer(this.f6374m, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS99S0110000_30(z, this, 16), 474), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(105), 474));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    @Override // X.InterfaceC1480520oWN
    public final void T61(DecorationDetail decorationDetail) {
        if (!isViewValid()) {
            return;
        }
        this.o = this.q;
        this.p = this.r;
        this.q = 0L;
        RoomDecoration textDecoration = null;
        this.r = null;
        this.u = this.v;
        this.v = 0L;
        Iterator it = ((ArrayList) this.e).iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            View view2 = this.contentView;
            Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) view2, view);
        }
        ((ArrayList) this.e).clear();
        if (decorationDetail != null) {
            textDecoration = decorationDetail.getTextDecoration();
        }
        if (textDecoration == null) {
            AbstractC1480480oWJ abstractC1480480oWJKg = Kg();
            Intrinsics.checkNotNull(abstractC1480480oWJKg, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.presenter.AudienceStickerPresenter");
            abstractC1480480oWJKg.LJJJJZ("");
        }
        if (decorationDetail != null) {
            RoomDecoration textDecoration2 = decorationDetail.getTextDecoration();
            if (textDecoration2 != null) {
                Ig(new RoomDecoration(textDecoration2));
                AbstractC1480480oWJ abstractC1480480oWJKg2 = Kg();
                Intrinsics.checkNotNull(abstractC1480480oWJKg2, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.presenter.AudienceStickerPresenter");
                abstractC1480480oWJKg2.LJJJJZ(textDecoration2.getContent());
            }
            RoomDecoration imageDecoration = decorationDetail.getImageDecoration();
            if (imageDecoration != null) {
                Ig(new RoomDecoration(imageDecoration));
            }
            RoomOthersData roomOthersData = this.i.others;
            if (roomOthersData != null) {
                roomOthersData.setDecoDetail(decorationDetail);
            }
        }
    }

    @Override // X.AbstractC1480540oWP
    public final void Jg(RoomDecoration roomDecoration, boolean z) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(roomDecoration, "roomDecoration");
        if (roomDecoration.getImage() == null && roomDecoration.getNinePatchImage() == null) {
            return;
        }
        if (roomDecoration.isTextSticker() && roomDecoration.isCustomFont()) {
            C262390A9y textFontConfig = roomDecoration.getTextFontConfig();
            if (textFontConfig != null) {
                lValueOf = Long.valueOf(textFontConfig.b);
            } else {
                lValueOf = null;
            }
            if (!LiveStickerTtfUtil.LIZ(lValueOf)) {
                this.l = new C1480580oWT(roomDecoration, z);
                LiveStickerTtfUtil.LIZIZ(roomDecoration.getTextFontConfig());
                return;
            }
        }
        if (roomDecoration.isTextSticker()) {
            this.q = roomDecoration.getId();
            String content = roomDecoration.getContent();
            this.r = content;
            if (this.q != this.o || !Intrinsics.areEqual(content, this.p)) {
                this.s = true;
                zh(true);
            }
        } else {
            long id = roomDecoration.getId();
            this.v = id;
            if (id != this.u) {
                this.w = true;
                xh(true);
            }
        }
        ViewGroup viewGroup = this.containerView;
        Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type android.view.ViewGroup");
        DecorationView decorationView = new DecorationView(viewGroup, roomDecoration, false, false, this.c, null, this);
        if (roomDecoration.getType() == 1) {
            String content2 = roomDecoration.getContent();
            if (content2 == null) {
                content2 = "";
            }
            decorationView.setText(content2);
        }
        ((ArrayList) this.e).add(decorationView);
        View view = this.contentView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) view).addView(decorationView);
        HashMap map = new HashMap();
        map.put("sticker_id", String.valueOf(roomDecoration.getId()));
        C2359291HGy.LIZLLL().sendLog("audience_sticker_show", map, new Object[0]);
    }
}
