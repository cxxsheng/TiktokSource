package X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.Constants;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.util.CommentDisplayHelper;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dK5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1050060dK5 extends RecyclerView.ViewHolder implements InterfaceC1050150dKE {
    public final InterfaceC1050130dKC a;
    public CommentColorViewModel b;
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
    public C1050070dK6 f2855m;

    public final Context getContext() {
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    public final void h2() {
        LinearLayout linearLayout = this.d;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expandOrCollapseRegion");
            linearLayout = null;
        }
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.width = -1;
        marginLayoutParams.rightMargin = UnitUtils.dp2px(48.0d);
        LinearLayout linearLayout3 = this.d;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expandOrCollapseRegion");
        } else {
            linearLayout2 = linearLayout3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, marginLayoutParams);
    }

    public final void i2() {
        LinearLayout linearLayout = this.d;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expandOrCollapseRegion");
            linearLayout = null;
        }
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.width = -2;
        marginLayoutParams.rightMargin = UnitUtils.dp2px(0.0d);
        LinearLayout linearLayout3 = this.d;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expandOrCollapseRegion");
        } else {
            linearLayout2 = linearLayout3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, marginLayoutParams);
    }

    @Override // X.InterfaceC1050150dKE
    public final void LJJI(int i) throws Resources.NotFoundException {
        C1050070dK6 c1050070dK6 = this.f2855m;
        if (c1050070dK6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("struct");
            c1050070dK6 = null;
        }
        c1050070dK6.LIZIZ = i;
        j2(i);
    }

    @Override // X.InterfaceC1050150dKE
    public final void p0(C1050070dK6 struct) throws Resources.NotFoundException {
        int i;
        Intrinsics.checkNotNullParameter(struct, "struct");
        this.f2855m = struct;
        CommentColorViewModel commentColorViewModel = this.b;
        if (commentColorViewModel != null && commentColorViewModel.al1()) {
            i = R.color.__res_0x7f060198;
        } else {
            CommentColorViewModel commentColorViewModel2 = this.b;
            if (commentColorViewModel2 != null && commentColorViewModel2.Zk1()) {
                i = R.color.__res_0x7f060097;
            } else {
                i = R.color.TextReverse3;
            }
        }
        if (this.itemView.getContext() != null) {
            ImageView imageView = this.i;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imgExpand");
                imageView = null;
            }
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            imageView.setImageDrawable(CommentColorUtil.LIZJ(R.drawable.__res_0x7f082acc, i, context));
        }
        j2(struct.LIZIZ);
    }

    public final void j2(int i) throws Resources.NotFoundException {
        View view;
        View view2 = null;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && (view = this.itemView) != null) {
                            view.setVisibility(8);
                            return;
                        }
                        return;
                    }
                    View view3 = this.itemView;
                    if (view3 != null) {
                        view3.setVisibility(0);
                    }
                    LinearLayout linearLayout = this.c;
                    if (linearLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("layoutButton");
                        linearLayout = null;
                    }
                    linearLayout.setVisibility(8);
                    DmtLoadingLayout dmtLoadingLayout = this.f;
                    if (dmtLoadingLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("layoutLoading");
                    } else {
                        view2 = dmtLoadingLayout;
                    }
                    view2.setVisibility(0);
                    return;
                }
                View view4 = this.itemView;
                if (view4 != null) {
                    view4.setVisibility(0);
                }
                LinearLayout linearLayout2 = this.c;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layoutButton");
                    linearLayout2 = null;
                }
                linearLayout2.setVisibility(0);
                DmtLoadingLayout dmtLoadingLayout2 = this.f;
                if (dmtLoadingLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layoutLoading");
                    dmtLoadingLayout2 = null;
                }
                dmtLoadingLayout2.setVisibility(8);
                DmtTextView dmtTextView = this.g;
                if (dmtTextView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
                    dmtTextView = null;
                }
                dmtTextView.setText(R.string.__res_0x7f1175f4);
                ImageView imageView = this.i;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imgExpand");
                    imageView = null;
                }
                imageView.setVisibility(8);
                ImageView imageView2 = this.j;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imgCollapse");
                    imageView2 = null;
                }
                imageView2.setVisibility(0);
                h2();
                LinearLayout linearLayout3 = this.e;
                if (linearLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("collapseRegion");
                } else {
                    view2 = linearLayout3;
                }
                view2.setVisibility(8);
                return;
            }
            View view5 = this.itemView;
            if (view5 != null) {
                view5.setVisibility(0);
            }
            LinearLayout linearLayout4 = this.c;
            if (linearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutButton");
                linearLayout4 = null;
            }
            linearLayout4.setVisibility(0);
            DmtLoadingLayout dmtLoadingLayout3 = this.f;
            if (dmtLoadingLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutLoading");
                dmtLoadingLayout3 = null;
            }
            dmtLoadingLayout3.setVisibility(8);
            DmtTextView dmtTextView2 = this.g;
            if (dmtTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
                dmtTextView2 = null;
            }
            dmtTextView2.setText(R.string.__res_0x7f1175f7);
            ImageView imageView3 = this.i;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imgExpand");
                imageView3 = null;
            }
            imageView3.setVisibility(0);
            ImageView imageView4 = this.j;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imgCollapse");
                imageView4 = null;
            }
            imageView4.setVisibility(8);
            LinearLayout linearLayout5 = this.d;
            if (linearLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("expandOrCollapseRegion");
                linearLayout5 = null;
            }
            linearLayout5.setVisibility(0);
            i2();
            if (!C000F.LIZ) {
                C1050070dK6 c1050070dK6 = this.f2855m;
                if (c1050070dK6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("struct");
                    c1050070dK6 = null;
                }
                if (c1050070dK6.LIZLLL > 0) {
                    C1050070dK6 c1050070dK62 = this.f2855m;
                    if (c1050070dK62 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("struct");
                        c1050070dK62 = null;
                    }
                    int i2 = c1050070dK62.LIZLLL;
                    C1050070dK6 c1050070dK63 = this.f2855m;
                    if (c1050070dK63 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("struct");
                        c1050070dK63 = null;
                    }
                    if (i2 <= c1050070dK63.LJ + 3) {
                        LinearLayout linearLayout6 = this.e;
                        if (linearLayout6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("collapseRegion");
                        } else {
                            view2 = linearLayout6;
                        }
                        view2.setVisibility(8);
                        return;
                    }
                }
            }
            LinearLayout linearLayout7 = this.e;
            if (linearLayout7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("collapseRegion");
            } else {
                view2 = linearLayout7;
            }
            view2.setVisibility(0);
            return;
        }
        View view6 = this.itemView;
        if (view6 != null) {
            view6.setVisibility(0);
        }
        LinearLayout linearLayout8 = this.c;
        if (linearLayout8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutButton");
            linearLayout8 = null;
        }
        linearLayout8.setVisibility(0);
        DmtLoadingLayout dmtLoadingLayout4 = this.f;
        if (dmtLoadingLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutLoading");
            dmtLoadingLayout4 = null;
        }
        dmtLoadingLayout4.setVisibility(8);
        DmtTextView dmtTextView3 = this.g;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            dmtTextView3 = null;
        }
        String string = dmtTextView3.getResources().getString(R.string.__res_0x7f1175f5);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Object[] objArr = new Object[1];
        C1050070dK6 c1050070dK64 = this.f2855m;
        if (c1050070dK64 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("struct");
            c1050070dK64 = null;
        }
        long j = c1050070dK64.LIZJ;
        C1050070dK6 c1050070dK65 = this.f2855m;
        if (c1050070dK65 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("struct");
            c1050070dK65 = null;
        }
        objArr[0] = CommentDisplayHelper.getDisplayCount(Long.valueOf(j - c1050070dK65.LIZLLL));
        String str = String.format(string, Arrays.copyOf(objArr, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        dmtTextView3.setText(str);
        ImageView imageView5 = this.i;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imgExpand");
            imageView5 = null;
        }
        imageView5.setVisibility(0);
        ImageView imageView6 = this.j;
        if (imageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imgCollapse");
            imageView6 = null;
        }
        imageView6.setVisibility(8);
        LinearLayout linearLayout9 = this.d;
        if (linearLayout9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expandOrCollapseRegion");
            linearLayout9 = null;
        }
        linearLayout9.setVisibility(0);
        h2();
        LinearLayout linearLayout10 = this.e;
        if (linearLayout10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collapseRegion");
        } else {
            view2 = linearLayout10;
        }
        view2.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1050060dK5(View itemView, InterfaceC1050130dKC listener) {
        boolean z;
        int i;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ofz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pp__res_0x7f0a689f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pjp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.of0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = (DmtLoadingLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._255_res_0x7f0abd1a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.g = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.d4__res_0x7f0a1f08);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.h = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lmd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.i = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lmc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.j = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lkq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.k = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.divider);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        DmtTextView dmtTextView = this.g;
        LinearLayout linearLayout = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            dmtTextView = null;
        }
        dmtTextView.setPadding(0, Constants.LJ, 0, Constants.LJFF);
        DmtTextView dmtTextView2 = this.g;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            dmtTextView2 = null;
        }
        dmtTextView2.setTextSize(1, C1038500d1R.LIZIZ(13.0f));
        DmtTextView dmtTextView3 = this.h;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCollapse");
            dmtTextView3 = null;
        }
        dmtTextView3.setTextSize(1, C1038500d1R.LIZIZ(13.0f));
        i2();
        LinearLayout linearLayout2 = this.e;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collapseRegion");
            linearLayout2 = null;
        }
        linearLayout2.setVisibility(0);
        DmtLoadingLayout dmtLoadingLayout = this.f;
        if (dmtLoadingLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutLoading");
            dmtLoadingLayout = null;
        }
        dmtLoadingLayout.setProgressBarInfo(UnitUtils.dp2px(28.0d));
        if (this.itemView.getContext() instanceof FragmentActivity) {
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            this.b = C1041280d5v.LIZIZ((FragmentActivity) context);
        }
        CommentColorViewModel commentColorViewModel = this.b;
        if (commentColorViewModel != null && commentColorViewModel.al1()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = R.color.__res_0x7f060198;
        } else {
            CommentColorViewModel commentColorViewModel2 = this.b;
            if (commentColorViewModel2 != null && commentColorViewModel2.Zk1()) {
                i = R.color.__res_0x7f060097;
            } else {
                i = R.color.TextReverse3;
            }
        }
        CommentColorViewModel commentColorViewModel3 = this.b;
        if (commentColorViewModel3 != null) {
            ImageView imageView = this.i;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imgExpand");
                imageView = null;
            }
            imageView.setImageDrawable(CommentColorUtil.tintDrawable(getContext(), R.drawable.__res_0x7f082acc, i, commentColorViewModel3.Yk1()));
            ImageView imageView2 = this.j;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imgCollapse");
                imageView2 = null;
            }
            imageView2.setImageDrawable(CommentColorUtil.tintDrawable(getContext(), R.drawable.__res_0x7f082af6, i, commentColorViewModel3.Yk1()));
            ImageView imageView3 = this.k;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightImgCollapse");
                imageView3 = null;
            }
            imageView3.setImageDrawable(CommentColorUtil.tintDrawable(getContext(), R.drawable.__res_0x7f082af6, i, commentColorViewModel3.Yk1()));
            DmtTextView dmtTextView4 = this.g;
            if (dmtTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
                dmtTextView4 = null;
            }
            dmtTextView4.setTextColor(CommentColorUtil.LIZ(getContext(), R.color.__res_0x7f060198, commentColorViewModel3.Yk1()));
            View view = this.l;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("divider");
                view = null;
            }
            view.setBackgroundColor(CommentColorUtil.LIZ(getContext(), R.color.__res_0x7f0600f2, commentColorViewModel3.Yk1()));
            DmtTextView dmtTextView5 = this.h;
            if (dmtTextView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCollapse");
                dmtTextView5 = null;
            }
            dmtTextView5.setTextColor(CommentColorUtil.LIZ(getContext(), i, commentColorViewModel3.Yk1()));
        }
        LinearLayout linearLayout3 = this.d;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expandOrCollapseRegion");
            linearLayout3 = null;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(linearLayout3, new AbstractC1033910cu2() { // from class: X.0dK7
            @Override // X.AbstractC1033910cu2
            public final void LIZLLL(View view2) {
                Intrinsics.checkNotNullParameter(view2, "view");
                C1050070dK6 c1050070dK6 = this.a.f2855m;
                C1050070dK6 c1050070dK62 = null;
                if (c1050070dK6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("struct");
                    c1050070dK6 = null;
                }
                if (c1050070dK6.LIZIZ != 3) {
                    C1050070dK6 c1050070dK63 = this.a.f2855m;
                    if (c1050070dK63 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("struct");
                        c1050070dK63 = null;
                    }
                    if (c1050070dK63.LIZIZ == 2) {
                        C1050060dK5 c1050060dK5 = this.a;
                        InterfaceC1050130dKC interfaceC1050130dKC = c1050060dK5.a;
                        C1050070dK6 c1050070dK64 = c1050060dK5.f2855m;
                        if (c1050070dK64 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("struct");
                        } else {
                            c1050070dK62 = c1050070dK64;
                        }
                        interfaceC1050130dKC.LIZ(c1050070dK62, this.a);
                        return;
                    }
                    C1050060dK5 c1050060dK52 = this.a;
                    InterfaceC1050130dKC interfaceC1050130dKC2 = c1050060dK52.a;
                    C1050070dK6 c1050070dK65 = c1050060dK52.f2855m;
                    if (c1050070dK65 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("struct");
                    } else {
                        c1050070dK62 = c1050070dK65;
                    }
                    interfaceC1050130dKC2.LIZIZ(c1050070dK62, this.a);
                }
            }
        });
        LinearLayout linearLayout4 = this.e;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collapseRegion");
        } else {
            linearLayout = linearLayout4;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(linearLayout, new AbstractC1033910cu2() { // from class: X.0dK8
            @Override // X.AbstractC1033910cu2
            public final void LIZLLL(View view2) {
                Intrinsics.checkNotNullParameter(view2, "view");
                C1050070dK6 c1050070dK6 = this.a.f2855m;
                C1050070dK6 c1050070dK62 = null;
                if (c1050070dK6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("struct");
                    c1050070dK6 = null;
                }
                if (c1050070dK6.LIZIZ != 3) {
                    C1050060dK5 c1050060dK5 = this.a;
                    InterfaceC1050130dKC interfaceC1050130dKC = c1050060dK5.a;
                    C1050070dK6 c1050070dK63 = c1050060dK5.f2855m;
                    if (c1050070dK63 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("struct");
                    } else {
                        c1050070dK62 = c1050070dK63;
                    }
                    interfaceC1050130dKC.LIZ(c1050070dK62, this.a);
                }
            }
        });
    }
}
