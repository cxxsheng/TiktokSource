package X;

import Y.ACListenerS32S0200000_19;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstractSections;
import com.ss.android.ugc.aweme.search.videoabstract.SearchVideoAbstractSectionViewHolder;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0VXJ, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VXJ extends RecyclerView.Adapter<SearchVideoAbstractSectionViewHolder> {
    public final C1201060hFd a;
    public final List<VideoAbstractSections> b;
    public C812630VnW c;
    public IDuxToastOperation d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    public C0VXJ(C1201060hFd presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.a = presenter;
        this.b = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        SearchVideoAbstractSectionViewHolder holder = (SearchVideoAbstractSectionViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        this.a.LIZLLL.removeObserver(holder.i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        SearchVideoAbstractSectionViewHolder holder = (SearchVideoAbstractSectionViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        this.a.LIZLLL.observeForever(holder.i, false);
        holder.h2(this.a.LIZLLL.getValue());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d30d1, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        SearchVideoAbstractSectionViewHolder searchVideoAbstractSectionViewHolder = new SearchVideoAbstractSectionViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(searchVideoAbstractSectionViewHolder.e, new ACListenerS32S0200000_19(searchVideoAbstractSectionViewHolder, this, 41));
        return searchVideoAbstractSectionViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        SearchVideoAbstractSectionViewHolder holder = (SearchVideoAbstractSectionViewHolder) viewHolder;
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
            TextView textView = holder.c;
            Context context = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            TextView textView2 = holder.c;
            String contentText = videoAbstractSections.getContentText();
            Intrinsics.checkNotNull(contentText, "null cannot be cast to non-null type kotlin.CharSequence");
            textView.setText(C865070Xpu.LIZJ(context, textView2, contentText, videoAbstractSections.getTextExtra(), false));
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
            TextView textView3 = holder.a;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            SmartImageView smartImageView = holder.d;
            if (smartImageView == null) {
                return;
            }
            smartImageView.setVisibility(8);
        }
    }
}
