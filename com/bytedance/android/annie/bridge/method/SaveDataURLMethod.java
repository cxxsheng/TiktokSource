package com.bytedance.android.annie.bridge.method;

import X.C1430950nEQ;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.bridge.method.abs.IResultCode;
import com.bytedance.android.annie.bridge.method.abs.IResultModel;
import com.bytedance.android.annie.container.fragment.IInnerHybridFragment;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes25.dex */
public final class SaveDataURLMethod extends BaseStatefulMethod<C1430950nEQ, Object> {
    public final IHybridComponent a;
    public final IInnerHybridFragment b;

    public static final class SaveDataURLResModel implements IResultModel {

        @SerializedName("code")
        public Code LIZ;

        @SerializedName("msg")
        public String LIZIZ;

        @SerializedName("filePath")
        public String LIZJ;

        public enum Code implements IResultCode {
            Success(1),
            Failed(0),
            f2Failed_3(-3),
            FailedPermissionRejected(-6);

            public final int value;

            @Override // com.bytedance.android.annie.bridge.method.abs.IResultCode
            public int getCode() {
                return this.value;
            }

            public final int getValue() {
                return this.value;
            }

            Code(int i) {
                this.value = i;
            }
        }

        @Override // com.bytedance.android.annie.bridge.method.abs.IResultModel
        public final String empty() {
            return IResultModel.DefaultImpls.empty(this);
        }

        public final void LIZ(Code code) {
            this.LIZ = code;
        }

        public final void LIZIZ(String str) {
            this.LIZJ = str;
        }

        public final void LIZJ(String str) {
            this.LIZIZ = str;
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    public SaveDataURLMethod(IHybridComponent hybridComponent) {
        Intrinsics.checkNotNullParameter(hybridComponent, "hybridComponent");
        this.a = hybridComponent;
    }

    public SaveDataURLMethod(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        IHybridComponent iHybridComponent = (IHybridComponent) contextProviderFactory.provideInstance(IHybridComponent.class);
        if (iHybridComponent != null) {
            this.a = iHybridComponent;
        }
        IInnerHybridFragment iInnerHybridFragment = (IInnerHybridFragment) contextProviderFactory.provideInstance(IInnerHybridFragment.class);
        if (iInnerHybridFragment != null) {
            this.b = iInnerHybridFragment;
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(C1430950nEQ c1430950nEQ, CallContext context) {
        String absolutePath;
        final C1430950nEQ model = c1430950nEQ;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZ = model.LIZ();
        if (strLIZ != null && !StringsKt__StringsKt.isBlank(strLIZ)) {
            String strLIZJ = model.LIZJ();
            if (strLIZJ != null && !StringsKt__StringsKt.isBlank(strLIZJ)) {
                String strLIZIZ = model.LIZIZ();
                if (strLIZIZ != null && !StringsKt__StringsKt.isBlank(strLIZIZ)) {
                    final Context context2 = context.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "context.context");
                    File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context2);
                    if ((fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null || (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context2)) != null) && (absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath()) != null && !StringsKt__StringsKt.isBlank(absolutePath)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(model.LIZJ());
                        sb.append('.');
                        sb.append(model.LIZIZ());
                        String strRelease = StringBuilderCache.release(sb);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(absolutePath);
                        sb2.append('/');
                        sb2.append(strRelease);
                        final String strRelease2 = StringBuilderCache.release(sb2);
                        if (new File(strRelease2).exists()) {
                            SaveDataURLResModel saveDataURLResModel = new SaveDataURLResModel();
                            saveDataURLResModel.LIZ(SaveDataURLResModel.Code.Failed);
                            saveDataURLResModel.LIZJ("file path already exist");
                            finishWithResult(saveDataURLResModel);
                            return;
                        }
                        TTExecutors.getNormalExecutor().execute(new Runnable() { // from class: X.0nEL
                            public CallbackRunnable _d_p;

                            /* JADX WARN: Removed duplicated region for block: B:46:0x00db  */
                            /* JADX WARN: Removed duplicated region for block: B:49:0x00e3  */
                            /* JADX WARN: Removed duplicated region for block: B:52:0x0103  */
                            @Override // java.lang.Runnable
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void run() {
                                /*
                                    Method dump skipped, instructions count: 474
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1430900nEL.run():void");
                            }
                        });
                        return;
                    }
                    SaveDataURLResModel saveDataURLResModel2 = new SaveDataURLResModel();
                    saveDataURLResModel2.LIZ(SaveDataURLResModel.Code.Failed);
                    saveDataURLResModel2.LIZJ("cacheDir is null");
                    finishWithResult(saveDataURLResModel2);
                    return;
                }
                SaveDataURLResModel saveDataURLResModel3 = new SaveDataURLResModel();
                saveDataURLResModel3.LIZ(SaveDataURLResModel.Code.f2Failed_3);
                saveDataURLResModel3.LIZJ("extension must be provided");
                finishWithResult(saveDataURLResModel3);
                return;
            }
            SaveDataURLResModel saveDataURLResModel4 = new SaveDataURLResModel();
            saveDataURLResModel4.LIZ(SaveDataURLResModel.Code.f2Failed_3);
            saveDataURLResModel4.LIZJ("filename must be provided ");
            finishWithResult(saveDataURLResModel4);
            return;
        }
        SaveDataURLResModel saveDataURLResModel5 = new SaveDataURLResModel();
        saveDataURLResModel5.LIZ(SaveDataURLResModel.Code.f2Failed_3);
        saveDataURLResModel5.LIZJ("dataURL must be provided");
        finishWithResult(saveDataURLResModel5);
    }
}
