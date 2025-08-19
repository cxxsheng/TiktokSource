package X;

import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.experiment.CommentAnchorNewArchUiExp;
import com.ss.android.ugc.aweme.comment.logger.CommentLoggerBuilder;
import com.ss.android.ugc.aweme.comment.services.header.CommentAnchorViewTag;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.emoji.utils.LoadParams;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0dbE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1060690dbE extends UIModule<C1060720dbH, C1060730dbI> implements InterfaceC1057980dWr {
    public final C1059250dYu e;
    public View f;
    public LinearLayout g;
    public RemoteImageView h;
    public DuxTextView i;
    public View j;
    public DuxTextView k;
    public DuxTextView l;

    /* renamed from: m, reason: collision with root package name */
    public DuxTextView f2873m;
    public View n;
    public DuxTextView o;
    public DuxImageView p;
    public ViewGroup q;
    public ViewGroup r;
    public ViewGroup s;

    /* renamed from: t, reason: collision with root package name */
    public View f2874t;
    public boolean u;

    @Override // X.InterfaceC1057980dWr
    public final int getHeight() {
        if (this.u) {
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 61, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // X.InterfaceC1038770d1s
    public final void JU(InterfaceC374110Ees interfaceC374110Ees) {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        int i;
        String str2;
        C1060720dbH s = (C1060720dbH) interfaceC374110Ees;
        Intrinsics.checkNotNullParameter(s, "s");
        int i2 = 8;
        if (s.LJII) {
            View view = this.f;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        View view2 = this.f;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        if (s.LJI) {
            this.u = true;
            LinearLayout linearLayout = this.g;
            if (linearLayout != null) {
                C1044620dBJ.LJJJLL(linearLayout, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            ViewGroup viewGroup = this.s;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
        } else {
            this.u = false;
            LinearLayout linearLayout2 = this.g;
            if (linearLayout2 != null) {
                C1044620dBJ.LJJJLL(linearLayout2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 61, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            ViewGroup viewGroup2 = this.s;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(0);
            }
        }
        String str3 = s.LIZIZ;
        if (str3 != null && str3.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        ViewUtils.LJIILL(!z, this.i);
        String str4 = s.LJFF;
        if (str4 != null && str4.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        ViewUtils.LJIILL(!z2, this.q);
        View view3 = this.j;
        if (view3 != null) {
            String str5 = s.LIZIZ;
            if (str5 != null && str5.length() != 0 && (str2 = s.LIZJ) != null && str2.length() != 0) {
                i = 0;
            } else {
                i = 8;
            }
            view3.setVisibility(i);
        }
        View view4 = this.n;
        if (view4 != null) {
            String str6 = s.LJ;
            if (str6 != null && str6.length() != 0 && (str = s.LJFF) != null && str.length() != 0) {
                i2 = 0;
            }
            view4.setVisibility(i2);
        }
        String str7 = s.LIZLLL;
        if (str7 != null && str7.length() != 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        ViewUtils.LJIILL(!z3, this.l);
        DuxTextView duxTextView = this.i;
        if (duxTextView != null) {
            duxTextView.setText(s.LIZIZ);
        }
        DuxTextView duxTextView2 = this.k;
        if (duxTextView2 != null) {
            duxTextView2.setText(s.LIZJ);
        }
        DuxTextView duxTextView3 = this.l;
        if (duxTextView3 != null) {
            duxTextView3.setText(s.LIZLLL);
        }
        DuxTextView duxTextView4 = this.f2873m;
        if (duxTextView4 != null) {
            duxTextView4.setText(s.LJ);
        }
        DuxTextView duxTextView5 = this.o;
        if (duxTextView5 != null) {
            duxTextView5.setText(s.LJFF);
        }
        CommentLoggerBuilder commentLoggerBuilderLIZIZ = C1053070dOw.LIZIZ("renderState");
        commentLoggerBuilderLIZIZ.LIZLLL = "CommentAnchorComponent";
        commentLoggerBuilderLIZIZ.LIZ(MiPushMessage.KEY_TITLE, s.LIZIZ);
        commentLoggerBuilderLIZIZ.LIZ("desc", s.LIZJ);
        commentLoggerBuilderLIZIZ.LIZ("suffix", s.LIZLLL);
        commentLoggerBuilderLIZIZ.LIZ("subDesc", s.LJ);
        commentLoggerBuilderLIZIZ.LIZ("funcDesc", s.LJFF);
        commentLoggerBuilderLIZIZ.LIZLLL();
        LoadParams.Builder builder = new LoadParams.Builder(this.h);
        String str8 = s.LIZ;
        LoadParams loadParams = builder.LIZIZ;
        loadParams.LIZJ = str8;
        loadParams.LJI = true;
        builder.LIZIZ.LJIIL = new BaseControllerListener<ImageInfo>() { // from class: X.0dbF
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str9, Throwable th) {
                CommentColorMode commentColorModeYk1;
                super.onFailure(str9, th);
                CommentColorViewModel commentColorViewModelLIZIZ = C1041280d5v.LIZIZ(this.LIZ.e.LIZ);
                if (commentColorViewModelLIZIZ == null || (commentColorModeYk1 = commentColorViewModelLIZIZ.Yk1()) == null) {
                    commentColorModeYk1 = CommentColorMode.MODE_LIGHT;
                }
                C1060690dbE c1060690dbE = this.LIZ;
                RemoteImageView remoteImageView = c1060690dbE.h;
                if (remoteImageView != null) {
                    remoteImageView.setImageDrawable(CommentColorUtil.tintDrawable(c1060690dbE.LJJ(), R.drawable.__res_0x7f082c84, R.color.TextSecondary, commentColorModeYk1));
                }
            }
        };
        C1883590z0U.LIZIZ(builder.LIZ());
        ViewUtils.LJIILL(false, this.f2874t);
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) throws Throwable {
        CommentColorMode commentColorModeYk1;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        if (!(rootView instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) rootView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d047b, viewGroup, false);
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        View view = this.f;
        if (view != null) {
            this.g = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d_8_res_0x7f0a2046);
            this.h = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d_7_res_0x7f0a2045);
            this.i = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d_b_res_0x7f0a204d);
            this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d_a_res_0x7f0a204c);
            this.k = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d_1_res_0x7f0a203f);
            this.l = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d___res_0x7f0a204b);
            this.f2873m = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d___res_0x7f0a204a);
            this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d___res_0x7f0a2049);
            this.o = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d_5_res_0x7f0a2043);
            this.p = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d_4_res_0x7f0a2042);
            this.q = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d_3_res_0x7f0a2041);
            this.r = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d_2_res_0x7f0a2040);
            this.s = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d___res_0x7f0a2048);
            this.f2874t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d_9_res_0x7f0a2047);
            CommentColorViewModel commentColorViewModelLIZIZ = C1041280d5v.LIZIZ(this.e.LIZ);
            if (commentColorViewModelLIZIZ == null || (commentColorModeYk1 = commentColorViewModelLIZIZ.Yk1()) == null) {
                commentColorModeYk1 = CommentColorMode.MODE_LIGHT;
            }
            RemoteImageView remoteImageView = this.h;
            if (remoteImageView != null) {
                remoteImageView.setImageDrawable(CommentColorUtil.tintDrawable(LJJ(), R.drawable.__res_0x7f082c84, R.color.TextSecondary, commentColorModeYk1));
            }
            DuxTextView duxTextView = this.i;
            if (duxTextView != null) {
                duxTextView.setTextColor(CommentColorUtil.LIZ(LJJ(), R.color.TextPrimary, commentColorModeYk1));
            }
            View view2 = this.j;
            if (view2 != null) {
                C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(view2);
                c1317904z0LIZ.LIZJ.setColor(CommentColorUtil.LIZ(LJJ(), R.color.__res_0x7f0600f2, commentColorModeYk1));
                c1317904z0LIZ.LIZJ();
            }
            DuxTextView duxTextView2 = this.k;
            if (duxTextView2 != null) {
                duxTextView2.setTextColor(CommentColorUtil.LIZ(LJJ(), R.color.TextPrimary, commentColorModeYk1));
            }
            DuxTextView duxTextView3 = this.l;
            if (duxTextView3 != null) {
                C1317904z0 c1317904z0LIZ2 = C1317804yz.LIZ(duxTextView3);
                c1317904z0LIZ2.LIZJ.setColor(CommentColorUtil.LIZ(LJJ(), R.color.BGInput, commentColorModeYk1));
                c1317904z0LIZ2.LIZJ.setCornerRadius(UnitUtils.dp2px(2.0d));
                c1317904z0LIZ2.LIZJ();
                duxTextView3.setTextColor(CommentColorUtil.LIZ(LJJ(), R.color.__res_0x7f060198, commentColorModeYk1));
            }
            DuxTextView duxTextView4 = this.f2873m;
            if (duxTextView4 != null) {
                duxTextView4.setTextColor(CommentColorUtil.LIZ(LJJ(), R.color.__res_0x7f060198, commentColorModeYk1));
            }
            View view3 = this.n;
            if (view3 != null) {
                C1317904z0 c1317904z0LIZ3 = C1317804yz.LIZ(view3);
                c1317904z0LIZ3.LIZJ.setColor(CommentColorUtil.LIZ(LJJ(), R.color.__res_0x7f060187, commentColorModeYk1));
                c1317904z0LIZ3.LIZJ.setCornerRadius(UnitUtils.dp2px(1.0d));
                c1317904z0LIZ3.LIZJ();
            }
            DuxTextView duxTextView5 = this.o;
            if (duxTextView5 != null) {
                duxTextView5.setTextColor(CommentColorUtil.LIZ(LJJ(), R.color.__res_0x7f060198, commentColorModeYk1));
            }
            DuxImageView duxImageView = this.p;
            if (duxImageView != null) {
                duxImageView.setImageDrawable(CommentColorUtil.tintDrawable(LJJ(), R.drawable.__res_0x7f082aec, R.color.__res_0x7f060187, commentColorModeYk1));
            }
            LJJIIJ(this.h, CommentAnchorViewTag.ICON);
            LJJIIJ(this.i, CommentAnchorViewTag.TITLE);
            LJJIIJ(this.k, CommentAnchorViewTag.DESC);
            LJJIIJ(this.l, CommentAnchorViewTag.SUFFIX);
            LJJIIJ(this.f2873m, CommentAnchorViewTag.SUB_DESC);
            LJJIIJ(this.q, CommentAnchorViewTag.FUNC_DESC);
            LJJIIJ(view, CommentAnchorViewTag.ROOT_VIEW);
            C1038500d1R.LIZJ(this.i, 15.0f);
            C1038500d1R.LIZJ(this.k, 15.0f);
            C1038500d1R.LIZJ(this.l, 10.0f);
            C1038500d1R.LIZJ(this.f2873m, 11.0f);
            C1038500d1R.LIZJ(this.o, 11.0f);
            if (((Boolean) CommentAnchorNewArchUiExp.LIZ.getValue()).booleanValue()) {
                DuxTextView duxTextView6 = this.i;
                if (duxTextView6 != null) {
                    duxTextView6.setMinHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, RangesKt___RangesKt.coerceAtMost(LargeFontModeService.LIZ().getSpecialFontScale(UGCMonitor.EVENT_COMMENT), 1.15f) * 21.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                DuxTextView duxTextView7 = this.k;
                if (duxTextView7 != null) {
                    duxTextView7.setMinHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, RangesKt___RangesKt.coerceAtMost(LargeFontModeService.LIZ().getSpecialFontScale(UGCMonitor.EVENT_COMMENT), 1.15f) * 21.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                DuxTextView duxTextView8 = this.f2873m;
                if (duxTextView8 != null) {
                    duxTextView8.setMinHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, RangesKt___RangesKt.coerceAtMost(LargeFontModeService.LIZ().getSpecialFontScale(UGCMonitor.EVENT_COMMENT), 1.15f) * 15.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                DuxTextView duxTextView9 = this.o;
                if (duxTextView9 != null) {
                    duxTextView9.setMinHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, RangesKt___RangesKt.coerceAtMost(LargeFontModeService.LIZ().getSpecialFontScale(UGCMonitor.EVENT_COMMENT), 1.15f) * 15.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                DuxTextView duxTextView10 = this.i;
                if (duxTextView10 != null) {
                    duxTextView10.setGravity(16);
                }
                DuxTextView duxTextView11 = this.k;
                if (duxTextView11 != null) {
                    duxTextView11.setGravity(16);
                }
                DuxTextView duxTextView12 = this.f2873m;
                if (duxTextView12 != null) {
                    duxTextView12.setGravity(16);
                }
                DuxTextView duxTextView13 = this.o;
                if (duxTextView13 != null) {
                    duxTextView13.setGravity(16);
                }
                View view4 = this.j;
                if (view4 != null) {
                    float f = 4;
                    ViewUtilsKt.LJII(view4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -1);
                }
                ViewGroup viewGroup2 = this.s;
                if (viewGroup2 != null) {
                    ViewUtilsKt.LJII(viewGroup2, -1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -1, -1);
                }
            }
        }
    }

    public final void LJJIIJ(View view, final CommentAnchorViewTag commentAnchorViewTag) {
        if (view == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new DebounceOnClickListener() { // from class: X.0dbP
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view2) {
                this.a.v6(new C1060770dbM(view2, commentAnchorViewTag));
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1060690dbE(C1059250dYu cmtContext, C1060730dbI viewModel) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.e = cmtContext;
        FragmentActivity fragmentActivity = cmtContext.LIZ;
        if (fragmentActivity != null) {
            C1056400dUJ.LIZLLL(InterfaceC1057980dWr.class, this, fragmentActivity);
        }
    }
}
