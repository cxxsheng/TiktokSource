package X;

import Y.AObjectS165S0100000_28;
import Y.AUListenerS212S0100000_28;
import android.animation.ValueAnimator;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.compliance.business.guestmode.uiwidget.widget.Utils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k9j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1312720k9j extends AbstractC1312530k9Q {
    public View i;
    public final int j;
    public final int k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public ValueAnimator f3155m;
    public final AObjectS165S0100000_28 n;
    public final AUListenerS212S0100000_28 o;

    @Override // X.AbstractC1312530k9Q
    public final void LIZJ() {
    }

    @Override // X.AbstractC1312530k9Q
    public final void LJII() {
    }

    @Override // X.AbstractC1312530k9Q
    public final void LJIIJ() {
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [X.0Lki] */
    @Override // X.AbstractC1312530k9Q
    public final void LIZIZ() {
        Integer num;
        Integer num2;
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.rqu);
        Aweme awemeLJ = LJ();
        Music music = LJ().getMusic();
        if (awemeLJ != null) {
            num = awemeLJ.noSelectedMusic;
        } else {
            num = null;
        }
        if (num != null && (num2 = awemeLJ.noSelectedMusic) != null && num2.intValue() == 1) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.rqq);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(this.j);
            lightenImageRequestBuilderLoad.into((SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            lightenImageRequestBuilderLoad.display();
            this.f.post(new Runnable() { // from class: X.0k9i
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.a, R.id.sqk).setVisibility(8);
                }
            });
        } else if (music != null && !music.isVcdNotAuth && !C1683800toF.LIZ(awemeLJ)) {
            if (TextUtils.isEmpty(music.getOwnerId())) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.rqq);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                LJIIJJI((SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, music.getCoverThumb(), UnitUtils.dp2px(this.k), UnitUtils.dp2px(this.k), null);
                this.f.post(new Runnable() { // from class: X.0k9l
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.a, R.id.sqk).setVisibility(8);
                    }
                });
            } else {
                this.f.post(new Runnable() { // from class: X.0k9m
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.a, R.id.sqk).setVisibility(0);
                    }
                });
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.sqk);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                LJIIJJI((SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, music.getCoverThumb(), UnitUtils.dp2px(this.l), UnitUtils.dp2px(this.l), new DummyImageDisplayListener() { // from class: X.0Lki
                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onFailed(Uri uri, View view, Throwable th) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                    }
                });
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.rqq);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(this.j);
                lightenImageRequestBuilderLoad2.into((SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
                lightenImageRequestBuilderLoad2.display();
            }
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.rqq);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
            LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(this.j);
            lightenImageRequestBuilderLoad3.into((SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
            lightenImageRequestBuilderLoad3.display();
            this.f.post(new Runnable() { // from class: X.0k9n
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.a, R.id.sqk).setVisibility(8);
                }
            });
        }
        this.f.post(new Runnable() { // from class: X.0k9p
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view = this.a.i;
                if (view != null) {
                    view.setRotation(0.0f);
                }
            }
        });
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.rqu);
        TransmitHandler transmitHandler = Utils.LIZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, Utils.LIZIZ(this.c));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.sqk), Utils.LIZIZ(this.c));
    }

    @Override // X.AbstractC1312530k9Q
    public final void LJI(Fragment fragment) {
        MutableLiveData<Integer> mutableLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C0M43 c0m43LJFF = LJFF();
        if (c0m43LJFF != null && (mutableLiveData = c0m43LJFF.b) != null) {
            mutableLiveData.observe(fragment, this.n);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1312720k9j(Fragment fragment, View view) {
        super(fragment, view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.j = R.drawable.__res_0x7f0809a1;
        this.k = 49;
        this.l = 27;
        this.n = new AObjectS165S0100000_28(this, 253);
        this.o = new AUListenerS212S0100000_28(this, 40);
    }

    public static void LJIIJJI(SmartImageView smartImageView, UrlModel urlModel, int i, int i2, C556090Lki c556090Lki) {
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
        lightenImageRequestBuilderLoad.resize(i, i2);
        lightenImageRequestBuilderLoad.LJJIZ = true;
        lightenImageRequestBuilderLoad.callerId("MusicCoverComponent");
        lightenImageRequestBuilderLoad.into(smartImageView);
        lightenImageRequestBuilderLoad.display(c556090Lki);
    }
}
