package X;

import Y.ACListenerS37S0200000_24;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.mix.ext.MixDescExtensionKt;
import com.ss.android.ugc.aweme.mix.refactor.dialog.CompilationListFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dr3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1070500dr3 extends C1034320cuh {
    public final RemoteImageView e;
    public final DuxImageView f;
    public final DuxTextView g;
    public final DuxTextView h;
    public final DuxImageView i;

    public final void h2() {
        DuxTextView duxTextView = this.h;
        if (duxTextView != null) {
            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.TextPrimary));
        }
    }

    public final void i2(Aweme aweme) {
        long diggCount;
        UrlModel cover;
        if (!this.a.LJI.night()) {
            h2();
        }
        if (aweme == null) {
            return;
        }
        C094Z.LIZIZ(this.f, 12, 12, 1.15f, 1.3f);
        C094Z.LIZLLL(this.g, 12.0f, 1.15f, 1.3f);
        C094Z.LIZLLL(this.h, 13.0f, 1.15f, 1.3f);
        RemoteImageView remoteImageView = this.e;
        if (remoteImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, new ACListenerS37S0200000_24(aweme, this, 63));
        }
        DuxTextView duxTextView = this.h;
        if (duxTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS37S0200000_24(aweme, this, 64));
        }
        AwemeStatistics statistics = aweme.getStatistics();
        if (statistics != null) {
            diggCount = statistics.getDiggCount();
        } else {
            diggCount = 0;
        }
        DuxTextView duxTextView2 = this.g;
        if (duxTextView2 != null) {
            duxTextView2.setText(C1HGI.LIZIZ(diggCount));
        }
        DuxTextView duxTextView3 = this.h;
        if (duxTextView3 != null) {
            duxTextView3.setText(aweme.getDesc());
        }
        if (!C1699130uCy.LJIILLIIL(aweme) && !C1699130uCy.LJIJI(aweme)) {
            MixDescExtensionKt.LIZ(aweme, this.h, !this.a.LJI.night());
        }
        RemoteImageView remoteImageView2 = this.e;
        if (remoteImageView2 != null) {
            if (this.a.LIZ.isDetail()) {
                remoteImageView2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060040));
            }
            Video video = aweme.getVideo();
            if (video != null) {
                cover = video.getCover();
            } else {
                cover = null;
            }
            FrescoHelper.LJIIJJI(cover, remoteImageView2);
        }
        if (C21629519e6.LJJLIIIJLLLLLLLZ(aweme)) {
            DuxImageView duxImageView = this.i;
            if (duxImageView != null) {
                duxImageView.setVisibility(0);
                return;
            }
            return;
        }
        DuxImageView duxImageView2 = this.i;
        if (duxImageView2 == null) {
            return;
        }
        duxImageView2.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1070500dr3(View view, C1699430uDS config, CompilationListFragment component) {
        super(view, config, component);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(component, "component");
        this.e = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.eue);
        this.f = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.f62);
        this.g = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.f6g);
        this.h = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.euf);
        this.i = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._420_res_0x7f0ac937);
    }
}
