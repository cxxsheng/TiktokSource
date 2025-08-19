package X;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.miniluna.idl.media.MiniLunaStatus;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Aeq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2188891Aeq extends RecyclerView.ViewHolder {
    public final RemoteImageView a;
    public final View b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final LottieAnimationView f;

    public final void i2(C2194521Anv c2194521Anv) {
        this.e.setVisibility(0);
        this.e.setText(C1103804Dh.LIZLLL(c2194521Anv.getDuration()));
    }

    public final void k2(C2194521Anv c2194521Anv) {
        String string = c2194521Anv.LJIIL;
        if (TextUtils.isEmpty(string)) {
            string = this.itemView.getResources().getString(R.string.__res_0x7f1160b0);
        }
        TextView textView = this.d;
        if (textView != null) {
            textView.setText(string);
        }
    }

    public static boolean l2(C2194521Anv c2194521Anv) {
        TrackPlayable trackPlayable;
        Track track;
        String miniLunaStatus;
        MDLunaDataSource mDLunaDataSource;
        IPlayable lunaOriginData = null;
        if ((c2194521Anv instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) c2194521Anv) != null) {
            lunaOriginData = mDLunaDataSource.getLunaOriginData();
        }
        if ((lunaOriginData instanceof TrackPlayable) && (trackPlayable = (TrackPlayable) lunaOriginData) != null && (track = trackPlayable.getTrack()) != null && (miniLunaStatus = track.getMiniLunaStatus()) != null) {
            return Intrinsics.areEqual(miniLunaStatus, MiniLunaStatus.MINI_LUNA_STATUS_DIVERSION.getStatus());
        }
        return false;
    }

    public final void h2(C2194521Anv c2194521Anv) {
        this.b.setVisibility(8);
        this.a.setVisibility(0);
        if (!TextUtils.isEmpty(c2194521Anv.getCoverUrl())) {
            FrescoHelper.bindImage(this.a, c2194521Anv.getCoverUrl());
        } else {
            FrescoHelper.bindDrawableResource(this.a, R.drawable.__res_0x7f084514);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2188891Aeq(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nb5);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nb6);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2xc_res_0x7f0abbb9);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2xd_res_0x7f0abbba);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2xb_res_0x7f0abbb8);
        this.f = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.p_3);
    }

    public final void j2(int i, int i2, boolean z) {
        LottieAnimationView lottieAnimationView = this.f;
        String str = C2191131AiS.LIZ;
        lottieAnimationView.setAnimation(C2191131AiS.LIZ);
        LottieAnimationView lottieAnimationView2 = this.f;
        if (i == i2) {
            lottieAnimationView2.setVisibility(0);
            if (z) {
                lottieAnimationView2.resumeAnimation();
                return;
            } else {
                lottieAnimationView2.pauseAnimation();
                return;
            }
        }
        lottieAnimationView2.setVisibility(8);
    }
}
