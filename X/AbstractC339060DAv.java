package X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.SchemaUtilsKt;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.shopping.feed.utils.CommerceButtonUtil;
import com.bytedance.android.shopping.sameproduct.model.SameProductPageParams;
import com.bytedance.android.shopping.sameproduct.viewmodel.SameProductViewModel;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.ALambdaS995S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0DAv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public abstract class AbstractC339060DAv<T> extends JediSimpleViewHolder<T> {
    public final Fragment a;
    public final View b;
    public C0DE8 c;
    public final Lazy d;
    public final Function3<C0DE8, Integer, View, Unit> e;
    public final Function2<Integer, View, Unit> f;

    public void h2(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public void k2(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final SameProductViewModel i2() {
        return (SameProductViewModel) this.d.getValue();
    }

    public final void j2(C0DE8 c0de8) throws JSONException {
        Promotion promotionLJFF;
        String link;
        PromotionProductStruct promotionInfo;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        String videoId;
        String strLIZ;
        JSONObject jSONObject3;
        String secAuthorId;
        String enterFrom;
        String videoId2;
        String ecomEntranceForm;
        Integer promotionSource;
        List listSplit$default;
        if (c0de8 != null && (promotionLJFF = c0de8.LJFF()) != null && (link = promotionLJFF.getLink()) != null) {
            ECRouterService eCRouterService = ECRouterService.INSTANCE;
            Context context = this.b.getContext();
            SameProductViewModel viewModel = i2();
            String str = i2().k;
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            Promotion promotionLJFF2 = c0de8.LJFF();
            if (promotionLJFF2 != null && (promotionInfo = promotionLJFF2.getPromotionInfo()) != null) {
                Uri uri = Uri.parse(link);
                String queryParameter = uri.getQueryParameter("meta_params");
                if (queryParameter == null || (jSONObject = StringExtensionsKt.toJSONObjectOrNull(queryParameter)) == null) {
                    jSONObject = new JSONObject();
                }
                String strOptString = jSONObject.optString("entrance_info");
                if (strOptString == null || (jSONObject2 = StringExtensionsKt.toJSONObjectOrNull(strOptString)) == null) {
                    jSONObject2 = new JSONObject();
                }
                SameProductPageParams sameProductPageParams = viewModel.b;
                ArrayList arrayList = new ArrayList();
                if (StringUtilsKt.isNonNullOrEmpty(str) && str != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
                    Iterator<T> it = listSplit$default.iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next());
                    }
                }
                arrayList.add("1061");
                jSONObject2.put("button_status", CommerceButtonUtil.LIZ(promotionInfo).getType());
                jSONObject2.put("display_rank", c0de8.LJIL);
                if (sameProductPageParams != null) {
                    videoId = sameProductPageParams.getVideoId();
                } else {
                    videoId = null;
                }
                jSONObject2.put("item_id", videoId);
                jSONObject2.put("module_label", "guess_you_like_product");
                if (sameProductPageParams != null && sameProductPageParams.isFromFlowGuessULike()) {
                    jSONObject2.put("from_product_module_label", "guess_you_like_product");
                }
                jSONObject2.put("inflow_landing_page_type", "product_inflow_similar_tab");
                jSONObject2.put("ecom_group_type", "product_card");
                jSONObject2.put("ecom_scene_id", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                jSONObject.put("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                Intrinsics.checkNotNull(uri);
                Set<String> queryParameterNamesSafely = SchemaUtilsKt.getQueryParameterNamesSafely(uri);
                Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add("meta_params");
                arrayList2.add("request_additions");
                arrayList2.add("source_page");
                if (queryParameterNamesSafely != null) {
                    for (String str2 : queryParameterNamesSafely) {
                        if (!CollectionsKt___CollectionsKt.contains(arrayList2, str2)) {
                            builderClearQuery.appendQueryParameter(str2, uri.getQueryParameter(str2));
                        }
                    }
                }
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("request_id", c0de8.LJIJJ);
                C0DBP c0dbpLIZLLL = c0de8.LIZLLL();
                if (c0dbpLIZLLL != null) {
                    strLIZ = c0dbpLIZLLL.LIZ();
                } else {
                    strLIZ = null;
                }
                jSONObject4.put("recommend_info", strLIZ);
                String queryParameter2 = uri.getQueryParameter("request_additions");
                if (queryParameter2 == null || (jSONObject3 = StringExtensionsKt.toJSONObjectOrNull(queryParameter2)) == null) {
                    jSONObject3 = new JSONObject();
                }
                jSONObject3.put("same_product_scene", 2);
                if (sameProductPageParams != null) {
                    secAuthorId = sameProductPageParams.getSecAuthorId();
                } else {
                    secAuthorId = null;
                }
                jSONObject3.put("sec_author_id", secAuthorId);
                jSONObject3.put("ecom_scene_id", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                jSONObject3.put("enter_from", "same_product_flow_page");
                if (sameProductPageParams != null) {
                    enterFrom = sameProductPageParams.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                Uri.Builder builderAppendQueryParameter = builderClearQuery.appendQueryParameter("source_page", enterFrom);
                if (sameProductPageParams != null) {
                    videoId2 = sameProductPageParams.getVideoId();
                } else {
                    videoId2 = null;
                }
                Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("item_id", videoId2).appendQueryParameter("v3_events_additions", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4)).appendQueryParameter("request_additions", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3)).appendQueryParameter("meta_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                if (sameProductPageParams != null) {
                    ecomEntranceForm = sameProductPageParams.getEcomEntranceForm();
                } else {
                    ecomEntranceForm = null;
                }
                Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("ecom_entrance_form", ecomEntranceForm);
                PromotionProductBaseStruct baseInfo = promotionInfo.getBaseInfo();
                if (baseInfo != null) {
                    promotionSource = baseInfo.getPromotionSource();
                } else {
                    promotionSource = null;
                }
                link = builderAppendQueryParameter3.appendQueryParameter("promotion_source", String.valueOf(promotionSource)).build().toString();
                Intrinsics.checkNotNullExpressionValue(link, "toString(...)");
            }
            eCRouterService.openSchema(context, link);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC339060DAv(View view, Fragment fragment) {
        super(view);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = fragment;
        this.b = view;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(SameProductViewModel.class);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS281S0300000_7(this, orCreateKotlinClass, orCreateKotlinClass, 67));
        this.e = new ALambdaS995S0100000_7(this, (AbstractC339060DAv<Object>) 19);
        this.f = new ALambdaS944S0100000_7(this, (AbstractC339060DAv<Object>) NitaOptAB.OPEN_ALL);
    }
}
