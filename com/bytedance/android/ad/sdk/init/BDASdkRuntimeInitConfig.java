package com.bytedance.android.ad.sdk.init;

import X.C1545400qD1;
import X.C1552990qPG;
import X.C1560970qc8;
import X.C1561690qdI;
import X.C1564390qhe;
import X.C1571740qtV;
import X.C19883312k8;
import X.C19883512kA;
import X.C21387218g7;
import X.C21387718gC;
import X.C21388018gF;
import X.C21480818vD;
import X.C443110HJa;
import X.C538520KxT;
import X.InterfaceC1541820q7F;
import X.InterfaceC1561750qdO;
import X.InterfaceC19567611aJ;
import X.InterfaceC21360518bo;
import X.InterfaceC21387418g9;
import X.InterfaceC21387918gE;
import X.InterfaceC21431518nG;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.adtracker.AdTrackerSDK;
import com.bytedance.android.ad.adtracker.model.C2STrackEvent;
import com.bytedance.android.ad.sdk.api.IAdEventDepend;
import com.bytedance.android.ad.sdk.api.IAdNetworkDepend;
import com.bytedance.android.ad.sdk.api.IAdTrackerDepend;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.android.ad.sdk.api.applog.IAppLogDepend;
import com.bytedance.android.ad.sdk.api.forest.AdForestRequestParams;
import com.bytedance.android.ad.sdk.api.forest.IAdForestDepend;
import com.bytedance.android.ad.sdk.api.gecko.AdGeckoUtils;
import com.bytedance.android.ad.sdk.api.location.IAdLocationDepend;
import com.bytedance.android.ad.sdk.api.miniapp.IAdMiniAppDepend;
import com.bytedance.android.ad.sdk.api.monitor.IAdHostMonitorDepend;
import com.bytedance.android.ad.sdk.api.permission.IAdPermissionDepend;
import com.bytedance.android.ad.sdk.api.router.IAdRouterDepend;
import com.bytedance.android.ad.sdk.api.test.IAdLocalTestDepend;
import com.bytedance.android.ad.sdk.api.thread.IAdThreadExecutorDepend;
import com.bytedance.android.ad.sdk.api.ui.IAdHostUIDepend;
import com.bytedance.android.ad.sdk.api.user.IAdTeenModeDepend;
import com.bytedance.android.ad.sdk.api.user.IAdUserDepend;
import com.bytedance.android.ad.sdk.api.video.IAdVideoStatusListener;
import com.bytedance.android.ad.sdk.api.video.IAdVideoView;
import com.bytedance.android.ad.sdk.api.webview.IAdWebViewDepend;
import com.bytedance.android.ad.sdk.impl.ADALogDepend;
import com.bytedance.android.ad.sdk.impl.ALogDepend;
import com.bytedance.android.ad.sdk.impl.AdSDKMonitorDepend;
import com.bytedance.android.ad.sdk.impl.image.AdImageDepend;
import com.bytedance.android.ad.sdk.impl.settings.SettingsManager;
import com.bytedance.android.ad.sdk.impl.settings.SettingsManagerType;
import com.bytedance.android.ad.sdk.model.AdTrackEventModel;
import com.bytedance.android.ad.sdk.model.UserInfo;
import com.bytedance.android.ad.sdk.screenshot.AdScreenShotMonitor;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.ForestConfig;
import com.bytedance.forest.model.RequestOperation;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.forest.pollyfill.NetWorker;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoConfig;
import com.bytedance.ies.android.base.runtime.depend.AbsMonitorDepend;
import com.bytedance.ies.android.base.runtime.depend.DialogBuilder;
import com.bytedance.ies.android.base.runtime.depend.IALogDepend;
import com.bytedance.ies.android.base.runtime.depend.IAdThirdTrackerDepend;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.android.base.runtime.depend.IHostRouterDepend;
import com.bytedance.ies.android.base.runtime.depend.IHostStyleUIDepend;
import com.bytedance.ies.android.base.runtime.depend.IPermissionDepend;
import com.bytedance.ies.android.base.runtime.depend.IPermissionRequestCallback;
import com.bytedance.ies.android.base.runtime.depend.IPointDepend;
import com.bytedance.ies.android.base.runtime.depend.IThreadPoolExecutorDepend;
import com.bytedance.ies.android.base.runtime.depend.IUserDepend;
import com.bytedance.ies.android.base.runtime.depend.PointModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.ttvideoengine.IPreLoaderItemCallBackListener;
import com.ss.ttvideoengine.PreLoaderItemCallBackInfo;
import com.ss.ttvideoengine.PreloaderVidItem;
import com.ss.ttvideoengine.PreloaderVideoModelItem;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.utils.Error;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* loaded from: classes50.dex */
public class BDASdkRuntimeInitConfig {
    public final IAppContextDepend LIZ;
    public final C1561690qdI LIZIZ;
    public IAdNetworkDepend LIZJ;
    public final AdImageDepend LIZLLL;
    public IAdEventDepend LJ;
    public IAdTrackerDepend LJFF;
    public final ALogDepend LJI;
    public final AdSDKMonitorDepend LJII;
    public final C21387718gC LJIIIIZZ;
    public final C21388018gF LJIIIZ;
    public final C21480818vD LJIIJ;
    public IAppLogDepend LJIIJJI;
    public final C1564390qhe LJIIL;
    public final C1560970qc8 LJIILIIL;
    public IAdLocationDepend LJIILJJIL;
    public IAdPermissionDepend LJIILL;
    public IAdThreadExecutorDepend LJIILLIIL;
    public IAdWebViewDepend LJIIZILJ;
    public final C443110HJa LJIJ;
    public InterfaceC21360518bo LJIJI;
    public final C21387218g7 LJIJJ;
    public IAdRouterDepend LJIJJLI;
    public IAdUserDepend LJIL;
    public IAdHostMonitorDepend LJJ;
    public IAdHostUIDepend LJJI;
    public IAdMiniAppDepend LJJIFFI;
    public IAdLocalTestDepend LJJII;
    public IAdTeenModeDepend LJJIII;

    public final void setAdHostMonitorDepend(IAdHostMonitorDepend iAdHostMonitorDepend) {
        this.LJJ = iAdHostMonitorDepend;
    }

    public final void setAdHostUIDepend(IAdHostUIDepend iAdHostUIDepend) {
        this.LJJI = iAdHostUIDepend;
    }

    public final void setAdLocalTestDepend(IAdLocalTestDepend iAdLocalTestDepend) {
        this.LJJII = iAdLocalTestDepend;
    }

    public final void setAdMiniAppDepend(IAdMiniAppDepend iAdMiniAppDepend) {
        this.LJJIFFI = iAdMiniAppDepend;
    }

    public final void setAdRouterDepend(IAdRouterDepend iAdRouterDepend) {
        this.LJIJJLI = iAdRouterDepend;
    }

    public final void setAdTeenModeDepend(IAdTeenModeDepend iAdTeenModeDepend) {
        this.LJJIII = iAdTeenModeDepend;
    }

    public final void setAdUserDepend(IAdUserDepend iAdUserDepend) {
        this.LJIL = iAdUserDepend;
    }

    public final void setAdEventDepend(IAdEventDepend iAdEventDepend) {
        Intrinsics.checkNotNullParameter(iAdEventDepend, "<set-?>");
        this.LJ = iAdEventDepend;
    }

    public final void setAdLocationDepend(IAdLocationDepend iAdLocationDepend) {
        Intrinsics.checkNotNullParameter(iAdLocationDepend, "<set-?>");
        this.LJIILJJIL = iAdLocationDepend;
    }

