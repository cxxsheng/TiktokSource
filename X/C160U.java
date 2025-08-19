package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.view.ILivePlayerView;
import com.bytedance.common.utility.UIUtils;
import com.facebook.cache.common.CacheKey;
import com.facebook.cache.common.SimpleCacheKey;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.request.Postprocessor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.160U, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C160U {
    public static C160T LIZ;

    @JvmStatic
    public static final void LIZ(Context context, ViewGroup outBox, View dragView, View closeBtn) {
        Room currentRoom;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(outBox, "outBox");
        Intrinsics.checkNotNullParameter(dragView, "dragView");
        Intrinsics.checkNotNullParameter(closeBtn, "closeBtn");
        ILive live = LiveOuterService.LLLLLLIL().getLive();
        Intrinsics.checkNotNull(live);
        final C160T c160t = new C160T(outBox, dragView, closeBtn, live);
        LIZ = c160t;
        c160t.LJFF = c160t.LIZLLL.getLivePlayerView(c160t.LIZ.getContext());
        ILiveRoomService iLiveRoomServiceRoomService = c160t.LIZLLL.roomService();
        if (iLiveRoomServiceRoomService != null) {
            currentRoom = iLiveRoomServiceRoomService.getCurrentRoom();
        } else {
            currentRoom = null;
        }
        c160t.LJIIIZ = currentRoom;
        c160t.LIZLLL.pauseLivePlayController();
        c160t.LIZIZ.setVisibility(0);
        ViewGroup.LayoutParams layoutParams = c160t.LIZ.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = 1;
            layoutParams.height = 1;
        }
        ILivePlayerView iLivePlayerView = c160t.LJFF;
        if (iLivePlayerView != null) {
            iLivePlayerView.attachParentView((ViewGroup) c160t.LJIIJ.getValue());
        }
        ILivePlayerView iLivePlayerView2 = c160t.LJFF;
        if (iLivePlayerView2 != null) {
            iLivePlayerView2.setPlayerCallback(new ILivePlayerView.PlayerCallback() { // from class: X.160S
                @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView.PlayerCallback
                public final void onBufferingEnd() {
                }

                @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView.PlayerCallback
                public final void onBufferingStart() {
                }

                @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView.PlayerCallback
                public final void onInteractSeiUpdate(Object obj) {
                }

                @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView.PlayerCallback
                public final void onMute(boolean z) {
                }

                @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView.PlayerCallback
                public final void onPlayComplete() {
                }

                @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView.PlayerCallback
                public final void onPlayDisplayed() {
                    C160T c160t2 = c160t;
                    View view = c160t2.LJ;
                    if (view != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) c160t2.LJIIJ.getValue(), view);
                    }
                }

                @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView.PlayerCallback
                public final void onRoomFinish() throws Throwable {
                    User owner;
                    C160T c160t2 = c160t;
                    ILivePlayerView iLivePlayerView3 = c160t2.LJFF;
                    if (iLivePlayerView3 != null) {
                        iLivePlayerView3.stop(false);
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c160t2.LIZ.getContext()), R.layout.__res_0x7f0d29d4, c160t2.LIZ, false);
                    Room room = c160t2.LJIIIZ;
                    if (room != null && (owner = room.getOwner()) != null) {
                        UrlModel urlModel = new UrlModel();
                        urlModel.setUri(owner.getAvatarMedium().getUri());
                        urlModel.setUrlList(owner.getAvatarMedium().mUrls);
                        FrescoHelper.LJIIJJI(urlModel, (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lkm));
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.o84)).setText(owner.getNickName());
                        FrescoHelper.LIZLLL((SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b1p), urlModel, -1, -1, new Postprocessor() { // from class: X.0wDZ
                            @Override // com.facebook.imagepipeline.request.Postprocessor
                            public final String getName() {
                                return "blurProcessor";
                            }

                            @Override // com.facebook.imagepipeline.request.Postprocessor
                            public final CacheKey getPostprocessorCacheKey() {
                                return new SimpleCacheKey("blur_bitmap_processor");
                            }

                            @Override // com.facebook.imagepipeline.request.Postprocessor
                            public final CloseableReference<Bitmap> process(Bitmap bitmap, PlatformBitmapFactory platformBitmapFactory) {
                                float f;
                                int i;
                                int width = bitmap.getWidth();
                                int height = bitmap.getHeight();
                                if (width >= 100 && height >= 100) {
                                    if (width >= 200 && height >= 200) {
                                        f = 0.1f;
                                    } else {
                                        f = 0.3f;
                                    }
                                } else {
                                    f = 0.6f;
                                }
                                int iRound = Math.round(width * f);
                                int iRound2 = Math.round(height * f);
                                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, iRound, iRound2, false);
                                float f2 = iRound;
                                float f3 = iRound2;
                                if (Math.abs((f2 / f3) - 5) > 0.2f) {
                                    int i2 = (int) (f2 / 3.0f);
                                    if (i2 > iRound2) {
                                        i = (int) (f3 * 3.0f);
                                        i2 = iRound2;
                                    } else {
                                        i = iRound;
                                    }
                                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, (iRound - i) >> 1, (iRound2 - i2) >> 1, i, i2);
                                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.recycle();
                                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                                    iRound = i;
                                    iRound2 = i2;
                                }
                                CloseableReference<Bitmap> closeableReferenceCreateBitmap = platformBitmapFactory.createBitmap(iRound, iRound2);
                                C2293841Ejj.LIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, closeableReferenceCreateBitmap.get(), 5);
                                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.recycle();
                                return closeableReferenceCreateBitmap;
                            }
                        });
                    }
                    c160t2.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                    ((ViewGroup) c160t2.LJIIJ.getValue()).addView(c160t2.LJ);
                }

                @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView.PlayerCallback
                public final void onError(String str) {
                    c160t.LIZ();
                }

                @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView.PlayerCallback
                public final void onVideoSizeChanged(int i, int i2) {
                    int iDip2Px = (int) UIUtils.dip2Px(c160t.LIZ.getContext(), 92.0f);
                    int iDip2Px2 = (int) UIUtils.dip2Px(c160t.LIZ.getContext(), 152.0f);
                    ViewGroup.LayoutParams layoutParams2 = c160t.LIZ.getLayoutParams();
                    if (layoutParams2 != null) {
                        if (i > i2) {
                            layoutParams2.width = iDip2Px2;
                            layoutParams2.height = (iDip2Px2 * i2) / i;
                        } else {
                            layoutParams2.width = iDip2Px;
                            layoutParams2.height = (iDip2Px * i2) / i;
                        }
                    }
                    c160t.LIZ.requestLayout();
                }
            });
        }
        TimonTransmit.android_view_View_post(c160t.LIZ, new Runnable() { // from class: X.160V
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Function1<? super Long, Unit> function1;
                String multiStreamData;
                String multiStreamDefaultQualitySdkKey;
                C160T c160t2 = c160t;
                ILivePlayerView iLivePlayerView3 = c160t2.LJFF;
                if (iLivePlayerView3 != null) {
                    Room room = c160t2.LJIIIZ;
                    LiveMode streamType = null;
                    if (room != null) {
                        multiStreamData = room.getMultiStreamData();
                    } else {
                        multiStreamData = null;
                    }
                    Room room2 = c160t.LJIIIZ;
                    if (room2 != null) {
                        multiStreamDefaultQualitySdkKey = room2.getMultiStreamDefaultQualitySdkKey();
                    } else {
                        multiStreamDefaultQualitySdkKey = null;
                    }
                    Room room3 = c160t.LJIIIZ;
                    if (room3 != null) {
                        streamType = room3.getStreamType();
                    }
                    iLivePlayerView3.setDataSource(multiStreamData, multiStreamDefaultQualitySdkKey, streamType);
                }
                ILivePlayerView iLivePlayerView4 = c160t.LJFF;
                if (iLivePlayerView4 != null) {
                    iLivePlayerView4.start();
                }
                C160T c160t3 = c160t;
                Room room4 = c160t3.LJIIIZ;
                if (room4 != null && (function1 = c160t3.LJIIIIZZ) != null) {
                    function1.invoke(Long.valueOf(room4.getId()));
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c160t.LIZJ, new ACListenerS40S0100000_2(c160t, 3383));
        ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(context, 317);
        AFLambdaS377S0000000_19 wcb = AFLambdaS377S0000000_19.get$arr$(433);
        AFLambdaS377S0000000_19 scb = AFLambdaS377S0000000_19.get$arr$(434);
        Intrinsics.checkNotNullParameter(wcb, "wcb");
        Intrinsics.checkNotNullParameter(scb, "scb");
        c160t.LJI = aLambdaS886S0100000_2;
        c160t.LJII = wcb;
        c160t.LJIIIIZZ = scb;
    }
}
