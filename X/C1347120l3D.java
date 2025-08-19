package X;

import Y.ACListenerS25S0200000_12;
import Y.ACListenerS65S0100000_28;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.commerce_challenge_impl.service.CommerceChallengeServiceImpl;
import com.ss.android.ugc.aweme.commercialize.model.SearchChallengeAdData;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.SearchChallenge;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLargeFontModelAB;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.android.ugc.aweme.search.view.SearchImageView;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IAVServiceProxy;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.external.ui.ReshootConfig;
import com.ss.android.ugc.aweme.settings.ChanllengeVerticalShowRecordButton;
import com.ss.ugc.aweme.DcmInfo;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0l3D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1347120l3D extends AbsSearchViewHolder {
    public final TextView h;
    public final TextView i;
    public final ImageView j;
    public final SearchImageView k;
    public Challenge l;

    /* renamed from: m, reason: collision with root package name */
    public DcmInfo f3250m;
    public String n;
    public String o;
    public final InterfaceC883070Ydq p;
    public int q;

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder
    public final View getView() {
        return this.itemView;
    }

    public final void u2(View view) throws JSONException {
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (this.l != null && orNull != null && orNull.publishService().checkIsAlreadyPublished(getContext())) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("search_related", "challenge");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ada.sea445", "gotrec", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("shoot_way", "challenge");
            eventMapBuilderNewBuilder.appendParam("enter_from", "search_result");
            eventMapBuilderNewBuilder.appendParam("btm_id", EventTrackingUtils.getBtmMobParam("a1128.b3509.c631497.d77981", view));
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                eventMapBuilderNewBuilder.appendParam(next, jSONObject.opt(next));
            }
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            EventTrackingUtils.mergeSearchParamsFromDcm(mapBuilder, this.f3250m, Boolean.FALSE);
            IAVServiceProxy iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin = AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false);
            if (iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin != null) {
                mapBuilder.putAll(iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin.getShootMobService().getShootCommonParams());
            }
            IExternalService.Companion.getOrDefault().monitorService().provideMobService().onEventV3("shoot", mapBuilder);
            C878520YRr.LIZ(this, view, "click_shoot");
            final Challenge challenge = this.l;
            if (challenge != null && challenge.isCommerce() && !TextUtils.isEmpty(challenge.getCid())) {
                CommerceChallengeServiceImpl.LJJ().LJIJJ(challenge);
                C1346790l2g.LIZJ.LJIIIIZZ(i2(), challenge.getCid(), this.o);
                return;
            }
            String string = UUID.randomUUID().toString();
            final RecordConfig.Builder builder = new RecordConfig.Builder();
            builder.shootWay("challenge");
            builder.shootEnterFrom(this.o);
            builder.creationId(string);
            builder.challenge(challenge);
            builder.translationType(3);
            builder.musicType(1);
            builder.reshootConfig(new ReshootConfig(true, Boolean.TRUE));
            builder.trackingParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            if (this.l.isCommerceAndValid()) {
                builder.enterFrom("tag_detail_tag_search");
            }
            EventTrackingUtils.willJumpToNextPage("a1128.b3509.c631497.d77981", view);
            orNull.publishService().addChallenge(challenge);
            orNull.asyncService("ChallengeDetail", new IExternalService.ServiceLoadCallback() { // from class: X.0l3F
                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onDismiss() {
                }

                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onFailed() {
                }

                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onOK() {
                }

                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onLoad(AsyncAVService asyncAVService, long j) {
                    asyncAVService.uiService().recordService().startRecord(this.LIZJ.i2(), builder.build(), challenge);
                }
            });
        }
    }

    public static C1347120l3D t2(ViewGroup viewGroup, InterfaceC883070Ydq interfaceC883070Ydq) {
        View viewLIZJ = SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d3075, viewGroup);
        ViewOnAttachStateChangeListenerC1347160l3H viewOnAttachStateChangeListenerC1347160l3H = new ViewOnAttachStateChangeListenerC1347160l3H(viewLIZJ);
        viewLIZJ.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC1347160l3H);
        viewLIZJ.setTag(R.id.w5f, viewOnAttachStateChangeListenerC1347160l3H);
        return new C1347120l3D(viewLIZJ, interfaceC883070Ydq);
    }

    public C1347120l3D(View view, InterfaceC883070Ydq interfaceC883070Ydq) {
        super(view);
        this.q = -1;
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1vv_res_0x7f0ab532);
        this.i = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2u4_res_0x7f0abb5d);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w4__res_0x7f0a970e);
        this.j = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon);
        this.k = (SearchImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.avatar);
        this.p = interfaceC883070Ydq;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS65S0100000_28(this, 28));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vny);
        if (textView != null) {
            if (!((Boolean) ChanllengeVerticalShowRecordButton.LIZ.getValue()).booleanValue()) {
                textView.setVisibility(8);
            }
            textView.setText(R.string.__res_0x7f117458);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS25S0200000_12(view, this, 1));
            if (SearchLargeFontModelAB.LIZ()) {
                FeedFontMode feedFontModeLIZIZ = C21620319cc.LIZIZ.LIZIZ();
                if (FeedFontMode.SCALE_115 == feedFontModeLIZIZ || FeedFontMode.SCALE_130 == feedFontModeLIZIZ) {
                    textView.setTextSize(1, 13.0f);
                }
            }
        }
    }

    public final void s2(SearchChallenge searchChallenge, String str) {
        if (searchChallenge != null && searchChallenge.getChallenge() != null) {
            this.n = str;
            this.l = searchChallenge.getChallenge();
            this.f3250m = searchChallenge.getDcmInfo();
            String challengeName = this.l.getChallengeName();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#");
            sb.append(challengeName);
            this.h.setText(StringBuilderCache.release(sb));
            TextView textView = this.i;
            if (textView != null) {
                textView.setText(this.itemView.getContext().getString(R.string.__res_0x7f111124, C865630Xqo.LIZ(this.l.getDisplayCount())));
            }
            if (this.h != null && this.i != null) {
                View view = this.itemView;
                view.setContentDescription(view.getContext().getString(R.string.__res_0x7f117851, this.h.getText(), this.i.getText()));
            }
            int tag = this.l.getTag();
            if (tag != 1) {
                if (tag != 2) {
                    this.j.setVisibility(8);
                } else {
                    this.j.setVisibility(0);
                    this.j.setImageResource(R.drawable.__res_0x7f085473);
                }
            } else {
                this.j.setVisibility(0);
                this.j.setImageResource(R.drawable.__res_0x7f085472);
            }
            if (!TextUtils.isEmpty(this.l.getChallengeProfileUrl())) {
                FrescoHelper.bindImage(this.k, this.l.getChallengeProfileUrl());
            } else {
                this.k.setImageResource(R.drawable.__res_0x7f085546);
            }
            View view2 = this.itemView;
            SearchChallengeAdData adData = searchChallenge.getAdData();
            Object tag2 = view2.getTag(R.id.w5f);
            if (tag2 instanceof ViewOnAttachStateChangeListenerC1347160l3H) {
                ViewOnAttachStateChangeListenerC1347160l3H viewOnAttachStateChangeListenerC1347160l3H = (ViewOnAttachStateChangeListenerC1347160l3H) tag2;
                if (viewOnAttachStateChangeListenerC1347160l3H.b != adData) {
                    if (adData == null) {
                        viewOnAttachStateChangeListenerC1347160l3H.b = null;
                        return;
                    }
                    viewOnAttachStateChangeListenerC1347160l3H.b = adData;
                    viewOnAttachStateChangeListenerC1347160l3H.d = false;
                    viewOnAttachStateChangeListenerC1347160l3H.run();
                }
            }
        }
    }
}
