package X;

import X.C0KIW;
import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.InitialScene;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KIW, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KIW extends C0KJM {
    public final String d = "JsbEditStudioComposerExportMethod";
    public CompletionBlock<C0KJN> e;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        final InitialScene next;
        C0KJL params = (C0KJL) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final Activity ownerActivity = bridgeContext.getOwnerActivity();
        if (ownerActivity == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "unSupport context: activity is null", null, 4, null);
            return;
        }
        this.e = callback;
        final Creation creation = CreationDslKt.creation(new ALambdaS485S0200000_12(params, this, 193));
        Number initialScene = params.getBasic().getInitialScene();
        Iterator<InitialScene> it = InitialScene.getEntries().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                int value = next.getValue();
                if ((initialScene instanceof Integer) && value == initialScene.intValue()) {
                    break;
                }
            } else {
                next = InitialScene.INITIALSCENE_EDITOR;
                break;
            }
        }
        Boolean needCoverBase64 = params.getBasic().getNeedCoverBase64();
        Boolean bool = Boolean.TRUE;
        final boolean zAreEqual = Intrinsics.areEqual(needCoverBase64, bool);
        final boolean zAreEqual2 = Intrinsics.areEqual(params.getBasic().getNeedExifInfo(), bool);
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(ownerActivity);
        asyncServiceAsyncSpi.execute(new Function1<IExternalService, Unit>() { // from class: com.ss.android.ugc.aweme.openplatform.bulletjsb.StudioComposerExportMethod$startCreationPage$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(IExternalService iExternalService) {
                final IExternalService execute = iExternalService;
                Intrinsics.checkNotNullParameter(execute, "$this$execute");
                final Activity activity = ownerActivity;
                final C0KIW c0kiw = this;
                String str = c0kiw.d;
                final InitialScene initialScene2 = next;
                final Creation creation2 = creation;
                final boolean z = zAreEqual;
                final boolean z2 = zAreEqual2;
                execute.asyncService(activity, str, new SimpleServiceLoadCallback() { // from class: X.0Jf9
                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public final void onLoad(AsyncAVService service, long j) {
                        Intrinsics.checkNotNullParameter(service, "service");
                        IComposerService iComposerServiceComposerService = execute.composerService();
                        final C0KIW c0kiw2 = c0kiw;
                        final Creation creation3 = creation2;
                        final boolean z3 = z;
                        final boolean z4 = z2;
                        iComposerServiceComposerService.registerFlowControlCallback(new IFlowResultCallback() { // from class: X.0KOv
                            @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                            public final String getCallbackTag() {
                                return c0kiw2.d;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:92:0x02b6  */
                            @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void onResult(java.lang.String r29, com.ss.android.ugc.aweme.services.composer.FlowPage r30, java.lang.String r31, boolean r32, int r33, com.ss.android.ugc.aweme.services.composer.IFlowResult r34, java.lang.String r35) throws java.lang.IllegalAccessException, java.lang.SecurityException, java.lang.IllegalArgumentException {
                                /*
                                    Method dump skipped, instructions count: 984
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C521060KOv.onResult(java.lang.String, com.ss.android.ugc.aweme.services.composer.FlowPage, java.lang.String, boolean, int, com.ss.android.ugc.aweme.services.composer.IFlowResult, java.lang.String):void");
                            }
                        });
                        C0KIW c0kiw3 = c0kiw;
                        InitialScene initialScene3 = initialScene2;
                        Creation creation4 = creation2;
                        Activity activity2 = activity;
                        c0kiw3.getClass();
                        int i = C523170KWy.LIZ[initialScene3.ordinal()];
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    CompletionBlock<C0KJN> completionBlock = c0kiw3.e;
                                    if (completionBlock != null) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("unSupport scene: ");
                                        sb.append(initialScene3);
                                        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, StringBuilderCache.release(sb), null, 4, null);
                                        return;
                                    }
                                    return;
                                }
                                CameraComposer camera = creation4.getCamera();
                                if (camera == null) {
                                    camera = CreationDslKt.camera(AFLambdaS365S0000000_12.get$arr$(540));
                                }
                                iComposerServiceComposerService.startCamera(activity2, camera, creation4.getInfiniEditor(), creation4.getPublish(), creation4.getBizData(), creation4.getDataConfig(), creation4.getFeatureConfigDraftModel(), creation4.getFlowConfigDraftModel(), creation4.getAlbum(), creation4.getCallback());
                                return;
                            }
                            AlbumComposer album = creation4.getAlbum();
                            if (album == null) {
                                album = CreationDslKt.album(AFLambdaS365S0000000_12.get$arr$(539));
                            }
                            IComposerService.DefaultImpls.startAlbum$default(iComposerServiceComposerService, activity2, album, creation4.getInfiniEditor(), creation4.getPublish(), creation4.getBizData(), creation4.getDataConfig(), creation4.getFeatureConfig(), creation4.getFlowConfig(), null, 256, null);
                            return;
                        }
                        EditorComposer infiniEditor = creation4.getInfiniEditor();
                        if (infiniEditor == null) {
                            infiniEditor = CreationDslKt.infiniEditor(AFLambdaS365S0000000_12.get$arr$(538));
                        }
                        IComposerService.DefaultImpls.startEditor$default(iComposerServiceComposerService, activity2, infiniEditor, creation4.getPublish(), creation4.getBizData(), creation4.getDataConfig(), creation4.getFeatureConfig(), creation4.getFlowConfig(), null, null, 384, null);
                    }
                });
                return Unit.INSTANCE;
            }
        });
    }
}
