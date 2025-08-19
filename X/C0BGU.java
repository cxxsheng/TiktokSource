package X;

import Y.ACListenerS19S0200000_6;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.music.model.MusicPerformanceStruct;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BGU, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BGU extends AbstractC1334170kiK {
    public final C0BGW v;
    public final ArrayList<MusicPerformanceStruct> w;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return this.w.size();
    }

    public C0BGU(C1349860l7d interaction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        this.v = interaction;
        this.w = new ArrayList<>();
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Context context;
        if (viewGroup != null && (context = viewGroup.getContext()) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2b65, viewGroup, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C0BGT(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.v);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        MusicPerformanceStruct musicPerformanceStruct;
        if (i < 0 || i >= this.w.size() || (musicPerformanceStruct = this.w.get(i)) == null || !(viewHolder instanceof C0BGT)) {
            return;
        }
        C0BGT c0bgt = (C0BGT) viewHolder;
        c0bgt.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0bgt.itemView, new ACListenerS19S0200000_6(musicPerformanceStruct, c0bgt, 106));
        RemoteImageView remoteImageView = c0bgt.b;
        String str = "";
        if (remoteImageView != null) {
            String posterUrl = musicPerformanceStruct.getPosterUrl();
            if (posterUrl == null) {
                posterUrl = "";
            }
            remoteImageView.setImageURI(posterUrl);
        }
        DmtTextView dmtTextView = c0bgt.c;
        if (dmtTextView != null) {
            String title = musicPerformanceStruct.getTitle();
            if (title == null) {
                title = "";
            }
            dmtTextView.setText(title);
        }
        DmtTextView dmtTextView2 = c0bgt.d;
        if (dmtTextView2 != null) {
            String showTime = musicPerformanceStruct.getShowTime();
            if (showTime == null) {
                showTime = "";
            }
            dmtTextView2.setText(showTime);
        }
        DmtTextView dmtTextView3 = c0bgt.e;
        if (dmtTextView3 != null) {
            String venueName = musicPerformanceStruct.getVenueName();
            if (venueName != null) {
                str = venueName;
            }
            dmtTextView3.setText(str);
        }
    }
}
