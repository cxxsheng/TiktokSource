package X;

import Y.AConsumerS102S0100000_15;
import Y.AObserverS245S0100000_15;
import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.UserAttr;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.model.MusicOperateType;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PSZ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PSZ extends AbstractC649290PSa {
    public static final /* synthetic */ int s = 0;
    public final long q;
    public Disposable r;

    private final C648360POl getOrderedSongContext() {
        int i = C648360POl.g;
        return C269790Ab0.LIZ();
    }

    @Override // X.AbstractC649290PSa, androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    private final MusicPanel getFirstOrderedSong() {
        C648360POl orderedSongContext = getOrderedSongContext();
        if (orderedSongContext != null) {
            return orderedSongContext.cl1();
        }
        return null;
    }

    @Override // X.AbstractC649290PSa
    public final void LIZLLL() {
        TextView businessSwitch = getBusinessSwitch();
        if (businessSwitch != null) {
            businessSwitch.setVisibility(8);
        }
        LJIIIIZZ();
    }

    public final long getCurMusicProgress() {
        C645140PCb c645140PCbLJIIJJI;
        C648350POk.f.getClass();
        C0PCZ c0pczLIZIZ = C648300POf.LIZIZ();
        if (c0pczLIZIZ != null && (c645140PCbLJIIJJI = c0pczLIZIZ.LJIIJJI()) != null) {
            return c645140PCbLJIIJJI.LIZIZ;
        }
        return 0L;
    }

    public final long getCurMusicTotalTime() {
        KtvMusic music;
        KtvMusic.Companion companion = KtvMusic.I;
        MusicPanel firstOrderedSong = getFirstOrderedSong();
        if (firstOrderedSong != null) {
            music = firstOrderedSong.getMusic();
        } else {
            music = null;
        }
        return companion.getCurrentMusicDuration(music) * 1000;
    }

    @Override // X.AbstractC649290PSa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.r;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
    }

    public final void LJIIIIZZ() {
        KtvMusic music;
        MusicPanel firstOrderedSong;
        KtvMusic music2;
        String strLJIJ;
        String strLJIJ2;
        KtvMusic music3;
        HSImageView musicCoverIv = getMusicCoverIv();
        String strLJIJJ = null;
        if (musicCoverIv != null && (firstOrderedSong = getFirstOrderedSong()) != null && (music2 = firstOrderedSong.getMusic()) != null && (strLJIJ = music2.LJIJ()) != null && strLJIJ.length() != 0) {
            MusicPanel firstOrderedSong2 = getFirstOrderedSong();
            if (firstOrderedSong2 != null && (music3 = firstOrderedSong2.getMusic()) != null) {
                strLJIJ2 = music3.LJIJ();
            } else {
                strLJIJ2 = null;
            }
            ImageUtil.loadImageWithRadius(musicCoverIv, IImageModel.CC.genBy(strLJIJ2), 0, 4);
        }
        LJIIIZ(getCurMusicProgress(), getCurMusicTotalTime());
        TextView musicNameTv = getMusicNameTv();
        if (musicNameTv != null) {
            MusicPanel firstOrderedSong3 = getFirstOrderedSong();
            if (firstOrderedSong3 != null && (music = firstOrderedSong3.getMusic()) != null) {
                strLJIJJ = music.LJIJJ();
            }
            musicNameTv.setText(strLJIJJ);
        }
    }

    @Override // X.AbstractC649290PSa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C648350POk.f.getClass();
        C0PCZ c0pczLIZIZ = C648300POf.LIZIZ();
        Disposable disposable = this.r;
        if (disposable == null || disposable.isDisposed()) {
            this.r = Observable.interval(0L, this.q, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(c0pczLIZIZ, this, 96), 235), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(209), 235));
        }
    }

    @Override // X.AbstractC649290PSa
    public final void LIZIZ() {
        MusicPanel firstOrderedSong;
        KtvMusic music;
        MusicPanel firstOrderedSong2;
        KtvMusic music2;
        LinearLayout musicOperateContainer = getMusicOperateContainer();
        if (musicOperateContainer != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(musicOperateContainer);
            if (C270760AcZ.LJIIIIZZ() || KtvUtilsKt.LJIIIZ() || ((firstOrderedSong2 = getFirstOrderedSong()) != null && (music2 = firstOrderedSong2.getMusic()) != null && KtvUtilsKt.LJJI(music2))) {
                MusicOperateType musicOperateType = MusicOperateType.ADJUST;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C0PSA c0psaLIZ = C649200PRr.LIZ(musicOperateType, context);
                getOuterInjectCallback().LIZ();
                c0psaLIZ.a = "request_song";
                LIZ(c0psaLIZ, musicOperateType);
                MusicOperateType musicOperateType2 = MusicOperateType.PAUSE_RESTART;
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                C0PSA c0psaLIZ2 = C649200PRr.LIZ(musicOperateType2, context2);
                getOuterInjectCallback().LIZ();
                c0psaLIZ2.a = "request_song";
                LIZ(c0psaLIZ2, musicOperateType2);
            } else {
                C648350POk.f.getClass();
                C0PCZ c0pczLIZIZ = C648300POf.LIZIZ();
                if (c0pczLIZIZ != null && c0pczLIZIZ.LJI()) {
                    MusicOperateType musicOperateType3 = MusicOperateType.ADJUST;
                    Context context3 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    C0PSA c0psaLIZ3 = C649200PRr.LIZ(musicOperateType3, context3);
                    getOuterInjectCallback().LIZ();
                    c0psaLIZ3.a = "request_song";
                    LIZ(c0psaLIZ3, musicOperateType3);
                }
            }
            if (C270760AcZ.LJIIIIZZ() || ((firstOrderedSong = getFirstOrderedSong()) != null && (music = firstOrderedSong.getMusic()) != null && KtvUtilsKt.LJJI(music))) {
                MusicOperateType musicOperateType4 = MusicOperateType.SILENCE;
                Context context4 = getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                C0PSA c0psaLIZ4 = C649200PRr.LIZ(musicOperateType4, context4);
                getOuterInjectCallback().LIZ();
                c0psaLIZ4.a = "request_song";
                LIZ(c0psaLIZ4, musicOperateType4);
            }
        }
    }

    public final void LJII(C645140PCb c645140PCb) {
        if (c645140PCb != null && c645140PCb.LIZ != 0 && getFirstOrderedSong() != null) {
            LJIIIIZZ();
            LJFF(0);
        } else {
            LJFF(8);
        }
    }

    @Override // X.AbstractC649290PSa, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv5.di.com.topcontrolbar.v.VideoChorusTopBarControlContainer", "com_bytedance_android_livesdk_ktvimpl_ktvcomponent_dialog_common_topcontrolbar_view_VideoChorusTopBarControlContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00db A[PHI: r4
      0x00db: PHI (r4v2 java.lang.String) = (r4v0 java.lang.String), (r4v3 java.lang.String) binds: [B:57:0x00d9, B:55:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.AbstractC649290PSa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(boolean r10) {
        /*
            r9 = this;
            android.widget.FrameLayout r0 = r9.getUserInfoContainer()
            if (r0 == 0) goto L9
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r0)
        L9:
            r2 = 0
            r5 = 0
            if (r10 == 0) goto L94
            X.03zq r0 = r9.getKtvCommonSingleAvatarView()
            r0.setVisibility(r5)
            android.widget.FrameLayout r1 = r9.getUserInfoContainer()
            if (r1 == 0) goto L21
            X.03zq r0 = r9.getKtvCommonSingleAvatarView()
            r1.addView(r0)
        L21:
            kotlin.Pair r1 = new kotlin.Pair
            com.bytedance.android.livesdk.message.model.MusicPanel r0 = r9.getFirstOrderedSong()
            if (r0 == 0) goto L3d
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r0.getMusic()
            if (r0 == 0) goto L3d
            com.bytedance.android.livesdk.message.model.OrderInfo r0 = r0.LJJ()
            if (r0 == 0) goto L3d
            com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo r0 = r0.topUser
            if (r0 == 0) goto L3d
            com.bytedance.android.live.api.IImageModel r2 = r0.getAvatarThumbFlex()
        L3d:
            boolean r0 = r2 instanceof com.bytedance.android.live.api.IImageModel
            if (r0 == 0) goto L43
            if (r2 != 0) goto L47
        L43:
            com.bytedance.android.live.api.IImageModel r2 = com.bytedance.android.live.api.IImageModel.CC.instantiate()
        L47:
            com.bytedance.android.livesdk.message.model.MusicPanel r0 = r9.getFirstOrderedSong()
            if (r0 == 0) goto L63
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r0.getMusic()
            if (r0 == 0) goto L63
            com.bytedance.android.livesdk.message.model.OrderInfo r0 = r0.LJJ()
            if (r0 == 0) goto L63
            com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo r0 = r0.topUser
            if (r0 == 0) goto L63
            java.lang.String r0 = r0.getNickNameFlex()
            if (r0 != 0) goto L65
        L63:
            java.lang.String r0 = ""
        L65:
            r1.<init>(r2, r0)
            X.03zq r3 = r9.getKtvCommonSingleAvatarView()
            java.lang.Object r2 = r1.getFirst()
            com.bytedance.android.live.api.IImageModel r2 = (com.bytedance.android.live.api.IImageModel) r2
            java.lang.Object r1 = r1.getSecond()
            java.lang.String r1 = (java.lang.String) r1
            r3.getClass()
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "userName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            com.bytedance.android.live.core.widget.HSImageView r0 = r3.a
            if (r0 == 0) goto L8c
            com.bytedance.android.live.core.utils.ImageUtil.LJIIL(r0, r2)
        L8c:
            android.widget.TextView r0 = r3.b
            if (r0 == 0) goto L93
            r0.setText(r1)
        L93:
            return
        L94:
            com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.view.KtvCommonStackAvatarView r0 = r9.getKtvCommonStackAvatarView()
            r0.setVisibility(r5)
            android.widget.FrameLayout r1 = r9.getUserInfoContainer()
            if (r1 == 0) goto La8
            com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.view.KtvCommonStackAvatarView r0 = r9.getKtvCommonStackAvatarView()
            r1.addView(r0)
        La8:
            X.0POf r0 = X.C648350POk.f
            r0.getClass()
            X.0PCZ r0 = X.C648300POf.LIZIZ()
            if (r0 == 0) goto Lb7
            X.0POq r2 = r0.LJIILL()
        Lb7:
            com.bytedance.android.live.api.IImageModel r1 = com.bytedance.android.live.api.IImageModel.CC.instantiate()
            if (r2 == 0) goto Lc1
            java.util.List<com.bytedance.android.live.api.IImageModel> r0 = r2.LIZJ
            if (r0 != 0) goto Lc6
        Lc1:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        Lc6:
            java.util.List r8 = kotlin.collections.CollectionsKt.toMutableList(r0)
            r8.add(r1)
            com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.view.KtvCommonStackAvatarView r3 = r9.getKtvCommonStackAvatarView()
            if (r2 == 0) goto Ld7
            java.lang.String r4 = r2.LIZ
            if (r4 != 0) goto Ldb
        Ld7:
            java.lang.String r4 = "0"
            if (r2 == 0) goto Ldd
        Ldb:
            int r5 = r2.LIZIZ
        Ldd:
            int r6 = r8.size()
            java.lang.String r7 = "scene_video_chorus_top_control"
            r3.LJIJJLI(r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0PSZ.LJ(boolean):void");
    }

    public final void LJIIIZ(long j, long j2) {
        long j3 = j2 - j;
        if (j3 <= 0) {
            j3 = 0;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("mm:ss", Locale.US);
        TextView musicTimeTv = getMusicTimeTv();
        if (musicTimeTv != null) {
            musicTimeTv.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119e1b, simpleDateFormat.format(Long.valueOf(j3))));
        }
    }

    public C0PSZ(C649330PSe c649330PSe, Context context) {
        C645140PCb c645140PCbLJIIJJI;
        C648410POq c648410POqLJIILL;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        Observable<? extends UserAttr> observableObserveCurrentUserAttr;
        Disposable disposableSubscribe;
        Disposable disposableLl1;
        super(c649330PSe, context);
        this.q = 1000L;
        boolean z = false;
        LJFF(0);
        C648350POk.f.getClass();
        C0PCZ c0pczLIZIZ = C648300POf.LIZIZ();
        if (c0pczLIZIZ != null) {
            c645140PCbLJIIJJI = c0pczLIZIZ.LJIIJJI();
        } else {
            c645140PCbLJIIJJI = null;
        }
        LJII(c645140PCbLJIIJJI);
        C648360POl orderedSongContext = getOrderedSongContext();
        if (orderedSongContext != null && (disposableLl1 = orderedSongContext.ll1(null, false, new AConsumerS102S0100000_15(this, 234))) != null) {
            RxUtilKt.LIZIZ(disposableLl1, getCompositeDisposable());
        }
        C0PCZ c0pczLIZIZ2 = C648300POf.LIZIZ();
        if (c0pczLIZIZ2 != null) {
            c0pczLIZIZ2.LJIIIIZZ(this, new AObserverS245S0100000_15(this, 12));
        }
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (observableObserveCurrentUserAttr = iMiddlewareUserCenterUser.observeCurrentUserAttr()) != null && (disposableSubscribe = observableObserveCurrentUserAttr.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 534), 235))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, getCompositeDisposable());
        }
        C0PCZ c0pczLIZIZ3 = C648300POf.LIZIZ();
        if (c0pczLIZIZ3 != null && (c648410POqLJIILL = c0pczLIZIZ3.LJIILL()) != null && c648410POqLJIILL.LIZIZ == 1) {
            z = true;
        }
        LJ(z);
        C0PCZ c0pczLIZIZ4 = C648300POf.LIZIZ();
        if (c0pczLIZIZ4 != null) {
            c0pczLIZIZ4.LJIIZILJ(this, new AObserverS245S0100000_15(this, 13));
        }
    }
}
