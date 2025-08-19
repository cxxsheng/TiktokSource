package Y;

import X.C0TH7;
import X.C0U4E;
import X.C427150GiE;
import X.C545560LLb;
import X.C746240T8x;
import X.C746740TAv;
import X.C746760TAx;
import X.C749650TMa;
import X.C763370TqG;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.hotsoon.flame.api.IFlameService;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.services.effect.IEffectService;
import com.ss.android.ugc.aweme.services.publish.VideoSyncModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.mob.VideoSyncMob;
import com.ss.android.ugc.aweme.shortvideo.permission.PublishAdvancedSettingsPanelManager;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCheck;
import com.ss.android.ugc.aweme.shortvideo.publish.XiguaVideoSyncHelper;
import com.ss.android.ugc.aweme.shortvideo.ui.PermissionSettingItem;
import java.util.List;

/* loaded from: classes11.dex */
public class ARunnableS354S0100000_18 implements Runnable {
    public final int $t;
    public Object l0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
            case 12:
                run$12(this);
                break;
            case 13:
                run$13(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$10(ARunnableS354S0100000_18 aRunnableS354S0100000_18) {
        ((C763370TqG) aRunnableS354S0100000_18.l0).a.LJIIZILJ(false);
    }

    public static final void run$13(ARunnableS354S0100000_18 aRunnableS354S0100000_18) {
        IEffectService.OnVideoCoverCallback onVideoCoverCallback = (IEffectService.OnVideoCoverCallback) aRunnableS354S0100000_18.l0;
        if (onVideoCoverCallback != null) {
            onVideoCoverCallback.onGetVideoCoverFailed(-1);
        }
    }

    public static final void run$2(ARunnableS354S0100000_18 aRunnableS354S0100000_18) {
        ((PermissionSettingItem) aRunnableS354S0100000_18.l0).f.setText("");
    }

    public static final void run$3(ARunnableS354S0100000_18 aRunnableS354S0100000_18) {
        ((PermissionSettingItem) aRunnableS354S0100000_18.l0).f.setText(R.string.__res_0x7f1171a9);
    }

    public static final void run$5(ARunnableS354S0100000_18 aRunnableS354S0100000_18) {
        C746240T8x c746240T8x = (C746240T8x) aRunnableS354S0100000_18.l0;
        c746240T8x.LIZ.LLLJL();
        c746240T8x.gotoPublish();
    }

    public static final void run$6(ARunnableS354S0100000_18 aRunnableS354S0100000_18) {
        C746240T8x c746240T8x = (C746240T8x) aRunnableS354S0100000_18.l0;
        c746240T8x.LIZ.LLLJL();
        c746240T8x.gotoPublish();
    }

    public static final void run$9(ARunnableS354S0100000_18 aRunnableS354S0100000_18) {
        C746240T8x c746240T8x = (C746240T8x) aRunnableS354S0100000_18.l0;
        c746240T8x.LIZ.LLLJL();
        c746240T8x.gotoPublish();
    }

    public static final void run$0(ARunnableS354S0100000_18 aRunnableS354S0100000_18) {
        List list = (List) aRunnableS354S0100000_18.l0;
        PublishCallback publishCallbackCreatePublishTaskCallback = ((IFlameService) ServiceManager.get().getService(IFlameService.class)).createPublishTaskCallback();
        if (publishCallbackCreatePublishTaskCallback != null) {
            list.add(publishCallbackCreatePublishTaskCallback);
        }
    }

    public static final void run$8(ARunnableS354S0100000_18 aRunnableS354S0100000_18) {
        C0TH7 c0th7 = (C0TH7) aRunnableS354S0100000_18.l0;
        c0th7.getClass();
        C545560LLb.LIZJ.LJIIJ("VideoPublishFragment inflateExtensionAnddismissInitDialog dismissInitDialog");
        c0th7.JV(c0th7.v2, true);
        c0th7.W.LJFF();
        c0th7.LLLJL();
    }

    public static final void run$1(ARunnableS354S0100000_18 aRunnableS354S0100000_18) {
        C746240T8x c746240T8x = (C746240T8x) aRunnableS354S0100000_18.l0;
        c746240T8x.LIZ.LLLJL();
        C749650TMa.LIZ.getClass();
        C749650TMa.LJIIJ("");
        c746240T8x.LIZ.L1 = false;
        DraftMonitorLog.LJIILIIL(c746240T8x.getContext(), null);
    }

    public static final void run$11(ARunnableS354S0100000_18 aRunnableS354S0100000_18) {
        C0U4E c0u4e = (C0U4E) aRunnableS354S0100000_18.l0;
        TextView textView = c0u4e.e;
        if (textView != null && c0u4e.g != null) {
            textView.setTextSize(1, 11.0f);
            c0u4e.g.setPadding(C427150GiE.LIZ(3.0d), 0, C427150GiE.LIZ(3.0d), 0);
        }
    }

    public static final void run$12(ARunnableS354S0100000_18 aRunnableS354S0100000_18) {
        TextView textView;
        C0U4E c0u4e = (C0U4E) aRunnableS354S0100000_18.l0;
        c0u4e.getClass();
        if (IHotSpotFeedService.CC.getInst().useNewBrand() && (textView = c0u4e.e) != null && c0u4e.g != null) {
            textView.setTextSize(1, 11.0f);
            c0u4e.g.setPadding(C427150GiE.LIZ(3.0d), 0, C427150GiE.LIZ(3.0d), 0);
        }
    }

    public static final void run$4(ARunnableS354S0100000_18 aRunnableS354S0100000_18) {
        C0TH7 c0th7 = (C0TH7) aRunnableS354S0100000_18.l0;
        c0th7.getClass();
        VideoPublishEditModel videoPublishEditModel = c0th7.F;
        if (videoPublishEditModel != null && videoPublishEditModel.getPublishModel() != null) {
            if (c0th7.F.getPublishModel().getOpenPublicationExamineType() != null && c0th7.F.getPublishModel().getOpenPublicationExamineType().intValue() != -1) {
                return;
            }
            PublishCheck.LJIIIIZZ = new AObjectS309S0100000_18(c0th7, 7);
            PublishCheck.LIZ(new AObjectS309S0100000_18(c0th7, 12));
        }
    }

    public static final void run$7(ARunnableS354S0100000_18 aRunnableS354S0100000_18) {
        C0TH7 c0th7 = (C0TH7) aRunnableS354S0100000_18.l0;
        c0th7.log("initAfterResume begin");
        VideoSyncModel videoSyncModel = VideoSyncModel.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(">>> experimentIsEnabled:");
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        sb.append(privacyPermissionService.publishAdvancedSettingsExperimentIsEnabled());
        videoSyncModel.videoSyncStatusLog("init_fragment", StringBuilderCache.release(sb));
        if (privacyPermissionService.publishAdvancedSettingsExperimentIsEnabled()) {
            c0th7.U.setVisibility(8);
            c0th7.T.setVisibility(8);
            c0th7.d.setVisibility(0);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(">>> shouldShowVideoSyncItem:");
            XiguaVideoSyncHelper xiguaVideoSyncHelper = XiguaVideoSyncHelper.LIZ;
            VideoPublishEditModel videoPublishEditModel = c0th7.F;
            xiguaVideoSyncHelper.getClass();
            sb2.append(XiguaVideoSyncHelper.LJIILIIL(videoPublishEditModel));
            videoSyncModel.videoSyncStatusLog("init_fragment", StringBuilderCache.release(sb2));
            if (XiguaVideoSyncHelper.LJIILIIL(c0th7.F)) {
                c0th7.e.setVisibility(0);
                XiguaVideoSyncHelper.LJIIJJI(c0th7.F);
                VideoSyncMob.LJI(c0th7.F);
                c0th7.e.LJIILJJIL(R.drawable.__res_0x7f08345e, XiguaVideoSyncHelper.LIZJ(c0th7.getContext(), c0th7.F));
                C746760TAx c746760TAx = c0th7.C1;
                FragmentActivity activity = c0th7.getActivity();
                CommonItemView commonItemView = c0th7.e;
                VideoPublishEditModel videoPublishEditModel2 = c0th7.F;
                c746760TAx.getClass();
                C746760TAx.LIZJ(activity, commonItemView, videoPublishEditModel2);
            }
            PublishAdvancedSettingsPanelManager publishAdvancedSettingsPanelManager = new PublishAdvancedSettingsPanelManager(c0th7.getActivity(), c0th7.F, c0th7.H1, c0th7.C1);
            c0th7.P2 = publishAdvancedSettingsPanelManager;
            publishAdvancedSettingsPanelManager.LIZLLL(c0th7.d);
        } else {
            c0th7.d.setVisibility(8);
            c0th7.e.setVisibility(8);
            C746760TAx c746760TAx2 = c0th7.C1;
            FragmentActivity activity2 = c0th7.getActivity();
            List<C746740TAv> list = c0th7.H1;
            VideoPublishEditModel videoPublishEditModel3 = c0th7.F;
            c746760TAx2.LIZIZ(activity2, list, videoPublishEditModel3, c0th7.T, c0th7.U, videoPublishEditModel3);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(">>> mModel.fromDraft() = ");
            sb3.append(c0th7.F.fromDraft());
            videoSyncModel.videoSyncStatusLog("init_fragment", StringBuilderCache.release(sb3));
            if (c0th7.F.fromDraft()) {
                XiguaVideoSyncHelper xiguaVideoSyncHelper2 = XiguaVideoSyncHelper.LIZ;
                VideoPublishEditModel videoPublishEditModel4 = c0th7.F;
                xiguaVideoSyncHelper2.getClass();
                XiguaVideoSyncHelper.LJIIJJI(videoPublishEditModel4);
            }
        }
        c0th7.mW(true);
        c0th7.log("initAfterResume after");
    }

    public ARunnableS354S0100000_18(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
