package X;

import X.C1727110uw6;
import X.InterfaceC1705040uMV;
import Y.AComparatorS62S0000000_8;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.bytedance.dux.toast.CircleLoadingDialog;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.publish.ActionType;
import com.ss.android.ugc.aweme.im.business.publish.preview.MsgPublishPreviewFragment;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.format.rips.publish.FormatPublishHelper$publishMsgListV2$currentJob$1;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMFormatHistoryPublishV2Exp;
import com.ss.android.ugc.aweme.im.sdk.chat.FormatChatInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AIPlogMsgContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemType;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* renamed from: X.0vPa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1745390vPa {
    public static final List<Integer> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 700, 703, 712, 714, 716, Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W)});

    public static void LIZJ(Context context) {
        Activity validTopActivity;
        if (!(context instanceof Activity) || (validTopActivity = (Activity) context) == null) {
            validTopActivity = ActivityStack.getValidTopActivity();
        }
        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f08205b);
        if (drawable != null) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Intrinsics.checkNotNull(validTopActivity);
            String string = validTopActivity.getString(R.string.__res_0x7f114006);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            duxToastV2.LJFF(validTopActivity, new DuxToastContent.DuxToastTextAndTopImageContent(string, drawable), null, new DuxToastCenterLocation(0, 0), 3000, false, false, false);
            return;
        }
        DuxToastV2 duxToastV22 = DuxToastV2.INSTANCE;
        Intrinsics.checkNotNull(validTopActivity);
        DuxToastV2.makeShowSystemToast$default(duxToastV22, validTopActivity, validTopActivity.getString(R.string.__res_0x7f114006), null, null, 0, false, null, false, 252, null);
    }

    public static Object LIZ(String str, String str2, Continuation continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("format_publish_");
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        String strLIZJ = C1737230vCQ.LIZJ("format_publish");
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "getResourcesFatherDir(...)");
        File file = new File(strLIZJ);
        if (!file.exists()) {
            file.mkdirs();
        }
        AbsDownloadListener absDownloadListener = new AbsDownloadListener() { // from class: X.0KVq
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onCanceled(DownloadInfo entity) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                IMLog2.LIZJ(IMModuleTag.FORMAT_PUBLISH, "download cancel");
                Continuation<String> continuation2 = safeContinuation;
                Result.m1866constructorimpl(null);
                continuation2.resumeWith(null);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo entity) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                IMModuleTag iMModuleTag = IMModuleTag.FORMAT_PUBLISH;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("download success, path=");
                sb2.append(entity.getTargetFilePath());
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb2));
                Continuation<String> continuation2 = safeContinuation;
                String targetFilePath = entity.getTargetFilePath();
                Result.m1866constructorimpl(targetFilePath);
                continuation2.resumeWith(targetFilePath);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo entity, BaseException e) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                Intrinsics.checkNotNullParameter(e, "e");
                IMModuleTag iMModuleTag = IMModuleTag.FORMAT_PUBLISH;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("download onFailed, e=");
                sb2.append(e.getMessage());
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb2));
                Continuation<String> continuation2 = safeContinuation;
                Result.m1866constructorimpl(null);
                continuation2.resumeWith(null);
            }
        };
        C19586211dJ c19586211dJWith = PlatformAbility.LIZIZ.getDownload().with(str);
        c19586211dJWith.LIZIZ.savePath(strLIZJ);
        c19586211dJWith.LIZIZ.name(strRelease);
        c19586211dJWith.LIZIZ.subThreadListener(absDownloadListener);
        c19586211dJWith.LIZIZ.monitorScene("format_publish");
        c19586211dJWith.LJIILLIIL();
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, com.bytedance.dux.toast.CircleLoadingDialog] */
    public static void LIZIZ(Context context, final InterfaceC1705040uMV sessionInfo, final List msgList, String str, final String entranceFrom, Map mobExt) {
        SingleSessionInfo singleSessionInfo;
        FormatChatInfo formatRoomInfo;
        String formatEnterFrom;
        AIPlogMsgContent aIPlogMsgContent;
        List<PlogElement> plogElements;
        final String enterFrom = str;
        Context validTopActivity = context;
        final String str2 = "format_video";
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(msgList, "msgList");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(entranceFrom, "entranceFrom");
        Intrinsics.checkNotNullParameter(mobExt, "mobExt");
        if (!(sessionInfo instanceof SessionInfo)) {
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_MSG_PUBLISH;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enterPublishPreviewPage, error sessionInfo = ");
            sb.append(sessionInfo);
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            return;
        }
        if (validTopActivity == null) {
            validTopActivity = ActivityStack.getValidTopActivity();
        }
        if (((Boolean) IMFormatHistoryPublishV2Exp.LIZ.getValue()).booleanValue()) {
            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(msgList, new AComparatorS62S0000000_8(14));
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSortedWith) {
                Message message = (Message) obj;
                int msgType = message.getMsgType();
                int iLIZJ = C1731290v2q.LIZJ(message);
                if (!IMExtensionsKt.isNonNullOrEmpty(message.getExt().get("s:invisible")) && !IMExtensionsKt.isNonNullOrEmpty(message.getExt().get("s:visible")) && !CommonExtKt.LJJJI(message) && !C577270Mdm.LJ(message)) {
                    if (msgType == 7) {
                        if (LIZ.contains(Integer.valueOf(iLIZJ))) {
                            arrayList.add(obj);
                        }
                    } else if (msgType == 155) {
                        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
                        if ((baseContentLIZ instanceof AIPlogMsgContent) && (aIPlogMsgContent = (AIPlogMsgContent) baseContentLIZ) != null && (plogElements = aIPlogMsgContent.getPlogElements()) != null) {
                            Iterator<T> it = plogElements.iterator();
                            while (it.hasNext()) {
                                if (!Intrinsics.areEqual(((PlogElement) it.next()).getType(), PlogItemType.INSTANCE.getTEXT())) {
                                    break;
                                }
                            }
                        }
                        arrayList.add(obj);
                    }
                }
            }
            if (arrayList.size() < 2) {
                IMLog2.LIZJ(IMModuleTag.FORMAT_PUBLISH, "enterPublishPreviewPage, msgList size is less than 2");
                DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                Intrinsics.checkNotNull(validTopActivity);
                DuxToastV2.makeShowSystemToast$default(duxToastV2, validTopActivity, validTopActivity.getString(R.string.__res_0x7f1144e7), null, null, 0, false, null, false, 252, null);
                return;
            }
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                int i = 0;
                while (it2.hasNext()) {
                    if (C1709040uSx.LIZLLL((Message) it2.next()) && (i = i + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
                if (i >= 1) {
                    if ((sessionInfo instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) sessionInfo) != null && (formatRoomInfo = singleSessionInfo.getFormatRoomInfo()) != null && (formatEnterFrom = formatRoomInfo.getFormatEnterFrom()) != null) {
                        enterFrom = formatEnterFrom;
                    }
                    Intrinsics.checkNotNull(validTopActivity);
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(JobKt__JobKt.Job$default((Job) null, 1, (Object) null)));
                    final ALambdaS865S0100000_34 aLambdaS865S0100000_34 = new ALambdaS865S0100000_34(objectRef, (Ref.ObjectRef<CircleLoadingDialog>) 765);
                    final Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new FormatPublishHelper$publishMsgListV2$currentJob$1((SessionInfo) sessionInfo, arrayList, aLambdaS865S0100000_34, validTopActivity, CoroutineScope, objectRef, "format_video", enterFrom, entranceFrom, mobExt, null), 3, null);
                    ?? circleLoadingDialog = new CircleLoadingDialog(validTopActivity, new DuxToast.onLoadingCancelListener() { // from class: X.0LAY
                        @Override // com.bytedance.dux.toast.DuxToast.onLoadingCancelListener
                        public final void LIZ(PopupToast popupToast) {
                            IMLog2.LJIIJ(IMModuleTag.FORMAT_PUBLISH, "publishV2 user cancel", null);
                            aLambdaS865S0100000_34.invoke();
                            Job.DefaultImpls.cancel$default(jobLaunch$default, (CancellationException) null, 1, (Object) null);
                        }
                    });
                    objectRef.element = circleLoadingDialog;
                    circleLoadingDialog.setAllowOutsideClick(false);
                    CircleLoadingDialog circleLoadingDialog2 = (CircleLoadingDialog) objectRef.element;
                    if (circleLoadingDialog2 != null) {
                        String string = validTopActivity.getString(R.string.__res_0x7f11403d);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        circleLoadingDialog2.LIZIZ(string);
                    }
                    CircleLoadingDialog circleLoadingDialog3 = (CircleLoadingDialog) objectRef.element;
                    if (circleLoadingDialog3 != null) {
                        circleLoadingDialog3.LIZLLL();
                        return;
                    }
                    return;
                }
            }
            IMLog2.LIZJ(IMModuleTag.FORMAT_PUBLISH, "enterPublishPreviewPage, aiMsgCount is less than 1");
            DuxToastV2 duxToastV22 = DuxToastV2.INSTANCE;
            Intrinsics.checkNotNull(validTopActivity);
            DuxToastV2.makeShowSystemToast$default(duxToastV22, validTopActivity, validTopActivity.getString(R.string.__res_0x7f1144e7), null, null, 0, false, null, false, 252, null);
            return;
        }
        final Context context2 = validTopActivity;
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.format.rips.publish.FormatPublishHelper$enterPublishPreviewPage$doJump$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                String formatEnterFrom2;
                SingleSessionInfo singleSessionInfo2;
                FormatChatInfo formatRoomInfo2;
                List listSortedWith2 = CollectionsKt___CollectionsKt.sortedWith(msgList, new AComparatorS62S0000000_8(13));
                InterfaceC1705040uMV interfaceC1705040uMV = sessionInfo;
                if (!(interfaceC1705040uMV instanceof SingleSessionInfo) || (singleSessionInfo2 = (SingleSessionInfo) interfaceC1705040uMV) == null || (formatRoomInfo2 = singleSessionInfo2.getFormatRoomInfo()) == null || (formatEnterFrom2 = formatRoomInfo2.getFormatEnterFrom()) == null) {
                    formatEnterFrom2 = enterFrom;
                }
                C1727110uw6 c1727110uw6 = MsgPublishPreviewFragment.A;
                Context context3 = context2;
                Intrinsics.checkNotNull(context3);
                ActionType actionType = ActionType.FORMAT;
                SessionInfo sessionInfo2 = (SessionInfo) sessionInfo;
                String str3 = str2;
                String str4 = entranceFrom;
                c1727110uw6.getClass();
                C1727110uw6.LIZ(context3, actionType, sessionInfo2, listSortedWith2, str3, formatEnterFrom2, str4, "format_message_publish_preview_page");
                return Unit.INSTANCE;
            }
        };
        if (msgList.isEmpty()) {
            IMLog2.LIZJ(IMModuleTag.GROUP_MSG_PUBLISH, "enterPublishPreviewPage, msgList is empty");
            DuxToastV2 duxToastV23 = DuxToastV2.INSTANCE;
            Intrinsics.checkNotNull(validTopActivity);
            DuxToastV2.makeShowSystemToast$default(duxToastV23, validTopActivity, validTopActivity.getString(R.string.__res_0x7f1144e6), null, null, 0, false, null, false, 252, null);
            return;
        }
        function0.invoke();
    }
}
