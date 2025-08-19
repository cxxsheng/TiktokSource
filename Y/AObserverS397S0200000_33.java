package Y;

import X.C09DU;
import X.C1240960iHz;
import X.C1653870t1y;
import X.C1656400t63;
import X.C1657820t8L;
import X.C1662600tG3;
import X.C1662670tGA;
import X.C1669830tRi;
import X.C1676140tbt;
import X.C1684640tpb;
import X.C1693090u3E;
import X.C1B2O;
import X.C2055107uc;
import X.C2401111IsM;
import X.C418520GMl;
import X.C532180KnF;
import X.C780150UcE;
import X.C952780anB;
import X.InterfaceC1662150tFK;
import X.InterfaceC1662160tFL;
import X.InterfaceC1663940tID;
import X.InterfaceC20120813hL;
import X.InterfaceC831630Wd4;
import X.RunnableC1669690tRU;
import android.text.TextUtils;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import com.android.ttcjpaysdk.base.ktextension.CJPayKotlinExtensionsKt;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.holder.image.ImageLoadPresenter;
import com.bytedance.android.horizon.holder.video.VideoCoverPresenter;
import com.bytedance.android.xrtc.api.proxy.IXrtcProxyService;
import com.bytedance.ies.ugc.aweme.horizon.feed.component.FeedSlidesVideoPreRenderComponent;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.FullScenePlaySpeedInheritOpt;
import com.ss.android.ugc.aweme.feed.experiment.AVFeedShareCoPlaySpeedFix;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.pad.palycontrol.danmaku.presenter.FeedPadDanmakuPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomProgressPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedStickerPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.service.VideoSpeedService;
import com.ss.android.ugc.aweme.feed.ui.seekbar.maintab.FeedVideoSeekBarControlDelegate;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.lvideo.format.LandscapeFormatComponentModule;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.StickerUtils;
import java.lang.ref.WeakReference;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.ALambdaS144S0110000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes28.dex */
public class AObserverS397S0200000_33 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
            case 13:
                onChanged$13(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObserverS397S0200000_33 aObserverS397S0200000_33, Object obj) {
        ImageLoadPresenter imageLoadPresenter = (ImageLoadPresenter) aObserverS397S0200000_33.l0;
        InterfaceC1663940tID photoModel = ((HorizonStruct) aObserverS397S0200000_33.l1).getPhotoModel();
        if (photoModel != null) {
            imageLoadPresenter.LJIIIIZZ(photoModel, false);
        }
    }

    public static final void onChanged$1(AObserverS397S0200000_33 aObserverS397S0200000_33, Object obj) {
        VideoCoverPresenter videoCoverPresenter = (VideoCoverPresenter) aObserverS397S0200000_33.l0;
        InterfaceC1662160tFL videoModel = ((HorizonStruct) aObserverS397S0200000_33.l1).getVideoModel();
        if (videoModel != null) {
            videoCoverPresenter.LJII(videoModel);
        }
    }

    public static final void onChanged$2(AObserverS397S0200000_33 aObserverS397S0200000_33, Object obj) {
        C1662670tGA c1662670tGA = ((C1662600tG3) aObserverS397S0200000_33.l0).n;
        Ref.IntRef intRef = (Ref.IntRef) aObserverS397S0200000_33.l1;
        int i = intRef.element + 1;
        intRef.element = i;
        C1662670tGA.Zk1(c1662670tGA, i);
    }

    public static final void onChanged$9(AObserverS397S0200000_33 aObserverS397S0200000_33, Object obj) {
        if (((C1676140tbt) aObserverS397S0200000_33.l0).getQuery().isVisible()) {
            ((com.ss.android.ugc.aweme.compat.nullable.Observer) aObserverS397S0200000_33.l1).onChanged(obj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$10(Y.AObserverS397S0200000_33 r2, java.lang.Object r3) {
        /*
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            X.0Wd4 r1 = com.ss.android.ugc.aweme.ml.video.channel.card.playable.danmaku.PlayableCardDanmakuModuleKt.LIZ()
            if (r1 == 0) goto L22
            java.lang.Object r0 = r2.l0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            java.lang.String r0 = r0.getAid()
            boolean r0 = r1.LJFF(r0)
            r1 = 1
            if (r0 != r1) goto L22
        L1a:
            java.lang.Object r0 = r2.l1
            com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.playcontrol.danmaku.DanmakuSwitchPresenter r0 = (com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.playcontrol.danmaku.DanmakuSwitchPresenter) r0
            r0.LIZ(r1)
            return
        L22:
            r1 = 0
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS397S0200000_33.onChanged$10(Y.AObserverS397S0200000_33, java.lang.Object):void");
    }

    public static final void onChanged$11(AObserverS397S0200000_33 aObserverS397S0200000_33, Object obj) {
        C952780anB it = (C952780anB) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZJ != null && !C1693090u3E.LJII(((LandscapeFeedItem) aObserverS397S0200000_33.l0).getAweme())) {
            ((C1684640tpb) aObserverS397S0200000_33.l1).getQContext().getUiManager().setVisibility(LandscapeFormatComponentModule.class, 0);
        } else {
            ((C1684640tpb) aObserverS397S0200000_33.l1).getQContext().getUiManager().setVisibility(LandscapeFormatComponentModule.class, 8);
        }
    }

    public static final void onChanged$13(AObserverS397S0200000_33 aObserverS397S0200000_33, Object obj) {
        C1653870t1y c1653870t1y = (C1653870t1y) aObserverS397S0200000_33.l0;
        VideoItemParams videoItemParams = (VideoItemParams) aObserverS397S0200000_33.l1;
        c1653870t1y.getClass();
        if (((Boolean) obj).booleanValue() && videoItemParams != null && "homepage_hot".equals(videoItemParams.getEventType())) {
            c1653870t1y.l = null;
            C2401111IsM.LIZIZ.LLLLIILL();
        }
    }

    public static final void onChanged$3(AObserverS397S0200000_33 aObserverS397S0200000_33, Object obj) {
        C1657820t8L c1657820t8LHH;
        InterfaceC20120813hL renderInfo = (InterfaceC20120813hL) obj;
        Intrinsics.checkNotNullParameter(renderInfo, "renderInfo");
        IFeedSlidesPhotosVM feedSlidesPhotosVM = ((FeedTryPreRenderParam) aObserverS397S0200000_33.l0).LIZLLL().getFeedSlidesPhotosVM();
        if (feedSlidesPhotosVM != null && (c1657820t8LHH = feedSlidesPhotosVM.HH()) != null) {
            c1657820t8LHH.LJFF(aObserverS397S0200000_33);
        }
        InterfaceC1662150tFK interfaceC1662150tFK = (InterfaceC1662150tFK) ((FeedSlidesVideoPreRenderComponent) aObserverS397S0200000_33.l1).j.getValue();
        if (interfaceC1662150tFK != null) {
            interfaceC1662150tFK.LJII(renderInfo);
        }
    }

    public static final void onChanged$7(AObserverS397S0200000_33 aObserverS397S0200000_33, Object obj) {
        Aweme aweme;
        String eventType;
        C1669830tRi c1669830tRi;
        C532180KnF c532180KnFY;
        if (((Boolean) obj).booleanValue() && (aweme = ((VideoItemParams) aObserverS397S0200000_33.l0).getAweme()) != null && aweme.getVideo() != null && (eventType = ((VideoItemParams) aObserverS397S0200000_33.l0).getEventType()) != null && (c532180KnFY = (c1669830tRi = (C1669830tRi) aObserverS397S0200000_33.l1).Y(aweme, eventType)) != null) {
            c1669830tRi.h = c532180KnFY;
            C532180KnF c532180KnF = ((C1669830tRi) aObserverS397S0200000_33.l1).h;
            if (c532180KnF != null) {
                c532180KnF.LIZ(aweme);
            }
        }
    }

    public static final void onChanged$8(AObserverS397S0200000_33 aObserverS397S0200000_33, Object value) {
        boolean z;
        Intrinsics.checkNotNullParameter(value, "value");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("firstFrameLiveData, ");
        if (((FeedVideoSeekBarControlDelegate) aObserverS397S0200000_33.l0).LIZIZ != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
        ((FeedVideoSeekBarControlDelegate) aObserverS397S0200000_33.l0).LIZ(true);
        ((C09DU) aObserverS397S0200000_33.l1).a.removeObserver(aObserverS397S0200000_33);
    }

    public static final void onChanged$4(AObserverS397S0200000_33 aObserverS397S0200000_33, Object it) {
        String aid;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC831630Wd4 interfaceC831630Wd4 = (InterfaceC831630Wd4) aObserverS397S0200000_33.l0;
        Aweme aweme = ((FeedPadDanmakuPresenter) aObserverS397S0200000_33.l1).LJJIZ().getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (interfaceC831630Wd4.LJFF(aid) && !((FeedPadDanmakuPresenter) aObserverS397S0200000_33.l1).LJJJLIIL()) {
            ConstraintLayout constraintLayout = ((FeedPadDanmakuPresenter) aObserverS397S0200000_33.l1).f9990t;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(0);
            }
            ((FeedPadDanmakuPresenter) aObserverS397S0200000_33.l1).LJJJZ();
            return;
        }
        ((FeedPadDanmakuPresenter) aObserverS397S0200000_33.l1).LJJJJLL(false);
        ((FeedPadDanmakuPresenter) aObserverS397S0200000_33.l1).LJJJJZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$5(AObserverS397S0200000_33 aObserverS397S0200000_33, Object obj) {
        boolean zBooleanValue;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Number) it.getSecond()).intValue() == 0) {
            boolean zBooleanValue2 = false;
            ((FeedBottomProgressPresenter) aObserverS397S0200000_33.l0).v = false;
            Boolean value = ((FeedItemFragmentVM) ((Ref.ObjectRef) aObserverS397S0200000_33.l1).element).b.getValue();
            if (value != null) {
                zBooleanValue = value.booleanValue();
            } else {
                zBooleanValue = false;
            }
            Boolean value2 = ((FeedItemFragmentVM) ((Ref.ObjectRef) aObserverS397S0200000_33.l1).element).U.getValue();
            if (value2 != null) {
                zBooleanValue2 = value2.booleanValue();
            }
            if (zBooleanValue && zBooleanValue2) {
                FeedBottomProgressPresenter feedBottomProgressPresenter = (FeedBottomProgressPresenter) aObserverS397S0200000_33.l0;
                feedBottomProgressPresenter.y.LIZ(feedBottomProgressPresenter.LJJIJLIJ(), new RunnableC1669690tRU(feedBottomProgressPresenter));
            }
        }
    }

    public static final void onChanged$6(AObserverS397S0200000_33 aObserverS397S0200000_33, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[FeedStickerPresenter.kt observeVM] sticker position, pageSelectedLiveData, 不延迟 flash text=");
        StickerUtils stickerUtils = StickerUtils.INSTANCE;
        Aweme aweme = ((FeedStickerPresenter) aObserverS397S0200000_33.l0).f;
        stickerUtils.getClass();
        sb.append(StickerUtils.LIZIZ(aweme));
        sb.append(", hashtag text=");
        sb.append(StickerUtils.LJFF(((FeedStickerPresenter) aObserverS397S0200000_33.l0).f));
        ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb));
        CJPayKotlinExtensionsKt.postDelaySafely(((Fragment) aObserverS397S0200000_33.l1).getContext(), new ALambdaS144S0110000_33((FeedStickerPresenter) aObserverS397S0200000_33.l0, zBooleanValue, 4), 500L);
    }

    public static final void onChanged$12(AObserverS397S0200000_33 aObserverS397S0200000_33, Object obj) {
        boolean zLJIIJJI;
        C1656400t63 c1656400t63 = (C1656400t63) aObserverS397S0200000_33.l0;
        IXrtcProxyService iXrtcProxyService = (IXrtcProxyService) aObserverS397S0200000_33.l1;
        Triple triple = (Triple) obj;
        c1656400t63.getClass();
        if (iXrtcProxyService != null && ((Boolean) AVFeedShareCoPlaySpeedFix.LIZ.getValue()).booleanValue()) {
            zLJIIJJI = iXrtcProxyService.LJIIJJI();
        } else {
            zLJIIJJI = false;
        }
        if (triple != null) {
            VideoItemParams videoItemParams = c1656400t63.videoItemParams;
            if (videoItemParams != null && videoItemParams.getAweme() != null && TextUtils.equals((CharSequence) triple.getFirst(), c1656400t63.videoItemParams.getAweme().getAid()) && (TextUtils.equals(c1656400t63.videoItemParams.getEventType(), (CharSequence) triple.getSecond()) || zLJIIJJI)) {
                VideoSpeedService.LJIIL().LIZIZ(c1656400t63.qContext.activity(), c1656400t63.videoItemParams.getAweme(), c1656400t63.videoItemParams.getEventType(), c1656400t63.videoItemParams.LJJ().getPreviousPage(), c1656400t63.videoItemParams.LJJ().getFrom(), c1656400t63.videoItemParams.LJJ().getTabName(), ((Float) triple.getThird()).floatValue());
                C1240960iHz c1240960iHz = C1240960iHz.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("set player speed: ");
                sb.append(triple.getThird());
                c1240960iHz.i("FeedPlayCommonPresenter", StringBuilderCache.release(sb));
                c1656400t63.D0(((Float) triple.getThird()).floatValue());
                C2055107uc c2055107uc = c1656400t63.o;
                if (c2055107uc != null) {
                    c2055107uc.LIZIZ(((Float) triple.getThird()).floatValue());
                }
            }
        } else {
            c1656400t63.D0(1.0f);
            C2055107uc c2055107uc2 = c1656400t63.o;
            if (c2055107uc2 != null) {
                c2055107uc2.LIZIZ(1.0f);
            }
        }
        if (FullScenePlaySpeedInheritOpt.LIZ() && triple != null) {
            C780150UcE c780150UcE = new C780150UcE((String) triple.getFirst(), (String) triple.getSecond(), (Float) triple.getThird());
            Fragment fragment = c1656400t63.d;
            if (fragment instanceof C1B2O) {
                if (Objects.equals(((C1B2O) fragment).getEventType(), triple.getSecond())) {
                    for (WeakReference<Fragment> weakReference : C1656400t63.q.keySet()) {
                        if (weakReference.get() == c1656400t63.d) {
                            C1656400t63.q.put(weakReference, c780150UcE);
                            C1656400t63.r.put(weakReference, Boolean.TRUE);
                            return;
                        }
                    }
                } else {
                    return;
                }
            } else {
                for (WeakReference<Fragment> weakReference2 : C1656400t63.q.keySet()) {
                    if (weakReference2.get() == c1656400t63.d) {
                        C1656400t63.q.put(weakReference2, c780150UcE);
                        C1656400t63.r.put(weakReference2, Boolean.TRUE);
                        return;
                    }
                }
            }
            WeakReference<Fragment> weakReference3 = new WeakReference<>(c1656400t63.d);
            C1656400t63.q.put(weakReference3, c780150UcE);
            C1656400t63.r.put(weakReference3, Boolean.TRUE);
        }
    }

    public AObserverS397S0200000_33(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
