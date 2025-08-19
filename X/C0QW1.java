package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.flow.result.EditorCompileFlowResult;
import com.ss.android.ugc.aweme.services.composer.flow.result.EditorCompileFlowResultKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.ugc.aweme.CommentEditOutData;
import java.io.Serializable;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QW1, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QW1 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String str, String str2, InfiniPackData infiniPackData, Function1 function1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doCompile finalPath imagePath:");
        sb.append(str);
        sb.append(" videoPath:");
        sb.append(str2);
        CreativeMonitorExperiment.LIZIZ(4, null, StringBuilderCache.release(sb));
        if (str != null && !TextUtils.isEmpty(str) && FileUtils.LIZ(str)) {
            CommentEditOutData commentEditOutData = new CommentEditOutData();
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str);
            commentEditOutData.setWidth(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth());
            commentEditOutData.setHeight(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight());
            commentEditOutData.setImagePath(str);
            commentEditOutData.setVideoPath(str2);
            commentEditOutData.setHasBrush(InfiniPackDataReviewerExtKt.LJIIIZ(infiniPackData));
            commentEditOutData.setHasCrop(InfiniPackDataReviewerExtKt.LJIIJJI(infiniPackData));
            commentEditOutData.setHasErased(InfiniPackDataReviewerExtKt.LJFF(infiniPackData));
            commentEditOutData.setHasEdited(true);
            function1.invoke(commentEditOutData);
            return;
        }
        CreativeMonitorExperiment.LIZIZ(4, null, "doCompile failed");
        function1.invoke(null);
    }

    public static void LIZ(final Context context, ObjectContainer diContainer, InterfaceC679710Qec flowControlApi, final InfiniPackData infiniPackData, Serializable serializable, CreationData creationData, final Function1 resultCallback) {
        String originResourcePath;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(flowControlApi, "flowControlApi");
        Intrinsics.checkNotNullParameter(infiniPackData, "infiniPackData");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        boolean hasEdited = infiniPackData.getEditedData().getHasEdited();
        boolean zLLLLILI = CreationReviewerExtKt.LLLLILI(creationData);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("luoyao.01 processFlow isLivePhotoLiveMode ");
        sb.append(zLLLLILI);
        CreativeMonitorExperiment.LIZIZ(4, null, StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("luoyao.01 processFlow hasEdited ");
        sb2.append(hasEdited);
        CreativeMonitorExperiment.LIZIZ(4, null, StringBuilderCache.release(sb2));
        if (!hasEdited && !zLLLLILI) {
            InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) infiniPackData.getOriginDataList());
            if (infiniClipOriginalData != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("luoyao.01 processFlow this.draftDirFilePath ");
                sb3.append(infiniClipOriginalData.getDraftDirFilePath());
                CreativeMonitorExperiment.LIZIZ(4, null, StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("luoyao.01 processFlow this.originResourcePath ");
                sb4.append(infiniClipOriginalData.getOriginResourcePath());
                CreativeMonitorExperiment.LIZIZ(4, null, StringBuilderCache.release(sb4));
                if (!TextUtils.isEmpty(infiniClipOriginalData.getOriginResourcePath())) {
                    try {
                        if (FileAdapterUtils.LJIJJLI(infiniClipOriginalData.getOriginResourcePath())) {
                            originResourcePath = C453100Hiz.LIZ(context, Uri.parse(infiniClipOriginalData.getOriginResourcePath()));
                        } else {
                            originResourcePath = infiniClipOriginalData.getOriginResourcePath();
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.com4.CommentCompileHelper", "docom4", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                } else {
                    originResourcePath = null;
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("ch.kb processFlow originPath ");
                sb5.append(originResourcePath);
                CreativeMonitorExperiment.LIZIZ(4, null, StringBuilderCache.release(sb5));
                if (TextUtils.isEmpty(originResourcePath)) {
                    originResourcePath = infiniClipOriginalData.getDraftDirFilePath();
                }
                LIZIZ(originResourcePath, null, infiniPackData, resultCallback);
                return;
            }
            return;
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("mango/edit, compile path1, ");
        sb6.append(hasEdited);
        CreativeMonitorExperiment.LIZIZ(4, null, StringBuilderCache.release(sb6));
        new C679720Qed(context, diContainer, flowControlApi).processFlow(serializable, new IFlowResultCallback() { // from class: X.0GlH
            public final /* synthetic */ String a = "CommentPreviewEditFlowControl.CallbackTAG";

            @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
            public final String getCallbackTag() {
                return this.a;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
            public final void onResult(String str, FlowPage flowPage, String actionTag, boolean z, int i, IFlowResult iFlowResult, String mediaSource) {
                Pair<String, String> compileMediaPath;
                String first;
                String second;
                String first2;
                EditorCompileFlowResult editorCompileFlowResult;
                Intrinsics.checkNotNullParameter(flowPage, "flowPage");
                Intrinsics.checkNotNullParameter(actionTag, "actionTag");
                Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
                String second2 = null;
                if ((iFlowResult instanceof EditorCompileFlowResult) && (editorCompileFlowResult = (EditorCompileFlowResult) iFlowResult) != null) {
                    compileMediaPath = EditorCompileFlowResultKt.getCompileMediaPath(editorCompileFlowResult, context);
                } else {
                    compileMediaPath = null;
                }
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("luoyao.01 doCompile picPath ");
                if (compileMediaPath != null) {
                    first = compileMediaPath.getFirst();
                } else {
                    first = null;
                }
                sb7.append(first);
                sb7.append(" videoPath ");
                if (compileMediaPath != null) {
                    second = compileMediaPath.getSecond();
                } else {
                    second = null;
                }
                sb7.append(second);
                CreativeMonitorExperiment.LIZIZ(4, null, StringBuilderCache.release(sb7));
                if (compileMediaPath != null) {
                    first2 = compileMediaPath.getFirst();
                    second2 = compileMediaPath.getSecond();
                } else {
                    first2 = null;
                }
                C0QW1.LIZIZ(first2, second2, infiniPackData, resultCallback);
            }
        });
    }
}
