package Y;

import X.C0XNL;
import X.C1027390cjW;
import X.C202608149j;
import X.C20628115gy;
import X.C20628215gz;
import X.C20628315h0;
import X.C20630015hH;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.model.ProductCardStruct;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.model.TagDetailVM;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.view.ProductCardView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class ACListenerS13S0301000_42 implements View.OnClickListener {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS13S0301000_42 aCListenerS13S0301000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS13S0301000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS13S0301000_42.class.getName());
            LIZ$0(aCListenerS13S0301000_42, view);
        }
    }

    public static final void onClick$1(ACListenerS13S0301000_42 aCListenerS13S0301000_42, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS13S0301000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS13S0301000_42.class.getName());
            LIZ$1(aCListenerS13S0301000_42, view);
        }
    }

    public static void LIZ$0(ACListenerS13S0301000_42 aCListenerS13S0301000_42, View view) {
        String simpleName;
        String productDetailJumpSchema;
        aCListenerS13S0301000_42.getClass();
        C20630015hH.LJ((TagDetailVM) aCListenerS13S0301000_42.l0, (C20628315h0) aCListenerS13S0301000_42.l1, aCListenerS13S0301000_42.i3);
        ProductCardStruct productCardStructLIZIZ = ((C20628315h0) aCListenerS13S0301000_42.l1).LIZIZ();
        if (productCardStructLIZIZ != null && (productDetailJumpSchema = productCardStructLIZIZ.getProductDetailJumpSchema()) != null) {
            ECRouterService.INSTANCE.openSchema(((ProductCardView) aCListenerS13S0301000_42.l2).getContext(), C20628115gy.LIZ(productDetailJumpSchema, (TagDetailVM) aCListenerS13S0301000_42.l0));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS13S0301000_42.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.tagdetail.v.ProductCardView$setBuyButtonOnClickListener$1$1", "com_ss_android_ugc_aweme_commerce_sdk_tagdetail_view_ProductCardView$setBuyButtonOnClickListener$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS13S0301000_42 aCListenerS13S0301000_42, View view) throws JSONException {
        C20628215gz c20628215gzLIZLLL;
        String strLIZ;
        String strLIZIZ;
        String productDetailJumpSchema;
        aCListenerS13S0301000_42.getClass();
        C20630015hH.LJ((TagDetailVM) aCListenerS13S0301000_42.l0, (C20628315h0) aCListenerS13S0301000_42.l1, aCListenerS13S0301000_42.i3);
        Integer numLIZJ = ((C20628315h0) aCListenerS13S0301000_42.l1).LIZJ();
        String simpleName = null;
        if (numLIZJ != null && numLIZJ.intValue() == 1) {
            ProductCardStruct productCardStructLIZIZ = ((C20628315h0) aCListenerS13S0301000_42.l1).LIZIZ();
            if (productCardStructLIZIZ != null && (productDetailJumpSchema = productCardStructLIZIZ.getProductDetailJumpSchema()) != null) {
                ECRouterService.INSTANCE.openSchema(((ProductCardView) aCListenerS13S0301000_42.l2).getContext(), C20628115gy.LIZ(productDetailJumpSchema, (TagDetailVM) aCListenerS13S0301000_42.l0));
            }
        } else if (numLIZJ != null) {
            if (numLIZJ.intValue() == 2) {
                C20628215gz c20628215gzLIZLLL2 = ((C20628315h0) aCListenerS13S0301000_42.l1).LIZLLL();
                if (c20628215gzLIZLLL2 != null && (strLIZIZ = c20628215gzLIZLLL2.LIZIZ()) != null) {
                    TagDetailVM vm = (TagDetailVM) aCListenerS13S0301000_42.l0;
                    ProductCardView productCardView = (ProductCardView) aCListenerS13S0301000_42.l2;
                    Intrinsics.checkNotNullParameter(vm, "vm");
                    Uri uri = Uri.parse(strLIZIZ);
                    JSONObject jSONObjectLJ = C1027390cjW.LJ(uri.getQueryParameter("tracker"));
                    if (jSONObjectLJ == null) {
                        jSONObjectLJ = new JSONObject();
                    }
                    JSONObject jSONObjectLJ2 = C1027390cjW.LJ(jSONObjectLJ.optString("entrance_info"));
                    if (jSONObjectLJ2 == null) {
                        jSONObjectLJ2 = new JSONObject();
                    }
                    jSONObjectLJ2.put("product_source_page", "ecom_tag");
                    jSONObjectLJ2.put("module_label", "ecom_tag");
                    jSONObjectLJ2.put("ecom_tag_type", TagDetailVM.Yk1(vm.e));
                    jSONObjectLJ.put("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJ2));
                    Intrinsics.checkNotNull(uri);
                    Set<String> setLIZIZ = C20628115gy.LIZIZ(uri);
                    Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                    if (setLIZIZ != null) {
                        for (String str : setLIZIZ) {
                            if (!StringsKt__StringsJVMKt.equals$default(str, "tracker", false, 2, null)) {
                                builderClearQuery.appendQueryParameter(str, uri.getQueryParameter(str));
                            } else {
                                builderClearQuery.appendQueryParameter("tracker", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJ));
                            }
                        }
                    }
                    String string = builderClearQuery.build().toString();
                    if (string != null) {
                        new C202608149j().registerCommerceFeedDetail(string);
                        ECRouterService.INSTANCE.openSchema(productCardView.getContext(), string);
                    }
                }
            } else if (numLIZJ.intValue() == 6 && (c20628215gzLIZLLL = ((C20628315h0) aCListenerS13S0301000_42.l1).LIZLLL()) != null && (strLIZ = c20628215gzLIZLLL.LIZ()) != null) {
                ProductCardView productCardView2 = (ProductCardView) aCListenerS13S0301000_42.l2;
                TagDetailVM vm2 = (TagDetailVM) aCListenerS13S0301000_42.l0;
                ECRouterService eCRouterService = ECRouterService.INSTANCE;
                Context context = productCardView2.getContext();
                Intrinsics.checkNotNullParameter(vm2, "vm");
                Uri uri2 = Uri.parse(strLIZ);
                JSONObject jSONObjectLJ3 = C1027390cjW.LJ(uri2.getQueryParameter("ecom_live_params"));
                if (jSONObjectLJ3 == null) {
                    jSONObjectLJ3 = new JSONObject();
                }
                JSONObject jSONObjectLJ4 = C1027390cjW.LJ(jSONObjectLJ3.optString("tracker_params"));
                if (jSONObjectLJ4 == null) {
                    jSONObjectLJ4 = new JSONObject();
                }
                JSONObject jSONObjectLJ5 = C1027390cjW.LJ(jSONObjectLJ4.optString("entrance_info_only_params"));
                if (jSONObjectLJ5 == null) {
                    jSONObjectLJ5 = new JSONObject();
                }
                jSONObjectLJ5.put("product_source_page", "ecom_tag");
                jSONObjectLJ5.put("module_label", "ecom_tag");
                JSONObject jSONObjectLJ6 = C1027390cjW.LJ(jSONObjectLJ4.optString("outer_and_entrance_info_params"));
                if (jSONObjectLJ6 == null) {
                    jSONObjectLJ6 = new JSONObject();
                }
                jSONObjectLJ6.put("ecom_tag_type", TagDetailVM.Yk1(vm2.e));
                jSONObjectLJ4.put("entrance_info_only_params", jSONObjectLJ5);
                jSONObjectLJ4.put("outer_and_entrance_info_params", jSONObjectLJ6);
                jSONObjectLJ3.put("tracker_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJ4));
                Intrinsics.checkNotNull(uri2);
                Set<String> setLIZIZ2 = C20628115gy.LIZIZ(uri2);
                Uri.Builder builderClearQuery2 = uri2.buildUpon().clearQuery();
                if (setLIZIZ2 != null) {
                    for (String str2 : setLIZIZ2) {
                        if (!StringsKt__StringsJVMKt.equals$default(str2, "ecom_live_params", false, 2, null)) {
                            builderClearQuery2.appendQueryParameter(str2, uri2.getQueryParameter(str2));
                        } else {
                            builderClearQuery2.appendQueryParameter("ecom_live_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJ3));
                        }
                    }
                }
                simpleName = null;
                eCRouterService.openSchema(context, builderClearQuery2.build().toString());
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS13S0301000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.tagdetail.v.ProductCardView$setProductCardContainerOnClickListener$1$1", "com_ss_android_ugc_aweme_commerce_sdk_tagdetail_view_ProductCardView$setProductCardContainerOnClickListener$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS13S0301000_42(TagDetailVM tagDetailVM, C20628315h0 c20628315h0, int i, ProductCardView productCardView, int i2) {
        this.$t = i2;
        this.l0 = tagDetailVM;
        this.l1 = c20628315h0;
        this.i3 = i;
        this.l2 = productCardView;
    }
}
