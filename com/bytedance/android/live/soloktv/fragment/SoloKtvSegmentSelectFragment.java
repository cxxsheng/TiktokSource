package com.bytedance.android.live.soloktv.fragment;

import X.C0C07;
import X.C1621630sBy;
import X.C652510Pbq;
import X.C652710PcA;
import X.C653580PdZ;
import X.C656730Pie;
import X.C656890Piu;
import X.C668970Q5s;
import X.InterfaceC1162704Zy;
import X.InterfaceC653090Pcm;
import X.InterfaceC653610Pdc;
import X.RunnableC656110Phe;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS52S0100000_15;
import android.content.Context;
import android.graphics.RectF;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.soloktv.view.FragmentSelectView;
import com.bytedance.android.live.soloktv.view.NotInterceptMoveNestedScrollView;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class SoloKtvSegmentSelectFragment extends Fragment implements MediaPlayer.OnPreparedListener, SceneInterface {
    public static final int u = ((Number) KtvSettingHelper.LJLLJ.getValue()).intValue() * 1000;
    public long e;
    public long g;
    public long h;
    public String j;
    public String k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public FragmentSelectView f6185m;
    public View n;
    public InterfaceC653090Pcm o;
    public MediaPlayer p;
    public boolean q;
    public long r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final TransmitHandler f6186t;
    public String c = "";
    public String d = "";
    public int f = 3;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/soloktv/fragment/SoloKtvSegmentSelectFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SoloKtvSegmentSelectFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() throws IllegalStateException {
        super.onDestroy();
        MediaPlayer mediaPlayer = this.p;
        if (mediaPlayer != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_stop(mediaPlayer);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws IllegalStateException, NoSuchMethodException, SecurityException {
        super.onResume();
        MediaPlayer mediaPlayer = this.p;
        if (mediaPlayer != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(mediaPlayer);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws IllegalStateException, NoSuchMethodException, SecurityException {
        super.onPause();
        MediaPlayer mediaPlayer = this.p;
        if (mediaPlayer != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_pause(mediaPlayer);
        }
        MediaPlayer mediaPlayer2 = this.p;
        if (mediaPlayer2 != null) {
            mediaPlayer2.getCurrentPosition();
        }
    }

    public SoloKtvSegmentSelectFragment() {
        Looper looperMyLooper = Looper.myLooper();
        Intrinsics.checkNotNull(looperMyLooper);
        TransmitHandler transmitHandler = new TransmitHandler(looperMyLooper);
        QmiHandler.setName2(transmitHandler, "SoloKtvSegmentSelectFragment_<init>_progressGetHandler");
        this.f6186t = transmitHandler;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof InterfaceC653090Pcm) {
            this.o = (InterfaceC653090Pcm) context;
        }
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) throws IllegalStateException {
        MediaPlayer mediaPlayer2;
        this.q = true;
        MediaPlayer mediaPlayer3 = this.p;
        if (mediaPlayer3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(mediaPlayer3);
        }
        long j = this.r;
        if (j > 0 && (mediaPlayer2 = this.p) != null) {
            mediaPlayer2.seekTo((int) j);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("arg_lyrics_url", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.d = string;
            this.e = arguments.getLong("arg_song_id", 0L);
            this.f = arguments.getInt("arg_lyric_type", 3);
            this.g = arguments.getLong("arg_start_time", 0L);
            this.h = arguments.getLong("arg_end_time", 0L);
            arguments.getLong("arg_duration", 0L);
            String string2 = arguments.getString("arg_title", "");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this.c = string2;
            this.j = arguments.getString("arg_lyrics_path");
            this.k = arguments.getString("arg_play_file_path");
            this.s = arguments.getBoolean("ARG_IS_DANGEROUS_COPYRIGHT_SONG");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        Long lValueOf;
        Long lValueOf2;
        Integer numLIZ;
        TextView textView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.back_btn);
        this.n = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            KtvUtilsKt.LIZ(C1621630sBy.LIZJ(24.0f), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        View view2 = this.n;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, com.ss.ttm.player.MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
        }
        this.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yy__res_0x7f0aa2c3);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS52S0100000_15(this, 19));
        }
        FragmentSelectView fragmentSelectView = (FragmentSelectView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jjr);
        this.f6185m = fragmentSelectView;
        if (fragmentSelectView != null) {
            fragmentSelectView.setSegmentChangeCallback(new ALambdaS846S0100000_15(this, 220));
        }
        MusicPanel value = null;
        if (this.s) {
            long j = this.h;
            long j2 = this.g;
            long j3 = j - j2;
            long j4 = u;
            if (j3 > j4) {
                lValueOf = Long.valueOf(j2);
                lValueOf2 = Long.valueOf(lValueOf.longValue() + j4);
                this.h = lValueOf2.longValue();
            } else {
                lValueOf = Long.valueOf(j2);
                lValueOf2 = Long.valueOf(this.h);
            }
        } else {
            lValueOf = null;
            lValueOf2 = null;
        }
        final FragmentSelectView fragmentSelectView2 = this.f6185m;
        if (fragmentSelectView2 != null) {
            final C656730Pie c656730Pie = new C656730Pie(this.e, this.f, lValueOf, lValueOf2, this.d, this.j);
            final long j5 = this.g;
            final long j6 = this.h;
            final boolean z = this.s;
            ViewGroup viewGroup = fragmentSelectView2.e;
            if (viewGroup != null) {
                TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: com.bytedance.android.live.soloktv.view.FragmentSelectView$prepareShow$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        final C656890Piu renderView;
                        InterfaceC653610Pdc lyricService = fragmentSelectView2.getLyricService();
                        if (lyricService != null) {
                            renderView = lyricService.getRenderView();
                        } else {
                            renderView = null;
                        }
                        InterfaceC653610Pdc lyricService2 = fragmentSelectView2.getLyricService();
                        if (lyricService2 != null) {
                            final FragmentSelectView fragmentSelectView3 = fragmentSelectView2;
                            final long j7 = j5;
                            final long j8 = j6;
                            final boolean z2 = z;
                            lyricService2.LIZIZ(new Function2<Integer, Integer, Unit>() { // from class: com.bytedance.android.live.soloktv.view.FragmentSelectView$prepareShow$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
                                    int iLJFF;
                                    int iLJIIL;
                                    int iLJJI;
                                    View view3;
                                    num.intValue();
                                    num2.intValue();
                                    FragmentSelectView fragmentSelectView4 = fragmentSelectView3;
                                    fragmentSelectView4.h = j7;
                                    fragmentSelectView4.i = j8;
                                    fragmentSelectView4.r = z2;
                                    InterfaceC653610Pdc lyricService3 = fragmentSelectView4.getLyricService();
                                    int iLJIIL2 = 0;
                                    if (lyricService3 != null) {
                                        iLJFF = lyricService3.LJFF();
                                    } else {
                                        iLJFF = 0;
                                    }
                                    FragmentSelectView fragmentSelectView5 = fragmentSelectView3;
                                    float f = iLJFF * fragmentSelectView5.l;
                                    ViewGroup viewGroup2 = fragmentSelectView5.e;
                                    if (viewGroup2 != null) {
                                        ViewGroup.LayoutParams layoutParams = viewGroup2.getLayoutParams();
                                        if (layoutParams != null) {
                                            layoutParams.height = (int) f;
                                        } else {
                                            layoutParams = null;
                                        }
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams);
                                    }
                                    FragmentSelectView fragmentSelectView6 = fragmentSelectView3;
                                    InterfaceC653610Pdc lyricService4 = fragmentSelectView6.getLyricService();
                                    if (lyricService4 != null) {
                                        iLJIIL = lyricService4.LJIIL(j7);
                                    } else {
                                        iLJIIL = 0;
                                    }
                                    fragmentSelectView6.j = iLJIIL;
                                    FragmentSelectView fragmentSelectView7 = fragmentSelectView3;
                                    InterfaceC653610Pdc lyricService5 = fragmentSelectView7.getLyricService();
                                    if (lyricService5 != null) {
                                        iLJIIL2 = lyricService5.LJIIL(j8);
                                    }
                                    fragmentSelectView7.k = iLJIIL2;
                                    final FragmentSelectView fragmentSelectView8 = fragmentSelectView3;
                                    if (fragmentSelectView8.j - 1 > 0 && (view3 = renderView) != null) {
                                        TimonTransmit.android_view_View_postDelayed(view3, new Runnable() { // from class: X.0PeL
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                FragmentSelectView fragmentSelectView9 = fragmentSelectView8;
                                                int i = fragmentSelectView9.f6198m.LIZ * (fragmentSelectView9.j - 1);
                                                NotInterceptMoveNestedScrollView notInterceptMoveNestedScrollView = fragmentSelectView9.g;
                                                if (notInterceptMoveNestedScrollView != null) {
                                                    notInterceptMoveNestedScrollView.scrollTo(0, i);
                                                }
                                            }
                                        }, 100L);
                                    }
                                    FragmentSelectView fragmentSelectView9 = fragmentSelectView3;
                                    RectF rectF = fragmentSelectView9.p;
                                    ViewGroup viewGroup3 = fragmentSelectView9.e;
                                    if (viewGroup3 != null) {
                                        iLJJI = viewGroup3.getWidth();
                                    } else {
                                        iLJJI = C1621630sBy.LJJI();
                                    }
                                    rectF.right = iLJJI;
                                    FragmentSelectView fragmentSelectView10 = fragmentSelectView3;
                                    RectF rectF2 = fragmentSelectView10.p;
                                    rectF2.left = 0.0f;
                                    float f2 = fragmentSelectView10.j;
                                    float f3 = fragmentSelectView10.l;
                                    rectF2.top = f2 * f3;
                                    rectF2.bottom = (fragmentSelectView10.k + 1) * f3;
                                    fragmentSelectView10.LIZ();
                                    Function0<Unit> segmentChangeCallback = fragmentSelectView3.getSegmentChangeCallback();
                                    if (segmentChangeCallback != null) {
                                        segmentChangeCallback.invoke();
                                    }
                                    return Unit.INSTANCE;
                                }
                            });
                        }
                        InterfaceC653610Pdc lyricService3 = fragmentSelectView2.getLyricService();
                        if (lyricService3 != null) {
                            lyricService3.LJIILL(c656730Pie);
                        }
                        InterfaceC653610Pdc lyricService4 = fragmentSelectView2.getLyricService();
                        if (lyricService4 != null) {
                            lyricService4.LJIILLIIL();
                        }
                        if (renderView != null) {
                            FragmentSelectView fragmentSelectView4 = fragmentSelectView2;
                            ViewGroup viewGroup2 = fragmentSelectView4.e;
                            if (viewGroup2 != null) {
                                viewGroup2.addView(renderView, new ViewGroup.LayoutParams(-1, -2));
                            }
                            NotInterceptMoveNestedScrollView notInterceptMoveNestedScrollView = fragmentSelectView4.g;
                            if (notInterceptMoveNestedScrollView != null) {
                                notInterceptMoveNestedScrollView.setScrollChildView(renderView);
                            }
                            renderView.setFocusable(false);
                        }
                    }
                });
            }
        }
        long j7 = this.g;
        long j8 = this.h;
        C653580PdZ.G.getClass();
        InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
        if (interfaceC1162704ZyAl1 != null) {
            value = interfaceC1162704ZyAl1.getValue();
        }
        HashMap map = new HashMap();
        if (value != null) {
            C652710PcA.LJJIFFI(value, map);
        }
        String str = C652510Pbq.LIZ().l;
        if (str == null) {
            str = "";
        }
        map.put("enter_from", str);
        map.put("clip_start_time", String.valueOf(j7));
        map.put("clip_duration", String.valueOf(j8 - j7));
        MiddlewareLiveLogger.inst().sendLog("livesdk_solo_ktv_clip_page_show", map, IRoom.class);
        if (this.c.length() > 0 && (textView = this.l) != null) {
            textView.setText(this.c);
        }
        String str2 = this.k;
        if (str2 != null) {
            this.p = new MediaPlayer();
            PluginProperty<Integer> pluginProperty = C0C07.LJL;
            Integer numLIZ2 = pluginProperty.LIZ();
            if (numLIZ2 != null && numLIZ2.intValue() == -1) {
                numLIZ = Integer.valueOf(C668970Q5s.LJJIJL().getMusicVolume());
            } else {
                numLIZ = pluginProperty.LIZ();
            }
            float fIntValue = numLIZ.intValue() / 100.0f;
            MediaPlayer mediaPlayer = this.p;
            if (mediaPlayer != null) {
                mediaPlayer.setVolume(fIntValue, fIntValue);
            }
            MediaPlayer mediaPlayer2 = this.p;
            if (mediaPlayer2 != null) {
                mediaPlayer2.setAudioStreamType(3);
            }
            MediaPlayer mediaPlayer3 = this.p;
            if (mediaPlayer3 != null) {
                mediaPlayer3.setDataSource(str2);
            }
            MediaPlayer mediaPlayer4 = this.p;
            if (mediaPlayer4 != null) {
                mediaPlayer4.setOnPreparedListener(this);
            }
            MediaPlayer mediaPlayer5 = this.p;
            if (mediaPlayer5 != null) {
                mediaPlayer5.prepareAsync();
            }
            this.f6186t.postDelayed(new RunnableC656110Phe(this), 100L);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d12bb, viewGroup, false);
    }
}
