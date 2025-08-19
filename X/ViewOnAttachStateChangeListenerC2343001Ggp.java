package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.DisplayControl;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveLocalLifeCardData;
import com.ss.android.ugc.aweme.live.goodsshelves.manager.ShelfDefaultTabManager;
import com.ss.android.ugc.aweme.live.goodsshelves.service.LiveLocalLifeGoodsDisplayService;
import com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.ss.android.ugc.aweme.live.model.GroupPurchaseFlashSale;
import com.ss.android.ugc.aweme.live.model.LiveLocalLifeRoomInfo;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.1Ggp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class ViewOnAttachStateChangeListenerC2343001Ggp extends RecyclerView.ViewHolder implements View.OnAttachStateChangeListener {
    public static final /* synthetic */ int l = 0;
    public final Function0<Unit> a;
    public final LiveGoodsShelvesViewModel b;
    public int c;
    public FragmentActivity d;
    public LiveGoodsShelvesCard e;
    public Boolean f;
    public int g;
    public C1GS9 h;
    public Boolean i;
    public int j;
    public final Context k;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        LiveLocalLifeGoodsDisplayService.LIZ.addCurrentDisplayedGoods(this.e);
        this.a.invoke();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l2(java.util.Map<java.lang.String, ? extends java.lang.Object> r19) throws org.json.JSONException {
        /*
            r18 = this;
            r3 = r18
            com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel r0 = r3.b
            if (r0 == 0) goto Lae
            X.1Gfc r2 = r0.B
            if (r2 == 0) goto Lae
            int r1 = r3.j
            java.lang.String r0 = "button"
            r4 = r19
            boolean r1 = r2.LIZIZ(r1, r0, r4)
            r0 = 1
            if (r1 != r0) goto Lae
        L17:
            r4 = 0
            java.lang.String r2 = ""
            if (r0 != 0) goto L60
            com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel r0 = r3.b
            if (r0 == 0) goto L24
            java.lang.String r6 = r0.a
            if (r6 != 0) goto L25
        L24:
            r6 = r2
        L25:
            android.content.Context r7 = r3.k
            com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard r8 = r3.e
            int r5 = r3.g
            X.1GS9 r1 = r3.h
            java.lang.Boolean r0 = r3.i
            java.lang.String r9 = X.C2343131Gh2.LJIIJ(r8, r5, r1, r0)
            java.lang.String r10 = "button"
            com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard r0 = r3.e
            if (r0 == 0) goto Lac
            com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveLocalLifeCardData r0 = r0.getCard_data()
        L3d:
            boolean r11 = X.C2343121Gh1.LJIJ(r0)
            java.lang.String r12 = "shelf"
            java.lang.Boolean r13 = r3.f
            int r0 = r3.c
            java.lang.Integer r14 = java.lang.Integer.valueOf(r0)
            X.1GS9 r0 = r3.h
            if (r0 == 0) goto La9
            java.lang.String r15 = r0.LIZ
            java.lang.String r1 = r0.LIZLLL
        L53:
            com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard r5 = r3.e
            int r0 = r3.c
            java.lang.String r17 = X.C2343121Gh1.LJIIZILJ(r5, r0)
            r16 = r1
            X.C2343131Gh2.LJIIJJI(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
        L60:
            com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil.LJ()
            X.19FC r6 = X.C19FC.LIZ
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard r0 = r3.e
            if (r0 == 0) goto L7f
            com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveLocalLifeCardData r0 = r0.getCard_data()
            if (r0 == 0) goto L7f
            java.lang.String r1 = r0.getGrouponId()
            if (r1 == 0) goto L7f
            java.lang.String r0 = "groupon_id"
            r5.put(r0, r1)
        L7f:
            java.lang.String r0 = "live_shelf_groupon_click"
            java.lang.String r1 = "landing_page"
            r6.LIZJ(r0, r1, r5)
            com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil.LJ()
            java.lang.String r0 = "live_life_project_click_card"
            r6.LIZJ(r0, r1, r4)
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard r0 = r3.e
            if (r0 == 0) goto L9e
            java.lang.String r0 = r0.getCardId()
            if (r0 == 0) goto L9e
            r2 = r0
        L9e:
            java.lang.String r0 = "card_id"
            r1.put(r0, r2)
            java.lang.String r0 = "shelf_button_click"
            X.C2322381Fof.LIZ(r0, r1)
            return
        La9:
            r15 = r4
            r1 = r4
            goto L53
        Lac:
            r0 = r4
            goto L3d
        Lae:
            r0 = 0
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnAttachStateChangeListenerC2343001Ggp.l2(java.util.Map):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:162:0x0264  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(java.util.Map r25, boolean r26) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 622
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnAttachStateChangeListenerC2343001Ggp.h2(java.util.Map, boolean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnAttachStateChangeListenerC2343001Ggp(View itemView, Function0<Unit> checkShowListener, LiveGoodsShelvesViewModel liveGoodsShelvesViewModel) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(checkShowListener, "checkShowListener");
        this.a = checkShowListener;
        this.b = liveGoodsShelvesViewModel;
        this.c = ShelfDefaultTabManager.LIZIZ();
        this.i = Boolean.FALSE;
        this.j = -1;
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.k = context;
        if (!(this instanceof C1511400pKB)) {
            itemView.addOnAttachStateChangeListener(this);
        }
    }

    public final HashMap<String, String> i2(LiveGoodsShelvesCard liveGoodsShelvesCard, boolean z, Map<String, String> map) throws JSONException {
        String str;
        Map<String, Object> commonSession;
        boolean z2;
        String str2;
        String component_id;
        String str3;
        String request_id;
        String cli_extra;
        String str4;
        Map<String, String> extraSession;
        String str5;
        String str6;
        MutableLiveData<LiveGoodsShelvesResponse> mutableLiveData;
        LiveGoodsShelvesResponse value;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = this.b;
        String str7 = "";
        if (liveGoodsShelvesViewModel == null || (str = liveGoodsShelvesViewModel.a) == null) {
            str = "";
        }
        String str8 = null;
        if (liveGoodsShelvesViewModel != null && (mutableLiveData = liveGoodsShelvesViewModel.b) != null && (value = mutableLiveData.getValue()) != null) {
            commonSession = value.getCommonSession();
        } else {
            commonSession = null;
        }
        HashMap<String, String> mapLIZIZ = C2340441Gch.LIZIZ(str, commonSession);
        C1GS9 c1gs9 = this.h;
        if (c1gs9 != null && c1gs9.LJFF) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        mapLIZIZ.put("is_high_shelf", str2);
        if (liveGoodsShelvesCard == null || (component_id = liveGoodsShelvesCard.getComponent_id()) == null) {
            component_id = "";
        }
        mapLIZIZ.put("product_id", component_id);
        if (z) {
            mapLIZIZ.put("detail_enter_page", "livebroadcasting");
            LiveGoodsShelvesViewModel liveGoodsShelvesViewModel2 = this.b;
            if (liveGoodsShelvesViewModel2 == null || (str6 = liveGoodsShelvesViewModel2.a) == null) {
                str6 = "";
            }
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            mapLIZIZ.put("detail_enter_method", C2343121Gh1.LJIIJJI(str6, context));
        } else {
            mapLIZIZ.put("confirm_enter_page", "livebroadcasting");
            LiveGoodsShelvesViewModel liveGoodsShelvesViewModel3 = this.b;
            if (liveGoodsShelvesViewModel3 == null || (str3 = liveGoodsShelvesViewModel3.a) == null) {
                str3 = "";
            }
            mapLIZIZ.put("confirm_enter_method", C2343121Gh1.LJIIJJI(str3, this.k));
        }
        mapLIZIZ.put("is_recommend_product", "0");
        if (liveGoodsShelvesCard == null || (request_id = liveGoodsShelvesCard.getRequest_id()) == null) {
            request_id = "";
        }
        mapLIZIZ.put("spu_rec_req_id", request_id);
        if (liveGoodsShelvesCard == null || (cli_extra = liveGoodsShelvesCard.getCli_extra()) == null) {
            cli_extra = "";
        }
        mapLIZIZ.put("server_parameter", cli_extra);
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel4 = this.b;
        if (liveGoodsShelvesViewModel4 == null || (str4 = liveGoodsShelvesViewModel4.a) == null) {
            str4 = "";
        }
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfoLJFF = LiveLocalLifeUtil.LJFF(str4);
        if (C2340461Gcj.LIZJ(liveLocalLifeRoomInfoLJFF.getDeliveryStatusStart())) {
            mapLIZIZ.put("delivery_status_start", liveLocalLifeRoomInfoLJFF.getDeliveryStatusStart());
        }
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel5 = this.b;
        if (liveGoodsShelvesViewModel5 != null && (str5 = liveGoodsShelvesViewModel5.a) != null) {
            str7 = str5;
        }
        C1GS9 c1gs92 = this.h;
        int i = this.c;
        C2343121Gh1.LIZJ(str7, liveGoodsShelvesCard, mapLIZIZ, c1gs92, i, C2343121Gh1.LJIIZILJ(liveGoodsShelvesCard, i), map);
        C2343121Gh1.LJII(liveGoodsShelvesCard, mapLIZIZ);
        C1GS9 c1gs93 = this.h;
        if (c1gs93 != null) {
            str8 = c1gs93.LIZ;
        }
        C2343121Gh1.LIZ(liveGoodsShelvesCard, mapLIZIZ, str8, true);
        if (liveGoodsShelvesCard != null && (extraSession = liveGoodsShelvesCard.getExtraSession()) != null) {
            for (Map.Entry<String, String> entry : extraSession.entrySet()) {
                mapLIZIZ.put(entry.getKey(), entry.getValue());
            }
        }
        return mapLIZIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01ad A[Catch: Exception -> 0x023e, TryCatch #0 {Exception -> 0x023e, blocks: (B:56:0x00d7, B:58:0x00f5, B:61:0x00fa, B:63:0x0117, B:66:0x011c, B:68:0x0130, B:69:0x0134, B:71:0x013a, B:72:0x013e, B:76:0x0149, B:79:0x0151, B:82:0x0159, B:87:0x0164, B:88:0x0168, B:90:0x0179, B:99:0x0187, B:101:0x018d, B:102:0x0191, B:105:0x019b, B:107:0x01a2, B:110:0x01a7, B:112:0x01ad, B:113:0x01af, B:115:0x01b3, B:120:0x01bb, B:122:0x01c1, B:124:0x01e2, B:128:0x01ed, B:129:0x0200, B:131:0x0206, B:134:0x020b, B:136:0x020f, B:137:0x0213, B:139:0x021f, B:141:0x0225, B:142:0x0228, B:144:0x022d, B:145:0x022f, B:104:0x0197, B:49:0x00c6), top: B:152:0x00c6 }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01c1 A[Catch: Exception -> 0x023e, TryCatch #0 {Exception -> 0x023e, blocks: (B:56:0x00d7, B:58:0x00f5, B:61:0x00fa, B:63:0x0117, B:66:0x011c, B:68:0x0130, B:69:0x0134, B:71:0x013a, B:72:0x013e, B:76:0x0149, B:79:0x0151, B:82:0x0159, B:87:0x0164, B:88:0x0168, B:90:0x0179, B:99:0x0187, B:101:0x018d, B:102:0x0191, B:105:0x019b, B:107:0x01a2, B:110:0x01a7, B:112:0x01ad, B:113:0x01af, B:115:0x01b3, B:120:0x01bb, B:122:0x01c1, B:124:0x01e2, B:128:0x01ed, B:129:0x0200, B:131:0x0206, B:134:0x020b, B:136:0x020f, B:137:0x0213, B:139:0x021f, B:141:0x0225, B:142:0x0228, B:144:0x022d, B:145:0x022f, B:104:0x0197, B:49:0x00c6), top: B:152:0x00c6 }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x020f A[Catch: Exception -> 0x023e, TryCatch #0 {Exception -> 0x023e, blocks: (B:56:0x00d7, B:58:0x00f5, B:61:0x00fa, B:63:0x0117, B:66:0x011c, B:68:0x0130, B:69:0x0134, B:71:0x013a, B:72:0x013e, B:76:0x0149, B:79:0x0151, B:82:0x0159, B:87:0x0164, B:88:0x0168, B:90:0x0179, B:99:0x0187, B:101:0x018d, B:102:0x0191, B:105:0x019b, B:107:0x01a2, B:110:0x01a7, B:112:0x01ad, B:113:0x01af, B:115:0x01b3, B:120:0x01bb, B:122:0x01c1, B:124:0x01e2, B:128:0x01ed, B:129:0x0200, B:131:0x0206, B:134:0x020b, B:136:0x020f, B:137:0x0213, B:139:0x021f, B:141:0x0225, B:142:0x0228, B:144:0x022d, B:145:0x022f, B:104:0x0197, B:49:0x00c6), top: B:152:0x00c6 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x022d A[Catch: Exception -> 0x023e, TryCatch #0 {Exception -> 0x023e, blocks: (B:56:0x00d7, B:58:0x00f5, B:61:0x00fa, B:63:0x0117, B:66:0x011c, B:68:0x0130, B:69:0x0134, B:71:0x013a, B:72:0x013e, B:76:0x0149, B:79:0x0151, B:82:0x0159, B:87:0x0164, B:88:0x0168, B:90:0x0179, B:99:0x0187, B:101:0x018d, B:102:0x0191, B:105:0x019b, B:107:0x01a2, B:110:0x01a7, B:112:0x01ad, B:113:0x01af, B:115:0x01b3, B:120:0x01bb, B:122:0x01c1, B:124:0x01e2, B:128:0x01ed, B:129:0x0200, B:131:0x0206, B:134:0x020b, B:136:0x020f, B:137:0x0213, B:139:0x021f, B:141:0x0225, B:142:0x0228, B:144:0x022d, B:145:0x022f, B:104:0x0197, B:49:0x00c6), top: B:152:0x00c6 }] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k2(java.util.Map r24, boolean r25, java.util.Map r26) {
        /*
            Method dump skipped, instructions count: 597
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnAttachStateChangeListenerC2343001Ggp.k2(java.util.Map, boolean, java.util.Map):void");
    }

    public final void j2(Boolean bool, String str, Boolean bool2, Map<String, String> map, Map<String, ? extends Object> map2) {
        DisplayControl displayControl;
        LiveLocalLifeCardData card_data;
        Long stock;
        Long stock2;
        GroupPurchaseFlashSale flashSale;
        LiveLocalLifeCardData card_data2;
        l2(map2);
        LiveGoodsShelvesCard liveGoodsShelvesCard = this.e;
        LiveLocalLifeCardData card_data3 = null;
        if (liveGoodsShelvesCard != null && (card_data2 = liveGoodsShelvesCard.getCard_data()) != null) {
            displayControl = card_data2.getDisplayControl();
        } else {
            displayControl = null;
        }
        boolean zBooleanValue = false;
        if (displayControl != null) {
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                if (bool2 != null) {
                    zBooleanValue = bool2.booleanValue();
                }
                h2(map, zBooleanValue);
                return;
            } else {
                ToastUtils toastUtils = ToastUtils.INSTANCE;
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                if (str == null) {
                    str = "";
                }
                toastUtils.showToast(context, str, 0);
                return;
            }
        }
        LiveGoodsShelvesCard liveGoodsShelvesCard2 = this.e;
        if (liveGoodsShelvesCard2 != null) {
            card_data = liveGoodsShelvesCard2.getCard_data();
        } else {
            card_data = null;
        }
        if (!C2343121Gh1.LJIJJLI(card_data)) {
            ToastUtils toastUtils2 = ToastUtils.INSTANCE;
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            toastUtils2.showToast(context2, C2340461Gcj.LIZIZ(R.string.__res_0x7f115271), 0);
            return;
        }
        LiveGoodsShelvesCard liveGoodsShelvesCard3 = this.e;
        if (liveGoodsShelvesCard3 != null) {
            card_data3 = liveGoodsShelvesCard3.getCard_data();
        }
        if (!C2343121Gh1.LJIJ(card_data3) ? !(card_data3 == null || (stock = card_data3.getStock()) == null || stock.longValue() != 0) : !(card_data3 == null || (((stock2 = card_data3.getStock()) == null || stock2.longValue() != 0) && ((flashSale = card_data3.getFlashSale()) == null || flashSale.getLeftQuantity() != 0)))) {
            ToastUtils toastUtils3 = ToastUtils.INSTANCE;
            Context context3 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            toastUtils3.showToast(context3, C2340461Gcj.LIZIZ(R.string.__res_0x7f115272), 0);
            return;
        }
        if (bool2 != null) {
            zBooleanValue = bool2.booleanValue();
        }
        h2(map, zBooleanValue);
    }
}
