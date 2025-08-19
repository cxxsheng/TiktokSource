package com.bytedance.android.gamecp_business_impl.service.anchor;

import X.C1007470cDO;
import X.C1028800cln;
import X.C1031970cqu;
import X.C1052020dNF;
import X.C12IV;
import X.C946700adN;
import X.InterfaceC1028780cll;
import X.InterfaceC1028790clm;
import Y.ACallableS132S0200000_39;
import Y.ACallableS1S2300000_22;
import Y.ACallableS409S0100000_22;
import android.content.Context;
import android.net.Uri;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.header.CommentAnchorType;
import com.ss.android.ugc.aweme.comment.services.header.CommentAnchorViewTag;
import com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.ugc.aweme.AnchorAction;
import com.ss.ugc.aweme.AnchorSceneInfo;
import com.ss.ugc.aweme.AnchorTextInfo;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GamePromoteCommentAnchorImpl implements ICommentAnchorService {
    public static volatile GamePromoteCommentAnchorImpl LJFF;
    public long LIZ;
    public Disposable LIZIZ;
    public boolean LIZJ;
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(166));
    public volatile String LJ;

    public static GamePromoteCommentAnchorImpl LJIIL() {
        if (LJFF == null) {
            synchronized (GamePromoteCommentAnchorImpl.class) {
                if (LJFF == null) {
                    LJFF = new GamePromoteCommentAnchorImpl();
                }
            }
        }
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final boolean LJIIIIZZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final CommentAnchorType LIZ() {
        return CommentAnchorType.GAME_PROMOTE;
    }

    public static void LJIIZILJ(String str) {
        GameCPLogger.LIZ("GamePromoteCommentAnchorImpl", str);
    }

    public static void LJIJ(String str) {
        GameCPLogger.LIZIZ("GamePromoteCommentAnchorImpl", str);
    }

    public final Aweme LJIILIIL(C1031970cqu c1031970cqu) {
        CommentRoot<?> commentRoot = c1031970cqu.LIZ;
        if (commentRoot != null) {
            return C1052020dNF.LIZIZ(commentRoot);
        }
        return null;
    }

    public final String LJIILJJIL(InterfaceC1028790clm interfaceC1028790clm) {
        VideoCommentPageParam videoCommentPageParam;
        String eventType;
        if (!(interfaceC1028790clm instanceof VideoCommentPageParam) || (videoCommentPageParam = (VideoCommentPageParam) interfaceC1028790clm) == null || (eventType = videoCommentPageParam.getEventType()) == null) {
            return "";
        }
        return eventType;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final void LJII(C1031970cqu c1031970cqu, CommonAnchorStruct commonAnchorStruct) {
        C1028800cln.LJFF(c1031970cqu, commonAnchorStruct);
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final HashMap<String, String> LIZLLL(C1031970cqu serviceParam, CommonAnchorStruct anchorInfo) {
        String str;
        AnchorTextInfo anchorTextInfo;
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appendSchemaParams gameName = ");
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = anchorInfo.basicInfo;
        if (commonAnchorBasicInfoStruct != null && (anchorTextInfo = commonAnchorBasicInfoStruct.desc) != null) {
            str = anchorTextInfo.content;
        } else {
            str = null;
        }
        sb.append(str);
        LJIIZILJ(StringBuilderCache.release(sb));
        C1028800cln.LIZIZ(serviceParam, anchorInfo);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final void LIZIZ(C1031970cqu serviceParam, CommonAnchorStruct anchorInfo) {
        Object objCreateFailure;
        Disposable disposable;
        AnchorTextInfo anchorTextInfo;
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        C1028800cln.LIZLLL(serviceParam, anchorInfo);
        try {
            String str = null;
            this.LJ = null;
            StringBuilder sb = new StringBuilder("onAnchorDismiss gameName = ");
            CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = anchorInfo.basicInfo;
            if (commonAnchorBasicInfoStruct != null && (anchorTextInfo = commonAnchorBasicInfoStruct.desc) != null) {
                str = anchorTextInfo.content;
            }
            sb.append(str);
            LJIIZILJ(sb.toString());
            Disposable disposable2 = this.LIZIZ;
            if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LIZIZ) != null) {
                disposable.dispose();
            }
            this.LIZJ = false;
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.an.gam6", "oancdis", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            LJIJ("onAnchorDismiss exception=" + thM1869exceptionOrNullimpl);
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final HashMap<String, String> LIZJ(C1031970cqu serviceParam, CommonAnchorStruct anchorInfo) {
        String str;
        AnchorTextInfo anchorTextInfo;
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appendClickEventParams gameName = ");
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = anchorInfo.basicInfo;
        if (commonAnchorBasicInfoStruct != null && (anchorTextInfo = commonAnchorBasicInfoStruct.desc) != null) {
            str = anchorTextInfo.content;
        } else {
            str = null;
        }
        sb.append(str);
        LJIIZILJ(StringBuilderCache.release(sb));
        C1007470cDO c1007470cDO = new C1007470cDO();
        Aweme awemeLJIILIIL = LJIILIIL(serviceParam);
        Intrinsics.checkNotNull(c1007470cDO);
        LJIIJ(awemeLJIILIIL, c1007470cDO);
        Map<String, String> map = c1007470cDO.LIZ;
        if (!(map instanceof HashMap)) {
            return null;
        }
        return (HashMap) map;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final HashMap<String, String> LJ(C1031970cqu serviceParam, CommonAnchorStruct anchorInfo) {
        String str;
        AnchorTextInfo anchorTextInfo;
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appendShowEventParams gameName = ");
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = anchorInfo.basicInfo;
        if (commonAnchorBasicInfoStruct != null && (anchorTextInfo = commonAnchorBasicInfoStruct.desc) != null) {
            str = anchorTextInfo.content;
        } else {
            str = null;
        }
        sb.append(str);
        LJIIZILJ(StringBuilderCache.release(sb));
        C1007470cDO c1007470cDO = new C1007470cDO();
        Aweme awemeLJIILIIL = LJIILIIL(serviceParam);
        Intrinsics.checkNotNull(c1007470cDO);
        LJIIJ(awemeLJIILIIL, c1007470cDO);
        Map<String, String> map = c1007470cDO.LIZ;
        if (!(map instanceof HashMap)) {
            return null;
        }
        return (HashMap) map;
    }

    public final void LJIILLIIL(C1031970cqu c1031970cqu, CommonAnchorStruct commonAnchorStruct) {
        Object objCreateFailure;
        Object objCreateFailure2;
        try {
            LJIILL(c1031970cqu, commonAnchorStruct);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.an.gam6", "hspesc", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            LJIJ("拼接云游戏参数错误：" + thM1869exceptionOrNullimpl);
        }
        try {
            LJIJI(LJIILIIL(c1031970cqu), commonAnchorStruct);
            objCreateFailure2 = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.gam3.se.an.gam6", "hspesc", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure2);
        if (thM1869exceptionOrNullimpl2 != null) {
            LJIJ("星图游戏锚点拼接参数错误：" + thM1869exceptionOrNullimpl2);
        }
    }

    public static void LJIJI(Aweme aweme, CommonAnchorStruct commonAnchorStruct) {
        CommonAnchorStruct commonAnchorStruct2;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        String str;
        Object objCreateFailure;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2;
        if (aweme != null && (commonAnchorStruct2 = aweme.commonAnchor) != null && (commonAnchorBasicInfoStruct = commonAnchorStruct2.basicInfo) != null && (str = commonAnchorBasicInfoStruct.extra) != null) {
            try {
                String str2 = null;
                if (new JSONObject(str).optBoolean("should_ad_track", false)) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        String strOptString = jSONObject.optString("comment_open_url");
                        if (strOptString == null) {
                            strOptString = "";
                        }
                        Uri.Builder builderBuildUpon = Uri.parse(strOptString).buildUpon();
                        AnchorSceneInfo anchorSceneInfoLIZ = C946700adN.LIZ(commonAnchorStruct);
                        if (anchorSceneInfoLIZ != null) {
                            str2 = anchorSceneInfoLIZ.tracerInfo;
                        }
                        jSONObject.put("comment_open_url", builderBuildUpon.appendQueryParameter("log_extra", str2).appendQueryParameter(MiPushMessage.KEY_EXTRA, str).build().toString());
                        CommonAnchorStruct commonAnchorStruct3 = aweme.commonAnchor;
                        if (commonAnchorStruct3 != null && (commonAnchorBasicInfoStruct2 = commonAnchorStruct3.basicInfo) != null) {
                            commonAnchorBasicInfoStruct2.extra = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        }
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.an.gam6", "rebsta11gasc", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        LJIJ("rebuildStarGameSchema exception=" + thM1869exceptionOrNullimpl);
                    }
                    Result.m1865boximpl(objCreateFailure);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.an.gam6", "shoadtra", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final void LJIILL(C1031970cqu c1031970cqu, CommonAnchorStruct commonAnchorStruct) {
        AnchorAction anchorAction;
        String str;
        Uri uri;
        AnchorAction anchorAction2;
        Object objCreateFailure;
        String queryParameter;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo;
        if (commonAnchorBasicInfoStruct != null && (anchorAction = commonAnchorBasicInfoStruct.action) != null && (str = anchorAction.schema) != null && (uri = Uri.parse(str)) != null && uri.getQueryParameterNames().contains("cloud_game_info")) {
            Uri.Builder builderBuildUpon = uri.buildUpon();
            builderBuildUpon.clearQuery();
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
            for (String str2 : queryParameterNames) {
                if (Intrinsics.areEqual(str2, "cloud_game_info")) {
                    try {
                        queryParameter = uri.getQueryParameter(str2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.an.gam6", "hclo2gasc", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (queryParameter != null) {
                        JSONObject jSONObject = new JSONObject(queryParameter);
                        JSONObject jSONObject2 = new JSONObject(jSONObject.optString(MiPushMessage.KEY_EXTRA));
                        Intrinsics.checkNotNull(jSONObject2.optString("video_enter_from"));
                        if (!(!StringsKt__StringsKt.isBlank(r0))) {
                            jSONObject2.put("video_enter_from", LJIILJJIL(c1031970cqu.LIZJ));
                            jSONObject.put(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                            objCreateFailure = builderBuildUpon.appendQueryParameter("cloud_game_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                            Result.m1866constructorimpl(objCreateFailure);
                            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                            if (thM1869exceptionOrNullimpl != null) {
                                LJIJ("handleCloudGameSchema exception=" + thM1869exceptionOrNullimpl);
                            }
                            Result.m1865boximpl(objCreateFailure);
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    builderBuildUpon.appendQueryParameter(str2, uri.getQueryParameter(str2));
                }
            }
            CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2 = commonAnchorStruct.basicInfo;
            if (commonAnchorBasicInfoStruct2 != null && (anchorAction2 = commonAnchorBasicInfoStruct2.action) != null) {
                anchorAction2.schema = builderBuildUpon.build().toString();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(com.ss.android.ugc.aweme.feed.model.Aweme r9, X.C1007470cDO r10) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp_business_impl.service.anchor.GamePromoteCommentAnchorImpl.LJIIJ(com.ss.android.ugc.aweme.feed.model.Aweme, X.0cDO):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0086, code lost:
    
        r6 = r1.optString("game_attr", "{}");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, "optString(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0093, code lost:
    
        r0 = new org.json.JSONObject(r6).optString("android_package_name", "");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, "optString(...)");
        r4.element = r0;
        r5 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a5, code lost:
    
        r7 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00af, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, "c.b.a.gam3.se.an.gam6", "chgasta", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r0 = kotlin.ResultKt.createFailure(r7);
        kotlin.Result.m1866constructorimpl(r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00dd  */
    /* JADX WARN: Type inference failed for: r0v42, types: [T, java.lang.Object, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(X.C1031970cqu r18, final com.ss.ugc.aweme.CommonAnchorStruct r19) {
        /*
            Method dump skipped, instructions count: 421
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp_business_impl.service.anchor.GamePromoteCommentAnchorImpl.LJIIJJI(X.0cqu, com.ss.ugc.aweme.CommonAnchorStruct):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIL(X.C1007470cDO r13, java.lang.String r14, java.lang.String r15) {
        /*
            java.lang.String r4 = "1"
            java.lang.String r5 = ""
            r12 = 0
            if (r14 == 0) goto La1
            int r0 = r14.length()
            if (r0 == 0) goto La1
            if (r15 == 0) goto La1
            int r0 = r15.length()
            if (r0 == 0) goto La1
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L77
            r2.<init>(r14)     // Catch: java.lang.Throwable -> L77
            org.json.JSONArray r7 = new org.json.JSONArray     // Catch: java.lang.Throwable -> L77
            java.lang.String r1 = "simple_game_info_msg"
            java.lang.String r0 = "[]"
            java.lang.String r0 = r2.optString(r1, r0)     // Catch: java.lang.Throwable -> L77
            r7.<init>(r0)     // Catch: java.lang.Throwable -> L77
            int r0 = r7.length()     // Catch: java.lang.Throwable -> L77
            if (r0 > 0) goto L2e
            return
        L2e:
            int r6 = r7.length()     // Catch: java.lang.Throwable -> L77
            r2 = r5
            r3 = 0
            r11 = 0
            r10 = 0
        L36:
            if (r3 >= r6) goto L71
            org.json.JSONObject r8 = com.bytedance.mt.protector.impl.JSONArrayProtectorUtils.getJSONObject(r7, r3)     // Catch: java.lang.Throwable -> L7b
            org.json.JSONObject r9 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L7b
            java.lang.String r1 = "game_attr"
            java.lang.String r0 = "{}"
            java.lang.String r0 = r8.optString(r1, r0)     // Catch: java.lang.Throwable -> L7b
            r9.<init>(r0)     // Catch: java.lang.Throwable -> L7b
            java.lang.String r0 = "game_platform"
            java.lang.String r1 = r9.optString(r0, r5)     // Catch: java.lang.Throwable -> L7b
            java.lang.String r0 = "2"
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> L7b
            java.lang.String r0 = "game_id"
            java.lang.String r0 = r8.optString(r0, r5)     // Catch: java.lang.Throwable -> L7b
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r15)     // Catch: java.lang.Throwable -> L7b
            if (r0 == 0) goto L69
            if (r1 == 0) goto L66
            java.lang.String r2 = "mini"
            goto L6b
        L66:
            java.lang.String r2 = "big"
            goto L6f
        L69:
            if (r1 == 0) goto L6f
        L6b:
            r11 = 1
        L6c:
            int r3 = r3 + 1
            goto L36
        L6f:
            r10 = 1
            goto L6c
        L71:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L7b
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L7b
            goto L8e
        L77:
            r3 = move-exception
            r11 = 0
            r10 = 0
            goto L7d
        L7b:
            r3 = move-exception
            r5 = r2
        L7d:
            java.lang.String r2 = "java/lang/Throwable"
            java.lang.String r1 = "c.b.a.gam3.se.an.gam6"
            java.lang.String r0 = "segaip"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r4)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r3)
            kotlin.Result.m1866constructorimpl(r0)
            r2 = r5
        L8e:
            if (r11 == 0) goto L93
            if (r10 == 0) goto L93
            r12 = 1
        L93:
            java.lang.String r0 = "current_game_type"
            r13.LIZLLL(r0, r2)
            if (r12 != 0) goto L9c
            java.lang.String r4 = "0"
        L9c:
            java.lang.String r0 = "is_connected"
            r13.LIZLLL(r0, r4)
        La1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp_business_impl.service.anchor.GamePromoteCommentAnchorImpl.LJIL(X.0cDO, java.lang.String, java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final void LJI(C1031970cqu serviceParam, CommonAnchorStruct anchorInfo, boolean z) {
        Object objCreateFailure;
        String aid;
        AnchorTextInfo anchorTextInfo;
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        C1028800cln.LJ(serviceParam, anchorInfo);
        try {
            Aweme awemeLJIILIIL = LJIILIIL(serviceParam);
            String str = null;
            if (awemeLJIILIIL != null) {
                aid = awemeLJIILIIL.getAid();
            } else {
                aid = null;
            }
            this.LJ = aid;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onAnchorShow gameName = ");
            CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = anchorInfo.basicInfo;
            if (commonAnchorBasicInfoStruct != null && (anchorTextInfo = commonAnchorBasicInfoStruct.desc) != null) {
                str = anchorTextInfo.content;
            }
            sb.append(str);
            LJIIZILJ(StringBuilderCache.release(sb));
            LJIILLIIL(serviceParam, anchorInfo);
            ((C12IV) this.LIZLLL.getValue()).LIZLLL(LJIILIIL(serviceParam), LJIILJJIL(serviceParam.LIZJ), "promote_icon");
            LJIIJJI(serviceParam, anchorInfo);
            Task.call(new ACallableS409S0100000_22(LJIILIIL(serviceParam), 1), MobClickHelper.getExecutorService());
            if (!serviceParam.LIZLLL) {
                LJIJJLI("game_promote_anchor_entrance_full_show", LJIILIIL(serviceParam), LJIILJJIL(serviceParam.LIZJ), anchorInfo);
                this.LIZJ = true;
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.an.gam6", "oancs", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onAnchorShow exception=");
            sb2.append(thM1869exceptionOrNullimpl);
            LJIJ(StringBuilderCache.release(sb2));
        }
    }

    public final void LJIJJLI(String str, Aweme aweme, String str2, CommonAnchorStruct commonAnchorStruct) {
        Task.call(new ACallableS1S2300000_22(commonAnchorStruct, this, aweme, str2, str, 1), MobClickHelper.getExecutorService());
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final boolean LJFF(C1031970cqu serviceParam, CommentAnchorViewTag viewTag, CommonAnchorStruct anchorInfo, InterfaceC1028780cll anchorAction) {
        String str;
        Object objCreateFailure;
        ILiveOuterService iLiveOuterServiceLLLLLLIL;
        String str2;
        Context context;
        String str3;
        AnchorAction anchorAction2;
        AnchorTextInfo anchorTextInfo;
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(viewTag, "viewTag");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(anchorAction, "anchorAction");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAnchorClick gameName = ");
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = anchorInfo.basicInfo;
        String str4 = null;
        if (commonAnchorBasicInfoStruct != null && (anchorTextInfo = commonAnchorBasicInfoStruct.desc) != null) {
            str = anchorTextInfo.content;
        } else {
            str = null;
        }
        sb.append(str);
        LJIIZILJ(StringBuilderCache.release(sb));
        if (System.currentTimeMillis() - this.LIZ < 1200) {
            LJIIZILJ("onAnchorClick less than interval time");
            return true;
        }
        Task.call(new ACallableS132S0200000_39(this, serviceParam, 0), MobClickHelper.getExecutorService());
        try {
            iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
            CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2 = anchorInfo.basicInfo;
            if (commonAnchorBasicInfoStruct2 != null && (anchorAction2 = commonAnchorBasicInfoStruct2.action) != null) {
                str2 = anchorAction2.schema;
            } else {
                str2 = null;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.an.gam6", "hanccl", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (iLiveOuterServiceLLLLLLIL != null && iLiveOuterServiceLLLLLLIL.LLJJIJI(str2) && (context = serviceParam.LIZIZ) != null) {
            Aweme awemeLJIILIIL = LJIILIIL(serviceParam);
            String strLJIILJJIL = LJIILJJIL(serviceParam.LIZJ);
            CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct3 = anchorInfo.basicInfo;
            if (commonAnchorBasicInfoStruct3 != null) {
                str3 = commonAnchorBasicInfoStruct3.extra;
                str4 = commonAnchorBasicInfoStruct3.id;
            } else {
                str3 = null;
            }
            iLiveOuterServiceLLLLLLIL.LJLJJI(context, awemeLJIILIIL, strLJIILJJIL, str2, str3, str4, "click_comment", "click_comment_top");
            this.LIZ = System.currentTimeMillis();
            return true;
        }
        objCreateFailure = Unit.INSTANCE;
        Result.m1866constructorimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handleAnchorClick exception=");
            sb2.append(thM1869exceptionOrNullimpl);
            LJIJ(StringBuilderCache.release(sb2));
        }
        this.LIZ = System.currentTimeMillis();
        return false;
    }

    public final void LJIJJ(JSONObject jSONObject, CommonAnchorStruct commonAnchorStruct, Aweme aweme, String str) {
        Object objCreateFailure;
        String str2;
        Object objCreateFailure2;
        try {
            AnchorSceneInfo anchorSceneInfoLIZ = C946700adN.LIZ(commonAnchorStruct);
            if (anchorSceneInfoLIZ != null && (str2 = anchorSceneInfoLIZ.tracerInfo) != null) {
                try {
                    JSONObject jSONObject2 = new JSONObject(str2);
                    jSONObject2.putOpt("anchor_promotegame_stage", jSONObject.optString("anchor_promotegame_stage"));
                    jSONObject2.putOpt("first_sub_content", jSONObject.optString("category_title"));
                    jSONObject2.putOpt("more_text_content", jSONObject.optString("sub_title"));
                    jSONObject2.putOpt("more_text_type", jSONObject.optString("more_text_type"));
                    AnchorSceneInfo anchorSceneInfoLIZ2 = C946700adN.LIZ(commonAnchorStruct);
                    if (anchorSceneInfoLIZ2 != null) {
                        anchorSceneInfoLIZ2.tracerInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                    }
                    objCreateFailure2 = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.an.gam6", "senanccon2rea1s", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure2);
                if (thM1869exceptionOrNullimpl != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("showAnchorContent 向anchorInfo.tracerInfo中插入下载安装信息错误 exception=");
                    sb.append(thM1869exceptionOrNullimpl);
                    LJIJ(StringBuilderCache.release(sb));
                }
                Result.m1865boximpl(objCreateFailure2);
            }
            LJIJJLI("anchor_entrance_real_show", aweme, str, commonAnchorStruct);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.gam3.se.an.gam6", "senanccon2rea1s", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("showAnchorContent exception:");
            sb2.append(thM1869exceptionOrNullimpl2);
            LJIJ(StringBuilderCache.release(sb2));
        }
    }
}
