package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.discover.model.HotSearchAdData;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.search.mob.EnterTagDetailMobEvent;
import com.ss.android.ugc.aweme.search.mob.HotSearchKeywordMobEvent;
import com.ss.android.ugc.aweme.widget.flowlayout.FlowLayout;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.08W3, reason: invalid class name */
/* loaded from: classes45.dex */
public class C08W3 extends C0O6E<HotSearchItem> {
    public final /* synthetic */ C1320900kMv LJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08W3(C1320900kMv c1320900kMv, List list) {
        super(list);
        this.LJ = c1320900kMv;
    }

    @Override // X.C0O6E
    public final View LIZ(FlowLayout flowLayout, final int i, HotSearchItem hotSearchItem) throws Throwable {
        float fLIZIZ;
        final HotSearchItem hotSearchItem2 = hotSearchItem;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LJ.itemView.getContext()), R.layout.__res_0x7f0d3049, flowLayout, false);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2fv_res_0x7f0ab8f4);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.yui);
        if (hotSearchItem2.getType() == 0) {
            Map<Integer, Integer> map = C2076507y4.LIZ;
            Context context = this.LJ.itemView.getContext();
            int label = hotSearchItem2.getLabel();
            Intrinsics.checkNotNullParameter(context, "context");
            Drawable drawableLIZ = C2076607y5.LIZ(label, context);
            if (C2076607y5.LIZIZ(label, true, false) > 0.0f) {
                fLIZIZ = C2076607y5.LIZIZ(label, true, false);
            } else {
                fLIZIZ = 16.0f;
            }
            if (drawableLIZ != null) {
                drawableLIZ.setBounds(0, 0, (int) UIUtils.dip2Px(context, fLIZIZ), (int) UIUtils.dip2Px(context, 16.0f));
            }
            if (textView != null) {
                textView.setCompoundDrawables(null, null, drawableLIZ, null);
            }
        } else if (hotSearchItem2.getType() == 1) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            textView.setCompoundDrawablesWithIntrinsicBounds(this.LJ.itemView.getResources().getDrawable(R.drawable.__res_0x7f0855a5), (Drawable) null, (Drawable) null, (Drawable) null);
        }
        textView.setText(hotSearchItem2.getWord());
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new AbstractC1070060dqL() { // from class: X.0kMu
            @Override // X.AbstractC1070060dqL
            public final void LIZLLL(MotionEvent motionEvent, View view) throws JSONException {
                if (this.d.LJ.h != null) {
                    String str = "hot_search_keyword_click";
                    if (hotSearchItem2.getType() == 0) {
                        C1320900kMv c1320900kMv = this.d.LJ;
                        HotSearchItem hotSearchItem3 = hotSearchItem2;
                        int i2 = i;
                        c1320900kMv.getClass();
                        HotSearchKeywordMobEvent hotSearchKeywordMobEvent = new HotSearchKeywordMobEvent();
                        hotSearchKeywordMobEvent.LJJJJI("click");
                        hotSearchKeywordMobEvent.LJJIJIIJI(c1320900kMv.g);
                        hotSearchKeywordMobEvent.LJJI("key_word", hotSearchItem3.getWord());
                        hotSearchKeywordMobEvent.LJJI("key_word_type", "general_word");
                        hotSearchKeywordMobEvent.LJJLIIIJLJLI(Integer.valueOf(i2 + 1));
                        hotSearchKeywordMobEvent.post();
                        if (!TextUtils.equals(c1320900kMv.g, "hot_search_section_search")) {
                            str = "hot_search_keyword_click_detail";
                        }
                        if (hotSearchItem3.isAd()) {
                            HotSearchAdData adData = hotSearchItem3.getAdData();
                            FeedRawAdLogServiceImpl.LJLLI().LJIILL("click", adData.getClickTrackUrl(), Long.valueOf(adData.getCreativeId()), adData.getLogExtra());
                            C19810812Wh c19810812WhLIZ = C19810912Wi.LIZ();
                            c19810812WhLIZ.LIZ = "result_ad";
                            c19810812WhLIZ.LIZIZ = str;
                            c19810812WhLIZ.LJIIIZ(c1320900kMv.g);
                            c19810812WhLIZ.LJIIIIZZ(hotSearchItem3.getAdData().getLogExtra());
                            c19810812WhLIZ.LIZJ(Long.valueOf(hotSearchItem3.getAdData().getCreativeId()));
                            c19810812WhLIZ.LJIIJ(c1320900kMv.itemView.getContext());
                            C19810812Wh c19810812WhLIZ2 = C19810912Wi.LIZ();
                            c19810812WhLIZ2.LIZ = "result_ad";
                            c19810812WhLIZ2.LIZIZ = "click";
                            c19810812WhLIZ2.LJIIIIZZ(hotSearchItem3.getAdData().getLogExtra());
                            c19810812WhLIZ2.LIZJ(Long.valueOf(hotSearchItem3.getAdData().getCreativeId()));
                            c19810812WhLIZ2.LJIIJ(c1320900kMv.itemView.getContext());
                        }
                        C1320900kMv c1320900kMv2 = this.d.LJ;
                        c1320900kMv2.h.DO(hotSearchItem2, c1320900kMv2.g);
                        return;
                    }
                    if (hotSearchItem2.getType() != 1) {
                        return;
                    }
                    C1320900kMv c1320900kMv3 = this.d.LJ;
                    HotSearchItem hotSearchItem4 = hotSearchItem2;
                    int i3 = i;
                    c1320900kMv3.getClass();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("value", hotSearchItem4.getChallengeId());
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ada.hot19", "mhotseacha4itcle", "org/json/JSONException", ProfileManager.VERSION);
                    }
                    MobClick mobClickObtain = MobClick.obtain();
                    mobClickObtain.setEventName("challenge_click");
                    mobClickObtain.setLabelName("hot_search_board");
                    mobClickObtain.setJsonObject(jSONObject);
                    MobClickHelper.onEvent(mobClickObtain);
                    EnterTagDetailMobEvent enterTagDetailMobEvent = new EnterTagDetailMobEvent(null);
                    enterTagDetailMobEvent.LJJI("tag_id", hotSearchItem4.getChallengeId());
                    int i4 = i3 + 1;
                    enterTagDetailMobEvent.LJJLIIIJLJLI(Integer.valueOf(i4));
                    enterTagDetailMobEvent.LJJIJIIJI(c1320900kMv3.g);
                    enterTagDetailMobEvent.LJJLIIIJL(GsonProtectorUtils.toJson(new Gson(), hotSearchItem4.getLogPb()));
                    enterTagDetailMobEvent.post();
                    HotSearchKeywordMobEvent hotSearchKeywordMobEvent2 = new HotSearchKeywordMobEvent();
                    hotSearchKeywordMobEvent2.LJJJJI("click");
                    hotSearchKeywordMobEvent2.LJJIJIIJI(c1320900kMv3.g);
                    hotSearchKeywordMobEvent2.LJJI("key_word", hotSearchItem4.getWord());
                    hotSearchKeywordMobEvent2.LJJI("key_word_type", "tag");
                    hotSearchKeywordMobEvent2.LJJLIIIJLJLI(Integer.valueOf(i4));
                    hotSearchKeywordMobEvent2.post();
                    if (hotSearchItem4.isAd()) {
                        if (!TextUtils.equals(c1320900kMv3.g, "hot_search_section_search")) {
                            str = "hot_search_keyword_click_detail";
                        }
                        HotSearchAdData adData2 = hotSearchItem4.getAdData();
                        FeedRawAdLogServiceImpl.LJLLI().LJIILL("click", adData2.getClickTrackUrl(), Long.valueOf(adData2.getCreativeId()), adData2.getLogExtra());
                        C19810812Wh c19810812WhLIZ3 = C19810912Wi.LIZ();
                        c19810812WhLIZ3.LIZ = "result_ad";
                        c19810812WhLIZ3.LIZIZ = str;
                        c19810812WhLIZ3.LJIIIZ(c1320900kMv3.g);
                        c19810812WhLIZ3.LJIIIIZZ(hotSearchItem4.getAdData().getLogExtra());
                        c19810812WhLIZ3.LIZJ(Long.valueOf(hotSearchItem4.getAdData().getCreativeId()));
                        c19810812WhLIZ3.LJIIJ(c1320900kMv3.itemView.getContext());
                        C19810812Wh c19810812WhLIZ4 = C19810912Wi.LIZ();
                        c19810812WhLIZ4.LIZ = "result_ad";
                        c19810812WhLIZ4.LIZIZ = "click";
                        c19810812WhLIZ4.LJIIIIZZ(hotSearchItem4.getAdData().getLogExtra());
                        c19810812WhLIZ4.LIZJ(Long.valueOf(hotSearchItem4.getAdData().getCreativeId()));
                        c19810812WhLIZ4.LJIIJ(c1320900kMv3.itemView.getContext());
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("aweme://challenge/detail/");
                    sb.append(hotSearchItem2.getChallengeId());
                    String strRelease = StringBuilderCache.release(sb);
                    C2249061Cth.LIZLLL();
                    C2249061Cth.LJFF.LJIIIZ(strRelease);
                }
            }
        });
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
