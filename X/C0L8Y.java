package X;

import X.C0L82;
import X.C0L8Y;
import X.C1748690vUu;
import X.C530350KkI;
import X.C542300L8n;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.external.IABTestService;
import com.ss.android.ugc.aweme.services.share_story.IShareStoryService;
import com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener;
import com.ss.android.ugc.aweme.services.share_story.new_arch.NonCompileShareTasker;
import com.ss.android.ugc.aweme.services.share_story.new_arch.ShareBizData;
import com.ss.android.ugc.aweme.services.share_story.new_arch.ShareDataInput;
import com.ss.android.ugc.aweme.services.share_story.services.IPublishNetService;
import com.ss.android.ugc.aweme.services.social.ISocialBrandService;
import com.ss.android.ugc.aweme.services.social.IVideoComposerService;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Mob;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesAweme;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.tools.external.forward.AwemeShareVideoComposerKt$composeAwemeShare$1$1;
import com.ss.android.ugc.aweme.tools.external.forward.VideoSharePresenter;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.base.TextExtra;
import com.ss.ugc.aweme.music.Music;
import com.ss.ugc.aweme.music.MusicApplyType;
import com.ss.ugc.aweme.music.MusicConfigStrategy;
import com.ss.ugc.aweme.music.MusicType;
import com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS0S1800100_12;
import kotlin.jvm.internal.ALambdaS31S0410000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS949S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0L8Y, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L8Y {
    public static final boolean LJFF(ShareVideoToStoryModel shareVideoToStoryModel) {
        String str;
        Map<String, String> publishTrackJson;
        Intrinsics.checkNotNullParameter(shareVideoToStoryModel, "<this>");
        BizData bizdata = shareVideoToStoryModel.getBizdata();
        if (bizdata != null && (publishTrackJson = bizdata.getPublishTrackJson()) != null) {
            str = publishTrackJson.get("is_share_from_comment");
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, ProfileManager.VERSION);
    }

    public static final String LIZJ(Map<String, String> map) throws JSONException {
        if (map != null && (!map.isEmpty())) {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }
        return "";
    }

    public static final String LJ(int i) {
        String str = String.format("#%02X%02X%02X%02X", Arrays.copyOf(new Object[]{Integer.valueOf((i >> 16) & 255), Integer.valueOf((i >> 8) & 255), Integer.valueOf(i & 255), 255}, 4));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final void LJII(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (!(ActivityStack.getValidTopActivity() instanceof AppMonitor.IHomeActivity)) {
                DmtToast.makeNeutralToast(context, ISocialBrandService.DefaultImpls.replaceBrand$default(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).socialBrandService(), "已转发到{social_brand}", (Map) null, 2, (Object) null)).show();
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext.for1.awe66", "sshtoa", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static final Aweme LIZLLL(ShareVideoToStoryModel shareVideoToStoryModel) {
        String str;
        Intrinsics.checkNotNullParameter(shareVideoToStoryModel, "shareVideoToStoryModel");
        Aweme aweme = new Aweme();
        Video video = new Video();
        VideoUrlModel videoUrlModel = new VideoUrlModel();
        videoUrlModel.setUrlList(shareVideoToStoryModel.getVideoUrlList());
        videoUrlModel.setSourceId(shareVideoToStoryModel.getShareFromKey());
        video.setPlayAddr(videoUrlModel);
        UrlModel urlModel = new UrlModel();
        urlModel.setUrlList(CollectionsKt__CollectionsKt.listOfNotNull(shareVideoToStoryModel.getCoverUrl()));
        video.setOriginCover(urlModel);
        video.setWidth((int) shareVideoToStoryModel.getWidth());
        video.setHeight((int) shareVideoToStoryModel.getHeight());
        video.setNeedSetCookie(false);
        aweme.setVideo(video);
        User user = new User();
        Map<String, String> extraInfo = shareVideoToStoryModel.getExtraInfo();
        String str2 = null;
        if (extraInfo != null) {
            str = extraInfo.get("authorUid");
        } else {
            str = null;
        }
        user.setUid(str);
        Map<String, String> extraInfo2 = shareVideoToStoryModel.getExtraInfo();
        if (extraInfo2 != null) {
            str2 = extraInfo2.get("secAuthorUid");
        }
        user.setSecUid(str2);
        aweme.setAuthor(user);
        aweme.setDesc(shareVideoToStoryModel.getTitle2());
        aweme.setAid(shareVideoToStoryModel.getShareFromKey());
        return aweme;
    }

    public static final ShareVideoToStoryModel LIZIZ(Aweme aweme, String str, boolean z, String str2) {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        String nickname;
        String nickname2;
        String str3;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String mid = null;
        ShareVideoToStoryModel shareVideoToStoryModel = new ShareVideoToStoryModel(new ArrayList(), new ArrayList(), "", "", "", "", 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, new LinkedHashMap(), new ArrayList(), null, null, null, null, null, null, null, null, null, null, new ArrayList(), null, null, null, null, new ArrayList(), null, null, null, null, null, null, null, null, null, null, null, new ArrayList(), new ArrayList(), null, new ArrayList(), null, null, null, new ArrayList(), null, null, null, null, null, null, new ArrayList());
        Video video = aweme.getVideo();
        if (video != null) {
            numValueOf = Integer.valueOf(video.getWidth());
        } else {
            numValueOf = null;
        }
        shareVideoToStoryModel.setWidth(C0G0D.LJI(numValueOf));
        Video video2 = aweme.getVideo();
        if (video2 != null) {
            numValueOf2 = Integer.valueOf(video2.getHeight());
        } else {
            numValueOf2 = null;
        }
        shareVideoToStoryModel.setHeight(C0G0D.LJI(numValueOf2));
        String aid = aweme.getAid();
        String str4 = "";
        if (aid == null) {
            aid = "";
        }
        shareVideoToStoryModel.setShareFromKey(aid);
        String str5 = ProfileManager.VERSION;
        shareVideoToStoryModel.setShareFromType(ProfileManager.VERSION);
        Video video3 = aweme.getVideo();
        if (video3 != null) {
            numValueOf3 = Integer.valueOf(video3.getDuration());
        } else {
            numValueOf3 = null;
        }
        shareVideoToStoryModel.setDuration(C0G0D.LJI(numValueOf3));
        User author = aweme.getAuthor();
        if (author == null || (nickname = author.getNickname()) == null) {
            nickname = "";
        }
        shareVideoToStoryModel.setRelatedReviewContent(nickname);
        StringBuilder sb = StringBuilderCache.get();
        sb.append('@');
        User author2 = aweme.getAuthor();
        if (author2 != null) {
            nickname2 = author2.getNickname();
        } else {
            nickname2 = null;
        }
        sb.append(nickname2);
        shareVideoToStoryModel.setTitle1(StringBuilderCache.release(sb));
        shareVideoToStoryModel.setTitle2(aweme.getDesc());
        shareVideoToStoryModel.setExtraInfo(new HashMap());
        Map<String, String> extraInfo = shareVideoToStoryModel.getExtraInfo();
        String secAuthorUid = aweme.getSecAuthorUid();
        if (secAuthorUid != null) {
            str4 = secAuthorUid;
        }
        extraInfo.put("secAuthorUid", str4);
        shareVideoToStoryModel.getExtraInfo().put("authorUid", aweme.getAuthorUid());
        shareVideoToStoryModel.getExtraInfo().put("creativeTime", String.valueOf(aweme.getCreateTime()));
        if (MemoriesAweme.Companion.isSubStory(aweme)) {
            shareVideoToStoryModel.setEnterFrom("flashback");
        }
        shareVideoToStoryModel.setShootEnterFrom(str);
        shareVideoToStoryModel.setEnterMethod(str2);
        shareVideoToStoryModel.setAsStory(Boolean.valueOf(z));
        BizData bizData = new BizData(null, null, new LinkedHashMap(), null, new LinkedHashMap(), null, null, null, null, null, null, null, null, new LinkedHashMap(), null, null, new ArrayList(), null, null, null, null, new LinkedHashMap(), null, null, null, null, null, null, null, null, null, null, null, null, null);
        Map<String, String> passThrough = bizData.getPassThrough();
        Object otherParam = aweme.getOtherParam("key_params_is_forward_origin");
        if (!(otherParam instanceof Boolean)) {
            otherParam = null;
        }
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(otherParam, bool)) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        passThrough.put("is_share_from_share", str3);
        Map<String, String> passThrough2 = bizData.getPassThrough();
        if (!C21629519e6.LJJJLL(aweme)) {
            str5 = "0";
        }
        passThrough2.put("is_from_slide", str5);
        shareVideoToStoryModel.setBizdata(bizData);
        if (C21629519e6.LJJJLL(aweme)) {
            Music music = new Music(MusicConfigStrategy.NoneMusic, null, null, null, null, null, MusicType.DEFAULT, null, null, null, null, null, null, null, MusicApplyType.MUSIC_APPLY_TYPE_DEFAULT);
            music.setStrategy(MusicConfigStrategy.Specify);
            com.ss.android.ugc.aweme.music.model.Music music2 = aweme.getMusic();
            if (music2 != null) {
                mid = music2.getMid();
            }
            music.setMusicId(mid);
            music.setLoop(bool);
            shareVideoToStoryModel.setMusic(music);
        }
        return shareVideoToStoryModel;
    }

    public static void LJI(final Context context, final Aweme aweme, final ShareVideoToStoryModel realShareVideoModel, final VideoShareToDailyListener callback, final String enterFrom, boolean z, int i) {
        String originUri;
        VideoUrlModel playAddr;
        final boolean z2 = z;
        final boolean z3 = false;
        if ((i & 256) != 0) {
            z2 = false;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(realShareVideoModel, "realShareVideoModel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (aweme != null) {
            Video video = aweme.getVideo();
            if (video != null && (playAddr = video.getPlayAddr()) != null) {
                originUri = playAddr.getOriginUri();
            } else {
                originUri = null;
            }
            if (!TextUtils.isEmpty(originUri)) {
                final IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
                if (iExternalService != null) {
                    iExternalService.asyncService("share_video", new SimpleServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.tools.external.forward.AwemeShareVideoComposerKt$shareVideoToCloudAndSilentPublish$1$1
                        @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                        public final void onLoad(AsyncAVService service, long j) {
                            Intrinsics.checkNotNullParameter(service, "service");
                            final IVideoComposerService iVideoComposerServiceVideoComposerService = iExternalService.videoComposerService();
                            final Context context2 = context;
                            final ShareVideoToStoryModel shareVideoToStoryModel = realShareVideoModel;
                            final Aweme aweme2 = aweme;
                            final VideoShareToDailyListener videoShareToDailyListener = callback;
                            final String str = enterFrom;
                            final boolean z4 = z3;
                            final IExternalService iExternalService2 = iExternalService;
                            final boolean z5 = z2;
                            C0L8Y.LIZ(context2, null, aweme2, videoShareToDailyListener, shareVideoToStoryModel, str, new Function1<VideoComposer, Unit>() { // from class: com.ss.android.ugc.aweme.tools.external.forward.AwemeShareVideoComposerKt$shareVideoToCloudAndSilentPublish$1$1$onLoad$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(VideoComposer videoComposer) {
                                    VideoComposer it = videoComposer;
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    it.setLandingBack(z4);
                                    it.setDisableSaveLocal(true);
                                    Mob mob = it.getMob();
                                    if (mob != null) {
                                        mob.setEnterFrom(str);
                                    }
                                    IVideoComposerService iVideoComposerService = iVideoComposerServiceVideoComposerService;
                                    Context context3 = context2;
                                    Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                                    iVideoComposerService.doCloudCompilerAndSilentPublish((Activity) context3, it, new AnonymousClass1(aweme2, shareVideoToStoryModel, context2, iExternalService2, it, videoShareToDailyListener, z5, null), new ALambdaS949S0100000_12(context2, 52));
                                    return Unit.INSTANCE;
                                }

                                @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.external.forward.AwemeShareVideoComposerKt$shareVideoToCloudAndSilentPublish$1$1$onLoad$1$1", f = "AwemeShareVideoComposer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                                /* renamed from: com.ss.android.ugc.aweme.tools.external.forward.AwemeShareVideoComposerKt$shareVideoToCloudAndSilentPublish$1$1$onLoad$1$1, reason: invalid class name */
                                public static final class AnonymousClass1 extends SuspendLambda implements Function2<Intent, Continuation<? super Boolean>, Object> {
                                    public final /* synthetic */ Aweme $aweme;
                                    public final /* synthetic */ VideoShareToDailyListener $callback;
                                    public final /* synthetic */ Context $context;
                                    public final /* synthetic */ IExternalService $externalService;
                                    public final /* synthetic */ boolean $isFromShareVideo;
                                    public final /* synthetic */ VideoComposer $it;
                                    public final /* synthetic */ ShareVideoToStoryModel $realShareVideoModel;
                                    public /* synthetic */ Object L$0;
                                    public int label;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    public AnonymousClass1(Aweme aweme, ShareVideoToStoryModel shareVideoToStoryModel, Context context, IExternalService iExternalService, VideoComposer videoComposer, VideoShareToDailyListener videoShareToDailyListener, boolean z, Continuation<? super AnonymousClass1> continuation) {
                                        super(2, continuation);
                                        this.$aweme = aweme;
                                        this.$realShareVideoModel = shareVideoToStoryModel;
                                        this.$context = context;
                                        this.$externalService = iExternalService;
                                        this.$it = videoComposer;
                                        this.$callback = videoShareToDailyListener;
                                        this.$isFromShareVideo = z;
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$aweme, this.$realShareVideoModel, this.$context, this.$externalService, this.$it, this.$callback, this.$isFromShareVideo, continuation);
                                        anonymousClass1.L$0 = obj;
                                        return anonymousClass1;
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Intent intent, Continuation<? super Boolean> continuation) {
                                        return ((BaseContinuationImpl) create(intent, continuation)).invokeSuspend(Unit.INSTANCE);
                                    }

                                    /* JADX WARN: Removed duplicated region for block: B:113:0x01e1  */
                                    /* JADX WARN: Removed duplicated region for block: B:114:0x01e3  */
                                    /* JADX WARN: Removed duplicated region for block: B:116:0x01e9  */
                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                        To view partially-correct add '--show-bad-code' argument
                                    */
                                    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                                        /*
                                            Method dump skipped, instructions count: 518
                                            To view this dump add '--comments-level debug' option
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.external.forward.AwemeShareVideoComposerKt$shareVideoToCloudAndSilentPublish$1$1$onLoad$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                                    }
                                }
                            }, false);
                        }
                    });
                    return;
                }
                return;
            }
        }
        C542250L8i.LIZJ(C542250L8i.LIZIZ(realShareVideoModel));
        callback.onAnyFail();
    }

    public static final void LJIIIIZZ(final Context context, Aweme awemeIn, AtomicBoolean canceled, final VideoShareToDailyListener callback, final String enterFrom, final String shareActionType, final boolean z) {
        final String str;
        boolean z2;
        UrlModel cover;
        List<String> urlList;
        IExternalService iExternalService;
        IABTestService iABTestServiceAbTestService;
        boolean z3;
        IShareStoryService iShareStoryServiceShareStoryService;
        IPublishNetService iPublishNetServicePublishNetService;
        NonCompileShareTasker nonCompileShareNet;
        UrlModel cover2;
        List<String> urlList2;
        IExternalService iExternalService2;
        IAVPublishService iAVPublishServicePublishService;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(awemeIn, "awemeIn");
        Intrinsics.checkNotNullParameter(canceled, "canceled");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(shareActionType, "shareActionType");
        final Aweme awemeLIZLLL = C1093580eSH.LIZIZ.getCommonService().LIZLLL(awemeIn);
        if (awemeLIZLLL == null) {
            return;
        }
        if (Intrinsics.areEqual("click", shareActionType)) {
            str = "click_share_button";
        } else if (Intrinsics.areEqual("press", shareActionType)) {
            str = "long_press";
        } else {
            str = shareActionType;
        }
        if (TextUtils.isEmpty(awemeLIZLLL.getAid())) {
            C542250L8i.LIZJ(false);
            callback.onAnyFail();
            return;
        }
        if (!C21629519e6.LJJJLL(awemeLIZLLL) && !C21629519e6.LJJJJZI(awemeLIZLLL)) {
            z2 = true;
        } else {
            z2 = false;
        }
        String str2 = null;
        if (z2 && C0L84.LIZ(awemeLIZLLL) && ABManager.getInstance().getBooleanValue(true, "creation_share_story_pre_publish", 31744, false) && (iExternalService = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class))) != null && (iABTestServiceAbTestService = iExternalService.abTestService()) != null && iABTestServiceAbTestService.shareStoryNewArchV2SupportNonCompile()) {
            ShareBizData shareBizData = new ShareBizData();
            shareBizData.setActionType(shareActionType);
            shareBizData.setEnterFrom(enterFrom);
            shareBizData.setEnterMethod(str);
            shareBizData.setStartTime(Long.valueOf(System.currentTimeMillis()));
            if ((ABManager.getInstance().getBooleanValue(true, "creation_share_story_pre_publish_degrade_enable", 31744, false) || ((iExternalService2 = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class))) != null && (iAVPublishServicePublishService = iExternalService2.publishService()) != null && iAVPublishServicePublishService.enablePreUpload())) && !ABManager.getInstance().getBooleanValue(true, "creation_share_story_pre_publish_degrade_enable_debug", 31744, false)) {
                z3 = true;
            } else {
                z3 = false;
            }
            IExternalService iExternalService3 = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
            if (iExternalService3 != null && (iShareStoryServiceShareStoryService = iExternalService3.shareStoryService()) != null && (iPublishNetServicePublishNetService = iShareStoryServiceShareStoryService.publishNetService()) != null && (nonCompileShareNet = iPublishNetServicePublishNetService.getNonCompileShareNet(new ShareDataInput(context, awemeLIZLLL, shareBizData, !z3, callback))) != null) {
                nonCompileShareNet.startPreWork();
                Video video = awemeLIZLLL.getVideo();
                if (video != null && (cover2 = video.getCover()) != null && (urlList2 = cover2.getUrlList()) != null) {
                    str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList2);
                }
                C20724215wT.LIZIZ(context, str2, MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", enterFrom)), new ALambdaS896S0100000_12(nonCompileShareNet, 1010));
                return;
            }
            return;
        }
        final String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Video video2 = awemeLIZLLL.getVideo();
        if (video2 != null && (cover = video2.getCover()) != null && (urlList = cover.getUrlList()) != null) {
            str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
        }
        C20724215wT.LIZIZ(context, str2, MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", enterFrom)), new Function1<C0L82, Unit>() { // from class: com.ss.android.ugc.aweme.tools.external.forward.AwemeShareVideoComposerKt$startShareVideo$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C0L82 c0l82) {
                Pair pair;
                C0L82 it = c0l82;
                Intrinsics.checkNotNullParameter(it, "it");
                Aweme aweme = awemeLIZLLL;
                String str3 = str;
                String shareActionType2 = shareActionType;
                String creationId = string;
                String str4 = it.LIZ;
                List<TextExtra> list = it.LIZIZ;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(shareActionType2, "shareActionType");
                Intrinsics.checkNotNullParameter(creationId, "creationId");
                ShareVideoToStoryModel shareVideoToStoryModelLIZIZ = C0L8Y.LIZIZ(aweme, str3, true, shareActionType2);
                if (shareVideoToStoryModelLIZIZ.getBizdata() == null) {
                    shareVideoToStoryModelLIZIZ.setBizdata(new BizData(null, null, new LinkedHashMap(), null, new LinkedHashMap(), null, null, null, null, null, null, null, null, new LinkedHashMap(), null, null, new ArrayList(), null, null, null, null, new LinkedHashMap(), null, null, null, null, null, null, null, null, null, null, null, null, null));
                }
                shareVideoToStoryModelLIZIZ.setPublishTitle(str4);
                if (list != null && C1748690vUu.LIZIZ(list)) {
                    shareVideoToStoryModelLIZIZ.setTextExtra(CollectionsKt___CollectionsKt.toMutableList((Collection) list));
                }
                BizData bizdata = shareVideoToStoryModelLIZIZ.getBizdata();
                if (bizdata != null) {
                    bizdata.setCreationId(creationId);
                }
                callback.onBeforeCompose(shareVideoToStoryModelLIZIZ);
                IExternalService iExternalService4 = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
                if (iExternalService4 != null) {
                    Aweme aweme2 = awemeLIZLLL;
                    Context context2 = context;
                    VideoShareToDailyListener videoShareToDailyListener = callback;
                    String str5 = enterFrom;
                    String str6 = str;
                    boolean z4 = z;
                    if (aweme2.getVideo() != null && (pair = TuplesKt.to(Float.valueOf(r11.getWidth()), Float.valueOf(r11.getHeight()))) != null) {
                        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new AwemeShareVideoComposerKt$startShareVideo$2$1$1(aweme2, shareVideoToStoryModelLIZIZ, iExternalService4, context2, pair, videoShareToDailyListener, str5, str6, z4, null), 3, null);
                    }
                }
                C0L8Y.LJII(context);
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LIZ(Context context, C542300L8n c542300L8n, Aweme aweme, VideoShareToDailyListener listener, ShareVideoToStoryModel shareVideoToStoryModel, String str, Function1 dataCallback, boolean z) {
        IShareStoryService iShareStoryServiceShareStoryService;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shareVideoToStoryModel, "shareVideoToStoryModel");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(dataCallback, "dataCallback");
        if (shareVideoToStoryModel.getContentModel() != null) {
            Pair pair = TuplesKt.to(Float.valueOf(shareVideoToStoryModel.getWidth()), Float.valueOf(shareVideoToStoryModel.getHeight()));
            IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
            if (iExternalService != null && (iShareStoryServiceShareStoryService = iExternalService.shareStoryService()) != null) {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new AwemeShareVideoComposerKt$composeAwemeShare$1$1(shareVideoToStoryModel, iShareStoryServiceShareStoryService, context, pair, "", aweme, listener, c542300L8n, str, dataCallback, z, null), 3, null);
                return;
            }
            return;
        }
        String title1 = shareVideoToStoryModel.getTitle1();
        if (title1 == null) {
            title1 = "";
        }
        new VideoSharePresenter(context, aweme, listener, c542300L8n, title1, str, new ALambdaS31S0410000_12(dataCallback, context, shareVideoToStoryModel, z, aweme, 1)).LJ(shareVideoToStoryModel.getEffectId(), shareVideoToStoryModel.getBackgroundImageUrlList(), shareVideoToStoryModel.getEffectStyleIndex(), shareVideoToStoryModel);
    }

    public static void LJIIIZ(final Context context, final ShareVideoToStoryModel shareVideoToStoryModel, final Aweme aweme, final AtomicBoolean canceled, final VideoShareToDailyListener callback, final String enterFrom, String str, final boolean z, final C542300L8n c542300L8n) {
        final Aweme awemeLIZLLL;
        final ShareVideoToStoryModel shareVideoToStoryModelLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(canceled, "canceled");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (shareVideoToStoryModel == null && aweme == null) {
            C0L97.LIZIZ(0, "start", enterFrom);
            C542250L8i.LIZJ(false);
            callback.onAnyFail();
            return;
        }
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).storyService().avPerformanceLog(0, "share_video_to_story", "click");
        if (aweme == null) {
            Intrinsics.checkNotNull(shareVideoToStoryModel);
            awemeLIZLLL = LIZLLL(shareVideoToStoryModel);
        } else {
            awemeLIZLLL = aweme;
        }
        if (shareVideoToStoryModel == null) {
            Intrinsics.checkNotNull(aweme);
            shareVideoToStoryModelLIZIZ = LIZIZ(aweme, enterFrom, true, str);
        } else {
            shareVideoToStoryModelLIZIZ = shareVideoToStoryModel;
        }
        Map<String, String> extraInfo = shareVideoToStoryModelLIZIZ.getExtraInfo();
        String enterFrom2 = shareVideoToStoryModelLIZIZ.getEnterFrom();
        if (!(true ^ TextUtils.isEmpty(enterFrom2)) || enterFrom2 == null) {
            enterFrom2 = enterFrom;
        }
        extraInfo.put("enter_from", enterFrom2);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService == null) {
            return;
        }
        iExternalService.asyncService("share_video", new SimpleServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.tools.external.forward.AwemeShareVideoComposerKt$getVideoShareComposer$2$1
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                IShareStoryService iShareStoryServiceShareStoryService;
                Intrinsics.checkNotNullParameter(service, "service");
                if (iExternalService.abTestService().enableComposerMigration()) {
                    IComposerService iComposerServiceComposerService = iExternalService.composerService();
                    Context context2 = context;
                    ShareVideoToStoryModel shareVideoToStoryModel2 = shareVideoToStoryModelLIZIZ;
                    Aweme aweme2 = awemeLIZLLL;
                    VideoShareToDailyListener listener = callback;
                    boolean z2 = z;
                    C542300L8n c542300L8n2 = c542300L8n;
                    String str2 = enterFrom;
                    ALambdaS0S1800100_12 aLambdaS0S1800100_12 = new ALambdaS0S1800100_12(canceled, jCurrentTimeMillis, iComposerServiceComposerService, context2, aweme, shareVideoToStoryModel2, shareVideoToStoryModel, (C530350KkI) null, str2, listener, 0);
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(shareVideoToStoryModel2, "shareVideoToStoryModel");
                    Intrinsics.checkNotNullParameter(aweme2, "aweme");
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    if (shareVideoToStoryModel2.getContentModel() != null) {
                        Pair pair = TuplesKt.to(Float.valueOf(shareVideoToStoryModel2.getWidth()), Float.valueOf(shareVideoToStoryModel2.getHeight()));
                        IExternalService iExternalService2 = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
                        if (iExternalService2 == null || (iShareStoryServiceShareStoryService = iExternalService2.shareStoryService()) == null) {
                            return;
                        }
                        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new AwemeShareVideoComposerKt$composeAwemeShareNew$1$1(shareVideoToStoryModel2, iShareStoryServiceShareStoryService, context2, pair, "", aweme2, listener, c542300L8n2, str2, aLambdaS0S1800100_12, z2, null), 3, null);
                        return;
                    }
                    String title1 = shareVideoToStoryModel2.getTitle1();
                    if (title1 == null) {
                        title1 = "";
                    }
                    new VideoSharePresenter(context2, aweme2, listener, c542300L8n2, title1, str2, new ALambdaS31S0410000_12(aLambdaS0S1800100_12, context2, shareVideoToStoryModel2, z2, aweme2, 3)).LJ(shareVideoToStoryModel2.getEffectId(), shareVideoToStoryModel2.getBackgroundImageUrlList(), shareVideoToStoryModel2.getEffectStyleIndex(), shareVideoToStoryModel2);
                    return;
                }
                IVideoComposerService iVideoComposerServiceVideoComposerService = iExternalService.videoComposerService();
                Context context3 = context;
                ShareVideoToStoryModel shareVideoToStoryModel3 = shareVideoToStoryModelLIZIZ;
                Aweme aweme3 = awemeLIZLLL;
                VideoShareToDailyListener videoShareToDailyListener = callback;
                boolean z3 = z;
                C542300L8n c542300L8n3 = c542300L8n;
                String str3 = enterFrom;
                C0L8Y.LIZ(context3, c542300L8n3, aweme3, videoShareToDailyListener, shareVideoToStoryModel3, str3, new ALambdaS0S1800100_12(canceled, jCurrentTimeMillis, iVideoComposerServiceVideoComposerService, context3, aweme, shareVideoToStoryModel3, shareVideoToStoryModel, (C530350KkI) null, str3, videoShareToDailyListener, 1), z3);
            }
        });
    }
}
