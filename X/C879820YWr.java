package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchMobParam;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YWr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C879820YWr extends AbsSearchViewHolder implements ICommonSearchViewHolder {
    public static final /* synthetic */ int y = 0;
    public final Fragment h;
    public final Integer i;
    public final View j;
    public final DmtTextView k;
    public final DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public final LinearLayout f2605m;
    public final ViewGroup n;
    public final ViewGroup o;
    public final TextView p;
    public final LinearLayout q;
    public final TextView r;
    public final ViewGroup s;

    /* renamed from: t, reason: collision with root package name */
    public final TextView f2606t;
    public final View u;
    public final View v;
    public final ViewGroup w;
    public boolean x;

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    public boolean LLLLLLZZ(String str) {
        return true;
    }

    @Override // X.InterfaceC891790Yru
    public void onViewAttachedToWindow() {
    }

    @Override // X.InterfaceC891790Yru
    public void onViewDetachedFromWindow() {
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder, X.InterfaceC890150YpG
    public void setMobParam(ECSearchMobParam param, ECSearchParam eCSearchParam) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    public Fragment getFragment() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    public final void onAdapterViewRecycled() {
        ICommonSearchViewHolder.DefaultImpls.onAdapterViewRecycled(this);
    }

    public final int t2(int i) {
        try {
            if (this.i != null) {
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                return C1184560gp1.LIZIZ(context, i, this.i.intValue(), false);
            }
            return C879860YWv.LIZ(i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.sea116", "wrarea1col", "java/lang/Exception", ProfileManager.VERSION);
            return C879860YWv.LIZ(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:143:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0122 A[PHI: r4
      0x0122: PHI (r4v7 java.lang.Float) = (r4v6 java.lang.Float), (r4v9 java.lang.Float), (r4v9 java.lang.Float) binds: [B:61:0x011e, B:22:0x0098, B:24:0x009e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s2(final com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r13) {
        /*
            Method dump skipped, instructions count: 765
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C879820YWr.s2(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity):void");
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    public void LJLZ(String layoutType, int i, SearchAggregateCommodity commodity) {
        Function3<? super C890440Ypj, ? super SearchAggregateCommodity, ? super Integer, ItemMobParam> function3;
        ItemMobParam itemMobParamInvoke;
        Intrinsics.checkNotNullParameter(commodity, "commodity");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        C890440Ypj c890440YpjLIZ = C879680YWd.LIZ(getFragment());
        if (c890440YpjLIZ != null && (function3 = c890440YpjLIZ.l) != null && (itemMobParamInvoke = function3.invoke(c890440YpjLIZ, commodity, Integer.valueOf(i))) != null) {
            LJJII(itemMobParamInvoke);
        }
        this.x = true;
        s2(commodity);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C879820YWr(View itemView, Fragment fragment, Integer num) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.h = fragment;
        this.i = num;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.divider);
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.b2k);
        this.k = dmtTextView;
        DmtTextView dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vfc);
        this.l = dmtTextView2;
        this.f2605m = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.io4);
        this.n = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0b8_res_0x7f0aabba);
        this.o = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.opn);
        this.p = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lo__res_0x7f0a4f36);
        this.q = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.op6);
        this.r = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.op5);
        this.s = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.r92);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qwi);
        this.f2606t = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vly);
        this.u = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vmr);
        this.v = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.w = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.taw);
        Unit unit = null;
        if (num != null && num.intValue() == 16) {
            try {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f0617b6));
                dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f0617d2));
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f0617c4));
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f0617ca));
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f0617b6));
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f0617b6));
                    unit = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(unit);
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.hol.opt.sea116", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        try {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f0600f2));
            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f060198));
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.TextPrimary));
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f060187));
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f0600f2));
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f0600f2));
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.d.com5.hol.opt.sea116", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
    }
}
