package X;

import Y.ACListenerS2S0301000_4;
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
import com.ss.android.ugc.aweme.comment.model.BaseQuickCommentItem;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.CommentWordsRecommendStruct;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dTS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1055870dTS extends RecyclerView.Adapter<C1042810d8O> {
    public final boolean b;
    public List<? extends BaseEmoji> c;
    public C08RF e;
    public boolean f;
    public List<String> g;
    public int i;
    public final boolean a = false;
    public List<String> d = C1055930dTY.LIZ().LIZ(null).LIZ;
    public final List<BaseQuickCommentItem> h = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = this.i;
        if (i != 1) {
            if (i != 2) {
                List<? extends BaseEmoji> list = this.c;
                if (list == null) {
                    return 0;
                }
                return list.size();
            }
            return ((ArrayList) this.h).size();
        }
        List<String> list2 = this.g;
        if (list2 == null) {
            return 0;
        }
        return list2.size();
    }

    public final void LLLLIL(Aweme aweme) {
        CommentWordsRecommendStruct commentWordsRecommendStruct;
        List<String> list = null;
        if (C1056040dTj.LIZ(aweme, Boolean.FALSE) && this.b) {
            this.i = 1;
            if (aweme != null && (commentWordsRecommendStruct = aweme.commentWordsRecommend) != null) {
                list = commentWordsRecommendStruct.zeroComment;
            }
            this.g = list;
        } else {
            this.i = 0;
            C1061310dcE c1061310dcELIZ = C1055930dTY.LIZ().LIZ(null);
            List<String> list2 = c1061310dcELIZ.LIZ;
            this.d = list2;
            this.f = c1061310dcELIZ.LIZIZ;
            if (list2 != null && list2.size() > 6) {
                this.d = CollectionsKt___CollectionsKt.dropLast(list2, list2.size() - 6);
            }
            this.c = EmojiServiceProxy.get().getSmartAdapter().loadBaseEmojiAndEnsureSize(this.d, 6);
            this.g = null;
        }
        notifyDataSetChanged();
    }

    public C1055870dTS(Aweme aweme, boolean z) {
        this.b = z;
        LLLLIL(aweme);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0470, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1042810d8O(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a, this.b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        C1042810d8O holder = (C1042810d8O) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        int i2 = this.i;
        if (i2 != 1) {
            if (i2 != 2) {
                List<? extends BaseEmoji> list = this.c;
                if (list != null) {
                    BaseEmoji baseEmoji = list.get(i);
                    holder.h2(baseEmoji);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS2S0301000_4(i, baseEmoji, holder, this, 0));
                    return;
                }
                return;
            }
            BaseQuickCommentItem baseQuickCommentItem = (BaseQuickCommentItem) ((ArrayList) this.h).get(i);
            if (!(baseQuickCommentItem instanceof C1056010dTg)) {
                if (!(baseQuickCommentItem instanceof C1056000dTf)) {
                    return;
                }
                baseQuickCommentItem.getClass();
                holder.h2(null);
                throw null;
            }
            baseQuickCommentItem.getClass();
            holder.i2(null);
            throw null;
        }
        List<String> list2 = this.g;
        if (list2 == null) {
            return;
        }
        final String str = list2.get(i);
        holder.i2(str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new View.OnClickListener() { // from class: X.08RE
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C08RE.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(C08RE c08re, View view) {
                String simpleName;
                C1055870dTS c1055870dTS = c08re.a;
                C08RF c08rf = c1055870dTS.e;
                if (c08rf != null) {
                    List<String> list3 = c1055870dTS.g;
                    Intrinsics.checkNotNull(list3);
                    c08rf.LIZ(i, str, list3, false);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c08re.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ke.con2.qui1.QuickEmojiCommentAdapter$onBindViewHolder$1$1", "com_ss_android_ugc_aweme_comment_keyboard_controller_quickcomment_QuickEmojiCommentAdapter$onBindViewHolder$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
