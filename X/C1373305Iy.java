package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AnimatedImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Iy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1373305Iy extends RecyclerView.Adapter<C1366105Ge> {
    public final InterfaceC1366005Gd a;
    public final boolean b;
    public final boolean c;
    public final List<Aweme> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.d).size();
    }

    public final void setData(List<? extends Aweme> list) {
        if (CollectionUtils.isEmpty(list)) {
            return;
        }
        ((ArrayList) this.d).clear();
        List<Aweme> list2 = this.d;
        Intrinsics.checkNotNull(list);
        ((ArrayList) list2).addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        int i2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i3 = C1366105Ge.h;
        boolean z = this.c;
        InterfaceC1366005Gd listener = this.a;
        boolean z2 = this.b;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (z2) {
            i2 = R.layout.__res_0x7f0d1dc9;
        } else if (z) {
            i2 = R.layout.__res_0x7f0d0710;
        } else {
            i2 = R.layout.__res_0x7f0d0713;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), i2, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1366105Ge(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, listener);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String nickname;
        User author;
        UrlModel avatarThumb;
        Long lValueOf;
        C1366105Ge viewHolder2 = (C1366105Ge) viewHolder;
        Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
        Aweme aweme = (Aweme) ((ArrayList) this.d).get(i);
        viewHolder2.getClass();
        if (aweme != null && aweme.getVideo() != null) {
            AnimatedImageView animatedImageView = viewHolder2.b;
            Video video = aweme.getVideo();
            Intrinsics.checkNotNull(video);
            FrescoHelper.LJIIJJI(video.getCover(), animatedImageView);
            viewHolder2.g = aweme;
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
            SimpleDraweeView simpleDraweeView = viewHolder2.e;
            if (simpleDraweeView != null && (author = aweme.getAuthor()) != null && (avatarThumb = author.getAvatarThumb()) != null) {
                FrescoHelper.LIZJ(simpleDraweeView, avatarThumb);
            }
            DmtTextView dmtTextView3 = viewHolder2.f;
            if (dmtTextView3 != null) {
                User author2 = aweme.getAuthor();
                if (author2 == null || (nickname = author2.getNickname()) == null) {
                    nickname = "昵称";
                }
                dmtTextView3.setText(nickname);
            }
        }
    }

    public C1373305Iy(InterfaceC1366005Gd listener, boolean z, boolean z2, int i) {
        z = (i & 2) != 0 ? false : z;
        z2 = (i & 4) != 0 ? false : z2;
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
        this.b = z;
        this.c = z2;
        this.d = new ArrayList();
    }
}
