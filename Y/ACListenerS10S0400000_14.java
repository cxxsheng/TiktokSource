package Y;

import X.C0A42;
import X.C0O21;
import X.C0O23;
import X.C0OSP;
import X.C0OV6;
import X.C0OVP;
import X.C0OVR;
import X.C0XNL;
import X.C262040A8p;
import X.C605970Niy;
import X.C622090OLk;
import X.C622230OLy;
import X.C623880OSh;
import X.InterfaceC624920OWh;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.store.repository.vo.ClickAction;
import com.bytedance.android.livesdk.livecommerce.dynamiccontext.LiveDynamicContext;
import com.bytedance.android.livesdk.livecommerce.room.controller.RealRoomController;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController;
import com.bytedance.android.livesdk.livecommerce.room.controller.related.IRelatedInfoManager$FromSource;
import com.bytedance.android.livesdk.livecommerce.room.controller.related.RelatedInfoManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ACListenerS10S0400000_14 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static final void onClick$0(ACListenerS10S0400000_14 aCListenerS10S0400000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS10S0400000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS10S0400000_14.class.getName());
            LIZ$0(aCListenerS10S0400000_14, view);
        }
    }

    public static final void onClick$1(ACListenerS10S0400000_14 aCListenerS10S0400000_14, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS10S0400000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS10S0400000_14.class.getName());
            LIZ$1(aCListenerS10S0400000_14, view);
        }
    }

    public static void LIZ$0(ACListenerS10S0400000_14 aCListenerS10S0400000_14, View view) {
        String str;
        Map<String, String> mapEmptyMap;
        Map<String, String> mapLIZJ = ((C0O23) aCListenerS10S0400000_14.l0).LIZJ();
        if (mapLIZJ == null || (str = mapLIZJ.get("btm_id")) == null) {
            str = "";
        }
        C0O21 c0o21 = (C0O21) aCListenerS10S0400000_14.l1;
        View view2 = (View) aCListenerS10S0400000_14.l2;
        c0o21.getClass();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(view2);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        ECRouterService.INSTANCE.openSchema(view.getContext(), C605970Niy.LIZIZ(((ClickAction) aCListenerS10S0400000_14.l3).getJumpUrl(), btmSDK.createJumpSourceBtmToken(str, pageFinderVia, new BcmParams())));
        String strLIZIZ = ((C0O23) aCListenerS10S0400000_14.l0).LIZIZ();
        if (strLIZIZ != null) {
            C0O21 c0o212 = (C0O21) aCListenerS10S0400000_14.l1;
            ClickAction clickAction = (ClickAction) aCListenerS10S0400000_14.l3;
            C0O23 c0o23 = (C0O23) aCListenerS10S0400000_14.l0;
            PageFinder pageFinderVia2 = PageFinder.via(clickAction);
            Map<String, String> map = c0o212.n;
            if (c0o23 == null || (mapEmptyMap = c0o23.LIZJ()) == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            c0o212.doEventAction(strLIZIZ, str, pageFinderVia2, MapsKt__MapsKt.plus(map, mapEmptyMap));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS10S0400000_14.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.sto.v.ECTagView$dealClickActionForSubTag$1$1", "com_bytedance_android_ec_store_view_ECTagView$dealClickActionForSubTag$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS10S0400000_14 aCListenerS10S0400000_14, View view) throws JSONException {
        JSONObject jSONObjectOrNull;
        String strLIZ;
        String strOptString;
        RealRoomController realRoomControllerLJJIIJ;
        EntryController entryControllerLJJIIJZLJL;
        RelatedInfoManager relatedInfoManagerLJJLIIIJLLLLLLLZ;
        String strLIZIZ;
        JSONObject jSONObjectOrNull2;
        String strLIZIZ2;
        C622090OLk c622090OLk;
        C0OVP c0ovp = (C0OVP) aCListenerS10S0400000_14.l0;
        if (c0ovp.LJIILIIL && (c622090OLk = c0ovp.LJIIL) != null) {
            C622230OLy c622230OLy = new C622230OLy("livesdk_click_shop_popup", c622090OLk);
            c622230OLy.LIZLLL((Map) aCListenerS10S0400000_14.l1);
            c622230OLy.LJII("a1.b0715.c96013.d303933");
        }
        C0A42 action = ((C0OVR) aCListenerS10S0400000_14.l2).LIZ.getAction();
        String simpleName = null;
        if (action != null) {
            View view2 = (View) aCListenerS10S0400000_14.l3;
            C0OVP c0ovp2 = (C0OVP) aCListenerS10S0400000_14.l0;
            C262040A8p c262040A8pLIZIZ = action.LIZIZ();
            if (c262040A8pLIZIZ != null && (strLIZIZ2 = c262040A8pLIZIZ.LIZIZ()) != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(strLIZIZ2)) != null) {
                jSONObjectOrNull.put("btm_page_id", BtmSDK.INSTANCE.getPageId(PageFinder.via((View) c0ovp2.getRootLayout())));
                jSONObjectOrNull.put("btm", "a1.b0715.c96013.d303933");
            } else {
                jSONObjectOrNull = null;
            }
            C262040A8p c262040A8pLIZIZ2 = action.LIZIZ();
            if (c262040A8pLIZIZ2 != null) {
                strLIZ = c262040A8pLIZIZ2.LIZ();
            } else {
                strLIZ = null;
            }
            if (Intrinsics.areEqual(strLIZ, "ENTER_DETAIL_REQUEST_GET")) {
                C0OSP c0osp = new C0OSP("LiveBase", "open_product_detail", jSONObjectOrNull);
                Lazy<LiveDynamicContext> lazy = LiveDynamicContext.LIZJ;
                InterfaceC624920OWh interfaceC624920OWhLIZ = C623880OSh.LIZ().LIZ();
                Context context = view2.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                interfaceC624920OWhLIZ.LIZ(context, c0osp, null, null, null);
            } else if (Intrinsics.areEqual(strLIZ, "ATOMIC_LIVE_LIST_REFRESH")) {
                C262040A8p c262040A8pLIZIZ3 = action.LIZIZ();
                if (c262040A8pLIZIZ3 != null && (strLIZIZ = c262040A8pLIZIZ3.LIZIZ()) != null && (jSONObjectOrNull2 = StringExtensionsKt.toJSONObjectOrNull(strLIZIZ)) != null) {
                    strOptString = jSONObjectOrNull2.optString("related_info");
                } else {
                    strOptString = null;
                }
                C0OV6 c0ov6 = c0ovp2.LJIILJJIL;
                if (c0ov6 != null && (realRoomControllerLJJIIJ = c0ov6.LJJIIJ()) != null && (entryControllerLJJIIJZLJL = realRoomControllerLJJIIJ.LJJIIJZLJL()) != null && (relatedInfoManagerLJJLIIIJLLLLLLLZ = entryControllerLJJIIJZLJL.LJJLIIIJLLLLLLLZ()) != null) {
                    String strDecode = Uri.decode(strOptString);
                    if (strDecode == null) {
                        strDecode = "";
                    }
                    relatedInfoManagerLJJLIIIJLLLLLLLZ.LJIIJJI(strDecode, IRelatedInfoManager$FromSource.LIVE_LIST_TAB_RESORT_ABILITY);
                }
                C0OSP c0osp2 = new C0OSP("LiveBase", "live_list_refresh", jSONObjectOrNull);
                Lazy<LiveDynamicContext> lazy2 = LiveDynamicContext.LIZJ;
                InterfaceC624920OWh interfaceC624920OWhLIZ2 = C623880OSh.LIZ().LIZ();
                Context context2 = view2.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                interfaceC624920OWhLIZ2.LIZ(context2, c0osp2, null, null, null);
            } else {
                ECLogService.INSTANCE.tag("javaClass").i("invalid action name");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS10S0400000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro23.pre.InteractionRotationAdapter$onBindView$clickListener$1", "com_bytedance_android_livesdk_livecommerce_promotionlist_presenter_InteractionRotationAdapter$onBindView$clickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS10S0400000_14(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
