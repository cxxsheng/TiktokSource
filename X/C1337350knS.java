package X;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0knS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1337350knS {
    public final Activity LIZ;
    public final NewFaceStickerBean LIZIZ;
    public final Aweme LIZJ;
    public final FeedParam LIZLLL;
    public final Bundle LJ;
    public final List<NewFaceStickerBean> LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final int LJIILJJIL;
    public final String LJIILL;
    public final String LJIILLIIL;
    public final C1337360knT LJIIZILJ;
    public final int LJIJ;
    public final String LJIJI;
    public String LJIJJ;
    public final String LJIJJLI;

    /* JADX WARN: Removed duplicated region for block: B:100:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0343 A[Catch: JSONException -> 0x034e, TRY_LEAVE, TryCatch #4 {JSONException -> 0x034e, blocks: (B:136:0x032c, B:138:0x0343), top: B:151:0x032c }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0225  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.util.Map<java.lang.String, java.lang.String> r31) {
        /*
            Method dump skipped, instructions count: 888
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1337350knS.LIZ(java.util.Map):void");
    }

    public C1337350knS(Activity activity, NewFaceStickerBean newFaceStickerBean, List<NewFaceStickerBean> list, Aweme aweme, FeedParam feedParam, Bundle bundle, String str) throws JSONException, NumberFormatException {
        this.LJFF = new ArrayList();
        this.LJIILJJIL = -1;
        this.LJIJ = 0;
        this.LIZ = activity;
        this.LIZIZ = newFaceStickerBean;
        this.LIZJ = aweme;
        this.LIZLLL = feedParam;
        this.LJ = bundle;
        this.LJFF = list;
        this.LJII = bundle.getString("feed_data_sticker_group_id", "");
        this.LJIIJJI = bundle.getString("sticker_id", "");
        try {
            this.LJIJ = Integer.parseInt(bundle.getString("activity_video_type", "0"));
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pa.pro10.pro47", "<i", "java/lang/NumberFormatException", ProfileManager.VERSION);
            this.LJIJ = 0;
        }
        this.LJIJI = bundle.getString("activity_extra_json");
        this.LJIJJ = bundle.getString("activity_mob_json");
        this.LJIJJLI = bundle.getString("activity_feed_json");
        String string = bundle.getString("id", "");
        this.LJI = string;
        this.LJIILIIL = bundle.getString("prop_search_params", "");
        if (TextUtils.isEmpty(string)) {
            this.LJI = bundle.getString("ids", "");
        }
        String string2 = bundle.getString("enter_from");
        this.LJIIIIZZ = string2;
        this.LJIIIZ = bundle.getString("extra_sticker_from", "");
        this.LJIIL = bundle.getString("shoot_enter_prop_detail_method");
        String string3 = bundle.getString("refer");
        this.LJIILLIIL = bundle.getString("activity_extra_json", "");
        this.LJIIJ = bundle.getString("track_params");
        if ("diary_prop_shoot".equals(string3)) {
            String string4 = bundle.getString("diary_task_info");
            if (TextUtils.isEmpty(str)) {
                this.LJIIIIZZ = "diary_page";
            }
            try {
                if (!TextUtils.isEmpty(string4)) {
                    JSONObject jSONObject = new JSONObject(string4);
                    this.LJIIZILJ = new C1337360knT(jSONObject.optString("task_key"), jSONObject.optString("task_id"), jSONObject.optString("task_name"));
                }
                JSONObject jSONObject2 = new JSONObject();
                int i = Integer.parseInt(bundle.getString("diary_type"));
                this.LJIILJJIL = i;
                jSONObject2.put("diary_type", i);
                this.LJIILL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            } catch (NumberFormatException | JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pa.pro10.pro47", "<i", "org/json/JSONException", ProfileManager.VERSION);
            }
        } else if (!"prop_card".equals(string2) && !"video_shoot_page".equals(string2)) {
            this.LJIIIIZZ = "prop_page";
        }
        if (!TextUtils.isEmpty(str)) {
            this.LJIIIIZZ = str;
        }
    }
}
