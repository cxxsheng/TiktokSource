package X;

import Y.ATListenerS651S0100000_47;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.component.nativeview.api.VideoModelWrap;
import com.minigame.merge.miniapp.util.VideoUtils;
import com.minigame.merge.miniapp.video.core.VideoGestureSupportViewGroup;
import com.minigame.merge.miniapp.video.plugin.feature.toolbar.VideoSpeedControlPanel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CBx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class ViewOnClickListenerC2230581CBx extends C1CC1 implements View.OnClickListener, InterfaceC1218960hiV {
    public TextView c;
    public TextView d;
    public SeekBar e;
    public TextView f;
    public ImageView g;
    public ImageView h;
    public ImageView i;
    public View j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public C1CC7 f4626m;
    public boolean n;
    public boolean o;
    public int p;
    public int q;
    public String r = "%02d:%02d";

    @Override // X.C1CC1
    public final int LIZIZ() {
        return R.layout.__res_0x7f0d259f;
    }

    @Override // X.C1CC1
    public final int LIZJ() {
        return R.id.nrn;
    }

    @Override // X.InterfaceC1218960hiV
    public final void LIZ() {
        this.l.setVisibility(0);
    }

    public final void LJI() {
        SeekBar seekBar = this.e;
        if (seekBar != null) {
            seekBar.setProgress(0);
            this.e.setSecondaryProgress(0);
        }
        LJIIIIZZ(0);
        this.n = false;
        ImageView imageView = this.i;
        if (imageView != null) {
            imageView.setImageResource(R.drawable.__res_0x7f084846);
        }
    }

    public final void LJIIIIZZ(int i) {
        this.q = i;
        TextView textView = this.c;
        if (textView != null) {
            textView.setText(VideoUtils.LIZ(i, this.r));
        }
    }

    public final void LJIIIZ(int i) {
        String str;
        this.p = i;
        if (i > 3600000) {
            str = "%d:%02d:%02d";
        } else {
            str = "%02d:%02d";
        }
        this.r = str;
        TextView textView = this.f;
        if (textView != null) {
            textView.setText(VideoUtils.LIZ(i, str));
        }
        LJIIIIZZ(this.q);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJFF(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC2230581CBx.class.getName());
            LJFF(this, view);
        }
    }

    public final void LJII(boolean z, boolean z2) {
        int i;
        int i2;
        ImageView imageView = this.g;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
        if (z) {
            ImageView imageView2 = this.g;
            if (z2) {
                i2 = R.drawable.__res_0x7f084888;
            } else {
                i2 = R.drawable.__res_0x7f08488d;
            }
            imageView2.setImageResource(i2);
        }
    }

    @Override // X.C1CC1
    public final void LIZLLL(Context context, VideoGestureSupportViewGroup videoGestureSupportViewGroup) {
        int i;
        super.LIZLLL(context, videoGestureSupportViewGroup);
        View view = this.a;
        if (view == null) {
            return;
        }
        this.i = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nro);
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.nrp);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.nsi);
        this.e = (SeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.nsc);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.nsh);
        this.g = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.nr6);
        this.h = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.nrs);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.nru);
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.nsd);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.nsf);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.h, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.i, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.g, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, this);
        this.e.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.1CBv
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
                seekBar.getProgress();
                C1CC7 c1cc7 = this.a.f4626m;
                if (c1cc7 != null) {
                    C1CC6 c1cc6 = (C1CC6) c1cc7;
                    c1cc6.LIZ.LJIIJ();
                    if (c1cc6.LIZ.LIZJ() != null) {
                        c1cc6.LIZ.LIZJ().execCommand(2010);
                    }
                    C2230571CBw c2230571CBw = c1cc6.LIZ;
                    if (c2230571CBw.k) {
                        c2230571CBw.k = false;
                        c2230571CBw.LJIILIIL();
                    }
                    C2230571CBw c2230571CBw2 = c1cc6.LIZ;
                    c2230571CBw2.c = Boolean.valueOf(c2230571CBw2.e.b);
                    c1cc6.LIZ.e.LJ(false);
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar) {
                int progress = seekBar.getProgress();
                SeekBar seekBar2 = this.a.e;
                if (seekBar2 != null) {
                    seekBar2.getSecondaryProgress();
                }
                C1CC7 c1cc7 = this.a.f4626m;
                if (c1cc7 != null) {
                    C1CC6 c1cc6 = (C1CC6) c1cc7;
                    C2230571CBw c2230571CBw = c1cc6.LIZ;
                    Boolean bool = c2230571CBw.c;
                    if (bool != null) {
                        c2230571CBw.e.LJ(bool.booleanValue());
                    }
                    if (c1cc6.LIZ.LIZJ() != null) {
                        c1cc6.LIZ.LIZJ().LIZIZ(new C1CBA(117));
                    }
                    c1cc6.LIZ.LJIIIZ();
                }
                ViewOnClickListenerC2230581CBx viewOnClickListenerC2230581CBx = this.a;
                C1CC7 c1cc72 = viewOnClickListenerC2230581CBx.f4626m;
                if (c1cc72 != null) {
                    int i2 = (progress * viewOnClickListenerC2230581CBx.p) / 100;
                    C1CC6 c1cc62 = (C1CC6) c1cc72;
                    if (c1cc62.LIZ.LIZJ() != null) {
                        c1cc62.LIZ.LIZJ().LIZ(new C1CAZ(2009, Integer.valueOf(i2)));
                    }
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
                if (z) {
                    ViewOnClickListenerC2230581CBx viewOnClickListenerC2230581CBx = this.a;
                    viewOnClickListenerC2230581CBx.LJIIIIZZ((viewOnClickListenerC2230581CBx.p * i2) / 100);
                    ViewOnClickListenerC2230581CBx viewOnClickListenerC2230581CBx2 = this.a;
                    C1CC7 c1cc7 = viewOnClickListenerC2230581CBx2.f4626m;
                    if (c1cc7 != null) {
                        int i3 = (viewOnClickListenerC2230581CBx2.p * i2) / 100;
                        Bundle bundle = new Bundle();
                        bundle.putInt("position", i3);
                        bundle.putString("seekFrom", "seekBar");
                        ((C1CC6) c1cc7).LIZ.LIZJ().LIZIZ(new C1CBA(116, bundle));
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("seekprogress");
                sb.append(i2);
                C1CBD.LIZ(StringBuilderCache.release(sb));
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.e, new ATListenerS651S0100000_47(this, 3));
        ImageView imageView = this.h;
        if (imageView != null) {
            if (this.o) {
                i = R.drawable.__res_0x7f084849;
            } else {
                i = R.drawable.__res_0x7f084848;
            }
            imageView.setImageResource(i);
        }
    }

    public static void LJFF(ViewOnClickListenerC2230581CBx viewOnClickListenerC2230581CBx, View view) {
        C1CC7 c1cc7;
        VideoSpeedControlPanel.Layout layout;
        C1CC6 c1cc6;
        C2230571CBw c2230571CBw;
        VideoModelWrap videoModelWrap;
        int i;
        viewOnClickListenerC2230581CBx.getClass();
        int id = view.getId();
        if (id == R.id.nrs) {
            C496460JSf.LIZ(VideoUtils.LIZIZ(viewOnClickListenerC2230581CBx.a));
            C1CC7 c1cc72 = viewOnClickListenerC2230581CBx.f4626m;
            if (c1cc72 != null) {
                C1CC6 c1cc62 = (C1CC6) c1cc72;
                if (c1cc62.LIZ.LIZJ() != null) {
                    c1cc62.LIZ.LIZJ().execCommand(1002);
                }
            }
        } else if (view.getId() == R.id.nro) {
            C1CC7 c1cc73 = viewOnClickListenerC2230581CBx.f4626m;
            if (c1cc73 != null) {
                C1CC6 c1cc63 = (C1CC6) c1cc73;
                if (!viewOnClickListenerC2230581CBx.n) {
                    c1cc63.LIZ.LIZJ().execCommand(2007);
                } else {
                    c1cc63.LIZ.LIZJ().execCommand(2008);
                }
            }
        } else if (id == R.id.nr6) {
            C1CC7 c1cc74 = viewOnClickListenerC2230581CBx.f4626m;
            if (c1cc74 != null && (videoModelWrap = (c2230571CBw = (c1cc6 = (C1CC6) c1cc74).LIZ).n) != null) {
                boolean z = videoModelWrap.muted;
                C1CAS c1casLIZJ = c2230571CBw.LIZJ();
                if (z) {
                    i = 2014;
                } else {
                    i = 2013;
                }
                c1casLIZJ.execCommand(i);
                C2230571CBw c2230571CBw2 = c1cc6.LIZ;
                boolean z2 = !z;
                c2230571CBw2.n.muted = z2;
                c2230571CBw2.g.LJII(true, z2);
            }
        } else if (view.getId() == R.id.nsf && (c1cc7 = viewOnClickListenerC2230581CBx.f4626m) != null) {
            C1CC6 c1cc64 = (C1CC6) c1cc7;
            C2230571CBw c2230571CBw3 = c1cc64.LIZ;
            if (c2230571CBw3.o && c2230571CBw3.p == 0) {
                VideoSpeedControlPanel videoSpeedControlPanel = c2230571CBw3.f4625m;
                VideoSpeedControlPanel.Layout layout2 = VideoSpeedControlPanel.Layout.FULLSCREEN;
                videoSpeedControlPanel.getClass();
                Intrinsics.checkNotNullParameter(layout2, "layout");
                if (videoSpeedControlPanel.a != layout2) {
                    videoSpeedControlPanel.a = layout2;
                    videoSpeedControlPanel.addView(videoSpeedControlPanel.LIZIZ());
                }
                videoSpeedControlPanel.e = true;
                videoSpeedControlPanel.setVisibility(0);
            } else {
                VideoSpeedControlPanel videoSpeedControlPanel2 = c2230571CBw3.f4625m;
                float width = c2230571CBw3.LIZLLL().getWidth();
                c1cc64.LIZ.LIZIZ();
                if (width < C496360JRv.LIZIZ(328.0f)) {
                    layout = VideoSpeedControlPanel.Layout.SMALL;
                } else {
                    layout = VideoSpeedControlPanel.Layout.NORMAL;
                }
                videoSpeedControlPanel2.getClass();
                Intrinsics.checkNotNullParameter(layout, "layout");
                if (videoSpeedControlPanel2.a != layout) {
                    videoSpeedControlPanel2.a = layout;
                    videoSpeedControlPanel2.addView(videoSpeedControlPanel2.LIZIZ());
                }
                videoSpeedControlPanel2.e = true;
                videoSpeedControlPanel2.setVisibility(0);
            }
            c1cc64.LIZ.LJIIJJI(false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC2230581CBx.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.vi.plu.fea.to.BottomToolbarLayout", "com_minigame_merge_miniapp_video_plugin_feature_toolbar_BottomToolbarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
