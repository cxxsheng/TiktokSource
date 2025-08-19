package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.tools.beauty.adapter.BeautyListSwitchHolder;
import com.ss.android.ugc.aweme.tools.beauty.api.config.BeautyListViewConfig;
import com.ss.android.ugc.aweme.tools.beauty.views.BeautyResourceImageTextView;
import com.ss.android.ugc.aweme.views.CircleDraweeView;
import com.ss.android.ugc.tools.view.style.StyleRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS966S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ldo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1369810ldo extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final C1393100mFN a;
    public final RecyclerView b;
    public final List<C1369880ldv> c;
    public final ArrayList<ComposerBeauty> d;
    public Function2<? super ComposerBeauty, ? super Integer, Unit> e;
    public Function3<? super String, ? super Boolean, ? super String, Unit> f;
    public Function1<? super String, Boolean> g;
    public boolean h;
    public boolean i;
    public Function0<Unit> j;
    public Function2<? super String, ? super Boolean, Unit> k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Function1<? super String, String> f3281m;
    public final BeautyListViewConfig n;
    public final Function2<ComposerBeauty, Integer, Unit> o;
    public final Function2<ComposerBeauty, Integer, Unit> p;
    public final Function2<String, Boolean, Unit> q;
    public final Function1<Boolean, Unit> r;
    public final Function2<String, Boolean, Unit> s;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return ((C1369880ldv) ((ArrayList) this.c).get(i)).LIZ;
    }

    public final void LLLLIL(ComposerBeauty composerBeauty) {
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        Iterator it = ((ArrayList) this.c).iterator();
        int i = 0;
        while (it.hasNext()) {
            C1369880ldv c1369880ldv = (C1369880ldv) it.next();
            if ((c1369880ldv instanceof C1369830ldq) && Intrinsics.areEqual(((C1369830ldq) c1369880ldv).LIZIZ, composerBeauty)) {
                if (i >= 0 && i < ((ArrayList) this.c).size()) {
                    notifyItemChanged(i);
                    return;
                }
                return;
            }
            i++;
        }
    }

    public final void LLLLLIL(boolean z) {
        this.h = z;
        if (!this.n.LJIILLIIL) {
            return;
        }
        for (C1369880ldv c1369880ldv : this.c) {
            if (c1369880ldv instanceof C1369850lds) {
                ((C1369850lds) c1369880ldv).LIZJ = z;
            } else if (c1369880ldv instanceof C1369830ldq) {
                ((C1369830ldq) c1369880ldv).LIZJ = z;
            }
        }
    }

    public final void LLLLL(String categoryId, boolean z) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        this.l = z;
        for (C1369880ldv c1369880ldv : this.c) {
            if (c1369880ldv instanceof C1369860ldt) {
                C1369860ldt c1369860ldt = (C1369860ldt) c1369880ldv;
                c1369860ldt.LIZJ = z;
                if (categoryId.length() > 0) {
                    c1369860ldt.getClass();
                    c1369860ldt.LIZIZ = categoryId;
                }
            }
        }
    }

    public C1369810ldo(C1393100mFN panelConfig, StyleRecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(panelConfig, "panelConfig");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.a = panelConfig;
        this.b = recyclerView;
        this.c = new ArrayList();
        this.d = new ArrayList<>();
        this.h = true;
        this.n = panelConfig.LJ;
        this.o = new ALambdaS966S0100000_29(this, 35);
        this.p = new ALambdaS966S0100000_29(this, 33);
        this.q = new ALambdaS966S0100000_29(this, 36);
        this.r = new ALambdaS913S0100000_29(this, 578);
        this.s = new ALambdaS966S0100000_29(this, 34);
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x0315  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r13, int r14) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 822
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1369810ldo.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        int i2 = C1366600lYd.i;
                        BeautyListViewConfig config = this.n;
                        Intrinsics.checkNotNullParameter(config, "config");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d02cc, parent, false);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        BeautyResourceImageTextView beautyResourceImageTextViewLIZ = C1369090lce.LIZ(config, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(beautyResourceImageTextViewLIZ, new ViewGroup.LayoutParams(-2, -2));
                        beautyResourceImageTextViewLIZ.setId(R.id.mgb);
                        SceneContextHookUtil.setViewInvokePoint(beautyResourceImageTextViewLIZ, "com.ss.android.ugc.aweme.tools.beauty.adapter.BeautyListViewHolder$Companion.create()");
                        CircleDraweeView imageView = beautyResourceImageTextViewLIZ.getImageView();
                        Context context = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        imageView.setBackground(C1369090lce.LIZIZ(config.LJ, config.LIZLLL, context));
                        TextView textView = beautyResourceImageTextViewLIZ.getTextView();
                        if (textView != null) {
                            textView.setTextSize(1, config.LIZ);
                        }
                        ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.i0j)).addView(beautyResourceImageTextViewLIZ, 0);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mgd).setBackgroundResource(config.LJIIJJI);
                        C1366600lYd c1366600lYd = new C1366600lYd(config, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        c1366600lYd.h = this.o;
                        return c1366600lYd;
                    }
                    int i3 = C1366620lYf.l;
                    BeautyListViewConfig config2 = this.n;
                    Intrinsics.checkNotNullParameter(config2, "config");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d02ce, parent, false);
                    int i4 = C1366600lYd.i;
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    BeautyResourceImageTextView beautyResourceImageTextViewLIZ2 = C1369090lce.LIZ(config2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(beautyResourceImageTextViewLIZ2, new ViewGroup.LayoutParams(-2, -2));
                    beautyResourceImageTextViewLIZ2.setId(R.id.mgb);
                    SceneContextHookUtil.setViewInvokePoint(beautyResourceImageTextViewLIZ2, "com.ss.android.ugc.aweme.tools.beauty.adapter.BeautyModeResetViewHolder$Companion.create()");
                    CircleDraweeView imageView2 = beautyResourceImageTextViewLIZ2.getImageView();
                    Context context2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    imageView2.setBackground(C1369090lce.LIZIZ(config2.LJ, config2.LIZLLL, context2));
                    beautyResourceImageTextViewLIZ2.getImageView().setActualImageResource(R.drawable.__res_0x7f082647);
                    TextView textView2 = beautyResourceImageTextViewLIZ2.getTextView();
                    if (textView2 != null) {
                        textView2.setTextSize(1, config2.LIZ);
                    }
                    TextView textView3 = beautyResourceImageTextViewLIZ2.getTextView();
                    if (textView3 != null) {
                        textView3.setText(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2.getContext().getResources().getString(R.string.__res_0x7f11766e));
                    }
                    ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.i0j)).addView(beautyResourceImageTextViewLIZ2, 0);
                    C1366620lYf c1366620lYf = new C1366620lYf(config2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    c1366620lYf.k = this.r;
                    return c1366620lYf;
                }
                int i5 = C1366630lYg.l;
                BeautyListViewConfig config3 = this.n;
                Intrinsics.checkNotNullParameter(config3, "config");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d02cd, parent, false);
                int i6 = C1366600lYd.i;
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                BeautyResourceImageTextView beautyResourceImageTextViewLIZ3 = C1369090lce.LIZ(config3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(beautyResourceImageTextViewLIZ3, new ViewGroup.LayoutParams(-2, -2));
                beautyResourceImageTextViewLIZ3.setId(R.id.mgb);
                SceneContextHookUtil.setViewInvokePoint(beautyResourceImageTextViewLIZ3, "com.ss.android.ugc.aweme.tools.beauty.adapter.BeautyListNoneViewHolder$Companion.create()");
                CircleDraweeView imageView3 = beautyResourceImageTextViewLIZ3.getImageView();
                Context context3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                imageView3.setBackground(C1369090lce.LIZIZ(config3.LJ, config3.LIZLLL, context3));
                beautyResourceImageTextViewLIZ3.getImageView().setActualImageResource(R.drawable.__res_0x7f082646);
                TextView textView4 = beautyResourceImageTextViewLIZ3.getTextView();
                if (textView4 != null) {
                    textView4.setTextSize(1, config3.LIZ);
                }
                TextView textView5 = beautyResourceImageTextViewLIZ3.getTextView();
                if (textView5 != null) {
                    textView5.setText(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3.getContext().getResources().getString(R.string.__res_0x7f11635a));
                }
                ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, R.id.i0j)).addView(beautyResourceImageTextViewLIZ3, 0);
                C1366630lYg c1366630lYg = new C1366630lYg(config3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                c1366630lYg.k = this.s;
                return c1366630lYg;
            }
            int i7 = C1366640lYh.f3272m;
            BeautyListViewConfig config4 = this.n;
            Intrinsics.checkNotNullParameter(config4, "config");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d02cc, parent, false);
            int i8 = C1366600lYd.i;
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
            BeautyResourceImageTextView beautyResourceImageTextViewLIZ4 = C1369090lce.LIZ(config4, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(beautyResourceImageTextViewLIZ4, new ViewGroup.LayoutParams(-2, -2));
            beautyResourceImageTextViewLIZ4.setId(R.id.mgb);
            SceneContextHookUtil.setViewInvokePoint(beautyResourceImageTextViewLIZ4, "com.ss.android.ugc.aweme.tools.beauty.adapter.BeautyListModeViewHolder$Companion.create()");
            CircleDraweeView imageView4 = beautyResourceImageTextViewLIZ4.getImageView();
            Context context4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            imageView4.setBackground(C1369090lce.LIZIZ(config4.LJ, config4.LIZLLL, context4));
            TextView textView6 = beautyResourceImageTextViewLIZ4.getTextView();
            if (textView6 != null) {
                textView6.setTextSize(1, config4.LIZ);
            }
            ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, R.id.i0j)).addView(beautyResourceImageTextViewLIZ4, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, R.id.mgd).setBackgroundResource(config4.LJIIJJI);
            C1366640lYh c1366640lYh = new C1366640lYh(config4, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
            c1366640lYh.l = this.p;
            return c1366640lYh;
        }
        int i9 = BeautyListSwitchHolder.j;
        BeautyListViewConfig config5 = this.n;
        Intrinsics.checkNotNullParameter(config5, "config");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d02cf, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
        BeautyListSwitchHolder beautyListSwitchHolder = new BeautyListSwitchHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, this, config5);
        beautyListSwitchHolder.f = this.q;
        return beautyListSwitchHolder;
    }

    public static void LLLLJI(C1369810ldo c1369810ldo, List beautyBeans, boolean z, boolean z2, boolean z3, int i) {
        ComposerBeauty composerBeauty;
        String strInvoke;
        ComposerBeauty composerBeauty2;
        boolean zBooleanValue;
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        if ((i & 8) != 0) {
            z3 = false;
        }
        c1369810ldo.getClass();
        Intrinsics.checkNotNullParameter(beautyBeans, "beautyBeans");
        c1369810ldo.d.clear();
        c1369810ldo.d.addAll(beautyBeans);
        ((ArrayList) c1369810ldo.c).clear();
        c1369810ldo.h = true;
        if (c1369810ldo.n.LJIILLIIL && (composerBeauty2 = (ComposerBeauty) CollectionsKt___CollectionsKt.firstOrNull(beautyBeans)) != null && !C1393170mFU.LJFF(composerBeauty2) && composerBeauty2.getCategoryExtra() != null && composerBeauty2.getCategoryExtra().getShowSwitch()) {
            Function1<? super String, Boolean> function1 = c1369810ldo.g;
            if (function1 != null) {
                zBooleanValue = function1.invoke(composerBeauty2.getCategoryId()).booleanValue();
            } else {
                zBooleanValue = c1369810ldo.a.LJIIIZ;
            }
            c1369810ldo.h = zBooleanValue;
            ((ArrayList) c1369810ldo.c).add(0, new C1369850lds(composerBeauty2.getCategoryId(), c1369810ldo.h));
        }
        if (c1369810ldo.n.LJIIZILJ && (composerBeauty = (ComposerBeauty) CollectionsKt___CollectionsKt.firstOrNull(beautyBeans)) != null && composerBeauty.getCategoryExtra() != null && composerBeauty.isBeautyMode()) {
            List<C1369880ldv> list = c1369810ldo.c;
            Function1<? super String, String> function12 = c1369810ldo.f3281m;
            if (function12 == null || (strInvoke = function12.invoke(composerBeauty.getCategoryId())) == null) {
                strInvoke = "";
            }
            ((ArrayList) list).add(0, new C1369860ldt(strInvoke, z3));
        }
        if (z && CollectionsKt___CollectionsKt.firstOrNull(beautyBeans) != null) {
            ((ArrayList) c1369810ldo.c).add(0, new C1369870ldu(z2));
        }
        Iterator it = beautyBeans.iterator();
        while (it.hasNext()) {
            ComposerBeauty composerBeauty3 = (ComposerBeauty) it.next();
            if (composerBeauty3.isBeautyMode()) {
                ((ArrayList) c1369810ldo.c).add(new C1369840ldr(composerBeauty3));
            } else {
                ((ArrayList) c1369810ldo.c).add(new C1369830ldq(composerBeauty3, c1369810ldo.h));
            }
        }
        c1369810ldo.notifyDataSetChanged();
    }
}
