package X;

import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.locallife.core.service.LifeServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Gcq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2340531Gcq {
    public static final C2340531Gcq LIZ = new C2340531Gcq();

    public static void LIZIZ(String uniqueKey, String toPosition, Number pageType, C2342221GfZ c2342221GfZ) {
        long j;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl1;
        MutableLiveData<Boolean> mutableLiveData;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl12;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(toPosition, "toPosition");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        long jCurrentTimeMillis = System.currentTimeMillis();
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(uniqueKey);
        if (liveLocalLifeViewModelLIZ != null && (liveGoodsShelvesViewModelDl12 = liveLocalLifeViewModelLIZ.dl1(pageType)) != null) {
            j = liveGoodsShelvesViewModelDl12.r;
        } else {
            j = 0;
        }
        C2342261Gfd.LJ(jCurrentTimeMillis - j, toPosition, c2342221GfZ);
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(uniqueKey);
        if (liveLocalLifeViewModelLIZ2 != null && (liveGoodsShelvesViewModelDl1 = liveLocalLifeViewModelLIZ2.dl1(pageType)) != null && (mutableLiveData = liveGoodsShelvesViewModelDl1.j) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
    }

    public static void LIZ(C2340531Gcq c2340531Gcq, String uniqueKey, FragmentActivity fragmentActivity, String str, String str2, String str3, boolean z, Number number, C2342221GfZ c2342221GfZ, String str4, boolean z2, int i) {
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
        C2342221GfZ c2342221GfZ2 = null;
        if ((i & 128) == 0) {
            c2342221GfZ2 = c2342221GfZ;
        }
        if ((i & 256) != 0) {
            str7 = "";
        }
        if ((i & 512) != 0) {
            z3 = false;
        }
        c2340531Gcq.getClass();
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        String sessionId = str9;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Number pageType = number2;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if ((fragmentActivity instanceof FragmentActivity) && fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            if (str != null && str.length() != 0) {
                C2340481Gcl.LIZ.getClass();
                JSONObject jSONObjectLIZIZ = C2340481Gcl.LIZIZ(uniqueKey);
                if (jSONObjectLIZIZ != null) {
                    try {
                        String strOptString = jSONObjectLIZIZ.optString("is_other_channel");
                        Uri.Builder builderAppendQueryParameter = Uri.parse(str).buildUpon().appendQueryParameter("ad_session_id", jSONObjectLIZIZ.optString("room_id")).appendQueryParameter("enter_from_merge", jSONObjectLIZIZ.optString("enter_from_merge")).appendQueryParameter("enter_method", jSONObjectLIZIZ.optString("enter_method")).appendQueryParameter("action_type", jSONObjectLIZIZ.optString("action_type")).appendQueryParameter("video_id", jSONObjectLIZIZ.optString("video_id", "undefined")).appendQueryParameter("anchor_id", jSONObjectLIZIZ.optString("anchor_id")).appendQueryParameter("value", jSONObjectLIZIZ.optString("value", GeckoXAdapter.INVALID_BUCKET_ID)).appendQueryParameter("is_other_channel", strOptString).appendQueryParameter("creative_id", jSONObjectLIZIZ.optString("creative_id", GeckoXAdapter.INVALID_BUCKET_ID)).appendQueryParameter("request_id", jSONObjectLIZIZ.optString("request_id"));
                        if (strOptString != null && strOptString.length() != 0) {
                            str6 = ProfileManager.VERSION;
                        } else {
                            str6 = "0";
                        }
                        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("is_ad_live_event", str6).appendQueryParameter("skip_groupon_detail", "undefined").appendQueryParameter("trace_session_id", str9);
                        if (str8 == null) {
                            str8 = "";
                        }
                        Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("enterprise_tab_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C2343051Ggu.LJ(str8, jSONObjectLIZIZ)));
                        if (C2340471Gck.LIZJ(str7)) {
                            builderAppendQueryParameter3.appendQueryParameter("source_btm_token", str7);
                        }
                        if (C2340471Gck.LIZJ(jSONObjectLIZIZ.optString("log_extra"))) {
                            builderAppendQueryParameter3.appendQueryParameter("log_extra", jSONObjectLIZIZ.optString("log_extra"));
                        }
                        String string = builderAppendQueryParameter3.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "parse(url).buildUpon()\n …              .toString()");
                        str10 = string;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.l.uti.liv127", "hgoodetur", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
            if (z) {
                LIZIZ(uniqueKey, "card", number2, c2342221GfZ2);
                str5 = "shelf_card";
            } else {
                str5 = "explain_card";
            }
            ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
            InterfaceC1618660s7B liveGoodsDetailDialogFragment = ((InterfaceC1511230pJu) LifeServiceManager.LIZ(InterfaceC1511230pJu.class)).getLiveGoodsDetailDialogFragment(str10, z3, uniqueKey);
            if (liveGoodsDetailDialogFragment != null) {
                liveGoodsDetailDialogFragment.show(fragmentActivity, "live_goods_shelves_dialog_fragment");
                supportFragmentManager.executePendingTransactions();
            }
            C1512320pLf.LIZ(uniqueKey, "enterLifeProductDetail", str5, str10);
        }
    }
}
