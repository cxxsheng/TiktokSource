package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.utils.LiveBlurProcessor;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidSceneScope;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07VV, reason: invalid class name */
/* loaded from: classes34.dex */
public abstract class C07VV implements C07PL {
    public final IPaidSceneScope a;
    public C07UP b;
    public ViewGroup c;
    public Function1<? super Map<String, String>, Unit> d;
    public Function1<? super Bundle, Unit> e;
    public HSImageView f;
    public HSImageView g;
    public boolean h;
    public boolean i;
    public Disposable j;

    public abstract Integer LIZ();

    @Override // X.C07PL
    public void bo0() {
    }

    @Override // X.C07PL
    public final void onEnter() {
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07PL
    public final void ya(int i, int i2, int i3) {
    }

    public final Context LIZIZ() {
        return this.a.getPaidScopeDataProvider().getActivityContext();
    }

    public final PaidLiveData LIZJ() {
        Room roomLIZLLL = LIZLLL();
        if (roomLIZLLL != null) {
            return roomLIZLLL.getPaidLiveData();
        }
        return null;
    }

    @Override // X.C07VH
    public final void onStop() {
        Disposable disposable = this.j;
        if (disposable != null) {
            disposable.dispose();
        }
        this.j = null;
    }

    public final Room LIZLLL() {
        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
        C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
        if (roomContext != null && (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext)) != null) {
            return interfaceC1162204ZtLIZIZ.getValue();
        }
        return null;
    }

    public final C07W3 LJFF() {
        return this.a.getSceneContext().jl1().getValue();
    }

    @Override // X.C07PL
    public final View getView() {
        ViewGroup viewGroup = this.c;
        if (viewGroup == null) {
            return new FrameLayout(this.a.getPaidScopeDataProvider().getActivityContext());
        }
        return viewGroup;
    }

    public void LJII() throws Throwable {
        Integer numLIZ = LIZ();
        if (numLIZ != null) {
            ViewGroup viewGroup = null;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(LIZIZ()), numLIZ.intValue(), null, true);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ViewGroup) {
                viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
            this.c = viewGroup;
        }
    }

    @Override // X.C07PL
    public void logTempMaskShow() {
        this.a.getSceneContext().el1().setValue(Long.valueOf(System.currentTimeMillis()));
        InterfaceC1910507To interfaceC1910507ToLJI = C1915807Vp.LJI(this.a);
        if (interfaceC1910507ToLJI != null) {
            interfaceC1910507ToLJI.Pk1();
        }
    }

    public void LJIIIIZZ() {
        ImageModel cover;
        List<String> urls;
        HSImageView hSImageView = this.f;
        if (hSImageView != null) {
            hSImageView.setAlpha(0.98f);
        }
        Room roomLIZLLL = LIZLLL();
        if (roomLIZLLL != null && (cover = roomLIZLLL.getCover()) != null && (urls = cover.getUrls()) != null) {
            ImageLoader.LJIIIZ(this.f, new ImageModel(null, urls), new LiveBlurProcessor(5, 1.0f, null));
        }
        HSImageView hSImageView2 = this.g;
        if (hSImageView2 != null) {
            hSImageView2.setAlpha(0.98f);
        }
        HSImageView hSImageView3 = this.g;
        if (hSImageView3 != null) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri("https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-foundation-service/pay_perform_temp_watch_portrait.webp");
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            hSImageView3.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        }
        HSImageView hSImageView4 = this.g;
        if (hSImageView4 != null) {
            UtilityKotlinExtentionsKt.LJIL(hSImageView4);
        }
        HSImageView hSImageView5 = this.f;
        if (hSImageView5 != null) {
            UtilityKotlinExtentionsKt.LJIL(hSImageView5);
        }
    }

    @Override // X.C07PL
    public void uM() {
        ViewGroup viewGroup = this.c;
        if (viewGroup != null) {
            UtilityKotlinExtentionsKt.LJIJI(viewGroup);
        }
        if (this.a.getSceneContext().el1().getValue().longValue() > 0) {
            InterfaceC1162204Zt<Long> interfaceC1162204ZtKl1 = this.a.getSceneContext().kl1();
            interfaceC1162204ZtKl1.setValue(Long.valueOf(interfaceC1162204ZtKl1.getValue().longValue() + (System.currentTimeMillis() - this.a.getSceneContext().el1().getValue().longValue())));
            this.a.getSceneContext().el1().setValue(-1L);
        }
    }

    public C07VV(IPaidSceneScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
        this.b = new C07UP();
    }

    @Override // X.C07PL
    public final void setUIInfo(C07UP uiInfo) throws Throwable {
        Intrinsics.checkNotNullParameter(uiInfo, "uiInfo");
        if (!this.h) {
            LJII();
            this.h = true;
        }
        if (!Intrinsics.areEqual(this.b, uiInfo)) {
            this.i = false;
        }
        this.b = uiInfo;
        this.e = uiInfo.LJIIJJI;
        this.d = uiInfo.LJIIIZ;
    }
}
