package X;

import Y.AObjectS165S0100000_28;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.mix.playback.MixPlaybackViewModel;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k1e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1307710k1e extends AbstractC1307730k1g {
    public final InterfaceC1477705jg b;
    public final MixPlaybackViewModel c;

    @Override // X.AbstractC1307730k1g
    public final Boolean LLLLIL() {
        return Boolean.valueOf(this.c.f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int size;
        ArrayList<Aweme> arrayList;
        C1301530jrg value = this.c.b.getValue();
        if (value != null && (arrayList = value.LIZIZ) != null) {
            size = arrayList.size();
        } else {
            size = 0;
        }
        return size + (!LLLLIL().booleanValue() ? 1 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i == getItemCount() - 1 && !LLLLIL().booleanValue()) {
            return 1;
        }
        return 0;
    }

    public C1307710k1e(C1301640jrr mFragment, C1301590jrm listener) {
        Intrinsics.checkNotNullParameter(mFragment, "mFragment");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b = listener;
        MixPlaybackViewModel mixPlaybackViewModel = (MixPlaybackViewModel) ViewModelProviders.of(mFragment, mFragment).get(MixPlaybackViewModel.class);
        this.c = mixPlaybackViewModel;
        mixPlaybackViewModel.b.observe(mFragment, new AObjectS165S0100000_28(this, 91));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 1) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d25b9, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0eVN
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                }
            };
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d25bb, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        return new C05FT(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Aweme aweme;
        UrlModel cover;
        long playCount;
        ArrayList<Aweme> arrayList;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C05FT) {
            C05FT c05ft = (C05FT) holder;
            C1301530jrg value = this.c.b.getValue();
            Integer numValueOf = null;
            if (value != null && (arrayList = value.LIZIZ) != null) {
                aweme = arrayList.get(i);
            } else {
                aweme = null;
            }
            if (c05ft.getOldPosition() != c05ft.getAdapterPosition() && aweme != null) {
                c05ft.g = aweme;
                RemoteImageView remoteImageView = c05ft.b;
                Video video = aweme.getVideo();
                if (video != null) {
                    cover = video.getCover();
                } else {
                    cover = null;
                }
                FrescoHelper.LJIIJJI(cover, remoteImageView);
                c05ft.c.setText(aweme.getDesc());
                AppCompatTextView appCompatTextView = c05ft.d;
                Context context = c05ft.itemView.getContext();
                Object[] objArr = new Object[1];
                AwemeStatistics statistics = aweme.getStatistics();
                if (statistics != null) {
                    playCount = statistics.getPlayCount();
                } else {
                    playCount = 0;
                }
                objArr[0] = C1HGI.LIZ(playCount);
                appCompatTextView.setText(context.getString(R.string.__res_0x7f115d6f, objArr));
                AppCompatTextView appCompatTextView2 = c05ft.f;
                C792870Uwk c792870Uwk = C792870Uwk.LIZ;
                Video video2 = aweme.getVideo();
                if (video2 != null) {
                    numValueOf = Integer.valueOf(video2.getDuration());
                }
                appCompatTextView2.setText(c792870Uwk.LIZ(C0G0D.LJI(numValueOf) / 1000, false));
                c05ft.e.setText(new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA).format(new Date(aweme.relatedLiveCreateTime * 1000)));
            }
        }
    }
}
