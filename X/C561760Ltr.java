package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.profile.ui.ProfileDetailParam;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ltr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C561760Ltr extends C0LOB {
    public static double e;
    public static final Set<String> f = new LinkedHashSet();
    public static final Set<String> g = new LinkedHashSet();
    public double b;
    public double c;
    public double d;

    @Override // X.C0LOB
    public final void LJIIZILJ() {
        Fragment fragment = LJIILL().getFragment();
        if (fragment != null) {
            FeedPlayerContext feedPlayerContext = LJIILL().R90().feedPlayerContext();
            LifecycleOwner viewLifecycleOwner = fragment.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            feedPlayerContext.observer(viewLifecycleOwner, new FeedPlayContextObserver() { // from class: X.0mN5
                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                public final long getFeedPlayerContextFlags() {
                    return FeedPlayContextObserver.D0 | FeedPlayContextObserver.FLAG_RenderFirstFrame | FeedPlayContextObserver.F0;
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                    FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void LI(FeedPausePlayParam feedPausePlayParam) {
                    FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                    FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Na(FeedResumePlayParam feedResumePlayParam) {
                    FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void eN(FeedPlayingParam feedPlayingParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
                    FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
                    FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                    FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void wm(FeedResumeParam feedResumeParam) {
                    FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void yF(boolean z) {
                    FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void I1(FeedTryPreRenderParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void In(FeedPlayReadyParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Ks(FeedSeekStartParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void OG(FeedPlayReadyParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void PJ(FeedSeekEndParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void SL(FeedSubtitleInfoParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void a4(FeedPlayStopParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void yD(FeedResumePlayParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void ip(FeedPlayCompletedParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    C561760Ltr c561760Ltr = this.a;
                    double d = c561760Ltr.b;
                    if (d > 0.0d) {
                        C561760Ltr.e += d - c561760Ltr.c;
                    }
                    c561760Ltr.d = 0.0d;
                    c561760Ltr.b = 0.0d;
                    c561760Ltr.c = 0.0d;
                    Set<String> set = C561760Ltr.f;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("播放完成: ");
                    sb.append(param.getId());
                    sb.append(" 累计播放时间: ");
                    sb.append(C561760Ltr.e);
                    Log.d("ProfileDetailTimeConsumerComponent", StringBuilderCache.release(sb));
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void j9(FeedFirstFrameParam param) {
                    Aweme awemeById;
                    Intrinsics.checkNotNullParameter(param, "param");
                    C561760Ltr c561760Ltr = this.a;
                    c561760Ltr.c = 0.0d;
                    c561760Ltr.d = 0.0d;
                    String id = param.getId();
                    String desc = null;
                    if (id != null) {
                        this.a.getClass();
                        awemeById = AwemeService.LJIJI().getAwemeById(id);
                    } else {
                        awemeById = null;
                    }
                    Set<String> set = C561760Ltr.f;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("渲染第一帧: ");
                    sb.append(param.getId());
                    sb.append(" aweme=");
                    if (awemeById != null) {
                        desc = awemeById.getDesc();
                    }
                    sb.append(desc);
                    Log.d("ProfileDetailTimeConsumerComponent", StringBuilderCache.release(sb));
                    C561760Ltr c561760Ltr2 = this.a;
                    double d = c561760Ltr2.b;
                    if (d > 0.0d) {
                        C561760Ltr.e += d - c561760Ltr2.c;
                        c561760Ltr2.b = 0.0d;
                        c561760Ltr2.c = 0.0d;
                    }
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void VC(FeedPlayProgressParam param, String str) {
                    Video video;
                    Music music;
                    Intrinsics.checkNotNullParameter(param, "param");
                    Aweme awemeLJIJJ = this.a.LJIILL().Iw().LJIJJ();
                    float fLJFF = param.LJFF();
                    int duration = 0;
                    if (C21629519e6.LJJJIL(awemeLJIJJ)) {
                        if (awemeLJIJJ != null && (music = awemeLJIJJ.getMusic()) != null) {
                            duration = music.getDuration();
                        }
                        duration *= 1000;
                    } else if (awemeLJIJJ != null && (video = awemeLJIJJ.getVideo()) != null) {
                        duration = video.getDuration();
                    }
                    C561760Ltr c561760Ltr = this.a;
                    double d = (duration * (fLJFF / 100)) / 1000.0d;
                    c561760Ltr.b = d;
                    double d2 = d - c561760Ltr.d;
                    if (d2 >= 2.0d) {
                        c561760Ltr.c += d2;
                    }
                    c561760Ltr.d = d;
                    double d3 = (C561760Ltr.e + d) - c561760Ltr.c;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("aid=");
                    sb.append(param.getId());
                    sb.append(" 进度=");
                    sb.append(fLJFF);
                    sb.append(" 当前总消费:=");
                    sb.append(d3);
                    sb.append(" 当前视频消费时间=");
                    sb.append(this.a.b);
                    Log.d("ProfileDetailTimeConsumerComponent", StringBuilderCache.release(sb));
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }
            });
        }
        VerticalViewPager verticalViewPagerLJIL = LJIILL().kV().LJIL();
        if (verticalViewPagerLJIL != null) {
            verticalViewPagerLJIL.LJIIIZ(new InterfaceC2287261EXx() { // from class: X.0Lts
                @Override // X.InterfaceC2287261EXx
                public final /* synthetic */ void RR() {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f2, int i2) {
                }

                @Override // X.InterfaceC2287261EXx, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final /* synthetic */ void onPageSelected(int i) {
                }

                @Override // X.InterfaceC2287261EXx
                public final void onCurrentPageDataChanged() {
                    int playHistoryIndex;
                    String aid;
                    String aid2;
                    ProfileDetailParam profileDetailParam;
                    Aweme awemeLJIJJ = this.a.LJIILL().Iw().LJIJJ();
                    int iLJIJJLI = this.a.LJIILL().Iw().LJIJJLI();
                    FeedParam feedParamLJJIL = this.a.LJIILL().LJJIL();
                    if ((feedParamLJJIL instanceof ProfileDetailParam) && (profileDetailParam = (ProfileDetailParam) feedParamLJJIL) != null) {
                        playHistoryIndex = profileDetailParam.getPlayHistoryIndex();
                    } else {
                        playHistoryIndex = -1;
                    }
                    String str = "";
                    if (iLJIJJLI < playHistoryIndex) {
                        Set<String> set = C561760Ltr.f;
                        if (awemeLJIJJ != null && (aid2 = awemeLJIJJ.getAid()) != null) {
                            str = aid2;
                        }
                        set.add(str);
                        return;
                    }
                    if (iLJIJJLI > playHistoryIndex) {
                        Set<String> set2 = C561760Ltr.g;
                        if (awemeLJIJJ != null && (aid = awemeLJIJJ.getAid()) != null) {
                            str = aid;
                        }
                        set2.add(str);
                        return;
                    }
                    Set<String> set3 = C561760Ltr.f;
                }
            });
        }
    }
}
