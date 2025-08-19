package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.AnimatedImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.Video;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Iz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1373405Iz extends RecyclerView.Adapter<C13464058p> {
    public final InterfaceC13465058q a;
    public final boolean b;
    public final List<Aweme> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    public C1373405Iz(C1329680kb5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
        this.b = true;
        this.c = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        int i2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i3 = C13464058p.f;
        InterfaceC13465058q listener = this.a;
        boolean z = this.b;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (z) {
            i2 = R.layout.__res_0x7f0d0646;
        } else {
            i2 = R.layout.__res_0x7f0d0645;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), i2, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C13464058p(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, listener);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Long lValueOf;
        C13464058p viewHolder2 = (C13464058p) viewHolder;
        Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
        Aweme aweme = (Aweme) ((ArrayList) this.c).get(i);
        viewHolder2.getClass();
        if (aweme != null && aweme.getVideo() != null) {
            AnimatedImageView animatedImageView = viewHolder2.b;
            Video video = aweme.getVideo();
            Intrinsics.checkNotNull(video);
            FrescoHelper.LJIIJJI(video.getCover(), animatedImageView);
            viewHolder2.e = aweme;
            DmtTextView dmtTextView = viewHolder2.c;
            if (dmtTextView != null) {
                dmtTextView.setText(aweme.getDesc());
            }
            DmtTextView dmtTextView2 = viewHolder2.d;
            if (dmtTextView2 != null) {
                AwemeStatistics statistics = aweme.getStatistics();
                if (statistics != null) {
                    lValueOf = Long.valueOf(statistics.getDiggCount());
                } else {
                    lValueOf = null;
                }
                dmtTextView2.setText(C1HGI.LIZ(C0G0D.LJII(lValueOf)));
            }
        }
    }
}
