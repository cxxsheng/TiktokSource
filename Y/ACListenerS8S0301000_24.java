package Y;

import X.C0XNL;
import X.C1072280dtv;
import X.C1078510e3y;
import X.C1081700e97;
import X.C1083570eC8;
import X.C2253641D2p;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelViewModel;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.LPPConfigModuleId;
import com.ss.android.ugc.aweme.feed.long_press_panel.takemessage.TakeMessageServiceFactory;
import com.ss.android.ugc.aweme.feed.long_press_panel.takemessage.TakeMessageServiceImpl;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelIMShareView;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelUserIMShareViewManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.share.api.abtest.IMShareCanToastExp;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.mob.ECSearchImageEntranceMobEvent;
import com.ss.android.ugc.aweme.share.viewmodel.SocialIMViewModel;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.BtnActionInfo;
import com.ss.ugc.aweme.BtnUnit;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS102S0400000_24;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes18.dex */
public class ACListenerS8S0301000_24 implements View.OnClickListener {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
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
        }
    }

    public static final void onClick$0(ACListenerS8S0301000_24 aCListenerS8S0301000_24, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS8S0301000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0301000_24.class.getName());
            LIZ$0(aCListenerS8S0301000_24, view);
        }
    }

    public static final void onClick$1(ACListenerS8S0301000_24 aCListenerS8S0301000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS8S0301000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0301000_24.class.getName());
            LIZ$1(aCListenerS8S0301000_24, view);
        }
    }

    public static final void onClick$2(ACListenerS8S0301000_24 aCListenerS8S0301000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS8S0301000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0301000_24.class.getName());
            LIZ$2(aCListenerS8S0301000_24, view);
        }
    }

    public static void LIZ$0(ACListenerS8S0301000_24 aCListenerS8S0301000_24, View view) throws JSONException {
        String simpleName;
        LinkedHashSet<IMContact> linkedHashSet;
        String id;
        ((LongPressPanelUserIMShareViewManager) aCListenerS8S0301000_24.l0).LIZLLL(aCListenerS8S0301000_24.i3, (LongPressPanelIMShareView) aCListenerS8S0301000_24.l1, (IMContact) aCListenerS8S0301000_24.l2);
        if (!NoDoubleClickUtils.LIZ((LongPressPanelIMShareView) aCListenerS8S0301000_24.l1, 50L)) {
            LongPressPanelUserIMShareViewManager longPressPanelUserIMShareViewManager = (LongPressPanelUserIMShareViewManager) aCListenerS8S0301000_24.l0;
            LongPressPanelIMShareView longPressPanelIMShareView = (LongPressPanelIMShareView) aCListenerS8S0301000_24.l1;
            IMContact iMContact = (IMContact) aCListenerS8S0301000_24.l2;
            int i = aCListenerS8S0301000_24.i3;
            longPressPanelUserIMShareViewManager.getClass();
            if (!((Boolean) IMShareCanToastExp.LIZ.getValue()).booleanValue() || IMProxy.get().getShareService().LJLIL(longPressPanelUserIMShareViewManager.LIZ.y, iMContact)) {
                LongPressPanelViewModel longPressPanelViewModelLIZLLL = longPressPanelUserIMShareViewManager.LIZIZ.LIZIZ.LIZLLL();
                if (longPressPanelViewModelLIZLLL != null && (linkedHashSet = longPressPanelViewModelLIZLLL.l) != null) {
                    linkedHashSet.add(iMContact);
                }
                if (!longPressPanelUserIMShareViewManager.LIZJ(iMContact)) {
                    longPressPanelUserIMShareViewManager.LIZ.y.getExtras().putString("click_position", String.valueOf(i + 1));
                    TakeMessageServiceImpl takeMessageServiceImplLIZ = TakeMessageServiceFactory.LIZ();
                    LongPressPanelParams longPressPanelParams = longPressPanelUserIMShareViewManager.LIZ;
                    takeMessageServiceImplLIZ.LIZJ(longPressPanelParams, longPressPanelUserIMShareViewManager.LIZIZ.LIZIZ, iMContact, longPressPanelParams.y);
                    SocialIMViewModel socialIMViewModelLJ = longPressPanelUserIMShareViewManager.LIZIZ.LIZIZ.LJ();
                    if (socialIMViewModelLJ != null) {
                        socialIMViewModelLJ.Yk1(iMContact, 0);
                        socialIMViewModelLJ.a.postValue(Boolean.TRUE);
                    }
                } else {
                    SocialIMViewModel socialIMViewModelLJ2 = longPressPanelUserIMShareViewManager.LIZIZ.LIZIZ.LJ();
                    if (socialIMViewModelLJ2 != null) {
                        socialIMViewModelLJ2.al1(iMContact);
                    }
                }
                longPressPanelUserIMShareViewManager.LJI(longPressPanelIMShareView, iMContact);
            }
            LongPressPanelUserIMShareViewManager longPressPanelUserIMShareViewManager2 = (LongPressPanelUserIMShareViewManager) aCListenerS8S0301000_24.l0;
            LongPressPanelIMShareView longPressPanelIMShareView2 = (LongPressPanelIMShareView) aCListenerS8S0301000_24.l1;
            LongPressPanelParams longPressPanelParams2 = longPressPanelUserIMShareViewManager2.LIZ;
            C1081700e97 c1081700e97 = LongPressPanelIMShareView.x;
            int viewType = longPressPanelIMShareView2.getViewType();
            c1081700e97.getClass();
            if (viewType != 1 && viewType != 2) {
                id = "";
            } else {
                id = LPPConfigModuleId.TO_FRIEND.getId();
            }
            C1072280dtv.LIZIZ(longPressPanelParams2, id, null, null, null, 28);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S0301000_24.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.lon1.ui.fra1.LongPressPanelUserIMShareViewManager$onBindViewHolder$3", "com_ss_android_ugc_aweme_feed_long_press_panel_ui_framework_LongPressPanelUserIMShareViewManager$onBindViewHolder$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$2(ACListenerS8S0301000_24 aCListenerS8S0301000_24, View view) {
        String simpleName;
        BtnActionInfo btnActionInfo;
        String str;
        Function2<Integer, BtnUnit, Unit> function2 = ((C1078510e3y) aCListenerS8S0301000_24.l0).b;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(aCListenerS8S0301000_24.i3), (BtnUnit) aCListenerS8S0301000_24.l1);
        }
        ECSearchImageEntranceMobEvent eCSearchImageEntranceMobEvent = new ECSearchImageEntranceMobEvent("image_search_entrance_click");
        eCSearchImageEntranceMobEvent.LJJI("search_entrance", "ecom_photo_search_video_watching");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("c25828.d79704_i");
        sb.append(aCListenerS8S0301000_24.i3);
        eCSearchImageEntranceMobEvent.LJJII(((C1078510e3y) aCListenerS8S0301000_24.l0).e, StringBuilderCache.release(sb));
        eCSearchImageEntranceMobEvent.LJJIJIIJI("ecom_photo_search_feed");
        eCSearchImageEntranceMobEvent.LJJLIIJ(Integer.valueOf(aCListenerS8S0301000_24.i3));
        eCSearchImageEntranceMobEvent.LJJLL(((C1078510e3y) aCListenerS8S0301000_24.l0).a);
        eCSearchImageEntranceMobEvent.LJJI("search_image_url", (String) ((Ref.ObjectRef) aCListenerS8S0301000_24.l2).element);
        eCSearchImageEntranceMobEvent.post();
        BtnUnit btnUnit = (BtnUnit) aCListenerS8S0301000_24.l1;
        if (btnUnit != null && (btnActionInfo = btnUnit.clickAction) != null && (str = btnActionInfo.schema) != null) {
            int i = aCListenerS8S0301000_24.i3;
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("c25828.d79704_i");
            sb2.append(i);
            String strRelease = StringBuilderCache.release(sb2);
            PageFinder pageFinderVia = PageFinder.via(view);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken(strRelease, pageFinderVia, null);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str);
            sb3.append("&source_btm_token=");
            sb3.append(strCreateJumpSourceBtmToken);
            SmartRouter.buildRoute(view.getContext(), StringBuilderCache.release(sb3)).open();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb4 = new StringBuilder();
                sb4.append(System.currentTimeMillis());
                sb4.append(",2,");
                sb4.append(aCListenerS8S0301000_24.toString());
                sb4.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb4.append(simpleName);
                sb4.append(',');
                sb4.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb4.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.vi.VideoImageSearchViewHolder$bind$3", "com_ss_android_ugc_aweme_search_vision_video_VideoImageSearchViewHolder$bind$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r23v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r24v0, types: [java.lang.Boolean] */
    public static void LIZ$1(ACListenerS8S0301000_24 aCListenerS8S0301000_24, View view) {
        String uid;
        String simpleName;
        String authorUid;
        String aid;
        String authorUid2;
        String aid2;
        MutableLiveData<String> mutableLiveData;
        if (NoDoubleClickUtils.LIZ((LongPressPanelIMShareView) aCListenerS8S0301000_24.l0, 500L)) {
            simpleName = null;
        } else {
            LongPressPanelUserIMShareViewManager longPressPanelUserIMShareViewManager = (LongPressPanelUserIMShareViewManager) aCListenerS8S0301000_24.l1;
            int i = aCListenerS8S0301000_24.i3;
            LongPressPanelIMShareView longPressPanelIMShareView = (LongPressPanelIMShareView) aCListenerS8S0301000_24.l0;
            IMContact iMContact = (IMContact) aCListenerS8S0301000_24.l2;
            int i2 = i + 1;
            Bundle extras = longPressPanelUserIMShareViewManager.LIZ.y.getExtras();
            boolean z = iMContact instanceof IMConversation;
            String id = "";
            if (z) {
                uid = ((IMConversation) iMContact).getConversationId();
            } else if (!(iMContact instanceof IMUser)) {
                uid = "";
            } else {
                uid = ((IMUser) iMContact).getUid();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("share_order_prefix_");
            sb.append(uid);
            extras.putString(StringBuilderCache.release(sb), String.valueOf(i2));
            int shareState = longPressPanelIMShareView.getShareState();
            if (shareState != 0) {
                if (shareState == 3) {
                    longPressPanelUserIMShareViewManager.LIZ.y.getExtras().putBoolean("notify_share_after_reply_dismiss", true);
                    LongPressPanelViewModel longPressPanelViewModelLIZLLL = longPressPanelUserIMShareViewManager.LIZIZ.LIZIZ.LIZLLL();
                    if (longPressPanelViewModelLIZLLL != null && (mutableLiveData = longPressPanelViewModelLIZLLL.a) != null) {
                        mutableLiveData.postValue("button");
                    }
                    longPressPanelUserIMShareViewManager.LIZ.y.getExtras().putBoolean("mob_extra_params", true);
                    Bundle extras2 = longPressPanelUserIMShareViewManager.LIZ.y.getExtras();
                    extras2.putString("enter_method", "long_press");
                    extras2.putString("button_name", "去看看");
                    extras2.putString("button_type", "share_toast");
                    extras2.putString("postscript_type", "share_video");
                    Aweme aweme = longPressPanelUserIMShareViewManager.LIZ.getAweme();
                    if (aweme != null) {
                        authorUid = aweme.getAuthorUid();
                    } else {
                        authorUid = null;
                    }
                    extras2.putString("author_id", authorUid);
                    Aweme aweme2 = longPressPanelUserIMShareViewManager.LIZ.getAweme();
                    if (aweme2 != null) {
                        aid = aweme2.getAid();
                    } else {
                        aid = null;
                    }
                    extras2.putString("group_id", aid);
                    TakeMessageServiceFactory.LIZ().LJIIJ(longPressPanelUserIMShareViewManager.LIZIZ.LIZIZ.LIZIZ(), iMContact, longPressPanelUserIMShareViewManager.LIZ.y, null, null);
                    Aweme aweme3 = longPressPanelUserIMShareViewManager.LIZ.getAweme();
                    String str = longPressPanelUserIMShareViewManager.LIZ.b;
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", str);
                    eventMapBuilderNewBuilder.appendParam("enter_method", "long_press");
                    if (aweme3 != null) {
                        authorUid2 = aweme3.getAuthorUid();
                    } else {
                        authorUid2 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("author_id", authorUid2);
                    if (aweme3 != null) {
                        aid2 = aweme3.getAid();
                    } else {
                        aid2 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("group_id", aid2);
                    eventMapBuilderNewBuilder.appendParam("panel_type", "long_press");
                    eventMapBuilderNewBuilder.appendParam("postscript_type", "share_video");
                    eventMapBuilderNewBuilder.appendParam("button_name", "捎句话");
                    eventMapBuilderNewBuilder.appendParam("button_type", "under_portrait");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("click_postscript", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelUserIMShareViewManager", "com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelUserIMShareViewManager", "mobClickPostScript", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
                }
                simpleName = null;
            } else {
                longPressPanelUserIMShareViewManager.LIZLLL(i, longPressPanelIMShareView, iMContact);
                ALambdaS497S0200000_24 aLambdaS497S0200000_24 = new ALambdaS497S0200000_24(longPressPanelUserIMShareViewManager, iMContact, 95);
                if (true == ((Boolean) longPressPanelUserIMShareViewManager.LIZ.z.getValue()).booleanValue()) {
                    Aweme aweme4 = longPressPanelUserIMShareViewManager.LIZ.getAweme();
                    if (aweme4 != null) {
                        new C1083570eC8(aweme4, longPressPanelUserIMShareViewManager.LIZ, longPressPanelUserIMShareViewManager.LIZIZ.LIZIZ, iMContact, null, aLambdaS497S0200000_24);
                    }
                } else {
                    Bundle extras3 = longPressPanelUserIMShareViewManager.LIZ.y.getExtras();
                    extras3.putBoolean("hideBottomTips", true);
                    extras3.putBoolean("isLongPressPanel", true);
                    extras3.putBoolean("dismissDialogAfterShare", false);
                    extras3.putBoolean("is_recent_chat_contact", false);
                    ALambdaS102S0400000_24 aLambdaS102S0400000_24 = new ALambdaS102S0400000_24((Function1) aLambdaS497S0200000_24, (Function1<? super Boolean, Unit>) longPressPanelUserIMShareViewManager, (LongPressPanelUserIMShareViewManager) longPressPanelIMShareView, (LongPressPanelIMShareView) iMContact, (IMContact) 2);
                    TakeMessageServiceImpl takeMessageServiceImplLIZ = TakeMessageServiceFactory.LIZ();
                    LongPressPanelParams longPressPanelParams = longPressPanelUserIMShareViewManager.LIZ;
                    takeMessageServiceImplLIZ.LJIIIZ(iMContact, longPressPanelParams, longPressPanelUserIMShareViewManager.LIZIZ.LIZIZ, longPressPanelParams.y, longPressPanelIMShareView, aLambdaS102S0400000_24);
                }
                simpleName = null;
                C2253641D2p.LIZIZ.LJJZZIII(longPressPanelUserIMShareViewManager.LIZ.getAweme(), longPressPanelUserIMShareViewManager.LIZ.b, null);
                HashMap map = new HashMap();
                if (iMContact instanceof IMUser) {
                    map.put("to_user_id", String.valueOf(((IMUser) iMContact).getUid()));
                } else if (z) {
                    String conversationId = ((IMConversation) iMContact).getConversationId();
                    conversationId.toString();
                    map.put("conversation_id", conversationId);
                }
                Function2<LongPressPanelIMShareView, Map<String, String>, Unit> function2 = longPressPanelUserIMShareViewManager.LIZLLL;
                if (function2 != null) {
                    function2.invoke(longPressPanelIMShareView, map);
                }
            }
            LongPressPanelUserIMShareViewManager longPressPanelUserIMShareViewManager2 = (LongPressPanelUserIMShareViewManager) aCListenerS8S0301000_24.l1;
            LongPressPanelIMShareView longPressPanelIMShareView2 = (LongPressPanelIMShareView) aCListenerS8S0301000_24.l0;
            LongPressPanelParams longPressPanelParams2 = longPressPanelUserIMShareViewManager2.LIZ;
            C1081700e97 c1081700e97 = LongPressPanelIMShareView.x;
            int viewType = longPressPanelIMShareView2.getViewType();
            c1081700e97.getClass();
            if (viewType == 1 || viewType == 2) {
                id = LPPConfigModuleId.TO_FRIEND.getId();
            }
            C1072280dtv.LIZIZ(longPressPanelParams2, id, simpleName, simpleName, simpleName, 28);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS8S0301000_24.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.lon1.ui.fra1.LongPressPanelUserIMShareViewManager$onBindViewHolder$4", "com_ss_android_ugc_aweme_feed_long_press_panel_ui_framework_LongPressPanelUserIMShareViewManager$onBindViewHolder$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACListenerS8S0301000_24(C1078510e3y c1078510e3y, C1078510e3y c1078510e3y2, int i, BtnUnit btnUnit, Ref.ObjectRef<String> objectRef) {
        this.$t = objectRef;
        this.l0 = c1078510e3y;
        this.i3 = c1078510e3y2;
        this.l1 = i;
        this.l2 = btnUnit;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACListenerS8S0301000_24(int r2, com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelIMShareView r3, com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelUserIMShareViewManager r4, com.ss.android.ugc.aweme.im.service.model.IMContact r5, int r6) {
        /*
            r1 = this;
            r1.$t = r6
            if (r6 == 0) goto L11
            r0 = r1
            r0.l0 = r3
            r0.l1 = r4
            r0.i3 = r2
            r0.l2 = r5
        Ld:
            r0.<init>()
            return
        L11:
            r0 = r1
            r0.l0 = r4
            r0.i3 = r2
            r0.l1 = r3
            r0.l2 = r5
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS8S0301000_24.<init>(int, com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelIMShareView, com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelUserIMShareViewManager, com.ss.android.ugc.aweme.im.service.model.IMContact, int):void");
    }
}
