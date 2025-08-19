package X;

import Y.ACListenerS20S0300000_19;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstractSections;
import com.ss.android.ugc.aweme.feed.visual_speech.ui.VisualSpeechAbstractTextViewHolder;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uwi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C792850Uwi extends RecyclerView.Adapter<VisualSpeechAbstractTextViewHolder> {
    public final C0VEZ a;
    public final List<VideoAbstractSections> b;
    public Aweme c;
    public boolean d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    public C792850Uwi(C0VEZ presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.a = presenter;
        this.b = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        VisualSpeechAbstractTextViewHolder holder = (VisualSpeechAbstractTextViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        this.a.f.removeObserver(holder.j);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        VisualSpeechAbstractTextViewHolder holder = (VisualSpeechAbstractTextViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        this.a.f.observeForever(holder.j, false);
        holder.h2(this.a.f.getValue());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d08bc, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        VisualSpeechAbstractTextViewHolder visualSpeechAbstractTextViewHolder = new VisualSpeechAbstractTextViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(visualSpeechAbstractTextViewHolder.f, new ACListenerS20S0300000_19(parent, this, visualSpeechAbstractTextViewHolder, 1));
        return visualSpeechAbstractTextViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        VisualSpeechAbstractTextViewHolder holder = (VisualSpeechAbstractTextViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.g = i;
        VideoAbstractSections videoAbstractSections = (VideoAbstractSections) CollectionsKt___CollectionsKt.getOrNull(this.b, i);
        holder.itemView.setVisibility(8);
        holder.i = -1L;
        if (videoAbstractSections != null) {
            holder.i = videoAbstractSections.getJumpTime();
            holder.itemView.setVisibility(0);
            holder.a.setText(C792870Uwk.LIZ.LIZ(C792870Uwk.LIZJ((int) videoAbstractSections.getJumpTime()), false));
            holder.c.setText(videoAbstractSections.getTitle());
            CharSequence text = holder.c.getText();
            if (text != null && text.length() != 0) {
                holder.c.setVisibility(0);
            } else {
                holder.c.setVisibility(8);
            }
            holder.d.setText(videoAbstractSections.getContentText());
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f0815d2);
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderLoad.autoPlayAnimations(true);
            lightenImageRequestBuilderLoad.into(holder.e);
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_BOTTOM_START);
            lightenImageRequestBuilderLoad.display();
        }
    }
}
