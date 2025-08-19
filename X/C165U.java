package X;

import Y.ACListenerS14S0300000_13;
import Y.ACListenerS21S0300000_20;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarConfigHolder;
import com.ss.android.ugc.aweme.o.oseekbar.model.SeekbarConfig;
import com.ss.android.ugc.aweme.o.oseekbar.model.TotalSeekbarConfig;
import com.ss.android.ugc.aweme.o.oseekbar.view.OSeekBar;
import com.ss.android.ugc.aweme.poi.model.AlbumTabListModel;
import com.ss.android.ugc.aweme.poi.model.PhotoHighlight;
import com.ss.android.ugc.aweme.poi.model.PoiPhoto;
import com.ss.android.ugc.aweme.video.PoiSimPlayerVideoView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.165U, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C165U extends C164E {
    public final boolean c;
    public int d;
    public final int e;
    public final String f;
    public final C0WEO g;
    public boolean h;
    public final RunnableC207597165g i;
    public boolean j;
    public long k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f4240m;
    public boolean n;
    public boolean o;
    public int p;
    public int q;
    public final FrameLayout r;
    public final OSeekBar s;

    /* renamed from: t, reason: collision with root package name */
    public final PoiSimPlayerVideoView f4241t;
    public final SmartImageView u;
    public final DuxImageView v;
    public final LinearLayout w;
    public final DuxTextView x;
    public final DuxTextView y;
    public final C207592165b z;

    @Override // X.C164E
    public final void LJJIZ() {
        s2();
    }

    @Override // X.C164E
    public final boolean j2() {
        Boolean boolLIZLLL = this.f4241t.LIZLLL();
        if (boolLIZLLL != null) {
            return boolLIZLLL.booleanValue();
        }
        return false;
    }

    @Override // X.C164E
    public final void k2() {
        if (Intrinsics.areEqual(this.f4241t.LIZLLL(), Boolean.TRUE)) {
            this.f4241t.LJFF();
        }
    }

    @Override // X.C164E
    public final void l2() {
        if (this.a == 0 && Intrinsics.areEqual(this.f4241t.LIZLLL(), Boolean.TRUE)) {
            this.f4241t.LJFF();
        }
    }

    @Override // X.C164E
    public final void m2() {
        this.f4241t.LJI();
        boolean z = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("poi_repo", 1).getBoolean("poi_head_video_play_mute_status", true);
        this.h = z;
        this.f4241t.setMute(z);
        s2();
    }

    @Override // X.C164E
    public final void onDestroy() {
        TimonTransmit.android_view_View_removeCallbacks(this.itemView, this.i);
        this.f4241t.LJIIIZ(this.z);
        this.f4241t.LJII();
        this.f4241t.LJIIIIZZ();
    }

    @Override // X.C164E
    public final void q2() {
        this.j = true;
        s2();
        if (this.c) {
            this.f4241t.setSurfaceVisibility(0);
        }
    }

    public final void t2() {
        if (this.a == 0 && this.j) {
            this.u.setVisibility(4);
            this.v.setVisibility(4);
            this.f4241t.LJIIJJI();
        }
    }

    @Override // X.C164E
    public final void p2() {
        this.j = false;
        if (this.a == 0 && Intrinsics.areEqual(this.f4241t.LIZLLL(), Boolean.TRUE)) {
            this.f4241t.LJFF();
        }
        if (this.c) {
            this.f4241t.setSurfaceVisibility(4);
        }
    }

    public final void s2() {
        if (this.a == 0 && this.j) {
            if (this.f4241t.LJ()) {
                if (this.f4240m) {
                    if (this.c) {
                        TimonTransmit.android_view_View_postDelayed(this.itemView, this.i, 2000L);
                        return;
                    } else {
                        t2();
                        return;
                    }
                }
                this.u.setVisibility(0);
                this.v.setVisibility(0);
                return;
            }
            if (!Intrinsics.areEqual(this.f4241t.LIZJ(), Boolean.TRUE)) {
                return;
            }
            this.u.setVisibility(4);
            this.f4241t.LJIIJJI();
        }
    }

    @Override // X.C164E
    public final void r2(int i) {
        this.d = i;
    }

    @Override // X.C164E
    public final void o2(int i, int i2) {
        if (this.o && this.q == 2) {
            int i3 = i / 2;
            this.itemView.setTranslationY(((this.d - this.e) / 2) - i3);
            this.w.setTranslationY(((this.d - this.e) / 2) - i3);
        }
    }

    @Override // X.C164E
    public final void i2(final PoiPhoto poiPhoto, int i, int i2) {
        String str;
        float fFloatValue;
        Intrinsics.checkNotNullParameter(poiPhoto, "poiPhoto");
        this.q = i;
        TimonTransmit.android_view_View_post(this.r, new Runnable() { // from class: X.165a
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C165U c165u = this.a;
                PoiPhoto poiPhoto2 = poiPhoto;
                int i3 = poiPhoto2.videoWidth;
                int i4 = poiPhoto2.videoHeight;
                int width = c165u.r.getWidth();
                if (i3 > 0 && i4 > 0 && width > 0) {
                    float f = width * (i4 / i3);
                    ViewGroup.LayoutParams layoutParams = c165u.r.getLayoutParams();
                    layoutParams.height = (int) f;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c165u.r, layoutParams);
                }
            }
        });
        String str2 = poiPhoto.videoId;
        if (str2 == null || (str = poiPhoto.videoUrl) == null) {
            return;
        }
        Float f = poiPhoto.videoDuration;
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        this.k = (long) (fFloatValue * 1000);
        PoiSimPlayerVideoView poiSimPlayerVideoView = this.f4241t;
        StringBuilder sb = StringBuilderCache.get();
        String str3 = this.f;
        if (str3 == null) {
            str3 = "";
        }
        sb.append(str3);
        sb.append(str2);
        poiSimPlayerVideoView.LIZIZ(StringBuilderCache.release(sb), str2, str);
        this.f4241t.LJIIIZ(this.z);
        this.f4241t.LIZ(this.z);
        this.f4241t.LJI();
        this.f4241t.setMute(this.h);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) poiPhoto.videoCoverUrl);
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
        lightenImageRequestBuilderLoad.with(this.itemView.getContext());
        lightenImageRequestBuilderLoad.into(this.u);
        lightenImageRequestBuilderLoad.display();
        if (!this.j) {
            this.f4241t.setSurfaceVisibility(4);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v28, types: [X.165b] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.165g] */
    public C165U(View itemView, boolean z, int i, int i2, String str, C0WEO c0weo) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.c = z;
        this.d = i;
        this.e = i2;
        this.f = str;
        this.g = c0weo;
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("poi_repo", 1).getBoolean("poi_head_video_play_mute_status", true);
        this.i = new Runnable() { // from class: X.165g
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.t2();
            }
        };
        this.j = !z;
        this.f4240m = NetworkUtils.isWifi(itemView.getContext());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mfh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.r = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mfk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        OSeekBar oSeekBar = (OSeekBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.s = oSeekBar;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mfl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f4241t = (PoiSimPlayerVideoView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mfi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.u = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mfj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        DuxImageView duxImageView = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.v = duxImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vx1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.w = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v02);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.x = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zgv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.y = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        this.z = new InterfaceC1319360kKR() { // from class: X.165b
            @Override // X.InterfaceC1319360kKR
            public final void onComplete() {
            }

            @Override // X.InterfaceC1319360kKR
            public final void onResume() {
            }

            @Override // X.InterfaceC1319360kKR
            public final void onPause() {
                this.a.v.setVisibility(0);
            }

            @Override // X.InterfaceC1319360kKR
            public final void onPlay() {
                this.a.v.setVisibility(4);
                this.a.u.setVisibility(4);
            }

            @Override // X.InterfaceC1319360kKR
            public final void LJLIL(long j) {
                C165U c165u = this.a;
                if (c165u.k > 0) {
                    c165u.s.setProgress((int) (((j * 100) / r3) + 1.0f));
                }
            }
        };
        oSeekBar.setMax(100);
        Lazy lazy = OSeekbarConfigHolder.LIZ;
        oSeekBar.setDefaultStyleConfig(new SeekbarConfig().LIZ());
        oSeekBar.setActiveStyleConfig(OSeekbarConfigHolder.LIZIZ());
        oSeekBar.setDragStyleConfig(OSeekbarConfigHolder.LIZJ());
        TotalSeekbarConfig totalSeekbarConfig = new TotalSeekbarConfig();
        totalSeekbarConfig.LJIJ = oSeekBar.getDefaultStyleConfig();
        totalSeekbarConfig.LJIJI = oSeekBar.getActiveStyleConfig();
        totalSeekbarConfig.LJIJJ = oSeekBar.getDragStyleConfig();
        oSeekBar.LIZJ(totalSeekbarConfig);
        oSeekBar.LIZIZ(new SeekBar.OnSeekBarChangeListener() { // from class: X.0WES
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
                C0WEO c0weo2 = this.a.g;
                if (c0weo2 != null) {
                    c0weo2.LIZ();
                }
                this.a.l = true;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar) {
                C0WEO c0weo2 = this.a.g;
                if (c0weo2 != null) {
                    c0weo2.LIZIZ();
                }
                this.a.l = false;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i3, boolean z2) {
                C165U c165u = this.a;
                if (c165u.l) {
                    c165u.f4241t.LJIIJ(i3);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS21S0300000_20(duxImageView, this, itemView, 25));
    }

    @Override // X.C164E
    public final void h2(C20646215jt itemData, int i, int i2, List<AlbumTabListModel> subTabItemList, int i3, int i4) {
        List<PoiPhoto> listLIZLLL;
        PoiPhoto poiPhoto;
        List<PoiPhoto> listLIZLLL2;
        PoiPhoto poiPhoto2;
        String title;
        String titleColor;
        String subtitleColor;
        String subtitle;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(subTabItemList, "subTabItemList");
        this.o = true;
        this.p = (i3 - this.e) / 2;
        this.w.setVisibility(0);
        this.itemView.setTranslationY(this.p);
        this.w.setTranslationY(this.p);
        AnonymousClass1644 anonymousClass1644LIZIZ = itemData.LIZIZ();
        if (anonymousClass1644LIZIZ != null && (listLIZLLL2 = anonymousClass1644LIZIZ.LIZLLL()) != null && (poiPhoto2 = listLIZLLL2.get(0)) != null) {
            DuxTextView duxTextView = this.x;
            PhotoHighlight photoHighlight = poiPhoto2.highlight;
            String str = "";
            if (photoHighlight == null || (title = photoHighlight.getTitle()) == null) {
                title = "";
            }
            duxTextView.setText(title);
            DuxTextView duxTextView2 = this.y;
            PhotoHighlight photoHighlight2 = poiPhoto2.highlight;
            if (photoHighlight2 != null && (subtitle = photoHighlight2.getSubtitle()) != null) {
                str = subtitle;
            }
            duxTextView2.setText(str);
            DuxTextView duxTextView3 = this.x;
            PhotoHighlight photoHighlight3 = poiPhoto2.highlight;
            String str2 = "#FFFFFF";
            if (photoHighlight3 == null || (titleColor = photoHighlight3.getTitleColor()) == null) {
                titleColor = "#FFFFFF";
            }
            duxTextView3.setTextColor(C0W7D.LIZ(titleColor));
            DuxTextView duxTextView4 = this.y;
            PhotoHighlight photoHighlight4 = poiPhoto2.highlight;
            if (photoHighlight4 != null && (subtitleColor = photoHighlight4.getSubtitleColor()) != null) {
                str2 = subtitleColor;
            }
            duxTextView4.setTextColor(C0W7D.LIZ(str2));
        }
        DuxTextView duxTextView5 = this.x;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView5, new ACListenerS14S0300000_13(this, duxTextView5, itemData, 22));
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS14S0300000_13(this, itemView, itemData, 23));
        AnonymousClass1644 anonymousClass1644LIZIZ2 = itemData.LIZIZ();
        if (anonymousClass1644LIZIZ2 != null && (listLIZLLL = anonymousClass1644LIZIZ2.LIZLLL()) != null && (poiPhoto = listLIZLLL.get(0)) != null) {
            i2(poiPhoto, i, i2);
        }
    }
}
