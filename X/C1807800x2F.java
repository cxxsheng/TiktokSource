package X;

import com.bytedance.bdp.app.miniapp.se.cpapi.handler.video.BdpPublishVideoConfig;
import com.bytedance.bdp.app.miniapp.se.video.CutTemplateIdUnavailableError;
import com.bytedance.bdp.app.miniapp.se.video.FileNotExistError;
import com.bytedance.bdp.app.miniapp.se.video.FileNotReadableError;
import com.bytedance.bdp.app.miniapp.se.video.FilePathIllegalError;
import com.bytedance.bdp.app.miniapp.se.video.HostNotLoginError;
import com.bytedance.bdp.app.miniapp.se.video.InvalidPoiInfoError;
import com.bytedance.bdp.app.miniapp.se.video.ParamSpuIdRequiredError;
import com.bytedance.bdp.app.miniapp.se.video.StickerIdAndCutTemplateIdBothExistError;
import com.bytedance.bdp.app.miniapp.se.video.StickerIdUnavailableError;
import com.bytedance.bdp.app.miniapp.se.video.SuperfluousPoiInfoError;
import com.bytedance.bdp.app.miniapp.se.video.VideoProcessCommonError;
import com.bytedance.bdp.app.miniapp.se.video.VideoProcessError;
import com.bytedance.bdp.app.miniapp.se.video.VideoProcessInternalError;
import com.bytedance.bdp.app.miniapp.se.video.VideoProcessPipeline;
import com.bytedance.bdp.app.miniapp.se.video.publish.VideoPublishRequester;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.VideoPublishCallbackData;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.VideoPublishInfo;
import com.bytedance.bdp.app.miniapp.se.video.publish.processor.VideoStickersMarkersProcessor;
import com.bytedance.bdp.app.miniapp.se.video.utils.CheckFilePathError;
import com.bytedance.bdp.app.miniapp.se.video.utils.FileUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS238S1100000_35;
import kotlin.jvm.internal.ALambdaS611S0200000_35;
import kotlin.jvm.internal.ALambdaS972S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0x2F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1807800x2F extends AbstractC1807980x2X {
    public final Gson LIZIZ;
    public final C1807780x2D LIZJ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void onCallbackData(ApiCallbackData apiCallbackData) {
        Intrinsics.checkNotNullParameter(apiCallbackData, "apiCallbackData");
        super.onCallbackData(apiCallbackData);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCallbackData: ");
        sb.append(apiCallbackData);
        BdpLogger.i("miniapp_video_process_VideoPublishApiHandler", StringBuilderCache.release(sb));
        LJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0x29] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0x2D] */
    public C1807800x2F(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZIZ = new Gson();
        BdpAppContext context = this.LIZ;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        this.LIZJ = new VideoProcessPipeline<VideoPublishInfo, VideoPublishCallbackData>(context, new InterfaceC1807920x2R<VideoPublishCallbackData>() { // from class: X.0x29
            @Override // X.InterfaceC1807920x2R
            public final void onCancel() {
                BdpLogger.i("miniapp_video_process_VideoPublishApiHandler", "onCancel");
                this.LIZ.callbackFailCancel();
            }

            @Override // X.InterfaceC1807920x2R
            public final void onSuccess() {
                BdpLogger.i("miniapp_video_process_VideoPublishApiHandler", "onSuccess");
                this.LIZ.callbackOk();
            }

            @Override // X.InterfaceC1807920x2R
            public final void onSuccess(VideoPublishCallbackData videoPublishCallbackData) {
                Object objCreateFailure;
                VideoPublishCallbackData callbackData = videoPublishCallbackData;
                Intrinsics.checkNotNullParameter(callbackData, "callbackData");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSuccess, result: ");
                sb.append(callbackData);
                BdpLogger.i("miniapp_video_process_VideoPublishApiHandler", StringBuilderCache.release(sb));
                C1807800x2F c1807800x2F = this.LIZ;
                C1807960x2V c1807960x2V = new C1807960x2V();
                C1807800x2F c1807800x2F2 = this.LIZ;
                c1807960x2V.LIZ.put("anchorAttach", Boolean.valueOf(callbackData.getAnchorAttach()));
                Boolean shareWithStickId = callbackData.getShareWithStickId();
                if (shareWithStickId != null) {
                    c1807960x2V.LIZ.put("shareWithStickId", Boolean.valueOf(shareWithStickId.booleanValue()));
                }
                c1807960x2V.LIZ.put("type", callbackData.getType());
                try {
                    objCreateFailure = new JSONArray(callbackData.getTaskResult());
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.se.cp.ha.vi.VideoPublishApiHandler$mPipeline$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure) && objCreateFailure != null) {
                    c1807960x2V.LIZ.put("taskResult", objCreateFailure);
                }
                c1807960x2V.LIZ.put("reportExtra", JsonUtils.Companion.safeToJsonObj(GsonProtectorUtils.toJson(c1807800x2F2.LIZIZ, callbackData.getReportExtra())));
                c1807800x2F.callbackOk(c1807960x2V.LIZ);
            }

            @Override // X.InterfaceC1807920x2R
            public final void LIZ(VideoProcessError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onFail, error: ");
                sb.append(error);
                BdpLogger.i("miniapp_video_process_VideoPublishApiHandler", StringBuilderCache.release(sb));
                if (error instanceof FilePathIllegalError) {
                    C1807800x2F c1807800x2F = this.LIZ;
                    c1807800x2F.callbackData(AbsApiHandler.Companion.buildParamInvalid(c1807800x2F.getApiName(), "videoPath"));
                    return;
                }
                if (error instanceof FileNotReadableError) {
                    C1807800x2F c1807800x2F2 = this.LIZ;
                    c1807800x2F2.callbackData(ApiCallbackData.Builder.createFail(c1807800x2F2.getApiName(), String.format("invalid file, path:%s", ((FileNotReadableError) error).getVideoPath()), 21104, 4, "D").build());
                    return;
                }
                if (error instanceof FileNotExistError) {
                    C1807800x2F c1807800x2F3 = this.LIZ;
                    c1807800x2F3.callbackData(ApiCallbackData.Builder.createFail(c1807800x2F3.getApiName(), String.format("file not exist path:%s", ((FileNotExistError) error).getVideoPath()), 21103, 3, "D").build());
                    return;
                }
                if (error instanceof SuperfluousPoiInfoError) {
                    C1807800x2F c1807800x2F4 = this.LIZ;
                    c1807800x2F4.callbackData(ApiCallbackData.Builder.createFail(c1807800x2F4.getApiName(), "params poi_info or spu_id is superfluous", 21121, 21, "D").build());
                    return;
                }
                if (error instanceof InvalidPoiInfoError) {
                    C1807800x2F c1807800x2F5 = this.LIZ;
                    c1807800x2F5.callbackData(ApiCallbackData.Builder.createFail(c1807800x2F5.getApiName(), "params poi_info.poi_id or poi_info.poi_name is empty", 21120, 20, "D").build());
                    return;
                }
                if (error instanceof ParamSpuIdRequiredError) {
                    C1807800x2F c1807800x2F6 = this.LIZ;
                    c1807800x2F6.callbackData(ApiCallbackData.Builder.createFail(c1807800x2F6.getApiName(), "params extra.spu_id is required", 21115, 15, "D").build());
                    return;
                }
                if (error instanceof StickerIdUnavailableError) {
                    C1807800x2F c1807800x2F7 = this.LIZ;
                    c1807800x2F7.callbackData(ApiCallbackData.Builder.createFail(c1807800x2F7.getApiName(), String.format("stickerId unavailable %s", ((StickerIdUnavailableError) error).getOriginStickerId()), 21108, 8, "D").build());
                    return;
                }
                if (error instanceof StickerIdAndCutTemplateIdBothExistError) {
                    C1807800x2F c1807800x2F8 = this.LIZ;
                    c1807800x2F8.callbackData(ApiCallbackData.Builder.createFail(c1807800x2F8.getApiName(), "stickerId and cutTemplateId are mutually exclusive", 21107, 7, "D").build());
                    return;
                }
                if (error instanceof CutTemplateIdUnavailableError) {
                    C1807800x2F c1807800x2F9 = this.LIZ;
                    c1807800x2F9.callbackData(ApiCallbackData.Builder.createFail(c1807800x2F9.getApiName(), String.format("cutTemplateId unavailable %s", ((CutTemplateIdUnavailableError) error).getOriginCutTemplateId()), 21109, 9, "D").build());
                } else if (error instanceof VideoProcessCommonError) {
                    C1807800x2F c1807800x2F10 = this.LIZ;
                    c1807800x2F10.callbackData(c1807800x2F10.buildCommonError(((VideoProcessCommonError) error).getResult()));
                } else if (error instanceof VideoProcessInternalError) {
                    this.LIZ.callbackInternalError(error.getErrorMsg());
                } else if (error instanceof HostNotLoginError) {
                    this.LIZ.callbackHostNotLoginError();
                } else {
                    C1807800x2F c1807800x2F11 = this.LIZ;
                    c1807800x2F11.callbackUnknownError(c1807800x2F11.getApiName());
                }
            }
        }) { // from class: X.0x2D
            public final List<AbstractC1808180x2r<VideoPublishInfo, VideoPublishCallbackData>> LJ;
            public final VideoPublishRequester LJFF;
            public InterfaceC1808200x2t<VideoPublishInfo, VideoPublishCallbackData> LJI;

            @Override // com.bytedance.bdp.app.miniapp.se.video.VideoProcessPipeline
            public final List<AbstractC1808180x2r<VideoPublishInfo, VideoPublishCallbackData>> LIZJ() {
                return this.LJ;
            }

            @Override // com.bytedance.bdp.app.miniapp.se.video.VideoProcessPipeline
            public final AbstractC478080IiB<VideoPublishInfo> LIZLLL() {
                return this.LJFF;
            }

            @Override // X.InterfaceC1808190x2s
            public final InterfaceC1808200x2t<VideoPublishInfo, VideoPublishCallbackData> getTarget() {
                return this.LJI;
            }

            @Override // X.InterfaceC1808190x2s
            public final void LIZ(InterfaceC1808200x2t<VideoPublishInfo, VideoPublishCallbackData> interfaceC1808200x2t) {
                Intrinsics.checkNotNullParameter(interfaceC1808200x2t, "<set-?>");
                this.LJI = interfaceC1808200x2t;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, callback);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(callback, "callback");
                this.LJ = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1808180x2r[]{new AbstractC1808180x2r<VideoPublishInfo, VideoPublishCallbackData>(context) { // from class: X.0x2K
                    @Override // X.AbstractC1808180x2r
                    public final String LIZ() {
                        return "miniapp_video_process_VideoTitleProcessor";
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context);
                        Intrinsics.checkNotNullParameter(context, "context");
                    }

                    @Override // X.AbstractC1808180x2r
                    public final Chain<VideoPublishInfo> LIZLLL(VideoPublishInfo videoPublishInfo) {
                        VideoPublishInfo params = videoPublishInfo;
                        Intrinsics.checkNotNullParameter(params, "params");
                        return Chain.Companion.create().map(new ALambdaS972S0100000_35(params, 20));
                    }
                }, new VideoStickersMarkersProcessor(context), new AbstractC1808180x2r<VideoPublishInfo, VideoPublishCallbackData>(context) { // from class: X.0x2E
                    @Override // X.AbstractC1808180x2r
                    public final String LIZ() {
                        return "miniapp_video_process_VideoPathProcessor";
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context);
                        Intrinsics.checkNotNullParameter(context, "context");
                    }

                    @Override // X.AbstractC1808180x2r
                    public final Chain<VideoPublishInfo> LIZLLL(VideoPublishInfo videoPublishInfo) {
                        VideoPublishInfo params = videoPublishInfo;
                        Intrinsics.checkNotNullParameter(params, "params");
                        String videoPath = params.getVideoPath();
                        if (videoPath == null) {
                            return Chain.Companion.simple(params);
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("origin video path: ");
                        sb.append(videoPath);
                        BdpLogger.i("miniapp_video_process_VideoPathProcessor", StringBuilderCache.release(sb));
                        Chain map = FileUtil.LIZ(this.LIZ, videoPath, ((Boolean) BdpPublishVideoConfig.LIZ.getValue()).booleanValue()).map(new ALambdaS238S1100000_35(params, videoPath, 0));
                        final ALambdaS238S1100000_35 aLambdaS238S1100000_35 = new ALambdaS238S1100000_35(videoPath, params, 1);
                        return map.catchJava(CheckFilePathError.class, new ICnCall() { // from class: X.0Hop
                            @Override // com.bytedance.bdp.appbase.chain.ICnCall
                            public final Object call(Object param, Flow flow) {
                                Function2 function2 = aLambdaS238S1100000_35;
                                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                                Intrinsics.checkNotNullExpressionValue(param, "param");
                                return function2.invoke(flow, param);
                            }
                        });
                    }
                }, new C1807690x24(context), new AbstractC1808180x2r<VideoPublishInfo, VideoPublishCallbackData>(context) { // from class: X.0x25
                    @Override // X.AbstractC1808180x2r
                    public final String LIZ() {
                        return "miniapp_video_process_VideoMissionProcessor";
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context);
                        Intrinsics.checkNotNullParameter(context, "context");
                    }

                    @Override // X.AbstractC1808180x2r
                    public final Chain<VideoPublishInfo> LIZLLL(VideoPublishInfo videoPublishInfo) {
                        VideoPublishInfo params = videoPublishInfo;
                        Intrinsics.checkNotNullParameter(params, "params");
                        return Chain.Companion.create().map(new ALambdaS611S0200000_35(this, params, 20));
                    }
                }, new C1807640x1z(context, this), new AbstractC1808180x2r<VideoPublishInfo, VideoPublishCallbackData>(context) { // from class: X.0x2B
                    public final VideoPublishRequester LIZIZ;

                    @Override // X.AbstractC1808180x2r
                    public final String LIZ() {
                        return "miniapp_video_process_VideoTaskProcessor";
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context);
                        Intrinsics.checkNotNullParameter(context, "context");
                        this.LIZIZ = new VideoPublishRequester(context);
                    }

                    @Override // X.AbstractC1808180x2r
                    public final VideoPublishCallbackData LJ(VideoPublishInfo videoPublishInfo, VideoPublishCallbackData videoPublishCallbackData) {
                        JSONArray jSONArrayOptJSONArray;
                        C478040Ii7 c478040Ii7;
                        C478050Ii8 c478050Ii8;
                        JSONObject jSONObject;
                        VideoPublishInfo params = videoPublishInfo;
                        VideoPublishCallbackData callbackData = videoPublishCallbackData;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(callbackData, "callbackData");
                        NetResult<C478040Ii7> netResultLJFF = this.LIZIZ.LJFF(params);
                        String string = null;
                        if (netResultLJFF != null && (c478040Ii7 = netResultLJFF.data) != null && (c478050Ii8 = c478040Ii7.LIZ) != null && (jSONObject = c478050Ii8.LIZ) != null) {
                            jSONArrayOptJSONArray = jSONObject.optJSONArray("task_info_list");
                        } else {
                            jSONArrayOptJSONArray = null;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("taskResult: ");
                        sb.append(jSONArrayOptJSONArray);
                        BdpLogger.i("miniapp_video_process_VideoTaskProcessor", StringBuilderCache.release(sb));
                        if (jSONArrayOptJSONArray != null) {
                            string = jSONArrayOptJSONArray.toString();
                        }
                        return callbackData.copy(callbackData.reportExtra, callbackData.shareWithStickId, callbackData.anchorAttach, callbackData.publishMpId, callbackData.type, string);
                    }
                }});
                this.LJFF = new VideoPublishRequester(context);
                this.LJI = new C1807840x2J(context);
            }
        };
    }
}
