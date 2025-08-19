package Y;

import X.C0XNL;
import X.C1739000vFH;
import X.C1742300vKb;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiExtParams;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.pop.BigEmojiPopHelper;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.pop.PopHelper;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes29.dex */
public class ACListenerS3S0300100_34 implements View.OnClickListener {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static final void onClick$0(ACListenerS3S0300100_34 aCListenerS3S0300100_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS3S0300100_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0300100_34.class.getName());
            LIZ$0(aCListenerS3S0300100_34, view);
        }
    }

    public static final void onClick$1(ACListenerS3S0300100_34 aCListenerS3S0300100_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS3S0300100_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0300100_34.class.getName());
            LIZ$1(aCListenerS3S0300100_34, view);
        }
    }

    public static void LIZ$0(ACListenerS3S0300100_34 aCListenerS3S0300100_34, View view) {
        int callerType;
        String chatType;
        String convId;
        EmojiExtParams emojiExtParams;
        EmojiExtParams emojiExtParams2;
        aCListenerS3S0300100_34.getClass();
        Context context = ((BigEmojiPopHelper) aCListenerS3S0300100_34.l0).LIZ;
        long j = aCListenerS3S0300100_34.j3;
        EmojiChooseParams emojiChooseParams = (EmojiChooseParams) aCListenerS3S0300100_34.l1;
        if (emojiChooseParams != null) {
            callerType = emojiChooseParams.getCallerType();
        } else {
            callerType = 0;
        }
        EmojiChooseParams emojiChooseParams2 = (EmojiChooseParams) aCListenerS3S0300100_34.l1;
        String simpleName = null;
        if (emojiChooseParams2 != null && (emojiExtParams2 = emojiChooseParams2.extParams) != null) {
            chatType = emojiExtParams2.getChatType();
        } else {
            chatType = null;
        }
        EmojiChooseParams emojiChooseParams3 = (EmojiChooseParams) aCListenerS3S0300100_34.l1;
        if (emojiChooseParams3 != null && (emojiExtParams = emojiChooseParams3.extParams) != null) {
            convId = emojiExtParams.getConvId();
        } else {
            convId = null;
        }
        C1742300vKb.LIZ(callerType, j, context, chatType, convId, false);
        C1739000vFH c1739000vFH = (C1739000vFH) aCListenerS3S0300100_34.l2;
        String str = c1739000vFH.LIZ;
        if (str == null) {
            str = "search_emoji_preview";
        }
        EmojiBusinessMobHelper.LIZJ(aCListenerS3S0300100_34.j3, str, c1739000vFH.LIZLLL, c1739000vFH.LJIIJ, c1739000vFH.LIZIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(((BigEmojiPopHelper) aCListenerS3S0300100_34.l0).LJIIJJI());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0300100_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.emo1.pop2.BigEmojiPopHelper$bindOpenAlbumView$1", "com_ss_android_ugc_aweme_emoji_emoticonpanel_pop_BigEmojiPopHelper$bindOpenAlbumView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS3S0300100_34 aCListenerS3S0300100_34, View view) {
        int callerType;
        String chatType;
        String convId;
        EmojiExtParams emojiExtParams;
        EmojiExtParams emojiExtParams2;
        aCListenerS3S0300100_34.getClass();
        Context context = ((PopHelper) aCListenerS3S0300100_34.l0).LIZ;
        long j = aCListenerS3S0300100_34.j3;
        EmojiChooseParams emojiChooseParams = (EmojiChooseParams) aCListenerS3S0300100_34.l1;
        if (emojiChooseParams != null) {
            callerType = emojiChooseParams.getCallerType();
        } else {
            callerType = 0;
        }
        EmojiChooseParams emojiChooseParams2 = (EmojiChooseParams) aCListenerS3S0300100_34.l1;
        String simpleName = null;
        if (emojiChooseParams2 != null && (emojiExtParams2 = emojiChooseParams2.extParams) != null) {
            chatType = emojiExtParams2.getChatType();
        } else {
            chatType = null;
        }
        EmojiChooseParams emojiChooseParams3 = (EmojiChooseParams) aCListenerS3S0300100_34.l1;
        if (emojiChooseParams3 != null && (emojiExtParams = emojiChooseParams3.extParams) != null) {
            convId = emojiExtParams.getConvId();
        } else {
            convId = null;
        }
        C1742300vKb.LIZ(callerType, j, context, chatType, convId, false);
        C1739000vFH c1739000vFH = (C1739000vFH) aCListenerS3S0300100_34.l2;
        String str = c1739000vFH.LIZ;
        if (str == null) {
            str = "search_emoji_preview";
        }
        EmojiBusinessMobHelper.LIZJ(aCListenerS3S0300100_34.j3, str, c1739000vFH.LIZLLL, c1739000vFH.LJIIJ, c1739000vFH.LIZIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(((PopHelper) aCListenerS3S0300100_34.l0).LJIILLIIL());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0300100_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.emo1.pop2.PopHelper$bindOpenAlbumView$1", "com_ss_android_ugc_aweme_emoji_emoticonpanel_pop_PopHelper$bindOpenAlbumView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS3S0300100_34(Object obj, long j, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.j3 = j;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
