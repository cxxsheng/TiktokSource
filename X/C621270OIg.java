package X;

import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchMobParam;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0OIg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C621270OIg extends RecyclerView.ViewHolder implements ICommonSearchViewHolder {
    public final FrameLayout a;
    public final ViewGroup b;
    public ILivePromotionCard c;
    public View d;
    public C0OP6 e;
    public ECSearchMobParam f;
    public ECSearchParam g;
    public final HashMap<String, String> h;

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    public final boolean LLLLLLZZ(String str) {
        return true;
    }

    @Override // X.InterfaceC891790Yru
    public final void onViewDetachedFromWindow() {
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    public final void onAdapterViewRecycled() {
        ILivePromotionCard iLivePromotionCard;
        ICommonSearchViewHolder.DefaultImpls.onAdapterViewRecycled(this);
        if (ABManager.getInstance().getIntValue(true, "ec_live_search_promotion_card_release", 31744, 1) == 1 && (iLivePromotionCard = this.c) != null) {
            iLivePromotionCard.release();
        }
    }

    @Override // X.InterfaceC891790Yru
    public final void onViewAttachedToWindow() {
        Integer numValueOf;
        C0OP6 c0op6 = this.e;
        if (c0op6 != null) {
            numValueOf = Integer.valueOf(c0op6.getIronIndex());
        } else {
            numValueOf = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("a1.b00325.c9204.d4334_i");
        sb.append(numValueOf);
        String strRelease = StringBuilderCache.release(sb);
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via((View) this.b);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        for (Map.Entry<String, Object> entry : btmSDK.createReportParams(strRelease, pageFinderVia).entrySet()) {
            this.h.put(entry.getKey(), String.valueOf(entry.getValue()));
        }
        Worker.postWorker(new RunnableC621240OId(this, "search_result_show"));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C621270OIg(ViewGroup parent, FrameLayout view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.a = view;
        this.b = parent;
        this.h = new HashMap<>();
    }

    public static void h2(String str, JSONObject jSONObject) throws JSONException {
        jSONObject.put("search_params", str);
        jSONObject.remove("search_params_backup");
        JSONObject jSONObjectLIZLLL = C1027390cjW.LIZLLL(jSONObject.optString("live_tracker_params"));
        jSONObjectLIZLLL.remove("search_params");
        jSONObjectLIZLLL.remove("search_params_backup");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZLLL);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        jSONObject.put("live_tracker_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    public static String i2(String str, String str2) {
        try {
            JSONObject jSONObjectLJ = C1027390cjW.LJ(Uri.decode(str));
            if (jSONObjectLJ != null) {
                h2(str2, jSONObjectLJ);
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.sea.pro32", "geseaenti", "java/lang/Exception", ProfileManager.VERSION);
            return str;
        }
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder, X.InterfaceC890150YpG
    public final void setMobParam(ECSearchMobParam param, ECSearchParam eCSearchParam) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.f = param;
        this.g = eCSearchParam;
        this.h.put("log_pb", GsonProtectorUtils.toJson(new Gson(), param.LJFF));
        this.h.put("impr_id", param.LJ);
        this.h.put("search_id", param.LIZLLL);
        this.h.put("search_keyword", param.LIZ);
        this.h.put("rank", String.valueOf(param.LJII));
        this.h.put("enter_from", param.LIZJ);
        this.h.put("is_aladdin", String.valueOf(param.LJIIIZ));
        this.h.put("token_type", param.LJI);
        this.h.put("result_source", param.LJIIJJI);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0203 A[Catch: Exception -> 0x0461, TryCatch #14 {Exception -> 0x0461, blocks: (B:101:0x01ed, B:103:0x0203, B:104:0x0206), top: B:223:0x01ed }] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0214 A[Catch: Exception -> 0x045f, TRY_LEAVE, TryCatch #7 {Exception -> 0x045f, blocks: (B:105:0x0208, B:107:0x0214, B:112:0x0246, B:114:0x024a, B:115:0x024e, B:117:0x0256, B:118:0x02d5), top: B:210:0x0208 }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0230 A[Catch: Exception -> 0x046a, LOOP:0: B:109:0x022a->B:111:0x0230, LOOP_END, TRY_LEAVE, TryCatch #2 {Exception -> 0x046a, blocks: (B:108:0x0219, B:109:0x022a, B:111:0x0230), top: B:200:0x0219 }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x024a A[Catch: Exception -> 0x045f, TryCatch #7 {Exception -> 0x045f, blocks: (B:105:0x0208, B:107:0x0214, B:112:0x0246, B:114:0x024a, B:115:0x024e, B:117:0x0256, B:118:0x02d5), top: B:210:0x0208 }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0256 A[Catch: Exception -> 0x045f, TryCatch #7 {Exception -> 0x045f, blocks: (B:105:0x0208, B:107:0x0214, B:112:0x0246, B:114:0x024a, B:115:0x024e, B:117:0x0256, B:118:0x02d5), top: B:210:0x0208 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0404 A[Catch: Exception -> 0x045d, TryCatch #9 {Exception -> 0x045d, blocks: (B:139:0x0335, B:142:0x033c, B:161:0x0398, B:164:0x039f, B:166:0x0404, B:168:0x041a, B:170:0x041e, B:171:0x0422, B:173:0x0426, B:175:0x042a, B:177:0x043a, B:178:0x043d, B:160:0x038e, B:138:0x032b, B:144:0x0340, B:147:0x034a, B:149:0x0358, B:153:0x0362, B:154:0x036a, B:156:0x0378, B:157:0x0387), top: B:214:0x032b, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0340 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x019e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:229:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0157 A[Catch: Exception -> 0x0468, TryCatch #11 {Exception -> 0x0468, blocks: (B:3:0x0022, B:5:0x0029, B:7:0x002f, B:22:0x009b, B:24:0x00ae, B:26:0x00ba, B:27:0x00c0, B:28:0x00c2, B:30:0x00c8, B:34:0x00d3, B:36:0x00e3, B:38:0x00e7, B:40:0x00ed, B:41:0x00f1, B:43:0x00f5, B:45:0x00fb, B:47:0x0101, B:49:0x010b, B:54:0x0117, B:56:0x0121, B:63:0x0143, B:64:0x014d, B:66:0x0157, B:67:0x0159, B:69:0x0172, B:70:0x0174, B:74:0x0190, B:15:0x0063, B:17:0x007d, B:19:0x0089, B:20:0x0095), top: B:218:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0172 A[Catch: Exception -> 0x0468, TryCatch #11 {Exception -> 0x0468, blocks: (B:3:0x0022, B:5:0x0029, B:7:0x002f, B:22:0x009b, B:24:0x00ae, B:26:0x00ba, B:27:0x00c0, B:28:0x00c2, B:30:0x00c8, B:34:0x00d3, B:36:0x00e3, B:38:0x00e7, B:40:0x00ed, B:41:0x00f1, B:43:0x00f5, B:45:0x00fb, B:47:0x0101, B:49:0x010b, B:54:0x0117, B:56:0x0121, B:63:0x0143, B:64:0x014d, B:66:0x0157, B:67:0x0159, B:69:0x0172, B:70:0x0174, B:74:0x0190, B:15:0x0063, B:17:0x007d, B:19:0x0089, B:20:0x0095), top: B:218:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01e4 A[Catch: Exception -> 0x01ea, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x01ea, blocks: (B:91:0x01ce, B:98:0x01e4), top: B:202:0x01ce }] */
    /* JADX WARN: Type inference failed for: r10v20, types: [T, java.lang.String] */
    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLZ(java.lang.String r54, int r55, com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r56) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1142
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C621270OIg.LJLZ(java.lang.String, int, com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity):void");
    }
}
