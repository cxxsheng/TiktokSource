package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.FilterData;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0xsp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1840400xsp {
    public final ContactParams LIZ;
    public final InterfaceC1840960xtj LIZIZ;
    public int LIZJ;
    public final List<FilterData> LIZLLL;
    public RecyclerView LJ;
    public final Map<FilterData.Key, Pair<Integer, Integer>> LJFF;
    public final C1841070xtu LJI;

    public C1840400xsp(Context context, ContactParams contactParams, C1840440xst filterCallback) {
        C1839730xrk c1839730xrk;
        Function1<? super List<FilterData>, Unit> function1;
        C1839730xrk c1839730xrk2;
        C1839730xrk c1839730xrk3;
        List<FilterData> list;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(filterCallback, "filterCallback");
        this.LIZ = contactParams;
        this.LIZIZ = filterCallback;
        this.LIZLLL = (contactParams == null || (c1839730xrk3 = contactParams.LJII) == null || (list = c1839730xrk3.LIZ) == null) ? new ArrayList<>() : list;
        this.LJFF = new LinkedHashMap();
        C1841070xtu c1841070xtu = new C1841070xtu(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1841070xtu, new ViewGroup.LayoutParams(-1, -2));
        float f = 8;
        c1841070xtu.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        final List arrayList = (contactParams == null || (c1839730xrk2 = contactParams.LJII) == null || (arrayList = c1839730xrk2.LIZ) == null) ? new ArrayList() : arrayList;
        c1841070xtu.setAdapter(new AbstractC1840760xtP<FilterData>(arrayList) { // from class: X.0xss
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(arrayList);
                Intrinsics.checkNotNullParameter(arrayList, "data");
            }

            @Override // X.AbstractC1840760xtP
            public final void LIZIZ(View view) {
                TextView textView;
                Intrinsics.checkNotNullParameter(view, "view");
                if ((view instanceof AppCompatTextView) && (textView = (TextView) view) != null) {
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.TextPrimary));
                    ViewExtensionFunctionsKt.setBold(textView, true, false);
                }
            }

            @Override // X.AbstractC1840760xtP
            public final void LIZJ(View view) {
                TextView textView;
                Intrinsics.checkNotNullParameter(view, "view");
                if ((view instanceof AppCompatTextView) && (textView = (TextView) view) != null) {
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f060198));
                    ViewExtensionFunctionsKt.setBold(textView, false, false);
                }
            }

            @Override // X.AbstractC1840760xtP
            public final AppCompatTextView LIZ(C1841070xtu parent, int i, Object obj) {
                FilterData t2 = (FilterData) obj;
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(t2, "t");
                AppCompatTextView appCompatTextView = new AppCompatTextView(parent.getContext());
                appCompatTextView.setText(t2.LIZIZ);
                appCompatTextView.setTextSize(12.0f);
                int iDip2Px = (int) UIUtils.dip2Px(appCompatTextView.getContext(), 6.0f);
                int iDip2Px2 = (int) UIUtils.dip2Px(appCompatTextView.getContext(), 8.0f);
                appCompatTextView.setPadding(iDip2Px2, iDip2Px, iDip2Px2, iDip2Px);
                appCompatTextView.setBackgroundResource(R.drawable.im_contact_picker_filter_button);
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
                marginLayoutParams.setMarginStart((int) UIUtils.dip2Px(appCompatTextView.getContext(), 8.0f));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatTextView, marginLayoutParams);
                LIZJ(appCompatTextView);
                return appCompatTextView;
            }
        });
        if (contactParams != null && (c1839730xrk = contactParams.LJII) != null && (function1 = c1839730xrk.LIZJ) != null) {
            function1.invoke(arrayList);
        }
        int i = this.LIZJ;
        LinearLayout linearLayout = c1841070xtu.d;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("innerLayout");
            linearLayout = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout, i);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setSelected(false);
            c1841070xtu.LIZ(i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
        }
        c1841070xtu.setOnTagClickListener(new InterfaceC1840990xtm() { // from class: X.0xsq
            @Override // X.InterfaceC1840990xtm
            public final void LIZ(C1841070xtu parent, View view, int i2) {
                C1839730xrk c1839730xrk4;
                Function1<? super FilterData, Unit> function12;
                LinearLayoutManager linearLayoutManager;
                int top;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                C1840400xsp c1840400xsp = this.LIZ;
                int i3 = c1840400xsp.LIZJ;
                c1840400xsp.LIZJ = i2;
                FilterData filterData = (FilterData) CollectionsKt___CollectionsKt.getOrNull(c1840400xsp.LIZLLL, i3);
                C1840400xsp c1840400xsp2 = this.LIZ;
                FilterData filterData2 = (FilterData) CollectionsKt___CollectionsKt.getOrNull(c1840400xsp2.LIZLLL, c1840400xsp2.LIZJ);
                if (filterData != null && filterData2 != null && !Intrinsics.areEqual(filterData, filterData2)) {
                    RecyclerView recyclerView = this.LIZ.LJ;
                    if (recyclerView != null) {
                        recyclerView.stopScroll();
                    }
                    RecyclerView recyclerView2 = this.LIZ.LJ;
                    RecyclerView.LayoutManager layoutManager = null;
                    if (recyclerView2 != null) {
                        layoutManager = recyclerView2.getLayoutManager();
                    }
                    if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                        C1840400xsp c1840400xsp3 = this.LIZ;
                        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(linearLayoutManager.findFirstVisibleItemPosition(), 0);
                        RecyclerView recyclerView3 = c1840400xsp3.LJ;
                        if (recyclerView3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView3, 0)) != null) {
                            top = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getTop();
                        } else {
                            top = 0;
                        }
                        c1840400xsp3.LJFF.put(filterData.LIZ, TuplesKt.to(Integer.valueOf(iCoerceAtLeast), Integer.valueOf(top)));
                        if (((LinkedHashMap) c1840400xsp3.LJFF).get(filterData2.LIZ) == null) {
                            linearLayoutManager.scrollToPositionWithOffset(0, 0);
                        }
                    }
                    ContactParams contactParams2 = this.LIZ.LIZ;
                    if (contactParams2 != null && (c1839730xrk4 = contactParams2.LJII) != null && (function12 = c1839730xrk4.LIZLLL) != null) {
                        function12.invoke(filterData2);
                    }
                    this.LIZ.LIZIZ.LIZ(filterData, filterData2);
                }
            }
        });
        this.LJI = c1841070xtu;
    }
}
