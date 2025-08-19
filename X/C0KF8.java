package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.experiment.ImTakeSameStyleAddBtnSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.external.ability.IPageToFinish;
import com.ss.ugc.aweme.EditorComposer;
import java.io.File;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS17S2200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0KF8, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KF8 {
    public final String LIZ = "im_media_detail";
    public final String LIZIZ = "im_video_to_fast_shoot";
    public final String LIZJ = "im_video_to_fast_shoot";
    public final String LIZLLL;

    public C0KF8(String str) {
        this.LIZLLL = str;
    }

    public static boolean LIZ(Context context, String str) {
        String absolutePath;
        File parentFile;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir == null || (parentFile = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir.getParentFile()) == null || (absolutePath = parentFile.getAbsolutePath()) == null) {
            absolutePath = "";
        }
        if (str == null || !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) absolutePath, false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    public final void LIZIZ(final Context context, boolean z, final String localPath, final Function0 failed) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        Intrinsics.checkNotNullParameter(failed, "failed");
        if (z) {
            final String str = this.LIZLLL;
            IExternalService.Companion companion = IExternalService.Companion;
            if (IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().enableVideoComposerMigrateInfini(this.LIZJ)) {
                if (context != null && (context instanceof Activity)) {
                    Creation creation = CreationDslKt.creation(new ALambdaS17S2200000_12(localPath, (String) this, (C0KF8) failed, (Function0<Unit>) str, (String) 0));
                    IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).composerService();
                    IMLog.i("startVideoEdit onLoad");
                    EditorComposer infiniEditor = creation.getInfiniEditor();
                    Intrinsics.checkNotNull(infiniEditor);
                    IComposerService.DefaultImpls.startEditor$default(iComposerServiceComposerService, (Activity) context, infiniEditor, creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), null, creation.getCallback(), null, 320, null);
                    return;
                }
                failed.invoke();
                return;
            }
            IExternalService.Companion.getOrDefault$default(companion, null, 1, null).asyncService(this.LIZ, new IExternalService.ServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.feed.utils.VideoJumpToEditHelper$startVideoEdit$1
                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onDismiss() {
                    IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
                }

                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onOK() {
                    IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
                }

                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onFailed() {
                    IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
                    final Function0<Unit> function0 = failed;
                    Task.call(new Callable() { // from class: X.01n9
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            function0.invoke();
                            return Unit.INSTANCE;
                        }
                    }, Task.UI_THREAD_EXECUTOR);
                    IMLog.i("startPhotoEdit startVideoEdit onFailed");
                }

                /* JADX WARN: Removed duplicated region for block: B:9:0x0076  */
                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onLoad(com.ss.android.ugc.aweme.services.AsyncAVService r6, long r7) {
                    /*
                        r5 = this;
                        java.lang.String r0 = "service"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                        java.lang.String r0 = "startVideoEdit onLoad"
                        com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
                        com.ss.android.ugc.aweme.services.external.ui.EditConfig$Builder r4 = new com.ss.android.ugc.aweme.services.external.ui.EditConfig$Builder
                        r4.<init>()
                        java.util.UUID r0 = java.util.UUID.randomUUID()
                        java.lang.String r0 = r0.toString()
                        r4.creationId(r0)
                        X.0KF8 r0 = r5.LIZ
                        java.lang.String r0 = r0.LIZIZ
                        r4.shootEnterFrom(r0)
                        com.ss.android.ugc.aweme.feed.utils.VideoJumpToEditHelper$startVideoEdit$1$onLoad$builder$1 r1 = new com.ss.android.ugc.aweme.feed.utils.VideoJumpToEditHelper$startVideoEdit$1$onLoad$builder$1
                        kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r5
                        r1.<init>()
                        r4.setOnFinish(r1)
                        X.0KF8 r0 = r5.LIZ
                        java.lang.String r0 = r0.LIZJ
                        r4.shootWay(r0)
                        java.lang.String r0 = r2
                        r4.stickerIdFromIM(r0)
                        android.content.Context r3 = r3
                        r2 = 1
                        if (r3 == 0) goto L76
                        X.0KF8 r1 = r5.LIZ
                        java.lang.String r0 = r4
                        r1.getClass()
                        boolean r0 = X.C0KF8.LIZ(r3, r0)
                        if (r0 != r2) goto L76
                        r0 = 1
                    L4a:
                        r2 = r0 ^ 1
                        com.ss.android.ugc.aweme.services.external.ui.ShareConfig r3 = new com.ss.android.ugc.aweme.services.external.ui.ShareConfig
                        com.ss.android.ugc.aweme.common.ShareContext r1 = new com.ss.android.ugc.aweme.common.ShareContext
                        android.os.Bundle r0 = new android.os.Bundle
                        r0.<init>()
                        r1.<init>(r0)
                        r0 = 2
                        r3.<init>(r1, r0)
                        java.lang.String r0 = r4
                        r3.setFile(r0)
                        r3.setCheckStoragePermission(r2)
                        com.ss.android.ugc.aweme.services.external.IUIService r0 = r6.uiService()
                        com.ss.android.ugc.aweme.services.external.ui.IEditService r2 = r0.editService()
                        android.content.Context r1 = r3
                        com.ss.android.ugc.aweme.services.external.ui.EditConfig r0 = r4.build()
                        r2.startEdit(r1, r0, r3)
                        return
                    L76:
                        r0 = 0
                        goto L4a
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.utils.VideoJumpToEditHelper$startVideoEdit$1.onLoad(com.ss.android.ugc.aweme.services.AsyncAVService, long):void");
                }
            });
            return;
        }
        String str2 = this.LIZLLL;
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("creation_id", UUID.randomUUID().toString());
        bundle.putString("shoot_way", this.LIZJ);
        bundle.putString("enter_from", this.LIZIZ);
        if (ImTakeSameStyleAddBtnSetting.LIZ() && IMExtensionsKt.isNonNullOrEmpty(str2)) {
            bundle.putString("sticker_id_from_im", str2);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(localPath);
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).openGotoNextService().gotoNextPage(fragmentActivity, false, bundle, arrayList, false, !LIZ(context, localPath), true, new IPageToFinish() { // from class: X.0Ji4
            @Override // com.ss.android.ugc.aweme.services.external.ability.IPageToFinish
            public final void onFinish(int i) {
                if (i != 0) {
                    failed.invoke();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("startPhotoEdit onFinish ret ");
                sb.append(i);
                IMLog.i(StringBuilderCache.release(sb));
            }
        });
    }
}
