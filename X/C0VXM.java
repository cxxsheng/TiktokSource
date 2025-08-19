package X;

import Y.ACListenerS32S0200000_19;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.adapter.videoabstract.CommentVideoAbstractSectionViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstractSections;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0VXM, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VXM extends RecyclerView.Adapter<CommentVideoAbstractSectionViewHolder> {
    public final C1043560d9b a;
    public final List<VideoAbstractSections> b;
    public Aweme c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    public C0VXM(C1043560d9b presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.a = presenter;
        this.b = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        CommentVideoAbstractSectionViewHolder holder = (CommentVideoAbstractSectionViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        this.a.f.removeObserver(holder.i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        CommentVideoAbstractSectionViewHolder holder = (CommentVideoAbstractSectionViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        this.a.f.observeForever(holder.i, false);
        holder.h2(this.a.f.getValue());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0478, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        CommentVideoAbstractSectionViewHolder commentVideoAbstractSectionViewHolder = new CommentVideoAbstractSectionViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commentVideoAbstractSectionViewHolder.e, new ACListenerS32S0200000_19(commentVideoAbstractSectionViewHolder, this, 24));
        return commentVideoAbstractSectionViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        CommentVideoAbstractSectionViewHolder holder = (CommentVideoAbstractSectionViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.f = i;
        VideoAbstractSections videoAbstractSections = (VideoAbstractSections) CollectionsKt___CollectionsKt.getOrNull(this.b, i);
        holder.itemView.setVisibility(8);
        holder.h = -1L;
        if (videoAbstractSections != null) {
            holder.h = videoAbstractSections.getJumpTime();
            holder.itemView.setVisibility(0);
            holder.b.setText(videoAbstractSections.getTitle());
            CharSequence text = holder.b.getText();
            if (text != null && text.length() != 0) {
                holder.b.setVisibility(0);
            } else {
                holder.b.setVisibility(8);
            }
            holder.c.setText(videoAbstractSections.getContentText());
            if (videoAbstractSections.getJumpTime() >= 0) {
                holder.a.setText(C792870Uwk.LIZ.LIZ(C792870Uwk.LIZJ((int) videoAbstractSections.getJumpTime()), false));
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f08547f);
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                lightenImageRequestBuilderLoad.autoPlayAnimations(true);
                lightenImageRequestBuilderLoad.into(holder.d);
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_BOTTOM_START);
                lightenImageRequestBuilderLoad.display();
                Paint.FontMetrics fontMetrics = holder.b.getPaint().getFontMetrics();
                float f = (fontMetrics.bottom - fontMetrics.top) + fontMetrics.leading;
                float f2 = 10;
                C1214150hak.LJIIIIZZ(holder.d, (int) ((MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + ((f * 1.06d) / 2)) - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) / 2)));
                Paint.FontMetrics fontMetrics2 = holder.a.getPaint().getFontMetrics();
                float f3 = 2;
                C1214150hak.LJIIIIZZ(holder.a, (int) ((MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + (f / f3)) - (((fontMetrics2.bottom - fontMetrics2.top) + fontMetrics2.leading) / f3)));
                return;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._4b1_res_0x7f0ac4f9);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingTop(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingRight(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingBottom());
            }
            TextView textView = holder.a;
            if (textView != null) {
                textView.setVisibility(8);
            }
            SmartImageView smartImageView = holder.d;
            if (smartImageView == null) {
                return;
            }
            smartImageView.setVisibility(8);
        }
    }
}
