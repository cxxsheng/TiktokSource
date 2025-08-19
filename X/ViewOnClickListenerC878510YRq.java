package X;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0YRq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class ViewOnClickListenerC878510YRq implements Observer<Pair<? extends Integer, ? extends Long>>, View.OnClickListener {
    public final ImageView a;
    public final FragmentActivity b;
    public final C0YR9 c;
    public final InterfaceC878500YRp d;
    public final MusicPlayHelper e;
    public final Animation f;
    public String g;
    public final Function0<Unit> h;
    public Music i;
    public boolean j;
    public final boolean k;
    public final int l;

    public final void LIZIZ() {
        long id;
        this.a.clearAnimation();
        MusicPlayHelper musicPlayHelper = this.e;
        Music music = this.i;
        long id2 = -1;
        if (music != null) {
            id = music.getId();
        } else {
            id = -1;
        }
        if (musicPlayHelper.ll1(id)) {
            this.a.setImageResource(R.drawable.__res_0x7f0855be);
            ImageView imageView = this.a;
            Lazy lazy = SearchTools.LIZ;
            imageView.setContentDescription(SearchTools.LJIILIIL(R.string.__res_0x7f117888));
            this.j = true;
            return;
        }
        MusicPlayHelper musicPlayHelper2 = this.e;
        Music music2 = this.i;
        if (music2 != null) {
            id2 = music2.getId();
        }
        if (musicPlayHelper2.kl1(id2)) {
            this.a.setImageResource(R.drawable.__res_0x7f0855db);
            this.a.startAnimation(this.f);
            ImageView imageView2 = this.a;
            Lazy lazy2 = SearchTools.LIZ;
            imageView2.setContentDescription(SearchTools.LJIILIIL(R.string.__res_0x7f117887));
            this.j = true;
            return;
        }
        this.a.setImageResource(R.drawable.__res_0x7f0855dc);
        ImageView imageView3 = this.a;
        Lazy lazy3 = SearchTools.LIZ;
        imageView3.setContentDescription(SearchTools.LJIILIIL(R.string.__res_0x7f117889));
        this.j = false;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        LIZIZ();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC878510YRq.class.getName());
            LIZ(this, view);
        }
    }

    public static void LIZ(ViewOnClickListenerC878510YRq viewOnClickListenerC878510YRq, View view) {
        Music music;
        int iLLLL;
        PlayMode playMode;
        viewOnClickListenerC878510YRq.getClass();
        String simpleName = null;
        if (view != null && ((Intrinsics.areEqual(view, (Object) null) || Intrinsics.areEqual(view, viewOnClickListenerC878510YRq.a)) && (music = viewOnClickListenerC878510YRq.i) != null)) {
            if (viewOnClickListenerC878510YRq.j) {
                viewOnClickListenerC878510YRq.e.ul1(false, false);
                InterfaceC878500YRp interfaceC878500YRp = viewOnClickListenerC878510YRq.d;
                if (interfaceC878500YRp != null) {
                    interfaceC878500YRp.K(1);
                }
            } else {
                C0YR9 c0yr9 = viewOnClickListenerC878510YRq.c;
                if (c0yr9 != null) {
                    Intrinsics.checkNotNull(music);
                    iLLLL = c0yr9.LLLL(music);
                } else {
                    iLLLL = 0;
                }
                MusicPlayHelper musicPlayHelper = viewOnClickListenerC878510YRq.e;
                FragmentActivity fragmentActivity = viewOnClickListenerC878510YRq.b;
                Music music2 = viewOnClickListenerC878510YRq.i;
                Intrinsics.checkNotNull(music2);
                boolean z = viewOnClickListenerC878510YRq.k;
                int i = viewOnClickListenerC878510YRq.l;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                playMode = PlayMode.SINGLE_LOOP;
                            } else {
                                playMode = PlayMode.SHUFFLE;
                            }
                        } else {
                            playMode = PlayMode.LIST_LOOP;
                        }
                    } else {
                        playMode = PlayMode.SEQUENCE;
                    }
                } else {
                    playMode = PlayMode.SINGLE_LOOP;
                }
                MusicPlayHelper.ol1(musicPlayHelper, fragmentActivity, music2, z, playMode, new C1216400heN(iLLLL, viewOnClickListenerC878510YRq.g, false, (String) null, (String) null, (String) null, (String) null, (String) null, (JSONObject) null, 1016), false, 96);
                InterfaceC878500YRp interfaceC878500YRp2 = viewOnClickListenerC878510YRq.d;
                if (interfaceC878500YRp2 != null) {
                    interfaceC878500YRp2.K(0);
                }
            }
            Animation animation = viewOnClickListenerC878510YRq.f;
            if (animation != null) {
                animation.setInterpolator(new LinearInterpolator());
            }
            Function0<Unit> function0 = viewOnClickListenerC878510YRq.h;
            if (function0 != null) {
                function0.invoke();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC878510YRq.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ba.MusicViewHolderHelper", "com_ss_android_ugc_aweme_discover_base_MusicViewHolderHelper_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC878510YRq(ImageView playStatus, FragmentActivity activity, Function0<Unit> performClick) {
        this(playStatus, activity, (C0YR9) null, (InterfaceC878500YRp) null);
        Intrinsics.checkNotNullParameter(playStatus, "playStatus");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(performClick, "performClick");
        this.h = performClick;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC878510YRq(ImageView playStatus, FragmentActivity activity, C0YR9 c0yr9, Function0<Unit> performClick) {
        this(playStatus, activity, c0yr9, (InterfaceC878500YRp) null);
        Intrinsics.checkNotNullParameter(playStatus, "playStatus");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(performClick, "performClick");
        this.h = performClick;
    }

    public ViewOnClickListenerC878510YRq(ImageView playStatus, FragmentActivity activity, C0YR9 c0yr9, InterfaceC878500YRp interfaceC878500YRp) {
        boolean z;
        Intrinsics.checkNotNullParameter(playStatus, "playStatus");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = playStatus;
        this.b = activity;
        this.c = c0yr9;
        this.d = interfaceC878500YRp;
        this.e = (MusicPlayHelper) ViewModelProviders.of(activity).get(MusicPlayHelper.class);
        this.f = AnimationUtils.loadAnimation(activity, R.anim.search_music_preview_loading);
        this.g = "";
        if (ABManager.getInstance().getIntValue(true, "music_play_background_ab", 31744, 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        this.k = z;
        this.l = 1;
        playStatus.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(playStatus, this);
    }
}
