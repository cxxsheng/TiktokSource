package X;

import Y.ACListenerS0S0501000_34;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.format.chatroom.single.aitopic.TopicContentCellUI;
import com.ss.android.ugc.aweme.im.format.chatroom.single.aitopic.TopicContentState;
import com.ss.android.ugc.aweme.im.format.log.FormatLoggerServiceLogic;
import com.ss.android.ugc.aweme.im.format.model.TopicCardStyle;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uNW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1705670uNW extends RecyclerView.Adapter<TopicContentCellUI.TopicSingleViewHolder> {
    public final List<C1705680uNX> a = new ArrayList();
    public Message b;
    public final /* synthetic */ TopicContentCellUI c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    public C1705670uNW(TopicContentCellUI topicContentCellUI) {
        this.c = topicContentCellUI;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        int i2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        TopicCardStyle style;
        Intrinsics.checkNotNullParameter(parent, "parent");
        TopicContentState mState = this.c.getMState();
        if (mState != null && (style = mState.getStyle()) != null) {
            i2 = C1704910uMI.LIZ[style.ordinal()];
        } else {
            i2 = -1;
        }
        if (i2 == 1 || i2 != 2) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d125e, parent, false);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d125f, parent, false);
        }
        TopicContentCellUI topicContentCellUI = this.c;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new TopicContentCellUI.TopicSingleViewHolder(topicContentCellUI, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        TopicCardStyle style;
        TopicContentCellUI.TopicSingleViewHolder holder = (TopicContentCellUI.TopicSingleViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1705680uNX topic = (C1705680uNX) ((ArrayList) this.a).get(i);
        Message message = this.b;
        holder.getClass();
        Intrinsics.checkNotNullParameter(topic, "topic");
        TopicContentState mState = holder.b.getMState();
        if (mState != null) {
            style = mState.getStyle();
        } else {
            style = null;
        }
        String str = "";
        if (style == TopicCardStyle.VISUAL) {
            TextView textView = (TextView) holder.a.getValue();
            if (textView != null) {
                StringBuilder sb = StringBuilderCache.get();
                String strLIZIZ = topic.LIZIZ();
                if (strLIZIZ != null) {
                    str = strLIZIZ;
                }
                sb.append(str);
                sb.append(' ');
                textView.setText(StringBuilderCache.release(sb));
            }
        } else {
            TextView textView2 = (TextView) holder.a.getValue();
            if (textView2 != null) {
                String strLIZIZ2 = topic.LIZIZ();
                if (strLIZIZ2 != null) {
                    str = strLIZIZ2;
                }
                textView2.setText(str);
            }
        }
        View view = (View) holder.a.getValue();
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS0S0501000_34(view, message, holder, holder.b, topic, i, 0));
        }
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("topic_id", String.valueOf(topic.LIZ())), TuplesKt.to("topic_content", String.valueOf(topic.LIZIZ())), TuplesKt.to("topic_index", String.valueOf(i + 1)));
        FormatLoggerServiceLogic formatLoggerServiceLogic = holder.b.getFormatLoggerServiceLogic();
        if (formatLoggerServiceLogic != null) {
            formatLoggerServiceLogic.LJIJ("format_topic_button_show", mapMutableMapOf);
        }
    }
}
