package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.dsp.bridge.music.chart.ChartAwemeModel;
import com.ss.android.ugc.aweme.dsp.bridge.music.chart.ChartMusicModel;
import com.ss.android.ugc.aweme.dsp.bridge.music.chart.ChartResultModel;
import com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartManager;
import com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartResult;
import com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartSessionCache;
import com.ss.android.ugc.aweme.music.model.PromotedMusicTagStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EDq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2281991EDq extends AbstractC2282051EDw {
    public final void LIZIZ(String str, InterfaceC2282041EDv interfaceC2282041EDv, final CompletionBlock<InterfaceC2282021EDt> completionBlock) {
        MusicChartResult musicChartResult;
        Unit unitLJIIJJI;
        InterfaceC2282031EDu requestData = interfaceC2282041EDv.getRequestData();
        if (requestData != null) {
            MusicChartManager musicChartManager = MusicChartManager.LIZ;
            String sessionId = interfaceC2282041EDv.getSessionId();
            String chartId = requestData.getChartId();
            String musicId = requestData.getMusicId();
            C2197621Asv c2197621Asv = new C2197621Asv(chartId, requestData.getItemCount().intValue(), musicId, requestData.getVersion(), requestData.getContainsMusic(), null, 96);
            InterfaceC2281961EDn interfaceC2281961EDn = new InterfaceC2281961EDn() { // from class: X.1EDo
                @Override // X.InterfaceC2281931EDk
                public final void onLoadMore(MusicChartResult<ChartResultModel> musicChartResult2) {
                    ChartMusicModel cacheMusic;
                    List<ChartAwemeModel> cacheList;
                    Boolean hasMore;
                    String version;
                    MusicChartResult<ChartResultModel> result = musicChartResult2;
                    Intrinsics.checkNotNullParameter(result, "result");
                    if (result.LIZ()) {
                        CompletionBlock<InterfaceC2282021EDt> completionBlock2 = completionBlock;
                        C2281991EDq c2281991EDq = this;
                        ChartResultModel chartResultModel = result.LIZIZ;
                        if (chartResultModel != null) {
                            cacheMusic = chartResultModel.getCacheMusic();
                        } else {
                            cacheMusic = null;
                        }
                        ChartResultModel chartResultModel2 = result.LIZIZ;
                        if (chartResultModel2 != null) {
                            cacheList = chartResultModel2.getCacheList();
                        } else {
                            cacheList = null;
                        }
                        ChartResultModel chartResultModel3 = result.LIZIZ;
                        if (chartResultModel3 != null) {
                            hasMore = chartResultModel3.getHasMore();
                        } else {
                            hasMore = null;
                        }
                        ChartResultModel chartResultModel4 = result.LIZIZ;
                        if (chartResultModel4 != null) {
                            version = chartResultModel4.getVersion();
                        } else {
                            version = null;
                        }
                        c2281991EDq.getClass();
                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock2, C2281991EDq.LIZ(cacheMusic, cacheList, hasMore, version), null, 2, null);
                        return;
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(completionBlock, result.LIZ.getCode(), result.LIZ.getMsg(), null, 4, null);
                }
            };
            synchronized (musicChartManager) {
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                MusicChartManager.LJIILLIIL();
                if (MusicChartManager.LIZJ(sessionId, c2197621Asv, true).LJIIIIZZ(c2197621Asv, 0, interfaceC2281961EDn)) {
                    musicChartResult = new MusicChartResult(MusicChartResult.ResultMsg.SUCCESS, null);
                } else {
                    musicChartResult = new MusicChartResult(MusicChartResult.ResultMsg.CACHE_IS_REMOVING, null);
                }
            }
            if (!musicChartResult.LIZ()) {
                CompletionBlock.DefaultImpls.onFailure$default(completionBlock, musicChartResult.LIZ.getCode(), musicChartResult.LIZ.getMsg(), null, 4, null);
                unitLJIIJJI = Unit.INSTANCE;
            } else {
                unitLJIIJJI = musicChartManager.LJIIJJI(interfaceC2282041EDv.getSessionId(), str);
            }
            if (unitLJIIJJI != null) {
                return;
            }
        }
        MusicChartResult.ResultMsg resultMsg = MusicChartResult.ResultMsg.INVALID_ARG;
        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, resultMsg.getCode(), resultMsg.getMsg(), null, 4, null);
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        String musicId;
        ChartMusicModel chartMusicModelLJFF;
        InterfaceC2282041EDv params = (InterfaceC2282041EDv) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("jsb_");
        sb.append(bridgeContext.getContainerID());
        String strRelease = StringBuilderCache.release(sb);
        Number action = params.getAction();
        if (Intrinsics.areEqual((Object) action, (Object) 0)) {
            InterfaceC2282031EDu requestData = params.getRequestData();
            if (requestData != null && (musicId = requestData.getMusicId()) != null) {
                MusicChartManager musicChartManager = MusicChartManager.LIZ;
                MusicChartResult<C2281901EDh> musicChartResultLIZLLL = musicChartManager.LIZLLL(params.getSessionId(), musicId);
                if (musicChartResultLIZLLL.LIZIZ == null) {
                    callback.onSuccess(LIZ(null, null, null, null), musicChartResultLIZLLL.LIZ.getMsg());
                    return;
                }
                String sessionId = params.getSessionId();
                synchronized (musicChartManager) {
                    Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                    MusicChartSessionCache musicChartSessionCacheLIZIZ = MusicChartManager.LIZIZ(sessionId, musicId);
                    if (musicChartSessionCacheLIZIZ != null) {
                        chartMusicModelLJFF = musicChartSessionCacheLIZIZ.LJFF();
                    } else {
                        chartMusicModelLJFF = null;
                    }
                }
                List<ChartAwemeModel> listLIZ = musicChartManager.LIZ(params.getSessionId(), musicId);
                String strLJII = musicChartManager.LJII(params.getSessionId());
                musicChartManager.LJIIJJI(params.getSessionId(), strRelease);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, LIZ(chartMusicModelLJFF, listLIZ, Boolean.valueOf(musicChartResultLIZLLL.LIZIZ.LIZJ), strLJII), null, 2, null);
                return;
            }
            MusicChartResult.ResultMsg resultMsg = MusicChartResult.ResultMsg.INVALID_ARG;
            CompletionBlock.DefaultImpls.onFailure$default(callback, resultMsg.getCode(), resultMsg.getMsg(), null, 4, null);
            return;
        }
        if (Intrinsics.areEqual((Object) action, (Object) 1)) {
            LIZIZ(strRelease, params, callback);
            return;
        }
        if (!Intrinsics.areEqual((Object) action, (Object) 2)) {
            return;
        }
        MusicChartManager musicChartManager2 = MusicChartManager.LIZ;
        musicChartManager2.LJIIL(params.getSessionId(), strRelease);
        MusicChartResult<Object> musicChartResultLJIILL = musicChartManager2.LJIILL(params.getSessionId());
        if (musicChartResultLJIILL.LIZ()) {
            CompletionBlock.DefaultImpls.onSuccess$default(callback, LIZ(null, null, null, null), null, 2, null);
        } else {
            CompletionBlock.DefaultImpls.onFailure$default(callback, musicChartResultLJIILL.LIZ.getCode(), musicChartResultLJIILL.LIZ.getMsg(), null, 4, null);
        }
    }

    public static InterfaceC2282021EDt LIZ(ChartMusicModel chartMusicModel, List list, Boolean bool, String str) {
        InterfaceC2282061EDx interfaceC2282061EDx;
        String author;
        String title;
        String coverUrl;
        int useCount;
        String playUrl;
        Boolean boolIsCollected;
        String authorId;
        String schemaUrl;
        String str2;
        String str3;
        Float fValueOf;
        String metaSongIdStr;
        String activityId;
        UrlModel tagUrlDark;
        List<String> urlList;
        UrlModel tagUrlLight;
        List<String> urlList2;
        ArrayList arrayList = null;
        if (chartMusicModel != null && chartMusicModel.getPromoteTagInfo() != null) {
            interfaceC2282061EDx = (InterfaceC2282061EDx) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC2282061EDx.class);
            PromotedMusicTagStruct promoteTagInfo = chartMusicModel.getPromoteTagInfo();
            if (promoteTagInfo == null || (schemaUrl = promoteTagInfo.getSchemaUrl()) == null) {
                schemaUrl = "";
            }
            interfaceC2282061EDx.setSchemaUrl(schemaUrl);
            PromotedMusicTagStruct promoteTagInfo2 = chartMusicModel.getPromoteTagInfo();
            if (promoteTagInfo2 == null || (tagUrlLight = promoteTagInfo2.getTagUrlLight()) == null || (urlList2 = tagUrlLight.getUrlList()) == null || (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList2)) == null) {
                str2 = "";
            }
            interfaceC2282061EDx.setTagUrlLight(str2);
            PromotedMusicTagStruct promoteTagInfo3 = chartMusicModel.getPromoteTagInfo();
            if (promoteTagInfo3 == null || (tagUrlDark = promoteTagInfo3.getTagUrlDark()) == null || (urlList = tagUrlDark.getUrlList()) == null || (str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) == null) {
                str3 = "";
            }
            interfaceC2282061EDx.setTagUrlDark(str3);
            PromotedMusicTagStruct promoteTagInfo4 = chartMusicModel.getPromoteTagInfo();
            if (promoteTagInfo4 == null || (fValueOf = promoteTagInfo4.getAspectRatio()) == null) {
                fValueOf = Float.valueOf(-1.0f);
            }
            interfaceC2282061EDx.setAspectRatio(fValueOf);
            PromotedMusicTagStruct promoteTagInfo5 = chartMusicModel.getPromoteTagInfo();
            if (promoteTagInfo5 == null || (metaSongIdStr = promoteTagInfo5.getMetaSongIdStr()) == null) {
                metaSongIdStr = "";
            }
            interfaceC2282061EDx.setMetaSongID(metaSongIdStr);
            PromotedMusicTagStruct promoteTagInfo6 = chartMusicModel.getPromoteTagInfo();
            if (promoteTagInfo6 == null || (activityId = promoteTagInfo6.getActivityId()) == null) {
                activityId = "";
            }
            interfaceC2282061EDx.setActivityID(activityId);
        } else {
            interfaceC2282061EDx = null;
        }
        InterfaceC2282001EDr interfaceC2282001EDr = (InterfaceC2282001EDr) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC2282001EDr.class);
        if (chartMusicModel == null || (author = chartMusicModel.getAuthor()) == null) {
            author = "";
        }
        interfaceC2282001EDr.setAuthor(author);
        if (chartMusicModel == null || (title = chartMusicModel.getTitle()) == null) {
            title = "";
        }
        interfaceC2282001EDr.setTitle(title);
        if (chartMusicModel == null || (coverUrl = chartMusicModel.getCoverUrl()) == null) {
            coverUrl = "";
        }
        interfaceC2282001EDr.setCoverUrl(coverUrl);
        if (chartMusicModel == null || (useCount = chartMusicModel.getUseCount()) == null) {
            useCount = -1;
        }
        interfaceC2282001EDr.setUseCount(useCount);
        if (chartMusicModel == null || (playUrl = chartMusicModel.getPlayUrl()) == null) {
            playUrl = "";
        }
        interfaceC2282001EDr.setPlayUrl(playUrl);
        if (chartMusicModel == null || (boolIsCollected = chartMusicModel.isCollected()) == null) {
            boolIsCollected = Boolean.FALSE;
        }
        interfaceC2282001EDr.setCollected(boolIsCollected);
        if (chartMusicModel == null || (authorId = chartMusicModel.getAuthorId()) == null) {
            authorId = "";
        }
        interfaceC2282001EDr.setAuthorId(authorId);
        interfaceC2282001EDr.setPromoteTagInfo(interfaceC2282061EDx);
        if (list != null) {
            arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ChartAwemeModel chartAwemeModel = (ChartAwemeModel) it.next();
                if (arrayList != null) {
                    XBaseModel xBaseModelCreateModel = XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC2282011EDs.class);
                    InterfaceC2282011EDs interfaceC2282011EDs = (InterfaceC2282011EDs) xBaseModelCreateModel;
                    String awemeId = chartAwemeModel.getAwemeId();
                    if (awemeId == null) {
                        awemeId = "";
                    }
                    interfaceC2282011EDs.setAwemeId(awemeId);
                    String avatarUrl = chartAwemeModel.getAvatarUrl();
                    if (avatarUrl == null) {
                        avatarUrl = "";
                    }
                    interfaceC2282011EDs.setAvatarUrl(avatarUrl);
                    String coverUrl2 = chartAwemeModel.getCoverUrl();
                    if (coverUrl2 == null) {
                        coverUrl2 = "";
                    }
                    interfaceC2282011EDs.setCoverUrl(coverUrl2);
                    String nickName = chartAwemeModel.getNickName();
                    if (nickName == null) {
                        nickName = "";
                    }
                    interfaceC2282011EDs.setNickName(nickName);
                    String playUrl2 = chartAwemeModel.getPlayUrl();
                    if (playUrl2 == null) {
                        playUrl2 = "";
                    }
                    interfaceC2282011EDs.setPlayUrl(playUrl2);
                    String templateId = chartAwemeModel.getTemplateId();
                    if (templateId == null) {
                        templateId = "";
                    }
                    interfaceC2282011EDs.setTemplateId(templateId);
                    String diggCount = chartAwemeModel.getDiggCount();
                    if (diggCount == null) {
                        diggCount = "";
                    }
                    interfaceC2282011EDs.setDiggCount(diggCount);
                    arrayList.add(xBaseModelCreateModel);
                }
            }
        }
        InterfaceC2282021EDt interfaceC2282021EDt = (InterfaceC2282021EDt) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC2282021EDt.class);
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        interfaceC2282021EDt.setHasMore(bool);
        interfaceC2282021EDt.setMusic(interfaceC2282001EDr);
        interfaceC2282021EDt.setAwemeList(arrayList);
        if (str == null) {
            str = "";
        }
        interfaceC2282021EDt.setVersion(str);
        return interfaceC2282021EDt;
    }
}
