package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp_business_impl.service.playcard.GameHorizonViewController;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0tZl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1674820tZl implements InterfaceC1674890tZs {
    public Context LIZIZ;
    public Aweme LIZJ;
    public ViewGroup LIZLLL;
    public InterfaceC1674860tZp LJ;
    public long LJFF;
    public int LJI;
    public VideoItemParams LJII;
    public boolean LJIIIIZZ = true;
    public boolean LJIIIZ;

    @Override // X.InterfaceC1674890tZs
    public final InterfaceC1674860tZp LIZ() {
        return this.LJ;
    }

    @Override // X.InterfaceC1674890tZs
    public final boolean LIZJ() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC1674890tZs
    public final VideoItemParams getVideoItemParams() {
        return this.LJII;
    }

    @Override // X.InterfaceC1674890tZs
    public final void LIZIZ(boolean z) {
        this.LJIIIIZZ = z;
    }

    @Override // X.InterfaceC1674890tZs
    public final View getView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ = context;
        ViewGroup viewGroup = null;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1f99, (ViewGroup) null);
        if (viewInflate instanceof ViewGroup) {
            viewGroup = (ViewGroup) viewInflate;
        }
        this.LIZLLL = viewGroup;
        Intrinsics.checkNotNullExpressionValue(viewInflate, "also(...)");
        return viewInflate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1674890tZs
    public final void bind(Object obj) {
        Object objCreateFailure;
        long jLJFF;
        int iIntValue;
        C1657820t8L c1657820t8LWC;
        Integer num;
        FeedPlayerContext feedPlayerContext;
        if (this.LJIIIZ) {
            return;
        }
        if (obj instanceof Aweme) {
            this.LIZJ = (Aweme) obj;
        } else if (obj instanceof VideoItemParams) {
            VideoItemParams videoItemParams = (VideoItemParams) obj;
            this.LJII = videoItemParams;
            this.LIZJ = videoItemParams.getAweme();
            InterfaceC1659530tB6 interfaceC1659530tB6 = videoItemParams.mFeedContext;
            if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                jLJFF = feedPlayerContext.LJFF();
            } else {
                jLJFF = 0;
            }
            this.LJFF = jLJFF;
            IFeedSlidesPhotosVM feedSlidesPhotosVM = PhotosService.LIZIZ.getFeedSlidesPhotosVM(videoItemParams.feedItemFragment);
            if (feedSlidesPhotosVM != null && (c1657820t8LWC = feedSlidesPhotosVM.wC()) != null && (num = (Integer) c1657820t8LWC.getValue()) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            this.LJI = iIntValue;
            Log.e("GamePlayCardImpl", "bind initVideoPosition: " + this.LJFF + ",initPhotoPosition=" + this.LJI);
        } else if (obj instanceof String) {
            try {
                this.LIZJ = (Aweme) new Gson().fromJson((String) obj, Aweme.class);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.pla85.GamePlayCardImpl", "bi", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                Log.e("GamePlayCardImpl", "bind error: " + thM1869exceptionOrNullimpl.getMessage());
            }
        }
        Aweme aweme = this.LIZJ;
        if (aweme == null) {
            return;
        }
        this.LJIIIZ = true;
        ViewGroup viewGroup = this.LIZLLL;
        if (viewGroup != null) {
            this.LJ = new C20121513hS(this, this.LIZIZ, aweme, viewGroup, (int) this.LJFF);
        }
        Aweme aweme2 = this.LIZJ;
        if (aweme2 != null && C1671410tUG.LIZLLL(aweme2)) {
            Aweme aweme3 = this.LIZJ;
            ViewGroup viewGroup2 = this.LIZLLL;
            if (aweme3 != null && viewGroup2 != null) {
                this.LJ = new GameHorizonViewController(this, this.LIZIZ, aweme3, viewGroup2, this.LJ, this.LJI);
            }
        }
        ViewGroup viewGroup3 = this.LIZLLL;
        if (viewGroup3 != null) {
            TimonTransmit.android_view_View_post(viewGroup3, new Runnable() { // from class: X.0tZm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String scaleType;
                    int width;
                    int height;
                    int width2;
                    int width3;
                    int height2;
                    int width4;
                    Log.e("GamePlayCardImpl", "playCardContainerView post");
                    C1674820tZl c1674820tZl = this.a;
                    Aweme aweme4 = c1674820tZl.LIZJ;
                    if (aweme4 != null) {
                        c1674820tZl.getClass();
                        if (!C1671410tUG.LIZLLL(aweme4)) {
                            InterfaceC1674860tZp interfaceC1674860tZp = c1674820tZl.LJ;
                            if (interfaceC1674860tZp != null) {
                                scaleType = interfaceC1674860tZp.getScaleType();
                            } else {
                                scaleType = null;
                            }
                            int height3 = 0;
                            if (Intrinsics.areEqual(scaleType, "fill")) {
                                Video video = aweme4.getVideo();
                                if (video != null) {
                                    width3 = video.getWidth();
                                } else {
                                    width3 = 0;
                                }
                                Video video2 = aweme4.getVideo();
                                if (video2 != null) {
                                    height2 = video2.getHeight();
                                } else {
                                    height2 = 0;
                                }
                                ViewGroup viewGroup4 = c1674820tZl.LIZLLL;
                                if (viewGroup4 != null) {
                                    width4 = viewGroup4.getWidth();
                                } else {
                                    width4 = 0;
                                }
                                ViewGroup viewGroup5 = c1674820tZl.LIZLLL;
                                if (viewGroup5 != null) {
                                    height3 = viewGroup5.getHeight();
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("resizeMediaContainerForCenterCrop,");
                                sb.append(width3);
                                sb.append(',');
                                sb.append(height2);
                                sb.append(',');
                                sb.append(width4);
                                sb.append(',');
                                sb.append(height3);
                                Log.e("GamePlayCardImpl", StringBuilderCache.release(sb));
                                if (width3 > 0 && height2 > 0 && width4 > 0 && height3 > 0) {
                                    float f = width3;
                                    float f2 = height2;
                                    float f3 = width4;
                                    float f4 = f3 * 1.0f;
                                    float f5 = height3;
                                    if ((f * 1.0f) / f2 > f4 / f5) {
                                        c1674820tZl.LIZLLL((f * ((1.0f * f5) / f2)) + 0.5f, f5);
                                        return;
                                    } else {
                                        c1674820tZl.LIZLLL(f3, (f2 * (f4 / f)) + 0.5f);
                                        return;
                                    }
                                }
                                return;
                            }
                            Video video3 = aweme4.getVideo();
                            if (video3 != null) {
                                width = video3.getWidth();
                            } else {
                                width = 0;
                            }
                            Video video4 = aweme4.getVideo();
                            if (video4 != null) {
                                height = video4.getHeight();
                            } else {
                                height = 0;
                            }
                            ViewGroup viewGroup6 = c1674820tZl.LIZLLL;
                            if (viewGroup6 != null) {
                                width2 = viewGroup6.getWidth();
                            } else {
                                width2 = 0;
                            }
                            ViewGroup viewGroup7 = c1674820tZl.LIZLLL;
                            if (viewGroup7 != null) {
                                height3 = viewGroup7.getHeight();
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("resizeMediaContainerForFitCenter,");
                            sb2.append(width);
                            sb2.append(',');
                            sb2.append(height);
                            sb2.append(',');
                            sb2.append(width2);
                            sb2.append(',');
                            sb2.append(height3);
                            Log.e("GamePlayCardImpl", StringBuilderCache.release(sb2));
                            if (width <= 0 || height <= 0 || width2 <= 0 || height3 <= 0) {
                                return;
                            }
                            float f6 = width;
                            float f7 = height;
                            float f8 = width2;
                            float f9 = f8 * 1.0f;
                            float f10 = height3;
                            if ((f6 * 1.0f) / f7 > f9 / f10) {
                                c1674820tZl.LIZLLL(f8, (f7 * (f9 / f6)) + 0.5f);
                            } else {
                                c1674820tZl.LIZLLL((f6 * ((1.0f * f10) / f7)) + 0.5f, f10);
                            }
                        }
                    }
                }
            });
        }
    }

    public final void LIZLLL(float f, float f2) {
        ViewGroup.LayoutParams layoutParams;
        View childAt;
        View childAt2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resizeMediaContainerInternal ");
        sb.append(f);
        sb.append(',');
        sb.append(f2);
        Log.e("GamePlayCardImpl", StringBuilderCache.release(sb));
        if (f > 0.0f && f2 > 0.0f) {
            ViewGroup viewGroup = this.LIZLLL;
            if (viewGroup != null && (childAt2 = viewGroup.getChildAt(0)) != null) {
                layoutParams = childAt2.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = (int) f;
                    layoutParams.height = (int) f2;
                }
            } else {
                layoutParams = null;
            }
            ViewGroup viewGroup2 = this.LIZLLL;
            if (viewGroup2 != null && (childAt = viewGroup2.getChildAt(0)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(childAt, layoutParams);
            }
        }
    }
}
