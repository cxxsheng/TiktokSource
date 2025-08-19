package X;

import Y.ACallableS12S1000000_28;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ToolsDetailServiceImpl;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.panel.MarqueeView2;
import com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerListBean;
import java.io.Serializable;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0kln, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1336320kln extends AbstractC1338620kpV {
    public final String C3;
    public final String G3;
    public View H3;
    public final Bundle P2;
    public final FeedParam P3;
    public List<NewFaceStickerBean> T2;
    public final String V2;
    public final int V3;
    public final WeakHandler.IHandler b4 = new WeakHandler.IHandler() { // from class: X.0klo
        @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
        public final void handleMsg(Message message) throws Resources.NotFoundException {
            C1336320kln c1336320kln = this.a;
            c1336320kln.getClass();
            if (message.what == 0) {
                Object obj = message.obj;
                if (obj instanceof NewFaceStickerListBean) {
                    c1336320kln.T2 = ((NewFaceStickerListBean) obj).mStickers;
                    c1336320kln.C(c1336320kln.B());
                }
            }
        }
    };
    public View o3;

    @Override // X.AbstractC1338620kpV, X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void onPageSelected() {
        super.onPageSelected();
        A(B(), this.H3);
    }

    public final NewFaceStickerBean B() {
        List<NewFaceStickerBean> list = this.T2;
        if (list != null && !list.isEmpty()) {
            return this.T2.get(0);
        }
        return null;
    }

    @Override // X.AbstractC1338620kpV, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.InterfaceC1978907iK
    public final void onAdapterFinish() {
        View view;
        super.onAdapterFinish();
        if (C14HE.LJIJ == 0 && (view = this.o3) != null) {
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f060035));
        }
    }

    @Override // X.AbstractC1338620kpV
    public final void u(View view) {
        new C1337350knS(getActivity(), B(), this.T2, getCurrentAweme(), this.P3, this.P2, null).LIZ(null);
    }

    public final void C(NewFaceStickerBean newFaceStickerBean) throws Resources.NotFoundException {
        View view;
        String str;
        Context context = getContext();
        if (newFaceStickerBean != null && (view = this.H3) != null && context != null) {
            FrescoHelper.LJIIJJI(newFaceStickerBean.iconUrl, (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y4g));
            MarqueeView2 marqueeView2 = (MarqueeView2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.H3, R.id.ih7);
            if (TextUtils.equals(newFaceStickerBean.ownerId, "96972139640")) {
                str = "抖音官方特效";
            } else if (ToolsDetailServiceImpl.LJJIJIIJI().LIZLLL().isAICreationProp(newFaceStickerBean) && !TextUtils.isEmpty(newFaceStickerBean.ownerName)) {
                str = newFaceStickerBean.ownerName;
            } else {
                str = "特效师原创特效";
            }
            String string = context.getResources().getString(R.string.__res_0x7f1160cf, newFaceStickerBean.name, str);
            marqueeView2.setText(string);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(marqueeView2.getViewTreeObserver(), new ViewTreeObserverOnGlobalLayoutListenerC1332010keq(this, marqueeView2, string));
        }
    }

    @Override // X.AbstractC1338620kpV
    public final View z(RelativeLayout relativeLayout) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d0b4e, relativeLayout, false);
        this.o3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.y4h);
        this.H3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        NewFaceStickerBean newFaceStickerBeanB = B();
        if (newFaceStickerBeanB != null) {
            C(newFaceStickerBeanB);
            if (ToolsDetailServiceImpl.LJJIJIIJI().LIZLLL().LIZJ(newFaceStickerBeanB)) {
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.voc)).setImageResource(R.drawable.__res_0x7f081734);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vpt)).setText(R.string.__res_0x7f111a40);
            }
        } else if (!TextUtils.isEmpty(this.G3)) {
            if (this.V3 == 3) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", this.C3);
                eventMapBuilderNewBuilder.appendParam("prop_id", this.G3);
                eventMapBuilderNewBuilder.appendParam("item_id", this.V2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("same_paragraph_item_publish_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.panel.StickerFeedPanel", "com.ss.android.ugc.aweme.panel.StickerFeedPanel", "onCreateBottom", "(Landroid/widget/RelativeLayout;)Landroid/view/View;", "0");
            }
            String str = this.G3;
            C1008460cEz c1008460cEzLIZIZ = C1008460cEz.LIZIZ();
            WeakHandler weakHandler = new WeakHandler(this.b4);
            QmiHandler.setName2(weakHandler, "StickerFeedPanel_querySticker");
            c1008460cEzLIZIZ.LIZ(weakHandler, new ACallableS12S1000000_28(str, 2), 0);
        }
        A(newFaceStickerBeanB, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public C1336320kln(Bundle bundle) throws JSONException, NumberFormatException {
        FeedParam feedParam;
        this.V3 = -1;
        this.P2 = bundle;
        this.T2 = (List) bundle.getSerializable("feed_data_sticker_model");
        bundle.getString("feed_data_sticker_group_id", "");
        this.G3 = bundle.getString("sticker_id", "");
        try {
            Integer.parseInt(bundle.getString("activity_video_type", "0"));
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pa.sti10", "<i", "java/lang/NumberFormatException", ProfileManager.VERSION);
        }
        bundle.getString("activity_extra_json");
        bundle.getString("activity_mob_json");
        bundle.getString("activity_feed_json");
        String string = bundle.getString("id", "");
        this.V2 = string;
        bundle.getString("prop_search_params", "");
        if (TextUtils.isEmpty(string)) {
            this.V2 = bundle.getString("ids", "");
        }
        String string2 = bundle.getString("enter_from");
        this.C3 = string2;
        bundle.getString("extra_sticker_from", "");
        String string3 = bundle.getString("refer");
        bundle.getString("activity_extra_json", "");
        bundle.getString("track_params");
        Serializable serializable = bundle.getSerializable("feed_param");
        if (serializable instanceof FeedParam) {
            feedParam = (FeedParam) serializable;
        } else {
            feedParam = null;
        }
        this.P3 = feedParam;
        bundle.getString("shoot_way", "");
        if ("diary_prop_shoot".equals(string3)) {
            String string4 = bundle.getString("diary_task_info");
            if (TextUtils.isEmpty(string2)) {
                this.C3 = "diary_page";
            }
            try {
                if (!TextUtils.isEmpty(string4)) {
                    JSONObject jSONObject = new JSONObject(string4);
                    jSONObject.optString("task_key");
                    jSONObject.optString("task_id");
                    jSONObject.optString("task_name");
                }
                JSONObject jSONObject2 = new JSONObject();
                int i = Integer.parseInt(bundle.getString("diary_type"));
                this.V3 = i;
                jSONObject2.put("diary_type", i);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                return;
            } catch (NumberFormatException | JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pa.sti10", "<i", "org/json/JSONException", ProfileManager.VERSION);
                return;
            }
        }
        if (!"prop_card".equals(string2) && !"video_shoot_page".equals(string2)) {
            this.C3 = "prop_page";
        }
    }

    public final void A(NewFaceStickerBean newFaceStickerBean, View view) {
        if (view == null || newFaceStickerBean == null || ToolsDetailServiceImpl.LJJIJIIJI().LIZLLL().LIZJ(newFaceStickerBean)) {
            return;
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.voc);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vpt);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.H3, R.id.b01).setBackground(ContextCompat.getDrawable(this.H3.getContext(), R.drawable.__res_0x7f081745));
        if (getCurrentAweme() != null && getCurrentAweme().getAnchorInfo() != null) {
            getCurrentAweme().getAnchorInfo().getTitleTag();
        }
        textView.setText(R.string.__res_0x7f11820f);
        imageView.setImageResource(R.drawable.__res_0x7f081775);
        C2252381Cz3 c2252381Cz3 = C2252381Cz3.LIZIZ;
        ISocialCameraFollowShootService iSocialCameraFollowShootServiceLJ = c2252381Cz3.LJ();
        Aweme currentAweme = getCurrentAweme();
        ISocialCameraFollowShootService.Page page = ISocialCameraFollowShootService.Page.STICKER_DETAIL_FEED;
        if (iSocialCameraFollowShootServiceLJ.LIZLLL(currentAweme, null, null, null, page)) {
            c2252381Cz3.LJ().LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.H3, R.id.b01), page);
        }
    }
}
