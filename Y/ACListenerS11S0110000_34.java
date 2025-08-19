package Y;

import X.C0XNL;
import X.C1726060uuP;
import X.C1728280uxz;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMReplyShootAnimSetting;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes29.dex */
public class ACListenerS11S0110000_34 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS11S0110000_34 aCListenerS11S0110000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS11S0110000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS11S0110000_34.class.getName());
            LIZ$0(aCListenerS11S0110000_34, view);
        }
    }

    public static final void onClick$1(ACListenerS11S0110000_34 aCListenerS11S0110000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS11S0110000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS11S0110000_34.class.getName());
            LIZ$1(aCListenerS11S0110000_34, view);
        }
    }

    public static void LIZ$0(ACListenerS11S0110000_34 aCListenerS11S0110000_34, View view) {
        String simpleName;
        aCListenerS11S0110000_34.getClass();
        if (!NoDoubleClickUtils.LIZ(view, 1000L)) {
            String conversationId = ((Message) aCListenerS11S0110000_34.l0).getConversationId();
            long msgId = ((Message) aCListenerS11S0110000_34.l0).getMsgId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme://im/pic4pic?conversation_id=");
            sb.append(conversationId);
            sb.append("&msg_id=");
            sb.append(msgId);
            sb.append("&enter_from=");
            sb.append("chat");
            sb.append("&entrance=exchange_photo_detail&from_class=story_video_guest_button");
            String strRelease = StringBuilderCache.release(sb);
            if (ABIMReplyShootAnimSetting.LIZ() || aCListenerS11S0110000_34.z1) {
                strRelease = C1728280uxz.LIZJ(strRelease);
            }
            C1726060uuP.LIZJ(strRelease, "top_window", "smart_router");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS11S0110000_34.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.msg3.f.vi.IMChangeStoryVideoFeedViewHolder$bind$1", "com_ss_android_ugc_aweme_im_sdk_msgdetail_feed_video_IMChangeStoryVideoFeedViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS11S0110000_34 aCListenerS11S0110000_34, View view) {
        String simpleName;
        aCListenerS11S0110000_34.getClass();
        if (!NoDoubleClickUtils.LIZ(view, 1000L)) {
            String conversationId = ((Message) aCListenerS11S0110000_34.l0).getConversationId();
            long msgId = ((Message) aCListenerS11S0110000_34.l0).getMsgId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme://im/pic4pic?conversation_id=");
            sb.append(conversationId);
            sb.append("&msg_id=");
            sb.append(msgId);
            sb.append("&enter_from=");
            sb.append("chat");
            sb.append("&entrance=exchange_photo_detail&from_class=story_video_guest_button");
            String strLIZIZ = C1728280uxz.LIZIZ(StringBuilderCache.release(sb), (Message) aCListenerS11S0110000_34.l0);
            if (ABIMReplyShootAnimSetting.LIZ() || aCListenerS11S0110000_34.z1) {
                strLIZIZ = C1728280uxz.LIZJ(strLIZIZ);
            }
            C1726060uuP.LIZJ(strLIZIZ, "top_window", "smart_router");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS11S0110000_34.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.msg3.f.vi.IMChangeStoryVideoFeedViewHolder$bind$2", "com_ss_android_ugc_aweme_im_sdk_msgdetail_feed_video_IMChangeStoryVideoFeedViewHolder$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS11S0110000_34(Message message, boolean z, int i) {
        this.$t = i;
        this.l0 = message;
        this.z1 = z;
    }
}
