package X;

import Y.ACListenerS21S0300000_20;
import android.content.Context;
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
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.poi.newdetail.widget.seekbar.PoiSeekBar;
import com.bytedance.locallife.poi.newdetail.widget.seekbar.PoiSeekbarConfigHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.model.PoiPhoto;
import com.ss.android.ugc.aweme.video.PoiSimPlayerVideoView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.165V, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C165V extends AbstractC207579164o {
    public final boolean c;
    public int d;
    public final int e;
    public final String f;
    public final C0WEP g;
    public boolean h;
    public final RunnableC207596165f i;
    public boolean j;
    public long k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f4242m;
    public boolean n;
    public boolean o;
    public int p;
    public int q;
    public final AbstractC824050WEe r;
    public final FrameLayout s;

    /* renamed from: t, reason: collision with root package name */
    public final PoiSeekBar f4243t;
    public final SmartImageView u;
    public final DuxImageView v;
    public final LinearLayout w;
    public final DuxTextView x;
    public final DuxTextView y;
    public final C207594165d z;

    @Override // X.AbstractC207579164o
    public final void LJJIZ() {
        s2();
    }

    @Override // X.AbstractC207579164o
    public final boolean j2() {
        Boolean boolLIZLLL = this.r.LIZLLL();
        if (boolLIZLLL != null) {
            return boolLIZLLL.booleanValue();
        }
        return false;
    }

    @Override // X.AbstractC207579164o
    public final void k2() {
        if (Intrinsics.areEqual(this.r.LIZLLL(), Boolean.TRUE)) {
            this.r.LJFF();
        }
    }

    @Override // X.AbstractC207579164o
    public final void l2() {
        if (this.a == 0 && Intrinsics.areEqual(this.r.LIZLLL(), Boolean.TRUE)) {
            this.r.LJFF();
        }
    }

    @Override // X.AbstractC207579164o
    public final void m2() {
        this.r.LJI();
        boolean z = HostServiceUtilsKt.LJJJJZ().getBoolean("poi_repo", "poi_head_video_play_mute_status", true);
        this.h = z;
        this.r.setMute(z);
        s2();
    }

    @Override // X.AbstractC207579164o
    public final void onDestroy() {
        TimonTransmit.android_view_View_removeCallbacks(this.itemView, this.i);
        this.r.LJIIIZ(this.z);
        this.r.LJII();
        this.r.LJIIIIZZ();
    }

    @Override // X.AbstractC207579164o
    public final void q2() {
        this.j = true;
        s2();
        if (this.c) {
            this.r.setSurfaceVisibility(0);
        }
    }

    public final void t2() {
        if (this.a == 0 && this.j) {
            this.u.setVisibility(4);
            this.v.setVisibility(4);
            this.r.LJIIJJI();
        }
    }

    @Override // X.AbstractC207579164o
    public final void p2() {
        this.j = false;
        if (this.a == 0 && Intrinsics.areEqual(this.r.LIZLLL(), Boolean.TRUE)) {
            this.r.LJFF();
        }
        if (this.c) {
            this.r.setSurfaceVisibility(4);
        }
    }

    public final void s2() {
        if (this.a == 0 && this.j) {
            if (this.r.LJ()) {
                if (this.f4242m) {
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
            if (!Intrinsics.areEqual(this.r.LIZJ(), Boolean.TRUE)) {
                return;
            }
            this.u.setVisibility(4);
            this.r.LJIIJJI();
        }
    }

    @Override // X.AbstractC207579164o
    public final void r2(int i) {
        this.d = i;
    }

    @Override // X.AbstractC207579164o
    public final void o2(int i, int i2) {
        if (this.o && this.q == 2) {
            int i3 = i / 2;
            this.itemView.setTranslationY(((this.d - this.e) / 2) - i3);
            this.w.setTranslationY(((this.d - this.e) / 2) - i3);
        }
    }

    @Override // X.AbstractC207579164o
    public final void i2(final PoiPhoto poiPhoto, int i, int i2) {
        String str;
        Intrinsics.checkNotNullParameter(poiPhoto, "poiPhoto");
        this.q = i;
        TimonTransmit.android_view_View_post(this.s, new Runnable() { // from class: X.165Z
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C165V c165v = this.a;
                PoiPhoto poiPhoto2 = poiPhoto;
                int i3 = poiPhoto2.videoWidth;
                int i4 = poiPhoto2.videoHeight;
                int width = c165v.s.getWidth();
                if (i3 > 0 && i4 > 0 && width > 0) {
                    float f = width * (i4 / i3);
                    ViewGroup.LayoutParams layoutParams = c165v.s.getLayoutParams();
                    layoutParams.height = (int) f;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c165v.s, layoutParams);
                }
            }
        });
        String str2 = poiPhoto.videoId;
        if (str2 == null || (str = poiPhoto.videoUrl) == null) {
            return;
        }
        Float fValueOf = poiPhoto.videoDuration;
        if (fValueOf == null) {
            fValueOf = Float.valueOf(0.0f);
        }
        this.k = (long) (fValueOf.floatValue() * 1000);
        AbstractC824050WEe abstractC824050WEe = this.r;
        StringBuilder sb = StringBuilderCache.get();
        String str3 = this.f;
        if (str3 == null) {
            str3 = "";
        }
        sb.append(str3);
        sb.append(str2);
        abstractC824050WEe.LIZIZ(StringBuilderCache.release(sb), str2, str);
        this.r.LJIIIZ(this.z);
        this.r.LIZ(this.z);
        this.r.LJI();
        this.r.setMute(this.h);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) poiPhoto.videoCoverUrl);
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
        lightenImageRequestBuilderLoad.with(this.itemView.getContext());
        lightenImageRequestBuilderLoad.into(this.u);
        lightenImageRequestBuilderLoad.display();
        if (!this.j) {
            this.r.setSurfaceVisibility(4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00d7  */
    @Override // X.AbstractC207579164o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(X.C20646115js r6, int r7, int r8, java.util.List<com.ss.android.ugc.aweme.poi.model.AlbumTabListModel> r9, int r10, int r11) {
        /*
            r5 = this;
            java.lang.String r0 = "itemData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "subTabItemList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r0 = 1
            r5.o = r0
            int r0 = r5.e
            int r10 = r10 - r0
            int r0 = r10 / 2
            r5.p = r0
            android.view.View r1 = r5.itemView
            float r0 = (float) r0
            r1.setTranslationY(r0)
            android.widget.LinearLayout r1 = r5.w
            int r0 = r5.p
            float r0 = (float) r0
            r1.setTranslationY(r0)
            X.1645 r0 = r6.LIZIZ()
            r3 = 0
            if (r0 == 0) goto La2
            java.util.List r0 = r0.LIZLLL()
            if (r0 == 0) goto La2
            java.lang.Object r4 = r0.get(r3)
            com.ss.android.ugc.aweme.poi.model.PoiPhoto r4 = (com.ss.android.ugc.aweme.poi.model.PoiPhoto) r4
            if (r4 == 0) goto La2
            com.ss.android.ugc.aweme.poi.model.PhotoHighlight r0 = r4.highlight
            r1 = 0
            if (r0 == 0) goto Ld7
            java.lang.String r0 = r0.getTitle()
            if (r0 == 0) goto Ld7
            com.ss.android.ugc.aweme.poi.model.PhotoHighlight r0 = r4.highlight
            if (r0 == 0) goto L4a
            java.lang.String r1 = r0.getTitle()
        L4a:
            java.lang.String r2 = ""
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r0 != 0) goto Ld7
            android.widget.LinearLayout r0 = r5.w
            r0.setVisibility(r3)
            com.bytedance.dux.text.DuxTextView r1 = r5.x
            com.ss.android.ugc.aweme.poi.model.PhotoHighlight r0 = r4.highlight
            if (r0 == 0) goto Ld5
            java.lang.String r0 = r0.getTitle()
            if (r0 == 0) goto Ld5
        L63:
            r1.setText(r0)
            com.bytedance.dux.text.DuxTextView r1 = r5.y
            com.ss.android.ugc.aweme.poi.model.PhotoHighlight r0 = r4.highlight
            if (r0 == 0) goto L73
            java.lang.String r0 = r0.getSubtitle()
            if (r0 == 0) goto L73
            r2 = r0
        L73:
            r1.setText(r2)
            com.bytedance.dux.text.DuxTextView r1 = r5.x
            kotlin.text.Regex r0 = X.C1345910l1G.LIZ
            com.ss.android.ugc.aweme.poi.model.PhotoHighlight r0 = r4.highlight
            java.lang.String r2 = "#FFFFFF"
            if (r0 == 0) goto L86
            java.lang.String r0 = r0.getTitleColor()
            if (r0 != 0) goto L87
        L86:
            r0 = r2
        L87:
            int r0 = X.C1345910l1G.LIZIZ(r0)
            r1.setTextColor(r0)
            com.bytedance.dux.text.DuxTextView r1 = r5.y
            com.ss.android.ugc.aweme.poi.model.PhotoHighlight r0 = r4.highlight
            if (r0 == 0) goto L9b
            java.lang.String r0 = r0.getSubtitleColor()
            if (r0 == 0) goto L9b
            r2 = r0
        L9b:
            int r0 = X.C1345910l1G.LIZIZ(r2)
            r1.setTextColor(r0)
        La2:
            com.bytedance.dux.text.DuxTextView r2 = r5.x
            Y.ACListenerS21S0300000_20 r1 = new Y.ACListenerS21S0300000_20
            r0 = 3
            r1.<init>(r2, r5, r6, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            android.view.View r2 = r5.itemView
            java.lang.String r0 = "itemView"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            Y.ACListenerS21S0300000_20 r1 = new Y.ACListenerS21S0300000_20
            r0 = 4
            r1.<init>(r2, r5, r6, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            X.1645 r0 = r6.LIZIZ()
            if (r0 == 0) goto Ld4
            java.util.List r0 = r0.LIZLLL()
            if (r0 == 0) goto Ld4
            java.lang.Object r0 = r0.get(r3)
            com.ss.android.ugc.aweme.poi.model.PoiPhoto r0 = (com.ss.android.ugc.aweme.poi.model.PoiPhoto) r0
            if (r0 == 0) goto Ld4
            r5.i2(r0, r7, r8)
        Ld4:
            return
        Ld5:
            r0 = r2
            goto L63
        Ld7:
            android.widget.LinearLayout r1 = r5.w
            r0 = 8
            r1.setVisibility(r0)
            goto La2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C165V.h2(X.15js, int, int, java.util.List, int, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.165d] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.165f] */
    public C165V(View itemView, boolean z, int i, int i2, String str, C0WEP c0wep) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.c = z;
        this.d = i;
        this.e = i2;
        this.f = str;
        this.g = c0wep;
        this.h = HostServiceUtilsKt.LJJJJZ().getBoolean("poi_repo", "poi_head_video_play_mute_status", true);
        this.i = new Runnable() { // from class: X.165f
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.t2();
            }
        };
        this.j = !z;
        this.f4242m = NetworkUtils.isWifi(itemView.getContext());
        InterfaceC1912430zl0 interfaceC1912430zl0LJJLIIIIJ = HostServiceUtilsKt.LJJLIIIIJ();
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "itemView.context");
        PoiSimPlayerVideoView poiSimPlayerVideoViewLJJIJLIJ = interfaceC1912430zl0LJJLIIIIJ.LJJIJLIJ(context);
        this.r = poiSimPlayerVideoViewLJJIJLIJ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mfh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "itemView.findViewById(R.…rip_head_video_container)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.s = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mfk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "itemView.findViewById(R.…trip_head_video_seek_bar)");
        PoiSeekBar poiSeekBar = (PoiSeekBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.f4243t = poiSeekBar;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mfi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "itemView.findViewById(R.…em_trip_head_video_cover)");
        this.u = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mfj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "itemView.findViewById(R.…tem_trip_head_video_play)");
        DuxImageView duxImageView = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.v = duxImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vx1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "itemView.findViewById(R.id.title_container)");
        this.w = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v02);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "itemView.findViewById(R.id.title_text)");
        this.x = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zgv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "itemView.findViewById(R.id.subtitle_text)");
        this.y = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.z = new InterfaceC1319360kKR() { // from class: X.165d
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
                C165V c165v = this.a;
                if (c165v.k > 0) {
                    c165v.f4243t.setProgress((int) (((j * 100) / r3) + 1.0f));
                }
            }
        };
        poiSeekBar.setMax(100);
        Lazy lazy = PoiSeekbarConfigHolder.LIZ;
        poiSeekBar.setDefaultStyleConfig(new C2362621HTt().LIZ());
        poiSeekBar.setActiveStyleConfig(PoiSeekbarConfigHolder.LIZIZ());
        poiSeekBar.setDragStyleConfig(PoiSeekbarConfigHolder.LIZJ());
        C207598165h c207598165h = new C207598165h();
        c207598165h.LIZ = poiSeekBar.getDefaultStyleConfig();
        c207598165h.LIZIZ = poiSeekBar.getActiveStyleConfig();
        c207598165h.LIZJ = poiSeekBar.getDragStyleConfig();
        poiSeekBar.e = c207598165h;
        if (c207598165h.LIZ == null) {
            c207598165h.LIZ = new C2362621HTt();
        }
        poiSeekBar.a = c207598165h.LIZ;
        if (c207598165h.LIZIZ == null) {
            c207598165h.LIZIZ = PoiSeekbarConfigHolder.LIZIZ();
        }
        poiSeekBar.b = c207598165h.LIZIZ;
        if (c207598165h.LIZJ == null) {
            c207598165h.LIZJ = PoiSeekbarConfigHolder.LIZJ();
        }
        poiSeekBar.c = c207598165h.LIZJ;
        poiSeekBar.d = null;
        poiSeekBar.l = true;
        poiSeekBar.setEnabled(true);
        poiSeekBar.i = true;
        poiSeekBar.D = true;
        poiSeekBar.j = 2000L;
        poiSeekBar.n = true;
        poiSeekBar.LIZJ(poiSeekBar.getDefaultStyleConfig());
        poiSeekBar.LIZIZ(new SeekBar.OnSeekBarChangeListener() { // from class: X.0WET
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
                C0WEP c0wep2 = this.a.g;
                if (c0wep2 != null) {
                    c0wep2.LIZ();
                }
                this.a.l = true;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar) {
                C0WEP c0wep2 = this.a.g;
                if (c0wep2 != null) {
                    c0wep2.LIZIZ();
                }
                this.a.l = false;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i3, boolean z2) {
                C165V c165v = this.a;
                if (c165v.l) {
                    c165v.r.LJIIJ(i3);
                }
            }
        });
        frameLayout.addView(poiSimPlayerVideoViewLJJIJLIJ, 0, new FrameLayout.LayoutParams(-1, -1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS21S0300000_20(duxImageView, this, itemView, 5));
    }
}
