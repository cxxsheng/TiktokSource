package X;

import Y.ACListenerS61S0100000_24;
import Y.ATListenerS630S0100000_24;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Message;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.cmtmanager.qmodel.CmtModel;
import com.ss.android.ugc.aweme.comment.Constants;
import com.ss.android.ugc.aweme.comment.experiment.CommentListQualityOptExp;
import com.ss.android.ugc.aweme.comment.experiment.CommentReplyEarlyRequestConfig;
import com.ss.android.ugc.aweme.comment.experiment.CommentReplyTouchPreloadExp;
import com.ss.android.ugc.aweme.comment.logger.CommentLoggerBuilder;
import com.ss.android.ugc.aweme.comment.model.CommentReplyButtonStruct;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0d7Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1042300d7Z extends RecyclerView.ViewHolder implements InterfaceC1045940dDR {
    public final C644350P9a a;
    public final CommentColorViewModel b;
    public LinearLayout c;
    public LinearLayout d;
    public LinearLayout e;
    public DmtLoadingLayout f;
    public DmtTextView g;
    public DmtTextView h;
    public ImageView i;
    public ImageView j;
    public ImageView k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public CommentReplyButtonStruct f2840m;
    public final C1045850dDI n;
    public C1043750d9u o;
    public LifecycleOwner p;
    public final CmtModel q;
    public final HandlerC1042310d7a r;

    @Override // X.InterfaceC1045940dDR
    public final int getButtonStatus() {
        CommentReplyButtonStruct commentReplyButtonStruct = this.f2840m;
        if (commentReplyButtonStruct != null) {
            return commentReplyButtonStruct.LIZIZ();
        }
        return 0;
    }

    public final Context getContext() {
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    public final int j2() {
        if (C150500b6.LIZ == 1) {
            CommentColorViewModel commentColorViewModel = this.b;
            if (commentColorViewModel != null && commentColorViewModel.Zk1()) {
                return R.color.Secondary;
            }
            return R.color.__res_0x7f0601f4;
        }
        CommentColorViewModel commentColorViewModel2 = this.b;
        if (commentColorViewModel2 != null && commentColorViewModel2.al1()) {
            return R.color.__res_0x7f060198;
        }
        CommentColorViewModel commentColorViewModel3 = this.b;
        if (commentColorViewModel3 != null && commentColorViewModel3.Zk1()) {
            return R.color.__res_0x7f060097;
        }
        return R.color.TextReverse3;
    }

    public final void l2() {
        ViewGroup.LayoutParams layoutParams;
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            layoutParams = linearLayout.getLayoutParams();
        } else {
            layoutParams = null;
        }
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.width = -1;
        marginLayoutParams.rightMargin = UnitUtils.dp2px(48.0d);
        float f = 3;
        C1065250dia.LIZ(this.d, 0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        LinearLayout linearLayout2 = this.d;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, marginLayoutParams);
        }
    }

    public final void m2() {
        ViewGroup.LayoutParams layoutParams;
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            layoutParams = linearLayout.getLayoutParams();
        } else {
            layoutParams = null;
        }
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.width = -2;
        marginLayoutParams.rightMargin = UnitUtils.dp2px(0.0d);
        float f = 3;
        C1065250dia.LIZ(this.d, 0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        LinearLayout linearLayout2 = this.d;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, marginLayoutParams);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o2() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 783
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1042300d7Z.o2():void");
    }

    public static int k2(int i) {
        if (C150500b6.LIZ == 1) {
            return R.color.__res_0x7f0601f2;
        }
        return i;
    }

    @Override // X.InterfaceC1045940dDR
    public final void LJLIIL(int i) throws Resources.NotFoundException {
        CommentReplyButtonStruct commentReplyButtonStruct = this.f2840m;
        if (commentReplyButtonStruct != null) {
            commentReplyButtonStruct.LJIILLIIL(i);
        }
        o2();
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(com.ss.android.ugc.aweme.comment.model.CommentReplyButtonStruct r9) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1042300d7Z.h2(com.ss.android.ugc.aweme.comment.model.CommentReplyButtonStruct):void");
    }

    public final void i2(View view, CommentReplyButtonStruct commentReplyButtonStruct) {
        if (commentReplyButtonStruct == null) {
            return;
        }
        if (Intrinsics.areEqual(view, this.d)) {
            if (commentReplyButtonStruct.LIZIZ() == 0) {
                C1038260d13.LIZ(this.d, C1044620dBJ.LJJJJZ(R.string.__res_0x7f110915));
                return;
            } else if (commentReplyButtonStruct.LIZIZ() == 1) {
                C1038260d13.LIZ(this.d, C1044620dBJ.LJJJJZ(R.string.__res_0x7f110915));
                return;
            } else {
                if (commentReplyButtonStruct.LIZIZ() != 2) {
                    return;
                }
                C1038260d13.LIZ(this.d, C1044620dBJ.LJJJJZ(R.string.__res_0x7f110914));
                return;
            }
        }
        if (!Intrinsics.areEqual(view, this.e)) {
            return;
        }
        C1038260d13.LIZ(this.e, C1044620dBJ.LJJJJZ(R.string.__res_0x7f110914));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1042300d7Z(View view, C644350P9a c644350P9a) {
        Integer enable;
        DmtTextView dmtTextView;
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = c644350P9a;
        TransmitHandler transmitHandler = new TransmitHandler(this) { // from class: X.0d7a
            public final C1042300d7Z r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                Intrinsics.checkNotNullParameter(this, "holder");
                this.r = this;
            }

            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                CommentReplyButtonStruct commentReplyButtonStruct;
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    super.handleMessage(msg);
                    if (msg.what == 0 && (commentReplyButtonStruct = this.r.f2840m) != null && commentReplyButtonStruct.LIZIZ() == 3) {
                        C1042300d7Z c1042300d7Z = this.r;
                        LinearLayout linearLayout = c1042300d7Z.c;
                        if (linearLayout != null) {
                            linearLayout.setVisibility(8);
                        }
                        DmtLoadingLayout dmtLoadingLayout = c1042300d7Z.f;
                        if (dmtLoadingLayout != null) {
                            dmtLoadingLayout.setVisibility(0);
                        }
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "CommentReplyButtonViewHolder_<init>_handler");
        this.r = (HandlerC1042310d7a) transmitHandler;
        if (this.itemView.getContext() instanceof FragmentActivity) {
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            this.b = C1041280d5v.LIZIZ((FragmentActivity) context);
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            this.n = C1042830d8Q.LIZIZ((FragmentActivity) context2);
        }
        if (C1045080dC3.LIZ(this.itemView.getContext())) {
            Activity activity = ViewUtils.getActivity(this.itemView);
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            this.q = C0BMF.LIZ((FragmentActivity) activity);
        }
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        this.c = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ofz);
        this.d = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pp__res_0x7f0a689f);
        this.e = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pjp);
        this.f = (DmtLoadingLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.of0);
        this.g = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._255_res_0x7f0abd1a);
        this.h = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.d4__res_0x7f0a1f08);
        this.i = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lmd);
        this.j = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lmc);
        this.k = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lkq);
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.divider);
        if (C213900lK.LIZ == 1) {
            DmtTextView dmtTextView2 = this.g;
            if (dmtTextView2 != null) {
                dmtTextView2.setPadding(0, 0, 0, Constants.LIZJ);
            }
            DmtTextView dmtTextView3 = this.h;
            if (dmtTextView3 != null) {
                int paddingLeft = dmtTextView3.getPaddingLeft();
                int i = Constants.LIZLLL;
                dmtTextView3.setPadding(paddingLeft, i, dmtTextView3.getPaddingRight(), i);
            }
            LinearLayout linearLayout = this.c;
            if (linearLayout != null) {
                linearLayout.setPadding(linearLayout.getPaddingLeft(), linearLayout.getPaddingTop(), linearLayout.getPaddingRight(), Constants.LJII);
            }
        } else {
            DmtTextView dmtTextView4 = this.g;
            if (dmtTextView4 != null) {
                dmtTextView4.setPadding(0, Constants.LJ, 0, Constants.LJFF);
            }
        }
        DmtTextView dmtTextView5 = this.g;
        if (dmtTextView5 != null) {
            dmtTextView5.setTextSize(1, C1038500d1R.LIZIZ(13.0f));
        }
        DmtTextView dmtTextView6 = this.h;
        if (dmtTextView6 != null) {
            dmtTextView6.setTextSize(1, C1038500d1R.LIZIZ(13.0f));
        }
        if (C1038510d1S.LIZJ()) {
            int iLIZ = (int) ViewUtilsKt.LIZ(12 * RangesKt___RangesKt.coerceAtMost(LargeFontModeService.LIZ().getSpecialFontScale(UGCMonitor.EVENT_COMMENT), 1.3f));
            C1044620dBJ.LJJJLZIJ(iLIZ, iLIZ, this.i);
            C1044620dBJ.LJJJLZIJ(iLIZ, iLIZ, this.k);
            C1044620dBJ.LJJJLZIJ(iLIZ, iLIZ, this.j);
        }
        m2();
        LinearLayout linearLayout2 = this.e;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
        if (CommentListQualityOptExp.LIZIZ()) {
            LinearLayout linearLayout3 = this.d;
            if (linearLayout3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout3, new ACListenerS61S0100000_24(this, 21));
            }
            LinearLayout linearLayout4 = this.e;
            if (linearLayout4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout4, new ACListenerS61S0100000_24(this, 22));
            }
        } else {
            LinearLayout linearLayout5 = this.d;
            if (linearLayout5 != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(linearLayout5, new AbstractC1033910cu2() { // from class: X.0cu0
                    @Override // X.AbstractC1033910cu2
                    public final void LIZLLL(View view2) {
                        Intrinsics.checkNotNullParameter(view2, "view");
                        CommentReplyButtonStruct commentReplyButtonStruct = this.a.f2840m;
                        if (commentReplyButtonStruct != null && commentReplyButtonStruct.LIZIZ() != 3) {
                            C1042300d7Z c1042300d7Z = this.a;
                            c1042300d7Z.i2(c1042300d7Z.d, c1042300d7Z.f2840m);
                            C1042300d7Z c1042300d7Z2 = this.a;
                            C1039670d3K.LJIIJJI(c1042300d7Z2.a, c1042300d7Z2.f2840m, c1042300d7Z2);
                        }
                    }
                });
            }
            LinearLayout linearLayout6 = this.e;
            if (linearLayout6 != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(linearLayout6, new AbstractC1033910cu2() { // from class: X.0cu1
                    @Override // X.AbstractC1033910cu2
                    public final void LIZLLL(View view2) {
                        Intrinsics.checkNotNullParameter(view2, "view");
                        CommentReplyButtonStruct commentReplyButtonStruct = this.a.f2840m;
                        if (commentReplyButtonStruct != null && commentReplyButtonStruct.LIZIZ() != 3) {
                            C1042300d7Z c1042300d7Z = this.a;
                            c1042300d7Z.i2(c1042300d7Z.e, c1042300d7Z.f2840m);
                            C1042300d7Z c1042300d7Z2 = this.a;
                            C1039670d3K.LJIILIIL(c1042300d7Z2.a, c1042300d7Z2.f2840m, c1042300d7Z2);
                        }
                    }
                });
            }
        }
        CommentReplyEarlyRequestConfig commentReplyEarlyRequestConfig = (CommentReplyEarlyRequestConfig) CommentReplyTouchPreloadExp.LIZIZ.getValue();
        if (commentReplyEarlyRequestConfig != null && (enable = commentReplyEarlyRequestConfig.getEnable()) != null && enable.intValue() == 1 && (dmtTextView = this.g) != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(dmtTextView, new ATListenerS630S0100000_24(this, 10));
        }
        DmtLoadingLayout dmtLoadingLayout = this.f;
        if (dmtLoadingLayout != null) {
            dmtLoadingLayout.setProgressBarInfo(UnitUtils.dp2px(28.0d));
        }
        CommentColorViewModel commentColorViewModel = this.b;
        if (commentColorViewModel != null) {
            ImageView imageView = this.i;
            if (imageView != null) {
                imageView.setImageDrawable(CommentColorUtil.tintDrawable(getContext(), R.drawable.__res_0x7f082acc, k2(R.color.__res_0x7f060187), commentColorViewModel.Yk1()));
            }
            ImageView imageView2 = this.j;
            if (imageView2 != null) {
                imageView2.setImageDrawable(CommentColorUtil.tintDrawable(getContext(), R.drawable.__res_0x7f082af6, k2(R.color.__res_0x7f060187), commentColorViewModel.Yk1()));
            }
            ImageView imageView3 = this.k;
            if (imageView3 != null) {
                imageView3.setImageDrawable(CommentColorUtil.tintDrawable(getContext(), R.drawable.__res_0x7f082af6, k2(R.color.__res_0x7f060187), commentColorViewModel.Yk1()));
            }
            int iLIZ2 = CommentColorUtil.LIZ(getContext(), k2(R.color.__res_0x7f060198), commentColorViewModel.Yk1());
            DmtTextView dmtTextView7 = this.g;
            if (dmtTextView7 != null) {
                dmtTextView7.setTextColor(iLIZ2);
            }
            CommentLoggerBuilder commentLoggerBuilderLIZIZ = C1053070dOw.LIZIZ("CommentReplyButtonViewHolder mTvTitle color");
            commentLoggerBuilderLIZIZ.LIZ("mTvTitle color", String.valueOf(iLIZ2));
            commentLoggerBuilderLIZIZ.LIZ("colorMode", commentColorViewModel.Yk1().toString());
            commentLoggerBuilderLIZIZ.LIZLLL();
            if (C1042320d7b.LIZ()) {
                View view2 = this.l;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            } else {
                View view3 = this.l;
                if (view3 != null) {
                    view3.setBackgroundColor(CommentColorUtil.LIZ(getContext(), R.color.__res_0x7f0600f2, commentColorViewModel.Yk1()));
                }
            }
            DmtTextView dmtTextView8 = this.h;
            if (dmtTextView8 != null) {
                dmtTextView8.setTextColor(CommentColorUtil.LIZ(getContext(), k2(R.color.__res_0x7f060198), commentColorViewModel.Yk1()));
            }
        }
    }
}
