package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DXW, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DXW extends AbstractC874340YBp {
    public final View h;
    public final String i;
    public C2261641DXj j;
    public Boolean k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final View f4716m;
    public final Context n;
    public InterfaceC1477705jg o;
    public C1DY6 p;
    public DmtTextView q;
    public C1DY6 r;
    public SmartImageView s;

    /* renamed from: t, reason: collision with root package name */
    public DmtTextView f4717t;
    public DmtTextView u;

    @Override // X.InterfaceC1332560kfj
    public final void K0() {
        p2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p2() {
        Video video;
        UrlModel cover;
        UrlModel cover2;
        T t2 = this.a;
        if (t2 != 0 && (video = ((Aweme) t2).getVideo()) != null && video.isCallback()) {
            if (o2(this.i, video)) {
                this.c = true;
                return;
            }
            if (C1971607h9.LIZ(video.getOptimizedCover())) {
                cover = video.getOptimizedCover();
            } else {
                cover = video.getCover();
            }
            if (!C1971607h9.LIZ(cover)) {
                this.b.setImageResource(R.color.__res_0x7f061728);
                Boolean bool = this.k;
                Intrinsics.checkNotNull(bool);
                C14F6.LIZJ(0, bool.booleanValue()).LJ(getLayoutPosition());
                return;
            }
            if (C1971607h9.LIZ(video.getOptimizedCover())) {
                cover2 = video.getOptimizedCover();
            } else {
                cover2 = video.getCover();
            }
            super.m2(cover2, this.i, this.j);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1DXW(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.h = itemView;
        this.i = "AwemeViewHolder";
    }

    @Override // X.AbstractC874340YBp
    public final boolean o2(String str, Video video) {
        if (str != null) {
            if (video.isUseStaticCover()) {
                C0XKT.LIZ.getClass();
                return false;
            }
            if (!i2()) {
                return false;
            }
            int i = C1893800zGx.LIZ;
            SmartImageView mCoverView = this.b;
            Intrinsics.checkNotNullExpressionValue(mCoverView, "mCoverView");
            if (!C1893800zGx.LIZIZ(mCoverView, video, str, true, this.f, null, false, null)) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override // X.AbstractC874340YBp
    public final void m2(UrlModel urlModel, String str, ImageDisplayListener imageDisplayListener) {
        super.m2(urlModel, str, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.1DXj] */
    public C1DXW(View itemView, String str, InterfaceC1477705jg interfaceC1477705jg) {
        this(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.f4716m = itemView;
        this.l = str;
        this.n = itemView.getContext();
        this.o = interfaceC1477705jg;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS40S0100000_2(this, 4590));
        this.j = new ImageDisplayListener() { // from class: X.1DXj
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onIntermediateImageFailed(Uri uri, Throwable throwable) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
                Intrinsics.checkNotNullParameter(uri, "uri");
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onRelease(Uri uri) {
                Intrinsics.checkNotNullParameter(uri, "uri");
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onStart(Uri uri, View view) {
                Intrinsics.checkNotNullParameter(uri, "uri");
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Boolean bool = this.LIZIZ.k;
                Intrinsics.checkNotNull(bool);
                boolean zBooleanValue = bool.booleanValue();
                this.LIZIZ.getClass();
                C14F6.LIZJ(0, zBooleanValue).LJ(this.LIZIZ.getLayoutPosition());
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Boolean bool = this.LIZIZ.k;
                Intrinsics.checkNotNull(bool);
                boolean zBooleanValue = bool.booleanValue();
                this.LIZIZ.getClass();
                C14F6.LIZJ(0, zBooleanValue).LJIIJ(this.LIZIZ.getLayoutPosition());
            }
        };
        this.b = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cover);
        this.b.setAnimationListener(this.g);
        Intrinsics.checkNotNull(itemView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3g0_res_0x7f0abf70);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.p = new C1DY6((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        Intrinsics.checkNotNull(itemView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1s8_res_0x7f0ab4c5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.r = new C1DY6((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
    }
}
