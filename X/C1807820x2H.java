package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.se.video.ChannelBlockError;
import com.bytedance.bdp.app.miniapp.se.video.DirectlyError;
import com.bytedance.bdp.app.miniapp.se.video.GetUserInfoError;
import com.bytedance.bdp.app.miniapp.se.video.PathVerifyError;
import com.bytedance.bdp.app.miniapp.se.video.SceneNotSupportError;
import com.bytedance.bdp.app.miniapp.se.video.UserHasNoPermissionError;
import com.bytedance.bdp.app.miniapp.se.video.VideoProcessCommonError;
import com.bytedance.bdp.app.miniapp.se.video.VideoProcessError;
import com.bytedance.bdp.app.miniapp.se.video.VideoProcessInternalError;
import com.bytedance.bdp.app.miniapp.se.video.VideoProcessPipeline;
import com.bytedance.bdp.app.miniapp.se.video.mount.model.VideoMountInfo;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS611S0200000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0x2H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1807820x2H extends AbstractC1807990x2Y {
    public final C1807810x2G LIZIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void onCallbackData(ApiCallbackData apiCallbackData) {
        Intrinsics.checkNotNullParameter(apiCallbackData, "apiCallbackData");
        super.onCallbackData(apiCallbackData);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCallbackData: ");
        sb.append(apiCallbackData);
        BdpLogger.i("miniapp_video_process_VideoMountApiHandler", StringBuilderCache.release(sb));
        LJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0x2A] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0x2G] */
    public C1807820x2H(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        BdpAppContext context = this.LIZ;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        this.LIZIZ = new VideoProcessPipeline<VideoMountInfo, Unit>(context, new InterfaceC1807920x2R<Unit>() { // from class: X.0x2A
            @Override // X.InterfaceC1807920x2R
            public final void onCancel() {
                BdpLogger.i("miniapp_video_process_VideoMountApiHandler", "onCancel");
                this.LIZ.callbackFailCancel();
            }

            @Override // X.InterfaceC1807920x2R
            public final void onSuccess() {
                BdpLogger.i("miniapp_video_process_VideoMountApiHandler", "onSuccess");
                this.LIZ.callbackOk();
            }

            @Override // X.InterfaceC1807920x2R
            public final void onSuccess(Unit callbackData) {
                Intrinsics.checkNotNullParameter(callbackData, "callbackData");
                BdpLogger.i("miniapp_video_process_VideoMountApiHandler", "onSuccess");
                this.LIZ.callbackOk();
            }

            @Override // X.InterfaceC1807920x2R
            public final void LIZ(VideoProcessError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onFail, error: ");
                sb.append(error);
                BdpLogger.i("miniapp_video_process_VideoMountApiHandler", StringBuilderCache.release(sb));
                if (error instanceof DirectlyError) {
                    AbsAsyncApiHandler.callbackFail$default(this.LIZ, error.getErrorMsg(), 0, 2, null);
                    return;
                }
                if (error instanceof UserHasNoPermissionError) {
                    C1807820x2H c1807820x2H = this.LIZ;
                    c1807820x2H.callbackData(ApiCallbackData.Builder.createFail(c1807820x2H.getApiName(), "user has no permission", 21113, 13, "U").build());
                    return;
                }
                if (error instanceof GetUserInfoError) {
                    C1807820x2H c1807820x2H2 = this.LIZ;
                    c1807820x2H2.callbackData(ApiCallbackData.Builder.createFail(c1807820x2H2.getApiName(), "get user info failed", 21112, 12, "D").build());
                    return;
                }
                if (error instanceof PathVerifyError) {
                    C1807820x2H c1807820x2H3 = this.LIZ;
                    c1807820x2H3.callbackData(ApiCallbackData.Builder.createFail(c1807820x2H3.getApiName(), String.format("path check failed, path:%s", ((PathVerifyError) error).getAnchorPath()), 21114, 14, "D").build());
                    return;
                }
                if (error instanceof VideoProcessCommonError) {
                    C1807820x2H c1807820x2H4 = this.LIZ;
                    c1807820x2H4.callbackData(c1807820x2H4.buildCommonError(((VideoProcessCommonError) error).getResult()));
                    return;
                }
                if (error instanceof VideoProcessInternalError) {
                    this.LIZ.callbackInternalError(error.getErrorMsg());
                    return;
                }
                if (error instanceof ChannelBlockError) {
                    C1807820x2H c1807820x2H5 = this.LIZ;
                    c1807820x2H5.callbackData(ApiCallbackData.Builder.createFail(c1807820x2H5.getApiName(), String.format("permission denied, channel:%s", UGCMonitor.TYPE_VIDEO), 21101, 1, "D").build());
                } else if (error instanceof SceneNotSupportError) {
                    C1807820x2H c1807820x2H6 = this.LIZ;
                    c1807820x2H6.callbackData(ApiCallbackData.Builder.createFail(c1807820x2H6.getApiName(), "the current scene does not support video anchor mounting", 21122, 22, "D").build());
                } else {
                    C1807820x2H c1807820x2H7 = this.LIZ;
                    c1807820x2H7.callbackUnknownError(c1807820x2H7.getApiName());
                }
            }
        }) { // from class: X.0x2G
            public final List<AbstractC1808180x2r<VideoMountInfo, Unit>> LJ;
            public final C1807770x2C LJFF;
            public InterfaceC1808200x2t<VideoMountInfo, Unit> LJI;

            @Override // com.bytedance.bdp.app.miniapp.se.video.VideoProcessPipeline
            public final List<AbstractC1808180x2r<VideoMountInfo, Unit>> LIZJ() {
                return this.LJ;
            }

            @Override // com.bytedance.bdp.app.miniapp.se.video.VideoProcessPipeline
            public final AbstractC478080IiB<VideoMountInfo> LIZLLL() {
                return this.LJFF;
            }

            @Override // X.InterfaceC1808190x2s
            public final InterfaceC1808200x2t<VideoMountInfo, Unit> getTarget() {
                return this.LJI;
            }

            @Override // X.InterfaceC1808190x2s
            public final void LIZ(InterfaceC1808200x2t<VideoMountInfo, Unit> interfaceC1808200x2t) {
                Intrinsics.checkNotNullParameter(interfaceC1808200x2t, "<set-?>");
                this.LJI = interfaceC1808200x2t;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Type inference failed for: r0v6, types: [X.0x2C] */
            {
                super(context, callback);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(callback, "callback");
                this.LJ = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1808180x2r[]{new C1807720x27(context), new AbstractC1808180x2r<VideoMountInfo, Unit>(context) { // from class: X.0x28
                    @Override // X.AbstractC1808180x2r
                    public final String LIZ() {
                        return "VideoMissionProcessor";
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context);
                        Intrinsics.checkNotNullParameter(context, "context");
                    }

                    @Override // X.AbstractC1808180x2r
                    public final Chain<VideoMountInfo> LIZLLL(VideoMountInfo videoMountInfo) {
                        VideoMountInfo params = videoMountInfo;
                        Intrinsics.checkNotNullParameter(params, "params");
                        return Chain.Companion.create().map(new ALambdaS611S0200000_35(this, params, 14));
                    }
                }});
                this.LJFF = new AbstractC478080IiB<VideoMountInfo>(context) { // from class: X.0x2C
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context);
                        Intrinsics.checkNotNullParameter(context, "appContext");
                    }

                    @Override // X.AbstractC478080IiB
                    public final C478070IiA LJ(VideoMountInfo videoMountInfo) {
                        VideoMountInfo videoMountInfo2 = videoMountInfo;
                        Intrinsics.checkNotNullParameter(videoMountInfo2, "<this>");
                        String appId = BdpAppInfoUtil.getInstance().getAppId();
                        Intrinsics.checkNotNullExpressionValue(appId, "getInstance().appId");
                        C478090IiC c478090IiC = new C478090IiC(Long.parseLong(appId), videoMountInfo2.getAppInfo().getAppId());
                        c478090IiC.LIZLLL = videoMountInfo2.getExtraInfo().getMicroAppAnchorInfo().getAnchorTitle();
                        c478090IiC.LJ = videoMountInfo2.getExtraInfo().getMicroAppAnchorInfo().getAnchorPath();
                        c478090IiC.LJFF = videoMountInfo2.getExtraInfo().getMicroAppAnchorInfo().getAnchorPath();
                        c478090IiC.LJI = videoMountInfo2.getExtraInfo().getMicroAppAnchorInfo().getAnchorDescription();
                        c478090IiC.LJII = "anchor";
                        c478090IiC.LJIIJ = videoMountInfo2.getExtraInfo().toJSON();
                        return new C478070IiA(c478090IiC);
                    }

                    @Override // X.AbstractC478080IiB
                    public final VideoMountInfo LIZJ(VideoMountInfo videoMountInfo, C479190Ijy videoMessageModel) throws JSONException {
                        JSONObject jSONObject;
                        VideoMountInfo originParams = videoMountInfo;
                        Intrinsics.checkNotNullParameter(originParams, "originParams");
                        Intrinsics.checkNotNullParameter(videoMessageModel, "videoMessageModel");
                        C479180Ijx c479180Ijx = videoMessageModel.LIZIZ;
                        try {
                            String str = c479180Ijx.LIZJ;
                            if (str == null) {
                                str = "{}";
                            }
                            jSONObject = new JSONObject(str);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.vi.mou.vid168", "merser1vimeres1", "org/json/JSONException", ProfileManager.VERSION);
                            jSONObject = new JSONObject();
                        }
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("anchor");
                        if (jSONObjectOptJSONObject != null) {
                            if (!TextUtils.isEmpty(c479180Ijx.LIZ)) {
                                jSONObjectOptJSONObject.put(MiPushMessage.KEY_TITLE, c479180Ijx.LIZ);
                            }
                            if (!TextUtils.isEmpty(c479180Ijx.LIZIZ)) {
                                jSONObjectOptJSONObject.put(MiPushMessage.KEY_DESC, c479180Ijx.LIZIZ);
                            }
                        }
                        return originParams.copy(originParams.appInfo, originParams.from, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    }
                };
                this.LJI = new C1807830x2I(context);
            }
        };
    }
}
