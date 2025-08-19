package X;

import O.O;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.rowcontract.RowRecyclableWidget;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.depend.hashtag.LiveHashTag;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.widget.schedule.DelegateWidgetLoadTaskScheduler;
import com.bytedance.android.livesdk.widget.schedule.api.IWidgetVisibilityControl;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.circleinfo.CircleInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0BjV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C300540BjV extends RowRecyclableWidget implements OnMessageListener, Observer<KVData> {
    public TextView a;
    public ImageView b;
    public ImageView c;
    public ImageView d;
    public IMessageManager e;
    public ImageView f;
    public ConstraintLayout g;
    public Room h;
    public boolean i;
    public boolean j;
    public long k;

    /* renamed from: m, reason: collision with root package name */
    public CircleInfo f1420m;
    public Dialog n;
    public DialogFragment o;
    public String l = "";
    public boolean p = true;
    public boolean q = true;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3c44;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a241";
    }

    @Override // com.bytedance.android.live.rowcontract.RowRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        IMessageManager iMessageManager = this.e;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        this.k = 0L;
        this.j = false;
        this.dataCenter.removeObserver(this);
        Dialog dialog = this.n;
        if (dialog != null) {
            dialog.dismiss();
            this.n = null;
        }
        DialogFragment dialogFragment = this.o;
        if (dialogFragment != null) {
            dialogFragment.dismissAllowingStateLoss();
            this.o = null;
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final Animator startShowAnimation() {
        if (C1780506rQ.LIZ.getValue().booleanValue()) {
            ObjectAnimator duration = ObjectAnimator.ofFloat(this.contentView, "alpha", 0.0f, 0.0f).setDuration(500L);
            ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.contentView, "alpha", 0.0f, 1.0f).setDuration(200L);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(duration, duration2);
            animatorSet.start();
            return animatorSet;
        }
        return null;
    }

    public final void Ig() {
        String str;
        HashMap map = new HashMap();
        if (this.h.isLiveTypeAudio()) {
            str = "voice_live";
        } else {
            str = "video_live";
        }
        map.put("live_type", str);
        map.put("anchor_id", this.h.getOwnerUserIdString());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.h.getId());
        sb.append("");
        map.put("room_id", StringBuilderCache.release(sb));
        C290450BJw.LIZIZ(map, ((IInteractService) ServiceManager.getService(IInteractService.class)).getCurrentScene());
        if (this.i) {
            map.put("user_type", "anchor");
        } else {
            map.put("user_type", "user");
        }
        CircleInfo circleInfo = this.f1420m;
        if (circleInfo != null) {
            map.put("circle_name", circleInfo.circleName);
        }
        if (this.i) {
            C2359291HGy.LIZLLL().sendLog("livesdk_circle_icon_click", map, new Object[0]);
        } else {
            C2359291HGy.LIZLLL().sendLog("livesdk_circle_icon_click", map, C274780Aj3.class);
        }
    }

    public final void Jg(LiveHashTag liveHashTag) {
        if (this.f1420m != null) {
            return;
        }
        this.dataCenter.lambda$put$1("cmd_update_live_challenge", liveHashTag);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.a = (TextView) findViewById(R.id.kin);
        this.b = (ImageView) findViewById(R.id.k0e);
        this.c = (ImageView) findViewById(R.id.k0d);
        this.d = (ImageView) findViewById(R.id.k0f);
        this.f = (ImageView) findViewById(R.id.kzp);
        this.g = (ConstraintLayout) findViewById(R.id.kil);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) throws NumberFormatException {
        if (iMessage instanceof C2575609wN) {
            C2575609wN c2575609wN = (C2575609wN) iMessage;
            C300580BjZ c300580BjZLJIILJJIL = c2575609wN.LJIILJJIL();
            if (c300580BjZLJIILJJIL != null) {
                Lg(c300580BjZLJIILJJIL.LIZ, c300580BjZLJIILJJIL.LIZIZ);
                this.h.setLiveHashTagInfo(c2575609wN.getLiveHashTagJsonStr());
                LiveHashTag liveHashTag = (LiveHashTag) this.dataCenter.get("cmd_update_live_challenge", (String) null);
                if (liveHashTag != null && TextUtils.equals(c300580BjZLJIILJJIL.LIZ, liveHashTag.getId())) {
                    Jg(liveHashTag);
                } else {
                    Jg(new LiveHashTag(c300580BjZLJIILJJIL.LIZ, c300580BjZLJIILJJIL.LIZIZ));
                }
            } else {
                Lg("0", "");
                this.h.setLiveHashTagInfo(null);
                Jg(null);
            }
            String strLJIILLIIL = c2575609wN.LJIILLIIL();
            if (!TextUtils.isEmpty(strLJIILLIIL)) {
                ToastUtil.centerToast(strLJIILLIIL);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Kg(long j) {
        if (((Integer) C0C7H.LJIIJ().LIZIZ).intValue() == 2) {
            ToastUtil.centerToast(R.string.__res_0x7f11535c);
            return;
        }
        DialogFragment dialogFragment = this.o;
        if ((dialogFragment != null && dialogFragment.getDialog() != null && this.o.getDialog().isShowing()) || this.h == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("tag_id", String.valueOf(j));
        map.put("challenge_page", "live_detail");
        map.put("enter_from", "live_challenge");
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if (filter != null) {
            String str = filter.getMap().get("enter_from_merge");
            if (str instanceof String) {
                map.put("previous_page", str.toString());
            }
        }
        C2359291HGy.LIZLLL().sendLogWithPrefixCheck("enter_tag_detail", false, map, new C274780Aj3(), Room.class);
        this.o = ((IHostBusiness) ServiceManager.getService(IHostBusiness.class)).showHashTagDialog((Activity) this.context, this.h.getLiveHashTagJsonStr(), new C0B73(this, j));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b8  */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChanged(java.lang.Object r7) throws java.lang.NumberFormatException {
        /*
            r6 = this;
            com.bytedance.ies.sdk.widgets.KVData r7 = (com.bytedance.ies.sdk.widgets.KVData) r7
            boolean r0 = r6.isViewValid()
            if (r0 == 0) goto L2c
            if (r7 == 0) goto L2c
            java.lang.String r0 = r7.getKey()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L2c
            java.lang.Object r0 = r7.getData()
            if (r0 == 0) goto L2c
            java.lang.String r4 = r7.getKey()
            r4.getClass()
            int r0 = r4.hashCode()
            r2 = 3
            r1 = 2
            r5 = 1
            r3 = 0
            switch(r0) {
                case -2095376959: goto L2d;
                case 256598095: goto L49;
                case 294674590: goto L53;
                case 872172481: goto L9c;
                default: goto L2c;
            }
        L2c:
            return
        L2d:
            java.lang.String r0 = "cmd_update_live_challenge"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r7.getData()
            com.bytedance.android.livehostapi.business.depend.hashtag.LiveHashTag r0 = (com.bytedance.android.livehostapi.business.depend.hashtag.LiveHashTag) r0
            if (r0 == 0) goto L2c
            java.lang.String r1 = r0.getId()
            java.lang.String r0 = r0.getName()
            r6.Lg(r1, r0)
            return
        L49:
            java.lang.String r0 = "cmd_update_live_hotspot_show"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L2c
            r0 = 1
            goto L5c
        L53:
            java.lang.String r0 = "data_keyboard_status_douyin"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L2c
            r0 = 2
        L5c:
            r4 = 8
            if (r0 == r5) goto Lb8
            if (r0 == r1) goto L65
            if (r0 == r2) goto La5
            return
        L65:
            java.lang.Object r0 = r7.getData()
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r7.getData()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r2 = r0.booleanValue()
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r6.h
            X.0BjZ r1 = r0.getLiveHashTagInfo()
            boolean r0 = r6.p
            if (r0 == 0) goto Laf
            if (r2 != 0) goto Laf
            if (r1 == 0) goto Laf
            java.lang.String r0 = r1.LIZ
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Laf
            java.lang.String r0 = r1.LIZIZ
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Laf
            android.view.ViewGroup r0 = r6.containerView
            com.bytedance.common.utility.UIUtils.setViewVisibility(r0, r3)
            r6.notifyWidgetEnableState(r5)
            return
        L9c:
            java.lang.String r0 = "data_link_state"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto La5
            return
        La5:
            java.lang.Object r0 = r7.getData()
            java.lang.Integer r0 = (java.lang.Integer) r0
            r0.intValue()
            return
        Laf:
            android.view.ViewGroup r0 = r6.containerView
            com.bytedance.common.utility.UIUtils.setViewVisibility(r0, r4)
            r6.notifyWidgetEnableState(r3)
            return
        Lb8:
            java.lang.Object r0 = r7.getData()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lcf
            r6.p = r3
            android.view.ViewGroup r0 = r6.containerView
            com.bytedance.common.utility.UIUtils.setViewVisibility(r0, r4)
            r6.notifyWidgetEnableState(r3)
            return
        Lcf:
            r6.p = r5
            long r0 = r6.k
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = r6.l
            r6.Lg(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C300540BjV.onChanged(java.lang.Object):void");
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0BjW] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        this.h = (Room) this.dataCenter.get("data_room", (String) null);
        DataCenter dataCenter = this.dataCenter;
        Boolean bool = Boolean.FALSE;
        this.i = ((Boolean) dataCenter.get("data_is_anchor", (String) bool)).booleanValue();
        this.j = ((Boolean) this.dataCenter.get("data_is_from_back_to_pre_room", (String) bool)).booleanValue();
        this.f1420m = this.h.circleInfo;
        DataCenter dataCenter2 = this.dataCenter;
        dataCenter2.observe("cmd_update_live_challenge", this);
        dataCenter2.observe("data_link_state", this);
        dataCenter2.observe("data_keyboard_status_douyin", this);
        dataCenter2.observe("cmd_update_live_hotspot_show", this);
        final ?? r4 = new C1GQ6() { // from class: X.0BjW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws NumberFormatException {
                C300540BjV c300540BjV = this.c;
                if (c300540BjV.f1420m != null) {
                    c300540BjV.b.setBackgroundResource(R.drawable.__res_0x7f086c63);
                    c300540BjV.c.setBackgroundResource(R.drawable.__res_0x7f08691b);
                    UIUtils.setViewVisibility(c300540BjV.b, 0);
                    UIUtils.setViewVisibility(c300540BjV.c, 0);
                    UIUtils.setViewVisibility(c300540BjV.d, 8);
                    c300540BjV.a.setText(c300540BjV.f1420m.circleName);
                    if (c300540BjV.i) {
                        UIUtils.setViewVisibility(c300540BjV.f, 8);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c300540BjV.g, new ACListenerS40S0100000_2(c300540BjV, 501));
                    } else {
                        UIUtils.setViewVisibility(c300540BjV.f, 0);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c300540BjV.g, new ACListenerS43S0100000_6(c300540BjV, 218));
                    }
                } else {
                    View view = c300540BjV.a;
                    if (C0B74.LIZ.getValue().intValue() == 1 || !c300540BjV.a.isShown()) {
                        view = c300540BjV.contentView;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS43S0100000_6(c300540BjV, 219));
                    IMessageManager iMessageManager = (IMessageManager) c300540BjV.dataCenter.get("data_message_manager", (String) null);
                    c300540BjV.e = iMessageManager;
                    if (iMessageManager != null) {
                        iMessageManager.addMessageListener(MessageType.ROOM_CHALLENGE_MESSAGE.getIntType(), c300540BjV);
                    }
                    C300580BjZ liveHashTagInfo = c300540BjV.h.getLiveHashTagInfo();
                    C1779206rD liveHotSpotInfo = c300540BjV.h.getLiveHotSpotInfo();
                    if (liveHotSpotInfo != null && !TextUtils.isEmpty(liveHotSpotInfo.LIZ)) {
                        c300540BjV.p = false;
                    } else {
                        c300540BjV.p = true;
                    }
                    if (liveHashTagInfo != null && !TextUtils.isEmpty(liveHashTagInfo.LIZ) && !TextUtils.isEmpty(liveHashTagInfo.LIZIZ)) {
                        c300540BjV.Lg(liveHashTagInfo.LIZ, liveHashTagInfo.LIZIZ);
                        LiveHashTag liveHashTag = (LiveHashTag) c300540BjV.dataCenter.get("cmd_update_live_challenge", (String) null);
                        if (liveHashTag != null && TextUtils.equals(liveHashTagInfo.LIZ, liveHashTag.getId())) {
                            c300540BjV.Jg(liveHashTag);
                        } else {
                            c300540BjV.Jg(new LiveHashTag(liveHashTagInfo.LIZ, liveHashTagInfo.LIZIZ));
                        }
                    } else {
                        c300540BjV.containerView.setVisibility(8);
                        c300540BjV.notifyWidgetEnableState(false);
                    }
                    UIUtils.setViewVisibility(c300540BjV.f, 8);
                    c300540BjV.b.setBackgroundResource(R.drawable.__res_0x7f086c79);
                    c300540BjV.c.setBackgroundResource(R.drawable.__res_0x7f0869bd);
                    if (!C1780206rN.LIZ.getValue().booleanValue() && !c300540BjV.h.isMergeVSRoom()) {
                        UIUtils.setViewVisibility(c300540BjV.b, 0);
                        UIUtils.setViewVisibility(c300540BjV.c, 0);
                        UIUtils.setViewVisibility(c300540BjV.d, 8);
                    } else {
                        UIUtils.setViewVisibility(c300540BjV.b, 8);
                        UIUtils.setViewVisibility(c300540BjV.c, 8);
                        UIUtils.setViewVisibility(c300540BjV.d, 0);
                    }
                }
                LIZIZ(true);
            }

            {
                super("hash_tag_widget_load");
            }
        };
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter3 = this.dataCenter;
        long id = this.h.getId();
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(id, dataCenter3);
        if (roomContextLIZ != null) {
            roomContextLIZ.qn1().LIZ(new Function1() { // from class: X.0Bja
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    final C300540BjV c300540BjV = this.a;
                    C1GQ6 c1gq6 = r4;
                    c300540BjV.getClass();
                    ((DelegateWidgetLoadTaskScheduler) obj).scheduleP1WidgetLoadTask(c1gq6, new IWidgetVisibilityControl() { // from class: X.0Bjb
                        @Override // com.bytedance.android.livesdk.widget.schedule.api.IWidgetVisibilityControl
                        public final void setWidgetInVisible() {
                            UIUtils.setViewVisibility(c300540BjV.contentView, 4);
                        }

                        @Override // com.bytedance.android.livesdk.widget.schedule.api.IWidgetVisibilityControl
                        public final void setWidgetVisible() {
                            UIUtils.setViewVisibility(c300540BjV.contentView, 0);
                        }
                    });
                    return null;
                }
            });
        }
        if (this.j && "live_challenge_live_detail".equals(this.dataCenter.get("data_from_back_scene", ""))) {
            Kg(this.k);
        }
    }

    public final void Lg(String str, String str2) throws NumberFormatException {
        if (this.f1420m != null) {
            return;
        }
        try {
            Long lValueOf = Long.valueOf(str);
            if (lValueOf.longValue() != 0 && this.k != lValueOf.longValue()) {
                long jLongValue = lValueOf.longValue();
                this.k = jLongValue;
                if (this.i) {
                    C300680Bjj.LIZIZ(jLongValue);
                } else {
                    HashMap map = new HashMap();
                    map.put("tag_id", String.valueOf(jLongValue));
                    C2359291HGy.LIZLLL().sendLog("livesdk_challenge_show", map, new C274780Aj3(), Room.class);
                }
            }
            this.l = str2;
            if (this.k != 0 && !TextUtils.isEmpty(str2)) {
                if (this.p) {
                    this.containerView.setVisibility(0);
                    notifyWidgetEnableState(true);
                } else {
                    this.containerView.setVisibility(8);
                    notifyWidgetEnableState(false);
                }
                if (this.h.isMergeVSRoom()) {
                    this.a.setText("话题");
                    return;
                } else {
                    this.a.setText(this.l);
                    return;
                }
            }
            this.containerView.setVisibility(8);
            notifyWidgetEnableState(false);
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.r.dis.liv373", "ucha4con2", "java/lang/NumberFormatException", ProfileManager.VERSION);
            ALogger.e("hash_tag_info", O.C("change hash tag id exception, tagId = ", str, ", tagName = ", str2));
        }
    }
}
