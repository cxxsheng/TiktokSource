package Y;

import X.C0X68;
import X.C0XNL;
import X.C1331170kdU;
import X.C1697090u9g;
import X.C1698510uBy;
import X.C423560GcR;
import X.C423670Gcc;
import X.InterfaceC420160GSt;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.album.flow.common.ImageSearchFlowControlUIAlbum;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.LabelAnimation;
import com.ss.android.ugc.aweme.discover.model.MediaSourceButtonStruct;
import com.ss.android.ugc.aweme.discover.model.RelatedMediaSourceStruct;
import com.ss.android.ugc.aweme.feed.model.MoreRelatedInfo;
import com.ss.android.ugc.aweme.feed.model.PlayletCardStruct;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import defpackage.v2;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class ACListenerS6S0400000_9 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
            case 5:
                onClick$5(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS6S0400000_9 aCListenerS6S0400000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS6S0400000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0400000_9.class.getName());
            LIZ$0(aCListenerS6S0400000_9, view);
        }
    }

    public static final void onClick$1(ACListenerS6S0400000_9 aCListenerS6S0400000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS6S0400000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0400000_9.class.getName());
            LIZ$1(aCListenerS6S0400000_9, view);
        }
    }

    public static final void onClick$2(ACListenerS6S0400000_9 aCListenerS6S0400000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS6S0400000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0400000_9.class.getName());
            LIZ$2(aCListenerS6S0400000_9, view);
        }
    }

    public static final void onClick$3(ACListenerS6S0400000_9 aCListenerS6S0400000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS6S0400000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0400000_9.class.getName());
            LIZ$3(aCListenerS6S0400000_9, view);
        }
    }

    public static final void onClick$4(ACListenerS6S0400000_9 aCListenerS6S0400000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS6S0400000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0400000_9.class.getName());
            LIZ$4(aCListenerS6S0400000_9, view);
        }
    }

    public static final void onClick$5(ACListenerS6S0400000_9 aCListenerS6S0400000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS6S0400000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0400000_9.class.getName());
            LIZ$5(aCListenerS6S0400000_9, view);
        }
    }

    public static void LIZ$0(ACListenerS6S0400000_9 aCListenerS6S0400000_9, View view) {
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS6S0400000_9.l0)) {
            Creation creation = CreationDslKt.creation(new ALambdaS482S0200000_9((Creation) aCListenerS6S0400000_9.l2, (ImageSearchFlowControlUIAlbum) aCListenerS6S0400000_9.l3, 10));
            IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
            Intrinsics.checkNotNull((Context) aCListenerS6S0400000_9.l1, "null cannot be cast to non-null type android.app.Activity");
            Activity activity = (Activity) ((Context) aCListenerS6S0400000_9.l1);
            CameraComposer camera = creation.getCamera();
            Intrinsics.checkNotNull(camera);
            IComposerService.DefaultImpls.startCamera$default(iComposerServiceComposerService, activity, camera, CreationDslKt.infiniEditor(AFLambdaS362S0000000_9.get$arr$(60)), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), creation.getAlbum(), null, 512, null);
            CreativeMonitorExperiment.LJII("search_ai_album_page_click", AFLambdaS362S0000000_9.get$arr$(61));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S0400000_9.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.flo.com.ImageSearchFlowControlUIAlbum$getAlbumFirstItemView$lambda$1$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_album_flow_common_ImageSearchFlowControlUIAlbum$getAlbumFirstItemView$lambda$1$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS6S0400000_9 aCListenerS6S0400000_9, View view) {
        String simpleName;
        String aid;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS6S0400000_9.l0)) {
            ((C1331170kdU) aCListenerS6S0400000_9.l1).LJJI((Challenge) aCListenerS6S0400000_9.l2, "click_media_detail", false);
            String readMoreUrl = ((RelatedMediaSourceStruct) aCListenerS6S0400000_9.l3).getReadMoreUrl();
            String str = "";
            if (readMoreUrl == null) {
                readMoreUrl = "";
            }
            if (!TextUtils.isEmpty(readMoreUrl)) {
                Uri.Builder builderBuildUpon = Uri.parse(readMoreUrl).buildUpon();
                MediaSourceButtonStruct button = ((RelatedMediaSourceStruct) aCListenerS6S0400000_9.l3).getButton();
                if (button == null || (aid = button.getAid()) == null) {
                    aid = "";
                }
                Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("aid", aid);
                String compassId = ((RelatedMediaSourceStruct) aCListenerS6S0400000_9.l3).getCompassId();
                if (compassId == null) {
                    compassId = "";
                }
                Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("cid", compassId);
                String cid = ((Challenge) aCListenerS6S0400000_9.l2).getCid();
                if (cid != null) {
                    str = cid;
                }
                builderAppendQueryParameter2.appendQueryParameter("tag_id", str);
                C1331170kdU c1331170kdU = (C1331170kdU) aCListenerS6S0400000_9.l1;
                Challenge challenge = (Challenge) aCListenerS6S0400000_9.l2;
                String string = builderBuildUpon.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                c1331170kdU.LJJ(challenge, string);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S0400000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.ui.he.w.MediaWidget$bindReadMore$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_challenge_ui_header_widget_MediaWidget$bindReadMore$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS6S0400000_9 aCListenerS6S0400000_9, View view) {
        aCListenerS6S0400000_9.getClass();
        C0X68 c0x68 = C0X68.LIZ;
        Intrinsics.checkNotNull(view);
        Context context = null;
        C0X68.LJ(c0x68, view, "label", (Function1) aCListenerS6S0400000_9.l0, (JSONObject) aCListenerS6S0400000_9.l1, null, 16);
        ViewGroup viewGroup = (ViewGroup) aCListenerS6S0400000_9.l2;
        String simpleName = null;
        if (viewGroup != null) {
            context = viewGroup.getContext();
        }
        SmartRouter.buildRoute(context, ((LabelAnimation) aCListenerS6S0400000_9.l3).getSchema()).open();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S0400000_9.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.SearchCommodityTagIconHelper$addSimilarProductEntranceBubble$1", "com_ss_android_ugc_aweme_discover_commodity_holder_optimize_SearchCommodityTagIconHelper$addSimilarProductEntranceBubble$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS6S0400000_9 aCListenerS6S0400000_9, View view) {
        String simpleName;
        int iIntValue;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS6S0400000_9.l0)) {
            InterfaceC420160GSt interfaceC420160GSt = ((C423560GcR) aCListenerS6S0400000_9.l1).b;
            AiPortraitModelStruct aiPortraitModelStruct = (AiPortraitModelStruct) aCListenerS6S0400000_9.l2;
            Intrinsics.checkNotNull(aiPortraitModelStruct);
            Integer remainingTimes = ((C423670Gcc) aCListenerS6S0400000_9.l3).LIZ.getRemainingTimes();
            if (remainingTimes != null) {
                iIntValue = remainingTimes.intValue();
            } else {
                iIntValue = -1;
            }
            interfaceC420160GSt.LLIIIZ(aiPortraitModelStruct, iIntValue);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S0400000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aic.AITemplateAdapter$onBindViewHolder$lambda$5$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_gamora_recorder_aicreation_AITemplateAdapter$onBindViewHolder$lambda$5$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS6S0400000_9 aCListenerS6S0400000_9, View view) {
        String simpleName;
        Context context = ((C1698510uBy) aCListenerS6S0400000_9.l0).a;
        String schema = ((MoreRelatedInfo) aCListenerS6S0400000_9.l1).getSchema();
        C1698510uBy c1698510uBy = (C1698510uBy) aCListenerS6S0400000_9.l0;
        String str = c1698510uBy.c;
        if (str == null) {
            str = "";
        }
        SmartRouter.buildRoute(context, C1697090u9g.LJIL(c1698510uBy.f3656t, schema, str, null, null, null)).open();
        C1697090u9g.LJIILL(((C1698510uBy) aCListenerS6S0400000_9.l0).c, "ce_morevideo_entrance_click", (HashMap) aCListenerS6S0400000_9.l2, ((PlayletCardStruct) aCListenerS6S0400000_9.l3).getInfo(), null, null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S0400000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.profiletab.vie.PlayletTabCardViewHolder$bind$3", "com_ss_android_ugc_aweme_playlet_profiletab_viewholder_PlayletTabCardViewHolder$bind$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$3(Y.ACListenerS6S0400000_9 r17, android.view.View r18) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS6S0400000_9.LIZ$3(Y.ACListenerS6S0400000_9, android.view.View):void");
    }

    public ACListenerS6S0400000_9(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
