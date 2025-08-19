package X;

import Y.ACListenerS33S0200000_20;
import Y.ACListenerS6S0301000_20;
import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.rips.interaction.edit.musicpanel.FormatLiveMusicPlayingAnimationView;
import com.bytedance.android.format.model.SingleSong;
import com.bytedance.android.format.ui.ECDraweeView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.ies.bullet.core.device.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0WkX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C836260WkX extends RecyclerView.Adapter<C836270WkY> {
    public final List<SingleSong> a = new ArrayList();
    public int b = -1;
    public InterfaceC827340WQv c;
    public Float d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d123e, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C836270WkY(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        int iIntValue;
        C836270WkY holder = (C836270WkY) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        SingleSong song = (SingleSong) ((ArrayList) this.a).get(i);
        if (this.b == i) {
            z = true;
        } else {
            z = false;
        }
        holder.getClass();
        Intrinsics.checkNotNullParameter(song, "song");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind,coverUrl:");
        sb.append(song.getSongId());
        sb.append(',');
        sb.append(song.getTitle());
        sb.append(',');
        sb.append(song.getAuthor());
        sb.append(',');
        sb.append(song.getDuration());
        sb.append(',');
        sb.append(song.getCoverUrl());
        sb.append(',');
        sb.append(song.getSongUrl());
        sb.append('}');
        ALogger.d("FormatLiveMusicChooseDialog", StringBuilderCache.release(sb));
        String coverUrl = song.getCoverUrl();
        if (coverUrl != null) {
            C836260WkX c836260WkX = holder.h;
            ECDraweeView eCDraweeView = holder.b;
            c836260WkX.getClass();
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(coverUrl));
            imageRequestBuilderNewBuilderWithSource.setProgressiveRenderingEnabled(true);
            ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
            UIUtils uIUtils = UIUtils.INSTANCE;
            Context context = eCDraweeView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            float fDip2Px = uIUtils.dip2Px(context, 8.0f);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(eCDraweeView.getController());
            eCDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
            eCDraweeView.setCornerRadius(fDip2Px, fDip2Px, fDip2Px, fDip2Px);
            if (z) {
                Context context2 = eCDraweeView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                eCDraweeView.setBorderWidth(uIUtils.dip2Px(context2, 3.0f));
                eCDraweeView.setBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(eCDraweeView.getContext().getResources(), R.color.__res_0x7f060c4a));
            } else {
                eCDraweeView.setBorderWidth(0.0f);
                eCDraweeView.setBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(eCDraweeView.getContext().getResources(), R.color.transparent));
            }
            eCDraweeView.invalidate();
        }
        String title = song.getTitle();
        if (title != null) {
            holder.d.setText(title);
        }
        Integer duration = song.getDuration();
        if (duration != null) {
            iIntValue = duration.intValue();
        } else {
            iIntValue = 0;
        }
        String strLIZ = C0QY6.LIZ(iIntValue * 1000);
        Intrinsics.checkNotNull(strLIZ);
        if (StringsKt__StringsJVMKt.startsWith$default(strLIZ, "0", false, 2, null)) {
            strLIZ = strLIZ.substring(1);
            Intrinsics.checkNotNullExpressionValue(strLIZ, "substring(...)");
        }
        holder.f.setText(strLIZ);
        holder.e.setText("");
        String author = song.getAuthor();
        if (author != null) {
            TextView textView = holder.e;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(author);
            sb2.append(" · ");
            textView.setText(StringBuilderCache.release(sb2));
        }
        if (z) {
            holder.d.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(holder.a.getContext().getResources(), R.color.__res_0x7f060c4a));
            holder.c.setVisibility(0);
            FormatLiveMusicPlayingAnimationView formatLiveMusicPlayingAnimationView = holder.g;
            if (formatLiveMusicPlayingAnimationView != null) {
                formatLiveMusicPlayingAnimationView.setVisibility(0);
                formatLiveMusicPlayingAnimationView.i.start();
                formatLiveMusicPlayingAnimationView.j.start();
                formatLiveMusicPlayingAnimationView.k.start();
            }
        } else {
            holder.d.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(holder.a.getContext().getResources(), R.color.__res_0x7f060c4b));
            FormatLiveMusicPlayingAnimationView formatLiveMusicPlayingAnimationView2 = holder.g;
            if (formatLiveMusicPlayingAnimationView2 != null) {
                formatLiveMusicPlayingAnimationView2.setVisibility(8);
            }
            FormatLiveMusicPlayingAnimationView formatLiveMusicPlayingAnimationView3 = holder.g;
            if (formatLiveMusicPlayingAnimationView3 != null) {
                formatLiveMusicPlayingAnimationView3.i.cancel();
                formatLiveMusicPlayingAnimationView3.j.cancel();
                formatLiveMusicPlayingAnimationView3.k.cancel();
            }
            holder.c.setVisibility(8);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.c, new ACListenerS33S0200000_20(holder.h, holder, 5));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.a, new ACListenerS6S0301000_20(holder, holder.h, song, i, 0));
    }
}
