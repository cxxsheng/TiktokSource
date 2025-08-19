package X;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent;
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
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.profile.ui.ProfileDetailParam;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M4i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C566690M4i extends AbsDetailFeedComponent<ProfileDetailParam> {
    public static double f;
    public static final Set<String> g = new LinkedHashSet();
    public static final Set<String> h = new LinkedHashSet();
    public static boolean i;
    public final IDetailFeedContext<ProfileDetailParam> b;
    public double c;
    public double d;
    public double e;

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onActivityCreate(Bundle bundle) {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onActivityDestroy() {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onActivityPause() {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onActivityReStart() {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onActivityResume() {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onActivityStart() {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onActivityStop() {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final IDetailFeedContext<ProfileDetailParam> getDetailFeedContext() {
        return this.b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C566690M4i(IDetailFeedContext<ProfileDetailParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.b = detailFeedContext;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void afterOnViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Fragment fragmentP = this.b.getFeedContext().getFragmentP();
        if (fragmentP != null) {
            FeedPlayerContext feedPlayerContext = this.b.getFeedContext().feedPlayerContext();
            LifecycleOwner viewLifecycleOwner = fragmentP.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            feedPlayerContext.observer(viewLifecycleOwner, new FeedPlayContextObserver() { // from class: X.0mN6
                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i2) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onVideoBitrateChanged(String str, IResolution iResolution, int i2) {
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
                    C566690M4i c566690M4i = this.a;
                    double d = c566690M4i.c;
                    if (d > 0.0d) {
                        C566690M4i.f += d - c566690M4i.d;
                    }
                    c566690M4i.e = 0.0d;
                    c566690M4i.c = 0.0d;
                    c566690M4i.d = 0.0d;
                    Set<String> set = C566690M4i.g;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("播放完成: ");
                    sb.append(param.getId());
                    sb.append(" 累计播放时间: ");
                    sb.append(C566690M4i.f);
                    Log.d("ProfileDetailTimeConsumerComponent", StringBuilderCache.release(sb));
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void j9(FeedFirstFrameParam param) {
                    Aweme awemeById;
                    Intrinsics.checkNotNullParameter(param, "param");
                    C566690M4i c566690M4i = this.a;
                    c566690M4i.d = 0.0d;
                    c566690M4i.e = 0.0d;
                    String id = param.getId();
                    String desc = null;
                    if (id != null) {
                        this.a.getClass();
                        awemeById = AwemeService.LJIJI().getAwemeById(id);
                    } else {
                        awemeById = null;
                    }
                    Set<String> set = C566690M4i.g;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("渲染第一帧: ");
                    sb.append(param.getId());
                    sb.append(" aweme=");
                    if (awemeById != null) {
                        desc = awemeById.getDesc();
                    }
                    sb.append(desc);
                    Log.d("ProfileDetailTimeConsumerComponent", StringBuilderCache.release(sb));
                    C566690M4i c566690M4i2 = this.a;
                    double d = c566690M4i2.c;
                    if (d > 0.0d) {
                        C566690M4i.f += d - c566690M4i2.d;
                        c566690M4i2.c = 0.0d;
                        c566690M4i2.d = 0.0d;
                    }
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void VC(FeedPlayProgressParam param, String str) {
                    Video video;
                    Music music;
                    Intrinsics.checkNotNullParameter(param, "param");
                    Aweme currentItem = this.a.b.getFeedContext().feedDataContext().getCurrentItem();
                    float fLJFF = param.LJFF();
                    int duration = 0;
                    if (C21629519e6.LJJJIL(currentItem)) {
                        if (currentItem != null && (music = currentItem.getMusic()) != null) {
                            duration = music.getDuration();
                        }
                        duration *= 1000;
                    } else if (currentItem != null && (video = currentItem.getVideo()) != null) {
                        duration = video.getDuration();
                    }
                    C566690M4i c566690M4i = this.a;
                    double d = (duration * (fLJFF / 100)) / 1000.0d;
                    c566690M4i.c = d;
                    double d2 = d - c566690M4i.e;
                    if (d2 >= 2.0d) {
                        c566690M4i.d += d2;
                    }
                    c566690M4i.e = d;
                    double d3 = (C566690M4i.f + d) - c566690M4i.d;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("aid=");
                    sb.append(param.getId());
                    sb.append(" 进度=");
                    sb.append(fLJFF);
                    sb.append(" 当前总消费:=");
                    sb.append(d3);
                    sb.append(" 当前视频消费时间=");
                    sb.append(this.a.c);
                    Log.d("ProfileDetailTimeConsumerComponent", StringBuilderCache.release(sb));
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }
            });
        }
        VerticalViewPager verticalViewPagerLJFF = this.b.getFeedContext().feedViewPagerContext().LJFF();
        if ((verticalViewPagerLJFF instanceof VerticalViewPager) && verticalViewPagerLJFF != null) {
            verticalViewPagerLJFF.LJIIIZ(new InterfaceC2287261EXx() { // from class: X.0M4j
                @Override // X.InterfaceC2287261EXx
                public final /* synthetic */ void RR() {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i2) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i2, float f2, int i3) {
                }

                @Override // X.InterfaceC2287261EXx, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final /* synthetic */ void onPageSelected(int i2) {
                }

                @Override // X.InterfaceC2287261EXx
                public final void onCurrentPageDataChanged() {
                    String aid;
                    String aid2;
                    Aweme currentItem = this.a.b.getFeedContext().feedDataContext().getCurrentItem();
                    int currentPosition = this.a.b.getFeedContext().feedDataContext().getCurrentPosition();
                    String str = "";
                    if (currentPosition < ((ProfileDetailParam) this.a.b.LJJIL()).getPlayHistoryIndex()) {
                        Set<String> set = C566690M4i.g;
                        Set<String> set2 = C566690M4i.g;
                        if (currentItem != null && (aid2 = currentItem.getAid()) != null) {
                            str = aid2;
                        }
                        set2.add(str);
                        return;
                    }
                    if (currentPosition > ((ProfileDetailParam) this.a.b.LJJIL()).getPlayHistoryIndex()) {
                        Set<String> set3 = C566690M4i.g;
                        Set<String> set4 = C566690M4i.h;
                        if (currentItem != null && (aid = currentItem.getAid()) != null) {
                            str = aid;
                        }
                        set4.add(str);
                        return;
                    }
                    Set<String> set5 = C566690M4i.g;
                    C566690M4i.i = true;
                }
            });
        }
    }
}
