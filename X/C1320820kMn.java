package X;

import android.content.res.Resources;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.service.SendTrackServiceImpl;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.HotSearchAdData;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0kMn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1320820kMn extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public List<HotSearchItem> a = new ArrayList();
    public final /* synthetic */ C1320860kMr b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return 6;
    }

    public C1320820kMn(C1320860kMr c1320860kMr) {
        this.b = c1320860kMr;
        int i = 0;
        do {
            ((ArrayList) this.a).add(HotSearchItem.createPlaceHolder());
            i++;
        } while (i < 6);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        C1320860kMr c1320860kMr = this.b;
        String str = c1320860kMr.i;
        InterfaceC1320880kMt interfaceC1320880kMt = c1320860kMr.j;
        int i2 = C1320830kMo.g;
        return new C1320830kMo(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d314b, viewGroup, false), str, interfaceC1320880kMt);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) throws Resources.NotFoundException {
        final C1320830kMo c1320830kMo = (C1320830kMo) viewHolder;
        final HotSearchItem hotSearchItem = (HotSearchItem) ((ArrayList) this.a).get(i);
        c1320830kMo.getClass();
        if (hotSearchItem != null && !hotSearchItem.isPlaceholder()) {
            c1320830kMo.d = hotSearchItem.getLogPb();
            UrlModel urlModel = hotSearchItem.getUrlModel();
            if (urlModel != null && urlModel.getUrlList() != null && !urlModel.getUrlList().isEmpty()) {
                Iterator<String> it = urlModel.getUrlList().iterator();
                while (it.hasNext()) {
                    if (!TextUtils.isEmpty(it.next())) {
                        int iDip2Px = (int) UIUtils.dip2Px(c1320830kMo.a.getContext(), 100.0f);
                        FrescoHelper.LIZLLL(c1320830kMo.a, hotSearchItem.getUrlModel(), iDip2Px, iDip2Px, null);
                        break;
                    }
                }
                c1320830kMo.b.setVisibility(8);
                c1320830kMo.a.setImageDrawable(c1320830kMo.itemView.getResources().getDrawable(R.color.__res_0x7f06002d));
            } else {
                c1320830kMo.b.setVisibility(8);
                c1320830kMo.a.setImageDrawable(c1320830kMo.itemView.getResources().getDrawable(R.color.__res_0x7f06002d));
            }
            c1320830kMo.c.setHotSearchItem(hotSearchItem);
            try {
                hotSearchItem.getHotValue();
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.leg.d.ada.hot15", "bi", "java/lang/NumberFormatException", ProfileManager.VERSION);
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(c1320830kMo.itemView, new AbstractC1033940cu5() { // from class: X.0kMq
                /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
                @Override // X.AbstractC1033940cu5
                public final void LIZLLL(MotionEvent motionEvent, View view) throws JSONException {
                    if (c1320830kMo.f != null) {
                        String str = "hot_search_keyword_click";
                        if (hotSearchItem.getType() == 0) {
                            C1320830kMo c1320830kMo2 = c1320830kMo;
                            HotSearchItem hotSearchItem2 = hotSearchItem;
                            int i2 = i;
                            c1320830kMo2.getClass();
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("action_type", "click");
                            eventMapBuilderNewBuilder.appendParam("key_word", hotSearchItem2.getWord());
                            eventMapBuilderNewBuilder.appendParam("key_word_type", "general_word");
                            eventMapBuilderNewBuilder.appendParam("order", i2 + 1);
                            eventMapBuilderNewBuilder.appendParam("enter_from", c1320830kMo2.e);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("hot_search_keyword", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.legacy.discover.adapter.HotSearchImageItemNewViewHolder", "com.ss.android.ugc.aweme.legacy.discover.adapter.HotSearchImageItemNewViewHolder", "mobHotSearchItemClickEvent", "(Lcom/ss/android/ugc/aweme/discover/model/HotSearchItem;I)V", "0");
                            if (!TextUtils.equals(c1320830kMo2.e, "hot_search_section_search")) {
                                str = "hot_search_keyword_click_detail";
                            }
                            if (hotSearchItem2.isAd()) {
                                HotSearchAdData adData = hotSearchItem2.getAdData();
                                UrlModel clickTrackUrl = adData.getClickTrackUrl();
                                long creativeId = adData.getCreativeId();
                                ((SendTrackServiceImpl) C21400218iD.LJIIIIZZ()).LJ(clickTrackUrl, adData.getLogExtra(), creativeId);
                                C19810812Wh c19810812WhLIZ = C19810912Wi.LIZ();
                                c19810812WhLIZ.LIZ = "result_ad";
                                c19810812WhLIZ.LIZIZ = str;
                                c19810812WhLIZ.LJIIIZ(c1320830kMo2.e);
                                c19810812WhLIZ.LJIIIIZZ(hotSearchItem2.getAdData().getLogExtra());
                                c19810812WhLIZ.LIZJ(Long.valueOf(hotSearchItem2.getAdData().getCreativeId()));
                                c19810812WhLIZ.LJIIJ(c1320830kMo2.itemView.getContext());
                                C19810812Wh c19810812WhLIZ2 = C19810912Wi.LIZ();
                                c19810812WhLIZ2.LIZ = "result_ad";
                                c19810812WhLIZ2.LIZIZ = "click";
                                c19810812WhLIZ2.LJIIIIZZ(hotSearchItem2.getAdData().getLogExtra());
                                c19810812WhLIZ2.LIZJ(Long.valueOf(hotSearchItem2.getAdData().getCreativeId()));
                                c19810812WhLIZ2.LJIIJ(c1320830kMo2.itemView.getContext());
                            }
                            C1320830kMo c1320830kMo3 = c1320830kMo;
                            c1320830kMo3.f.DO(hotSearchItem, c1320830kMo3.e);
                            return;
                        }
                        if (hotSearchItem.getType() != 1) {
                            return;
                        }
                        C1320830kMo c1320830kMo4 = c1320830kMo;
                        HotSearchItem hotSearchItem3 = hotSearchItem;
                        int i3 = i;
                        c1320830kMo4.getClass();
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("value", hotSearchItem3.getChallengeId());
                        } catch (JSONException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.leg.d.ada.hot15", "mhotseacha4itcle", "org/json/JSONException", ProfileManager.VERSION);
                        }
                        MobClick mobClickObtain = MobClick.obtain();
                        mobClickObtain.setEventName("challenge_click");
                        mobClickObtain.setLabelName("hot_search_board");
                        mobClickObtain.setJsonObject(jSONObject);
                        MobClickHelper.onEvent(mobClickObtain);
                        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder2.appendParam("tag_id", hotSearchItem3.getChallengeId());
                        int i4 = i3 + 1;
                        eventMapBuilderNewBuilder2.appendParam("order", i4);
                        eventMapBuilderNewBuilder2.appendParam("enter_from", c1320830kMo4.e);
                        eventMapBuilderNewBuilder2.appendParam("log_pb", GsonProtectorUtils.toJson(new Gson(), c1320830kMo4.d));
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_tag_detail", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.legacy.discover.adapter.HotSearchImageItemNewViewHolder", "com.ss.android.ugc.aweme.legacy.discover.adapter.HotSearchImageItemNewViewHolder", "mobHotSearchChallengeItemClickEvent", "(Lcom/ss/android/ugc/aweme/discover/model/HotSearchItem;I)V", "0");
                        EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder3.appendParam("action_type", "click");
                        eventMapBuilderNewBuilder3.appendParam("key_word", hotSearchItem3.getWord());
                        eventMapBuilderNewBuilder3.appendParam("key_word_type", "tag");
                        eventMapBuilderNewBuilder3.appendParam("order", i4);
                        eventMapBuilderNewBuilder3.appendParam("enter_from", c1320830kMo4.e);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("hot_search_keyword", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.legacy.discover.adapter.HotSearchImageItemNewViewHolder", "com.ss.android.ugc.aweme.legacy.discover.adapter.HotSearchImageItemNewViewHolder", "mobHotSearchChallengeItemClickEvent", "(Lcom/ss/android/ugc/aweme/discover/model/HotSearchItem;I)V", "0");
                        if (hotSearchItem3.isAd()) {
                            HotSearchAdData adData2 = hotSearchItem3.getAdData();
                            UrlModel clickTrackUrl2 = adData2.getClickTrackUrl();
                            long creativeId2 = adData2.getCreativeId();
                            ((SendTrackServiceImpl) C21400218iD.LJIIIIZZ()).LJ(clickTrackUrl2, adData2.getLogExtra(), creativeId2);
                            if (!TextUtils.equals(c1320830kMo4.e, "hot_search_section_search")) {
                                str = "hot_search_keyword_click_detail";
                            }
                            C19810812Wh c19810812WhLIZ3 = C19810912Wi.LIZ();
                            c19810812WhLIZ3.LIZ = "result_ad";
                            c19810812WhLIZ3.LIZIZ = str;
                            c19810812WhLIZ3.LJIIIZ(c1320830kMo4.e);
                            c19810812WhLIZ3.LJIIIIZZ(hotSearchItem3.getAdData().getLogExtra());
                            c19810812WhLIZ3.LIZJ(Long.valueOf(hotSearchItem3.getAdData().getCreativeId()));
                            c19810812WhLIZ3.LJIIJ(c1320830kMo4.itemView.getContext());
                            C19810812Wh c19810812WhLIZ4 = C19810912Wi.LIZ();
                            c19810812WhLIZ4.LIZ = "result_ad";
                            c19810812WhLIZ4.LIZIZ = "click";
                            c19810812WhLIZ4.LJIIIIZZ(hotSearchItem3.getAdData().getLogExtra());
                            c19810812WhLIZ4.LIZJ(Long.valueOf(hotSearchItem3.getAdData().getCreativeId()));
                            c19810812WhLIZ4.LJIIJ(c1320830kMo4.itemView.getContext());
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("aweme://challenge/detail/");
                        sb.append(hotSearchItem.getChallengeId());
                        String strRelease = StringBuilderCache.release(sb);
                        C2249061Cth.LIZLLL();
                        C2249061Cth.LJFF.LJIIIZ(strRelease);
                    }
                }
            });
        }
    }
}
