package X;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.CreativeStickerAnchorConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.ugc.aweme.AwemeAigcStruct;
import java.util.Map;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* renamed from: X.0kpm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1338790kpm {
    public final View LIZ;
    public final TextView LIZIZ;
    public final TextView LIZJ;
    public final RemoteImageView LIZLLL;
    public String LJ;
    public JSONObject LJFF;
    public Map<String, String> LJI;
    public final C1384390m1K LJII = (C1384390m1K) CreativeStickerAnchorConfig.LIZIZ.getValue();

    public C1338790kpm(View view) {
        this.LIZ = view;
        if (view != null) {
            this.LIZIZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y5t);
            this.LIZLLL = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y4g);
            this.LIZJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.anm);
        }
    }

    public static boolean LIZ(Aweme aweme) {
        if (aweme.getAnchorInfo() != null && aweme.getAnchorInfo().getType().intValue() == 1002 && !TextUtils.isEmpty(aweme.getAnchorInfo().getTitle())) {
            return true;
        }
        return false;
    }

    public final void LIZIZ(final Aweme aweme, final String str, final String str2) {
        String strOptString;
        final String str3;
        JSONObject jSONObject = this.LJFF;
        final String id = "";
        if (jSONObject == null) {
            strOptString = "";
        } else {
            strOptString = jSONObject.optString("request_id");
        }
        final LogPbBean logPbBean = new LogPbBean();
        logPbBean.setImprId(strOptString);
        if (aweme.getAnchorInfo() != null) {
            id = aweme.getAnchorInfo().getId();
        }
        if (aweme.hasImageSticker == 1) {
            str3 = "photo_template_anchor";
        } else {
            str3 = "prop";
        }
        Task.call(new Callable() { // from class: X.0kpl
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C1338790kpm c1338790kpm = this.a;
                LogPbBean logPbBean2 = logPbBean;
                Aweme aweme2 = aweme;
                String str4 = id;
                String str5 = str3;
                String str6 = str2;
                String str7 = str;
                c1338790kpm.getClass();
                C1289540jYL c1289540jYL = new C1289540jYL();
                c1289540jYL.LIZIZ("log_pb", C1972707hK.LIZ.LIZ(logPbBean2));
                c1289540jYL.LIZIZ("author_id", aweme2.getAuthorUid());
                c1289540jYL.LIZIZ("group_id", aweme2.getAid());
                c1289540jYL.LIZIZ("enter_from", c1338790kpm.LJ);
                c1289540jYL.LIZIZ("prop_id", str4);
                c1289540jYL.LIZ(Integer.valueOf(aweme2.publishWay), "is_note");
                c1289540jYL.LIZIZ("anchor_type", str5);
                if ("general_search".equals(c1338790kpm.LJ)) {
                    Map<String, String> map = c1338790kpm.LJI;
                    if (map != null) {
                        c1289540jYL.LIZ(map, "search_params");
                    }
                    if (!TextUtils.isEmpty(str6)) {
                        c1289540jYL.LIZIZ("enter_method", str6);
                    }
                }
                AwemeAigcStruct awemeAigcStruct = aweme2.aigcInfo;
                if (awemeAigcStruct != null) {
                    int i = awemeAigcStruct.isStickerAigc;
                    boolean z = true;
                    if (i != 1) {
                        z = false;
                    }
                    c1289540jYL.LIZ(Boolean.valueOf(z), "is_sticker_aigc");
                    c1289540jYL.LIZIZ("original_prop_id", aweme2.aigcInfo.originalStickerId);
                }
                IExternalService orNull = IExternalService.Companion.getOrNull();
                if (orNull != null) {
                    String effectProvider = orNull.aiCreationService().getEffectProvider(aweme2);
                    if (!TextUtils.isEmpty(effectProvider)) {
                        c1289540jYL.LIZIZ("effect_provider", effectProvider);
                    }
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3(str7, c1289540jYL.LIZJ(), "com.ss.android.ugc.aweme.feed.ui.FeedStickerTagHelper", "com.ss.android.ugc.aweme.feed.ui.FeedStickerTagHelper", "lambda$mobShowOrClickTag$1", "(Lcom/ss/android/ugc/aweme/feed/model/LogPbBean;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;", "0");
                return null;
            }
        }, MobClickHelper.getExecutorService());
    }
}
