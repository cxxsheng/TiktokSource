package X;

import Y.ACallableS112S0200000_16;
import android.app.Activity;
import android.content.Context;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowControlService;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.flow.result.CommentDurationCache;
import com.ss.android.ugc.aweme.services.composer.flow.result.DurationParam;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.tools.infini.flow.InfiniFlowControlComponent;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0QUv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C675500QUv implements IFlowControlService, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final Context a;
    public final ObjectContainer b;
    public final InterfaceC679710Qec c;
    public final CreationData d;
    public final C680150QfK e;

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final String getActionTag() {
        return "comment_camera_edit_flow";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final FlowPage getFlowPage() {
        return FlowPage.EDITOR;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final boolean isAsync() {
        return IFlowControlService.DefaultImpls.isAsync(this);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C675500QUv.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl);
        f = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final Function0<Unit> processFlowAsync(Serializable serializable, IFlowControlService.AsyncResultCallback asyncResultCallback) {
        return IFlowControlService.DefaultImpls.processFlowAsync(this, serializable, asyncResultCallback);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, X.0Qey] */
    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final boolean processFlow(Serializable serializable, final IFlowResultCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        CommentDurationCache commentDurationCache = CommentDurationCache.INSTANCE;
        DurationParam durationParam = commentDurationCache.getDurationParam();
        if (durationParam != null) {
            durationParam.setPicAdd(1);
        }
        DurationParam durationParam2 = commentDurationCache.getDurationParam();
        if (durationParam2 != null) {
            durationParam2.setEnterMethod("select_pic");
        }
        CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
        C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
        c1883160yzn.LIZLLL = true;
        c1883160yzn.LJIIIIZZ = 0;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity != null) {
            ?? LIZ = CreativeStyleProgressFactory.LIZ(validTopActivity, 1800, creativeStyleProgressBuilder);
            LIZ.show();
            objectRef.element = LIZ;
        }
        new C679720Qed(this.a, this.b, this.c).processFlow(serializable, new IFlowResultCallback() { // from class: X.0QUy
            @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
            public final String getCallbackTag() {
                return "EditorCompileAndClosePageFlowControl.processFlow";
            }

            @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
            public final void onResult(String str, FlowPage flowPage, String actionTag, final boolean z, final int i, IFlowResult iFlowResult, String mediaSource) {
                Intrinsics.checkNotNullParameter(flowPage, "flowPage");
                Intrinsics.checkNotNullParameter(actionTag, "actionTag");
                Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
                Task taskCall = Task.call(new ACallableS112S0200000_16(iFlowResult, this.a, 8), ThreadPoolHelper.getIOExecutor());
                final Ref.ObjectRef<InterfaceC679930Qey> objectRef2 = objectRef;
                final IFlowResultCallback iFlowResultCallback = callback;
                final C675500QUv c675500QUv = this.a;
                taskCall.continueWith(new Continuation() { // from class: X.0QUz
                    @Override // bolts.Continuation
                    public final Object then(Task task) {
                        String shootWay;
                        IFlowResult iFlowResult2;
                        PublishNoLandingStack publishNoLandingStack;
                        EditReportModel editReportModel;
                        InterfaceC679930Qey interfaceC679930Qey = objectRef2.element;
                        if (interfaceC679930Qey != null) {
                            interfaceC679930Qey.dismiss();
                        }
                        IFlowResultCallback iFlowResultCallback2 = iFlowResultCallback;
                        CreationData creationData = c675500QUv.d;
                        if (creationData != null && (editReportModel = creationData.getEditReportModel()) != null) {
                            shootWay = editReportModel.getShootWay();
                        } else {
                            shootWay = null;
                        }
                        c675500QUv.getClass();
                        FlowPage flowPage2 = FlowPage.EDITOR;
                        c675500QUv.getClass();
                        boolean z2 = z;
                        int i2 = i;
                        Object result = task.getResult();
                        if (result instanceof IFlowResult) {
                            iFlowResult2 = (IFlowResult) result;
                        } else {
                            iFlowResult2 = null;
                        }
                        IFlowResultCallback.DefaultImpls.onResult$default(iFlowResultCallback2, shootWay, flowPage2, "comment_camera_edit_flow", z2, i2, iFlowResult2, null, 64, null);
                        FlowConfig flowConfig = c675500QUv.c.getCreationData().getFlowConfig();
                        if (flowConfig == null || (publishNoLandingStack = flowConfig.getPublishNoLandingStack()) == null) {
                            return null;
                        }
                        return Boolean.valueOf(publishNoLandingStack.processActivityStack(true, AFLambdaS371S0000000_16.get$arr$(426)));
                    }
                }, Task.UI_THREAD_EXECUTOR);
            }
        });
        return true;
    }

    public static void LIZ(String str, List list, boolean z) {
        if (z) {
            ((ArrayList) list).add(str);
        }
    }

    public C675500QUv(Context context, ObjectContainer diContainer, InfiniFlowControlComponent flowControlApi, CreationData creationData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(flowControlApi, "flowControlApi");
        this.a = context;
        this.b = diContainer;
        this.c = flowControlApi;
        this.d = creationData;
        this.e = C680170QfM.LIZ(diContainer, InterfaceC730710Seg.class);
    }
}
