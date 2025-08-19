package X;

import Y.ACListenerS45S0200000_33;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.PathInterpolator;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeLayoutUIOpt;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ContentChargeStruct;
import com.ss.ugc.aweme.EntertainmentButtonInfo;
import com.ss.ugc.aweme.EntertainmentUIConfig;
import com.ss.ugc.aweme.PreviewConfig;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0twi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1689050twi extends C1684550tpS {
    public boolean A;
    public boolean B;
    public final C1689060twj C;
    public LandscapeFeedItem v;
    public View w;
    public DuxTextView x;
    public int y;
    public boolean z;

    @Override // X.C1684550tpS, com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter
    public final void LLJJL() {
        super.LLJJL();
    }

    @Override // X.C1684550tpS, com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter
    public final void LLJL() {
        super.LLJL();
        this.z = false;
        this.A = false;
        this.B = false;
        View view = this.w;
        if (view != null) {
            ViewExtensionsKt.makeGone(view);
        }
        LLJZIJLIL().p2.setValue(Boolean.FALSE);
    }

    public final void LLLJL() {
        if (Intrinsics.areEqual(LLJZIJLIL().p2.getValue(), Boolean.TRUE)) {
            LLJZIJLIL().v2.setValue(2);
        }
    }

    @Override // X.C1684550tpS, com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        InterfaceC1685090tqK interfaceC1685090tqKLLLILZ;
        super.onUnBind();
        if (LLLIL(null) && (interfaceC1685090tqKLLLILZ = LLLILZ()) != null) {
            interfaceC1685090tqKLLLILZ.LIZLLL(this.C);
        }
        InterfaceC1685090tqK interfaceC1685090tqKLLLILZ2 = LLLILZ();
        if (interfaceC1685090tqKLLLILZ2 != null) {
            interfaceC1685090tqKLLLILZ2.LJJII(this.C);
        }
    }

    public final String LLLJ() {
        float fFloatValue;
        long j;
        Aweme aweme;
        PreviewConfig previewConfigLIZIZ;
        Float value = LLJZIJLIL().y2.getValue();
        if (value != null) {
            fFloatValue = value.floatValue();
        } else {
            fFloatValue = Float.MAX_VALUE;
        }
        LandscapeFeedItem landscapeFeedItem = this.v;
        if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null && (previewConfigLIZIZ = C1693090u3E.LIZIZ(aweme)) != null) {
            j = previewConfigLIZIZ.endTime;
        } else {
            j = 0;
        }
        float f = j - fFloatValue;
        if (f > 0.0f) {
            String string = getQContext().context().getString(R.string.__res_0x7f115573, LLLILZJ((int) (f / 1000)));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        return "";
    }

    public final void LLLL() {
        Boolean value = LLJZIJLIL().p2.getValue();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(value, bool)) {
            if (Intrinsics.areEqual(LLJZIJLIL().L.getValue(), bool)) {
                LLJZIJLIL().f1298J.setValue(2);
            }
            if (Intrinsics.areEqual(LLJZIJLIL().P.getValue(), bool)) {
                LLJZIJLIL().M.setValue(2);
            }
            LLJZIJLIL().v2.setValue(6);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0twj] */
    public C1689050twi(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.y = UserPublishActiveness.INVALID_VALUE;
        this.C = new C1CZ5() { // from class: X.0twj
            @Override // X.C1CZ5
            public final void LJI(Long l) {
            }

            @Override // X.C1CZ5
            public final void LJIJI() {
            }

            @Override // X.C1CZ5
            public final void LJLJJI(C1670160tSF params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJFF(C1694220u53 params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJII(C960790b06 params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJIILIIL(C1684710tpi params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJIILJJIL(C1695330u6q paymentData) {
                Intrinsics.checkNotNullParameter(paymentData, "paymentData");
            }

            @Override // X.C1CZ5
            public final void LJJ(C1694230u54 params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJJI(C1694220u53 params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJJJLZIJ(C964790b6Y params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJIIJ(C960800b07 params) {
                Intrinsics.checkNotNullParameter(params, "params");
                int i = (int) (params.LIZ / 1000);
                C1689050twi c1689050twi = this.a;
                if (i != c1689050twi.y) {
                    DuxTextView duxTextView = c1689050twi.x;
                    if (duxTextView != null) {
                        duxTextView.setText(c1689050twi.getQContext().context().getString(R.string.__res_0x7f115573, this.a.LLLILZJ(i)));
                    }
                    this.a.y = i;
                }
            }
        };
    }

    public final String LLLIZZ(int i) {
        if (i < 10) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('0');
            sb.append(i);
            return StringBuilderCache.release(sb);
        }
        return String.valueOf(i);
    }

    public final String LLLILZJ(int i) {
        if (i <= 0) {
            return "00:00";
        }
        if (i < 3600) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LLLIZZ(i / 60));
            sb.append(':');
            sb.append(LLLIZZ(i % 60));
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(LLLIZZ(i / 3600));
        sb2.append(':');
        sb2.append(LLLILZJ(i % 3600));
        return StringBuilderCache.release(sb2);
    }

    public final void LLLJIL(final float f) {
        if (LandscapeLayoutUIOpt.LIZIZ()) {
            getView().animate().translationY(f).setDuration(300L).start();
            return;
        }
        if (Intrinsics.areEqual(LLJZIJLIL().Z.getValue(), Boolean.TRUE)) {
            getView().setAlpha(0.0f);
            getView().setTranslationY(f);
            ViewPropertyAnimator viewPropertyAnimatorAlpha = getView().animate().alpha(1.0f);
            viewPropertyAnimatorAlpha.setDuration(400L);
            viewPropertyAnimatorAlpha.setInterpolator(new PathInterpolator(0.58f, 0.0f, 0.16f, 1.0f)).start();
            return;
        }
        ViewPropertyAnimator viewPropertyAnimatorAlpha2 = getView().animate().alpha(0.0f);
        viewPropertyAnimatorAlpha2.setDuration(300L);
        viewPropertyAnimatorAlpha2.withEndAction(new Runnable() { // from class: X.0twh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Boolean value = this.a.LLJZIJLIL().g2.getValue();
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.areEqual(value, bool)) {
                    this.a.getView().setAlpha(1.0f);
                    this.a.getView().setTranslationY(f);
                    C1689050twi c1689050twi = this.a;
                    c1689050twi.getClass();
                    ALog.i("LandscapePaymentTipPresenter", "展示付费倒计时Tip");
                    View view = c1689050twi.w;
                    if (view != null) {
                        ViewExtensionsKt.LJIIIIZZ(view);
                    }
                    c1689050twi.LLJZIJLIL().p2.setValue(bool);
                }
            }
        }).setInterpolator(new PathInterpolator(0.58f, 0.0f, 0.16f, 1.0f)).start();
    }

    @Override // X.C1684550tpS, com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        String str;
        Aweme aweme;
        Aweme aweme2;
        ContentChargeStruct contentChargeStruct;
        InterfaceC1685090tqK interfaceC1685090tqKLLLILZ;
        Aweme aweme3;
        Aweme aweme4;
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        EntertainmentButtonInfo entertainmentButtonInfo;
        Intrinsics.checkNotNullParameter(view, "view");
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null) {
            this.v = landscapeFeedItem;
            if (C2305308ts.LIZ(landscapeFeedItem.getAweme())) {
                return;
            }
            TimonTransmit.android_view_View_post(getView(), new Runnable() { // from class: X.03ql
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup.LayoutParams layoutParams = this.a.getView().getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a.getView(), marginLayoutParams);
                }
            });
            View view2 = getQuery().view();
            ViewExtensionsKt.makeGone(view2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS45S0200000_33(view2, this, 5));
            this.w = view2;
            DuxTextView duxTextView = (DuxTextView) getQuery().find(R.id.s7p).view();
            duxTextView.setText(LLLJ());
            this.x = duxTextView;
            TextView textView = (TextView) getQuery().find(R.id.s6u).view();
            LandscapeFeedItem landscapeFeedItem2 = this.v;
            if (landscapeFeedItem2 != null && (aweme3 = landscapeFeedItem2.getAweme()) != null && C1693080u3D.LJFF(aweme3)) {
                LandscapeFeedItem landscapeFeedItem3 = this.v;
                if (landscapeFeedItem3 == null || (aweme4 = landscapeFeedItem3.getAweme()) == null || (entertainmentUIConfig = aweme4.entertainmentUiConfig) == null || (list = entertainmentUIConfig.landscapePreviewButtons) == null || (entertainmentButtonInfo = (EntertainmentButtonInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null || (str = entertainmentButtonInfo.text) == null) {
                    str = "";
                }
            } else {
                LandscapeFeedItem landscapeFeedItem4 = this.v;
                if (landscapeFeedItem4 == null || (aweme2 = landscapeFeedItem4.getAweme()) == null || (contentChargeStruct = aweme2.chargeInfo) == null || (str = contentChargeStruct.noRightText) == null || str.length() <= 0) {
                    LandscapeFeedItem landscapeFeedItem5 = this.v;
                    if (landscapeFeedItem5 != null && (aweme = landscapeFeedItem5.getAweme()) != null && C1692800u2l.LIZ(aweme)) {
                        str = "领券购买";
                    } else {
                        str = "购买";
                    }
                }
            }
            textView.setText(str);
            LLJZIJLIL().Z.observe(getQContext().lifecycleOwner(), new C1012103qm(new ALambdaS888S0100000_4(this, 332)));
            LLJZIJLIL().g2.observe(getQContext().lifecycleOwner(), new C1012103qm(new ALambdaS917S0100000_33(this, 333)));
            LLJZIJLIL().v2.observe(getQContext().lifecycleOwner(), new C1012103qm(new ALambdaS917S0100000_33(this, 334)));
            LLJZIJLIL().i.observe(getQContext().lifecycleOwner(), new C1012103qm(new ALambdaS917S0100000_33(this, 335)));
            LLJZ().V0.observe(getQContext().lifecycleOwner(), new C1012103qm(new ALambdaS917S0100000_33(this, 336)), true);
            if (LLLIL(null) && (interfaceC1685090tqKLLLILZ = LLLILZ()) != null) {
                interfaceC1685090tqKLLLILZ.LIZLLL(this.C);
            }
        }
    }
}
