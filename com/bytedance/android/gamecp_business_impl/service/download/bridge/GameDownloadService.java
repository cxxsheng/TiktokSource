package com.bytedance.android.gamecp_business_impl.service.download.bridge;

import X.C19535111Og;
import X.C19535811On;
import X.InterfaceC1568610qoS;
import X.InterfaceC19543311Rk;
import Y.AConsumerS126S0100000_39;
import android.content.Context;
import com.bytedance.android.gamecp_business_api.bridge.IGameDownloadService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.JavaCalls;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.bullet.bridge.jsdownload.adapter.JsAppDownloadManagerWrapper;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GameDownloadService implements IGameDownloadService {
    public static volatile GameDownloadService LIZIZ;
    public Disposable LIZ;

    public static GameDownloadService LIZIZ() {
        if (LIZIZ == null) {
            synchronized (GameDownloadService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new GameDownloadService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.android.gamecp_business_api.bridge.IGameDownloadService
    public final boolean LJFF() {
        C19535811On c19535811On = C19535111Og.LIZ;
        return C19535111Og.LIZ.LIZJ();
    }

    @Override // com.bytedance.android.gamecp_business_api.bridge.IGameDownloadService
    public final boolean LJIIIIZZ() {
        C19535811On c19535811On = C19535111Og.LIZ;
        return C19535111Og.LIZ.LIZIZ();
    }

    public static IGameDownloadService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IGameDownloadService.class, false);
        if (serviceFromMap != null) {
            return (IGameDownloadService) serviceFromMap;
        }
        return LIZIZ();
    }

    public final void LIZJ(Context context) {
        if (!LJFF()) {
            return;
        }
        JavaCalls.callStaticMethod("com.bytedance.android.gamecp.business.init.GameDownloaderInitProxy", "init", context, new InterfaceC19543311Rk() { // from class: X.11Ri
        });
    }

    @Override // com.bytedance.android.gamecp_business_api.bridge.IGameDownloadService
    public final void LJII(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!LiveOuterService.LLLLLLIL().isLiveAvailable()) {
            this.LIZ = LiveOuterService.LLLLLLIL().LLILLIZIL(Boolean.FALSE).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39(this, context, 129), 91));
        } else {
            LIZJ(context);
        }
    }

    @Override // com.bytedance.android.gamecp_business_api.bridge.IGameDownloadService
    public final InterfaceC1568610qoS LJI(final Context context, final JsAppDownloadManagerWrapper jsAppDownloadManagerWrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!LiveOuterService.LLLLLLIL().isLiveAvailable()) {
            return new InterfaceC1568610qoS(context, jsAppDownloadManagerWrapper) { // from class: X.11Pr
                @Override // X.InterfaceC1568610qoS
                public final void LIZ(Context context2) {
                }

                @Override // X.InterfaceC1568610qoS
                public final void cancelDownload(JSONObject jSONObject) {
                }

                @Override // X.InterfaceC1568610qoS
                public final C11UI download(Context context2, JSONObject jSONObject) {
                    return null;
                }

                @Override // X.InterfaceC1568610qoS
                public final void onDestroy() {
                }

                @Override // X.InterfaceC1568610qoS
                public final void onPause() {
                }

                @Override // X.InterfaceC1568610qoS
                public final void subscribe(Context context2, JSONObject jSONObject) {
                }

                @Override // X.InterfaceC1568610qoS
                public final void unSubscribe(JSONObject jSONObject) {
                }

                @Override // X.InterfaceC1568610qoS
                public final void LIZIZ(C11U8 c11u8) {
                    if (c11u8 != null) {
                        c11u8.onFailed();
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(context, "context");
                }
            };
        }
        if (!LJFF()) {
            return new InterfaceC1568610qoS(context, jsAppDownloadManagerWrapper) { // from class: X.11Pr
                @Override // X.InterfaceC1568610qoS
                public final void LIZ(Context context2) {
                }

                @Override // X.InterfaceC1568610qoS
                public final void cancelDownload(JSONObject jSONObject) {
                }

                @Override // X.InterfaceC1568610qoS
                public final C11UI download(Context context2, JSONObject jSONObject) {
                    return null;
                }

                @Override // X.InterfaceC1568610qoS
                public final void onDestroy() {
                }

                @Override // X.InterfaceC1568610qoS
                public final void onPause() {
                }

                @Override // X.InterfaceC1568610qoS
                public final void subscribe(Context context2, JSONObject jSONObject) {
                }

                @Override // X.InterfaceC1568610qoS
                public final void unSubscribe(JSONObject jSONObject) {
                }

                @Override // X.InterfaceC1568610qoS
                public final void LIZIZ(C11U8 c11u8) {
                    if (c11u8 != null) {
                        c11u8.onFailed();
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(context, "context");
                }
            };
        }
        try {
            InterfaceC1568610qoS interfaceC1568610qoS = (InterfaceC1568610qoS) JavaCalls.callStaticMethod("com.bytedance.android.gamecp.business.init.GameDownloaderInitProxy", "createGameBridgeDownloadHandler", context, jsAppDownloadManagerWrapper);
            if (interfaceC1568610qoS != null) {
                return interfaceC1568610qoS;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.do.br.GameDownloadService", "realCreateBridgeDownloadHandler", "java/lang/Exception", ProfileManager.VERSION);
        }
        return new InterfaceC1568610qoS(context, jsAppDownloadManagerWrapper) { // from class: X.11Pr
            @Override // X.InterfaceC1568610qoS
            public final void LIZ(Context context2) {
            }

            @Override // X.InterfaceC1568610qoS
            public final void cancelDownload(JSONObject jSONObject) {
            }

            @Override // X.InterfaceC1568610qoS
            public final C11UI download(Context context2, JSONObject jSONObject) {
                return null;
            }

            @Override // X.InterfaceC1568610qoS
            public final void onDestroy() {
            }

            @Override // X.InterfaceC1568610qoS
            public final void onPause() {
            }

            @Override // X.InterfaceC1568610qoS
            public final void subscribe(Context context2, JSONObject jSONObject) {
            }

            @Override // X.InterfaceC1568610qoS
            public final void unSubscribe(JSONObject jSONObject) {
            }

            @Override // X.InterfaceC1568610qoS
            public final void LIZIZ(C11U8 c11u8) {
                if (c11u8 != null) {
                    c11u8.onFailed();
                }
            }

            {
                Intrinsics.checkNotNullParameter(context, "context");
            }
        };
    }
}
