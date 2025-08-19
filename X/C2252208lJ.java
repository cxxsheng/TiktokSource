package X;

import Y.ACListenerS9S0101000_4;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.AccurateQuestionAnswerViewHolder;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstractSections;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08lJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2252208lJ extends RecyclerView.Adapter<C2252308lK> {
    public final NextLiveData<Integer> a;
    public FrameLayout b;
    public List<VideoAbstractSections> c;
    public Function1<? super Long, Unit> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<VideoAbstractSections> list = this.c;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public C2252208lJ(NextLiveData<Integer> curPlayingItem) {
        Intrinsics.checkNotNullParameter(curPlayingItem, "curPlayingItem");
        this.a = curPlayingItem;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        C2252308lK holder = (C2252308lK) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        this.a.removeObserver(holder.e);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        int iIntValue;
        C2252308lK holder = (C2252308lK) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        this.a.observeForever(holder.e);
        Integer value = this.a.getValue();
        if (value != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = -1;
        }
        if (holder.b == iIntValue) {
            holder.d.setVisibility(0);
        } else {
            holder.d.setVisibility(8);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3204, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C2252308lK(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        VideoAbstractSections videoAbstractSections;
        int width;
        int length;
        int iIntValue;
        C2252308lK holder = (C2252308lK) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.b = i;
        List<VideoAbstractSections> list = this.c;
        if (list != null) {
            videoAbstractSections = (VideoAbstractSections) CollectionsKt___CollectionsKt.getOrNull(list, i);
        } else {
            videoAbstractSections = null;
        }
        FrameLayout frameLayout = this.b;
        if (frameLayout != null) {
            width = frameLayout.getWidth();
        } else {
            width = UserPublishActiveness.INVALID_VALUE;
        }
        if (videoAbstractSections != null) {
            String strLIZ = C792870Uwk.LIZ.LIZ(C792870Uwk.LIZJ((int) videoAbstractSections.getJumpTime()), false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZ);
            sb.append(' ');
            String strRelease = StringBuilderCache.release(sb);
            if (StringUtilsKt.isNonNullOrEmpty(videoAbstractSections.getTitle())) {
                int i2 = AccurateQuestionAnswerViewHolder.n6;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(videoAbstractSections.getTitle());
                String strRelease2 = StringBuilderCache.release(sb2);
                TextPaint paint = holder.c.getPaint();
                Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
                String string = C23506092v.LIZ(strRelease2, paint, (int) (width - C850710XIs.LIZIZ(77)), 1).toString();
                length = string.length();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(string);
                sb3.append('\n');
                strRelease = StringBuilderCache.release(sb3);
            } else {
                length = strRelease.length();
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease);
            sb4.append(videoAbstractSections.getContentText());
            SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb4));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 0, length, 33);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(holder.c.getContext(), R.color.white)), 0, length, 33);
            holder.c.setText(spannableString);
            Integer value = holder.a.getValue();
            if (value != null) {
                iIntValue = value.intValue();
            } else {
                iIntValue = -1;
            }
            if (holder.b == iIntValue) {
                holder.d.setVisibility(0);
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f0815d1);
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderLoad.autoPlayAnimations(true);
            lightenImageRequestBuilderLoad.into(holder.d);
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_CENTER);
            lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0z1q
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view, Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                    AnimatedDrawable2 animatedDrawable2;
                    if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
                        animatedDrawable2.setPrivateFrameScheduler(new C1890170zB6(((AnimatedDrawable2) animatable).getAnimationBackend()));
                    }
                }
            });
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS9S0101000_4(i, this, 4));
    }
}