    public final void setAdNetworkDepend(IAdNetworkDepend iAdNetworkDepend) {
        Intrinsics.checkNotNullParameter(iAdNetworkDepend, "<set-?>");
        this.LIZJ = iAdNetworkDepend;
    }

    public final void setAdPermissionDepend(IAdPermissionDepend iAdPermissionDepend) {
        Intrinsics.checkNotNullParameter(iAdPermissionDepend, "<set-?>");
        this.LJIILL = iAdPermissionDepend;
    }

    public final void setAdThreadExecutorDepend(IAdThreadExecutorDepend iAdThreadExecutorDepend) {
        Intrinsics.checkNotNullParameter(iAdThreadExecutorDepend, "<set-?>");
        this.LJIILLIIL = iAdThreadExecutorDepend;
    }

    public final void setAdTrackerDepend(IAdTrackerDepend iAdTrackerDepend) {
        Intrinsics.checkNotNullParameter(iAdTrackerDepend, "<set-?>");
        this.LJFF = iAdTrackerDepend;
    }

    public final void setAdWebViewDepend(IAdWebViewDepend iAdWebViewDepend) {
        Intrinsics.checkNotNullParameter(iAdWebViewDepend, "<set-?>");
        this.LJIIZILJ = iAdWebViewDepend;
    }

