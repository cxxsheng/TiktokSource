package X;

import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.CoverTextEditorOptimizeExperiment;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextViewModel;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.template.TextTemplateBanItemHolder;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0lOM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1360230lOM extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final EffectTextViewModel a;
    public final String b;
    public InterfaceC1359850lNk c;
    public int d;
    public final List<C1359920lNr> e;
    public boolean f;
    public String g;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (((ArrayList) this.e).size() == 0) {
            return 0;
        }
        return ((ArrayList) this.e).size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i == 0) {
            return 0;
        }
        C1359920lNr c1359920lNr = (C1359920lNr) CollectionsKt___CollectionsKt.getOrNull(this.e, i);
        if (c1359920lNr != null && c1359920lNr.LIZLLL) {
            return 2;
        }
        return 1;
    }

    public final void LLLLIL(C1360270lOQ categoryData) {
        Intrinsics.checkNotNullParameter(categoryData, "categoryData");
        ((ArrayList) this.e).clear();
        List<Effect> list = categoryData.LIZIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C1359920lNr((Effect) it.next(), categoryData.LIZ, false));
        }
        ((ArrayList) this.e).addAll(arrayList);
        notifyDataSetChanged();
    }

    public final void LLLLJI(String str) {
        String str2 = this.g;
        this.g = str;
        Iterator it = ((ArrayList) this.e).iterator();
        int i = -1;
        int i2 = 0;
        int i3 = -1;
        while (it.hasNext()) {
            Object next = it.next();
            int i4 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C1359920lNr c1359920lNr = (C1359920lNr) next;
            if (str2 != null && Intrinsics.areEqual(c1359920lNr.LIZ.getEffectId(), str2)) {
                i = i2;
            }
            if (str != null && Intrinsics.areEqual(c1359920lNr.LIZ.getEffectId(), str)) {
                i3 = i2;
            }
            i2 = i4;
        }
        int i5 = i + 1;
        int i6 = i3 + 1;
        if (i5 > 0) {
            notifyItemChanged(i5);
        }
        if (i6 > 0 && i5 != i6) {
            this.d = i6;
            notifyItemChanged(i6);
        }
    }

    public C1360230lOM(EffectTextViewModel effectTextViewModel, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.a = effectTextViewModel;
        this.b = enterFrom;
        ArrayList arrayList = new ArrayList();
        if (CoverTextEditorOptimizeExperiment.LIZ()) {
            int i = 0;
            do {
                arrayList.add(new C1359920lNr(new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null), null, true));
                i++;
            } while (i < 6);
        }
        this.e = arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00aa  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r10, int r11) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1360230lOM.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        float f = 8;
        int iRoundToInt = (parent.getResources().getDisplayMetrics().widthPixels - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 5)) / 4;
        if (CoverTextEditorOptimizeExperiment.LIZ()) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        float fViewZoomRatio = C2268221DjV.LIZ().LJJLIIIJLJLI().viewZoomRatio();
        if (C2268221DjV.LIZ().LJJLIIIJLJLI().isZoomView()) {
            iRoundToInt = (int) (iRoundToInt * fViewZoomRatio);
        }
        if (Intrinsics.areEqual(this.b, "new_text_scene")) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 45.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        if (i != 0) {
            if (i != 2) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2702, parent, false);
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
                layoutParams.width = iRoundToInt;
                layoutParams.height = iRoundToInt;
                if (CoverTextEditorOptimizeExperiment.LIZ()) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(iRoundToInt, iRoundToInt);
                    marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    marginLayoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, marginLayoutParams);
                }
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C1359860lNl(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.c, this.a);
            }
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2703, parent, false);
            ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2.getLayoutParams();
            layoutParams2.width = iRoundToInt;
            layoutParams2.height = iRoundToInt;
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.0lOO
                public final View a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "view");
                    this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
                }
            };
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2701, parent, false);
        ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3.getLayoutParams();
        layoutParams3.width = iRoundToInt;
        layoutParams3.height = iRoundToInt;
        if (CoverTextEditorOptimizeExperiment.LIZ()) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(iRoundToInt, iRoundToInt);
            marginLayoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            marginLayoutParams2.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, marginLayoutParams2);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
        return new TextTemplateBanItemHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, this.c, this.a);
    }
}
