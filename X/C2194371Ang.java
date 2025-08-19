package X;

import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ang, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2194371Ang extends RecyclerView.ViewHolder {
    public final C05C6 a;
    public final RemoteImageView b;
    public final DuxImageView c;
    public final LottieAnimationView d;
    public final DuxTextView e;
    public final DuxTextView f;
    public final DuxImageView g;
    public final DuxTextView h;

    public final void i2(MDLunaDataSource mDLunaDataSource) {
        TrackPlayable trackPlayable;
        boolean z;
        int i;
        Track track;
        if (!TextUtils.isEmpty(mDLunaDataSource.getCoverUrl())) {
            FrescoHelper.bindImage(this.b, mDLunaDataSource.getCoverUrl());
        } else {
            FrescoHelper.bindDrawableResource(this.b, R.drawable.__res_0x7f084508);
        }
        DuxTextView duxTextView = this.f;
        if (duxTextView != null) {
            duxTextView.setText(mDLunaDataSource.LJII);
        }
        IPlayable lunaOriginData = mDLunaDataSource.getLunaOriginData();
        if (lunaOriginData instanceof TrackPlayable) {
            trackPlayable = (TrackPlayable) lunaOriginData;
        } else {
            trackPlayable = null;
        }
        if (trackPlayable != null && (track = trackPlayable.getTrack()) != null && track.getOnlyVipPlayable()) {
            z = true;
        } else {
            z = false;
        }
        DuxImageView duxImageView = this.g;
        if (duxImageView != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            duxImageView.setVisibility(i);
        }
        String strLIZ = C2194771AoK.LIZ(mDLunaDataSource);
        if (strLIZ == null || strLIZ.length() <= 0) {
            strLIZ = C1900440zRf.LJFF(R.string.__res_0x7f1160b0);
        }
        DuxTextView duxTextView2 = this.h;
        if (duxTextView2 != null) {
            duxTextView2.setText(strLIZ);
        }
    }

    public final void j2(PlaybackState state) {
        DuxImageView duxImageView;
        Intrinsics.checkNotNullParameter(state, "state");
        int[] iArr = C1363640lTr.LIZIZ;
        int i = iArr[state.ordinal()];
        if (i != 1 && i != 2) {
            if ((i == 3 || i == 4) && (duxImageView = this.c) != null) {
                duxImageView.setImageDrawable(C1900440zRf.LJ(R.drawable.__res_0x7f08456d));
            }
        } else {
            DuxImageView duxImageView2 = this.c;
            if (duxImageView2 != null) {
                duxImageView2.setImageDrawable(C1900440zRf.LJ(R.drawable.__res_0x7f08456c));
            }
        }
        int i2 = iArr[state.ordinal()];
        if (i2 != 1 && i2 != 2) {
            if (i2 != 3) {
                LottieAnimationView lottieAnimationView = this.d;
                if (lottieAnimationView != null) {
                    lottieAnimationView.setVisibility(8);
                }
                LottieAnimationView lottieAnimationView2 = this.d;
                if (lottieAnimationView2 != null) {
                    lottieAnimationView2.pauseAnimation();
                    return;
                }
                return;
            }
            LottieAnimationView lottieAnimationView3 = this.d;
            if (lottieAnimationView3 != null) {
                lottieAnimationView3.setVisibility(0);
            }
            LottieAnimationView lottieAnimationView4 = this.d;
            if (lottieAnimationView4 == null) {
                return;
            }
            lottieAnimationView4.pauseAnimation();
            return;
        }
        LottieAnimationView lottieAnimationView5 = this.d;
        if (lottieAnimationView5 != null) {
            lottieAnimationView5.setVisibility(0);
        }
        LottieAnimationView lottieAnimationView6 = this.d;
        if (lottieAnimationView6 == null) {
            return;
        }
        lottieAnimationView6.playAnimation();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(X.C2194731AoG r10) {
        /*
            r9 = this;
            java.lang.String r0 = "dataSourceWrapper"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource r7 = r10.LIZ
            r5 = r9
            android.view.View r0 = r5.itemView
            r2 = 1065353216(0x3f800000, float:1.0)
            r0.setAlpha(r2)
            com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CopyrightStatus r0 = r7.LJIJ
            if (r0 == 0) goto La5
            boolean r1 = r0.canPlay()
            r0 = 1
            if (r1 != r0) goto La5
        L1a:
            java.lang.String r3 = "itemView"
            if (r0 == 0) goto L5f
            int r4 = r10.LIZIZ
            r5.i2(r7)
            android.view.View r0 = r5.itemView
            r0.setAlpha(r2)
            android.view.View r6 = r5.itemView
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r3)
            Y.ACListenerS1S0301000_2 r3 = new Y.ACListenerS1S0301000_2
            r8 = 17
            r3.<init>(r4, r5, r6, r7, r8)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r6, r3)
        L37:
            com.bytedance.dux.text.DuxTextView r1 = r5.e
            if (r1 == 0) goto L44
            int r0 = r10.LIZIZ
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r1.setText(r0)
        L44:
            com.airbnb.lottie.LottieAnimationView r1 = r5.d
            if (r1 == 0) goto L4d
            java.lang.String r0 = "soundwave_black.json"
            r1.setAnimation(r0)
        L4d:
            com.ss.android.ugc.aweme.player.player.PlaybackState r0 = r10.LIZJ
            if (r0 == 0) goto L54
            r5.j2(r0)
        L54:
            com.bytedance.dux.image.DuxImageView r1 = r5.g
            if (r1 == 0) goto L5e
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.ui.DspLargeFontUtils.LIZ
            r0 = 0
            com.ss.android.ugc.aweme.ui.DspLargeFontUtils.LIZIZ(r1, r0)
        L5e:
            return
        L5f:
            boolean r0 = X.C2193281Alv.LIZIZ(r7)
            r1 = 1051595899(0x3eae147b, float:0.34)
            if (r0 == 0) goto L80
            r5.i2(r7)
            android.view.View r0 = r5.itemView
            r0.setAlpha(r1)
            android.view.View r2 = r5.itemView
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            Y.ACListenerS16S0200000_2 r1 = new Y.ACListenerS16S0200000_2
            r0 = 1240(0x4d8, float:1.738E-42)
            r1.<init>(r2, r5, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            goto L37
        L80:
            android.view.View r0 = r5.itemView
            r0.setAlpha(r1)
            com.bytedance.dux.text.DuxTextView r1 = r5.f
            if (r1 == 0) goto L8e
            java.lang.String r0 = ""
            r1.setText(r0)
        L8e:
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r1 = r5.b
            r0 = 2131248392(0x7f084508, float:1.8113344E38)
            com.ss.android.ugc.aweme.base.FrescoHelper.bindDrawableResource(r1, r0)
            com.bytedance.dux.text.DuxTextView r1 = r5.h
            if (r1 == 0) goto L37
            r0 = 2131845253(0x7f116085, float:1.9323922E38)
            java.lang.String r0 = X.C1900440zRf.LJFF(r0)
            r1.setText(r0)
            goto L37
        La5:
            r0 = 0
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2194371Ang.h2(X.1AoG):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2194371Ang(View itemView, C05C6 interaction) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        this.a = interaction;
        this.b = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nj3);
        this.c = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nbh);
        this.d = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tjb);
        this.e = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2_q_res_0x7f0abe4e);
        this.f = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2_t_res_0x7f0abe51);
        this.g = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nt4);
        this.h = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2_r_res_0x7f0abe4f);
    }
}
