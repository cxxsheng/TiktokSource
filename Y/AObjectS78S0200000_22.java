package Y;

import X.AbstractC21647719h2;
import X.AbstractC904960ZVj;
import X.C04YG;
import X.C0ZS3;
import X.C146D;
import X.C1690660tzJ;
import X.C789810Uro;
import X.C920920Zxn;
import X.InterfaceC1162704Zy;
import android.util.TypedValue;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.chatroom.room.LiveZygoteEventHub;
import com.bytedance.android.livesdk.chatroom.room.core.task.EnterRoomTaskV1;
import com.bytedance.android.livesdk.chatroom.ui.CameraTransitionViewHolder;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.statehandler.PlayingStateHandler;
import com.bytedance.android.livesdk.player.surfacecontrol.SurfaceControlRenderManager;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.livesdk.experiment.LivePreviewSurfaceViewRecoveryTimeAdd;
import com.bytedance.livesdk.preview.widgets.AbsPlayerWidget;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ad.feed.egg.FeedCNYLikeEggComponent;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWords;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWordsParams;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.discover.model.suggest.WordsExtraInfo;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.header.RelatedSearchAdCommentHeaderView;
import com.ss.android.ugc.aweme.hotspot.quick.presenter.HotSpotVideoNumPresenter;
import com.ss.android.ugc.aweme.hotspot.ui.indicator.HotSpotVideoNumIndicatorView;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS92S0110000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes16.dex */
public class AObjectS78S0200000_22 implements Observer {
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
        }
    }

    public static final void onChanged$1(AObjectS78S0200000_22 aObjectS78S0200000_22, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((C789810Uro) aObjectS78S0200000_22.l0).LJIIJ = "mini_game_click";
            ((C920920Zxn) aObjectS78S0200000_22.l1).LJIILJJIL();
            ((C789810Uro) aObjectS78S0200000_22.l0).LJIIJ = "mini_game_return";
        }
    }

    public static final void onChanged$5(AObjectS78S0200000_22 aObjectS78S0200000_22, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            ((PlayingStateHandler) aObjectS78S0200000_22.l0).LIZIZ((LiveRequest) aObjectS78S0200000_22.l1);
        }
    }

    public static final void onChanged$8(AObjectS78S0200000_22 aObjectS78S0200000_22, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.FALSE) && CommonAdDataBaseUtils.LJJJ(((C146D) aObjectS78S0200000_22.l0).getAweme())) {
            ((FeedCNYLikeEggComponent) aObjectS78S0200000_22.l1).LJJLIIIJLLLLLLLZ();
        }
    }

    public static final void onChanged$12(AObjectS78S0200000_22 aObjectS78S0200000_22, Object obj) {
        C0ZS3 c0zs3 = (C0ZS3) aObjectS78S0200000_22.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("首帧状态回调：");
        sb.append(obj);
        c0zs3.LIZJ(StringBuilderCache.release(sb), new Pair[0]);
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((Function0) aObjectS78S0200000_22.l1).invoke();
        }
    }

    public static final void onChanged$2(AObjectS78S0200000_22 aObjectS78S0200000_22, Object obj) {
        LiveZygoteEventHub liveZygoteEventHub;
        MutableLiveData<Integer> mutableLiveData;
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 2) {
            ((EnterRoomTaskV1) aObjectS78S0200000_22.l0).LJ();
            AbstractC904960ZVj abstractC904960ZVj = ((EnterRoomTaskV1) aObjectS78S0200000_22.l0).b;
            if (abstractC904960ZVj != null && (liveZygoteEventHub = abstractC904960ZVj.LJ) != null && (mutableLiveData = liveZygoteEventHub.LJJII) != null) {
                mutableLiveData.removeObservers((LifecycleOwner) aObjectS78S0200000_22.l1);
            }
        }
    }

    public static final void onChanged$3(AObjectS78S0200000_22 aObjectS78S0200000_22, Object obj) {
        PadOrientation value;
        InterfaceC1162704Zy<PadOrientation> interfaceC1162704ZyMm1;
        VideoViewParams videoViewParams = (VideoViewParams) obj;
        if (PadConfigUtils.LIZJ()) {
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, (DataCenter) aObjectS78S0200000_22.l0, 0L, 2);
            if (roomContextLIZLLL != null && (interfaceC1162704ZyMm1 = roomContextLIZLLL.mm1()) != null) {
                value = interfaceC1162704ZyMm1.getValue();
            } else {
                value = null;
            }
            if (value == PadOrientation.LANDSCAPE || OrientationUtils.LJIIL()) {
                return;
            }
        }
        CameraTransitionViewHolder cameraTransitionViewHolder = (CameraTransitionViewHolder) aObjectS78S0200000_22.l1;
        if (!cameraTransitionViewHolder.LJ || videoViewParams == null) {
            return;
        }
        cameraTransitionViewHolder.LIZJ(videoViewParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$4(Y.AObjectS78S0200000_22 r2, java.lang.Object r3) {
        /*
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            java.lang.Object r0 = r2.l0
            com.bytedance.android.livesdk.floatview.VideoFloatWindowView r0 = (com.bytedance.android.livesdk.floatview.VideoFloatWindowView) r0
            com.bytedance.android.livesdkapi.model.InnerContextEntity r0 = r0.l
            if (r0 == 0) goto L29
            com.bytedance.android.livesdkapi.model.InnerContextEntity$InnerFloatExtra r0 = r0.LJFF
            if (r0 == 0) goto L29
            boolean r0 = r0.getMute()
            r1 = 1
            if (r0 != r1) goto L29
        L15:
            if (r3 == 0) goto L28
            boolean r0 = r3.booleanValue()
            if (r0 == 0) goto L28
            if (r1 == 0) goto L28
            java.lang.Object r1 = r2.l1
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r1 = (com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient) r1
            java.lang.String r0 = "VideoFloatWindowView.playing"
            r1.mute(r0)
        L28:
            return
        L29:
            r1 = 0
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS78S0200000_22.onChanged$4(Y.AObjectS78S0200000_22, java.lang.Object):void");
    }

    public static final void onChanged$7(AObjectS78S0200000_22 aObjectS78S0200000_22, Object obj) {
        if (((Boolean) obj).booleanValue() && ((Boolean) LivePreviewSurfaceViewRecoveryTimeAdd.LIZ.getValue()).booleanValue() && Intrinsics.areEqual(((IRoomEventHub) aObjectS78S0200000_22.l0).getFirstFrame().getValue(), Boolean.TRUE)) {
            ((AbsPlayerWidget) aObjectS78S0200000_22.l1).Z7("playResume", false);
        }
    }

    public static final void onChanged$11(AObjectS78S0200000_22 aObjectS78S0200000_22, Object obj) {
        long j;
        Boolean bool = (Boolean) obj;
        HotSpotVideoNumPresenter hotSpotVideoNumPresenter = (HotSpotVideoNumPresenter) aObjectS78S0200000_22.l0;
        Intrinsics.checkNotNull(bool);
        boolean zBooleanValue = bool.booleanValue();
        HotSpotVideoNumIndicatorView hotSpotVideoNumIndicatorView = (HotSpotVideoNumIndicatorView) aObjectS78S0200000_22.l1;
        Disposable disposable = hotSpotVideoNumPresenter.d;
        if (disposable != null) {
            disposable.dispose();
        }
        Observable observableJust = Observable.just("");
        if (zBooleanValue) {
            j = 500;
        } else {
            j = 0;
        }
        hotSpotVideoNumPresenter.d = observableJust.delay(j, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS92S0110000_22(hotSpotVideoNumIndicatorView, zBooleanValue, 6), 219));
    }

    public static final void onChanged$6(AObjectS78S0200000_22 aObjectS78S0200000_22, Object obj) {
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> surfaceReadyFirstFrameRender;
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            LivePlayerClient livePlayerClient = ((SurfaceControlRenderManager) aObjectS78S0200000_22.l0).a.get();
            if (livePlayerClient != null && (eventHub = livePlayerClient.getEventHub()) != null && (surfaceReadyFirstFrameRender = eventHub.getSurfaceReadyFirstFrameRender()) != null) {
                surfaceReadyFirstFrameRender.removeObserver(aObjectS78S0200000_22);
            }
            if (((SurfaceControlRenderManager) aObjectS78S0200000_22.l0).d.LJII()) {
                if (((SurfaceControlRenderManager.NormalSurfaceSmoothSolution) aObjectS78S0200000_22.l1).LIZ != null) {
                    SurfaceControlRenderManager.NormalSurfaceSmoothSolution normalSurfaceSmoothSolution = (SurfaceControlRenderManager.NormalSurfaceSmoothSolution) aObjectS78S0200000_22.l1;
                    SurfaceControlRenderManager surfaceControlRenderManager = (SurfaceControlRenderManager) aObjectS78S0200000_22.l0;
                    normalSurfaceSmoothSolution.LIZJ = normalSurfaceSmoothSolution.LIZIZ;
                    surfaceControlRenderManager.LJIILIIL("after first frame doubleRender try release");
                    return;
                }
                return;
            }
            ((SurfaceControlRenderManager.NormalSurfaceSmoothSolution) aObjectS78S0200000_22.l1).LIZIZ.run();
        }
    }

    public static final void onChanged$10(AObjectS78S0200000_22 aObjectS78S0200000_22, Object obj) {
        TypeWords typeWords;
        String word;
        String groupId;
        String string;
        String type;
        Word word2;
        Long creativeId;
        TypeWordsParams typeWordsParamsLIZ;
        WordsExtraInfo wordsExtraInfo;
        List<Word> listLIZLLL;
        Word word3;
        String id = null;
        if (obj instanceof TypeWords) {
            typeWords = (TypeWords) obj;
        } else {
            typeWords = null;
        }
        RelatedSearchAdCommentHeaderView relatedSearchAdCommentHeaderView = (RelatedSearchAdCommentHeaderView) aObjectS78S0200000_22.l0;
        if (typeWords != null && (listLIZLLL = typeWords.LIZLLL()) != null && (word3 = (Word) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZLLL)) != null) {
            word = word3.getWord();
        } else {
            word = null;
        }
        relatedSearchAdCommentHeaderView.j = word;
        if (typeWords != null && (typeWordsParamsLIZ = typeWords.LIZ()) != null && (wordsExtraInfo = typeWordsParamsLIZ.getWordsExtraInfo()) != null) {
            groupId = wordsExtraInfo.getGroupId();
        } else {
            groupId = null;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(((RelatedSearchAdCommentHeaderView) aObjectS78S0200000_22.l0).LIZLLL());
        if (awemeRawAdLIZIZ != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
            string = creativeId.toString();
        } else {
            string = null;
        }
        if (!Intrinsics.areEqual(groupId, string)) {
            return;
        }
        if (typeWords != null) {
            type = typeWords.getType();
        } else {
            type = null;
        }
        if (Intrinsics.areEqual(type, "comment_top") && StringExtKt.isNotNullOrEmpty(((RelatedSearchAdCommentHeaderView) aObjectS78S0200000_22.l0).j)) {
            RelatedSearchAdCommentHeaderView relatedSearchAdCommentHeaderView2 = (RelatedSearchAdCommentHeaderView) aObjectS78S0200000_22.l0;
            List<Word> listLIZLLL2 = typeWords.LIZLLL();
            if (listLIZLLL2 != null && (word2 = (Word) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZLLL2)) != null) {
                id = word2.getId();
            }
            relatedSearchAdCommentHeaderView2.k = id;
            ((DuxTextView) aObjectS78S0200000_22.l1).setText(((RelatedSearchAdCommentHeaderView) aObjectS78S0200000_22.l0).j);
            RelatedSearchAdCommentHeaderView relatedSearchAdCommentHeaderView3 = (RelatedSearchAdCommentHeaderView) aObjectS78S0200000_22.l0;
            if (!relatedSearchAdCommentHeaderView3.l) {
                relatedSearchAdCommentHeaderView3.LJJIFFI("trending_words_show");
                ((RelatedSearchAdCommentHeaderView) aObjectS78S0200000_22.l0).l = true;
            }
            ((RelatedSearchAdCommentHeaderView) aObjectS78S0200000_22.l0).LJJI().setVisibility(0);
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            if (commentServiceLLLL != null) {
                commentServiceLLLL.LLJJL();
                ViewGroup.LayoutParams layoutParams = ((RelatedSearchAdCommentHeaderView) aObjectS78S0200000_22.l0).LJJI().getLayoutParams();
                layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 42, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((RelatedSearchAdCommentHeaderView) aObjectS78S0200000_22.l0).LJJI(), layoutParams);
            }
        }
        ViewGroup.LayoutParams layoutParams2 = ((RelatedSearchAdCommentHeaderView) aObjectS78S0200000_22.l0).LJJI().getLayoutParams();
        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = UnitUtils.dp2px(12);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((RelatedSearchAdCommentHeaderView) aObjectS78S0200000_22.l0).LJJI(), layoutParams2);
        }
    }

    public static final void onChanged$9(AObjectS78S0200000_22 aObjectS78S0200000_22, Object obj) {
        String pagerNameByIndex;
        String canonicalName;
        String pagerNameByIndex2;
        Integer num = (Integer) obj;
        if (num != null) {
            AbstractC21647719h2 abstractC21647719h2 = (AbstractC21647719h2) aObjectS78S0200000_22.l0;
            AbsFeedComponent absFeedComponent = (AbsFeedComponent) aObjectS78S0200000_22.l1;
            int iIntValue = num.intValue();
            String canonicalName2 = null;
            if (abstractC21647719h2 != null) {
                pagerNameByIndex = abstractC21647719h2.getPagerNameByIndex(iIntValue);
            } else {
                pagerNameByIndex = null;
            }
            if (StringsKt__StringsJVMKt.equals(pagerNameByIndex, "page_feed", true)) {
                Fragment fragmentLJJLJ = absFeedComponent.LJJLJ(abstractC21647719h2, iIntValue);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("slide to feed, currentFeedFragment(");
                if (fragmentLJJLJ != null) {
                    canonicalName = fragmentLJJLJ.getClass().getCanonicalName();
                } else {
                    canonicalName = null;
                }
                sb.append(canonicalName);
                sb.append(") mVisible(");
                sb.append(absFeedComponent.h);
                sb.append(')');
                StringBuilderCache.release(sb);
                if (Intrinsics.areEqual(fragmentLJJLJ, absFeedComponent.a.getFragmentP()) && !absFeedComponent.h) {
                    if (abstractC21647719h2 != null) {
                        pagerNameByIndex2 = abstractC21647719h2.getPagerNameByIndex(absFeedComponent.g);
                    } else {
                        pagerNameByIndex2 = null;
                    }
                    if (StringsKt__StringsJVMKt.equals$default(pagerNameByIndex2, "page_profile", false, 2, null)) {
                        absFeedComponent.handleResumeP(new C1690660tzJ(2, 2, 0));
                    } else if (StringsKt__StringsJVMKt.equals$default(pagerNameByIndex2, "page_side_bar", false, 2, null)) {
                        absFeedComponent.handleResumeP(new C1690660tzJ(6, 2, 0));
                    }
                }
            } else if (StringsKt__StringsJVMKt.equals(pagerNameByIndex, "page_profile", true)) {
                Fragment fragmentLJJLJ2 = absFeedComponent.LJJLJ(abstractC21647719h2, absFeedComponent.g);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("slide to profile, currentFeedFragment(");
                if (fragmentLJJLJ2 != null) {
                    canonicalName2 = fragmentLJJLJ2.getClass().getCanonicalName();
                }
                sb2.append(canonicalName2);
                sb2.append(") mVisible(");
                sb2.append(absFeedComponent.h);
                sb2.append(')');
                StringBuilderCache.release(sb2);
                if (Intrinsics.areEqual(fragmentLJJLJ2, absFeedComponent.a.getFragmentP()) && absFeedComponent.h) {
                    absFeedComponent.handlePauseP(new C1690660tzJ(2, 2, 0));
                }
            } else if (StringsKt__StringsJVMKt.equals(pagerNameByIndex, "page_side_bar", true)) {
                Fragment fragmentLJJLJ3 = absFeedComponent.LJJLJ(abstractC21647719h2, absFeedComponent.g);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("slide to side_bar, currentFeedFragment(");
                if (fragmentLJJLJ3 != null) {
                    canonicalName2 = fragmentLJJLJ3.getClass().getCanonicalName();
                }
                sb3.append(canonicalName2);
                sb3.append(") mVisible(");
                sb3.append(absFeedComponent.h);
                sb3.append(')');
                StringBuilderCache.release(sb3);
                if (Intrinsics.areEqual(fragmentLJJLJ3, absFeedComponent.a.getFragmentP()) && absFeedComponent.h) {
                    absFeedComponent.handlePauseP(new C1690660tzJ(6, 2, 0));
                }
            }
            absFeedComponent.g = iIntValue;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:239:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x055c  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x055e  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0561 A[PHI: r8
      0x0561: PHI (r8v1 com.bytedance.android.livesdkapi.model.ParseSeiData) = (r8v0 com.bytedance.android.livesdkapi.model.ParseSeiData), (r8v10 com.bytedance.android.livesdkapi.model.ParseSeiData) binds: [B:231:0x04b2, B:235:0x04bc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:308:0x05d9  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b5  */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v2, types: [org.json.JSONObject] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$0(Y.AObjectS78S0200000_22 r19, java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 1505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS78S0200000_22.onChanged$0(Y.AObjectS78S0200000_22, java.lang.Object):void");
    }

    public AObjectS78S0200000_22(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
