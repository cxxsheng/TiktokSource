package X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.android.ttcjpaysdk.base.adapter.ICJExternalLynxCardAdapter;
import com.android.ttcjpaysdk.base.service.ICJExternalLivePluginCallback;
import com.android.ttcjpaysdk.base.service.ICJExternalLynxCardCallback;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.CJLynxError;
import com.bytedance.caijing.sdk.infra.base.api.container.old_container.CJExternalLynxService;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E76, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E76 implements CJExternalLynxService {
    @Override // com.bytedance.caijing.sdk.infra.base.api.container.old_container.CJExternalLynxService
    public final ICJExternalLynxCardAdapter createHybridCard(Context context, Uri uri, final ICJExternalLynxCardCallback iCJExternalLynxCardCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        final ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        final HybridCard hybridCardLIZIZ = iLiveOuterServiceLLLLLLIL.LLF().LIZIZ(context, uri, new CommonLifecycle() { // from class: X.1ITC
            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadSuccess(View view) {
                ICJExternalLynxCardCallback iCJExternalLynxCardCallback2;
                if (view != null && (iCJExternalLynxCardCallback2 = iCJExternalLynxCardCallback) != null) {
                    iCJExternalLynxCardCallback2.onLoadSuccess(view);
                    iCJExternalLynxCardCallback2.onRuntimeReady(view);
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onPrepareTemplateEnd(boolean z) {
                ICJExternalLynxCardCallback iCJExternalLynxCardCallback2 = iCJExternalLynxCardCallback;
                if (iCJExternalLynxCardCallback2 != null) {
                    iCJExternalLynxCardCallback2.onTemplateLoaded(null, z);
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onInnerFallback(int i, String errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                ICJExternalLynxCardCallback iCJExternalLynxCardCallback2 = iCJExternalLynxCardCallback;
                if (iCJExternalLynxCardCallback2 != null) {
                    iCJExternalLynxCardCallback2.onFallback();
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadStart(View view, boolean z) {
                ICJExternalLynxCardCallback iCJExternalLynxCardCallback2;
                if (view != null && (iCJExternalLynxCardCallback2 = iCJExternalLynxCardCallback) != null) {
                    iCJExternalLynxCardCallback2.onPageStart(view, null);
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onContainerError(View view, int i, String errorMessage) {
                ICJExternalLynxCardCallback iCJExternalLynxCardCallback2;
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                if (view != null && (iCJExternalLynxCardCallback2 = iCJExternalLynxCardCallback) != null) {
                    iCJExternalLynxCardCallback2.onReceivedError(view, errorMessage);
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadFail(View view, String str, String str2) {
                ICJExternalLynxCardCallback iCJExternalLynxCardCallback2;
                if (view != null && (iCJExternalLynxCardCallback2 = iCJExternalLynxCardCallback) != null) {
                    iCJExternalLynxCardCallback2.onLoadFailed(view, str2);
                }
            }
        });
        if (hybridCardLIZIZ == null) {
            return null;
        }
        hybridCardLIZIZ.registerLynxLifecycleCallback(new C1538050q1A() { // from class: X.1Eil
            {
                super(null);
            }

            @Override // X.C1538050q1A
            public final void LJIIL(LynxView lynxView, LynxError lynxError) {
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                ICJExternalLynxCardCallback iCJExternalLynxCardCallback2 = iCJExternalLynxCardCallback;
                if (iCJExternalLynxCardCallback2 != null) {
                    String msg = null;
                    if (lynxError != null) {
                        numValueOf = Integer.valueOf(lynxError.getErrorCode());
                        msg = lynxError.getMsg();
                    } else {
                        numValueOf = null;
                    }
                    iCJExternalLynxCardCallback2.onReceivedLynxError(lynxView, new CJLynxError(numValueOf, msg));
                }
            }
        });
        return new ICJExternalLynxCardAdapter() { // from class: X.1E71
            @Override // com.android.ttcjpaysdk.base.adapter.ICJExternalLynxCardAdapter
            public final View getHybridView() {
                return hybridCardLIZIZ;
            }

            @Override // com.android.ttcjpaysdk.base.adapter.ICJExternalLynxCardAdapter
            public final String containerId() {
                return hybridCardLIZIZ.containerId();
            }

            @Override // com.android.ttcjpaysdk.base.adapter.ICJExternalLynxCardAdapter
            public final void release() {
                hybridCardLIZIZ.release();
            }

            @Override // com.android.ttcjpaysdk.base.adapter.ICJExternalLynxCardAdapter
            public final boolean isInit() {
                return iLiveOuterServiceLLLLLLIL.LLF().LIZLLL();
            }

            @Override // com.android.ttcjpaysdk.base.adapter.ICJExternalLynxCardAdapter
            public final void updateGlobalProps(Map<String, ? extends Object> map) {
                hybridCardLIZIZ.updateGlobalProps(map);
            }

            @Override // com.android.ttcjpaysdk.base.adapter.ICJExternalLynxCardAdapter
            public final void checkLiveAvailableAndInstall(final ICJExternalLivePluginCallback callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                iLiveOuterServiceLLLLLLIL.LLIILZL();
                C2329561G0p.LIZ.LJ(new InterfaceC2270331Dmu() { // from class: X.1E73
                    @Override // X.InterfaceC2270331Dmu
                    public final void onSuccess() {
                        callback.onSuccess();
                    }

                    @Override // X.InterfaceC2270331Dmu
                    public final void onFail(int i) {
                        callback.onFail(i);
                    }
                }, null);
            }

            @Override // com.android.ttcjpaysdk.base.adapter.ICJExternalLynxCardAdapter
            public final void load(String str, Map<String, ? extends Object> map) {
                hybridCardLIZIZ.load(str, map);
            }

            @Override // com.android.ttcjpaysdk.base.adapter.ICJExternalLynxCardAdapter
            public final void loadSchema(Uri schema, Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                hybridCardLIZIZ.loadSchema(schema, map);
            }

            @Override // com.android.ttcjpaysdk.base.adapter.ICJExternalLynxCardAdapter
            public final <T> void sendJsEvent(String name, T data) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(data, "data");
                hybridCardLIZIZ.sendJsEvent(name, data);
            }
        };
    }
}
