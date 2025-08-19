package X;

import X.C503370Jhs;
import X.C503690JiO;
import bolts.Task;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.link.handler.conversation.LoadDeletedConvListHandler;
import com.bytedance.im.core.mi.MultiInstanceBaseForIMClient;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.proto.LoadDeletedConversationRequestBody;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.utils.recycle.IMDiskRestorePageResp;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS132S0400000_12;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jhs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C503370Jhs {
    public final List<C503690JiO> LIZ = new ArrayList();
    public long LIZIZ;
    public boolean LIZJ;

    public final void LIZ(Function0 getIsSelectedAllFunc, Function1 errorCallback, Function2 successCallback) {
        Intrinsics.checkNotNullParameter(getIsSelectedAllFunc, "getIsSelectedAllFunc");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(errorCallback, "errorCallback");
        IMLog2.LJIIJ(IMModuleTag.RECOVER_MSG, "initRecentDeleteConversation ", null);
        LIZIZ(getIsSelectedAllFunc, 0L, successCallback, errorCallback);
    }

    public final void LIZIZ(final Function0<Boolean> function0, final long j, final Function2<? super List<C503690JiO>, ? super Boolean, Unit> function2, final Function1<? super Integer, Unit> function1) {
        IMModuleTag iMModuleTag = IMModuleTag.RECOVER_MSG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadInner cursor ");
        sb.append(j);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        Task.callInBackground(new Callable() { // from class: X.0Jia
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Object objLJIIZILJ = C1723450uqC.LIZ().LJIIZILJ();
                long j2 = j;
                final Function2<List<C503690JiO>, Boolean, Unit> function22 = function2;
                final C503370Jhs c503370Jhs = this;
                final Function0<Boolean> function02 = function0;
                final Function1<Integer, Unit> function12 = function1;
                IRequestListener<IMDiskRestorePageResp> iRequestListener = new IRequestListener<IMDiskRestorePageResp>() { // from class: com.ss.android.ugc.aweme.im.business.recovermsgpage.model.ChatRecoverMsgModel$loadInner$1$1
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        IMModuleTag iMModuleTag2 = IMModuleTag.RECOVER_MSG;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("loadInner error ");
                        sb2.append(iMError);
                        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                        NoticeSessionUtilsKt.runOnMain(this, new ALambdaS537S0200000_12((Function1) function12, (Function1<? super Integer, Unit>) iMError, (IMError) 36));
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(IMDiskRestorePageResp iMDiskRestorePageResp) {
                        Integer numValueOf;
                        Boolean boolValueOf;
                        List<Conversation> list;
                        IMDiskRestorePageResp iMDiskRestorePageResp2 = iMDiskRestorePageResp;
                        IMModuleTag iMModuleTag2 = IMModuleTag.RECOVER_MSG;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("loadInner success ");
                        if (iMDiskRestorePageResp2 != null && (list = iMDiskRestorePageResp2.LIZ) != null) {
                            numValueOf = Integer.valueOf(list.size());
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf);
                        sb2.append(" hasMore ");
                        if (iMDiskRestorePageResp2 != null) {
                            boolValueOf = Boolean.valueOf(iMDiskRestorePageResp2.LIZJ);
                        } else {
                            boolValueOf = null;
                        }
                        sb2.append(boolValueOf);
                        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                        if (iMDiskRestorePageResp2 == null) {
                            NoticeSessionUtilsKt.runOnMain(this, new ALambdaS840S0100000_9(function22, (Function2<? super List<C503690JiO>, ? super Boolean, Unit>) 60));
                        } else {
                            NoticeSessionUtilsKt.runOnMain(this, new ALambdaS132S0400000_12(c503370Jhs, (C503370Jhs) iMDiskRestorePageResp2, (IMDiskRestorePageResp) function02, (Function0<Boolean>) function22, (Function2<? super List<C503690JiO>, ? super Boolean, Unit>) 6));
                        }
                    }
                };
                MultiInstanceBaseForIMClient multiInstanceBaseForIMClient = (MultiInstanceBaseForIMClient) objLJIIZILJ;
                multiInstanceBaseForIMClient.getClass();
                LoadDeletedConvListHandler loadDeletedConvListHandler = new LoadDeletedConvListHandler(multiInstanceBaseForIMClient.imSdkContext, iRequestListener);
                RequestBody.Builder builder = new RequestBody.Builder();
                LoadDeletedConversationRequestBody.Builder builder2 = new LoadDeletedConversationRequestBody.Builder();
                builder2.cursor(Long.valueOf(j2));
                builder2.limit(20);
                builder.load_deleted_conversation_body(builder2.build());
                RequestBody requestBodyBuild = builder.build();
                Intrinsics.checkNotNullExpressionValue(requestBodyBuild, "build(...)");
                loadDeletedConvListHandler.B3(1, requestBodyBuild, new Object[0]);
                return Unit.INSTANCE;
            }
        });
    }
}
