package Y;

import X.C0XNL;
import X.C1002310c54;
import X.C1006140cBF;
import X.C1012560cLb;
import X.C1018540cVF;
import X.C16OB;
import X.C968310bCE;
import X.C984403mJ;
import X.InterfaceC1012550cLa;
import X.InterfaceC1507250pDU;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.poi.dcard.DCardServiceImpl;
import com.ss.android.ugc.aweme.poi.dcard.horizon.feedPhotosModule.view.CardPriceView;
import com.ss.android.ugc.aweme.poi.dcard.horizon.feedPhotosModule.view.PoiTagView;
import com.ss.android.ugc.aweme.poi.service.IPoiDCardService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.LocalHashtagConfig;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.ChallengeCardStruct;
import defpackage.v2;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes17.dex */
public class ACListenerS9S1200000_23 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS9S1200000_23 aCListenerS9S1200000_23, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS9S1200000_23, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S1200000_23.class.getName());
            LIZ$0(aCListenerS9S1200000_23, view);
        }
    }

    public static final void onClick$1(ACListenerS9S1200000_23 aCListenerS9S1200000_23, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS9S1200000_23, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S1200000_23.class.getName());
            LIZ$1(aCListenerS9S1200000_23, view);
        }
    }

    public static final void onClick$2(ACListenerS9S1200000_23 aCListenerS9S1200000_23, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS9S1200000_23, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S1200000_23.class.getName());
            LIZ$2(aCListenerS9S1200000_23, view);
        }
    }

    public static final void onClick$3(ACListenerS9S1200000_23 aCListenerS9S1200000_23, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS9S1200000_23, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S1200000_23.class.getName());
            LIZ$3(aCListenerS9S1200000_23, view);
        }
    }

    public static void LIZ$1(ACListenerS9S1200000_23 aCListenerS9S1200000_23, View view) {
        String str;
        String simpleName;
        if (C1012560cLb.LIZJ((Aweme) aCListenerS9S1200000_23.l1)) {
            str = "click_location_detail";
        } else if (C1012560cLb.LIZIZ((Aweme) aCListenerS9S1200000_23.l1)) {
            str = "click_groupbuy_detail";
        } else {
            str = "";
        }
        InterfaceC1012550cLa interfaceC1012550cLa = ((CardPriceView) aCListenerS9S1200000_23.l2).d;
        if (interfaceC1012550cLa != null) {
            interfaceC1012550cLa.LJJIL(str, aCListenerS9S1200000_23.s0);
        }
        IPoiDCardService iPoiDCardServiceLJIJ = DCardServiceImpl.LJIJ();
        if (iPoiDCardServiceLJIJ != null) {
            iPoiDCardServiceLJIJ.LJIIIZ((Aweme) aCListenerS9S1200000_23.l1, Integer.valueOf(((CardPriceView) aCListenerS9S1200000_23.l2).e), aCListenerS9S1200000_23.s0, "detail_top", null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S1200000_23.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.dc.hor.fee101.v.CardPriceView$bind$1", "com_ss_android_ugc_aweme_poi_dcard_horizon_feedPhotosModule_view_CardPriceView$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS9S1200000_23 aCListenerS9S1200000_23, View view) {
        String str;
        String simpleName;
        if (C1012560cLb.LIZJ((Aweme) aCListenerS9S1200000_23.l1)) {
            str = "click_location_detail";
        } else if (C1012560cLb.LIZIZ((Aweme) aCListenerS9S1200000_23.l1)) {
            str = "click_groupbuy_detail";
        } else {
            str = "";
        }
        InterfaceC1012550cLa interfaceC1012550cLa = ((PoiTagView) aCListenerS9S1200000_23.l2).d;
        if (interfaceC1012550cLa != null) {
            interfaceC1012550cLa.LJJIL(str, aCListenerS9S1200000_23.s0);
        }
        IPoiDCardService iPoiDCardServiceLJIJ = DCardServiceImpl.LJIJ();
        if (iPoiDCardServiceLJIJ != null) {
            iPoiDCardServiceLJIJ.LJIIIZ((Aweme) aCListenerS9S1200000_23.l1, Integer.valueOf(((PoiTagView) aCListenerS9S1200000_23.l2).e), aCListenerS9S1200000_23.s0, "detail_top", null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S1200000_23.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.dc.hor.fee101.v.PoiTagView$bind$1", "com_ss_android_ugc_aweme_poi_dcard_horizon_feedPhotosModule_view_PoiTagView$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS9S1200000_23 aCListenerS9S1200000_23, View view) {
        String code;
        String name;
        C984403mJ c984403mJ = (C984403mJ) aCListenerS9S1200000_23.l1;
        ChallengeCardStruct challengeCardStruct = (ChallengeCardStruct) aCListenerS9S1200000_23.l2;
        String str = aCListenerS9S1200000_23.s0;
        c984403mJ.getClass();
        String simpleName = null;
        if (challengeCardStruct != null) {
            String string = challengeCardStruct.challengeId.toString();
            String str2 = challengeCardStruct.title;
            NearbyCities.CityBean cityBeanLJIIIZ = C1006140cBF.LJIIIZ();
            if (cityBeanLJIIIZ == null || (code = cityBeanLJIIIZ.getCode()) == null) {
                NearbyCities.CityBean cityBeanLIZ = C1006140cBF.LIZ();
                if (cityBeanLIZ != null) {
                    code = cityBeanLIZ.getCode();
                } else {
                    code = null;
                }
            }
            NearbyCities.CityBean cityBeanLJIIIZ2 = C1006140cBF.LJIIIZ();
            if (cityBeanLJIIIZ2 == null || (name = cityBeanLJIIIZ2.getName()) == null) {
                NearbyCities.CityBean cityBeanLIZ2 = C1006140cBF.LIZ();
                if (cityBeanLIZ2 != null) {
                    name = cityBeanLIZ2.getName();
                } else {
                    name = null;
                }
            }
            LocalHashtagConfig localHashtagConfig = new LocalHashtagConfig(string, str2, code, name, challengeCardStruct.stickerId);
            RecordConfig.Builder builder = new RecordConfig.Builder();
            builder.localHashtagConfig(localHashtagConfig);
            builder.enterFrom("homepage_fresh");
            builder.shootWay("nearby_hashtag_package");
            builder.creationId(str);
            builder.tagId(challengeCardStruct.challengeId.toString());
            HashMap map = new HashMap();
            map.put("shoot_way", "nearby_hashtag_package");
            map.put("enter_from", "homepage_fresh");
            map.put("tag_id", challengeCardStruct.challengeId.toString());
            map.put("enter_method", "click_hashtag_package");
            map.put("challenge_from", "homepage_fresh");
            map.put("creation_id", str);
            C1002310c54.LIZJ("shoot", map);
            ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS482S0200000_9(c984403mJ, builder, 47));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S1200000_23.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not1.sta9.f.ada.vh.TopicEntryViewHolder$bindData$3", "com_ss_android_ugc_aweme_notmaintenance_staggered_feed_adapter_vh_TopicEntryViewHolder$bindData$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS9S1200000_23 aCListenerS9S1200000_23, View view) {
        String strLIZLLL;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        Map<String, String> mapLIZ;
        Map<String, String> mapLIZ2;
        Map<String, String> mapLIZ3;
        Map<String, String> mapLIZ4;
        Map<String, String> mapLIZ5;
        Map<String, String> mapLIZ6;
        Map<String, String> mapLIZ7;
        C16OB trackResponder = ((C1018540cVF) aCListenerS9S1200000_23.l1).getTrackResponder();
        if (trackResponder != null) {
            trackResponder.LIZIZ("groupbuy_detail_click", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("action_type", "czt_reason_guide_click_option"), TuplesKt.to("enter_from", "project_detail_page"), TuplesKt.to("czt_reason", aCListenerS9S1200000_23.s0)));
        }
        C968310bCE c968310bCE = (C968310bCE) aCListenerS9S1200000_23.l2;
        String simpleName = null;
        if (c968310bCE != null && (strLIZLLL = c968310bCE.LIZLLL()) != null) {
            C1018540cVF c1018540cVF = (C1018540cVF) aCListenerS9S1200000_23.l1;
            Uri.Builder builderBuildUpon = Uri.parse(strLIZLLL).buildUpon();
            C16OB trackResponder2 = c1018540cVF.getTrackResponder();
            if (trackResponder2 != null && (mapLIZ7 = trackResponder2.LIZ()) != null) {
                str = mapLIZ7.get("life_extra_info");
            } else {
                str = null;
            }
            Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("life_extra_info", str);
            C16OB trackResponder3 = c1018540cVF.getTrackResponder();
            if (trackResponder3 != null && (mapLIZ6 = trackResponder3.LIZ()) != null) {
                str2 = mapLIZ6.get("life_initial_info");
            } else {
                str2 = null;
            }
            Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("life_initial_info", str2);
            C16OB trackResponder4 = c1018540cVF.getTrackResponder();
            if (trackResponder4 != null && (mapLIZ5 = trackResponder4.LIZ()) != null) {
                str3 = mapLIZ5.get("project_detail_page_type");
            } else {
                str3 = null;
            }
            Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("project_detail_page_type", str3);
            C16OB trackResponder5 = c1018540cVF.getTrackResponder();
            if (trackResponder5 != null && (mapLIZ4 = trackResponder5.LIZ()) != null) {
                str4 = mapLIZ4.get("detail_enter_page");
            } else {
                str4 = null;
            }
            Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("detail_enter_page", str4);
            C16OB trackResponder6 = c1018540cVF.getTrackResponder();
            if (trackResponder6 != null && (mapLIZ3 = trackResponder6.LIZ()) != null) {
                str5 = mapLIZ3.get("detail_enter_method");
            } else {
                str5 = null;
            }
            Uri.Builder builderAppendQueryParameter5 = builderAppendQueryParameter4.appendQueryParameter("detail_enter_method", str5);
            C16OB trackResponder7 = c1018540cVF.getTrackResponder();
            if (trackResponder7 != null && (mapLIZ2 = trackResponder7.LIZ()) != null) {
                str6 = mapLIZ2.get("product_id");
            } else {
                str6 = null;
            }
            Uri.Builder builderAppendQueryParameter6 = builderAppendQueryParameter5.appendQueryParameter("product_id", str6);
            C16OB trackResponder8 = c1018540cVF.getTrackResponder();
            if (trackResponder8 != null && (mapLIZ = trackResponder8.LIZ()) != null) {
                str7 = mapLIZ.get("project_enter_id");
            } else {
                str7 = null;
            }
            Uri uriBuild = builderAppendQueryParameter6.appendQueryParameter("project_enter_id", str7).build();
            InterfaceC1507250pDU interfaceC1507250pDULJJJJI = HostServiceUtilsKt.LJJJJI();
            Context context = c1018540cVF.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            String string = uriBuild.toString();
            Intrinsics.checkNotNullExpressionValue(string, "schema.toString()");
            interfaceC1507250pDULJJJJI.LJFF(context, string).LIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S1200000_23.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.pd.headimage.v.poi198.SuperDiscountPointView$setVO$1", "com_bytedance_locallife_pdp_headimage_view_point_SuperDiscountPointView$setVO$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS9S1200000_23(Object obj, Object obj2, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.s0 = str;
    }
}
