package X;

import Y.ACListenerS40S0300000_43;
import Y.AConsumerS130S0100000_43;
import Y.AConsumerS288S0200000_43;
import Y.AFunctionS475S0100000_43;
import Y.AObjectS24S0000000_15;
import Y.AObjectS332S0100000_43;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.behavior.IvPkId;
import com.bytedance.android.live.revlink.impl.behavior.PkPanelType;
import com.bytedance.android.live.revlink.impl.behavior.ToolbarPkIdleHolder;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.live.revlink.impl.pk.service.RingDrawable;
import com.bytedance.android.live.revlink.impl.pk.utils.AutoMatchSource;
import com.bytedance.android.livesdk.link.model.ILinkIconConfig;
import com.bytedance.android.livesdk.link.model.ILinkMicBattlePrecisionMatchMessage;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.revenue.toolbar.BubbleOpenLocalPanel;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.17A0, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17A0 extends AbstractC1934707bC implements InterfaceC20983416xB, C17A9 {
    public final InterfaceC20864716e2 b;
    public final LifecycleOwner c;
    public final int d;
    public int e;
    public Context f;
    public boolean g;
    public IRoom h;
    public final InterfaceC1641580si9 i;
    public final CompositeDisposable j;
    public C1438100nPx k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public LottieAnimationView f4411m;
    public LottieAnimationView n;
    public LottieAnimationView o;
    public HSImageView p;
    public HSImageView q;
    public TextView r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public Disposable f4412t;
    public Disposable u;
    public ObjectAnimator v;
    public boolean w;
    public int x;
    public boolean y;
    public final ToolbarPkIdleHolder z;

    @Override // X.InterfaceC20983416xB
    public final void LIZJ() {
        C1438100nPx c1438100nPx = this.k;
        if (c1438100nPx != null) {
            Intrinsics.checkNotNull(c1438100nPx);
            c1438100nPx.LIZLLL();
            this.k = null;
        }
    }

    @Override // X.InterfaceC20983416xB
    public final void E3() {
        HSImageView hSImageView = this.q;
        Intrinsics.checkNotNull(hSImageView);
        if (hSImageView.getVisibility() == 0) {
            HSImageView hSImageView2 = this.q;
            Intrinsics.checkNotNull(hSImageView2);
            hSImageView2.setVisibility(8);
        }
    }

    @Override // X.InterfaceC20983416xB
    public final boolean F3() {
        C1438100nPx c1438100nPx = this.k;
        if (c1438100nPx != null) {
            Intrinsics.checkNotNull(c1438100nPx);
            if (c1438100nPx.LJII()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C17A9
    public final void LJFF() {
        LottieAnimationView lottieAnimationView = this.f4411m;
        if (lottieAnimationView != null) {
            Intrinsics.checkNotNull(lottieAnimationView);
            lottieAnimationView.setVisibility(8);
            LottieAnimationView lottieAnimationView2 = this.f4411m;
            Intrinsics.checkNotNull(lottieAnimationView2);
            lottieAnimationView2.setImageResource(0);
        }
    }

    @Override // X.C17A9
    public final void LJIIIZ() {
        LottieAnimationView lottieAnimationView = this.f4411m;
        if (lottieAnimationView != null) {
            Intrinsics.checkNotNull(lottieAnimationView);
            lottieAnimationView.clearAnimation();
            LottieAnimationView lottieAnimationView2 = this.f4411m;
            Intrinsics.checkNotNull(lottieAnimationView2);
            lottieAnimationView2.setVisibility(4);
        }
    }

    public final void LJIJJ() {
        C3();
        LottieAnimationView lottieAnimationView = this.f4411m;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(C14OD.LIZ);
        sb.append("/obj/live-android/anchor_online.webp");
        ImageUtil.LIZJ(lottieAnimationView, StringBuilderCache.release(sb));
    }

    public final void reset() {
        if (this.l == null) {
            return;
        }
        LottieAnimationView lottieAnimationView = this.f4411m;
        if (lottieAnimationView != null) {
            Intrinsics.checkNotNull(lottieAnimationView);
            lottieAnimationView.clearAnimation();
        }
        LottieAnimationView lottieAnimationView2 = this.f4411m;
        Intrinsics.checkNotNull(lottieAnimationView2);
        lottieAnimationView2.setVisibility(0);
        LJJIFFI();
        HSImageView hSImageView = this.p;
        Intrinsics.checkNotNull(hSImageView);
        hSImageView.setController(null);
        HSImageView hSImageView2 = this.p;
        Intrinsics.checkNotNull(hSImageView2);
        hSImageView2.setVisibility(8);
        HSImageView hSImageView3 = this.p;
        Intrinsics.checkNotNull(hSImageView3);
        hSImageView3.setRotation(0.0f);
    }

    @Override // X.InterfaceC20983416xB
    public final void C3() {
        NextLiveData<String> nextLiveDataCt0;
        NextLiveData<Integer> nextLiveDataMV;
        ToolbarPkIdleHolder toolbarPkIdleHolder = this.z;
        if (toolbarPkIdleHolder.LIZLLL) {
            C17A3 c17a3 = toolbarPkIdleHolder.LIZIZ;
            IvPkId ivPkId = IvPkId.MAIN;
            c17a3.getClass();
            Intrinsics.checkNotNullParameter(ivPkId, "ivPkId");
            if (ivPkId == IvPkId.BAK) {
                C17A2 c17a2LIZ = c17a3.LIZ();
                if (c17a2LIZ != null) {
                    c17a2LIZ.LJIIIZ();
                }
            } else {
                c17a3.LIZ.LJIIIZ();
            }
            C17A8 c17a8LIZLLL = toolbarPkIdleHolder.LIZ.LIZLLL();
            Disposable disposableLIZLLL = toolbarPkIdleHolder.LIZIZ.LIZLLL(c17a8LIZLLL.LIZIZ, ivPkId, false);
            if (disposableLIZLLL != null) {
                toolbarPkIdleHolder.LJ.add(disposableLIZLLL);
            }
            InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
            if (interfaceC20896516jALIZ != null && (nextLiveDataMV = interfaceC20896516jALIZ.MV()) != null) {
                nextLiveDataMV.setValue(0);
            }
            InterfaceC20996416zH interfaceC20996416zHLIZ = C210139175a.LIZ();
            C17A1 c17a1 = toolbarPkIdleHolder.LIZ;
            PkPanelType pkPanelType = c17a8LIZLLL.LIZ;
            c17a1.getClass();
            interfaceC20996416zHLIZ.LJIIIIZZ(C17A1.LJ(pkPanelType));
            InterfaceC20896516jA interfaceC20896516jALIZ2 = C20868716eg.LIZ();
            if (interfaceC20896516jALIZ2 != null && (nextLiveDataCt0 = interfaceC20896516jALIZ2.Ct0()) != null) {
                C17A1 c17a12 = toolbarPkIdleHolder.LIZ;
                PkPanelType pkPanelType2 = c17a8LIZLLL.LIZ;
                c17a12.getClass();
                nextLiveDataCt0.setValue(C17A1.LJFF(pkPanelType2));
            }
            toolbarPkIdleHolder.LIZLLL = false;
        }
    }

    @Override // X.InterfaceC20983416xB
    public final void x3() {
        if (this.p == null) {
            return;
        }
        Disposable disposable = this.f4412t;
        if (disposable != null) {
            Intrinsics.checkNotNull(disposable);
            if (!disposable.isDisposed()) {
                Disposable disposable2 = this.f4412t;
                Intrinsics.checkNotNull(disposable2);
                disposable2.dispose();
                this.f4412t = null;
            }
        }
        ObjectAnimator objectAnimator = this.v;
        if (objectAnimator != null) {
            Intrinsics.checkNotNull(objectAnimator);
            objectAnimator.cancel();
            this.v = null;
        }
        HSImageView hSImageView = this.p;
        Intrinsics.checkNotNull(hSImageView);
        hSImageView.setRotation(0.0f);
        HSImageView hSImageView2 = this.q;
        Intrinsics.checkNotNull(hSImageView2);
        hSImageView2.setVisibility(8);
        HSImageView hSImageView3 = this.q;
        Intrinsics.checkNotNull(hSImageView3);
        hSImageView3.clearAnimation();
        HSImageView hSImageView4 = this.p;
        Intrinsics.checkNotNull(hSImageView4);
        hSImageView4.setVisibility(8);
        HSImageView hSImageView5 = this.p;
        Intrinsics.checkNotNull(hSImageView5);
        hSImageView5.clearAnimation();
        TextView textView = this.r;
        Intrinsics.checkNotNull(textView);
        textView.setVisibility(8);
        LJJIFFI();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0172  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIFFI() {
        /*
            Method dump skipped, instructions count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C17A0.LJJIFFI():void");
    }

    public final void LJIL(int i) {
        C3();
        LJIILIIL(i);
    }

    @Override // X.InterfaceC20983416xB
    public final void D3(IImageModel iImageModel) {
        C3();
        ImageUtil.LJIIL(this.f4411m, iImageModel);
    }

    @Override // X.C17A9
    public final void LJIIIIZZ(float f) {
        LottieAnimationView lottieAnimationView = this.f4411m;
        Intrinsics.checkNotNull(lottieAnimationView);
        lottieAnimationView.setAlpha(f);
    }

    public final void LJIJI(float f) {
        View view = this.l;
        if (view != null) {
            Intrinsics.checkNotNull(view);
            view.setAlpha(f);
        }
    }

    @Override // X.C17A9
    public final void LJIILIIL(int i) {
        LottieAnimationView lottieAnimationView = this.f4411m;
        if (lottieAnimationView != null) {
            Intrinsics.checkNotNull(lottieAnimationView);
            lottieAnimationView.setVisibility(0);
            LottieAnimationView lottieAnimationView2 = this.f4411m;
            Intrinsics.checkNotNull(lottieAnimationView2);
            lottieAnimationView2.setImageResource(i);
        }
    }

    public final String LJIJ(IImageModel iImageModel) {
        if (iImageModel == null) {
            return null;
        }
        List<String> urls = iImageModel.getUrls();
        Intrinsics.checkNotNullExpressionValue(urls, "<get-urls>(...)");
        if (urls.isEmpty()) {
            return null;
        }
        return urls.get(0);
    }

    @Override // X.InterfaceC20983416xB
    public final void w3(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        HSImageView hSImageView = this.q;
        Intrinsics.checkNotNull(hSImageView);
        if (hSImageView.getVisibility() != 0) {
            HSImageView hSImageView2 = this.q;
            Intrinsics.checkNotNull(hSImageView2);
            hSImageView2.setVisibility(0);
            C05FN.LIZ(this.q, url);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0021  */
    @Override // X.InterfaceC20983416xB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A3(com.bytedance.android.live.revlink.impl.pk.service.ToolBarPic r3) {
        /*
            r2 = this;
            java.lang.String r0 = "pic"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            int[] r1 = X.C0ULM.LIZIZ
            int r0 = r3.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L21
            r0 = 2
            if (r1 == r0) goto L1d
            r0 = 3
            if (r1 != r0) goto L21
            r0 = 2131257916(0x7f086a3c, float:1.813266E38)
        L19:
            r2.LJIILIIL(r0)
            return
        L1d:
            r0 = 2131257917(0x7f086a3d, float:1.8132663E38)
            goto L19
        L21:
            r0 = 0
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C17A0.A3(com.bytedance.android.live.revlink.impl.pk.service.ToolBarPic):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0021  */
    @Override // X.InterfaceC20983416xB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void B3(com.bytedance.android.live.revlink.impl.pk.service.ToolBarPic r3) {
        /*
            r2 = this;
            java.lang.String r0 = "pic"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            int[] r1 = X.C0ULM.LIZIZ
            int r0 = r3.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L21
            r0 = 2
            if (r1 == r0) goto L1d
            r0 = 3
            if (r1 != r0) goto L21
            r0 = 2131257916(0x7f086a3c, float:1.813266E38)
        L19:
            r2.LJIL(r0)
            return
        L1d:
            r0 = 2131257917(0x7f086a3d, float:1.8132663E38)
            goto L19
        L21:
            r0 = 0
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C17A0.B3(com.bytedance.android.live.revlink.impl.pk.service.ToolBarPic):void");
    }

    @Override // X.C17A9
    public final void LJIIJ(IImageModel image) {
        Intrinsics.checkNotNullParameter(image, "image");
        if (this.f4411m != null) {
            String strLJIJ = LJIJ(image);
            if (!TextUtils.isEmpty(strLJIJ)) {
                LottieAnimationView lottieAnimationView = this.f4411m;
                Intrinsics.checkNotNull(lottieAnimationView);
                lottieAnimationView.setVisibility(0);
                ImageUtil.LJII(this.f4411m, strLJIJ);
            }
        }
    }

    @Override // X.InterfaceC20983416xB
    public final void setText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (text.length() <= 2) {
            TextView textView = this.r;
            Intrinsics.checkNotNull(textView);
            textView.setTextSize(1, 24.0f);
        } else {
            TextView textView2 = this.r;
            Intrinsics.checkNotNull(textView2);
            textView2.setTextSize(1, 18.0f);
        }
        TextView textView3 = this.r;
        Intrinsics.checkNotNull(textView3);
        textView3.setVisibility(0);
        TextView textView4 = this.r;
        Intrinsics.checkNotNull(textView4);
        textView4.setText(text);
    }

    @Override // X.InterfaceC20983416xB
    public final void onMultiAnchorStateChange(int i) {
        if (!this.g) {
            return;
        }
        this.x = i;
        if (i != 1) {
            if (i != 2) {
                LottieAnimationView lottieAnimationView = this.f4411m;
                Intrinsics.checkNotNull(lottieAnimationView);
                lottieAnimationView.clearAnimation();
                LJJIFFI();
                return;
            }
            C3();
            LottieAnimationView lottieAnimationView2 = this.f4411m;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://");
            sb.append(C14OD.LIZ);
            sb.append("/obj/live-android/anchor_online.webp");
            ImageUtil.LIZJ(lottieAnimationView2, StringBuilderCache.release(sb));
            return;
        }
        C3();
        LottieAnimationView lottieAnimationView3 = this.f4411m;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append(C14OD.LIZ);
        sb2.append("/obj/live-android/anchor_waiting.webp");
        ImageUtil.LIZJ(lottieAnimationView3, StringBuilderCache.release(sb2));
    }

    @Override // X.InterfaceC20983416xB
    public final void u3(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        LIZJ();
        View viewInflate = LayoutInflater.from(this.f).inflate(R.layout.__res_0x7f0d42c8, (ViewGroup) null);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2hz_res_0x7f0ab94a);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.m7h);
        textView.setText(text);
        C1438100nPx c1438100nPx = new C1438100nPx(this.f);
        c1438100nPx.d = viewInflate;
        c1438100nPx.e = 0;
        c1438100nPx.f6901m = 5L;
        c1438100nPx.l = true;
        c1438100nPx.LIZ();
        this.k = c1438100nPx;
        View view = this.l;
        Intrinsics.checkNotNull(view);
        c1438100nPx.LJIIIIZZ(view, 1, 0, C1621630sBy.LIZJ(this.d), C1621630sBy.LIZJ(-4.0f));
        View view2 = this.l;
        Intrinsics.checkNotNull(view2);
        float x = view2.getX();
        Intrinsics.checkNotNull(this.l);
        UIUtils.updateLayoutMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (int) ((x + (r0.getWidth() / 2)) - C1621630sBy.LIZJ(12.0f)), -3, -3, -3);
    }

    @Override // X.InterfaceC20983416xB
    public final void v3(RingDrawable type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (C0ULM.LIZ[type.ordinal()] == 1) {
            HSImageView hSImageView = this.p;
            Intrinsics.checkNotNull(hSImageView);
            hSImageView.setVisibility(0);
            HSImageView hSImageView2 = this.p;
            Intrinsics.checkNotNull(hSImageView2);
            hSImageView2.setImageResource(R.drawable.__res_0x7f086ad4);
            HSImageView hSImageView3 = this.p;
            Intrinsics.checkNotNull(hSImageView3);
            ObjectAnimator duration = ObjectAnimator.ofFloat(hSImageView3, "rotation", 0.0f, 360.0f).setDuration(1000L);
            this.v = duration;
            Intrinsics.checkNotNull(duration);
            duration.setRepeatMode(1);
            ObjectAnimator objectAnimator = this.v;
            Intrinsics.checkNotNull(objectAnimator);
            objectAnimator.setRepeatCount(-1);
            ObjectAnimator objectAnimator2 = this.v;
            Intrinsics.checkNotNull(objectAnimator2);
            objectAnimator2.setInterpolator(new PathInterpolator(0.53f, 0.15f, 0.48f, 0.81f));
            ObjectAnimator objectAnimator3 = this.v;
            Intrinsics.checkNotNull(objectAnimator3);
            objectAnimator3.start();
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // X.InterfaceC20983416xB
    public final void y3(ILinkMicBattlePrecisionMatchMessage precisionMatchMessage) {
        Intrinsics.checkNotNullParameter(precisionMatchMessage, "precisionMatchMessage");
        if (this.l == null) {
            return;
        }
        TextView textView = this.r;
        Intrinsics.checkNotNull(textView);
        textView.setVisibility(8);
        HSImageView hSImageView = this.p;
        Intrinsics.checkNotNull(hSImageView);
        hSImageView.setVisibility(8);
        LJIL(R.drawable.__res_0x7f086a3d);
        this.e = 0;
        Disposable disposable = this.f4412t;
        if (disposable != null) {
            Intrinsics.checkNotNull(disposable);
            disposable.dispose();
        }
        Observable<Long> observableLIZLLL = C1631590sS2.LIZLLL(1L, TimeUnit.SECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.f4412t = observableLIZLLL.compose(new C945080aal()).subscribe(new AConsumerS288S0200000_43(precisionMatchMessage, this, 3));
    }

    @Override // X.InterfaceC20983416xB
    public final void z3(boolean z) {
        if (this.p == null) {
            return;
        }
        Disposable disposable = this.f4412t;
        if (disposable != null) {
            Intrinsics.checkNotNull(disposable);
            if (!disposable.isDisposed()) {
                Disposable disposable2 = this.f4412t;
                Intrinsics.checkNotNull(disposable2);
                disposable2.dispose();
                this.f4412t = null;
            }
        }
        ObjectAnimator objectAnimator = this.v;
        if (objectAnimator != null) {
            Intrinsics.checkNotNull(objectAnimator);
            objectAnimator.cancel();
            this.v = null;
        }
        HSImageView hSImageView = this.p;
        Intrinsics.checkNotNull(hSImageView);
        hSImageView.setRotation(0.0f);
        HSImageView hSImageView2 = this.q;
        Intrinsics.checkNotNull(hSImageView2);
        hSImageView2.setVisibility(8);
        HSImageView hSImageView3 = this.q;
        Intrinsics.checkNotNull(hSImageView3);
        hSImageView3.clearAnimation();
        HSImageView hSImageView4 = this.p;
        Intrinsics.checkNotNull(hSImageView4);
        hSImageView4.setVisibility(8);
        HSImageView hSImageView5 = this.p;
        Intrinsics.checkNotNull(hSImageView5);
        hSImageView5.clearAnimation();
        TextView textView = this.r;
        Intrinsics.checkNotNull(textView);
        textView.setVisibility(8);
        if (z) {
            LJJIFFI();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJ(ILinkIconConfig iLinkIconConfig) {
        List<String> yellowDots;
        HashMap map = (HashMap) AnonymousClass1768.LJLLILLLL.getValue(null, AnonymousClass1768.LIZ[89]);
        if (iLinkIconConfig != null) {
            yellowDots = iLinkIconConfig.getYellowDots();
        } else {
            yellowDots = null;
        }
        if (yellowDots != null) {
            int size = iLinkIconConfig.getYellowDots().size();
            for (int i = 0; i < size; i++) {
                String str = iLinkIconConfig.getYellowDots().get(i);
                Intrinsics.checkNotNullExpressionValue(str, "get(...)");
                String str2 = str;
                if (!map.containsKey(str2) && (TextUtils.equals("breakthrough", str2) || TextUtils.equals("common", str2))) {
                    map.put(str2, Boolean.FALSE);
                }
            }
        }
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        AnonymousClass1768.LJLLILLLL.setValue(null, AnonymousClass1768.LIZ[89], map);
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            if (!((Boolean) ((Map.Entry) it.next()).getValue()).booleanValue()) {
                View view = this.s;
                if (view != null) {
                    UIUtils.setViewVisibility(view, 0);
                    return;
                }
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    @Override // X.InterfaceC1933107aw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onClick(android.view.View r8) {
        /*
            r7 = this;
            java.lang.String r0 = "v"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            X.16e2 r0 = r7.b
            r4 = 0
            r5 = 1
            r6 = 0
            if (r0 == 0) goto L3a
            boolean r0 = r7.w
            if (r0 != 0) goto L2f
            com.bytedance.android.live.revlink.impl.behavior.ToolbarPkIdleHolder r0 = r7.z
            r0.getClass()
            X.16jA r0 = X.C20868716eg.LIZ()
            if (r0 == 0) goto L94
            com.bytedance.ies.sdk.widgets.NextLiveData r0 = r0.MV()
            if (r0 == 0) goto L94
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L94
            int r0 = r0.intValue()
            if (r0 != r5) goto L94
        L2f:
            r1 = 1
        L30:
            X.16e2 r0 = r7.b
            r0.lf(r5, r4, r1)
            com.bytedance.android.live.revlink.impl.behavior.ToolbarPkIdleHolder r0 = r7.z
            r0.LIZ()
        L3a:
            r7.w = r6
            X.0QEe r2 = X.C671170QEe.LIZ
            r2.getClass()
            kotlin.properties.ReadOnlyProperty r1 = X.C671170QEe.LIZJ
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = X.C671170QEe.LIZIZ
            r0 = r0[r6]
            java.lang.Object r0 = r1.getValue(r2, r0)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            com.bytedance.tools.kcp.spongepreference.runtime.Preference r3 = X.AnonymousClass1768.LIZIZ
            kotlin.reflect.KProperty<java.lang.Object>[] r2 = X.AnonymousClass1768.LIZ
            r1 = r2[r6]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3.setValue(r4, r1, r0)
            X.16kG r0 = X.C20901916k2.LJJJJIZL()
            if (r0 == 0) goto Lbc
            boolean r0 = r0.LJIJI()
            if (r0 != r5) goto Lbc
            com.bytedance.tools.kcp.spongepreference.runtime.Preference r1 = X.AnonymousClass1768.LJLLILLLL
            r5 = 89
            r0 = r2[r5]
            java.lang.Object r3 = r1.getValue(r4, r0)
            java.util.HashMap r3 = (java.util.HashMap) r3
            java.util.Set r0 = r3.entrySet()
            java.util.Iterator r2 = r0.iterator()
        L7e:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lb3
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r3.put(r1, r0)
            goto L7e
        L94:
            X.16jA r0 = X.C20868716eg.LIZ()
            if (r0 == 0) goto Lb0
            com.bytedance.ies.sdk.widgets.NextLiveData r0 = r0.MV()
            if (r0 == 0) goto Lb0
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto Lb0
            int r1 = r0.intValue()
            r0 = 4
            if (r1 != r0) goto Lb0
            goto L2f
        Lb0:
            r1 = 0
            goto L30
        Lb3:
            com.bytedance.tools.kcp.spongepreference.runtime.Preference r1 = X.AnonymousClass1768.LJLLILLLL
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = X.AnonymousClass1768.LIZ
            r0 = r0[r5]
            r1.setValue(r4, r0, r3)
        Lbc:
            android.view.View r1 = r7.s
            r0 = 8
            com.bytedance.common.utility.UIUtils.setViewVisibility(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C17A0.onClick(android.view.View):void");
    }

    @Override // X.InterfaceC20983416xB
    public final void LJJI(int i) {
        C20982316x0 c20982316x0LJI;
        if (this.l == null) {
            return;
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i == 5) {
                            C20982316x0 c20982316x0LJI2 = C20901916k2.LJI();
                            if (c20982316x0LJI2 != null && c20982316x0LJI2.LJI && (c20982316x0LJI = C20901916k2.LJI()) != null) {
                                c20982316x0LJI.LIZIZ(AutoMatchSource.Manual);
                            }
                            HSImageView hSImageView = this.p;
                            Intrinsics.checkNotNull(hSImageView);
                            hSImageView.setController(null);
                            HSImageView hSImageView2 = this.p;
                            Intrinsics.checkNotNull(hSImageView2);
                            hSImageView2.setVisibility(8);
                            LJIL(R.drawable.__res_0x7f086a3c);
                        }
                    } else {
                        reset();
                    }
                } else {
                    LIZJ();
                    if (C20901916k2.LJJJ() != null && C173U.LIZIZ(2)) {
                        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119c27);
                        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                        u3(strLJJIII);
                    }
                }
            } else {
                LIZJ();
                IPKLinkBizDataService iPKLinkBizDataServiceLJJJI = C20901916k2.LJJJI();
                if (C20901916k2.LJJJ() != null && C173U.LIZIZ(1)) {
                    if (iPKLinkBizDataServiceLJJJI != null && iPKLinkBizDataServiceLJJJI.it0()) {
                        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119ac2);
                        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                        u3(strLJJIII2);
                    } else {
                        String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f119c90);
                        Intrinsics.checkNotNullExpressionValue(strLJJIII3, "getString(...)");
                        u3(strLJJIII3);
                    }
                }
                HSImageView hSImageView3 = this.p;
                Intrinsics.checkNotNull(hSImageView3);
                hSImageView3.setVisibility(8);
                if (iPKLinkBizDataServiceLJJJI != null && iPKLinkBizDataServiceLJJJI.it0()) {
                    C3();
                    LottieAnimationView lottieAnimationView = this.f4411m;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("https://");
                    sb.append(C14OD.LIZ);
                    sb.append("/obj/live-android/anchor_waiting.webp");
                    ImageUtil.LIZJ(lottieAnimationView, StringBuilderCache.release(sb));
                } else {
                    LJIL(R.drawable.__res_0x7f086a3d);
                }
            }
        } else {
            LIZJ();
            reset();
        }
        Single<Long> singleObserveOn = Single.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread());
        C1631380sRh c1631380sRhLJFF = C1634230sWI.LJFF(this.c);
        Intrinsics.checkNotNullExpressionValue(c1631380sRhLJFF, "bind(...)");
        ((InterfaceC1419010mvA) singleObserveOn.as(c1631380sRhLJFF)).LIZ(new AConsumerS130S0100000_43(this, 782));
    }

    @Override // X.AbstractC1934707bC, X.InterfaceC1933107aw
    public final void LIZIZ(AbstractC1934607bB command) {
        String strLIZ;
        String strLJIILIIL;
        String str;
        Intrinsics.checkNotNullParameter(command, "command");
        if (command instanceof C1933507b0) {
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
            if (interfaceC1642330sjM != null && interfaceC1642330sjM.isAnchor()) {
                final C1933507b0 c1933507b0 = (C1933507b0) command;
                LIZJ();
                Long lValueOf = null;
                View viewInflate = LayoutInflater.from(this.f).inflate(R.layout.__res_0x7f0d42c8, (ViewGroup) null);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2hz_res_0x7f0ab94a);
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2hx_res_0x7f0ab948);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.kw_);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.m7h);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.plj);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.pkh);
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.kxq);
                IImageModel iImageModel = c1933507b0.LJIIL;
                if (iImageModel != null) {
                    if (!CollectionUtils.isEmpty(iImageModel.getUrls())) {
                        ImageUtil.LJ(imageView, iImageModel, 0);
                    }
                    UIUtils.updateLayoutMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, -3, C1621630sBy.LIZJ(46.0f), -3, -3);
                    imageView.setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                }
                int i = c1933507b0.LJII;
                if (i == 12 || i == 13) {
                    this.y = true;
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundResource(R.drawable.__res_0x7f086326);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086329));
                }
                IImageModel iImageModel2 = c1933507b0.LJIILIIL;
                if (iImageModel2 != null && this.o != null) {
                    String strLJIJ = LJIJ(iImageModel2);
                    if (!TextUtils.isEmpty(strLJIJ)) {
                        ToolbarPkIdleHolder.LIZIZ(this.z, PkPanelType.GAME);
                        LottieAnimationView lottieAnimationView = this.o;
                        Intrinsics.checkNotNull(lottieAnimationView);
                        lottieAnimationView.setVisibility(0);
                        ImageUtil.LJII(this.o, strLJIJ);
                    }
                }
                ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ub__res_0x7f0a85b5);
                Map<String, String> map = c1933507b0.LJIIIIZZ;
                if (map != null) {
                    Intrinsics.checkNotNull(map);
                    if (map.containsKey("linkmic_panel")) {
                        this.w = true;
                    }
                }
                imageView2.setVisibility(8);
                if (c1933507b0.LIZIZ != null) {
                    InterfaceC1639050se4 interfaceC1639050se4 = (InterfaceC1639050se4) C1486680ogJ.LIZ(InterfaceC1639050se4.class);
                    IText iText = c1933507b0.LIZIZ;
                    Intrinsics.checkNotNull(iText);
                    textView.setText(interfaceC1639050se4.nG0(iText));
                } else {
                    String str2 = c1933507b0.LIZ;
                    if (str2 != null) {
                        BubbleOpenLocalPanel bubbleOpenLocalPanel = c1933507b0.LJIIJ;
                        if ((!((Boolean) C671190QEg.LIZIZ.getValue(null, C671190QEg.LIZ[0])).booleanValue() || bubbleOpenLocalPanel != null) && !TextUtils.isEmpty(str2)) {
                            textView.setText(str2);
                        }
                    }
                }
                if (!TextUtils.isEmpty(c1933507b0.LJIIJJI)) {
                    textView2.setVisibility(0);
                    textView2.setText(c1933507b0.LJIIJJI);
                    ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    layoutParams2.height = C1621630sBy.LIZJ(20.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams2);
                    ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                    layoutParams4.bottomMargin = C1621630sBy.LIZJ(10.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, layoutParams4);
                } else {
                    textView2.setVisibility(8);
                }
                C1438100nPx c1438100nPx = new C1438100nPx(this.f);
                c1438100nPx.d = viewInflate;
                c1438100nPx.e = 0;
                c1438100nPx.g = false;
                c1438100nPx.f = false;
                c1438100nPx.f6901m = c1933507b0.LIZLLL;
                c1438100nPx.k = new PopupWindow.OnDismissListener() { // from class: X.17AC
                    @Override // android.widget.PopupWindow.OnDismissListener
                    public final void onDismiss() {
                        C1933507b0 c1933507b02 = c1933507b0;
                        C17A0 c17a0 = this;
                        int i2 = c1933507b02.LJII;
                        if (i2 == 12 || i2 == 13) {
                            c17a0.y = false;
                        }
                        LottieAnimationView lottieAnimationView2 = c17a0.o;
                        if (lottieAnimationView2 != null) {
                            Intrinsics.checkNotNull(lottieAnimationView2);
                            if (lottieAnimationView2.getVisibility() == 0) {
                                LottieAnimationView lottieAnimationView3 = c17a0.o;
                                Intrinsics.checkNotNull(lottieAnimationView3);
                                lottieAnimationView3.setVisibility(8);
                            }
                        }
                    }
                };
                c1438100nPx.LIZ();
                View view = this.l;
                Intrinsics.checkNotNull(view);
                c1438100nPx.LJIIIIZZ(view, 1, 0, C1621630sBy.LIZJ(this.d), C1621630sBy.LIZJ(-4.0f));
                BubbleOpenLocalPanel bubbleOpenLocalPanel2 = c1933507b0.LJIIJ;
                String str3 = c1933507b0.LIZJ;
                if (((Boolean) C671190QEg.LIZJ.getValue(null, C671190QEg.LIZ[1])).booleanValue() && (!TextUtils.isEmpty(str3) || bubbleOpenLocalPanel2 != null)) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                }
                this.k = c1438100nPx;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS40S0300000_43(this, c1438100nPx, c1933507b0, 2));
                View view2 = this.l;
                Intrinsics.checkNotNull(view2);
                float x = view2.getX();
                Intrinsics.checkNotNull(this.l);
                UIUtils.updateLayoutMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, (int) ((x + (r0.getWidth() / 2)) - C1621630sBy.LIZJ(12.0f)), -3, -3, -3);
                HashMap map2 = new HashMap();
                map2.put("location_from", "pk_icon");
                map2.put("bubble_info", "activity");
                map2.put(PushMessageHelper.MESSAGE_TYPE, "link_msg_guide");
                C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
                if (c20903816kLLJIIIZ != null) {
                    lValueOf = Long.valueOf(c20903816kLLJIIIZ.LIZJ());
                }
                map2.put("channel_id", String.valueOf(lValueOf));
                C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
                String str4 = "";
                if (c20900016jjLJJJJZI == null || (strLIZ = c20900016jjLJJJJZI.LIZ()) == null) {
                    strLIZ = "";
                }
                map2.put("anchor_connect_status", strLIZ);
                C20900016jj c20900016jjLJJJJZI2 = C20901916k2.LJJJJZI();
                if (c20900016jjLJJJJZI2 == null) {
                    strLJIILIIL = "";
                } else {
                    strLJIILIIL = c20900016jjLJJJJZI2.LJIILIIL();
                }
                map2.put("is_manager", strLJIILIIL);
                int i2 = c1933507b0.LJII;
                if (i2 != 12 && i2 != 13) {
                    map2.put("to_user_group", "entertainment_less_pk");
                    map2.put(PushMessageHelper.MESSAGE_TYPE, "link_msg_guide");
                } else {
                    map2.put(PushMessageHelper.MESSAGE_TYPE, "to_cohost_game");
                    map2.put("to_user_group", "cohost_game_fitted");
                    Map<String, String> map3 = c1933507b0.LJIIIIZZ;
                    if (map3 != null) {
                        Intrinsics.checkNotNull(map3);
                        if (map3.containsKey("open_game_app_id")) {
                            Map<String, String> map4 = c1933507b0.LJIIIIZZ;
                            Intrinsics.checkNotNull(map4);
                            str4 = map4.get("open_game_app_id");
                        }
                    }
                    if (!TextUtils.isEmpty(str4)) {
                        Intrinsics.checkNotNull(str4);
                        map2.put("open_game_app_id", str4);
                    }
                }
                if (this.g) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                map2.put("is_anchor", str);
                Map<String, String> map5 = c1933507b0.LJIIIIZZ;
                if (map5 != null) {
                    map2.putAll(map5);
                }
                C1148580fsz c1148580fsz = new C1148580fsz();
                new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map2);
                C20936016pX c20936016pX = new C20936016pX();
                c20936016pX.LIZIZ(LogCommon.ROOM);
                ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF != null) {
                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_room_bubble_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        }
    }

    public C17A0(InterfaceC20864716e2 interfaceC20864716e2, LifecycleOwner mLifecycleOwner) {
        Intrinsics.checkNotNullParameter(mLifecycleOwner, "mLifecycleOwner");
        this.b = interfaceC20864716e2;
        this.c = mLifecycleOwner;
        this.d = 1;
        InterfaceC15980067j.LJJLIL.getClass();
        this.i = (InterfaceC1641580si9) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1641580si9.class);
        this.j = new CompositeDisposable();
        new CompositeDisposable();
        this.z = new ToolbarPkIdleHolder(this);
    }

    @Override // X.C17A9
    public final C17AP LJII(IImageModel anim, InterfaceC212565180i interfaceC212565180i) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        if (this.f4411m == null) {
            return null;
        }
        String strLJIJ = LJIJ(anim);
        if (TextUtils.isEmpty(strLJIJ)) {
            return null;
        }
        LottieAnimationView lottieAnimationView = this.f4411m;
        Intrinsics.checkNotNull(lottieAnimationView);
        lottieAnimationView.setVisibility(0);
        LottieAnimationView lottieAnimationView2 = this.f4411m;
        Intrinsics.checkNotNull(lottieAnimationView2);
        lottieAnimationView2.clearAnimation();
        LottieAnimationView lottieAnimationView3 = this.f4411m;
        Intrinsics.checkNotNull(lottieAnimationView3);
        lottieAnimationView3.setImageResource(0);
        LottieAnimationView lottieAnimationView4 = this.f4411m;
        Intrinsics.checkNotNull(lottieAnimationView4);
        return C17AO.LIZ(lottieAnimationView4, strLJIJ, interfaceC212565180i);
    }

    @Override // X.InterfaceC1933107aw
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.j.clear();
        z3(true);
        LIZJ();
        Disposable disposable = this.u;
        if (disposable != null) {
            Intrinsics.checkNotNull(disposable);
            disposable.dispose();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1933107aw
    public final void LLLLLLIL(View view, DataCenter dataCenter) throws Resources.NotFoundException {
        IRoom room;
        boolean zQv;
        View view2;
        View view3;
        C17G4 roomContext;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        InterfaceC1641580si9 interfaceC1641580si9 = this.i;
        if (interfaceC1641580si9 != null) {
            CompositeDisposable compositeDisposable = this.j;
            C2481609hD.LIZIZ.getClass();
            compositeDisposable.add(interfaceC1641580si9.i91(C2481609hD.LJIILIIL, false, null).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 443), 785)));
        }
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        this.l = view;
        this.f = view.getContext();
        if (interfaceC1642330sjM != null) {
            room = interfaceC1642330sjM.k6();
        } else {
            room = null;
        }
        this.h = room;
        InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null) {
            zQv = roomContext.Qv();
        } else {
            zQv = false;
        }
        this.g = zQv;
        View view4 = this.l;
        Intrinsics.checkNotNull(view4);
        this.p = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.na7);
        View view5 = this.l;
        Intrinsics.checkNotNull(view5);
        this.q = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.na6);
        View view6 = this.l;
        Intrinsics.checkNotNull(view6);
        this.f4411m = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.na1);
        View view7 = this.l;
        Intrinsics.checkNotNull(view7);
        this.n = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.na2);
        View view8 = this.l;
        Intrinsics.checkNotNull(view8);
        this.o = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.na5);
        View view9 = this.l;
        Intrinsics.checkNotNull(view9);
        this.r = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id._11e_res_0x7f0ab611);
        Observable.just("fonts/pk_random.ttf").subscribeOn(Schedulers.io()).map(new AFunctionS475S0100000_43(this, 108)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43(this, 786), C1421050myS.a);
        View view10 = this.l;
        Intrinsics.checkNotNull(view10);
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id._4p__res_0x7f0ac739);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(view.getContext(), R.anim.ttlive_pk_match_ring_rotate);
        if (animationLoadAnimation != null) {
            animationLoadAnimation.setInterpolator(new LinearInterpolator());
        }
        Observable observableLIZIZ = RxBus.LIZJ().LIZIZ(C1417070ms2.class);
        C1631380sRh c1631380sRhLJFF = C1634230sWI.LJFF(this.c);
        Intrinsics.checkNotNullExpressionValue(c1631380sRhLJFF, "bind(...)");
        ((InterfaceC918970Zue) observableLIZIZ.as(c1631380sRhLJFF)).LIZ(new AConsumerS130S0100000_43(this, 788));
        Preference preference = AnonymousClass1768.LJLJJI;
        KProperty<?>[] kPropertyArr = AnonymousClass1768.LIZ;
        KProperty<?> kProperty = kPropertyArr[81];
        Boolean bool = Boolean.FALSE;
        preference.setValue(null, kProperty, bool);
        AnonymousClass1768.LJLJJL.setValue(null, kPropertyArr[82], bool);
        AnonymousClass1768.LJLJJLL.setValue(null, kPropertyArr[83], 0);
        C671170QEe c671170QEe = C671170QEe.LIZ;
        c671170QEe.getClass();
        if (((Number) C671170QEe.LIZJ.getValue(c671170QEe, C671170QEe.LIZIZ[0])).intValue() > ((Number) AnonymousClass1768.LIZIZ.getValue(null, kPropertyArr[0])).intValue() && (view3 = this.s) != null) {
            UIUtils.setViewVisibility(view3, 0);
        }
        Pair pairLIZ = C183P.LIZ(new AObjectS24S0000000_15(1));
        C0POA c0poa = (C0POA) pairLIZ.getFirst();
        ((InterfaceC1702506eq) c0poa.b.LIZ(c0poa, C0POA.c[0])).LIZLLL(this);
        C183Q.LIZ("IToolbarPkService", (C1627510sLS) pairLIZ.getFirst());
        this.u = (Disposable) pairLIZ.getSecond();
        InterfaceC1644100smD interfaceC1644100smD = (InterfaceC1644100smD) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1644100smD.class);
        if (this.h != null && interfaceC1644100smD != null && interfaceC1644100smD.ch() && (view2 = this.l) != null) {
            Intrinsics.checkNotNull(view2);
            view2.setAlpha(0.34f);
        }
        this.z.LIZIZ.LIZJ = this.n;
    }
}