    public final void setAppLogDepend(IAppLogDepend iAppLogDepend) {
        Intrinsics.checkNotNullParameter(iAppLogDepend, "<set-?>");
        this.LJIIJJI = iAppLogDepend;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0qdI] */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.18vD] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0qc8] */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.0HJa] */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.18g7] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.18gC] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.18gF] */
    public BDASdkRuntimeInitConfig(IAppContextDepend appContextDepend) {
        Intrinsics.checkNotNullParameter(appContextDepend, "appContextDepend");
        this.LIZ = appContextDepend;
        this.LIZIZ = new InterfaceC1561750qdO() { // from class: X.0qdI
            @Override // X.InterfaceC1561750qdO
            public final boolean LIZ() {
                if (C1544500qBZ.LJIIL) {
                    return true;
                }
                try {
                    C1561680qdH c1561680qdH = new C1561680qdH();
                    c1561680qdH.LJI = new IAdThirdTrackerDepend() { // from class: X.0qvK
                        @Override // com.bytedance.ies.android.base.runtime.depend.IAdThirdTrackerDepend
                        public final void track(String trackLabel, List<String> list, Long l, String str, JSONObject jSONObject) {
                            long jLongValue;
                            Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
                            IAdTrackerDepend iAdTrackerDepend = (IAdTrackerDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdTrackerDepend.class));
                            if (iAdTrackerDepend != null) {
                                if (l != null) {
                                    jLongValue = l.longValue();
                                } else {
                                    jLongValue = 0;
                                }
                                iAdTrackerDepend.onC2SEvent(new AdTrackEventModel(trackLabel, list, jLongValue, str, jSONObject, true, -1L, null));
                            }
                        }
                    };
                    c1561680qdH.LJIIJJI = new IALogDepend() { // from class: X.18bn
                        @Override // com.bytedance.ies.android.base.runtime.depend.IALogDepend
                        public final void d(String tag, String str) {
                            Intrinsics.checkNotNullParameter(tag, "tag");
                            com.bytedance.android.ad.sdk.api.IALogDepend iALogDepend = (com.bytedance.android.ad.sdk.api.IALogDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(com.bytedance.android.ad.sdk.api.IALogDepend.class));
                            if (iALogDepend != null) {
                                iALogDepend.d(tag, str);
                            }
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IALogDepend
                        public final void i(String tag, String str) {
                            Intrinsics.checkNotNullParameter(tag, "tag");
                            com.bytedance.android.ad.sdk.api.IALogDepend iALogDepend = (com.bytedance.android.ad.sdk.api.IALogDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(com.bytedance.android.ad.sdk.api.IALogDepend.class));
                            if (iALogDepend != null) {
                                iALogDepend.i(tag, str);
                            }
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IALogDepend
                        public final void v(String tag, String str) {
                            Intrinsics.checkNotNullParameter(tag, "tag");
                            com.bytedance.android.ad.sdk.api.IALogDepend iALogDepend = (com.bytedance.android.ad.sdk.api.IALogDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(com.bytedance.android.ad.sdk.api.IALogDepend.class));
                            if (iALogDepend != null) {
                                iALogDepend.v(tag, str);
                            }
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IALogDepend
                        public final void e(String tag, String str, Throwable th) {
                            Intrinsics.checkNotNullParameter(tag, "tag");
                            com.bytedance.android.ad.sdk.api.IALogDepend iALogDepend = (com.bytedance.android.ad.sdk.api.IALogDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(com.bytedance.android.ad.sdk.api.IALogDepend.class));
                            if (iALogDepend != null) {
                                iALogDepend.e(tag, str, th);
                            }
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IALogDepend
                        public final void w(String tag, String str, Throwable th) {
                            Intrinsics.checkNotNullParameter(tag, "tag");
                            com.bytedance.android.ad.sdk.api.IALogDepend iALogDepend = (com.bytedance.android.ad.sdk.api.IALogDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(com.bytedance.android.ad.sdk.api.IALogDepend.class));
                            if (iALogDepend != null) {
                                iALogDepend.w(tag, str, th);
                            }
                        }
                    };
                    c1561680qdH.LIZIZ = new com.bytedance.ies.android.base.runtime.depend.IAppLogDepend() { // from class: X.0qtT
                        @Override // com.bytedance.ies.android.base.runtime.depend.IAppLogDepend
                        public final String getCategory(boolean z) {
                            return "umeng";
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IAppLogDepend
                        public final ExecutorService getLogThreadPool() {
                            IAdThreadExecutorDepend iAdThreadExecutorDepend = (IAdThreadExecutorDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdThreadExecutorDepend.class));
                            if (iAdThreadExecutorDepend != null) {
                                return iAdThreadExecutorDepend.getNormalThreadExecutor();
                            }
                            return null;
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IAppLogDepend
                        public final void onEventV3Bundle(String eventName, Bundle bundle) {
                            Intrinsics.checkNotNullParameter(eventName, "eventName");
                            TrackerAttributionWrapper.LIZ(eventName, bundle, "com.bytedance.android.ad.sdk.impl.baseruntime.AppLogDependCompat", "com.bytedance.android.ad.sdk.impl.baseruntime.AppLogDependCompat", "onEventV3Bundle", "(Ljava/lang/String;Landroid/os/Bundle;)V");
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IAppLogDepend
                        public final void onEventV3Json(String eventName, JSONObject jSONObject) {
                            Intrinsics.checkNotNullParameter(eventName, "eventName");
                            IAdEventDepend iAdEventDepend = (IAdEventDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdEventDepend.class));
                            if (iAdEventDepend != null) {
                                iAdEventDepend.onEventV3(eventName, jSONObject);
                            }
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IAppLogDepend
                        public final void onEventV3Map(String eventName, Map<String, String> map) {
                            JSONObject jSONObject;
                            Intrinsics.checkNotNullParameter(eventName, "eventName");
                            IAdEventDepend iAdEventDepend = (IAdEventDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdEventDepend.class));
                            if (iAdEventDepend != null) {
                                if (map != null) {
                                    jSONObject = new JSONObject(map);
                                } else {
                                    jSONObject = null;
                                }
                                iAdEventDepend.onEventV3(eventName, jSONObject);
                            }
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IAppLogDepend
                        public final void putCommonParams(Map<String, String> params, boolean z) {
                            Intrinsics.checkNotNullParameter(params, "params");
                            IAdNetworkDepend iAdNetworkDepend = (IAdNetworkDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdNetworkDepend.class));
                            if (iAdNetworkDepend != null) {
                                iAdNetworkDepend.putCommonParams(MapsKt__MapsKt.toMutableMap(params), z);
                            }
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IAppLogDepend
                        public final void appendCommonParams(StringBuilder strBuilder, boolean z) {
                            String strAddCommonParams;
                            Intrinsics.checkNotNullParameter(strBuilder, "strBuilder");
                            String string = strBuilder.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "strBuilder.toString()");
                            IAdNetworkDepend iAdNetworkDepend = (IAdNetworkDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdNetworkDepend.class));
                            if (iAdNetworkDepend != null && (strAddCommonParams = iAdNetworkDepend.addCommonParams(string, z)) != null && strAddCommonParams.length() > 0) {
                                strBuilder.delete(0, strBuilder.length());
                                strBuilder.append(strAddCommonParams);
                            }
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IAppLogDepend
                        public final void onEventV1(Context context, String tag, String str, String str2, String str3, long j, JSONObject jSONObject) {
                            long j2;
                            Object objCreateFailure;
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(tag, "tag");
                            IAdEventDepend iAdEventDepend = (IAdEventDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdEventDepend.class));
                            if (iAdEventDepend != null) {
                                if (str3 == null) {
                                    j2 = 0;
                                } else {
                                    try {
                                        j2 = Long.parseLong(str3);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.a.ad.sd.im.baseruntime.AppLogDependCompat", "onEventV1", "java/lang/Throwable", ProfileManager.VERSION);
                                        objCreateFailure = ResultKt.createFailure(th);
                                        Result.m1866constructorimpl(objCreateFailure);
                                    }
                                }
                                objCreateFailure = Long.valueOf(j2);
                                Result.m1866constructorimpl(objCreateFailure);
                                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                                    objCreateFailure = 0L;
                                }
                                iAdEventDepend.onAdEvent(tag, str2, ((Number) objCreateFailure).longValue(), j, jSONObject, str);
                            }
                        }
                    };
                    c1561680qdH.LJIIL = new InterfaceC603002Gr() { // from class: X.0qdL
                    };
                    c1561680qdH.LIZ = new IHostContextDepend() { // from class: X.0q8a
                        @Override // com.bytedance.ies.android.base.runtime.depend.IHostContextDepend
                        public final Context getApplicationContext() {
                            Context applicationContext = getApplication().getApplicationContext();
                            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplication().applicationContext");
                            return applicationContext;
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IHostContextDepend
                        public final int getAppId() {
                            String appId;
                            IAppContextDepend iAppContextDepend = (IAppContextDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAppContextDepend.class));
                            if (iAppContextDepend != null && (appId = iAppContextDepend.getAppId()) != null) {
                                return Integer.parseInt(appId);
                            }
                            return 0;
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IHostContextDepend
                        public final String getAppName() {
                            String appName;
                            IAppContextDepend iAppContextDepend = (IAppContextDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAppContextDepend.class));
                            if (iAppContextDepend == null || (appName = iAppContextDepend.getAppName()) == null) {
                                return "";
                            }
                            return appName;
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IHostContextDepend
                        public final String getBoeChannel() {
                            String strLIZ;
                            IAdLocalTestDepend iAdLocalTestDepend = (IAdLocalTestDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdLocalTestDepend.class));
                            if (iAdLocalTestDepend == null || (strLIZ = iAdLocalTestDepend.LIZ()) == null) {
                                return "";
                            }
                            return strLIZ;
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IHostContextDepend
                        public final String getChannel() {
                            String channel;
                            IAppContextDepend iAppContextDepend = (IAppContextDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAppContextDepend.class));
                            if (iAppContextDepend == null || (channel = iAppContextDepend.getChannel()) == null) {
                                return "";
                            }
                            return channel;
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IHostContextDepend
                        public final String getCurrentTelcomCarrier() {
                            IAdUserDepend iAdUserDepend = (IAdUserDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdUserDepend.class));
                            if (iAdUserDepend != null) {
                                return iAdUserDepend.getCurrentTelecomCarrier();
                            }
                            return null;
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IHostContextDepend
                        public final String getDeviceId() {
                            String deviceId;
                            IAppContextDepend iAppContextDepend = (IAppContextDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAppContextDepend.class));
                            if (iAppContextDepend == null || (deviceId = iAppContextDepend.getDeviceId()) == null) {
                                return "";
                            }
                            return deviceId;
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IHostContextDepend
                        public final String getLanguage() {
                            String language;
                            IAppContextDepend iAppContextDepend = (IAppContextDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAppContextDepend.class));
                            if (iAppContextDepend == null || (language = iAppContextDepend.getLanguage()) == null) {
                                return "";
                            }
                            return language;
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IHostContextDepend
                        public final String getPPEChannel() {
                            String pPEChannel;
                            IAdLocalTestDepend iAdLocalTestDepend = (IAdLocalTestDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdLocalTestDepend.class));
                            if (iAdLocalTestDepend == null || (pPEChannel = iAdLocalTestDepend.getPPEChannel()) == null) {
                                return "";
                            }
                            return pPEChannel;
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IHostContextDepend
                        public final String getPackageName() {
                            String packageName;
                            IAppContextDepend iAppContextDepend = (IAppContextDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAppContextDepend.class));
                            if (iAppContextDepend == null || (packageName = iAppContextDepend.getPackageName()) == null) {
                                return "";
                            }
                            return packageName;
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IHostContextDepend
                        public final String getRegion() {
                            String region;
                            IAdLocationDepend iAdLocationDepend = (IAdLocationDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdLocationDepend.class));
                            if (iAdLocationDepend == null || (region = iAdLocationDepend.getRegion()) == null) {
                                return "";
                            }
                            return region;
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IHostContextDepend
                        public final String getSkinName() {
                            String skinName;
                            IAdHostUIDepend iAdHostUIDepend = (IAdHostUIDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdHostUIDepend.class));
                            if (iAdHostUIDepend == null || (skinName = iAdHostUIDepend.getSkinName()) == null) {
                                return "";
                            }
                            return skinName;
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IHostContextDepend
                        public final String getSkinType() {
                            String skinType;
                            IAdHostUIDepend iAdHostUIDepend = (IAdHostUIDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdHostUIDepend.class));
                            if (iAdHostUIDepend == null || (skinType = iAdHostUIDepend.getSkinType()) == null) {
                                return "";
                            }
                            return skinType;
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IHostContextDepend
                        public final String getUpdateVersion() {
                            String updateVersionCode;
                            IAppContextDepend iAppContextDepend = (IAppContextDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAppContextDepend.class));
                            if (iAppContextDepend == null || (updateVersionCode = iAppContextDepend.getUpdateVersionCode()) == null) {
                                return "";
                            }
                            return updateVersionCode;
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IHostContextDepend
                        public final String getUserAgent() {
                            IAdWebViewDepend iAdWebViewDepend = (IAdWebViewDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdWebViewDepend.class));
                            if (iAdWebViewDepend != null) {
                                return iAdWebViewDepend.LIZ();
                            }
                            return null;
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IHostContextDepend
                        public final long getVersionCode() {
                            String versionCode;
                            IAppContextDepend iAppContextDepend = (IAppContextDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAppContextDepend.class));
                            if (iAppContextDepend != null && (versionCode = iAppContextDepend.getVersionCode()) != null) {
                                return Long.parseLong(versionCode);
                            }
                            return 0L;
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IHostContextDepend
                        public final String getVersionName() {
                            String versionName;
                            IAppContextDepend iAppContextDepend = (IAppContextDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAppContextDepend.class));
                            if (iAppContextDepend == null || (versionName = iAppContextDepend.getVersionName()) == null) {
                                return "";
                            }
                            return versionName;
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IHostContextDepend
                        public final boolean isBoeEnable() {
                            IAdLocalTestDepend iAdLocalTestDepend = (IAdLocalTestDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdLocalTestDepend.class));
                            if (iAdLocalTestDepend == null || !iAdLocalTestDepend.isBOEEnable()) {
                                return false;
                            }
                            return true;
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IHostContextDepend
                        public final boolean isDebuggable() {
                            IAppContextDepend iAppContextDepend = (IAppContextDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAppContextDepend.class));
                            if (iAppContextDepend == null || !iAppContextDepend.isDebug()) {
                                return false;
                            }
                            return true;
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IHostContextDepend
                        public final boolean isMiniAppEnable() {
                            IAdMiniAppDepend iAdMiniAppDepend = (IAdMiniAppDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdMiniAppDepend.class));
                            if (iAdMiniAppDepend == null || !iAdMiniAppDepend.isEnable()) {
                                return false;
                            }
                            return true;
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IHostContextDepend
                        public final boolean isPPEEnable() {
                            IAdLocalTestDepend iAdLocalTestDepend = (IAdLocalTestDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdLocalTestDepend.class));
                            if (iAdLocalTestDepend == null || !iAdLocalTestDepend.isPPEEnable()) {
                                return false;
                            }
                            return true;
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IHostContextDepend
                        public final boolean isTeenMode() {
                            IAdTeenModeDepend iAdTeenModeDepend = (IAdTeenModeDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdTeenModeDepend.class));
                            if (iAdTeenModeDepend == null || !iAdTeenModeDepend.isTeenModeOn()) {
                                return false;
                            }
                            return true;
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IHostContextDepend
                        public final Application getApplication() {
                            Application application;
                            IAppContextDepend iAppContextDepend = (IAppContextDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAppContextDepend.class));
                            Context applicationContext = null;
                            if (iAppContextDepend != null) {
                                applicationContext = iAppContextDepend.getApplicationContext();
                            }
                            if (!(applicationContext instanceof Application) || (application = (Application) applicationContext) == null) {
                                return new Application();
                            }
                            return application;
                        }
                    };
                    c1561680qdH.LJII = new IHostRouterDepend() { // from class: X.0qXc
                        @Override // com.bytedance.ies.android.base.runtime.depend.IHostRouterDepend
                        public final boolean isHostScheme(String schema) {
                            Intrinsics.checkNotNullParameter(schema, "schema");
                            IAdRouterDepend iAdRouterDepend = (IAdRouterDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdRouterDepend.class));
                            if (iAdRouterDepend == null || !iAdRouterDepend.isHostScheme(schema)) {
                                return false;
                            }
                            return true;
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IHostRouterDepend
                        public final boolean openHostScheme(String openUrl) {
                            Context applicationContext;
                            IAdRouterDepend iAdRouterDepend;
                            Intrinsics.checkNotNullParameter(openUrl, "openUrl");
                            IAppContextDepend iAppContextDepend = (IAppContextDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAppContextDepend.class));
                            if (iAppContextDepend == null || (applicationContext = iAppContextDepend.getApplicationContext()) == null || (iAdRouterDepend = (IAdRouterDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdRouterDepend.class))) == null || !iAdRouterDepend.LIZ(applicationContext, openUrl)) {
                                return false;
                            }
                            return true;
                        }
                    };
                    c1561680qdH.LJFF = new IHostStyleUIDepend() { // from class: X.0q9s
                        @Override // com.bytedance.ies.android.base.runtime.depend.IHostStyleUIDepend
                        public final View getContainerLoadingView(Context context) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            IAdWebViewDepend iAdWebViewDepend = (IAdWebViewDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdWebViewDepend.class));
                            if (iAdWebViewDepend != null) {
                                return iAdWebViewDepend.createLoadingView(context);
                            }
                            return null;
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IHostStyleUIDepend
                        public final Dialog showDialog(DialogBuilder dialogBuilder) {
                            Intrinsics.checkNotNullParameter(dialogBuilder, "dialogBuilder");
                            IAdHostUIDepend iAdHostUIDepend = (IAdHostUIDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdHostUIDepend.class));
                            if (iAdHostUIDepend != null) {
                                return iAdHostUIDepend.LIZ(new C1545810qDg(dialogBuilder.getContext(), dialogBuilder.getTitle(), dialogBuilder.getMessage(), dialogBuilder.getPositiveBtnText(), dialogBuilder.getPositiveClickListener(), dialogBuilder.getNegativeBtnText(), dialogBuilder.getNegativeClickListener(), dialogBuilder.getCancelListener(), dialogBuilder.getCancelOnTouchOutside()));
                            }
                            return null;
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IHostStyleUIDepend
                        public final Boolean showToast(Context context, String message) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(message, "message");
                            IAdHostUIDepend iAdHostUIDepend = (IAdHostUIDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdHostUIDepend.class));
                            if (iAdHostUIDepend != null) {
                                iAdHostUIDepend.showToast(context, message);
                            }
                            return Boolean.TRUE;
                        }
                    };
                    c1561680qdH.LIZJ = new AbsMonitorDepend() { // from class: X.0qdJ
                        @Override // com.bytedance.ies.android.base.runtime.depend.IMonitorDepend
                        public final void monitorCommonLog(String logType, JSONObject jSONObject) {
                            Intrinsics.checkNotNullParameter(logType, "logType");
                            IAdHostMonitorDepend iAdHostMonitorDepend = (IAdHostMonitorDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdHostMonitorDepend.class));
                            if (iAdHostMonitorDepend != null) {
                                iAdHostMonitorDepend.monitorCommonLog(logType, jSONObject);
                            }
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IMonitorDepend
                        public final void ensureNotReachHere(Throwable e, String str, Map<String, String> map) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            IAdHostMonitorDepend iAdHostMonitorDepend = (IAdHostMonitorDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdHostMonitorDepend.class));
                            if (iAdHostMonitorDepend != null) {
                                iAdHostMonitorDepend.ensureNotReachHere(e, str, map);
                            }
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IMonitorDepend
                        public final void monitorStatusRate(String serviceName, int i, JSONObject jSONObject) {
                            Intrinsics.checkNotNullParameter(serviceName, "serviceName");
                            IAdHostMonitorDepend iAdHostMonitorDepend = (IAdHostMonitorDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdHostMonitorDepend.class));
                            if (iAdHostMonitorDepend != null) {
                                iAdHostMonitorDepend.monitorStatusRate(serviceName, i, jSONObject);
                            }
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.AbsMonitorDepend
                        public final void monitorEvent(String serviceName, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
                            Intrinsics.checkNotNullParameter(serviceName, "serviceName");
                            IAdHostMonitorDepend iAdHostMonitorDepend = (IAdHostMonitorDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdHostMonitorDepend.class));
                            if (iAdHostMonitorDepend != null) {
                                iAdHostMonitorDepend.monitorEvent(serviceName, jSONObject2, jSONObject, jSONObject3);
                            }
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IMonitorDepend
                        public final void monitorStatusAndDuration(String serviceName, int i, JSONObject jSONObject, JSONObject jSONObject2) {
                            Intrinsics.checkNotNullParameter(serviceName, "serviceName");
                            IAdHostMonitorDepend iAdHostMonitorDepend = (IAdHostMonitorDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdHostMonitorDepend.class));
                            if (iAdHostMonitorDepend != null) {
                                iAdHostMonitorDepend.monitorStatusAndDuration(serviceName, i, jSONObject, jSONObject2);
                            }
                        }
                    };
                    c1561680qdH.LJ = new C1571710qtS();
                    c1561680qdH.LJIIIIZZ = new IPermissionDepend() { // from class: X.0KXB
                        @Override // com.bytedance.ies.android.base.runtime.depend.IPermissionDepend
                        public final boolean requestPermission(Activity activity, final IPermissionRequestCallback requestListener, String... permissions) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            Intrinsics.checkNotNullParameter(requestListener, "requestListener");
                            Intrinsics.checkNotNullParameter(permissions, "permissions");
                            IAdPermissionDepend iAdPermissionDepend = (IAdPermissionDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdPermissionDepend.class));
                            if (iAdPermissionDepend != null) {
                                iAdPermissionDepend.requestPermission(activity, CollectionsKt___CollectionsKt.filterNotNull(ArraysKt___ArraysKt.toList(permissions)), new C0KY8() { // from class: X.0Jek
                                    @Override // X.C0KY8
                                    public final void onResult(boolean z, List<String> grantedList, List<String> deniedList) {
                                        Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                                        Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                                        requestListener.onPermissionsGrant((String[]) grantedList.toArray(new String[0]));
                                    }
                                });
                                return true;
                            }
                            return true;
                        }
                    };
                    c1561680qdH.LJIIIZ = new IPointDepend() { // from class: X.0qdK
                        @Override // com.bytedance.ies.android.base.runtime.depend.IPointDepend
                        public final PointModel getCurrentPoint() {
                            Location lastKnownLocation;
                            IAdLocationDepend iAdLocationDepend = (IAdLocationDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdLocationDepend.class));
                            if (iAdLocationDepend != null && (lastKnownLocation = iAdLocationDepend.getLastKnownLocation()) != null) {
                                return new PointModel(lastKnownLocation.getLongitude(), lastKnownLocation.getLatitude());
                            }
                            return null;
                        }
                    };
                    c1561680qdH.LIZLLL = new IThreadPoolExecutorDepend() { // from class: X.0qtU
                        @Override // com.bytedance.ies.android.base.runtime.depend.IThreadPoolExecutorDepend
                        public final ExecutorService getCPUThreadExecutor() {
                            ExecutorService cPUThreadExecutor;
                            IAdThreadExecutorDepend iAdThreadExecutorDepend = (IAdThreadExecutorDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdThreadExecutorDepend.class));
                            if (iAdThreadExecutorDepend == null || (cPUThreadExecutor = iAdThreadExecutorDepend.getCPUThreadExecutor()) == null) {
                                ExecutorService cPUThreadPool = TTExecutors.getCPUThreadPool();
                                Intrinsics.checkNotNullExpressionValue(cPUThreadPool, "getCPUThreadPool()");
                                return cPUThreadPool;
                            }
                            return cPUThreadExecutor;
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IThreadPoolExecutorDepend
                        public final ExecutorService getIOThreadExecutor() {
                            ExecutorService iOThreadExecutor;
                            IAdThreadExecutorDepend iAdThreadExecutorDepend = (IAdThreadExecutorDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdThreadExecutorDepend.class));
                            if (iAdThreadExecutorDepend == null || (iOThreadExecutor = iAdThreadExecutorDepend.getIOThreadExecutor()) == null) {
                                ExecutorService iOThreadPool = TTExecutors.getIOThreadPool();
                                Intrinsics.checkNotNullExpressionValue(iOThreadPool, "getIOThreadPool()");
                                return iOThreadPool;
                            }
                            return iOThreadExecutor;
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IThreadPoolExecutorDepend
                        public final ExecutorService getNormalThreadExecutor() {
                            ExecutorService normalThreadExecutor;
                            IAdThreadExecutorDepend iAdThreadExecutorDepend = (IAdThreadExecutorDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdThreadExecutorDepend.class));
                            if (iAdThreadExecutorDepend == null || (normalThreadExecutor = iAdThreadExecutorDepend.getNormalThreadExecutor()) == null) {
                                ExecutorService normalExecutor = TTExecutors.getNormalExecutor();
                                Intrinsics.checkNotNullExpressionValue(normalExecutor, "getNormalExecutor()");
                                return normalExecutor;
                            }
                            return normalThreadExecutor;
                        }
                    };
                    c1561680qdH.LJIIJ = new IUserDepend() { // from class: X.11b7
                        @Override // com.bytedance.ies.android.base.runtime.depend.IUserDepend
                        public final String getAvatarURL() {
                            UserInfo currentUserInfo;
                            IAdUserDepend iAdUserDepend = (IAdUserDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdUserDepend.class));
                            if (iAdUserDepend != null && (currentUserInfo = iAdUserDepend.getCurrentUserInfo()) != null) {
                                return currentUserInfo.LJ;
                            }
                            return null;
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IUserDepend
                        public final String getNickname() {
                            UserInfo currentUserInfo;
                            IAdUserDepend iAdUserDepend = (IAdUserDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdUserDepend.class));
                            if (iAdUserDepend != null && (currentUserInfo = iAdUserDepend.getCurrentUserInfo()) != null) {
                                return currentUserInfo.LIZLLL;
                            }
                            return null;
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IUserDepend
                        public final String getSecUid() {
                            UserInfo currentUserInfo;
                            IAdUserDepend iAdUserDepend = (IAdUserDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdUserDepend.class));
                            if (iAdUserDepend != null && (currentUserInfo = iAdUserDepend.getCurrentUserInfo()) != null) {
                                return currentUserInfo.LIZIZ;
                            }
                            return null;
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IUserDepend
                        public final String getUniqueID() {
                            UserInfo currentUserInfo;
                            IAdUserDepend iAdUserDepend = (IAdUserDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdUserDepend.class));
                            if (iAdUserDepend != null && (currentUserInfo = iAdUserDepend.getCurrentUserInfo()) != null) {
                                return currentUserInfo.LIZJ;
                            }
                            return null;
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IUserDepend
                        public final String getUserId() {
                            UserInfo currentUserInfo;
                            IAdUserDepend iAdUserDepend = (IAdUserDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdUserDepend.class));
                            if (iAdUserDepend != null && (currentUserInfo = iAdUserDepend.getCurrentUserInfo()) != null) {
                                return currentUserInfo.LIZ;
                            }
                            return null;
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IUserDepend
                        public final boolean hasBoundPhone() {
                            UserInfo currentUserInfo;
                            IAdUserDepend iAdUserDepend = (IAdUserDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdUserDepend.class));
                            if (iAdUserDepend == null || (currentUserInfo = iAdUserDepend.getCurrentUserInfo()) == null || !currentUserInfo.LJFF) {
                                return false;
                            }
                            return true;
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IUserDepend
                        public final boolean hasLogin() {
                            IAdUserDepend iAdUserDepend = (IAdUserDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdUserDepend.class));
                            if (iAdUserDepend == null || !iAdUserDepend.hasLogin()) {
                                return false;
                            }
                            return true;
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IUserDepend
                        public final void logout(Context context) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            IAdUserDepend iAdUserDepend = (IAdUserDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdUserDepend.class));
                            if (iAdUserDepend != null) {
                                iAdUserDepend.logout(context);
                            }
                        }

                        @Override // com.bytedance.ies.android.base.runtime.depend.IUserDepend
                        public final void login(Context context, final InterfaceC19572811b9 loginStatusCallback) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(loginStatusCallback, "loginStatusCallback");
                            IAdUserDepend iAdUserDepend = (IAdUserDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdUserDepend.class));
                            if (iAdUserDepend != null) {
                                iAdUserDepend.login(context, new InterfaceC2252441Cz9() { // from class: X.11b8
                                    @Override // X.InterfaceC2252441Cz9
                                    public final void onFail() {
                                        loginStatusCallback.onFail();
                                    }

                                    @Override // X.InterfaceC2252441Cz9
                                    public final void onSuccess() {
                                        loginStatusCallback.onSuccess();
                                    }
                                });
                            }
                        }
                    };
                    c1561680qdH.LIZ();
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ad.sd.im.baseruntime.BaseRuntimeCompatService", "initBaseRuntimeCompat", "java/lang/Exception", ProfileManager.VERSION);
                    IAdHostMonitorDepend iAdHostMonitorDepend = (IAdHostMonitorDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdHostMonitorDepend.class));
                    if (iAdHostMonitorDepend != null) {
                        iAdHostMonitorDepend.ensureNotReachHere(e, "initBaseRuntimeCompat crash", null);
                        return false;
                    }
                    return false;
                }
            }
        };
        this.LIZJ = new C19883512kA();
        this.LIZLLL = new AdImageDepend();
        this.LJ = new C1552990qPG();
        this.LJFF = new IAdTrackerDepend() { // from class: X.1GOz
            @Override // com.bytedance.android.ad.sdk.api.IAdTrackerDepend
            public void onC2SEvent(AdTrackEventModel eventModel) {
                Intrinsics.checkNotNullParameter(eventModel, "eventModel");
                if (!AdTrackerSDK.getInstance().LIZJ()) {
                    return;
                }
                AdTrackerSDK adTrackerSDK = AdTrackerSDK.getInstance();
                C2STrackEvent.Builder builder = C2STrackEvent.builder();
                builder.trackLabel(eventModel.getTrackLabel());
                builder.adId(eventModel.getAdId());
                builder.urls(eventModel.getUrls());
                builder.standard(eventModel.isStandard());
                builder.LIZJ = eventModel.getNonStdAdid();
                builder.logExtra(eventModel.getLogExtra());
                builder.adExtJson(eventModel.getAdExtJson());
                builder.LIZ(eventModel.getContextMacroMap());
                adTrackerSDK.onC2SEvent(builder.build());
            }
        };
        this.LJI = new ALogDepend();
        this.LJII = new AdSDKMonitorDepend();
        this.LJIIIIZZ = new InterfaceC21387918gE() { // from class: X.18gC
            @Override // X.InterfaceC21387918gE
            public final InterfaceC19585311dA LIZ() {
                InterfaceC19585311dA interfaceC19585311dA;
                InterfaceC19585311dA interfaceC19585311dAPutIfAbsent;
                if ("bytedance_ad_sdk".length() == 0) {
                    return null;
                }
                C21387818gD c21387818gD = SettingsManager.LJII;
                SettingsManagerType type = SettingsManagerType.SDK;
                synchronized (c21387818gD) {
                    Intrinsics.checkNotNullParameter(type, "type");
                    ConcurrentHashMap<String, InterfaceC19585311dA> concurrentHashMap = SettingsManager.LJIIIIZZ;
                    InterfaceC19585311dA settingsManager = concurrentHashMap.get("bytedance_ad_sdk");
                    if (settingsManager == null && (interfaceC19585311dAPutIfAbsent = concurrentHashMap.putIfAbsent("bytedance_ad_sdk", (settingsManager = new SettingsManager(type, "")))) != null) {
                        settingsManager = interfaceC19585311dAPutIfAbsent;
                    }
                    interfaceC19585311dA = settingsManager;
                }
                return interfaceC19585311dA;
            }
        };
        this.LJIIIZ = new InterfaceC19567611aJ() { // from class: X.18gF
            @Override // X.InterfaceC19567611aJ
            public final InterfaceC19585311dA LIZ() {
                InterfaceC21387918gE interfaceC21387918gE = (InterfaceC21387918gE) BDASdkServiceManager.Companion.getService(InterfaceC21387918gE.class, null);
                if (interfaceC21387918gE == null) {
                    return null;
                }
                return interfaceC21387918gE.LIZ();
            }
        };
        this.LJIIJ = new InterfaceC21431518nG() { // from class: X.18vD
            /* JADX WARN: Type inference failed for: r0v0, types: [X.18v3] */
            @Override // X.InterfaceC21431518nG
            public final C21479818v3 LIZ() {
                return new InterfaceC21476218uT() { // from class: X.18v3
                    public final CopyOnWriteArrayList<IAdVideoStatusListener> LIZ = new CopyOnWriteArrayList<>();
                    public C21479718v2 LIZIZ;

                    @Override // X.InterfaceC21476218uT
                    public final IAdVideoView getAdVideoView() {
                        return this.LIZIZ;
                    }

                    @Override // X.InterfaceC21476218uT
                    public final InterfaceC20264014Ap LIZIZ() {
                        return new InterfaceC20264014Ap() { // from class: X.14Ao
                            @Override // X.InterfaceC20264014Ap
                            public final C0IPJ LIZ(String videoModelJson, Map map) {
                                boolean z;
                                Intrinsics.checkNotNullParameter(videoModelJson, "videoModelJson");
                                if (videoModelJson.length() > 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    try {
                                        C20263814An.LIZ.getClass();
                                        VideoModel videoModelLIZ = C20263814An.LIZ(videoModelJson);
                                        if (videoModelLIZ == null) {
                                            return null;
                                        }
                                        return new C0IPJ(videoModelLIZ, map);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.a.ad.sd.im.vi.AdVideoABRStrategyFactory", "createABRStrategy", "java/lang/Throwable", ProfileManager.VERSION);
                                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                                    }
                                }
                                return null;
                            }
                        };
                    }

                    @Override // X.InterfaceC21476218uT
                    public final void addListener(IAdVideoStatusListener listener) {
                        Intrinsics.checkNotNullParameter(listener, "listener");
                        this.LIZ.add(listener);
                    }

                    @Override // X.InterfaceC21476218uT
                    public final IAdVideoView LIZ(Context context, C19898512ma initConfig) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(initConfig, "initConfig");
                        C21479718v2 c21479718v2 = this.LIZIZ;
                        if (c21479718v2 == null) {
                            C21479718v2 c21479718v22 = new C21479718v2(context, this.LIZ, initConfig);
                            this.LIZIZ = c21479718v22;
                            return c21479718v22;
                        }
                        return c21479718v2;
                    }

                    @Override // X.InterfaceC21476218uT
                    public final void LIZJ(C21475718uO preloadEntity, final C21476318uU c21476318uU) {
                        boolean z;
                        JSONObject jSONObject;
                        Intrinsics.checkNotNullParameter(preloadEntity, "preloadEntity");
                        C20263814An.LIZ.getClass();
                        String str = preloadEntity.LIZIZ;
                        if (str != null && str.length() != 0) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (!z) {
                            try {
                                String str2 = preloadEntity.LIZIZ;
                                if (str2 != null) {
                                    jSONObject = new JSONObject(str2);
                                } else {
                                    jSONObject = null;
                                }
                                VideoModel videoModel = new VideoModel();
                                VideoRef videoRef = new VideoRef();
                                videoRef.extractFields(jSONObject);
                                videoModel.setVideoRef(videoRef);
                                PreloaderVideoModelItem preloaderVideoModelItem = new PreloaderVideoModelItem(videoModel, C20263814An.LIZIZ(preloadEntity.LIZLLL), preloadEntity.LJFF * 1024, false);
                                preloaderVideoModelItem.setPriorityLevel(100);
                                preloaderVideoModelItem.setCallBackListener(new IPreLoaderItemCallBackListener() { // from class: X.18v5
                                    @Override // com.ss.ttvideoengine.IPreLoaderItemCallBackListener
                                    public final void preloadItemInfo(PreLoaderItemCallBackInfo preLoaderItemCallBackInfo) {
                                        Integer numValueOf;
                                        Integer numValueOf2;
                                        InterfaceC21480618vB interfaceC21480618vB = c21476318uU;
                                        String str3 = null;
                                        if (preLoaderItemCallBackInfo != null && (numValueOf = Integer.valueOf(preLoaderItemCallBackInfo.getKey())) != null) {
                                            if (numValueOf.intValue() == 2) {
                                                if (interfaceC21480618vB != null) {
                                                    interfaceC21480618vB.onSuccess();
                                                }
                                            } else {
                                                if (numValueOf.intValue() != 3 || interfaceC21480618vB == null) {
                                                    return;
                                                }
                                                Error error = preLoaderItemCallBackInfo.preloadError;
                                                if (error != null) {
                                                    numValueOf2 = Integer.valueOf(error.code);
                                                } else {
                                                    numValueOf2 = null;
                                                }
                                                Error error2 = preLoaderItemCallBackInfo.preloadError;
                                                if (error2 != null) {
                                                    str3 = error2.description;
                                                }
                                                interfaceC21480618vB.onFail(numValueOf2, str3);
                                            }
                                        }
                                    }
                                });
                                TTVideoEngine.addTask(preloaderVideoModelItem);
                                return;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.ad.sd.im.vi.AdVideoUtils", "preloadVideo", "java/lang/Throwable", ProfileManager.VERSION);
                                return;
                            }
                        }
                        String str3 = preloadEntity.LIZ;
                        if (str3 != null && str3.length() != 0) {
                            PreloaderVidItem preloaderVidItem = new PreloaderVidItem(preloadEntity.LIZ, C20263814An.LIZIZ(preloadEntity.LIZLLL), preloadEntity.LJFF * 1024, preloadEntity.LJ);
                            preloaderVidItem.setPriorityLevel(100);
                            preloaderVidItem.setNetworkClient(new C21390318gc());
                            preloaderVidItem.setCallBackListener(new IPreLoaderItemCallBackListener() { // from class: X.18v5
                                @Override // com.ss.ttvideoengine.IPreLoaderItemCallBackListener
                                public final void preloadItemInfo(PreLoaderItemCallBackInfo preLoaderItemCallBackInfo) {
                                    Integer numValueOf;
                                    Integer numValueOf2;
                                    InterfaceC21480618vB interfaceC21480618vB = c21476318uU;
                                    String str32 = null;
                                    if (preLoaderItemCallBackInfo != null && (numValueOf = Integer.valueOf(preLoaderItemCallBackInfo.getKey())) != null) {
                                        if (numValueOf.intValue() == 2) {
                                            if (interfaceC21480618vB != null) {
                                                interfaceC21480618vB.onSuccess();
                                            }
                                        } else {
                                            if (numValueOf.intValue() != 3 || interfaceC21480618vB == null) {
                                                return;
                                            }
                                            Error error = preLoaderItemCallBackInfo.preloadError;
                                            if (error != null) {
                                                numValueOf2 = Integer.valueOf(error.code);
                                            } else {
                                                numValueOf2 = null;
                                            }
                                            Error error2 = preLoaderItemCallBackInfo.preloadError;
                                            if (error2 != null) {
                                                str32 = error2.description;
                                            }
                                            interfaceC21480618vB.onFail(numValueOf2, str32);
                                        }
                                    }
                                }
                            });
                            TTVideoEngine.addTask(preloaderVidItem);
                        }
                    }
                };
            }
        };
        this.LJIIJJI = new C19883312k8();
        this.LJIIL = new C1564390qhe();
        this.LJIILIIL = new IAdForestDepend() { // from class: X.0qc8
            public volatile Forest LIZ;

            @Override // com.bytedance.android.ad.sdk.api.forest.IAdForestDepend
            public final Response loadSync(AdForestRequestParams requestParams) {
                Intrinsics.checkNotNullParameter(requestParams, "requestParams");
                RequestOperation requestOperationLIZ = LIZ(requestParams);
                if (requestOperationLIZ != null) {
                    return requestOperationLIZ.execute();
                }
                return null;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.android.ad.sdk.api.forest.IAdForestDepend
            public final RequestOperation LIZ(AdForestRequestParams requestParams) {
                Context applicationContext;
                Application application;
                GeckoConfig config;
                Object objCreateFailure;
                int iLIZJ;
                C1248950iUs c1248950iUsLIZ;
                int iLIZ;
                C1248950iUs c1248950iUsLIZ2;
                C1248950iUs c1248950iUsLIZ3;
                C1560960qc7 c1560960qc7LIZ;
                GeckoClient geckoClientLJFF;
                Context applicationContext2;
                Intrinsics.checkNotNullParameter(requestParams, "requestParams");
                BDASdkServiceManager.Companion companion = BDASdkServiceManager.Companion;
                IAppContextDepend iAppContextDepend = (IAppContextDepend) companion.getService(IAppContextDepend.class, null);
                if (iAppContextDepend != null && (applicationContext2 = iAppContextDepend.getApplicationContext()) != null) {
                    applicationContext = applicationContext2.getApplicationContext();
                } else {
                    applicationContext = null;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                } else {
                    application = null;
                }
                InterfaceC1561020qcD interfaceC1561020qcD = (InterfaceC1561020qcD) companion.getService(InterfaceC1561020qcD.class, null);
                if (interfaceC1561020qcD != null && (c1560960qc7LIZ = interfaceC1561020qcD.LIZ("ad_sdk_forest", new C1560990qcA(CollectionsKt__CollectionsKt.emptyList()))) != null && (geckoClientLJFF = c1560960qc7LIZ.LJFF()) != null) {
                    config = geckoClientLJFF.getConfig();
                } else {
                    config = null;
                }
                boolean zLIZIZ = true;
                if (application != null && config != null) {
                    if (this.LIZ == null) {
                        try {
                            String str = "gecko.zijieapi.com";
                            String accessKey = config.getAccessKey();
                            String str2 = "";
                            if (accessKey == null) {
                                accessKey = "";
                            }
                            String absolutePath = config.getResRootDir().getAbsolutePath();
                            if (absolutePath == null) {
                                absolutePath = "";
                            }
                            long appId = config.getAppId();
                            String appVersion = config.getAppVersion();
                            if (appVersion == null) {
                                appVersion = "";
                            }
                            String deviceId = config.getDeviceId();
                            if (deviceId == null) {
                                deviceId = "";
                            }
                            String region = config.getRegion();
                            if (region != null) {
                                str2 = region;
                            }
                            ForestConfig forestConfig = new ForestConfig(str, new com.bytedance.forest.model.GeckoConfig(appId, accessKey, absolutePath, appVersion, deviceId, str2, false), null, 4, 0 == true ? 1 : 0);
                            forestConfig.LIZ = NetWorker.TTNet;
                            C1248940iUr c1248940iUr = C19585511dC.LIZ.get();
                            if (c1248940iUr != null && (c1248950iUsLIZ = c1248940iUr.LIZ()) != null) {
                                iLIZJ = c1248950iUsLIZ.LIZJ();
                            } else {
                                iLIZJ = 30;
                            }
                            forestConfig.LIZJ = iLIZJ * 1024 * 1024;
                            forestConfig.setEnableMemoryCache(true);
                            forestConfig.setEnableNegotiation(true);
                            forestConfig.setEnableCDNCache(true);
                            this.LIZ = new Forest(application, forestConfig);
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.ad.sd.im.for2.AdForestDepend", "getDefaultForest", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Result.m1869exceptionOrNullimpl(objCreateFailure);
                        Result.m1873isSuccessimpl(objCreateFailure);
                    }
                    Forest forest = this.LIZ;
                    if (forest != null) {
                        String str3 = requestParams.LIZ;
                        RequestParams requestParams2 = new RequestParams(Scene.OTHER);
                        requestParams2.LJIILLIIL = NetWorker.TTNet;
                        Boolean bool = Boolean.TRUE;
                        requestParams2.setEnableMemoryCache(bool);
                        requestParams2.setEnableNegotiation(bool);
                        requestParams2.setEnableCDNCache(bool);
                        C19585511dC c19585511dC = C19585511dC.LIZ;
                        C1248940iUr c1248940iUr2 = c19585511dC.get();
                        if (c1248940iUr2 != null && (c1248950iUsLIZ3 = c1248940iUr2.LIZ()) != null) {
                            iLIZ = c1248950iUsLIZ3.LIZ();
                        } else {
                            iLIZ = 1;
                        }
                        requestParams2.setLoadRetryTimes(iLIZ);
                        C1248940iUr c1248940iUr3 = c19585511dC.get();
                        if (c1248940iUr3 != null && (c1248950iUsLIZ2 = c1248940iUr3.LIZ()) != null) {
                            zLIZIZ = c1248950iUsLIZ2.LIZIZ();
                        }
                        requestParams2.LIZLLL = zLIZIZ;
                        requestParams2.LJJIFFI = requestParams.LIZIZ;
                        requestParams2.setAccessKey(AdGeckoUtils.LIZ());
                        requestParams2.setChannel(requestParams.LIZJ);
                        requestParams2.setBundle(requestParams.LIZLLL);
                        requestParams2.setEnableMemoryCache(Boolean.valueOf(requestParams.LJ));
                        return forest.createSyncRequest(str3, requestParams2);
                    }
                }
                return null;
            }
        };
        this.LJIILJJIL = new IAdLocationDepend() { // from class: X.1CLO
            public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"});

            @Override // com.bytedance.android.ad.sdk.api.location.IAdLocationDepend
            public final String getRegion() {
                return "CN";
            }

            @Override // com.bytedance.android.ad.sdk.api.location.IAdLocationDepend
            public final Location getLastKnownLocation() {
                Context applicationContext;
                LocationManager locationManager;
                IAppContextDepend iAppContextDepend = (IAppContextDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAppContextDepend.class));
                Location location = null;
                if (iAppContextDepend != null && (applicationContext = iAppContextDepend.getApplicationContext()) != null) {
                    IAdPermissionDepend iAdPermissionDepend = (IAdPermissionDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdPermissionDepend.class));
                    if (iAdPermissionDepend == null || !iAdPermissionDepend.hasPermissions(applicationContext, LIZ)) {
                        return null;
                    }
                    Object systemService = applicationContext.getSystemService("location");
                    if (!(systemService instanceof LocationManager) || (locationManager = (LocationManager) systemService) == null) {
                        return null;
                    }
                    List<String> providers = locationManager.getProviders(true);
                    Intrinsics.checkNotNullExpressionValue(providers, "locationManager.getProviders(true)");
                    Iterator<T> it = providers.iterator();
                    while (it.hasNext()) {
                        Location locationCom_ss_android_ugc_aweme_lancet_LocationLancet_getLastKnownLocation = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LocationLancet_getLastKnownLocation(locationManager, (String) it.next());
                        if (locationCom_ss_android_ugc_aweme_lancet_LocationLancet_getLastKnownLocation != null && (location == null || locationCom_ss_android_ugc_aweme_lancet_LocationLancet_getLastKnownLocation.getAccuracy() < location.getAccuracy())) {
                            location = locationCom_ss_android_ugc_aweme_lancet_LocationLancet_getLastKnownLocation;
                        }
                    }
                }
                return location;
            }
        };
        this.LJIILL = new C538520KxT();
        this.LJIILLIIL = new C1571740qtV();
        this.LJIIZILJ = new C1545400qD1();
        this.LJIJ = new InterfaceC1541820q7F() { // from class: X.0HJa
            @Override // X.InterfaceC1541820q7F
            public final void LIZIZ(C0HDU observer) {
                Intrinsics.checkNotNullParameter(observer, "observer");
                AdScreenShotMonitor.LJ(observer);
            }

            @Override // X.InterfaceC1541820q7F
            public final void LIZJ(C0HDU observer) {
                Intrinsics.checkNotNullParameter(observer, "observer");
                AdScreenShotMonitor.LIZ(observer);
            }

            @Override // X.InterfaceC1541820q7F
            public final void LIZ(LifecycleOwner lifecycleOwner, C21464718sc observer) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(observer, "observer");
                lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver(observer) { // from class: X.0HJZ
                    public final C443120HJb a;

                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_CREATE) {
                            onCreate();
                            return;
                        }
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            onDestroy();
                        } else if (event == Lifecycle.Event.ON_RESUME) {
                            onResume();
                        } else if (event == Lifecycle.Event.ON_PAUSE) {
                            onPause();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
                    public final void onCreate() {
                        C0HDR c0hdr = AdScreenShotMonitor.LIZ;
                        AdScreenShotMonitor.LIZ(this.a);
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                    public final void onDestroy() {
                        C0HDR c0hdr = AdScreenShotMonitor.LIZ;
                        AdScreenShotMonitor.LJ(this.a);
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
                    public final void onPause() {
                        this.a.LIZIZ = false;
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                    public final void onResume() {
                        this.a.LIZIZ = true;
                    }

                    {
                        this.a = new C443120HJb(observer);
                    }
                });
            }
        };
        this.LJIJI = new ADALogDepend();
        this.LJIJJ = new InterfaceC21387418g9() { // from class: X.18g7
            @Override // X.InterfaceC21387418g9
            public final C21387018g5 LIZ() {
                C1248880iUl c1248880iUlLIZJ;
                boolean z;
                C1248940iUr c1248940iUr = C19585511dC.LIZ.get();
                if (c1248940iUr != null) {
                    c1248880iUlLIZJ = c1248940iUr.LIZJ();
                } else {
                    c1248880iUlLIZJ = null;
                }
                IAppContextDepend iAppContextDepend = (IAppContextDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAppContextDepend.class));
                if (iAppContextDepend != null && iAppContextDepend.isDebug()) {
                    z = true;
                } else {
                    z = false;
                }
                if (c1248880iUlLIZJ == null || !c1248880iUlLIZJ.LIZJ()) {
                    return null;
                }
                if (!z && !c1248880iUlLIZJ.LJ()) {
                    return null;
                }
                return new C21387018g5(z, c1248880iUlLIZJ);
            }
        };
    }
}
