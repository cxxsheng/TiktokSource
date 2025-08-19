package X;

import Y.ACListenerS20S0300000_19;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VisualSpeechParagraph;
import com.ss.android.ugc.aweme.feed.model.VisualSpeechSentence;
import com.ss.android.ugc.aweme.feed.visual_speech.ui.VisualSpeechFullTextViewHolder;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uwh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C792840Uwh extends RecyclerView.Adapter<VisualSpeechFullTextViewHolder> {
    public final C0VEY a;
    public boolean b;
    public final int c;
    public final List<VisualSpeechParagraph> d;
    public Aweme e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.d).size();
    }

    public C792840Uwh(C0VEY presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.a = presenter;
        this.c = 1;
        this.d = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i == ((ArrayList) this.d).size() - 1) {
            return this.c;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        VisualSpeechFullTextViewHolder holder = (VisualSpeechFullTextViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        this.a.f.removeObserver(holder.f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        VisualSpeechFullTextViewHolder holder = (VisualSpeechFullTextViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        this.a.f.observeForever(holder.f, false);
        holder.h2(this.a.f.getValue());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        VisualSpeechFullTextViewHolder holder = (VisualSpeechFullTextViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.c = i;
        VisualSpeechParagraph visualSpeechParagraph = (VisualSpeechParagraph) CollectionsKt___CollectionsKt.getOrNull(this.d, i);
        holder.itemView.setVisibility(8);
        holder.e = -1L;
        if (visualSpeechParagraph != null) {
            holder.e = visualSpeechParagraph.getStartTime();
            holder.itemView.setVisibility(0);
            TextView textView = holder.a;
            List<VisualSpeechSentence> sentences = visualSpeechParagraph.getSentences();
            String strRelease = "";
            if (sentences != null) {
                for (VisualSpeechSentence visualSpeechSentence : sentences) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append(visualSpeechSentence.getText());
                    strRelease = StringBuilderCache.release(sb);
                }
            }
            textView.setText(strRelease);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == this.c) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d08bf, parent, false);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3kd_res_0x7f0abfff);
            if (textView != null) {
                Context context = parent.getContext();
                if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                    C1444405eJ.LIZ(textView, fragmentActivity, textView, this.e, null);
                }
            }
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d08c0, parent, false);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        VisualSpeechFullTextViewHolder visualSpeechFullTextViewHolder = new VisualSpeechFullTextViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(visualSpeechFullTextViewHolder.b, new ACListenerS20S0300000_19(parent, this, visualSpeechFullTextViewHolder, 2));
        return visualSpeechFullTextViewHolder;
    }
}
