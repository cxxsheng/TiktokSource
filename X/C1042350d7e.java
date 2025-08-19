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
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.Constants;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.util.CommentDisplayHelper;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d7e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1042350d7e extends RecyclerView.ViewHolder implements InterfaceC1051880dN1 {
    public final CommentColorViewModel a;
    public LinearLayout b;
    public LinearLayout c;
    public LinearLayout d;
    public DmtLoadingLayout e;
    public DmtTextView f;
    public DmtTextView g;
    public ImageView h;
    public ImageView i;
    public ImageView j;
    public View k;
    public InterfaceC1051710dMk l;

    public final Context getContext() {
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    public final void h2() {
        ViewGroup.LayoutParams layoutParams;
        LinearLayout linearLayout = this.c;
        if (linearLayout != null) {
            layoutParams = linearLayout.getLayoutParams();
        } else {
            layoutParams = null;
        }
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.width = -1;
        marginLayoutParams.rightMargin = UnitUtils.dp2px(48.0d);
        LinearLayout linearLayout2 = this.c;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, marginLayoutParams);
        }
    }

    public final void i2() {
        ViewGroup.LayoutParams layoutParams;
        LinearLayout linearLayout = this.c;
        if (linearLayout != null) {
            layoutParams = linearLayout.getLayoutParams();
        } else {
            layoutParams = null;
        }
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.width = -2;
        marginLayoutParams.rightMargin = UnitUtils.dp2px(0.0d);
        LinearLayout linearLayout2 = this.c;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, marginLayoutParams);
        }
    }

    public final void j2() throws Resources.NotFoundException {
        Long lValueOf;
        int iLJFF;
        InterfaceC1051710dMk interfaceC1051710dMk = this.l;
        if (interfaceC1051710dMk == null) {
            return;
        }
        if (interfaceC1051710dMk.LIZLLL() <= interfaceC1051710dMk.LJ() && interfaceC1051710dMk.getButtonStatus() != 4) {
            LJLIIL(4);
            return;
        }
        int buttonStatus = interfaceC1051710dMk.getButtonStatus();
        if (this.itemView.getLayoutParams().height == 0 && buttonStatus != 4) {
            this.itemView.getLayoutParams().height = -2;
            this.itemView.requestLayout();
        }
        int buttonStatus2 = interfaceC1051710dMk.getButtonStatus();
        CharSequence text = null;
        if (buttonStatus2 != 0) {
            if (buttonStatus2 != 1) {
                if (buttonStatus2 != 2) {
                    if (buttonStatus2 != 3) {
                        if (buttonStatus2 == 4) {
                            this.itemView.getLayoutParams().height = 0;
                            this.itemView.requestLayout();
                        }
                    } else {
                        LinearLayout linearLayout = this.b;
                        if (linearLayout != null) {
                            linearLayout.setVisibility(8);
                        }
                        DmtLoadingLayout dmtLoadingLayout = this.e;
                        if (dmtLoadingLayout != null) {
                            dmtLoadingLayout.setVisibility(0);
                        }
                    }
                } else if (interfaceC1051710dMk.LJFF() <= interfaceC1051710dMk.LJ()) {
                    LJLIIL(4);
                } else {
                    LinearLayout linearLayout2 = this.b;
                    if (linearLayout2 != null) {
                        linearLayout2.setVisibility(0);
                    }
                    DmtLoadingLayout dmtLoadingLayout2 = this.e;
                    if (dmtLoadingLayout2 != null) {
                        dmtLoadingLayout2.setVisibility(8);
                    }
                    DmtTextView dmtTextView = this.f;
                    if (dmtTextView != null) {
                        dmtTextView.setText(R.string.__res_0x7f1175f4);
                    }
                    ImageView imageView = this.h;
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                    ImageView imageView2 = this.i;
                    if (imageView2 != null) {
                        imageView2.setVisibility(0);
                    }
                    h2();
                    LinearLayout linearLayout3 = this.d;
                    if (linearLayout3 != null) {
                        linearLayout3.setVisibility(8);
                    }
                }
            } else {
                LinearLayout linearLayout4 = this.b;
                if (linearLayout4 != null) {
                    linearLayout4.setVisibility(0);
                }
                DmtLoadingLayout dmtLoadingLayout3 = this.e;
                if (dmtLoadingLayout3 != null) {
                    dmtLoadingLayout3.setVisibility(8);
                }
                DmtTextView dmtTextView2 = this.f;
                if (dmtTextView2 != null) {
                    dmtTextView2.setText(R.string.__res_0x7f1175f7);
                }
                ImageView imageView3 = this.h;
                if (imageView3 != null) {
                    imageView3.setVisibility(0);
                }
                ImageView imageView4 = this.i;
                if (imageView4 != null) {
                    imageView4.setVisibility(8);
                }
                LinearLayout linearLayout5 = this.c;
                if (linearLayout5 != null) {
                    linearLayout5.setVisibility(0);
                }
                i2();
                InterfaceC1051710dMk interfaceC1051710dMk2 = this.l;
                if (!C0M0Z.LIZ && interfaceC1051710dMk2 != null && interfaceC1051710dMk2.LJFF() > 0 && interfaceC1051710dMk2.LJFF() <= interfaceC1051710dMk2.LJ() + 3) {
                    LinearLayout linearLayout6 = this.d;
                    if (linearLayout6 != null) {
                        linearLayout6.setVisibility(8);
                    }
                } else {
                    LinearLayout linearLayout7 = this.d;
                    if (linearLayout7 != null) {
                        linearLayout7.setVisibility(0);
                    }
                }
            }
        } else {
            LinearLayout linearLayout8 = this.b;
            if (linearLayout8 != null) {
                linearLayout8.setVisibility(0);
            }
            DmtLoadingLayout dmtLoadingLayout4 = this.e;
            if (dmtLoadingLayout4 != null) {
                dmtLoadingLayout4.setVisibility(8);
            }
            DmtTextView dmtTextView3 = this.f;
            if (dmtTextView3 != null) {
                String string = dmtTextView3.getResources().getString(R.string.__res_0x7f1175f5);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                Object[] objArr = new Object[1];
                InterfaceC1051710dMk interfaceC1051710dMk3 = this.l;
                if (interfaceC1051710dMk3 != null) {
                    long jLIZLLL = interfaceC1051710dMk3.LIZLLL();
                    InterfaceC1051710dMk interfaceC1051710dMk4 = this.l;
                    if (interfaceC1051710dMk4 != null) {
                        iLJFF = interfaceC1051710dMk4.LJFF();
                    } else {
                        iLJFF = 0;
                    }
                    lValueOf = Long.valueOf(jLIZLLL - iLJFF);
                } else {
                    lValueOf = null;
                }
                objArr[0] = CommentDisplayHelper.getDisplayCount(lValueOf);
                String str = String.format(string, Arrays.copyOf(objArr, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                dmtTextView3.setText(str);
            }
            ImageView imageView5 = this.h;
            if (imageView5 != null) {
                imageView5.setVisibility(0);
            }
            ImageView imageView6 = this.i;
            if (imageView6 != null) {
                imageView6.setVisibility(8);
            }
            LinearLayout linearLayout9 = this.c;
            if (linearLayout9 != null) {
                linearLayout9.setVisibility(0);
            }
            h2();
            LinearLayout linearLayout10 = this.d;
            if (linearLayout10 != null) {
                linearLayout10.setVisibility(8);
            }
        }
        DmtTextView dmtTextView4 = this.f;
        if (dmtTextView4 != null) {
            StringBuilder sb = StringBuilderCache.get();
            DmtTextView dmtTextView5 = this.f;
            if (dmtTextView5 != null) {
                text = dmtTextView5.getText();
            }
            sb.append((Object) text);
            sb.append("，按钮");
            dmtTextView4.setContentDescription(StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1051880dN1
    public final void LJLIIL(int i) throws Resources.NotFoundException {
        InterfaceC1051710dMk interfaceC1051710dMk = this.l;
        if (interfaceC1051710dMk != null) {
            interfaceC1051710dMk.LJII(i);
        }
        j2();
    }

    @Override // X.InterfaceC1051880dN1
    public final void LLLLZI(C1051680dMh c1051680dMh) throws Resources.NotFoundException {
        int i;
        ImageView imageView;
        if (c1051680dMh == null) {
            return;
        }
        this.l = c1051680dMh;
        j2();
        if (this.h != null) {
            CommentColorViewModel commentColorViewModel = this.a;
            if (commentColorViewModel != null && commentColorViewModel.al1()) {
                i = R.color.__res_0x7f060198;
            } else {
                CommentColorViewModel commentColorViewModel2 = this.a;
                if (commentColorViewModel2 != null && commentColorViewModel2.Zk1()) {
                    i = R.color.__res_0x7f060097;
                } else {
                    i = R.color.TextReverse3;
                }
            }
            if (this.itemView.getContext() != null && (imageView = this.h) != null) {
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                imageView.setImageDrawable(CommentColorUtil.LIZJ(R.drawable.__res_0x7f082acc, i, context));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1042350d7e(View view, final C644350P9a c644350P9a) {
        boolean z;
        int i;
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.itemView.getContext() instanceof FragmentActivity) {
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            this.a = C1041280d5v.LIZIZ((FragmentActivity) context);
        }
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        this.b = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ofz);
        this.c = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pp__res_0x7f0a689f);
        this.d = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pjp);
        this.e = (DmtLoadingLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.of0);
        this.f = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._255_res_0x7f0abd1a);
        this.g = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.d4__res_0x7f0a1f08);
        this.h = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lmd);
        this.i = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lmc);
        this.j = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lkq);
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.divider);
        DmtTextView dmtTextView = this.f;
        if (dmtTextView != null) {
            dmtTextView.setPadding(0, Constants.LJ, 0, Constants.LJFF);
        }
        DmtTextView dmtTextView2 = this.f;
        if (dmtTextView2 != null) {
            dmtTextView2.setTextSize(1, C1038500d1R.LIZIZ(13.0f));
        }
        DmtTextView dmtTextView3 = this.g;
        if (dmtTextView3 != null) {
            dmtTextView3.setTextSize(1, C1038500d1R.LIZIZ(13.0f));
        }
        i2();
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        LinearLayout linearLayout2 = this.c;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(linearLayout2, new AbstractC1033910cu2() { // from class: X.0d7f
                @Override // X.AbstractC1033910cu2
                public final void LIZLLL(View view2) {
                    List listLIZ;
                    Intrinsics.checkNotNullParameter(view2, "view");
                    InterfaceC1051710dMk interfaceC1051710dMk = this.a.l;
                    if (interfaceC1051710dMk != null && interfaceC1051710dMk.getButtonStatus() != 3) {
                        C644350P9a c644350P9a2 = c644350P9a;
                        C1042350d7e c1042350d7e = this.a;
                        InterfaceC1051710dMk interfaceC1051710dMk2 = c1042350d7e.l;
                        if (c644350P9a2 != null && (listLIZ = c644350P9a2.LIZ(InterfaceC1042380d7h.class)) != null && !listLIZ.isEmpty()) {
                            Iterator it = listLIZ.iterator();
                            while (it.hasNext()) {
                                ((InterfaceC1042380d7h) it.next()).LJIIZILJ(c1042350d7e, interfaceC1051710dMk2);
                            }
                        }
                    }
                }
            });
        }
        LinearLayout linearLayout3 = this.d;
        if (linearLayout3 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(linearLayout3, new AbstractC1033910cu2() { // from class: X.0d7g
                @Override // X.AbstractC1033910cu2
                public final void LIZLLL(View view2) {
                    List listLIZ;
                    Intrinsics.checkNotNullParameter(view2, "view");
                    InterfaceC1051710dMk interfaceC1051710dMk = this.a.l;
                    if (interfaceC1051710dMk != null && interfaceC1051710dMk.getButtonStatus() != 3) {
                        C644350P9a c644350P9a2 = c644350P9a;
                        C1042350d7e c1042350d7e = this.a;
                        InterfaceC1051710dMk interfaceC1051710dMk2 = c1042350d7e.l;
                        if (c644350P9a2 != null && (listLIZ = c644350P9a2.LIZ(InterfaceC1042380d7h.class)) != null && !listLIZ.isEmpty()) {
                            Iterator it = listLIZ.iterator();
                            while (it.hasNext()) {
                                ((InterfaceC1042380d7h) it.next()).LJIILIIL(c1042350d7e, interfaceC1051710dMk2);
                            }
                        }
                    }
                }
            });
        }
        DmtLoadingLayout dmtLoadingLayout = this.e;
        if (dmtLoadingLayout != null) {
            dmtLoadingLayout.setProgressBarInfo(UnitUtils.dp2px(28.0d));
        }
        CommentColorViewModel commentColorViewModel = this.a;
        if (commentColorViewModel != null && commentColorViewModel.al1()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = R.color.__res_0x7f060198;
        } else {
            CommentColorViewModel commentColorViewModel2 = this.a;
            if (commentColorViewModel2 != null && commentColorViewModel2.Zk1()) {
                i = R.color.__res_0x7f060097;
            } else {
                i = R.color.TextReverse3;
            }
        }
        CommentColorViewModel commentColorViewModel3 = this.a;
        if (commentColorViewModel3 != null) {
            ImageView imageView = this.h;
            if (imageView != null) {
                imageView.setImageDrawable(CommentColorUtil.tintDrawable(getContext(), R.drawable.__res_0x7f082acc, i, commentColorViewModel3.Yk1()));
            }
            ImageView imageView2 = this.i;
            if (imageView2 != null) {
                imageView2.setImageDrawable(CommentColorUtil.tintDrawable(getContext(), R.drawable.__res_0x7f082af6, i, commentColorViewModel3.Yk1()));
            }
            ImageView imageView3 = this.j;
            if (imageView3 != null) {
                imageView3.setImageDrawable(CommentColorUtil.tintDrawable(getContext(), R.drawable.__res_0x7f082af6, i, commentColorViewModel3.Yk1()));
            }
            DmtTextView dmtTextView4 = this.f;
            if (dmtTextView4 != null) {
                dmtTextView4.setTextColor(CommentColorUtil.LIZ(getContext(), R.color.__res_0x7f060198, commentColorViewModel3.Yk1()));
            }
            View view2 = this.k;
            if (view2 != null) {
                view2.setBackgroundColor(CommentColorUtil.LIZ(getContext(), R.color.__res_0x7f0600f2, commentColorViewModel3.Yk1()));
            }
            DmtTextView dmtTextView5 = this.g;
            if (dmtTextView5 != null) {
                dmtTextView5.setTextColor(CommentColorUtil.LIZ(getContext(), i, commentColorViewModel3.Yk1()));
            }
        }
    }
}
