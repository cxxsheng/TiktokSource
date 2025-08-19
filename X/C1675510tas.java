package X;

import Y.AObserverS263S0100000_33;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.ACTTitleModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardInfo;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardViewModel;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayTryFinishModule;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import org.json.JSONObject;

/* renamed from: X.0tas, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1675510tas extends C818150VwQ {
    public Aweme a;
    public FeedDirectPlayCardInfo b;
    public final /* synthetic */ FeedDirectPlayTryFinishModule c;

    public C1675510tas(FeedDirectPlayTryFinishModule feedDirectPlayTryFinishModule) {
        this.c = feedDirectPlayTryFinishModule;
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        FeedDirectPlayCardViewModel feedDirectPlayCardViewModel;
        super.observeVM(fragment);
        if (fragment != null && fragment.getActivity() != null && (feedDirectPlayCardViewModel = this.c.g) != null) {
            feedDirectPlayCardViewModel.i.observe(fragment, new AObserverS263S0100000_33(this, 140));
        }
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        FeedDirectPlayCardInfo feedDirectPlayCardInfo;
        C1675280taV c1675280taV;
        QUIManager qUIManager;
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        String str;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        super.onBindSafe(qModel);
        FeedDirectPlayTryFinishModule feedDirectPlayTryFinishModule = this.c;
        if (feedDirectPlayTryFinishModule.g == null) {
            feedDirectPlayTryFinishModule.g = C1676310tcA.LJIIL();
        }
        String aid = null;
        if (qModel instanceof VideoItemParams) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            this.a = videoItemParams.getAweme();
            Aweme aweme = videoItemParams.getAweme();
            if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null && (str = feedCardTemplateInfo.serverData) != null) {
                try {
                    JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("game_info");
                    if (jSONObjectOptJSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject)) == null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                    }
                    feedDirectPlayCardInfo = (FeedDirectPlayCardInfo) GsonUtil.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, FeedDirectPlayCardInfo.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.f.dir.FeedDirectPlayTryFinishModule$presenter$1", "obisaf", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else {
                feedDirectPlayCardInfo = null;
            }
            this.b = feedDirectPlayCardInfo;
            Aweme aweme2 = this.a;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            }
            C1676200tbz c1676200tbzLJIILL = C1676310tcA.LJIILL(aid);
            if (c1676200tbzLJIILL != null && c1676200tbzLJIILL.LIZIZ() && (c1675280taV = this.c.a) != null && (qUIManager = c1675280taV.LIZ) != null) {
                qUIManager.setVisibility(ACTTitleModule.class, 8);
                return;
            }
            return;
        }
        this.b = null;
    }
}
