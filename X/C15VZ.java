package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.shopping.api.video.AVScene;
import com.bytedance.android.shopping.api.video.ECPlayItem;
import com.bytedance.android.shopping.api.video.ECPlayerOptions;
import com.bytedance.android.shopping.api.video.ECVideoModel;
import com.bytedance.android.shopping.api.video.ECVideoModelBuilder;
import com.bytedance.android.shopping.api.video.ECVideoPlayerView;
import com.bytedance.android.shopping.api.video.IECPlayListener;
import com.bytedance.android.shopping.api.video.IECVideoView;
import com.bytedance.android.shopping.api.video.PlayItemBuilder;
import com.bytedance.android.shopping.api.video.ScaleType;
import com.bytedance.android.shopping.api.video.SimPlayerStrategyConfig;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* renamed from: X.15VZ, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15VZ extends RecyclerView.ViewHolder implements ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int a = 0;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestory();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onDestory() {
        C20572115Vc c20572115Vc;
        ECVideoPlayerView videoPlayerView;
        View view = this.itemView;
        if ((view instanceof C20572115Vc) && (c20572115Vc = (C20572115Vc) view) != null && (videoPlayerView = c20572115Vc.getVideoPlayerView()) != null) {
            videoPlayerView.release();
        }
    }

    public final void i2(boolean z) {
        C20572115Vc c20572115Vc;
        View view = this.itemView;
        if ((view instanceof C20572115Vc) && (c20572115Vc = (C20572115Vc) view) != null) {
            c20572115Vc.setCloseTop(z);
        }
    }

    public final void j2(boolean z) {
        C20572115Vc c20572115Vc;
        ECVideoPlayerView videoPlayerView;
        C20572115Vc c20572115Vc2;
        ECVideoPlayerView videoPlayerView2;
        if (z) {
            View view = this.itemView;
            if ((view instanceof C20572115Vc) && (c20572115Vc2 = (C20572115Vc) view) != null && (videoPlayerView2 = c20572115Vc2.getVideoPlayerView()) != null) {
                videoPlayerView2.play();
                return;
            }
            return;
        }
        View view2 = this.itemView;
        if (!(view2 instanceof C20572115Vc) || (c20572115Vc = (C20572115Vc) view2) == null || (videoPlayerView = c20572115Vc.getVideoPlayerView()) == null) {
            return;
        }
        videoPlayerView.stop();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15VZ(C20572115Vc itemView, LifecycleOwner owner) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(owner, "owner");
        owner.getLifecycle().addObserver(this);
    }

    public final void h2(C15WD item, boolean z) {
        final C20572115Vc c20572115Vc;
        String strLIZJ;
        String strLIZJ2;
        long jLongValue;
        String strLIZIZ;
        C20577415Xd c20577415XdLIZ;
        Long lLIZ;
        C20577415Xd c20577415XdLIZ2;
        Long lLIZLLL;
        C20577415Xd c20577415XdLIZ3;
        C20577415Xd c20577415XdLIZ4;
        Intrinsics.checkNotNullParameter(item, "item");
        View view = this.itemView;
        if ((view instanceof C20572115Vc) && (c20572115Vc = (C20572115Vc) view) != null) {
            ECVideoPlayerView eCVideoPlayerView = c20572115Vc.c;
            if (eCVideoPlayerView != null) {
                eCVideoPlayerView.stop();
            }
            ECVideoPlayerView eCVideoPlayerView2 = c20572115Vc.c;
            if (eCVideoPlayerView2 != null) {
                eCVideoPlayerView2.release();
            }
            Context context = c20572115Vc.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c20572115Vc.c = new ECVideoPlayerView(context, null, 0, new SimPlayerStrategyConfig(AVScene.MALL_PRODUCT_INFLOW_LIVE_REPLAY, true, true, 0, false, null, true, true, 40, null));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c20572115Vc.b);
            c20572115Vc.b.addView(c20572115Vc.c, new ViewGroup.LayoutParams(-1, -1));
            C20571915Va c20571915Va = item.LIZJ;
            String str = "";
            if (c20571915Va == null || (c20577415XdLIZ4 = c20571915Va.LIZ()) == null || (strLIZJ = c20577415XdLIZ4.LIZIZ()) == null) {
                strLIZJ = "";
            }
            C20571915Va c20571915Va2 = item.LIZJ;
            if (c20571915Va2 == null || (c20577415XdLIZ3 = c20571915Va2.LIZ()) == null || (strLIZJ2 = c20577415XdLIZ3.LIZJ()) == null) {
                strLIZJ2 = "";
            }
            final Ref.LongRef longRef = new Ref.LongRef();
            C20571915Va c20571915Va3 = item.LIZJ;
            long jLongValue2 = -1;
            if (c20571915Va3 != null && (c20577415XdLIZ2 = c20571915Va3.LIZ()) != null && (lLIZLLL = c20577415XdLIZ2.LIZLLL()) != null) {
                jLongValue = lLIZLLL.longValue() * 1000;
            } else {
                jLongValue = -1;
            }
            longRef.element = jLongValue;
            final Ref.LongRef longRef2 = new Ref.LongRef();
            C20571915Va c20571915Va4 = item.LIZJ;
            if (c20571915Va4 != null && (c20577415XdLIZ = c20571915Va4.LIZ()) != null && (lLIZ = c20577415XdLIZ.LIZ()) != null) {
                jLongValue2 = lLIZ.longValue() * 1000;
            }
            longRef2.element = jLongValue2;
            ExtensionsKt.visible(c20572115Vc.f);
            ExtensionsKt.visible(c20572115Vc.e);
            if (item.LIZLLL != null) {
                ExtensionsKt.gone(c20572115Vc.f);
                long duration = 0;
                longRef.element = 0L;
                ECVideoPlayerView eCVideoPlayerView3 = c20572115Vc.c;
                if (eCVideoPlayerView3 != null) {
                    duration = eCVideoPlayerView3.getDuration();
                }
                longRef2.element = duration;
                C15WC c15wc = item.LIZLLL;
                if (c15wc == null || (strLIZJ = c15wc.LIZJ()) == null) {
                    strLIZJ = "";
                }
                C15WC c15wc2 = item.LIZLLL;
                if (c15wc2 != null && (strLIZIZ = c15wc2.LIZIZ()) != null) {
                    str = strLIZIZ;
                }
                strLIZJ2 = str;
            }
            ECVideoPlayerView eCVideoPlayerView4 = c20572115Vc.c;
            if (eCVideoPlayerView4 != null) {
                eCVideoPlayerView4.registerPlayerListener(new IECPlayListener() { // from class: X.15VX
                    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                    public final void onPlayCompleted(String str2, int i) {
                    }

                    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                    public final void onPreparePlay(String str2) {
                    }

                    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                    @Deprecated(message = "")
                    public final void onBuffering(boolean z2) {
                        IECPlayListener.DefaultImpls.onBuffering(this, z2);
                    }

                    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                    @Deprecated(message = "")
                    public final void onDecoderBuffering(boolean z2) {
                        IECPlayListener.DefaultImpls.onDecoderBuffering(this, z2);
                    }

                    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                    public final void onPausePlay(String str2) {
                        IECPlayListener.DefaultImpls.onPausePlay(this, str2);
                    }

                    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                    public final void onPlayCompleted(String str2) {
                        IECPlayListener.DefaultImpls.onPlayCompleted(this, str2);
                    }

                    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                    public final void onPlayCompletedFirstTime(String str2) {
                        IECPlayListener.DefaultImpls.onPlayCompletedFirstTime(this, str2);
                    }

                    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                    @Deprecated(message = "")
                    public final void onPlayFailed(Integer num) {
                        IECPlayListener.DefaultImpls.onPlayFailed(this, num);
                    }

                    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                    public final void onPlayPause(String str2) {
                        IECPlayListener.DefaultImpls.onPlayPause(this, str2);
                    }

                    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                    public final void onPlayPrepare(String str2) {
                        IECPlayListener.DefaultImpls.onPlayPrepare(this, str2);
                    }

                    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                    @Deprecated(message = "")
                    public final void onPlayProgressChange(float f) {
                        IECPlayListener.DefaultImpls.onPlayProgressChange(this, f);
                    }

                    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                    public final void onPlayRelease(String str2) {
                        IECPlayListener.DefaultImpls.onPlayRelease(this, str2);
                    }

                    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                    public final void onPlayStop(String str2) {
                        IECPlayListener.DefaultImpls.onPlayStop(this, str2);
                    }

                    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                    public final void onPlaying(String str2) {
                        IECPlayListener.DefaultImpls.onPlaying(this, str2);
                    }

                    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                    @Deprecated(message = "")
                    public final void onRenderFirstFrameFromResume(String str2) {
                        IECPlayListener.DefaultImpls.onRenderFirstFrameFromResume(this, str2);
                    }

                    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                    @Deprecated(message = "")
                    public final void onRenderReady(String str2) {
                        IECPlayListener.DefaultImpls.onRenderReady(this, str2);
                    }

                    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                    public final void onResumePlay(String str2) {
                        IECPlayListener.DefaultImpls.onResumePlay(this, str2);
                    }

                    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                    @Deprecated(message = "")
                    public final void onRetryOnError(Integer num) {
                        IECPlayListener.DefaultImpls.onRetryOnError(this, num);
                    }

                    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                    public final void onRenderFirstFrame(String str2) {
                        c20572115Vc.getCoverView().setVisibility(8);
                        Function1<? super Boolean, Unit> function1 = c20572115Vc.h;
                        if (function1 != null) {
                            function1.invoke(Boolean.TRUE);
                        }
                    }

                    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                    public final void onBufferedTimeMs(String str2, long j) {
                        IECPlayListener.DefaultImpls.onBufferedTimeMs(this, str2, j);
                    }

                    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                    public final void onCompleteLoaded(String str2, boolean z2) {
                        IECPlayListener.DefaultImpls.onCompleteLoaded(this, str2, z2);
                    }

                    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                    public final void onSeekEnd(String str2, boolean z2) {
                        IECPlayListener.DefaultImpls.onSeekEnd(this, str2, z2);
                    }

                    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                    public final void onBuffering(String str2, boolean z2) {
                        IECPlayListener.DefaultImpls.onBuffering(this, str2, z2);
                    }

                    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                    public final void onDecoderBuffering(String str2, boolean z2) {
                        IECPlayListener.DefaultImpls.onDecoderBuffering(this, str2, z2);
                    }

                    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                    public final void onPlayStop(String str2, JSONObject jSONObject) {
                        IECPlayListener.DefaultImpls.onPlayStop(this, str2, jSONObject);
                    }

                    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                    public final void onRetryOnError(String str2, Integer num) {
                        IECPlayListener.DefaultImpls.onRetryOnError(this, str2, num);
                    }

                    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                    public final void onPlayFailed(String str2, Integer num) {
                        Function1<? super Boolean, Unit> function1 = c20572115Vc.h;
                        if (function1 != null) {
                            function1.invoke(Boolean.FALSE);
                        }
                    }

                    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                    public final void onBufferedPercent(String str2, long j, int i) {
                        IECPlayListener.DefaultImpls.onBufferedPercent(this, str2, j, i);
                    }

                    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                    public void onPlayerInternalEvent(String str2, int i, JSONObject jSONObject) {
                        IECPlayListener.DefaultImpls.onPlayerInternalEvent(this, str2, i, jSONObject);
                    }

                    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                    public final void onSeekStart(String str2, int i, float f) {
                        IECPlayListener.DefaultImpls.onSeekStart(this, str2, i, f);
                    }

                    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                    public final void onVideoBitrateChanged(String str2, String str3, int i) {
                        IECPlayListener.DefaultImpls.onVideoBitrateChanged(this, str2, str3, i);
                    }

                    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                    public final void onVideoSizeChanged(String str2, int i, int i2) {
                        IECPlayListener.DefaultImpls.onVideoSizeChanged(this, str2, i, i2);
                    }

                    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                    public final void onPlayProgressChange(String str2, long j, long j2) {
                        Function3<? super Long, ? super Long, ? super Long, Unit> function3 = c20572115Vc.g;
                        if (function3 != null) {
                            Long lValueOf = Long.valueOf(longRef.element);
                            long j3 = longRef2.element;
                            if (j3 > 0) {
                                j2 = j3;
                            }
                            function3.invoke(lValueOf, Long.valueOf(j2), Long.valueOf(j));
                        }
                    }
                });
            }
            ImageHelper.LIZIZ(c20572115Vc.e, item.LIZIZ, c20572115Vc.a, null, null, null, null);
            ImageHelper.LIZIZ(c20572115Vc.d, item.LIZIZ, c20572115Vc.a, null, null, ImageHelper.LJII(2), null);
            ECPlayerOptions eCPlayerOptions = new ECPlayerOptions(z, true, 0, (int) longRef.element, (int) longRef2.element, false, false, false, null, 484, null);
            PlayItemBuilder playItemBuilder = new PlayItemBuilder();
            playItemBuilder.setVideoKey(strLIZJ);
            playItemBuilder.setKey(strLIZJ);
            playItemBuilder.addUrl(strLIZJ2);
            ECPlayItem eCPlayItemBuild = playItemBuilder.build();
            if (eCPlayItemBuild != null) {
                ECVideoModelBuilder eCVideoModelBuilder = new ECVideoModelBuilder();
                eCVideoModelBuilder.addPlayItem(eCPlayItemBuild);
                eCVideoModelBuilder.setPlayerOptions(eCPlayerOptions);
                eCVideoModelBuilder.setVid(strLIZJ);
                ECVideoModel eCVideoModelBuild = eCVideoModelBuilder.build();
                if (eCVideoModelBuild != null) {
                    ECVideoPlayerView eCVideoPlayerView5 = c20572115Vc.c;
                    if (eCVideoPlayerView5 != null) {
                        IECVideoView.DefaultImpls.setScaleType$default(eCVideoPlayerView5, ScaleType.CENTER_CROP, null, 2, null);
                    }
                    ECVideoPlayerView eCVideoPlayerView6 = c20572115Vc.c;
                    if (eCVideoPlayerView6 != null) {
                        eCVideoPlayerView6.bindVideoModel(eCVideoModelBuild);
                    }
                }
            }
        }
    }
}
