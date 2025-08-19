package X;

import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import com.ss.android.ugc.aweme.poi.PoiLiveServiceDelegate;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Gcr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2340541Gcr {
    public static final C2340541Gcr LIZ = new C2340541Gcr();

    public static void LIZIZ(String uniqueKey, String toPosition, Number pageType, C2342251Gfc c2342251Gfc) {
        long j;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl1;
        MutableLiveData<Boolean> mutableLiveData;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl12;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(toPosition, "toPosition");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        long jCurrentTimeMillis = System.currentTimeMillis();
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(uniqueKey);
        if (liveLocalLifeViewModelLIZ != null && (liveGoodsShelvesViewModelDl12 = liveLocalLifeViewModelLIZ.dl1(pageType)) != null) {
            j = liveGoodsShelvesViewModelDl12.r;
        } else {
            j = 0;
        }
        C2342271Gfe.LJ(jCurrentTimeMillis - j, toPosition, c2342251Gfc);
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(uniqueKey);
        if (liveLocalLifeViewModelLIZ2 != null && (liveGoodsShelvesViewModelDl1 = liveLocalLifeViewModelLIZ2.dl1(pageType)) != null && (mutableLiveData = liveGoodsShelvesViewModelDl1.j) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
    }

    public static void LIZ(C2340541Gcr c2340541Gcr, String uniqueKey, FragmentActivity fragmentActivity, String str, String str2, String str3, boolean z, Number number, C2342251Gfc c2342251Gfc, String str4, boolean z2, int i) {
        FragmentManager supportFragmentManager;
        String str5;
        String str6;
        String str7 = str4;
        Number number2 = number;
        String str8 = str2;
        boolean z3 = z2;
        String str9 = str3;
        String str10 = "";
        if ((i & 16) != 0) {
            str9 = "";
        }
        if ((i & 64) != 0) {
            number2 = 1;
        }
        C2342251Gfc c2342251Gfc2 = null;
        if ((i & 128) == 0) {
            c2342251Gfc2 = c2342251Gfc;
        }
        if ((i & 256) != 0) {
            str7 = "";
        }
        if ((i & 512) != 0) {
            z3 = false;
        }
        c2340541Gcr.getClass();
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        String sessionId = str9;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Number pageType = number2;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if ((fragmentActivity instanceof FragmentActivity) && fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            if (str != null && str.length() != 0) {
                LiveLocalLifeUtil.LIZ.getClass();
                JSONObject jSONObjectLIZJ = LiveLocalLifeUtil.LIZJ(uniqueKey);
                if (jSONObjectLIZJ != null) {
                    try {
                        String strOptString = jSONObjectLIZJ.optString("is_other_channel");
                        Uri.Builder builderAppendQueryParameter = Uri.parse(str).buildUpon().appendQueryParameter("ad_session_id", jSONObjectLIZJ.optString("room_id")).appendQueryParameter("enter_from_merge", jSONObjectLIZJ.optString("enter_from_merge")).appendQueryParameter("enter_method", jSONObjectLIZJ.optString("enter_method")).appendQueryParameter("action_type", jSONObjectLIZJ.optString("action_type")).appendQueryParameter("video_id", jSONObjectLIZJ.optString("video_id", "undefined")).appendQueryParameter("anchor_id", jSONObjectLIZJ.optString("anchor_id")).appendQueryParameter("value", jSONObjectLIZJ.optString("value", GeckoXAdapter.INVALID_BUCKET_ID)).appendQueryParameter("is_other_channel", strOptString).appendQueryParameter("creative_id", jSONObjectLIZJ.optString("creative_id", GeckoXAdapter.INVALID_BUCKET_ID)).appendQueryParameter("request_id", jSONObjectLIZJ.optString("request_id"));
                        if (strOptString != null && strOptString.length() != 0) {
                            str6 = ProfileManager.VERSION;
                        } else {
                            str6 = "0";
                        }
                        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("is_ad_live_event", str6).appendQueryParameter("skip_groupon_detail", "undefined").appendQueryParameter("trace_session_id", str9);
                        if (str8 == null) {
                            str8 = "";
                        }
                        Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("enterprise_tab_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C2343061Ggv.LJ(str8, jSONObjectLIZJ)));
                        if (StringExtKt.isNotNullOrEmpty(str7)) {
                            builderAppendQueryParameter3.appendQueryParameter("source_btm_token", str7);
                        }
                        if (StringExtKt.isNotNullOrEmpty(jSONObjectLIZJ.optString("log_extra"))) {
                            builderAppendQueryParameter3.appendQueryParameter("log_extra", jSONObjectLIZJ.optString("log_extra"));
                        }
                        String string = builderAppendQueryParameter3.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        str10 = string;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.uti.liv127", "hgoodetur", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
            if (z) {
                LIZIZ(uniqueKey, "card", number2, c2342251Gfc2);
                str5 = "shelf_card";
            } else {
                str5 = "explain_card";
            }
            InterfaceC1618660s7B liveGoodsDetailDialogFragment = PoiLiveServiceDelegate.LJIL().getLiveGoodsDetailDialogFragment(str10, z3, uniqueKey);
            if (liveGoodsDetailDialogFragment != null) {
                liveGoodsDetailDialogFragment.show(fragmentActivity, "live_goods_shelves_dialog_fragment");
                supportFragmentManager.executePendingTransactions();
            }
            C1512330pLg.LIZ(uniqueKey, "enterLifeProductDetail", str5, str10);
        }
    }
}
