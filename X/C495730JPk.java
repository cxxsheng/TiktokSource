package X;

import android.content.Context;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.model.BdpLatLng;
import com.byted.mgl.merge.service.model.BdpLocatePointStyle;
import com.byted.mgl.merge.service.model.BdpMap;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.component.nativeview.camera.Camera;
import com.minigame.merge.miniapp.webbridge.sync.map.MapParamParseException;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.option.ext.WebEventCallback;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0JPk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C495730JPk implements InterfaceC495720JPj {
    public static final C495730JPk LIZ = new C495730JPk();

    public final String[] LIZIZ() {
        return new String[]{"map", "canvas", "camera"};
    }

    @Override // X.InterfaceC495720JPj
    public final AbstractC495700JPh LIZ(final C484670Iso appContext, String componentName) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        if (Intrinsics.areEqual(componentName, "map")) {
            return new AbstractC495840JPv(appContext) { // from class: X.0wv4
                public C1803360wv5 b;

                @Override // X.AbstractC495840JPv, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    super.onStateChanged(lifecycleOwner, event);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(appContext);
                    Intrinsics.checkNotNullParameter(appContext, "miniAppContext");
                }

                @Override // X.AbstractC495840JPv, com.tt.miniapp.component.nativeview.BaseNativeComponent
                public final void onDestroy(WebEventCallback webEventCallback) {
                    C1803360wv5 c1803360wv5 = this.b;
                    Intrinsics.checkNotNull(c1803360wv5);
                    c1803360wv5.d.onDestroy();
                    c1803360wv5.d.stopLocation();
                }

                @Override // X.AbstractC495840JPv
                public final void onPagePause(LifecycleOwner owner) {
                    Intrinsics.checkNotNullParameter(owner, "owner");
                    super.onPagePause(owner);
                    C1803360wv5 c1803360wv5 = this.b;
                    Intrinsics.checkNotNull(c1803360wv5);
                    c1803360wv5.d.onPause();
                    c1803360wv5.d.stopLocation();
                }

                @Override // X.AbstractC495840JPv
                public final void onPageResume(LifecycleOwner owner) {
                    Intrinsics.checkNotNullParameter(owner, "owner");
                    super.onPageResume(owner);
                    C1803360wv5 c1803360wv5 = this.b;
                    Intrinsics.checkNotNull(c1803360wv5);
                    c1803360wv5.d.onResume();
                    c1803360wv5.d.startLocation();
                }

                @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
                public final void onUpdateView(ParamsProvider updateProperties, WebEventCallback webEventCallback) {
                    int iLIZIZ;
                    int iLIZIZ2;
                    int iLIZIZ3;
                    int iLIZIZ4;
                    Intrinsics.checkNotNullParameter(updateProperties, "updateProperties");
                    C1803360wv5 c1803360wv5 = this.b;
                    Intrinsics.checkNotNull(c1803360wv5);
                    c1803360wv5.getClass();
                    try {
                        C1803380wv7 c1803380wv7LIZ = C1803380wv7.LIZ(updateProperties);
                        if (c1803380wv7LIZ == null) {
                            webEventCallback.invokeHandler(C496060JQr.LIZ("updateMapContext", "map model parse fail", 201));
                            return;
                        }
                        if (c1803380wv7LIZ.LIZIZ) {
                            c1803360wv5.g = c1803380wv7LIZ.LIZ;
                        }
                        if (c1803360wv5.getMiniAppContext().getCurrentActivity() != null) {
                            C1CB3 c1cb3 = (C1CB3) c1803360wv5.getLayoutParams();
                            if (c1803380wv7LIZ.LJFF) {
                                iLIZIZ = (int) (C496360JRv.LIZIZ(c1803380wv7LIZ.LJ) - c1803360wv5.b.getWebScrollX());
                            } else {
                                iLIZIZ = c1cb3.LIZ;
                            }
                            if (c1803380wv7LIZ.LIZLLL) {
                                iLIZIZ2 = (int) (C496360JRv.LIZIZ(c1803380wv7LIZ.LIZJ) - c1803360wv5.b.getWebScrollY());
                            } else {
                                iLIZIZ2 = c1cb3.LIZIZ;
                            }
                            if (c1803380wv7LIZ.LJII) {
                                iLIZIZ3 = (int) C496360JRv.LIZIZ((float) c1803380wv7LIZ.LJI);
                            } else {
                                iLIZIZ3 = ((ViewGroup.LayoutParams) c1cb3).width;
                            }
                            if (c1803380wv7LIZ.LJIIIZ) {
                                iLIZIZ4 = (int) C496360JRv.LIZIZ((float) c1803380wv7LIZ.LJIIIIZZ);
                            } else {
                                iLIZIZ4 = ((ViewGroup.LayoutParams) c1cb3).height;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1803360wv5, new C1CB3(iLIZIZ3, iLIZIZ4, iLIZIZ, iLIZIZ2));
                        }
                        if (c1803380wv7LIZ.LJIILIIL || c1803380wv7LIZ.LJIIJJI) {
                            double d = c1803380wv7LIZ.LJIIL;
                            double d2 = c1803380wv7LIZ.LJIIJ;
                            if (C0JRK.LIZ(d, d2)) {
                                c1803360wv5.d.moveCameraToLatLng(new BdpLatLng(d, d2));
                            }
                        }
                        if (c1803380wv7LIZ.LJIIZILJ) {
                            c1803360wv5.d.cleanMarkers();
                            c1803360wv5.LIZIZ(c1803380wv7LIZ.LJIILLIIL);
                        }
                        if (c1803380wv7LIZ.LJIJI) {
                            c1803360wv5.d.cleanCircles();
                            c1803360wv5.LIZ(c1803380wv7LIZ.LJIJ);
                        }
                        if (c1803380wv7LIZ.LJIILL) {
                            c1803360wv5.d.setScale(c1803380wv7LIZ.LJIILJJIL);
                        }
                        if (c1803380wv7LIZ.LJIJJLI) {
                            BdpMap bdpMap = c1803360wv5.d;
                            BdpLocatePointStyle bdpLocatePointStyle = new BdpLocatePointStyle();
                            bdpLocatePointStyle.showMyLocation(c1803380wv7LIZ.LJIJJ);
                            bdpMap.setMyLocatePointStyle(bdpLocatePointStyle);
                        }
                        if (c1803380wv7LIZ.LJJ) {
                            c1803360wv5.d.cleanPolyLines();
                            c1803360wv5.LIZJ(c1803380wv7LIZ.LJIL);
                        }
                        if (c1803380wv7LIZ.LJJIFFI) {
                            c1803360wv5.LIZLLL(c1803380wv7LIZ.LJJI);
                        }
                        webEventCallback.invokeHandler(ApiCallbackData.Builder.createOk("updateMapContext").build().toString());
                    } catch (MapParamParseException e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.map.map3", "uv", "com/minigame/merge/miniapp/webbridge/sync/map/MapParamParseException", ProfileManager.VERSION);
                        webEventCallback.invokeHandler(C496060JQr.LIZ("updateMapContext", e.getMessage(), 201));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.mi.me.m.com3.na.map.map3", "uv", "java/lang/Throwable", ProfileManager.VERSION);
                        webEventCallback.invokeHandler(C496060JQr.LIZIZ("updateMapContext", th, 201));
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:23:0x016a  */
                /* JADX WARN: Removed duplicated region for block: B:26:0x017d  */
                /* JADX WARN: Removed duplicated region for block: B:29:0x0186  */
                /* JADX WARN: Removed duplicated region for block: B:32:0x018f  */
                /* JADX WARN: Removed duplicated region for block: B:35:0x0198  */
                @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final android.view.View onCreateView(android.content.Context r18, X.C1CCA r19, com.tt.miniapp.component.nativeview.ParamsProvider r20, com.tt.option.ext.WebEventCallback r21) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 490
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1803350wv4.onCreateView(android.content.Context, java.lang.Object, com.tt.miniapp.component.nativeview.ParamsProvider, com.tt.option.ext.WebEventCallback):android.view.View");
                }
            };
        }
        if (Intrinsics.areEqual(componentName, "camera")) {
            return new AbstractC495840JPv(appContext) { // from class: X.0wNX
                public Camera b;

                @Override // X.AbstractC495840JPv, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    super.onStateChanged(lifecycleOwner, event);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(appContext);
                    Intrinsics.checkNotNullParameter(appContext, "miniAppContext");
                }

                @Override // X.AbstractC495840JPv
                public final void onPageResume(LifecycleOwner owner) {
                    Intrinsics.checkNotNullParameter(owner, "owner");
                    super.onPageResume(owner);
                    final Camera camera = this.b;
                    Intrinsics.checkNotNull(camera);
                    if (camera.i.isAvailable()) {
                        TimonTransmit.android_view_View_post(camera, new Runnable() { // from class: X.0wNb
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                camera.LIZJ();
                            }
                        });
                    }
                }

                @Override // X.AbstractC495840JPv, com.tt.miniapp.component.nativeview.BaseNativeComponent
                public final void onDestroy(WebEventCallback webEventCallback) {
                    Camera camera = this.b;
                    Intrinsics.checkNotNull(camera);
                    getComponentId();
                    BdpHandler bdpHandler = camera.w;
                    if (bdpHandler != null) {
                        AsyncStackHandler.postAtFrontOfQueue(bdpHandler, new RunnableC1782610wNc(camera));
                    } else {
                        camera.LIZLLL();
                    }
                    Surface surface = camera.k;
                    if (surface != null) {
                        surface.release();
                    }
                    BdpHandler bdpHandler2 = camera.w;
                    if (bdpHandler2 != null) {
                        AsyncStackHandler.postAtFrontOfQueue(bdpHandler2, new RunnableC1782590wNa(camera));
                    }
                    PthreadHandlerThreadV2 pthreadHandlerThreadV2 = camera.x;
                    if (pthreadHandlerThreadV2 != null) {
                        pthreadHandlerThreadV2.quitSafely();
                    }
                }

                @Override // X.AbstractC495840JPv
                public final void onPagePause(LifecycleOwner owner) {
                    Intrinsics.checkNotNullParameter(owner, "owner");
                    super.onPagePause(owner);
                    Camera camera = this.b;
                    Intrinsics.checkNotNull(camera);
                    BdpHandler bdpHandler = camera.w;
                    if (bdpHandler != null) {
                        AsyncStackHandler.postAtFrontOfQueue(bdpHandler, new RunnableC1782610wNc(camera));
                    } else {
                        camera.LIZLLL();
                    }
                    Surface surface = camera.k;
                    if (surface != null) {
                        surface.release();
                    }
                    BdpHandler bdpHandler2 = camera.w;
                    if (bdpHandler2 != null) {
                        AsyncStackHandler.postAtFrontOfQueue(bdpHandler2, new RunnableC1782590wNa(camera));
                    }
                    try {
                        camera.c.publishEventToJsc("onCameraStop", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().putOpt("data", camera.e)));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.cam1.cam6", "ovpau", "org/json/JSONException", ProfileManager.VERSION);
                        AppBrandLogger.e("tmg_Camera", e);
                    }
                }

                @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
                public final void onUpdateView(ParamsProvider updateProperties, WebEventCallback webEventCallback) {
                    Intrinsics.checkNotNullParameter(updateProperties, "updateProperties");
                    Camera camera = this.b;
                    Intrinsics.checkNotNull(camera);
                    camera.getClass();
                    try {
                        if (camera.LJFF(C1782570wNY.LIZ(updateProperties), false)) {
                            camera.LIZJ();
                        }
                        webEventCallback.invokeHandler(C496020JQn.LIZLLL("updateCamera").LIZ().a);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.cam1.cam6", "uv", "java/lang/Exception", ProfileManager.VERSION);
                        AppBrandLogger.e("tmg_Camera", e);
                        webEventCallback.invokeHandler(C496040JQp.LIZIZ("updateCamera", e));
                    }
                }

                @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
                public final View onCreateView(Context context, C1CCA c1cca, ParamsProvider properties, WebEventCallback webEventCallback) throws JSONException {
                    C1CCA container = c1cca;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(container, "container");
                    Intrinsics.checkNotNullParameter(properties, "properties");
                    Camera camera = new Camera(this, container, getWebViewId());
                    this.b = camera;
                    Intrinsics.checkNotNull(camera);
                    try {
                        camera.LIZIZ();
                        TextureView textureView = new TextureView(camera.getContext());
                        camera.i = textureView;
                        textureView.setSurfaceTextureListener(camera.z);
                        camera.addView(camera.i, new FrameLayout.LayoutParams(-1, -1));
                        camera.d.addView(camera);
                        camera.LJFF(C1782570wNY.LIZ(properties), true);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.putOpt("cameraViewId", Integer.valueOf(camera.a)).putOpt("maxZoom", Float.valueOf(camera.getMaxZoom()));
                        C496020JQn c496020JQnLIZLLL = C496020JQn.LIZLLL("insertCamera");
                        c496020JQnLIZLLL.LIZLLL = jSONObject;
                        webEventCallback.invokeHandler(c496020JQnLIZLLL.LIZ().a);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.cam1.cam6", "av", "java/lang/Exception", ProfileManager.VERSION);
                        AppBrandLogger.e("tmg_Camera", e);
                        webEventCallback.invokeHandler(C496040JQp.LIZIZ("insertCamera", e));
                    }
                    Camera camera2 = this.b;
                    Intrinsics.checkNotNull(camera2);
                    return camera2;
                }
            };
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Default component factory flavor can't create component for ");
        sb.append(componentName);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
