package X;

import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.closefriends.audio.wave.AudioWaveService;
import com.ss.android.ugc.aweme.closefriends.audio.wave.IAudioWaveProgressWidget;
import com.ss.android.ugc.aweme.closefriends.audio.wave.ui.IAudioViewContext;
import com.ss.android.ugc.aweme.closefriends.feed.utils.MomentResizeUtil;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0mRl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1400780mRl extends MomentSyncPresenter {
    public View n;
    public View o;
    public IAudioWaveProgressWidget p;

    public C1400780mRl() {
        super(0);
    }

    public final void Z(int i) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Object layoutParams2;
        int iRoundToInt = (i - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (iRoundToInt <= 0) {
            return;
        }
        View view = this.n;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = (int) (iRoundToInt * 0.5126f);
            }
        } else {
            marginLayoutParams = null;
        }
        View view2 = this.n;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams);
        }
        View view3 = this.o;
        if (view3 != null) {
            layoutParams2 = view3.getLayoutParams();
        } else {
            layoutParams2 = null;
        }
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            marginLayoutParams2.topMargin = (int) (iRoundToInt * 0.2017f);
        }
        View view4 = this.o;
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, marginLayoutParams2);
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.a_c_res_0x7f0a0c4c);
        if (viewGroup != null) {
            this.p = AudioWaveService.INSTANCE.createAudioWaveWidget(viewGroup);
        } else {
            viewGroup = null;
        }
        this.n = viewGroup;
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.a7v);
        int iIntValue = ((Number) MomentResizeUtil.LIZJ(null, getQContext().context(), ScreenUtils.getScreenWidth2(getQContext().context()), ScreenUtils.getScreenHeight(getQContext().context())).getFirst()).intValue();
        if (iIntValue > 0) {
            Z(iIntValue);
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.rh1);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            return;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0mRm
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                int i9 = i3 - i;
                if (i9 != i7 - i5) {
                    this.a.Z(i9);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void bind(VideoItemParams videoItemParams) {
        InterfaceC1400810mRo interfaceC1400810mRo;
        String strLIZ;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.bind(videoItemParams);
        InterfaceC1400690mRc interfaceC1400690mRc = this.a.LJI;
        Integer numValueOf = Integer.valueOf(videoItemParams.LJIJ());
        if (numValueOf != null && numValueOf.intValue() == 0) {
            C1403690mWS.LJII = interfaceC1400690mRc;
        }
        IMomentPost iMomentPost = this.a.LJII;
        IAudioViewContext iAudioViewContextBindUI = null;
        if ((iMomentPost instanceof InterfaceC1400810mRo) && (interfaceC1400810mRo = (InterfaceC1400810mRo) iMomentPost) != null) {
            IAudioWaveProgressWidget iAudioWaveProgressWidget = this.p;
            if (iAudioWaveProgressWidget != null) {
                iAudioViewContextBindUI = iAudioWaveProgressWidget.bindUI(new C1400800mRn(getQContext().context(), interfaceC1400810mRo), new C1406520mb1(getQContext().context(), interfaceC1400810mRo));
            }
            C1399130mP6 c1399130mP6LIZ = C1398540mO9.LIZ(videoItemParams.feedItemFragment);
            if (c1399130mP6LIZ != null) {
                c1399130mP6LIZ.a = iAudioViewContextBindUI;
                c1399130mP6LIZ.c = this.p;
                c1399130mP6LIZ.Yk1();
            }
            int iLJIJ = videoItemParams.LJIJ();
            String str = this.j;
            Pair[] pairArr = new Pair[5];
            pairArr[0] = TuplesKt.to("status", "0");
            pairArr[1] = TuplesKt.to(Scene.SCENE_SERVICE, "_moment_feed");
            pairArr[2] = TuplesKt.to("params_moment_index", String.valueOf(iLJIJ));
            String str2 = "";
            if (str == null) {
                str = "";
            }
            pairArr[3] = TuplesKt.to("enter_from", str);
            InterfaceC1400690mRc interfaceC1400690mRc2 = this.a.LJI;
            if (interfaceC1400690mRc2 != null && (strLIZ = C1402540mUb.LIZ(interfaceC1400690mRc2)) != null) {
                str2 = strLIZ;
            }
            pairArr[4] = TuplesKt.to("content_type", str2);
            C1400850mRs.LIZ("close_friends_image_load", MapsKt__MapsKt.mapOf(pairArr));
            C1403690mWS.LIZ("state_image_load_complete");
        }
    }
}
