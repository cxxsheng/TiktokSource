package X;

import android.os.Bundle;
import com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpAppInstanceEventListener;
import com.bytedance.bdp.bdpbase.core.BdpResultListener;
import com.bytedance.bdp.bdpbase.core.IBdpAppInstance;
import com.bytedance.bdp.bdpbase.core.container.BdpAppContainer;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.live.livecontainer.base.ILivePluginInstance;
import com.bytedance.bdp.live.livecontainer.base.ILivePluginMessageChannel$ILivePluginMessageCallback;
import com.bytedance.bdp.live.livecontainer.base.ILivePluginMessageChannel$ILivePluginMessageHandler;
import com.bytedance.bdp.live.livecontainer.openapi.HostMethodManager;
import com.bytedance.bdp.live.livecontainer.sonicgame.ISonicGameStatusListener;
import com.bytedance.bdp.live.livecontainer.sonicgame.SonicPluginLauncher;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodService;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Gsi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2350371Gsi extends AbsBdpAppStatusListener {
    public IBdpAppInstance LIZ;
    public final /* synthetic */ SonicPluginLauncher LIZIZ;
    public final /* synthetic */ ISonicGameStatusListener LIZJ;

    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onAppExit(int i) {
    }

    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onLaunchProgress(int i) {
    }

    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onAppCreate(IBdpAppInstance iBdpAppInstance) {
        this.LIZ = iBdpAppInstance;
        this.LIZIZ.LIZ = iBdpAppInstance;
        iBdpAppInstance.addEventListener("onGameKeyPhase", new BdpAppInstanceEventListener() { // from class: X.1Gsk
            @Override // com.bytedance.bdp.bdpbase.core.BdpAppInstanceEventListener
            public final Bundle onEvent(String str, Bundle bundle) {
                Object obj;
                ISonicGameStatusListener iSonicGameStatusListener;
                if (bundle != null) {
                    obj = bundle.get("phase");
                } else {
                    obj = null;
                }
                if (Intrinsics.areEqual(obj, "first_paint") && (iSonicGameStatusListener = this.LIZ.LIZJ) != null) {
                    iSonicGameStatusListener.onFirstFrame();
                }
                return null;
            }
        });
        iBdpAppInstance.addEventListener("onGameFloatViewKeyPhase", new BdpAppInstanceEventListener() { // from class: X.1Gsl
            @Override // com.bytedance.bdp.bdpbase.core.BdpAppInstanceEventListener
            public final Bundle onEvent(String str, Bundle bundle) {
                Object obj;
                ISonicGameStatusListener iSonicGameStatusListener;
                if (bundle != null) {
                    obj = bundle.get("phase");
                } else {
                    obj = null;
                }
                if (Intrinsics.areEqual(obj, "first_paint") && (iSonicGameStatusListener = this.LIZ.LIZJ) != null) {
                    iSonicGameStatusListener.onFloatViewFirstFrame();
                }
                return null;
            }
        });
    }

    public C2350371Gsi(SonicPluginLauncher sonicPluginLauncher, ISonicGameStatusListener iSonicGameStatusListener) {
        this.LIZIZ = sonicPluginLauncher;
        this.LIZJ = iSonicGameStatusListener;
    }

    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onLaunchFinish(int i, String str, Bundle bundle) {
        if (i == 0) {
            ISonicGameStatusListener iSonicGameStatusListener = this.LIZJ;
            if (iSonicGameStatusListener != null) {
                final String str2 = this.LIZIZ.LIZIZ;
                final IBdpAppInstance iBdpAppInstance = this.LIZ;
                if (iBdpAppInstance == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bdpAppInstance");
                }
                iSonicGameStatusListener.onLoadSuccess(str2, new ILivePluginInstance(str2, iBdpAppInstance) { // from class: X.1GsR
                    public final String LIZ;
                    public final IBdpAppInstance LIZIZ;

                    @Override // com.bytedance.bdp.live.livecontainer.base.ILivePluginInstance
                    public final void pause() {
                        BdpAppContainer appContainer = this.LIZIZ.getAppContainer();
                        if (appContainer != null) {
                            appContainer.dispatchPause();
                        }
                    }

                    @Override // com.bytedance.bdp.live.livecontainer.base.ILivePluginInstance
                    public final void resume() {
                        BdpAppContainer appContainer = this.LIZIZ.getAppContainer();
                        if (appContainer != null) {
                            appContainer.dispatchResume();
                        }
                    }

                    @Override // com.bytedance.bdp.live.livecontainer.base.ILivePluginInstance
                    public final void destroy() {
                        this.LIZIZ.finish();
                        BdpAppContainer appContainer = this.LIZIZ.getAppContainer();
                        if (appContainer != null) {
                            appContainer.destroy();
                        }
                    }

                    @Override // com.bytedance.bdp.live.livecontainer.base.ILivePluginInstance
                    public final void removeJsMessageHandler(ILivePluginMessageChannel$ILivePluginMessageHandler iLivePluginMessageChannel$ILivePluginMessageHandler) {
                        HostMethodManager hostMethodManager = HostMethodManager.INSTANCE;
                        String str3 = this.LIZ;
                        hostMethodManager.getClass();
                        HostMethodManager.LIZIZ.remove(str3);
                    }

                    @Override // com.bytedance.bdp.live.livecontainer.base.ILivePluginInstance
                    public final void addJsMessageHandler(ILivePluginMessageChannel$ILivePluginMessageHandler iLivePluginMessageChannel$ILivePluginMessageHandler) {
                        HostMethodManager hostMethodManager = HostMethodManager.INSTANCE;
                        String str3 = this.LIZ;
                        hostMethodManager.getClass();
                        Map<String, ILivePluginMessageChannel$ILivePluginMessageHandler> map = HostMethodManager.LIZIZ;
                        if (!map.containsKey(str3)) {
                            map.put(str3, iLivePluginMessageChannel$ILivePluginMessageHandler);
                        }
                    }

                    {
                        this.LIZ = str2;
                        this.LIZIZ = iBdpAppInstance;
                    }

                    @Override // com.bytedance.bdp.live.livecontainer.base.ILivePluginInstance
                    public final Bundle execCommandSync(String str3, Bundle bundle2) {
                        return this.LIZIZ.executeCommand(str3, bundle2);
                    }

                    @Override // com.bytedance.bdp.live.livecontainer.base.ILivePluginInstance
                    public final void execCommandAsync(String str3, Bundle bundle2, final Function3<? super Integer, ? super String, ? super Bundle, Unit> function3) {
                        this.LIZIZ.executeCommandAsync(str3, bundle2, new BdpResultListener() { // from class: X.1CFK
                            @Override // com.bytedance.bdp.bdpbase.core.BdpResultListener
                            public final /* synthetic */ void onResult(int i2, String str4, Object obj) {
                                Intrinsics.checkExpressionValueIsNotNull(function3.invoke(Integer.valueOf(i2), str4, obj), "invoke(...)");
                            }
                        });
                    }

                    @Override // com.bytedance.bdp.live.livecontainer.base.ILivePluginInstance
                    public final void postJsMessage(int i2, JSONObject jSONObject, ILivePluginMessageChannel$ILivePluginMessageCallback iLivePluginMessageChannel$ILivePluginMessageCallback) {
                        HostMethodManager hostMethodManager = HostMethodManager.INSTANCE;
                        String str3 = this.LIZ;
                        hostMethodManager.getClass();
                        ((BdpHostMethodService) BdpManager.getInst().getService(BdpHostMethodService.class)).dispatchHostEvent(str3, "live_open_api", jSONObject);
                    }
                });
                return;
            }
            return;
        }
        IBdpAppInstance iBdpAppInstance2 = this.LIZ;
        if (iBdpAppInstance2 != null) {
            iBdpAppInstance2.finish();
            IBdpAppInstance iBdpAppInstance3 = this.LIZ;
            if (iBdpAppInstance3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bdpAppInstance");
            }
            BdpAppContainer appContainer = iBdpAppInstance3.getAppContainer();
            if (appContainer != null) {
                appContainer.destroy();
            }
        }
        ISonicGameStatusListener iSonicGameStatusListener2 = this.LIZJ;
        if (iSonicGameStatusListener2 == null) {
            return;
        }
        String str3 = this.LIZIZ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sonic load error: ");
        sb.append(i);
        sb.append(',');
        sb.append(str);
        iSonicGameStatusListener2.onFail(str3, StringBuilderCache.release(sb));
    }
}
