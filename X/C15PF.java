package X;

import Y.AObjectS179S0100000_42;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.core.widget.flow.FlowLayout;
import com.bytedance.android.ec.core.widget.flow.TagAdapter;
import com.bytedance.android.ec.core.widget.flow.TagFlowLayout;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductSkuStruct;
import com.bytedance.android.ec.model.response.anchorv3.SkuTextViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15PF, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15PF extends QFragmentPresenter {
    public C20560215Qn a;
    public ViewGroup b;
    public final List<SkuTextViewGroup> c;
    public final Map<String, String> d;
    public final Map<String, String> e;

    public final void LLJJL() {
        List<SkuTextViewGroup> list = this.c;
        if (list != null) {
            int i = 0;
            for (SkuTextViewGroup skuTextViewGroup : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                for (TextView textView : skuTextViewGroup.getTextViewList()) {
                    C048J.LIZJ(textView, 400);
                    ResourceHelper.Companion companion = ResourceHelper.Companion;
                    Context context = textView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    textView.setTextColor(companion.getColor(context, R.color.__res_0x7f060880));
                    textView.setBackgroundResource(R.drawable.__res_0x7f081933);
                }
                i = i2;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15PF(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.c = new ArrayList();
        this.d = new LinkedHashMap();
        this.e = new LinkedHashMap();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        Object next;
        Object next2;
        this.a = (C20560215Qn) getQContext().vmOfFragment(C20560215Qn.class);
        this.b = (ViewGroup) getQuery().find(R.id.yif).view();
        C20560215Qn c20560215Qn = this.a;
        if (c20560215Qn == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c20560215Qn = null;
        }
        List<PromotionProductSkuStruct> value = c20560215Qn.b.getValue();
        int i = LivePhotoEditExperiments.DEFAULT;
        if (value != null) {
            final Context context = getQContext().context();
            int i2 = 0;
            for (Object obj : value) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                final PromotionProductSkuStruct promotionProductSkuStruct = (PromotionProductSkuStruct) obj;
                final SkuTextViewGroup skuTextViewGroup = new SkuTextViewGroup(promotionProductSkuStruct.getSpecKey(), new ArrayList());
                TextView textView = new TextView(context);
                textView.setText(promotionProductSkuStruct.getSpecKey());
                textView.setTextColor(ResourceHelper.Companion.getColor(context, R.color.__res_0x7f06081f));
                textView.setTextSize(1, 14.0f);
                C048J.LIZJ(textView, Integer.valueOf(i));
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.addView(textView, layoutParams);
                }
                TagFlowLayout tagFlowLayout = new TagFlowLayout(context);
                final List<String> specNameList = promotionProductSkuStruct.getSpecNameList();
                tagFlowLayout.setAdapter(new TagAdapter<String>(specNameList) { // from class: X.15P9
                    @Override // com.bytedance.android.ec.core.widget.flow.TagAdapter
                    public final View getView(FlowLayout flowLayout, int i4, String str) {
                        C15PF c15pf = this.LIZ;
                        Context context2 = context;
                        promotionProductSkuStruct.getSpecKey();
                        c15pf.getClass();
                        TextView textView2 = new TextView(context2);
                        textView2.setText(str);
                        textView2.setTextColor(ResourceHelper.Companion.getColor(context2, R.color.__res_0x7f060880));
                        textView2.setTextSize(1, 14.0f);
                        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
                        marginLayoutParams.setMargins(0, 0, C357840Dtj.LIZIZ(8), C357840Dtj.LIZIZ(8));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, marginLayoutParams);
                        textView2.setMaxWidth(ScreenUtils.getScreenWidth(context2) - C357840Dtj.LIZIZ(40));
                        textView2.setPadding(C357840Dtj.LIZIZ(16), C357840Dtj.LIZIZ(10), C357840Dtj.LIZIZ(16), C357840Dtj.LIZIZ(10));
                        C048J.LIZJ(textView2, 400);
                        textView2.setBackgroundResource(R.drawable.__res_0x7f081933);
                        textView2.setGravity(8388611);
                        skuTextViewGroup.getTextViewList().add(textView2);
                        return textView2;
                    }
                });
                tagFlowLayout.setOnTagClickListener(new TagFlowLayout.OnTagClickListener() { // from class: X.15PG
                    @Override // com.bytedance.android.ec.core.widget.flow.TagFlowLayout.OnTagClickListener
                    public final boolean onTagClick(View view, int i4, FlowLayout flowLayout) {
                        String str;
                        C15PF c15pf = this.LIZ;
                        String specKey = promotionProductSkuStruct.getSpecKey();
                        List<String> specNameList2 = promotionProductSkuStruct.getSpecNameList();
                        C20560215Qn c20560215Qn2 = null;
                        if (specNameList2 != null) {
                            str = (String) CollectionsKt___CollectionsKt.getOrNull(specNameList2, i4);
                        } else {
                            str = null;
                        }
                        if (specKey != null) {
                            if (c15pf.e.containsKey(specKey)) {
                                if (Intrinsics.areEqual(((LinkedHashMap) c15pf.e).get(specKey), str)) {
                                    c15pf.e.remove(specKey);
                                    c15pf.LLJL(specKey, str, str);
                                } else if (str != null) {
                                    c15pf.LLJL(specKey, (String) ((LinkedHashMap) c15pf.e).get(specKey), str);
                                    c15pf.e.put(specKey, str);
                                }
                            } else if (str != null) {
                                c15pf.LLJL(specKey, null, str);
                                c15pf.e.put(specKey, str);
                            }
                            C20560215Qn c20560215Qn3 = c15pf.a;
                            if (c20560215Qn3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            } else {
                                c20560215Qn2 = c20560215Qn3;
                            }
                            c20560215Qn2.d.postValue(c15pf.e);
                            return true;
                        }
                        c15pf.getClass();
                        return true;
                    }
                });
                ((ArrayList) this.c).add(skuTextViewGroup);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams2.setMargins(0, C357840Dtj.LIZIZ(12), 0, 0);
                ViewGroup viewGroup2 = this.b;
                if (viewGroup2 != null) {
                    viewGroup2.addView(tagFlowLayout, layoutParams2);
                }
                i2 = i3;
                i = LivePhotoEditExperiments.DEFAULT;
            }
        }
        C20560215Qn c20560215Qn2 = this.a;
        if (c20560215Qn2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c20560215Qn2 = null;
        }
        Map<String, String> value2 = c20560215Qn2.c.getValue();
        if (value2 != null) {
            this.d.putAll(value2);
            this.e.putAll(value2);
        }
        LLJJL();
        Map<String, String> skuInfo = this.d;
        Intrinsics.checkNotNullParameter(skuInfo, "skuInfo");
        for (Map.Entry entry : ((LinkedHashMap) skuInfo).entrySet()) {
            Iterator it = ((ArrayList) this.c).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((SkuTextViewGroup) next).getSpecKey(), entry.getKey())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            SkuTextViewGroup skuTextViewGroup2 = (SkuTextViewGroup) next;
            if (skuTextViewGroup2 != null) {
                Iterator<T> it2 = skuTextViewGroup2.getTextViewList().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        if (Intrinsics.areEqual(((TextView) next2).getText(), entry.getValue())) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                TextView textView2 = (TextView) next2;
                if (textView2 != null) {
                    C048J.LIZJ(textView2, Integer.valueOf(i));
                    ResourceHelper.Companion companion = ResourceHelper.Companion;
                    Context context2 = textView2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    textView2.setTextColor(companion.getColor(context2, R.color.__res_0x7f06087b));
                    textView2.setBackgroundResource(R.drawable.__res_0x7f081935);
                }
            }
        }
        C20560215Qn c20560215Qn3 = this.a;
        if (c20560215Qn3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c20560215Qn3 = null;
        }
        c20560215Qn3.f.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS179S0100000_42(this, 159));
    }

    public final void LLJL(String str, String str2, String str3) {
        Object next;
        Object next2;
        Object next3;
        Object next4;
        Integer numValueOf = Integer.valueOf(LivePhotoEditExperiments.DEFAULT);
        Object obj = null;
        if (str2 == null) {
            Iterator it = ((ArrayList) this.c).iterator();
            while (true) {
                if (it.hasNext()) {
                    next4 = it.next();
                    if (Intrinsics.areEqual(((SkuTextViewGroup) next4).getSpecKey(), str)) {
                        break;
                    }
                } else {
                    next4 = null;
                    break;
                }
            }
            SkuTextViewGroup skuTextViewGroup = (SkuTextViewGroup) next4;
            if (skuTextViewGroup != null) {
                Iterator<T> it2 = skuTextViewGroup.getTextViewList().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next5 = it2.next();
                    if (Intrinsics.areEqual(((TextView) next5).getText(), str3)) {
                        obj = next5;
                        break;
                    }
                }
                TextView textView = (TextView) obj;
                if (textView != null) {
                    C048J.LIZJ(textView, numValueOf);
                    ResourceHelper.Companion companion = ResourceHelper.Companion;
                    Context context = textView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    textView.setTextColor(companion.getColor(context, R.color.__res_0x7f06087b));
                    textView.setBackgroundResource(R.drawable.__res_0x7f081935);
                    return;
                }
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(str2, str3)) {
            Iterator it3 = ((ArrayList) this.c).iterator();
            while (true) {
                if (it3.hasNext()) {
                    next3 = it3.next();
                    if (Intrinsics.areEqual(((SkuTextViewGroup) next3).getSpecKey(), str)) {
                        break;
                    }
                } else {
                    next3 = null;
                    break;
                }
            }
            SkuTextViewGroup skuTextViewGroup2 = (SkuTextViewGroup) next3;
            if (skuTextViewGroup2 == null) {
                return;
            }
            Iterator<T> it4 = skuTextViewGroup2.getTextViewList().iterator();
            while (true) {
                if (!it4.hasNext()) {
                    break;
                }
                Object next6 = it4.next();
                if (Intrinsics.areEqual(((TextView) next6).getText(), str3)) {
                    obj = next6;
                    break;
                }
            }
            TextView textView2 = (TextView) obj;
            if (textView2 == null) {
                return;
            }
            ResourceHelper.Companion companion2 = ResourceHelper.Companion;
            Context context2 = textView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView2.setTextColor(companion2.getColor(context2, R.color.__res_0x7f060880));
            C048J.LIZJ(textView2, 400);
            textView2.setBackgroundResource(R.drawable.__res_0x7f081933);
            return;
        }
        Iterator it5 = ((ArrayList) this.c).iterator();
        while (true) {
            if (it5.hasNext()) {
                next = it5.next();
                if (Intrinsics.areEqual(((SkuTextViewGroup) next).getSpecKey(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        SkuTextViewGroup skuTextViewGroup3 = (SkuTextViewGroup) next;
        if (skuTextViewGroup3 == null) {
            return;
        }
        Iterator<T> it6 = skuTextViewGroup3.getTextViewList().iterator();
        while (true) {
            if (it6.hasNext()) {
                next2 = it6.next();
                if (Intrinsics.areEqual(((TextView) next2).getText(), str3)) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        TextView textView3 = (TextView) next2;
        if (textView3 != null) {
            ResourceHelper.Companion companion3 = ResourceHelper.Companion;
            Context context3 = textView3.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            textView3.setTextColor(companion3.getColor(context3, R.color.__res_0x7f06087b));
            C048J.LIZJ(textView3, numValueOf);
            textView3.setBackgroundResource(R.drawable.__res_0x7f081935);
        }
        Iterator<T> it7 = skuTextViewGroup3.getTextViewList().iterator();
        while (true) {
            if (!it7.hasNext()) {
                break;
            }
            Object next7 = it7.next();
            if (Intrinsics.areEqual(((TextView) next7).getText(), str2)) {
                obj = next7;
                break;
            }
        }
        TextView textView4 = (TextView) obj;
        if (textView4 == null) {
            return;
        }
        C048J.LIZJ(textView4, 400);
        ResourceHelper.Companion companion4 = ResourceHelper.Companion;
        Context context4 = textView4.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        textView4.setTextColor(companion4.getColor(context4, R.color.__res_0x7f060880));
        textView4.setBackgroundResource(R.drawable.__res_0x7f081933);
    }
}
