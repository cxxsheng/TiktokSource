package Y;

import X.AnonymousClass0528;
import X.C0XNL;
import X.C19FC;
import X.C1GS9;
import X.C1GSS;
import X.C20300514Oq;
import X.C2238841CdD;
import X.C2322351Foc;
import X.C2322381Fof;
import X.C2340481Gcl;
import X.C2343111Gh0;
import X.C2343121Gh1;
import X.C2343131Gh2;
import X.InterfaceC2341191Gdu;
import X.ViewOnAttachStateChangeListenerC2343071Ggw;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.bytedance.locallife.live.goodsshelves.bean.LiveLocalLifeCardData;
import com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.bytedance.locallife.live.tracker.LiveGoodShelvesShowAndClickTrackerKt;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.goodsshelves.viewholder.LiveLocalLifeGoodsShelvesViewHolder;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class ACListenerS0S0512000_51 implements View.OnClickListener {
    public final int $t;
    public int i6;
    public int i7;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public boolean z5;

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

    public static final void onClick$0(ACListenerS0S0512000_51 aCListenerS0S0512000_51, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS0S0512000_51, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0512000_51.class.getName());
            LIZ$0(aCListenerS0S0512000_51, view);
        }
    }

    public static final void onClick$1(ACListenerS0S0512000_51 aCListenerS0S0512000_51, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS0S0512000_51, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0512000_51.class.getName());
            LIZ$1(aCListenerS0S0512000_51, view);
        }
    }

    public static void LIZ$0(ACListenerS0S0512000_51 aCListenerS0S0512000_51, View view) throws JSONException {
        String str;
        String str2;
        String str3;
        String cardId;
        LiveLocalLifeCardData card_data;
        String grouponId;
        aCListenerS0S0512000_51.getClass();
        String simpleName = null;
        if (!AnonymousClass0528.LIZ(view)) {
            LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = ((ViewOnAttachStateChangeListenerC2343071Ggw) aCListenerS0S0512000_51.l0).a;
            String str4 = "";
            if (liveGoodsShelvesViewModel == null || (str = liveGoodsShelvesViewModel.a) == null) {
                str = "";
            }
            FragmentActivity fragmentActivity = (FragmentActivity) aCListenerS0S0512000_51.l1;
            LiveGoodsShelvesCard liveGoodsShelvesCard = (LiveGoodsShelvesCard) aCListenerS0S0512000_51.l2;
            String strIsPoiShow = LiveGoodShelvesShowAndClickTrackerKt.isPoiShow(liveGoodsShelvesCard, aCListenerS0S0512000_51.i6, (C1GSS) aCListenerS0S0512000_51.l3, (Boolean) aCListenerS0S0512000_51.l4);
            boolean zLJIJ = C2343111Gh0.LJIJ(((ViewOnAttachStateChangeListenerC2343071Ggw) aCListenerS0S0512000_51.l0).M);
            Boolean boolValueOf = Boolean.valueOf(aCListenerS0S0512000_51.z5);
            Integer numValueOf = Integer.valueOf(aCListenerS0S0512000_51.i7);
            C1GSS c1gss = (C1GSS) aCListenerS0S0512000_51.l3;
            if (c1gss != null) {
                str2 = c1gss.LIZ;
                str3 = c1gss.LIZLLL;
            } else {
                str2 = null;
                str3 = null;
            }
            LiveGoodShelvesShowAndClickTrackerKt.sendCardClickLog(str, fragmentActivity, liveGoodsShelvesCard, strIsPoiShow, "card", zLJIJ, "shelf", boolValueOf, numValueOf, str2, str3, C2343111Gh0.LJIIZILJ((LiveGoodsShelvesCard) aCListenerS0S0512000_51.l2, aCListenerS0S0512000_51.i7));
            C2340481Gcl c2340481Gcl = C2340481Gcl.LIZ;
            InterfaceC2341191Gdu interfaceC2341191GduLJI = LiveLifeSaaSUtil.LJI();
            JSONObject jSONObject = new JSONObject();
            LiveGoodsShelvesCard liveGoodsShelvesCard2 = (LiveGoodsShelvesCard) aCListenerS0S0512000_51.l2;
            if (liveGoodsShelvesCard2 != null && (card_data = liveGoodsShelvesCard2.getCard_data()) != null && (grouponId = card_data.getGrouponId()) != null) {
                jSONObject.put("groupon_id", grouponId);
            }
            interfaceC2341191GduLJI.LIZJ("live_shelf_groupon_click", "landing_page", jSONObject);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LiveGoodsShelvesCard liveGoodsShelvesCard3 = (LiveGoodsShelvesCard) aCListenerS0S0512000_51.l2;
            if (liveGoodsShelvesCard3 != null && (cardId = liveGoodsShelvesCard3.getCardId()) != null) {
                str4 = cardId;
            }
            linkedHashMap.put("card_id", str4);
            C2322351Foc.LIZ("shelf_card_click", linkedHashMap);
            ((ViewOnAttachStateChangeListenerC2343071Ggw) aCListenerS0S0512000_51.l0).m2((LiveGoodsShelvesCard) aCListenerS0S0512000_51.l2);
            HostServiceUtilsKt.LJJLIIIJ().LIZ("live_life_shelf_card_click");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0512000_51.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.lo.l.goo1.vie.LiveLocalLifeGoodsShelvesViewHolder$bind$1", "com_bytedance_locallife_live_goodsshelves_viewholder_LiveLocalLifeGoodsShelvesViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS0S0512000_51 aCListenerS0S0512000_51, View view) throws JSONException {
        String str;
        String str2;
        String str3;
        String cardId;
        com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveLocalLifeCardData card_data;
        String grouponId;
        aCListenerS0S0512000_51.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = ((LiveLocalLifeGoodsShelvesViewHolder) aCListenerS0S0512000_51.l0).a;
            String str4 = "";
            if (liveGoodsShelvesViewModel == null || (str = liveGoodsShelvesViewModel.a) == null) {
                str = "";
            }
            FragmentActivity fragmentActivity = (FragmentActivity) aCListenerS0S0512000_51.l1;
            com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard liveGoodsShelvesCard = (com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard) aCListenerS0S0512000_51.l2;
            String strLJIIJ = C2343131Gh2.LJIIJ(liveGoodsShelvesCard, aCListenerS0S0512000_51.i6, (C1GS9) aCListenerS0S0512000_51.l3, (Boolean) aCListenerS0S0512000_51.l4);
            boolean zLJIJ = C2343121Gh1.LJIJ(((LiveLocalLifeGoodsShelvesViewHolder) aCListenerS0S0512000_51.l0).M);
            Boolean boolValueOf = Boolean.valueOf(aCListenerS0S0512000_51.z5);
            Integer numValueOf = Integer.valueOf(aCListenerS0S0512000_51.i7);
            C1GS9 c1gs9 = (C1GS9) aCListenerS0S0512000_51.l3;
            if (c1gs9 != null) {
                str2 = c1gs9.LIZ;
                str3 = c1gs9.LIZLLL;
            } else {
                str2 = null;
                str3 = null;
            }
            C2343131Gh2.LJIIJJI(str, fragmentActivity, liveGoodsShelvesCard, strLJIIJ, "card", zLJIJ, "shelf", boolValueOf, numValueOf, str2, str3, C2343121Gh1.LJIIZILJ((com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard) aCListenerS0S0512000_51.l2, aCListenerS0S0512000_51.i7));
            LiveLocalLifeUtil.LJ();
            C19FC c19fc = C19FC.LIZ;
            JSONObject jSONObject = new JSONObject();
            com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard liveGoodsShelvesCard2 = (com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard) aCListenerS0S0512000_51.l2;
            if (liveGoodsShelvesCard2 != null && (card_data = liveGoodsShelvesCard2.getCard_data()) != null && (grouponId = card_data.getGrouponId()) != null) {
                jSONObject.put("groupon_id", grouponId);
            }
            c19fc.LIZJ("live_shelf_groupon_click", "landing_page", jSONObject);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard liveGoodsShelvesCard3 = (com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard) aCListenerS0S0512000_51.l2;
            if (liveGoodsShelvesCard3 != null && (cardId = liveGoodsShelvesCard3.getCardId()) != null) {
                str4 = cardId;
            }
            linkedHashMap.put("card_id", str4);
            C2322381Fof.LIZ("shelf_card_click", linkedHashMap);
            ((LiveLocalLifeGoodsShelvesViewHolder) aCListenerS0S0512000_51.l0).m2((com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard) aCListenerS0S0512000_51.l2);
            C2238841CdD.LIZ(new C20300514Oq("live_life_shelf_card_click"));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0512000_51.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.goo1.vie.LiveLocalLifeGoodsShelvesViewHolder$bind$1", "com_ss_android_ugc_aweme_live_goodsshelves_viewholder_LiveLocalLifeGoodsShelvesViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS0S0512000_51(Object obj, Object obj2, Object obj3, int i, Object obj4, Object obj5, boolean z, int i2, int i3) {
        this.$t = i3;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.i6 = i;
        this.l3 = obj4;
        this.l4 = obj5;
        this.z5 = z;
        this.i7 = i2;
    }
}
