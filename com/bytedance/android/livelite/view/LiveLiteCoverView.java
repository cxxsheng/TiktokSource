package com.bytedance.android.livelite.view;

import X.C043F;
import X.C0BSH;
import X.C0XNL;
import X.C1EWD;
import X.C21253617zf;
import X.C21253717zg;
import X.C280000ArT;
import X.C280340As1;
import X.C280450AsC;
import X.C280510AsI;
import X.C280680AsZ;
import X.C280820Asn;
import X.C280860Asr;
import X.InterfaceC1643206Ot;
import X.InterfaceC280540AsL;
import X.RunnableC280810Asm;
import Y.ACListenerS41S0100000_3;
import Y.AObjectS146S0100000_6;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livelite.LiveLiteFragment;
import com.bytedance.android.livelite.event.LiveLiteEvent;
import com.bytedance.android.livelite.utils.ALogger;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.cache.common.CacheKey;
import com.facebook.cache.common.SimpleCacheKey;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.request.Postprocessor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.lego.experiment.TaskScheduleExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public final class LiveLiteCoverView extends FrameLayout implements InterfaceC280540AsL {
    public static final /* synthetic */ int S = 0;
    public C21253717zg A;
    public List<? extends C21253617zf> B;
    public int C;
    public final C280510AsI D;
    public final List<LiveData<Boolean>> E;
    public final AObjectS146S0100000_6 F;
    public final RunnableC280810Asm G;
    public final AObjectS146S0100000_6 H;
    public final AObjectS146S0100000_6 I;

    /* renamed from: J, reason: collision with root package name */
    public final AObjectS146S0100000_6 f6221J;
    public final AObjectS146S0100000_6 K;
    public final AObjectS146S0100000_6 L;
    public final C280680AsZ M;
    public long N;

    /* renamed from: O, reason: collision with root package name */
    public final AObjectS146S0100000_6 f6222O;
    public final AObjectS146S0100000_6 P;
    public final C280820Asn Q;
    public boolean R;
    public final LifecycleOwner a;
    public final Pair<String, String> b;
    public final InterfaceC1643206Ot c;
    public final Bundle d;
    public final ViewGroup e;
    public final HSImageView f;
    public ViewStub g;
    public ViewStub h;
    public final ImageView i;
    public final String j;
    public final String k;
    public LivePlayerView l;

    /* renamed from: m, reason: collision with root package name */
    public ILivePlayerClient f6223m;
    public Room n;
    public int o;
    public int p;
    public boolean q;
    public View r;
    public TextView s;

    /* renamed from: t, reason: collision with root package name */
    public View f6224t;
    public HSImageView u;
    public TextView v;
    public final ViewGroup w;
    public final Lazy x;
    public long y;
    public final long z;

    public LiveLiteCoverView() {
        throw null;
    }

    public final Pair<String, String> getEnterParam() {
        return this.b;
    }

    public final Bundle getExtra() {
        return this.d;
    }

    public final LivePlayerView getMPlayerView$live_host_fuse_impl_release() {
        return this.l;
    }

    public final Bundle getMRoomArgs() {
        return this.d;
    }

    public final ILivePlayerClient getPlayerClient$live_host_fuse_impl_release() {
        return this.f6223m;
    }

    private final C043F getMDouyinLoadingView() {
        return (C043F) this.x.getValue();
    }

    public final Long getRoomId() {
        Room room = this.n;
        if (room != null) {
            return Long.valueOf(room.getRoomId());
        }
        return null;
    }

    public final boolean LJII() {
        LivePlayerView livePlayerView;
        ILivePlayerClient client;
        if (this.n == null || (livePlayerView = this.l) == null || (client = livePlayerView.getClient()) == null) {
            return false;
        }
        return client.isPlaying();
    }

    public final void LJI() {
        DoubleColorBallAnimationView doubleColorBallAnimationView;
        this.w.setVisibility(8);
        if (this.w.getChildCount() > 0 && (doubleColorBallAnimationView = getMDouyinLoadingView().a) != null) {
            doubleColorBallAnimationView.h = false;
            doubleColorBallAnimationView.g = false;
            doubleColorBallAnimationView.e = 0.0f;
        }
        TimonTransmit.android_view_View_removeCallbacks(this, this.G);
    }

    public final void LJIIJ() {
        Iterator it = ((ArrayList) this.E).iterator();
        while (it.hasNext()) {
            ((LiveData) it.next()).removeObserver(this.F);
        }
        ((ArrayList) this.E).clear();
    }

    public final void LJIIL() {
        if (getMDouyinLoadingView().getParent() == null) {
            this.w.addView(getMDouyinLoadingView());
        }
        this.w.setVisibility(0);
        DoubleColorBallAnimationView doubleColorBallAnimationView = getMDouyinLoadingView().a;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.LIZ();
        }
    }

    public final void LJIILIIL() {
        if (this.n == null) {
            return;
        }
        LJI();
        LJIIJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playerView released, room_id: ");
        sb.append(getRoomId());
        C1EWD.LIZJ(4, "LiveLiteCoverView_", StringBuilderCache.release(sb));
        LivePlayerView livePlayerView = this.l;
        if (livePlayerView != null) {
            livePlayerView.release();
        }
    }

    public final LiveLiteFragment getFragment() {
        Fragment fragment;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        List<Fragment> fragments;
        Object next;
        Activity activityLIZ = C280860Asr.LIZ(getContext());
        if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null && (fragments = supportFragmentManager.getFragments()) != null) {
            Iterator<T> it = fragments.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof LiveLiteFragment) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            fragment = (Fragment) next;
        } else {
            fragment = null;
        }
        if (!(fragment instanceof LiveLiteFragment)) {
            return null;
        }
        return (LiveLiteFragment) fragment;
    }

    private final int getStatusBarHeight() {
        Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra;
        Activity activityLIZ = C280860Asr.LIZ(getContext());
        if (activityLIZ == null) {
            C1EWD.LIZJ(4, "LiveLiteCoverView_", "computeStatusBarHeight activity is null");
            return 0;
        }
        Intent intent = activityLIZ.getIntent();
        if (intent != null && (bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(intent, "argument")) != null) {
            if (!bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getBoolean("enter_preview_smooth")) {
                C1EWD.LIZJ(4, "LiveLiteCoverView_", "computeStatusBarHeight skip for not enter smooth");
                return 0;
            }
            int i = bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getInt("live.intent.extra.DESIRED_TOP_SPACE_HEIGHT", -1);
            if (i <= 0 && (i = bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getInt("live.intent.extra.EXTRA_INTERACTION_LAYER_MARGIN_TOP", -1)) <= 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("computeStatusBarHeight statusBarHeight is ");
                sb.append(i);
                C1EWD.LIZJ(4, "LiveLiteCoverView_", StringBuilderCache.release(sb));
                return 0;
            }
            return i;
        }
        C1EWD.LIZJ(4, "LiveLiteCoverView_", "computeStatusBarHeight bundle is null");
        return 0;
    }

    public final void LJIIIIZZ() {
        ILivePlayerClient client;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> playComplete;
        ILivePlayerClient client2;
        IRoomEventHub eventHub2;
        MutableLiveData<Boolean> playResume;
        ILivePlayerClient client3;
        IRoomEventHub eventHub3;
        MutableLiveData<Boolean> firstFrame;
        ILivePlayerClient client4;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShow, roomId: ");
        sb.append(getRoomId());
        sb.append(' ');
        C1EWD.LIZJ(4, "LiveLiteCoverView_", StringBuilderCache.release(sb));
        LivePlayerView livePlayerView = this.l;
        if (livePlayerView != null) {
            livePlayerView.setVisibility(0);
        }
        LivePlayerView livePlayerView2 = this.l;
        if (livePlayerView2 != null && (client4 = livePlayerView2.getClient()) != null) {
            client4.unmute("LiveLiteCoverView.onShow");
        }
        if (!this.R) {
            this.R = true;
            Room room = this.n;
            if (room != null) {
                LivePlayerView livePlayerView3 = this.l;
                if (livePlayerView3 != null && (client3 = livePlayerView3.getClient()) != null && (eventHub3 = client3.getEventHub()) != null && (firstFrame = eventHub3.getFirstFrame()) != null) {
                    LifecycleOwner lifecycleOwner = this.a;
                    AObjectS146S0100000_6 aObjectS146S0100000_6 = this.L;
                    if (firstFrame instanceof NextLiveData) {
                        ((NextLiveData) firstFrame).observe(lifecycleOwner, aObjectS146S0100000_6, true);
                    } else {
                        firstFrame.observe(lifecycleOwner, aObjectS146S0100000_6);
                    }
                }
                C280680AsZ c280680AsZ = this.M;
                c280680AsZ.LIZ = 0L;
                c280680AsZ.LIZIZ = 0L;
                this.N = -1L;
                if (LJII()) {
                    this.f6222O.onChanged(Boolean.TRUE);
                }
                LivePlayerView livePlayerView4 = this.l;
                if (livePlayerView4 != null && (client2 = livePlayerView4.getClient()) != null && (eventHub2 = client2.getEventHub()) != null && (playResume = eventHub2.getPlayResume()) != null) {
                    playResume.observe(this.a, this.f6222O);
                }
                LivePlayerView livePlayerView5 = this.l;
                if (livePlayerView5 != null && (client = livePlayerView5.getClient()) != null && (eventHub = client.getEventHub()) != null && (playComplete = eventHub.getPlayComplete()) != null) {
                    playComplete.observe(this.a, this.P);
                }
                C280820Asn c280820Asn = this.Q;
                c280820Asn.LIZJ.postDelayed(c280820Asn.LIZLLL, c280820Asn.LIZ);
                LJ(room);
            }
        }
    }

    public final void LJIIIZ() {
        ILivePlayerClient client;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> playComplete;
        ILivePlayerClient client2;
        IRoomEventHub eventHub2;
        MutableLiveData<Boolean> playResume;
        C1EWD.LIZJ(4, "LiveLiteCoverView_", "enter release");
        Room room = this.n;
        if (room == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release, room_id: ");
        sb.append(getRoomId());
        C1EWD.LIZJ(4, "LiveLiteCoverView_", StringBuilderCache.release(sb));
        this.R = false;
        LJI();
        LJIIJ();
        Bundle bundle = this.d;
        LivePlayerView livePlayerView = this.l;
        if (livePlayerView != null && (client2 = livePlayerView.getClient()) != null && (eventHub2 = client2.getEventHub()) != null && (playResume = eventHub2.getPlayResume()) != null) {
            playResume.removeObserver(this.f6222O);
        }
        LivePlayerView livePlayerView2 = this.l;
        if (livePlayerView2 != null && (client = livePlayerView2.getClient()) != null && (eventHub = client.getEventHub()) != null && (playComplete = eventHub.getPlayComplete()) != null) {
            playComplete.removeObserver(this.P);
        }
        this.P.onChanged(Boolean.TRUE);
        long j = this.M.LIZ;
        if (j > 0) {
            LiveLiteEvent.LIZ.LIZLLL(this.b, room, bundle, j);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("live_duration: ");
            sb2.append(j);
            C1EWD.LIZJ(4, "LiveLiteCoverView_", StringBuilderCache.release(sb2));
            C280680AsZ c280680AsZ = this.M;
            c280680AsZ.LIZ = 0L;
            c280680AsZ.LIZIZ = 0L;
        }
        C280820Asn c280820Asn = this.Q;
        QmiHandler.removeCallbacks2(c280820Asn.LIZJ, c280820Asn.LIZLLL);
        Long roomId = getRoomId();
        this.D.getClass();
        this.n = null;
        if (this.q) {
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("playerView released, room_id: ");
        sb3.append(roomId);
        C1EWD.LIZJ(4, "LiveLiteCoverView_", StringBuilderCache.release(sb3));
        LivePlayerView livePlayerView3 = this.l;
        if (livePlayerView3 != null) {
            livePlayerView3.release();
        }
    }

    public final void LIZLLL() {
        HSImageView hSImageView;
        TextView textView;
        HSImageView hSImageView2;
        Room room = this.n;
        if (room == null) {
            return;
        }
        final boolean zIsMediaRoom = room.isMediaRoom();
        int i = 0;
        int i2 = 8;
        TextView textView2 = null;
        if (zIsMediaRoom) {
            ViewStub viewStub = this.h;
            if (viewStub != null) {
                viewStub.inflate();
                this.h = null;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qn0);
                this.r = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.qox);
                } else {
                    textView = null;
                }
                this.s = textView;
                View view = this.r;
                if (view != null) {
                    hSImageView2 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qm5);
                } else {
                    hSImageView2 = null;
                }
                this.u = hSImageView2;
                View view2 = this.r;
                if (view2 != null) {
                    textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.qm8);
                }
                this.v = textView2;
            }
            User owner = room.getOwner();
            View view3 = this.r;
            if (view3 != null) {
                if (owner != null) {
                    i2 = 0;
                }
                view3.setVisibility(i2);
            }
            if (owner != null) {
                String title = room.getTitle();
                String str = "";
                if (title == null) {
                    title = "";
                }
                String str2 = room.shortTitle;
                if (str2 != null) {
                    str = str2;
                }
                if (title.length() > 10 && str.length() > 0) {
                    title = str;
                }
                TextView textView3 = this.s;
                if (textView3 != null) {
                    if (title.length() == 0) {
                        title = owner.getNickName();
                        Intrinsics.checkNotNullExpressionValue(title, "<get-nickName>(...)");
                    }
                    textView3.setText(title);
                }
                ImageModel avatarThumbByRoomAuth = owner.getAvatarThumbByRoomAuth(room.mRoomAuthStatus);
                HSImageView hSImageView3 = this.u;
                Intrinsics.checkNotNull(hSImageView3);
                ImageLoader.LJFF(hSImageView3, avatarThumbByRoomAuth);
                TextView textView4 = this.v;
                if (textView4 != null) {
                    textView4.setText(owner.getRealNickNameByRoomAuth(room.mRoomAuthStatus));
                }
            }
        } else {
            ViewStub viewStub2 = this.g;
            if (viewStub2 != null) {
                viewStub2.inflate();
                this.g = null;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0sd_res_0x7f0aae5c);
                this.f6224t = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.kjk);
                } else {
                    hSImageView = null;
                }
                this.u = hSImageView;
                View view4 = this.f6224t;
                if (view4 != null) {
                    textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.user_name);
                }
                this.v = textView2;
            }
            User owner2 = room.getOwner();
            View view5 = this.f6224t;
            if (view5 != null) {
                if (owner2 == null) {
                    i = 8;
                }
                view5.setVisibility(i);
            }
            if (owner2 != null) {
                ImageModel avatarThumbByRoomAuth2 = owner2.getAvatarThumbByRoomAuth(room.mRoomAuthStatus);
                HSImageView hSImageView4 = this.u;
                Intrinsics.checkNotNull(hSImageView4);
                ImageLoader.LJFF(hSImageView4, avatarThumbByRoomAuth2);
                TextView textView5 = this.v;
                if (textView5 != null) {
                    textView5.setText(owner2.getRealNickNameByRoomAuth(room.mRoomAuthStatus));
                }
            }
        }
        final ImageModel cover = room.getCover();
        final ImageModel imageModel = room.background;
        HSImageView hSImageView5 = this.f;
        if (hSImageView5 != null) {
            TimonTransmit.android_view_View_post(hSImageView5, new Runnable() { // from class: X.0B1t
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    float f = this.a.getContext().getApplicationContext().getResources().getDisplayMetrics().widthPixels;
                    int i3 = this.a.getContext().getApplicationContext().getResources().getDisplayMetrics().heightPixels;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getScreenHeight = ");
                    sb.append(i3);
                    ALogger.LIZJ("SCREEN_RES", StringBuilderCache.release(sb));
                    final float f2 = f / i3;
                    if (zIsMediaRoom) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("res://");
                        sb2.append(this.a.getContext().getPackageName());
                        sb2.append('/');
                        sb2.append(R.drawable.__res_0x7f086e79);
                        LiveImageUtils.LJIILLIIL(this.a.f, StringBuilderCache.release(sb2), new Postprocessor(f2) { // from class: X.0wDS
                            public final float LIZ;

                            @Override // com.facebook.imagepipeline.request.Postprocessor
                            public final String getName() {
                                return "blurProcessor";
                            }

                            @Override // com.facebook.imagepipeline.request.Postprocessor
                            public final CacheKey getPostprocessorCacheKey() {
                                return new SimpleCacheKey("blur_bitmap_processor");
                            }

                            {
                                this.LIZ = f2;
                            }

                            @Override // com.facebook.imagepipeline.request.Postprocessor
                            public final CloseableReference<Bitmap> process(Bitmap bitmap, PlatformBitmapFactory platformBitmapFactory) {
                                float f3;
                                int i4;
                                int i5;
                                int i6;
                                int width = bitmap.getWidth();
                                int height = bitmap.getHeight();
                                if (width >= 100 && height >= 100) {
                                    if (width >= 200 && height >= 200) {
                                        f3 = 0.1f;
                                    } else {
                                        f3 = 0.3f;
                                    }
                                } else {
                                    f3 = 0.6f;
                                }
                                int iRound = Math.round(width * f3);
                                int iRound2 = Math.round(height * f3);
                                int i7 = 0;
                                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, iRound, iRound2, false);
                                if (this.LIZ != 0.0f) {
                                    float f4 = iRound;
                                    float f5 = iRound2;
                                    if (Math.abs((f4 / f5) - 5) > 0.2f) {
                                        float f6 = this.LIZ;
                                        int i8 = (int) (f4 / f6);
                                        if (i8 > iRound2) {
                                            i6 = (int) (f5 * f6);
                                            i8 = iRound2;
                                        } else {
                                            i6 = iRound;
                                        }
                                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, (iRound - i6) >> 1, (iRound2 - i8) >> 1, i6, i8);
                                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.recycle();
                                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                                        iRound = i6;
                                        iRound2 = i8;
                                    }
                                }
                                CloseableReference<Bitmap> closeableReferenceCreateBitmap = platformBitmapFactory.createBitmap(iRound, iRound2);
                                Bitmap bitmap2 = closeableReferenceCreateBitmap.get();
                                int width2 = bitmap2.getWidth();
                                int height2 = bitmap2.getHeight();
                                int i9 = width2 * height2;
                                int[] iArr = new int[i9];
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixels(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, iArr, 0, width2, 0, 0, width2, height2);
                                int i10 = width2 - 1;
                                int i11 = height2 - 1;
                                int[] iArr2 = new int[i9];
                                int[] iArr3 = new int[i9];
                                int[] iArr4 = new int[i9];
                                int[] iArr5 = new int[Math.max(width2, height2)];
                                int[] iArr6 = new int[9216];
                                do {
                                    iArr6[i7] = i7 / 36;
                                    i7++;
                                } while (i7 < 9216);
                                int[][] iArr7 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 11, 3);
                                int i12 = 0;
                                int i13 = 0;
                                for (int i14 = 0; i14 < height2; i14++) {
                                    int i15 = -5;
                                    int i16 = 0;
                                    int i17 = 0;
                                    int i18 = 0;
                                    int i19 = 0;
                                    int i20 = 0;
                                    int i21 = 0;
                                    int i22 = 0;
                                    int i23 = 0;
                                    int i24 = 0;
                                    while (true) {
                                        i5 = 5;
                                        if (i15 > 5) {
                                            break;
                                        }
                                        int i25 = iArr[i12 + Math.min(i10, Math.max(i15, 0))];
                                        int[] iArr8 = iArr7[i15 + 5];
                                        iArr8[0] = (i25 & TaskScheduleExperiment.MASK_NORMAL_THREAD_SIZE) >> 16;
                                        iArr8[1] = (i25 & 65280) >> 8;
                                        iArr8[2] = i25 & 255;
                                        int iAbs = 6 - Math.abs(i15);
                                        int i26 = iArr8[0];
                                        i16 += i26 * iAbs;
                                        int i27 = iArr8[1];
                                        i17 += i27 * iAbs;
                                        int i28 = iArr8[2];
                                        i18 += iAbs * i28;
                                        if (i15 > 0) {
                                            i22 += i26;
                                            i23 += i27;
                                            i24 += i28;
                                        } else {
                                            i19 += i26;
                                            i20 += i27;
                                            i21 += i28;
                                        }
                                        i15++;
                                    }
                                    for (int i29 = 0; i29 < width2; i29++) {
                                        iArr2[i12] = iArr6[i16];
                                        iArr3[i12] = iArr6[i17];
                                        iArr4[i12] = iArr6[i18];
                                        int i30 = i16 - i19;
                                        int i31 = i17 - i20;
                                        int i32 = i18 - i21;
                                        int[] iArr9 = iArr7[((i5 - 5) + 11) % 11];
                                        int i33 = i19 - iArr9[0];
                                        int i34 = i20 - iArr9[1];
                                        int i35 = i21 - iArr9[2];
                                        if (i14 == 0) {
                                            iArr5[i29] = Math.min(i29 + 5 + 1, i10);
                                        }
                                        int i36 = iArr[i13 + iArr5[i29]];
                                        int i37 = (i36 & TaskScheduleExperiment.MASK_NORMAL_THREAD_SIZE) >> 16;
                                        iArr9[0] = i37;
                                        int i38 = (i36 & 65280) >> 8;
                                        iArr9[1] = i38;
                                        int i39 = i36 & 255;
                                        iArr9[2] = i39;
                                        int i40 = i22 + i37;
                                        int i41 = i23 + i38;
                                        int i42 = i24 + i39;
                                        i16 = i30 + i40;
                                        i17 = i31 + i41;
                                        i18 = i32 + i42;
                                        i5 = (i5 + 1) % 11;
                                        int[] iArr10 = iArr7[i5 % 11];
                                        int i43 = iArr10[0];
                                        i19 = i33 + i43;
                                        int i44 = iArr10[1];
                                        i20 = i34 + i44;
                                        int i45 = iArr10[2];
                                        i21 = i35 + i45;
                                        i22 = i40 - i43;
                                        i23 = i41 - i44;
                                        i24 = i42 - i45;
                                        i12++;
                                    }
                                    i13 += width2;
                                }
                                for (int i46 = 0; i46 < width2; i46++) {
                                    int i47 = width2 * (-5);
                                    int i48 = -5;
                                    int i49 = 0;
                                    int i50 = 0;
                                    int i51 = 0;
                                    int i52 = 0;
                                    int i53 = 0;
                                    int i54 = 0;
                                    int i55 = 0;
                                    int i56 = 0;
                                    int i57 = 0;
                                    do {
                                        int iMax = Math.max(0, i47) + i46;
                                        int[] iArr11 = iArr7[i48 + 5];
                                        iArr11[0] = iArr2[iMax];
                                        iArr11[1] = iArr3[iMax];
                                        iArr11[2] = iArr4[iMax];
                                        int iAbs2 = 6 - Math.abs(i48);
                                        i49 += iArr2[iMax] * iAbs2;
                                        i50 += iArr3[iMax] * iAbs2;
                                        i51 += iArr4[iMax] * iAbs2;
                                        if (i48 > 0) {
                                            i55 += iArr11[0];
                                            i56 += iArr11[1];
                                            i57 += iArr11[2];
                                        } else {
                                            i52 += iArr11[0];
                                            i53 += iArr11[1];
                                            i54 += iArr11[2];
                                        }
                                        if (i48 < i11) {
                                            i47 += width2;
                                        }
                                        i48++;
                                        i4 = 5;
                                    } while (i48 <= 5);
                                    int i58 = i46;
                                    for (int i59 = 0; i59 < height2; i59++) {
                                        iArr[i58] = (iArr[i58] & ViewCompat.MEASURED_STATE_MASK) | (iArr6[i49] << 16) | (iArr6[i50] << 8) | iArr6[i51];
                                        int i60 = i49 - i52;
                                        int i61 = i50 - i53;
                                        int i62 = i51 - i54;
                                        int[] iArr12 = iArr7[((i4 - 5) + 11) % 11];
                                        int i63 = i52 - iArr12[0];
                                        int i64 = i53 - iArr12[1];
                                        int i65 = i54 - iArr12[2];
                                        if (i46 == 0) {
                                            iArr5[i59] = Math.min(i59 + 6, i11) * width2;
                                        }
                                        int i66 = iArr5[i59] + i46;
                                        int i67 = iArr2[i66];
                                        iArr12[0] = i67;
                                        int i68 = iArr3[i66];
                                        iArr12[1] = i68;
                                        int i69 = iArr4[i66];
                                        iArr12[2] = i69;
                                        int i70 = i55 + i67;
                                        int i71 = i56 + i68;
                                        int i72 = i57 + i69;
                                        i49 = i60 + i70;
                                        i50 = i61 + i71;
                                        i51 = i62 + i72;
                                        i4 = (i4 + 1) % 11;
                                        int[] iArr13 = iArr7[i4];
                                        int i73 = iArr13[0];
                                        i52 = i63 + i73;
                                        int i74 = iArr13[1];
                                        i53 = i64 + i74;
                                        int i75 = iArr13[2];
                                        i54 = i65 + i75;
                                        i55 = i70 - i73;
                                        i56 = i71 - i74;
                                        i57 = i72 - i75;
                                        i58 += width2;
                                    }
                                }
                                bitmap2.setPixels(iArr, 0, width2, 0, 0, width2, height2);
                                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.recycle();
                                return closeableReferenceCreateBitmap;
                            }
                        });
                        return;
                    }
                    if (imageModel != null) {
                        ImageModel imageModel2 = new ImageModel();
                        imageModel2.mUrls = imageModel.getUrls();
                        imageModel2.mUri = imageModel.getUri();
                        final float f3 = 0.0f;
                        ImageLoader.LJIIIZ(this.a.f, imageModel2, new Postprocessor(f3) { // from class: X.0wDS
                            public final float LIZ;

                            @Override // com.facebook.imagepipeline.request.Postprocessor
                            public final String getName() {
                                return "blurProcessor";
                            }

                            @Override // com.facebook.imagepipeline.request.Postprocessor
                            public final CacheKey getPostprocessorCacheKey() {
                                return new SimpleCacheKey("blur_bitmap_processor");
                            }

                            {
                                this.LIZ = f3;
                            }

                            @Override // com.facebook.imagepipeline.request.Postprocessor
                            public final CloseableReference<Bitmap> process(Bitmap bitmap, PlatformBitmapFactory platformBitmapFactory) {
                                float f32;
                                int i4;
                                int i5;
                                int i6;
                                int width = bitmap.getWidth();
                                int height = bitmap.getHeight();
                                if (width >= 100 && height >= 100) {
                                    if (width >= 200 && height >= 200) {
                                        f32 = 0.1f;
                                    } else {
                                        f32 = 0.3f;
                                    }
                                } else {
                                    f32 = 0.6f;
                                }
                                int iRound = Math.round(width * f32);
                                int iRound2 = Math.round(height * f32);
                                int i7 = 0;
                                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, iRound, iRound2, false);
                                if (this.LIZ != 0.0f) {
                                    float f4 = iRound;
                                    float f5 = iRound2;
                                    if (Math.abs((f4 / f5) - 5) > 0.2f) {
                                        float f6 = this.LIZ;
                                        int i8 = (int) (f4 / f6);
                                        if (i8 > iRound2) {
                                            i6 = (int) (f5 * f6);
                                            i8 = iRound2;
                                        } else {
                                            i6 = iRound;
                                        }
                                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, (iRound - i6) >> 1, (iRound2 - i8) >> 1, i6, i8);
                                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.recycle();
                                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                                        iRound = i6;
                                        iRound2 = i8;
                                    }
                                }
                                CloseableReference<Bitmap> closeableReferenceCreateBitmap = platformBitmapFactory.createBitmap(iRound, iRound2);
                                Bitmap bitmap2 = closeableReferenceCreateBitmap.get();
                                int width2 = bitmap2.getWidth();
                                int height2 = bitmap2.getHeight();
                                int i9 = width2 * height2;
                                int[] iArr = new int[i9];
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixels(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, iArr, 0, width2, 0, 0, width2, height2);
                                int i10 = width2 - 1;
                                int i11 = height2 - 1;
                                int[] iArr2 = new int[i9];
                                int[] iArr3 = new int[i9];
                                int[] iArr4 = new int[i9];
                                int[] iArr5 = new int[Math.max(width2, height2)];
                                int[] iArr6 = new int[9216];
                                do {
                                    iArr6[i7] = i7 / 36;
                                    i7++;
                                } while (i7 < 9216);
                                int[][] iArr7 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 11, 3);
                                int i12 = 0;
                                int i13 = 0;
                                for (int i14 = 0; i14 < height2; i14++) {
                                    int i15 = -5;
                                    int i16 = 0;
                                    int i17 = 0;
                                    int i18 = 0;
                                    int i19 = 0;
                                    int i20 = 0;
                                    int i21 = 0;
                                    int i22 = 0;
                                    int i23 = 0;
                                    int i24 = 0;
                                    while (true) {
                                        i5 = 5;
                                        if (i15 > 5) {
                                            break;
                                        }
                                        int i25 = iArr[i12 + Math.min(i10, Math.max(i15, 0))];
                                        int[] iArr8 = iArr7[i15 + 5];
                                        iArr8[0] = (i25 & TaskScheduleExperiment.MASK_NORMAL_THREAD_SIZE) >> 16;
                                        iArr8[1] = (i25 & 65280) >> 8;
                                        iArr8[2] = i25 & 255;
                                        int iAbs = 6 - Math.abs(i15);
                                        int i26 = iArr8[0];
                                        i16 += i26 * iAbs;
                                        int i27 = iArr8[1];
                                        i17 += i27 * iAbs;
                                        int i28 = iArr8[2];
                                        i18 += iAbs * i28;
                                        if (i15 > 0) {
                                            i22 += i26;
                                            i23 += i27;
                                            i24 += i28;
                                        } else {
                                            i19 += i26;
                                            i20 += i27;
                                            i21 += i28;
                                        }
                                        i15++;
                                    }
                                    for (int i29 = 0; i29 < width2; i29++) {
                                        iArr2[i12] = iArr6[i16];
                                        iArr3[i12] = iArr6[i17];
                                        iArr4[i12] = iArr6[i18];
                                        int i30 = i16 - i19;
                                        int i31 = i17 - i20;
                                        int i32 = i18 - i21;
                                        int[] iArr9 = iArr7[((i5 - 5) + 11) % 11];
                                        int i33 = i19 - iArr9[0];
                                        int i34 = i20 - iArr9[1];
                                        int i35 = i21 - iArr9[2];
                                        if (i14 == 0) {
                                            iArr5[i29] = Math.min(i29 + 5 + 1, i10);
                                        }
                                        int i36 = iArr[i13 + iArr5[i29]];
                                        int i37 = (i36 & TaskScheduleExperiment.MASK_NORMAL_THREAD_SIZE) >> 16;
                                        iArr9[0] = i37;
                                        int i38 = (i36 & 65280) >> 8;
                                        iArr9[1] = i38;
                                        int i39 = i36 & 255;
                                        iArr9[2] = i39;
                                        int i40 = i22 + i37;
                                        int i41 = i23 + i38;
                                        int i42 = i24 + i39;
                                        i16 = i30 + i40;
                                        i17 = i31 + i41;
                                        i18 = i32 + i42;
                                        i5 = (i5 + 1) % 11;
                                        int[] iArr10 = iArr7[i5 % 11];
                                        int i43 = iArr10[0];
                                        i19 = i33 + i43;
                                        int i44 = iArr10[1];
                                        i20 = i34 + i44;
                                        int i45 = iArr10[2];
                                        i21 = i35 + i45;
                                        i22 = i40 - i43;
                                        i23 = i41 - i44;
                                        i24 = i42 - i45;
                                        i12++;
                                    }
                                    i13 += width2;
                                }
                                for (int i46 = 0; i46 < width2; i46++) {
                                    int i47 = width2 * (-5);
                                    int i48 = -5;
                                    int i49 = 0;
                                    int i50 = 0;
                                    int i51 = 0;
                                    int i52 = 0;
                                    int i53 = 0;
                                    int i54 = 0;
                                    int i55 = 0;
                                    int i56 = 0;
                                    int i57 = 0;
                                    do {
                                        int iMax = Math.max(0, i47) + i46;
                                        int[] iArr11 = iArr7[i48 + 5];
                                        iArr11[0] = iArr2[iMax];
                                        iArr11[1] = iArr3[iMax];
                                        iArr11[2] = iArr4[iMax];
                                        int iAbs2 = 6 - Math.abs(i48);
                                        i49 += iArr2[iMax] * iAbs2;
                                        i50 += iArr3[iMax] * iAbs2;
                                        i51 += iArr4[iMax] * iAbs2;
                                        if (i48 > 0) {
                                            i55 += iArr11[0];
                                            i56 += iArr11[1];
                                            i57 += iArr11[2];
                                        } else {
                                            i52 += iArr11[0];
                                            i53 += iArr11[1];
                                            i54 += iArr11[2];
                                        }
                                        if (i48 < i11) {
                                            i47 += width2;
                                        }
                                        i48++;
                                        i4 = 5;
                                    } while (i48 <= 5);
                                    int i58 = i46;
                                    for (int i59 = 0; i59 < height2; i59++) {
                                        iArr[i58] = (iArr[i58] & ViewCompat.MEASURED_STATE_MASK) | (iArr6[i49] << 16) | (iArr6[i50] << 8) | iArr6[i51];
                                        int i60 = i49 - i52;
                                        int i61 = i50 - i53;
                                        int i62 = i51 - i54;
                                        int[] iArr12 = iArr7[((i4 - 5) + 11) % 11];
                                        int i63 = i52 - iArr12[0];
                                        int i64 = i53 - iArr12[1];
                                        int i65 = i54 - iArr12[2];
                                        if (i46 == 0) {
                                            iArr5[i59] = Math.min(i59 + 6, i11) * width2;
                                        }
                                        int i66 = iArr5[i59] + i46;
                                        int i67 = iArr2[i66];
                                        iArr12[0] = i67;
                                        int i68 = iArr3[i66];
                                        iArr12[1] = i68;
                                        int i69 = iArr4[i66];
                                        iArr12[2] = i69;
                                        int i70 = i55 + i67;
                                        int i71 = i56 + i68;
                                        int i72 = i57 + i69;
                                        i49 = i60 + i70;
                                        i50 = i61 + i71;
                                        i51 = i62 + i72;
                                        i4 = (i4 + 1) % 11;
                                        int[] iArr13 = iArr7[i4];
                                        int i73 = iArr13[0];
                                        i52 = i63 + i73;
                                        int i74 = iArr13[1];
                                        i53 = i64 + i74;
                                        int i75 = iArr13[2];
                                        i54 = i65 + i75;
                                        i55 = i70 - i73;
                                        i56 = i71 - i74;
                                        i57 = i72 - i75;
                                        i58 += width2;
                                    }
                                }
                                bitmap2.setPixels(iArr, 0, width2, 0, 0, width2, height2);
                                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.recycle();
                                return closeableReferenceCreateBitmap;
                            }
                        });
                        return;
                    }
                    ImageModel imageModel3 = cover;
                    if (imageModel3 != null) {
                        ImageLoader.LJIIIZ(this.a.f, imageModel3, new Postprocessor(f2) { // from class: X.0wDS
                            public final float LIZ;

                            @Override // com.facebook.imagepipeline.request.Postprocessor
                            public final String getName() {
                                return "blurProcessor";
                            }

                            @Override // com.facebook.imagepipeline.request.Postprocessor
                            public final CacheKey getPostprocessorCacheKey() {
                                return new SimpleCacheKey("blur_bitmap_processor");
                            }

                            {
                                this.LIZ = f2;
                            }

                            @Override // com.facebook.imagepipeline.request.Postprocessor
                            public final CloseableReference<Bitmap> process(Bitmap bitmap, PlatformBitmapFactory platformBitmapFactory) {
                                float f32;
                                int i4;
                                int i5;
                                int i6;
                                int width = bitmap.getWidth();
                                int height = bitmap.getHeight();
                                if (width >= 100 && height >= 100) {
                                    if (width >= 200 && height >= 200) {
                                        f32 = 0.1f;
                                    } else {
                                        f32 = 0.3f;
                                    }
                                } else {
                                    f32 = 0.6f;
                                }
                                int iRound = Math.round(width * f32);
                                int iRound2 = Math.round(height * f32);
                                int i7 = 0;
                                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, iRound, iRound2, false);
                                if (this.LIZ != 0.0f) {
                                    float f4 = iRound;
                                    float f5 = iRound2;
                                    if (Math.abs((f4 / f5) - 5) > 0.2f) {
                                        float f6 = this.LIZ;
                                        int i8 = (int) (f4 / f6);
                                        if (i8 > iRound2) {
                                            i6 = (int) (f5 * f6);
                                            i8 = iRound2;
                                        } else {
                                            i6 = iRound;
                                        }
                                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, (iRound - i6) >> 1, (iRound2 - i8) >> 1, i6, i8);
                                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.recycle();
                                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                                        iRound = i6;
                                        iRound2 = i8;
                                    }
                                }
                                CloseableReference<Bitmap> closeableReferenceCreateBitmap = platformBitmapFactory.createBitmap(iRound, iRound2);
                                Bitmap bitmap2 = closeableReferenceCreateBitmap.get();
                                int width2 = bitmap2.getWidth();
                                int height2 = bitmap2.getHeight();
                                int i9 = width2 * height2;
                                int[] iArr = new int[i9];
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixels(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, iArr, 0, width2, 0, 0, width2, height2);
                                int i10 = width2 - 1;
                                int i11 = height2 - 1;
                                int[] iArr2 = new int[i9];
                                int[] iArr3 = new int[i9];
                                int[] iArr4 = new int[i9];
                                int[] iArr5 = new int[Math.max(width2, height2)];
                                int[] iArr6 = new int[9216];
                                do {
                                    iArr6[i7] = i7 / 36;
                                    i7++;
                                } while (i7 < 9216);
                                int[][] iArr7 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 11, 3);
                                int i12 = 0;
                                int i13 = 0;
                                for (int i14 = 0; i14 < height2; i14++) {
                                    int i15 = -5;
                                    int i16 = 0;
                                    int i17 = 0;
                                    int i18 = 0;
                                    int i19 = 0;
                                    int i20 = 0;
                                    int i21 = 0;
                                    int i22 = 0;
                                    int i23 = 0;
                                    int i24 = 0;
                                    while (true) {
                                        i5 = 5;
                                        if (i15 > 5) {
                                            break;
                                        }
                                        int i25 = iArr[i12 + Math.min(i10, Math.max(i15, 0))];
                                        int[] iArr8 = iArr7[i15 + 5];
                                        iArr8[0] = (i25 & TaskScheduleExperiment.MASK_NORMAL_THREAD_SIZE) >> 16;
                                        iArr8[1] = (i25 & 65280) >> 8;
                                        iArr8[2] = i25 & 255;
                                        int iAbs = 6 - Math.abs(i15);
                                        int i26 = iArr8[0];
                                        i16 += i26 * iAbs;
                                        int i27 = iArr8[1];
                                        i17 += i27 * iAbs;
                                        int i28 = iArr8[2];
                                        i18 += iAbs * i28;
                                        if (i15 > 0) {
                                            i22 += i26;
                                            i23 += i27;
                                            i24 += i28;
                                        } else {
                                            i19 += i26;
                                            i20 += i27;
                                            i21 += i28;
                                        }
                                        i15++;
                                    }
                                    for (int i29 = 0; i29 < width2; i29++) {
                                        iArr2[i12] = iArr6[i16];
                                        iArr3[i12] = iArr6[i17];
                                        iArr4[i12] = iArr6[i18];
                                        int i30 = i16 - i19;
                                        int i31 = i17 - i20;
                                        int i32 = i18 - i21;
                                        int[] iArr9 = iArr7[((i5 - 5) + 11) % 11];
                                        int i33 = i19 - iArr9[0];
                                        int i34 = i20 - iArr9[1];
                                        int i35 = i21 - iArr9[2];
                                        if (i14 == 0) {
                                            iArr5[i29] = Math.min(i29 + 5 + 1, i10);
                                        }
                                        int i36 = iArr[i13 + iArr5[i29]];
                                        int i37 = (i36 & TaskScheduleExperiment.MASK_NORMAL_THREAD_SIZE) >> 16;
                                        iArr9[0] = i37;
                                        int i38 = (i36 & 65280) >> 8;
                                        iArr9[1] = i38;
                                        int i39 = i36 & 255;
                                        iArr9[2] = i39;
                                        int i40 = i22 + i37;
                                        int i41 = i23 + i38;
                                        int i42 = i24 + i39;
                                        i16 = i30 + i40;
                                        i17 = i31 + i41;
                                        i18 = i32 + i42;
                                        i5 = (i5 + 1) % 11;
                                        int[] iArr10 = iArr7[i5 % 11];
                                        int i43 = iArr10[0];
                                        i19 = i33 + i43;
                                        int i44 = iArr10[1];
                                        i20 = i34 + i44;
                                        int i45 = iArr10[2];
                                        i21 = i35 + i45;
                                        i22 = i40 - i43;
                                        i23 = i41 - i44;
                                        i24 = i42 - i45;
                                        i12++;
                                    }
                                    i13 += width2;
                                }
                                for (int i46 = 0; i46 < width2; i46++) {
                                    int i47 = width2 * (-5);
                                    int i48 = -5;
                                    int i49 = 0;
                                    int i50 = 0;
                                    int i51 = 0;
                                    int i52 = 0;
                                    int i53 = 0;
                                    int i54 = 0;
                                    int i55 = 0;
                                    int i56 = 0;
                                    int i57 = 0;
                                    do {
                                        int iMax = Math.max(0, i47) + i46;
                                        int[] iArr11 = iArr7[i48 + 5];
                                        iArr11[0] = iArr2[iMax];
                                        iArr11[1] = iArr3[iMax];
                                        iArr11[2] = iArr4[iMax];
                                        int iAbs2 = 6 - Math.abs(i48);
                                        i49 += iArr2[iMax] * iAbs2;
                                        i50 += iArr3[iMax] * iAbs2;
                                        i51 += iArr4[iMax] * iAbs2;
                                        if (i48 > 0) {
                                            i55 += iArr11[0];
                                            i56 += iArr11[1];
                                            i57 += iArr11[2];
                                        } else {
                                            i52 += iArr11[0];
                                            i53 += iArr11[1];
                                            i54 += iArr11[2];
                                        }
                                        if (i48 < i11) {
                                            i47 += width2;
                                        }
                                        i48++;
                                        i4 = 5;
                                    } while (i48 <= 5);
                                    int i58 = i46;
                                    for (int i59 = 0; i59 < height2; i59++) {
                                        iArr[i58] = (iArr[i58] & ViewCompat.MEASURED_STATE_MASK) | (iArr6[i49] << 16) | (iArr6[i50] << 8) | iArr6[i51];
                                        int i60 = i49 - i52;
                                        int i61 = i50 - i53;
                                        int i62 = i51 - i54;
                                        int[] iArr12 = iArr7[((i4 - 5) + 11) % 11];
                                        int i63 = i52 - iArr12[0];
                                        int i64 = i53 - iArr12[1];
                                        int i65 = i54 - iArr12[2];
                                        if (i46 == 0) {
                                            iArr5[i59] = Math.min(i59 + 6, i11) * width2;
                                        }
                                        int i66 = iArr5[i59] + i46;
                                        int i67 = iArr2[i66];
                                        iArr12[0] = i67;
                                        int i68 = iArr3[i66];
                                        iArr12[1] = i68;
                                        int i69 = iArr4[i66];
                                        iArr12[2] = i69;
                                        int i70 = i55 + i67;
                                        int i71 = i56 + i68;
                                        int i72 = i57 + i69;
                                        i49 = i60 + i70;
                                        i50 = i61 + i71;
                                        i51 = i62 + i72;
                                        i4 = (i4 + 1) % 11;
                                        int[] iArr13 = iArr7[i4];
                                        int i73 = iArr13[0];
                                        i52 = i63 + i73;
                                        int i74 = iArr13[1];
                                        i53 = i64 + i74;
                                        int i75 = iArr13[2];
                                        i54 = i65 + i75;
                                        i55 = i70 - i73;
                                        i56 = i71 - i74;
                                        i57 = i72 - i75;
                                        i58 += width2;
                                    }
                                }
                                bitmap2.setPixels(iArr, 0, width2, 0, 0, width2, height2);
                                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.recycle();
                                return closeableReferenceCreateBitmap;
                            }
                        });
                        return;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("res://");
                    sb3.append(this.a.getContext().getPackageName());
                    sb3.append('/');
                    sb3.append(R.drawable.__res_0x7f086e79);
                    LiveImageUtils.LJIILLIIL(this.a.f, StringBuilderCache.release(sb3), new Postprocessor(f2) { // from class: X.0wDS
                        public final float LIZ;

                        @Override // com.facebook.imagepipeline.request.Postprocessor
                        public final String getName() {
                            return "blurProcessor";
                        }

                        @Override // com.facebook.imagepipeline.request.Postprocessor
                        public final CacheKey getPostprocessorCacheKey() {
                            return new SimpleCacheKey("blur_bitmap_processor");
                        }

                        {
                            this.LIZ = f2;
                        }

                        @Override // com.facebook.imagepipeline.request.Postprocessor
                        public final CloseableReference<Bitmap> process(Bitmap bitmap, PlatformBitmapFactory platformBitmapFactory) {
                            float f32;
                            int i4;
                            int i5;
                            int i6;
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            if (width >= 100 && height >= 100) {
                                if (width >= 200 && height >= 200) {
                                    f32 = 0.1f;
                                } else {
                                    f32 = 0.3f;
                                }
                            } else {
                                f32 = 0.6f;
                            }
                            int iRound = Math.round(width * f32);
                            int iRound2 = Math.round(height * f32);
                            int i7 = 0;
                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, iRound, iRound2, false);
                            if (this.LIZ != 0.0f) {
                                float f4 = iRound;
                                float f5 = iRound2;
                                if (Math.abs((f4 / f5) - 5) > 0.2f) {
                                    float f6 = this.LIZ;
                                    int i8 = (int) (f4 / f6);
                                    if (i8 > iRound2) {
                                        i6 = (int) (f5 * f6);
                                        i8 = iRound2;
                                    } else {
                                        i6 = iRound;
                                    }
                                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, (iRound - i6) >> 1, (iRound2 - i8) >> 1, i6, i8);
                                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.recycle();
                                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                                    iRound = i6;
                                    iRound2 = i8;
                                }
                            }
                            CloseableReference<Bitmap> closeableReferenceCreateBitmap = platformBitmapFactory.createBitmap(iRound, iRound2);
                            Bitmap bitmap2 = closeableReferenceCreateBitmap.get();
                            int width2 = bitmap2.getWidth();
                            int height2 = bitmap2.getHeight();
                            int i9 = width2 * height2;
                            int[] iArr = new int[i9];
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixels(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, iArr, 0, width2, 0, 0, width2, height2);
                            int i10 = width2 - 1;
                            int i11 = height2 - 1;
                            int[] iArr2 = new int[i9];
                            int[] iArr3 = new int[i9];
                            int[] iArr4 = new int[i9];
                            int[] iArr5 = new int[Math.max(width2, height2)];
                            int[] iArr6 = new int[9216];
                            do {
                                iArr6[i7] = i7 / 36;
                                i7++;
                            } while (i7 < 9216);
                            int[][] iArr7 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 11, 3);
                            int i12 = 0;
                            int i13 = 0;
                            for (int i14 = 0; i14 < height2; i14++) {
                                int i15 = -5;
                                int i16 = 0;
                                int i17 = 0;
                                int i18 = 0;
                                int i19 = 0;
                                int i20 = 0;
                                int i21 = 0;
                                int i22 = 0;
                                int i23 = 0;
                                int i24 = 0;
                                while (true) {
                                    i5 = 5;
                                    if (i15 > 5) {
                                        break;
                                    }
                                    int i25 = iArr[i12 + Math.min(i10, Math.max(i15, 0))];
                                    int[] iArr8 = iArr7[i15 + 5];
                                    iArr8[0] = (i25 & TaskScheduleExperiment.MASK_NORMAL_THREAD_SIZE) >> 16;
                                    iArr8[1] = (i25 & 65280) >> 8;
                                    iArr8[2] = i25 & 255;
                                    int iAbs = 6 - Math.abs(i15);
                                    int i26 = iArr8[0];
                                    i16 += i26 * iAbs;
                                    int i27 = iArr8[1];
                                    i17 += i27 * iAbs;
                                    int i28 = iArr8[2];
                                    i18 += iAbs * i28;
                                    if (i15 > 0) {
                                        i22 += i26;
                                        i23 += i27;
                                        i24 += i28;
                                    } else {
                                        i19 += i26;
                                        i20 += i27;
                                        i21 += i28;
                                    }
                                    i15++;
                                }
                                for (int i29 = 0; i29 < width2; i29++) {
                                    iArr2[i12] = iArr6[i16];
                                    iArr3[i12] = iArr6[i17];
                                    iArr4[i12] = iArr6[i18];
                                    int i30 = i16 - i19;
                                    int i31 = i17 - i20;
                                    int i32 = i18 - i21;
                                    int[] iArr9 = iArr7[((i5 - 5) + 11) % 11];
                                    int i33 = i19 - iArr9[0];
                                    int i34 = i20 - iArr9[1];
                                    int i35 = i21 - iArr9[2];
                                    if (i14 == 0) {
                                        iArr5[i29] = Math.min(i29 + 5 + 1, i10);
                                    }
                                    int i36 = iArr[i13 + iArr5[i29]];
                                    int i37 = (i36 & TaskScheduleExperiment.MASK_NORMAL_THREAD_SIZE) >> 16;
                                    iArr9[0] = i37;
                                    int i38 = (i36 & 65280) >> 8;
                                    iArr9[1] = i38;
                                    int i39 = i36 & 255;
                                    iArr9[2] = i39;
                                    int i40 = i22 + i37;
                                    int i41 = i23 + i38;
                                    int i42 = i24 + i39;
                                    i16 = i30 + i40;
                                    i17 = i31 + i41;
                                    i18 = i32 + i42;
                                    i5 = (i5 + 1) % 11;
                                    int[] iArr10 = iArr7[i5 % 11];
                                    int i43 = iArr10[0];
                                    i19 = i33 + i43;
                                    int i44 = iArr10[1];
                                    i20 = i34 + i44;
                                    int i45 = iArr10[2];
                                    i21 = i35 + i45;
                                    i22 = i40 - i43;
                                    i23 = i41 - i44;
                                    i24 = i42 - i45;
                                    i12++;
                                }
                                i13 += width2;
                            }
                            for (int i46 = 0; i46 < width2; i46++) {
                                int i47 = width2 * (-5);
                                int i48 = -5;
                                int i49 = 0;
                                int i50 = 0;
                                int i51 = 0;
                                int i52 = 0;
                                int i53 = 0;
                                int i54 = 0;
                                int i55 = 0;
                                int i56 = 0;
                                int i57 = 0;
                                do {
                                    int iMax = Math.max(0, i47) + i46;
                                    int[] iArr11 = iArr7[i48 + 5];
                                    iArr11[0] = iArr2[iMax];
                                    iArr11[1] = iArr3[iMax];
                                    iArr11[2] = iArr4[iMax];
                                    int iAbs2 = 6 - Math.abs(i48);
                                    i49 += iArr2[iMax] * iAbs2;
                                    i50 += iArr3[iMax] * iAbs2;
                                    i51 += iArr4[iMax] * iAbs2;
                                    if (i48 > 0) {
                                        i55 += iArr11[0];
                                        i56 += iArr11[1];
                                        i57 += iArr11[2];
                                    } else {
                                        i52 += iArr11[0];
                                        i53 += iArr11[1];
                                        i54 += iArr11[2];
                                    }
                                    if (i48 < i11) {
                                        i47 += width2;
                                    }
                                    i48++;
                                    i4 = 5;
                                } while (i48 <= 5);
                                int i58 = i46;
                                for (int i59 = 0; i59 < height2; i59++) {
                                    iArr[i58] = (iArr[i58] & ViewCompat.MEASURED_STATE_MASK) | (iArr6[i49] << 16) | (iArr6[i50] << 8) | iArr6[i51];
                                    int i60 = i49 - i52;
                                    int i61 = i50 - i53;
                                    int i62 = i51 - i54;
                                    int[] iArr12 = iArr7[((i4 - 5) + 11) % 11];
                                    int i63 = i52 - iArr12[0];
                                    int i64 = i53 - iArr12[1];
                                    int i65 = i54 - iArr12[2];
                                    if (i46 == 0) {
                                        iArr5[i59] = Math.min(i59 + 6, i11) * width2;
                                    }
                                    int i66 = iArr5[i59] + i46;
                                    int i67 = iArr2[i66];
                                    iArr12[0] = i67;
                                    int i68 = iArr3[i66];
                                    iArr12[1] = i68;
                                    int i69 = iArr4[i66];
                                    iArr12[2] = i69;
                                    int i70 = i55 + i67;
                                    int i71 = i56 + i68;
                                    int i72 = i57 + i69;
                                    i49 = i60 + i70;
                                    i50 = i61 + i71;
                                    i51 = i62 + i72;
                                    i4 = (i4 + 1) % 11;
                                    int[] iArr13 = iArr7[i4];
                                    int i73 = iArr13[0];
                                    i52 = i63 + i73;
                                    int i74 = iArr13[1];
                                    i53 = i64 + i74;
                                    int i75 = iArr13[2];
                                    i54 = i65 + i75;
                                    i55 = i70 - i73;
                                    i56 = i71 - i74;
                                    i57 = i72 - i75;
                                    i58 += width2;
                                }
                            }
                            bitmap2.setPixels(iArr, 0, width2, 0, 0, width2, height2);
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.recycle();
                            return closeableReferenceCreateBitmap;
                        }
                    });
                }
            });
        }
    }

    public final void setMPlayerView$live_host_fuse_impl_release(LivePlayerView livePlayerView) {
        this.l = livePlayerView;
    }

    public final void setPlayerClient$live_host_fuse_impl_release(ILivePlayerClient iLivePlayerClient) {
        this.f6223m = iLivePlayerClient;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.liv12.v.liv687", "com_bytedance_android_livelite_view_LiveLiteCoverView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC280540AsL
    public final boolean LIZ(int i) {
        C280510AsI c280510AsI = this.D;
        c280510AsI.getClass();
        if (i == 0) {
            return false;
        }
        if (i == 6 || i == 9 || i == 10 || i == 17 || i == 13 || i == 12 || i == 15 || i == 11 || i == 16 || i == 18) {
            c280510AsI.LIZ = true;
        }
        if (i != 9 && i != 11 && i != 13 && i != 16 && i != 18 && i != 10 && i != 12 && i != 15 && i != 8 && i != 5 && i != 17 && i != 1 && i != 3 && i != 5) {
            return false;
        }
        return true;
    }

    public final void LJ(Room room) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkRoomStatus, roomId: ");
        sb.append(room.getRoomId());
        C1EWD.LIZJ(4, "LiveLiteCoverView_", StringBuilderCache.release(sb));
        LJIIJ();
        if (room.getStatus() == 4) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkRoomStatus, roomId: ");
            sb2.append(room.getRoomId());
            sb2.append(" finish");
            C1EWD.LIZJ(4, "LiveLiteCoverView_", StringBuilderCache.release(sb2));
            this.F.onChanged(Boolean.FALSE);
            return;
        }
        long roomId = room.getRoomId();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(C280450AsC.LIZ(roomId, "preview_status_check"), new AObjectS146S0100000_6(mediatorLiveData, 66));
        mediatorLiveData.observe(this.a, this.F);
        ((ArrayList) this.E).add(mediatorLiveData);
    }

    public final Bitmap LJFF(ILivePlayerClient iLivePlayerClient) {
        TextureView textureView;
        IRenderView renderView = iLivePlayerClient.getRenderView();
        if (renderView == null) {
            return null;
        }
        View selfView = renderView.getSelfView();
        if (!(selfView instanceof TextureView) || (textureView = (TextureView) selfView) == null) {
            return null;
        }
        int width = textureView.getWidth();
        int height = textureView.getHeight();
        if (width <= 0 || height <= 0 || !textureView.isAvailable()) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getContext().getResources().getDisplayMetrics(), width, height, Bitmap.Config.RGB_565);
        Intrinsics.checkNotNull(bitmapCreateBitmap);
        Bitmap bitmap = textureView.getBitmap(bitmapCreateBitmap);
        Intrinsics.checkNotNullExpressionValue(bitmap, "getBitmap(...)");
        return bitmap;
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0130 A[LOOP:2: B:79:0x012e->B:80:0x0130, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x016b A[EDGE_INSN: B:86:0x016b->B:78:0x0122 BREAK  A[LOOP:3: B:82:0x0149->B:103:?]] */
    @Override // X.InterfaceC280540AsL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C21253817zh r16) {
        /*
            Method dump skipped, instructions count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livelite.view.LiveLiteCoverView.LIZIZ(X.17zh):void");
    }

    public final void LJIIJJI(Bitmap bitmap, ILivePlayerClient iLivePlayerClient) {
        IRenderView renderView = iLivePlayerClient.getRenderView();
        if (renderView == null) {
            return;
        }
        int width = renderView.getWidth();
        int height = renderView.getHeight();
        ImageView imageView = this.i;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(width, height);
        if (width > height) {
            layoutParams.gravity = 48;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            layoutParams.topMargin = (int) ((context.getApplicationContext().getResources().getDisplayMetrics().density * 124.0f) + 0.5f);
        } else {
            layoutParams.gravity = 17;
            layoutParams.topMargin = 0;
        }
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            imageView.setImageBitmap(bitmap);
        }
    }

    public final void LIZJ(int i, int i2) {
        LivePlayerView livePlayerView;
        FrameLayout.LayoutParams layoutParams;
        if (i <= 0 || i2 <= 0 || (livePlayerView = this.l) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = livePlayerView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
        float fLIZIZ = C0BSH.LIZIZ(getContext()) / C0BSH.LIZ(getContext());
        if (i > i2) {
            int iLIZIZ = C0BSH.LIZIZ(getContext());
            marginLayoutParams.width = iLIZIZ;
            marginLayoutParams.height = (int) (iLIZIZ * (i2 / i));
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            marginLayoutParams.topMargin = ((int) ((context.getApplicationContext().getResources().getDisplayMetrics().density * 124.0f) + 0.5f)) + getStatusBarHeight();
            livePlayerView.getRenderView().setScaleType(0);
        } else if (fLIZIZ >= 0.6666667f) {
            int iLIZ = C0BSH.LIZ(getContext());
            marginLayoutParams.height = iLIZ;
            marginLayoutParams.width = (int) ((iLIZ * i) / i2);
            marginLayoutParams.topMargin = 0;
            livePlayerView.setScaleType(2);
        } else {
            marginLayoutParams.width = C0BSH.LIZIZ(getContext());
            marginLayoutParams.height = -1;
            marginLayoutParams.topMargin = 0;
            livePlayerView.setScaleType(2);
        }
        livePlayerView.getRenderView().setVideoSize(i, i2);
        View selfView = livePlayerView.getRenderView().getSelfView();
        if (selfView != null) {
            selfView.setTranslationX(0.0f);
        }
        ViewGroup.LayoutParams layoutParams3 = livePlayerView.getRenderView().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams3).gravity = 17;
        if ((marginLayoutParams instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) marginLayoutParams) != null) {
            layoutParams.gravity = 1;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(livePlayerView, marginLayoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILJJIL(com.bytedance.android.livesdkapi.depend.model.live.Room r9, java.lang.String r10, X.C903750ZQs r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livelite.view.LiveLiteCoverView.LJIILJJIL(com.bytedance.android.livesdkapi.depend.model.live.Room, java.lang.String, X.0ZQs, boolean):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v40, types: [X.0Asm] */
    public LiveLiteCoverView(LiveLiteFragment lifecycleOwner, FragmentActivity context, Pair enterParam, C280340As1 enterActionCallback, Bundle mRoomArgs) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterParam, "enterParam");
        Intrinsics.checkNotNullParameter(enterActionCallback, "enterActionCallback");
        Intrinsics.checkNotNullParameter(mRoomArgs, "mRoomArgs");
        this.a = lifecycleOwner;
        this.b = enterParam;
        this.c = enterActionCallback;
        this.d = mRoomArgs;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3f0b, this);
        this.i = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tk7);
        this.e = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tk6);
        this.f = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v_w_res_0x7f0a921a);
        this.g = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._31p_res_0x7f0ac2ba);
        this.h = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qn1);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cjj);
        this.j = C280000ArT.LIZ(enterParam);
        this.k = C280000ArT.LIZIZ(enterParam);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o71);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.w = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 177));
        this.z = PageSessionHandleDelay.DEFAULT;
        this.D = new C280510AsI();
        this.E = new ArrayList();
        this.F = new AObjectS146S0100000_6(this, 76);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS41S0100000_3(this, 96));
        }
        int statusBarHeight = getStatusBarHeight();
        if (statusBarHeight <= 0) {
            C1EWD.LIZJ(4, "LiveLiteCoverView_", "fitEnterSmoothUI statusBarHeight is " + statusBarHeight);
        } else {
            try {
                ViewStub viewStub = this.g;
                if (viewStub != null) {
                    layoutParams = viewStub.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams3.topMargin = statusBarHeight;
                }
                ViewStub viewStub2 = this.h;
                if (viewStub2 != null) {
                    layoutParams2 = viewStub2.getLayoutParams();
                } else {
                    layoutParams2 = null;
                }
                if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                    marginLayoutParams2.topMargin = statusBarHeight;
                }
                ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null ? viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams() : null;
                if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                    marginLayoutParams.topMargin = statusBarHeight;
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.liv12.v.liv687", "fitensmoui", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        this.G = new Runnable() { // from class: X.0Asm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIL();
            }
        };
        this.H = new AObjectS146S0100000_6(this, 78);
        this.I = new AObjectS146S0100000_6(this, 74);
        this.f6221J = new AObjectS146S0100000_6(this, 75);
        this.K = new AObjectS146S0100000_6(this, 77);
        this.L = new AObjectS146S0100000_6(this, 73);
        this.M = new C280680AsZ(0);
        this.N = SystemClock.elapsedRealtime();
        this.f6222O = new AObjectS146S0100000_6(this, 72);
        this.P = new AObjectS146S0100000_6(this, 71);
        this.Q = new C280820Asn(new ALambdaS837S0100000_6(this, 176));
    }
}
