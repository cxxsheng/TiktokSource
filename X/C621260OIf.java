package X;

import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.IPromotionListEventAction;
import com.bytedance.android.ec.common.api.IPromotionListItem;
import com.bytedance.android.ec.model.response.ECPromotion;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.vision.result.panel.widget.PhotoSearchAppbarLayout;
import defpackage.v2;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0OIf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C621260OIf extends FrameLayout {
    public final ViewGroup a;
    public IPromotionListItem b;
    public ILivePromotionCard c;
    public IPromotionListEventAction d;
    public View e;
    public ItemMobParam f;
    public ECPromotion g;
    public C0OP6 h;
    public C0OPG i;
    public final HashMap<String, String> j;

    public final IPromotionListEventAction getEventAction() {
        return this.d;
    }

    public final IPromotionListItem getIPromotionItemView() {
        return this.b;
    }

    public final ECPromotion getMECPromotion() {
        return this.g;
    }

    public final C0OPG getMECPromotionV2() {
        return this.i;
    }

    public final C0OP6 getMUIPromotion() {
        return this.h;
    }

    public final HashMap<String, String> getMap() {
        return this.j;
    }

    public final ViewGroup getParentView() {
        return this.a;
    }

    public final View getProductCardView() {
        return this.e;
    }

    public final ILivePromotionCard getPromotionCard() {
        return this.c;
    }

    public final ItemMobParam getSearchParam() {
        return this.f;
    }

    public final void setEventAction(IPromotionListEventAction iPromotionListEventAction) {
        this.d = iPromotionListEventAction;
    }

    public final void setIPromotionItemView(IPromotionListItem iPromotionListItem) {
        this.b = iPromotionListItem;
    }

    public final void setMECPromotion(ECPromotion eCPromotion) {
        this.g = eCPromotion;
    }

    public final void setMECPromotionV2(C0OPG c0opg) {
        this.i = c0opg;
    }

    public final void setMUIPromotion(C0OP6 c0op6) {
        this.h = c0op6;
    }

    public final void setProductCardView(View view) {
        this.e = view;
    }

    public final void setPromotionCard(ILivePromotionCard iLivePromotionCard) {
        this.c = iLivePromotionCard;
    }

    public final void setSearchParam(ItemMobParam itemMobParam) {
        this.f = itemMobParam;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.sea.pho10", "com_ss_android_ugc_aweme_commerce_sdk_search_PhotoSearchPromotionListItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C621260OIf(PhotoSearchAppbarLayout photoSearchAppbarLayout, Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = photoSearchAppbarLayout;
        setBackgroundResource(R.drawable.__res_0x7f081a49);
        this.j = new HashMap<>();
    }

    public static void LIZ(String str, JSONObject jSONObject) throws JSONException {
        jSONObject.put("search_params", str);
        jSONObject.remove("search_params_backup");
        JSONObject jSONObjectLIZLLL = C1027390cjW.LIZLLL(jSONObject.optString("live_tracker_params"));
        jSONObjectLIZLLL.remove("search_params");
        jSONObjectLIZLLL.remove("search_params_backup");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZLLL);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        jSONObject.put("live_tracker_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    public static String LIZJ(String str, String str2) {
        try {
            JSONObject jSONObjectLJ = C1027390cjW.LJ(Uri.decode(str));
            if (jSONObjectLJ != null) {
                LIZ(str2, jSONObjectLJ);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJ);
                if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString != null) {
                    String strEncode = Uri.encode(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    if (strEncode != null) {
                        return strEncode;
                    }
                }
            }
            return str;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.sea.pho10", "geseaenti", "java/lang/Exception", ProfileManager.VERSION);
            return str;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(22:35|(1:40)(1:39)|(7:(26:42|(0)(1:46)|49|(4:195|55|191|56)|61|(1:63)(1:69)|64|(1:66)(1:68)|67|70|71|72|187|(18:205|76|(0)(1:82)|83|86|(9:203|88|89|(3:197|91|(5:93|(0)|189|100|(1:102)))|185|95|189|100|(0))|103|(1:105)|193|106|(2:109|107)|213|110|(1:114)|115|(1:117)(1:119)|118|(23:209|121|(1:123)|124|207|(2:(2:127|130)(1:128)|131)(1:129)|132|137|(1:139)|140|(3:211|142|(1:144))|145|(1:147)|(2:149|151)(1:150)|152|(1:154)(1:156)|155|159|(1:161)|162|201|171|(1:173))(0))|75|83|86|(0)|103|(0)|193|106|(1:107)|213|110|(6:112|114|115|(0)(0)|118|(0)(0))(0))(1:47)|193|106|(1:107)|213|110|(0)(0))|48|49|(6:51|53|195|55|191|56)|61|(0)(0)|64|(0)(0)|67|70|71|72|187|(0)|75|83|86|(0)|103|(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(6:203|88|89|(4:(3:197|91|(5:93|(0)|189|100|(1:102)))|189|100|(0))|185|95) */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x03ce, code lost:
    
        r3 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01cf, code lost:
    
        r3 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01ed A[Catch: Exception -> 0x03cc, TryCatch #3 {Exception -> 0x03cc, blocks: (B:100:0x01d5, B:102:0x01ed, B:103:0x01f0, B:105:0x0200, B:112:0x0236, B:115:0x0241, B:117:0x0249, B:118:0x02cc), top: B:189:0x01d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0200 A[Catch: Exception -> 0x03cc, TRY_LEAVE, TryCatch #3 {Exception -> 0x03cc, blocks: (B:100:0x01d5, B:102:0x01ed, B:103:0x01f0, B:105:0x0200, B:112:0x0236, B:115:0x0241, B:117:0x0249, B:118:0x02cc), top: B:189:0x01d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x021c A[Catch: Exception -> 0x03ca, LOOP:0: B:107:0x0216->B:109:0x021c, LOOP_END, TRY_LEAVE, TryCatch #5 {Exception -> 0x03ca, blocks: (B:106:0x0205, B:107:0x0216, B:109:0x021c, B:137:0x0326, B:140:0x032d, B:159:0x0388, B:162:0x038f, B:158:0x037c, B:136:0x031a, B:142:0x0331, B:145:0x0338, B:147:0x0346, B:151:0x0350, B:152:0x0358, B:154:0x0366, B:155:0x0375), top: B:193:0x0205, inners: #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0236 A[Catch: Exception -> 0x03cc, TRY_ENTER, TryCatch #3 {Exception -> 0x03cc, blocks: (B:100:0x01d5, B:102:0x01ed, B:103:0x01f0, B:105:0x0200, B:112:0x0236, B:115:0x0241, B:117:0x0249, B:118:0x02cc), top: B:189:0x01d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0249 A[Catch: Exception -> 0x03cc, TryCatch #3 {Exception -> 0x03cc, blocks: (B:100:0x01d5, B:102:0x01ed, B:103:0x01f0, B:105:0x0200, B:112:0x0236, B:115:0x0241, B:117:0x0249, B:118:0x02cc), top: B:189:0x01d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0346 A[Catch: all -> 0x037b, TryCatch #14 {all -> 0x037b, blocks: (B:142:0x0331, B:145:0x0338, B:147:0x0346, B:151:0x0350, B:152:0x0358, B:154:0x0366, B:155:0x0375), top: B:211:0x0331, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0366 A[Catch: all -> 0x037b, TryCatch #14 {all -> 0x037b, blocks: (B:142:0x0331, B:145:0x0338, B:147:0x0346, B:151:0x0350, B:152:0x0358, B:154:0x0366, B:155:0x0375), top: B:211:0x0331, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03ff A[Catch: Exception -> 0x0434, TryCatch #9 {Exception -> 0x0434, blocks: (B:171:0x03d2, B:173:0x03ff, B:174:0x0429), top: B:201:0x03d2 }] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x01b1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0183 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0331 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ad A[Catch: Exception -> 0x0436, TryCatch #8 {Exception -> 0x0436, blocks: (B:3:0x001b, B:10:0x0048, B:12:0x005e, B:14:0x006a, B:15:0x006e, B:24:0x00a9, B:26:0x00ad, B:27:0x00af, B:29:0x00b5, B:33:0x00c0, B:35:0x00d0, B:37:0x00d4, B:39:0x00d8, B:42:0x00e0, B:44:0x00e6, B:46:0x00f0, B:51:0x00fc, B:53:0x0106, B:60:0x0128, B:61:0x0134, B:63:0x013c, B:64:0x013e, B:66:0x0157, B:67:0x0159, B:71:0x0175, B:16:0x0071, B:20:0x0090, B:22:0x009c, B:23:0x00a7), top: B:199:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b5 A[Catch: Exception -> 0x0436, TryCatch #8 {Exception -> 0x0436, blocks: (B:3:0x001b, B:10:0x0048, B:12:0x005e, B:14:0x006a, B:15:0x006e, B:24:0x00a9, B:26:0x00ad, B:27:0x00af, B:29:0x00b5, B:33:0x00c0, B:35:0x00d0, B:37:0x00d4, B:39:0x00d8, B:42:0x00e0, B:44:0x00e6, B:46:0x00f0, B:51:0x00fc, B:53:0x0106, B:60:0x0128, B:61:0x0134, B:63:0x013c, B:64:0x013e, B:66:0x0157, B:67:0x0159, B:71:0x0175, B:16:0x0071, B:20:0x0090, B:22:0x009c, B:23:0x00a7), top: B:199:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x013c A[Catch: Exception -> 0x0436, TryCatch #8 {Exception -> 0x0436, blocks: (B:3:0x001b, B:10:0x0048, B:12:0x005e, B:14:0x006a, B:15:0x006e, B:24:0x00a9, B:26:0x00ad, B:27:0x00af, B:29:0x00b5, B:33:0x00c0, B:35:0x00d0, B:37:0x00d4, B:39:0x00d8, B:42:0x00e0, B:44:0x00e6, B:46:0x00f0, B:51:0x00fc, B:53:0x0106, B:60:0x0128, B:61:0x0134, B:63:0x013c, B:64:0x013e, B:66:0x0157, B:67:0x0159, B:71:0x0175, B:16:0x0071, B:20:0x0090, B:22:0x009c, B:23:0x00a7), top: B:199:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0157 A[Catch: Exception -> 0x0436, TryCatch #8 {Exception -> 0x0436, blocks: (B:3:0x001b, B:10:0x0048, B:12:0x005e, B:14:0x006a, B:15:0x006e, B:24:0x00a9, B:26:0x00ad, B:27:0x00af, B:29:0x00b5, B:33:0x00c0, B:35:0x00d0, B:37:0x00d4, B:39:0x00d8, B:42:0x00e0, B:44:0x00e6, B:46:0x00f0, B:51:0x00fc, B:53:0x0106, B:60:0x0128, B:61:0x0134, B:63:0x013c, B:64:0x013e, B:66:0x0157, B:67:0x0159, B:71:0x0175, B:16:0x0071, B:20:0x0090, B:22:0x009c, B:23:0x00a7), top: B:199:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0171  */
    /* JADX WARN: Type inference failed for: r3v103, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.String r52, java.lang.String r53, X.InterfaceC621280OIh r54) {
        /*
            Method dump skipped, instructions count: 1092
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C621260OIf.LIZIZ(java.lang.String, java.lang.String, X.0OIh):void");
    }
}
