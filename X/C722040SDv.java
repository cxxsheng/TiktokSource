package X;

import Y.AObjectS287S0100000_17;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.tools.infini.redpacket.InfiniRedPacketApi;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import com.ss.ttm.player.MediaPlayer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0SDv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C722040SDv extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] u;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f2160m;
    public final AbstractC2274651Dts n;
    public final C680160QfL o;
    public final C680150QfK p;
    public boolean q;
    public final AObjectS287S0100000_17 r;
    public final AObjectS287S0100000_17 s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS287S0100000_17 f2161t;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJFF() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJIILJJIL() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZ() {
        return R.color.white;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final String LJJIJL() {
        return "lottie/red_packet_icon_lottie.json";
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.RED_PACKET;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        return this.q;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f2160m;
    }

    public final CreationData LJJJJ() {
        return (CreationData) this.p.getValue(this, u[1]);
    }

    public final InfiniRedPacketApi LJJJJI() {
        return (InfiniRedPacketApi) this.o.getValue(this, u[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final Float LJJIIJZLJL() {
        float f;
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 1) {
            f = 1.0f;
        } else {
            f = 0.3f;
        }
        return Float.valueOf(f);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        if (CreationReviewerExtKt.LLZZ(LJJJJ())) {
            return R.string.__res_0x7f1174ef;
        }
        return R.string.__res_0x7f1174f3;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        if (CreationReviewerExtKt.LLZZ(LJJJJ())) {
            return R.drawable.__res_0x7f08329f;
        }
        return R.drawable.__res_0x7f08329e;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        if (CreationReviewerExtKt.LLZZ(LJJJJ())) {
            return R.string.__res_0x7f1174ef;
        }
        return R.string.__res_0x7f1174f3;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C722040SDv.class, "redPacketApi", "getRedPacketApi()Lcom/ss/android/ugc/aweme/tools/infini/redpacket/InfiniRedPacketApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C722040SDv.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        u = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        MutableLiveData mutableLiveDataM8;
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.RED_PACKET;
        MutableLiveData mutableLiveDataBd1 = c0ucmLJIIJ.bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.s);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.f2161t);
        }
        InfiniRedPacketApi infiniRedPacketApiLJJJJI = LJJJJI();
        if (infiniRedPacketApiLJJJJI != null && (mutableLiveDataM8 = infiniRedPacketApiLJJJJI.M8()) != null) {
            mutableLiveDataM8.observe(this.n, this.r);
        }
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJJI(TextView textView) {
        if (textView != null) {
            textView.setVisibility(0);
            textView.setText(LJJJ());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        super.onClick(view);
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(C2268221DjV.LIZIZ())) {
            CreativeStyleToastFactory.LIZJ(C2268221DjV.LIZIZ(), "网络异常，请稍后重试");
            return;
        }
        InfiniRedPacketApi infiniRedPacketApiLJJJJI = LJJJJI();
        if (infiniRedPacketApiLJJJJI != null) {
            infiniRedPacketApiLJJJJI.ua();
        }
        VideoEditPageMobHelper.LJJJJJ(LJJJJ());
    }

    public C722040SDv(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.f2160m = diContainer;
        this.n = parentScene;
        this.o = C680170QfM.LIZIZ(diContainer, InfiniRedPacketApi.class);
        this.p = C680170QfM.LIZ(diContainer, CreationData.class);
        this.q = true;
        this.r = new AObjectS287S0100000_17(this, 149);
        this.s = new AObjectS287S0100000_17(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO);
        this.f2161t = new AObjectS287S0100000_17(this, 148);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIL(final LottieAnimationView lottieAnimationView, final SmartImageView smartImageView) {
        InfiniRedPacketApi infiniRedPacketApiLJJJJI;
        if (lottieAnimationView != null && !CreationReviewerExtKt.LLZZ(LJJJJ()) && (infiniRedPacketApiLJJJJI = LJJJJI()) != null && infiniRedPacketApiLJJJJI.ba()) {
            lottieAnimationView.setImageAssetsFolder("lottie/red_packet");
            lottieAnimationView.setAnimation("lottie/red_packet_icon_lottie.json");
            lottieAnimationView.setVisibility(0);
            if (smartImageView != null) {
                smartImageView.setVisibility(8);
            }
            lottieAnimationView.playAnimation();
            lottieAnimationView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.0SDw
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    InfiniRedPacketApi infiniRedPacketApiLJJJJI2 = this.a.LJJJJI();
                    if (infiniRedPacketApiLJJJJI2 != null) {
                        infiniRedPacketApiLJJJJI2.Rg();
                    }
                    lottieAnimationView.setVisibility(8);
                    View view = smartImageView;
                    if (view != null) {
                        view.setVisibility(0);
                    }
                    lottieAnimationView.removeAnimatorListener(this);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJJJIL(SmartImageView smartImageView, View view, View view2, View view3) {
        TextView textView;
        if ((view instanceof TextView) && (textView = (TextView) view) != null) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.n.requireActivity(), R.color.white));
        }
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 1) {
            if (smartImageView != null) {
                smartImageView.setAlpha(1.0f);
            }
            if (view != null) {
                view.setAlpha(1.0f);
                return;
            }
            return;
        }
        if (smartImageView != null) {
            smartImageView.setAlpha(0.3f);
        }
        if (view == null) {
            return;
        }
        view.setAlpha(0.3f);
    }
}
