package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView;
import com.ss.android.ugc.aweme.emoji.smallemoji.RecentSmallEmojiRepo;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlinx.coroutines.flow.MutableStateFlow;

/* renamed from: X.05Dl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class ViewOnClickListenerC1359005Dl extends RecyclerView.ViewHolder implements View.OnClickListener {
    public final RemoteImageView a;
    public final IBaseEmojiView b;
    public BaseEmoji c;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            h2(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1359005Dl.class.getName());
            h2(this, view);
        }
    }

    public static void h2(ViewOnClickListenerC1359005Dl viewOnClickListenerC1359005Dl, View view) {
        String simpleName;
        BaseEmoji baseEmoji = viewOnClickListenerC1359005Dl.c;
        if (baseEmoji != null) {
            MutableStateFlow<List<String>> mutableStateFlow = RecentSmallEmojiRepo.LIZ;
            RecentSmallEmojiRepo.LIZIZ(baseEmoji.getText());
            viewOnClickListenerC1359005Dl.b.inputEmoji(viewOnClickListenerC1359005Dl.c.getText(), 2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC1359005Dl.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.miniemojichoose.MiniEmojiAdapter$EmojiViewHolder", "com_ss_android_ugc_aweme_emoji_miniemojichoose_MiniEmojiAdapter$EmojiViewHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ViewOnClickListenerC1359005Dl(ViewGroup viewGroup, IBaseEmojiView iBaseEmojiView, int i, boolean z) {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d0f76, viewGroup, false));
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.hl3);
        this.a = remoteImageView;
        this.b = iBaseEmojiView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, this);
        if (z) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(remoteImageView, ViewUtils.LJIIIIZZ());
        }
        if (i > 0) {
            remoteImageView.getLayoutParams().height = i;
            remoteImageView.getLayoutParams().width = i;
        }
    }
}
