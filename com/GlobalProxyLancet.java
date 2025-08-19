package com;

import O.O;
import X.AbstractC1270940j4L;
import X.C01VX;
import X.C02F2;
import X.C02NV;
import X.C0E4I;
import X.C0E4J;
import X.C0FA7;
import X.C0FQV;
import X.C0H7Z;
import X.C0H9N;
import X.C0HAE;
import X.C0HAY;
import X.C0HBO;
import X.C0HZA;
import X.C0I7T;
import X.C0J1W;
import X.C0W6Z;
import X.C0WE2;
import X.C0WFV;
import X.C0WFW;
import X.C0WH6;
import X.C0WN4;
import X.C0XFG;
import X.C1232530i4O;
import X.C1254720ieB;
import X.C1254780ieH;
import X.C1254790ieI;
import X.C1254800ieJ;
import X.C1254810ieK;
import X.C1259150ilK;
import X.C1261570ipE;
import X.C1275970jCS;
import X.C1276170jCm;
import X.C1277250jEW;
import X.C1278760jGx;
import X.C1282220jMX;
import X.C1754190vdm;
import X.C1774090w9s;
import X.C1865307Ce;
import X.C1BQP;
import X.C21428418ml;
import X.C21430018n1;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C2397761Imx;
import X.C441980HEr;
import X.C459230Hss;
import X.C459540HtN;
import X.C461700Hwr;
import X.C461710Hws;
import X.C699102hO;
import X.C709802j7;
import X.C818160VwR;
import X.C821930W6a;
import X.C821950W6c;
import X.C822030W6k;
import X.C822040W6l;
import X.C822100W6r;
import X.C822130W6u;
import X.C822170W6y;
import X.C823730WCy;
import X.C824500WFx;
import X.C824510WFy;
import X.C825380WJh;
import X.C826250WMq;
import X.C826310WMw;
import X.C851540XLx;
import X.C974000bLP;
import X.DialogInterfaceOnDismissListenerC826280WMt;
import X.ViewOnClickListenerC303160Bnj;
import X.ViewOnClickListenerC823720WCx;
import X.ViewOnTouchListenerC825390WJi;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Application;
import android.app.Dialog;
import android.app.Fragment;
import android.app.FragmentTransaction;
import android.app.Notification;
import android.app.PendingIntent;
import android.app.Service;
import android.bluetooth.BluetoothAdapter;
import android.content.BroadcastReceiver;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.media.ExifInterface;
import android.media.MediaMetadataRetriever;
import android.media.MediaPlayer;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.os.Trace;
import android.provider.Settings;
import android.telephony.SubscriptionInfo;
import android.telephony.TelephonyManager;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.ArrayMap;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.AdapterView;
import android.widget.CompoundButton;
import android.widget.PopupWindow;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import com.bytedance.android.atm.api.AtmSDK;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.bst.IBstInnerService;
import com.bytedance.android.btm.api.claymore.ClaymoreServiceLoaderKt;
import com.bytedance.android.btm.api.model.EventModelV1;
import com.bytedance.android.btm.api.tool.BtmDebugTool;
import com.bytedance.android.bytehook.ByteHook;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostLog;
import com.bytedance.common.jato.view.InflateType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.SimpleThreadFactory;
import com.bytedance.crash.Ensure;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.settings.WebViewCSRFSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.plugin.monitor.PluginMonitorEntrance;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginTriggerMonitor;
import com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginInternalService;
import com.bytedance.keva.Keva;
import com.bytedance.keva.ext.fast.KevaMultiProcessFast;
import com.bytedance.librarian.Librarian;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.exception.PluginClassNotFoundException;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.oscar.api.director.DirectorModuleApi;
import com.bytedance.oscar.channel.CmdManager;
import com.bytedance.oscar.channel.model.OscarFinalNetResponse;
import com.bytedance.oscar.channel.model.OscarNetRequest;
import com.bytedance.oscar.common.utils.app.AppUtils;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.sysoptimizer.BadParcelableCrashOptimizer;
import com.bytedance.sysoptimizer.HeapGCOptimizer;
import com.bytedance.sysoptimizer.ReceiverRegisterCrashOptimizer;
import com.bytedance.sysoptimizer.ReceiverRegisterLancet;
import com.bytedance.sysoptimizer.TypeFaceLancet;
import com.bytedance.sysoptimizer.TypeFaceOptimizer;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.bytedance.timon.douyin.uitracker.model.OnClickListenerDelegate;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.Gson;
import com.google.gson.internal.JsonReaderInternalAccess;
import com.google.gson.internal.bind.ProxyJsonReader;
import com.google.gson.stream.JsonReader;
import com.im.infra.abtest.AbTestMonitorImage;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.socialbase.downloader.thread.DefaultThreadFactory;
import com.ss.android.ugc.aweme.ab.DispatcherLancetExp;
import com.ss.android.ugc.aweme.ab.InflateLeakRevertAB;
import com.ss.android.ugc.aweme.ab.OutOfMemoryErrorHeapGCExperiment;
import com.ss.android.ugc.aweme.ab.ThreadPoolConfig;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.backflow.command.CommandObserver;
import com.ss.android.ugc.aweme.backflow.mira.opt.FastClassNotFoundHandler;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.commerce.sdk.mall.service.ECMallBootService;
import com.ss.android.ugc.aweme.commerce.service.mall.IECMallBootService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.experiment.BluetoothFixHookAB;
import com.ss.android.ugc.aweme.experiment.ExecOptExperiment;
import com.ss.android.ugc.aweme.experiment.JingxuanAnrFixAB;
import com.ss.android.ugc.aweme.experiment.ObjMemoryOptAB;
import com.ss.android.ugc.aweme.feed.experiment.GoneViewODFirstFeedExperiment;
import com.ss.android.ugc.aweme.feed.experiment.NetCookieSetSyncOptExp;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.im.service.wcdb.ABEnablePreloadWCDBSo;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoBitmapGetPixelOpt;
import com.ss.android.ugc.aweme.ipc.IPCLiveOptAB;
import com.ss.android.ugc.aweme.ipc.IPCOpt;
import com.ss.android.ugc.aweme.ipc.NetInfoOptAB;
import com.ss.android.ugc.aweme.ipc.NetInfoOptPlusAB;
import com.ss.android.ugc.aweme.ipc.WindowChangeMonitor;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.juggle.log.PermissionDialogMonitor;
import com.ss.android.ugc.aweme.lancet.ActivityLancet;
import com.ss.android.ugc.aweme.lancet.AdViewOnClickDelegate;
import com.ss.android.ugc.aweme.lancet.ColorLancet;
import com.ss.android.ugc.aweme.lancet.ConfigCenterRepoLancet;
import com.ss.android.ugc.aweme.lancet.ConfigRepoLancet;
import com.ss.android.ugc.aweme.lancet.ContextLancet;
import com.ss.android.ugc.aweme.lancet.DecorViewLancet;
import com.ss.android.ugc.aweme.lancet.DispatcherLancet;
import com.ss.android.ugc.aweme.lancet.FileLancet;
import com.ss.android.ugc.aweme.lancet.H5UrlCheckLancet;
import com.ss.android.ugc.aweme.lancet.IntegrateConfigs;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.lancet.KevaBinderLancet;
import com.ss.android.ugc.aweme.lancet.LocationLancet;
import com.ss.android.ugc.aweme.lancet.MainLooperLancet;
import com.ss.android.ugc.aweme.lancet.MemoryOptLancet;
import com.ss.android.ugc.aweme.lancet.OdViewStubUtil;
import com.ss.android.ugc.aweme.lancet.PackageManagerLancet;
import com.ss.android.ugc.aweme.lancet.PackageManagerLancetOpt;
import com.ss.android.ugc.aweme.lancet.PackageManagerLancetOpt2;
import com.ss.android.ugc.aweme.lancet.PatternProtectLancet;
import com.ss.android.ugc.aweme.lancet.ProcessLancet;
import com.ss.android.ugc.aweme.lancet.ProxyLancet;
import com.ss.android.ugc.aweme.lancet.RemoveViewLancet;
import com.ss.android.ugc.aweme.lancet.StartServiceLancet;
import com.ss.android.ugc.aweme.lancet.ThreadPoolLancet;
import com.ss.android.ugc.aweme.lancet.UserPrivacyLancet;
import com.ss.android.ugc.aweme.lancet.ViewClickLancet;
import com.ss.android.ugc.aweme.lancet.ViewInflateLancet;
import com.ss.android.ugc.aweme.lancet.ViewLancet;
import com.ss.android.ugc.aweme.lancet.WindowFlagLancet;
import com.ss.android.ugc.aweme.lancet.activities.ActivitiesArrayMap;
import com.ss.android.ugc.aweme.lancet.im.LightenLancet;
import com.ss.android.ugc.aweme.lancet.ipc.FileDirLancet;
import com.ss.android.ugc.aweme.lancet.ipc.IpcLancet;
import com.ss.android.ugc.aweme.lancet.ipc.OrientationLancet;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import com.ss.android.ugc.aweme.lancet.network.ConnecttivityManagerLancet;
import com.ss.android.ugc.aweme.lancet.network.SetCookieCallbackLancet;
import com.ss.android.ugc.aweme.lancet.privacy.DeviceIdCache;
import com.ss.android.ugc.aweme.lancet.privacy.location.ConnectionInfoFrequencySettings;
import com.ss.android.ugc.aweme.lancet.privacy.location.LocationSensitiveApiProxy;
import com.ss.android.ugc.aweme.lancet.telephony.TelephonyManagerLancet;
import com.ss.android.ugc.aweme.lancet.view.PopupWindowLeakHelper;
import com.ss.android.ugc.aweme.lancet.webview.EnableWebUserAgentOpt;
import com.ss.android.ugc.aweme.lancet.webview.WebSettingsUserAgentOptHelper;
import com.ss.android.ugc.aweme.legoImp.task.permissionkeeperpagercontainer.ScenePageContainer;
import com.ss.android.ugc.aweme.legoImp.task.permissionkeeperpagercontainer.ScenePageContainerNew;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.memory.OptJSONStringer;
import com.ss.android.ugc.aweme.mute.mutebusiness.serviceimpl.MuteModeServiceImpl;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.model.InterceptActionEnum;
import com.ss.android.ugc.aweme.net.model.InterceptContext;
import com.ss.android.ugc.aweme.net.monitor.NetWorkMonitorManager;
import com.ss.android.ugc.aweme.net.preload.TTnetSoPreloadTask;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.player.sdk.util.DebugUtils;
import com.ss.android.ugc.aweme.plugin.fix.MiraPluginFix;
import com.ss.android.ugc.aweme.plugin.v2.service.MiraPluginInternalServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.ShareSettingSp;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.splash.hook.StartLaunchActivityLancet;
import com.ss.android.ugc.aweme.storage.StorageIntercepterManager;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.aweme.viewopt.SystemFlagMerger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitScheduledThreadPoolExecutor;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.ExecutorsHook;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http.HttpMethod;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.protocol.HttpContext;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class GlobalProxyLancet {
    public static boolean android_content_Context_fork_by_transmit_bindService(Context context, Intent intent, ServiceConnection serviceConnection, int i) {
        if (serviceConnection != null) {
            CallbackContextCarrier.captureAndSet(serviceConnection);
        }
        return com_GlobalProxyLancet_1516054115_android_content_Context_bindService(context, intent, serviceConnection, i);
    }

    public static Intent android_content_Context_fork_by_transmit_registerReceiver(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        if (broadcastReceiver != null) {
            CallbackContextCarrier.captureAndSet(broadcastReceiver);
        }
        return context.registerReceiver(broadcastReceiver, intentFilter);
    }

    public static Intent android_content_Context_fork_by_transmit_registerReceiver(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i) {
        if (broadcastReceiver != null) {
            CallbackContextCarrier.captureAndSet(broadcastReceiver);
        }
        return context.registerReceiver(broadcastReceiver, intentFilter, i);
    }

    public static Intent android_content_Context_fork_by_transmit_registerReceiver(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler) {
        if (broadcastReceiver != null) {
            CallbackContextCarrier.captureAndSet(broadcastReceiver);
        }
        return context.registerReceiver(broadcastReceiver, intentFilter, str, handler);
    }

    public static Intent android_content_Context_fork_by_transmit_registerReceiver(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i) {
        if (broadcastReceiver != null) {
            CallbackContextCarrier.captureAndSet(broadcastReceiver);
        }
        return context.registerReceiver(broadcastReceiver, intentFilter, str, handler, i);
    }

    public static void android_location_LocationManager_fork_by_transmit_requestLocationUpdates(LocationManager locationManager, String str, long j, float f, LocationListener locationListener) {
        if (locationListener != null) {
            CallbackContextCarrier.captureAndSet(locationListener);
        }
        m146xdc627de4(locationManager, str, j, f, locationListener);
    }

    public static void android_location_LocationManager_fork_by_transmit_requestLocationUpdates(LocationManager locationManager, String str, long j, float f, LocationListener locationListener, Looper looper) {
        if (locationListener != null) {
            CallbackContextCarrier.captureAndSet(locationListener);
        }
        m160xd4080314(locationManager, str, j, f, locationListener, looper);
    }

    public static void android_location_LocationManager_fork_by_transmit_requestLocationUpdates(LocationManager locationManager, String str, long j, float f, Executor executor, LocationListener locationListener) {
        if (locationListener != null) {
            CallbackContextCarrier.captureAndSet(locationListener);
        }
        com_GlobalProxyLancet_1001898195_android_location_LocationManager_requestLocationUpdates(locationManager, str, j, f, executor, locationListener);
    }

    public static void android_location_LocationManager_fork_by_transmit_requestSingleUpdate(LocationManager locationManager, Criteria criteria, LocationListener locationListener, Looper looper) {
        if (locationListener != null) {
            CallbackContextCarrier.captureAndSet(locationListener);
        }
        com_GlobalProxyLancet_1010679644_android_location_LocationManager_requestSingleUpdate(locationManager, criteria, locationListener, looper);
    }

    public static void android_location_LocationManager_fork_by_transmit_requestSingleUpdate(LocationManager locationManager, String str, LocationListener locationListener, Looper looper) {
        if (locationListener != null) {
            CallbackContextCarrier.captureAndSet(locationListener);
        }
        com_GlobalProxyLancet_951264266_android_location_LocationManager_requestSingleUpdate(locationManager, str, locationListener, looper);
    }

    /* renamed from: com_GlobalProxyLancet_-1008025603_android_webkit_WebView_setWebViewClient, reason: not valid java name */
    public static void m139x62b4e4f7(WebView webView, WebViewClient webViewClient) {
        if (!HeliosOptimize.shouldSkip(8400105, webView)) {
            Object[] objArr = {webViewClient};
            if (!HeliosOptimize.shouldSkip(8400105, webView, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/webkit/WebViewClient;)V");
                extraInfo.setHashTokenValue(-1008025603);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(8400105, "android/webkit/WebView", "setWebViewClient", webView, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        webView.setWebViewClient(WebViewClientUtils.getRealWebViewClient(webViewClient));
    }

    /* renamed from: com_GlobalProxyLancet_-1138520586_android_location_LocationManager_getLastKnownLocation, reason: not valid java name */
    public static Location m140x610ebe7(LocationManager locationManager, String str) {
        if (HeliosOptimize.shouldSkip(100000, locationManager)) {
            return locationManager.getLastKnownLocation(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(100000, locationManager, objArr)) {
            return locationManager.getLastKnownLocation(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)Landroid/location/Location;");
        extraInfo.setHashTokenValue(-1138520586);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100000, "android/location/LocationManager", "getLastKnownLocation", locationManager, objArr, "android.location.Location", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100000, "android/location/LocationManager", "getLastKnownLocation", locationManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (Location) resultPreInvoke.getReturnValue();
        }
        Location lastKnownLocation = locationManager.getLastKnownLocation(str);
        heliosApiHook.postInvoke(100000, "android/location/LocationManager", "getLastKnownLocation", locationManager, objArr, lastKnownLocation, extraInfo, true);
        return lastKnownLocation;
    }

    /* renamed from: com_GlobalProxyLancet_-1267229957_android_webkit_WebView_loadUrl, reason: not valid java name */
    public static void m141com_GlobalProxyLancet_1267229957_android_webkit_WebView_loadUrl(WebView webView, String str, Map map) {
        if (HeliosOptimize.shouldSkip(8400104, webView)) {
            webView.loadUrl(str, map);
            return;
        }
        Object[] objArr = {str, map};
        if (HeliosOptimize.shouldSkip(8400104, webView, objArr)) {
            webView.loadUrl(str, map);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Ljava/util/Map;)V");
        extraInfo.setHashTokenValue(-1267229957);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(8400104, "android/webkit/WebView", "loadUrl", webView, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        webView.loadUrl(str, map);
    }

    /* renamed from: com_GlobalProxyLancet_-1318193387_java_lang_Runtime_exec, reason: not valid java name */
    public static Process m142com_GlobalProxyLancet_1318193387_java_lang_Runtime_exec(Runtime runtime, String str) throws IOException {
        if (HeliosOptimize.shouldSkip(102900, runtime)) {
            return runtime.exec(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(102900, runtime, objArr)) {
            return runtime.exec(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)Ljava/lang/Process;");
        extraInfo.setHashTokenValue(-1318193387);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102900, "java/lang/Runtime", "exec", runtime, objArr, "java.lang.Process", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102900, "java/lang/Runtime", "exec", runtime, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (Process) resultPreInvoke.getReturnValue();
        }
        Process processExec = runtime.exec(str);
        heliosApiHook.postInvoke(102900, "java/lang/Runtime", "exec", runtime, objArr, processExec, extraInfo, true);
        return processExec;
    }

    /* renamed from: com_GlobalProxyLancet_-1338545540_android_content_ClipboardManager_hasPrimaryClip, reason: not valid java name */
    public static boolean m143xbf6b16e1(ClipboardManager clipboardManager) {
        if (HeliosOptimize.shouldSkip(101805, clipboardManager)) {
            return clipboardManager.hasPrimaryClip();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101805, clipboardManager, objArr)) {
            return clipboardManager.hasPrimaryClip();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Z");
        extraInfo.setHashTokenValue(-1338545540);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101805, "android/content/ClipboardManager", "hasPrimaryClip", clipboardManager, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : clipboardManager.hasPrimaryClip();
    }

    /* renamed from: com_GlobalProxyLancet_-1372722398_android_content_pm_PackageManager_getInstalledApplications, reason: not valid java name */
    public static List m144xcc304c46(PackageManager packageManager, int i) {
        if (HeliosOptimize.shouldSkip(101304, packageManager)) {
            return packageManager.getInstalledApplications(i);
        }
        Object[] objArr = {Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(101304, packageManager, objArr)) {
            return packageManager.getInstalledApplications(i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)Ljava/util/List;");
        extraInfo.setHashTokenValue(-1372722398);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101304, "android/content/pm/PackageManager", "getInstalledApplications", packageManager, objArr, "java.util.List", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101304, "android/content/pm/PackageManager", "getInstalledApplications", packageManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (List) resultPreInvoke.getReturnValue();
        }
        List<ApplicationInfo> installedApplications = packageManager.getInstalledApplications(i);
        heliosApiHook.postInvoke(101304, "android/content/pm/PackageManager", "getInstalledApplications", packageManager, objArr, installedApplications, extraInfo, true);
        return installedApplications;
    }

    /* renamed from: com_GlobalProxyLancet_-1448117501_android_content_ClipboardManager_getPrimaryClip, reason: not valid java name */
    public static ClipData m145x4a8b8fc9(ClipboardManager clipboardManager) {
        if (HeliosOptimize.shouldSkip(101803, clipboardManager)) {
            return clipboardManager.getPrimaryClip();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101803, clipboardManager, objArr)) {
            return clipboardManager.getPrimaryClip();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Landroid/content/ClipData;");
        extraInfo.setHashTokenValue(-1448117501);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101803, "android/content/ClipboardManager", "getPrimaryClip", clipboardManager, objArr, "android.content.ClipData", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101803, "android/content/ClipboardManager", "getPrimaryClip", clipboardManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (ClipData) resultPreInvoke.getReturnValue();
        }
        ClipData primaryClip = clipboardManager.getPrimaryClip();
        heliosApiHook.postInvoke(101803, "android/content/ClipboardManager", "getPrimaryClip", clipboardManager, objArr, primaryClip, extraInfo, true);
        return primaryClip;
    }

    /* renamed from: com_GlobalProxyLancet_-1475661679_android_location_LocationManager_requestLocationUpdates, reason: not valid java name */
    public static void m146xdc627de4(LocationManager locationManager, String str, long j, float f, LocationListener locationListener) {
        if (HeliosOptimize.shouldSkip(100001, locationManager)) {
            locationManager.requestLocationUpdates(str, j, f, locationListener);
            return;
        }
        Object[] objArr = {str, Long.valueOf(j), Float.valueOf(f), locationListener};
        if (HeliosOptimize.shouldSkip(100001, locationManager, objArr)) {
            locationManager.requestLocationUpdates(str, j, f, locationListener);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;JFLandroid/location/LocationListener;)V");
        extraInfo.setHashTokenValue(-1475661679);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100001, "android/location/LocationManager", "requestLocationUpdates", locationManager, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        locationManager.requestLocationUpdates(str, j, f, locationListener);
    }

    /* renamed from: com_GlobalProxyLancet_-1677215580_android_telephony_TelephonyManager_getDataNetworkType, reason: not valid java name */
    public static int m147xaa8e336c(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(102044, telephonyManager)) {
            return telephonyManager.getDataNetworkType();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102044, telephonyManager, objArr)) {
            return telephonyManager.getDataNetworkType();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(-1677215580);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102044, "android/telephony/TelephonyManager", "getDataNetworkType", telephonyManager, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : telephonyManager.getDataNetworkType();
    }

    /* renamed from: com_GlobalProxyLancet_-1715161527_android_telephony_SubscriptionInfo_getIccId, reason: not valid java name */
    public static String m148x4ecfb3b8(SubscriptionInfo subscriptionInfo) {
        if (HeliosOptimize.shouldSkip(101500, subscriptionInfo)) {
            return subscriptionInfo.getIccId();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101500, subscriptionInfo, objArr)) {
            return subscriptionInfo.getIccId();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1715161527);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101500, "android/telephony/SubscriptionInfo", "getIccId", subscriptionInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101500, "android/telephony/SubscriptionInfo", "getIccId", subscriptionInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String iccId = subscriptionInfo.getIccId();
        heliosApiHook.postInvoke(101500, "android/telephony/SubscriptionInfo", "getIccId", subscriptionInfo, objArr, iccId, extraInfo, true);
        return iccId;
    }

    /* renamed from: com_GlobalProxyLancet_-1824299180_android_location_LocationManager_requestLocationUpdates, reason: not valid java name */
    public static void m149x9d9d0a9c(LocationManager locationManager, long j, float f, Criteria criteria, PendingIntent pendingIntent) {
        if (HeliosOptimize.shouldSkip(100001, locationManager)) {
            locationManager.requestLocationUpdates(j, f, criteria, pendingIntent);
            return;
        }
        Object[] objArr = {Long.valueOf(j), Float.valueOf(f), criteria, pendingIntent};
        if (HeliosOptimize.shouldSkip(100001, locationManager, objArr)) {
            locationManager.requestLocationUpdates(j, f, criteria, pendingIntent);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(JFLandroid/location/Criteria;Landroid/app/PendingIntent;)V");
        extraInfo.setHashTokenValue(-1824299180);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100001, "android/location/LocationManager", "requestLocationUpdates", locationManager, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        locationManager.requestLocationUpdates(j, f, criteria, pendingIntent);
    }

    /* renamed from: com_GlobalProxyLancet_-1966133008_android_telephony_TelephonyManager_getSubscriberId, reason: not valid java name */
    public static String m150xdcaebdc2(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(101900, telephonyManager)) {
            return telephonyManager.getSubscriberId();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101900, telephonyManager, objArr)) {
            return telephonyManager.getSubscriberId();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1966133008);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101900, "android/telephony/TelephonyManager", "getSubscriberId", telephonyManager, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101900, "android/telephony/TelephonyManager", "getSubscriberId", telephonyManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String subscriberId = telephonyManager.getSubscriberId();
        heliosApiHook.postInvoke(101900, "android/telephony/TelephonyManager", "getSubscriberId", telephonyManager, objArr, subscriberId, extraInfo, true);
        return subscriberId;
    }

    /* renamed from: com_GlobalProxyLancet_-1970661074_android_telephony_TelephonyManager_getNetworkType, reason: not valid java name */
    public static int m151xe8263817(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(102043, telephonyManager)) {
            return telephonyManager.getNetworkType();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102043, telephonyManager, objArr)) {
            return telephonyManager.getNetworkType();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(-1970661074);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102043, "android/telephony/TelephonyManager", "getNetworkType", telephonyManager, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : telephonyManager.getNetworkType();
    }

    /* renamed from: com_GlobalProxyLancet_-2034112994_android_media_MediaMetadataRetriever_extractMetadata, reason: not valid java name */
    public static String m152x7c0e8d09(MediaMetadataRetriever mediaMetadataRetriever, int i) {
        if (HeliosOptimize.shouldSkip(100023, mediaMetadataRetriever)) {
            return mediaMetadataRetriever.extractMetadata(i);
        }
        Object[] objArr = {Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(100023, mediaMetadataRetriever, objArr)) {
            return mediaMetadataRetriever.extractMetadata(i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)Ljava/lang/String;");
        extraInfo.setHashTokenValue(-2034112994);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100023, "android/media/MediaMetadataRetriever", "extractMetadata", mediaMetadataRetriever, objArr, "java.lang.String", extraInfo);
        return resultPreInvoke.isIntercept() ? (String) resultPreInvoke.getReturnValue() : mediaMetadataRetriever.extractMetadata(i);
    }

    /* renamed from: com_GlobalProxyLancet_-2087092191_android_content_ContentResolver_insert, reason: not valid java name */
    public static Uri m153xc177145d(ContentResolver contentResolver, Uri uri, ContentValues contentValues) {
        if (HeliosOptimize.shouldSkip(240017, contentResolver)) {
            return contentResolver.insert(uri, contentValues);
        }
        Object[] objArr = {uri, contentValues};
        if (HeliosOptimize.shouldSkip(240017, contentResolver, objArr)) {
            return contentResolver.insert(uri, contentValues);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;Landroid/content/ContentValues;)Landroid/net/Uri;");
        extraInfo.setHashTokenValue(-2087092191);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(240017, "android/content/ContentResolver", "insert", contentResolver, objArr, "android.net.Uri", extraInfo);
        return resultPreInvoke.isIntercept() ? (Uri) resultPreInvoke.getReturnValue() : contentResolver.insert(uri, contentValues);
    }

    /* renamed from: com_GlobalProxyLancet_-217669355_android_content_ClipboardManager_getPrimaryClipDescription, reason: not valid java name */
    public static ClipDescription m154x675a2d6f(ClipboardManager clipboardManager) {
        if (HeliosOptimize.shouldSkip(101809, clipboardManager)) {
            return clipboardManager.getPrimaryClipDescription();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101809, clipboardManager, objArr)) {
            return clipboardManager.getPrimaryClipDescription();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Landroid/content/ClipDescription;");
        extraInfo.setHashTokenValue(-217669355);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101809, "android/content/ClipboardManager", "getPrimaryClipDescription", clipboardManager, objArr, "android.content.ClipDescription", extraInfo);
        return resultPreInvoke.isIntercept() ? (ClipDescription) resultPreInvoke.getReturnValue() : clipboardManager.getPrimaryClipDescription();
    }

    /* renamed from: com_GlobalProxyLancet_-53415974_android_net_wifi_WifiManager_getConnectionInfo, reason: not valid java name */
    public static WifiInfo m155xe7796612(WifiManager wifiManager) {
        if (HeliosOptimize.shouldSkip(102301, wifiManager)) {
            return wifiManager.getConnectionInfo();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102301, wifiManager, objArr)) {
            return wifiManager.getConnectionInfo();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Landroid/net/wifi/WifiInfo;");
        extraInfo.setHashTokenValue(-53415974);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102301, "android/net/wifi/WifiManager", "getConnectionInfo", wifiManager, objArr, "android.net.wifi.WifiInfo", extraInfo);
        return resultPreInvoke.isIntercept() ? (WifiInfo) resultPreInvoke.getReturnValue() : wifiManager.getConnectionInfo();
    }

    /* renamed from: com_GlobalProxyLancet_-53812870_android_webkit_WebView_loadUrl, reason: not valid java name */
    public static void m156com_GlobalProxyLancet_53812870_android_webkit_WebView_loadUrl(WebView webView, String str) {
        if (HeliosOptimize.shouldSkip(8400104, webView)) {
            webView.loadUrl(str);
            return;
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(8400104, webView, objArr)) {
            webView.loadUrl(str);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
        extraInfo.setHashTokenValue(-53812870);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(8400104, "android/webkit/WebView", "loadUrl", webView, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        webView.loadUrl(str);
    }

    /* renamed from: com_GlobalProxyLancet_-566326579_okhttp3_OkHttpClient$Builder_build, reason: not valid java name */
    public static OkHttpClient m157x12742f63(OkHttpClient.Builder builder) {
        if (HeliosOptimize.shouldSkip(8400102, builder)) {
            return builder.build();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(8400102, builder, objArr)) {
            return builder.build();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Lokhttp3/OkHttpClient;");
        extraInfo.setHashTokenValue(-566326579);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(8400102, "okhttp3/OkHttpClient$Builder", "build", builder, objArr, "okhttp3.OkHttpClient", extraInfo);
        return resultPreInvoke.isIntercept() ? (OkHttpClient) resultPreInvoke.getReturnValue() : builder.build();
    }

    /* renamed from: com_GlobalProxyLancet_-592030443_android_telephony_TelephonyManager_getImei, reason: not valid java name */
    public static String m158xaaa1c48a(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(101601, telephonyManager)) {
            return telephonyManager.getImei();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101601, telephonyManager, objArr)) {
            return telephonyManager.getImei();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-592030443);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101601, "android/telephony/TelephonyManager", "getImei", telephonyManager, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101601, "android/telephony/TelephonyManager", "getImei", telephonyManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String imei = telephonyManager.getImei();
        heliosApiHook.postInvoke(101601, "android/telephony/TelephonyManager", "getImei", telephonyManager, objArr, imei, extraInfo, true);
        return imei;
    }

    /* renamed from: com_GlobalProxyLancet_-644069092_android_content_ContentResolver_query, reason: not valid java name */
    public static Cursor m159xf427574b(ContentResolver contentResolver, Uri uri, String[] strArr, Bundle bundle, CancellationSignal cancellationSignal) {
        if (HeliosOptimize.shouldSkip(240004, contentResolver)) {
            return contentResolver.query(uri, strArr, bundle, cancellationSignal);
        }
        Object[] objArr = {uri, strArr, bundle, cancellationSignal};
        if (HeliosOptimize.shouldSkip(240004, contentResolver, objArr)) {
            return contentResolver.query(uri, strArr, bundle, cancellationSignal);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;[Ljava/lang/String;Landroid/os/Bundle;Landroid/os/CancellationSignal;)Landroid/database/Cursor;");
        extraInfo.setHashTokenValue(-644069092);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(240004, "android/content/ContentResolver", "query", contentResolver, objArr, "android.database.Cursor", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(240004, "android/content/ContentResolver", "query", contentResolver, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (Cursor) resultPreInvoke.getReturnValue();
        }
        Cursor cursorQuery = contentResolver.query(uri, strArr, bundle, cancellationSignal);
        heliosApiHook.postInvoke(240004, "android/content/ContentResolver", "query", contentResolver, objArr, cursorQuery, extraInfo, true);
        return cursorQuery;
    }

    /* renamed from: com_GlobalProxyLancet_-705542766_android_location_LocationManager_requestLocationUpdates, reason: not valid java name */
    public static void m160xd4080314(LocationManager locationManager, String str, long j, float f, LocationListener locationListener, Looper looper) {
        if (HeliosOptimize.shouldSkip(100001, locationManager)) {
            locationManager.requestLocationUpdates(str, j, f, locationListener, looper);
            return;
        }
        Object[] objArr = {str, Long.valueOf(j), Float.valueOf(f), locationListener, looper};
        if (HeliosOptimize.shouldSkip(100001, locationManager, objArr)) {
            locationManager.requestLocationUpdates(str, j, f, locationListener, looper);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;JFLandroid/location/LocationListener;Landroid/os/Looper;)V");
        extraInfo.setHashTokenValue(-705542766);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100001, "android/location/LocationManager", "requestLocationUpdates", locationManager, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        locationManager.requestLocationUpdates(str, j, f, locationListener, looper);
    }

    /* renamed from: com_GlobalProxyLancet_-745777503_android_content_pm_PackageManager_getPackageInfo, reason: not valid java name */
    public static PackageInfo m161xa76afa24(PackageManager packageManager, String str, int i) {
        if (HeliosOptimize.shouldSkip(101312, packageManager)) {
            return packageManager.getPackageInfo(str, i);
        }
        Object[] objArr = {str, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(101312, packageManager, objArr)) {
            return packageManager.getPackageInfo(str, i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;");
        extraInfo.setHashTokenValue(-745777503);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101312, "android/content/pm/PackageManager", "getPackageInfo", packageManager, objArr, "android.content.pm.PackageInfo", extraInfo);
        return resultPreInvoke.isIntercept() ? (PackageInfo) resultPreInvoke.getReturnValue() : packageManager.getPackageInfo(str, i);
    }

    /* renamed from: com_GlobalProxyLancet_-79999737_java_net_URL_openConnection, reason: not valid java name */
    public static URLConnection m162com_GlobalProxyLancet_79999737_java_net_URL_openConnection(URL url) {
        if (HeliosOptimize.shouldSkip(8400103, url)) {
            return url.openConnection();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(8400103, url, objArr)) {
            return url.openConnection();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/net/URLConnection;");
        extraInfo.setHashTokenValue(-79999737);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(8400103, "java/net/URL", "openConnection", url, objArr, "java.net.URLConnection", extraInfo);
        return resultPreInvoke.isIntercept() ? (URLConnection) resultPreInvoke.getReturnValue() : url.openConnection();
    }

    /* renamed from: com_GlobalProxyLancet_-946927954_android_hardware_SensorManager_getDefaultSensor, reason: not valid java name */
    public static Sensor m163x531e601a(SensorManager sensorManager, int i) {
        if (HeliosOptimize.shouldSkip(100703, sensorManager)) {
            return sensorManager.getDefaultSensor(i);
        }
        Object[] objArr = {Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(100703, sensorManager, objArr)) {
            return sensorManager.getDefaultSensor(i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)Landroid/hardware/Sensor;");
        extraInfo.setHashTokenValue(-946927954);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100703, "android/hardware/SensorManager", "getDefaultSensor", sensorManager, objArr, "android.hardware.Sensor", extraInfo);
        return resultPreInvoke.isIntercept() ? (Sensor) resultPreInvoke.getReturnValue() : sensorManager.getDefaultSensor(i);
    }

    /* renamed from: com_GlobalProxyLancet_-997420241_android_content_ClipboardManager_setPrimaryClip, reason: not valid java name */
    public static void m164x48c02943(ClipboardManager clipboardManager, ClipData clipData) {
        if (HeliosOptimize.shouldSkip(101807, clipboardManager)) {
            clipboardManager.setPrimaryClip(clipData);
            return;
        }
        Object[] objArr = {clipData};
        if (HeliosOptimize.shouldSkip(101807, clipboardManager, objArr)) {
            clipboardManager.setPrimaryClip(clipData);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/ClipData;)V");
        extraInfo.setHashTokenValue(-997420241);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(101807, "android/content/ClipboardManager", "setPrimaryClip", clipboardManager, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        clipboardManager.setPrimaryClip(clipData);
    }

    public static void com_GlobalProxyLancet_1001898195_android_location_LocationManager_requestLocationUpdates(LocationManager locationManager, String str, long j, float f, Executor executor, LocationListener locationListener) {
        if (HeliosOptimize.shouldSkip(100001, locationManager)) {
            locationManager.requestLocationUpdates(str, j, f, executor, locationListener);
            return;
        }
        Object[] objArr = {str, Long.valueOf(j), Float.valueOf(f), executor, locationListener};
        if (HeliosOptimize.shouldSkip(100001, locationManager, objArr)) {
            locationManager.requestLocationUpdates(str, j, f, executor, locationListener);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;JFLjava/util/concurrent/Executor;Landroid/location/LocationListener;)V");
        extraInfo.setHashTokenValue(1001898195);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100001, "android/location/LocationManager", "requestLocationUpdates", locationManager, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        locationManager.requestLocationUpdates(str, j, f, executor, locationListener);
    }

    public static void com_GlobalProxyLancet_1010679644_android_location_LocationManager_requestSingleUpdate(LocationManager locationManager, Criteria criteria, LocationListener locationListener, Looper looper) {
        if (HeliosOptimize.shouldSkip(100002, locationManager)) {
            locationManager.requestSingleUpdate(criteria, locationListener, looper);
            return;
        }
        Object[] objArr = {criteria, locationListener, looper};
        if (HeliosOptimize.shouldSkip(100002, locationManager, objArr)) {
            locationManager.requestSingleUpdate(criteria, locationListener, looper);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/location/Criteria;Landroid/location/LocationListener;Landroid/os/Looper;)V");
        extraInfo.setHashTokenValue(1010679644);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100002, "android/location/LocationManager", "requestSingleUpdate", locationManager, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        locationManager.requestSingleUpdate(criteria, locationListener, looper);
    }

    public static void com_GlobalProxyLancet_112617419_android_location_LocationManager_requestLocationUpdates(LocationManager locationManager, long j, float f, Criteria criteria, LocationListener locationListener, Looper looper) {
        if (HeliosOptimize.shouldSkip(100001, locationManager)) {
            locationManager.requestLocationUpdates(j, f, criteria, locationListener, looper);
            return;
        }
        Object[] objArr = {Long.valueOf(j), Float.valueOf(f), criteria, locationListener, looper};
        if (HeliosOptimize.shouldSkip(100001, locationManager, objArr)) {
            locationManager.requestLocationUpdates(j, f, criteria, locationListener, looper);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(JFLandroid/location/Criteria;Landroid/location/LocationListener;Landroid/os/Looper;)V");
        extraInfo.setHashTokenValue(112617419);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100001, "android/location/LocationManager", "requestLocationUpdates", locationManager, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        locationManager.requestLocationUpdates(j, f, criteria, locationListener, looper);
    }

    public static String com_GlobalProxyLancet_121457016_android_provider_Settings$Secure_getString(ContentResolver contentResolver, String str) {
        if (HeliosOptimize.shouldSkip(102004, Settings.Secure.class)) {
            return Settings.Secure.getString(contentResolver, str);
        }
        Object[] objArr = {contentResolver, str};
        if (HeliosOptimize.shouldSkip(102004, Settings.Secure.class, objArr)) {
            return Settings.Secure.getString(contentResolver, str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;");
        extraInfo.setHashTokenValue(121457016);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102004, "android/provider/Settings$Secure", "getString", Settings.Secure.class, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102004, "android/provider/Settings$Secure", "getString", Settings.Secure.class, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String string = Settings.Secure.getString(contentResolver, str);
        heliosApiHook.postInvoke(102004, "android/provider/Settings$Secure", "getString", Settings.Secure.class, objArr, string, extraInfo, true);
        return string;
    }

    public static void com_GlobalProxyLancet_126246912_android_location_LocationManager_requestSingleUpdate(LocationManager locationManager, String str, PendingIntent pendingIntent) {
        if (HeliosOptimize.shouldSkip(100002, locationManager)) {
            locationManager.requestSingleUpdate(str, pendingIntent);
            return;
        }
        Object[] objArr = {str, pendingIntent};
        if (HeliosOptimize.shouldSkip(100002, locationManager, objArr)) {
            locationManager.requestSingleUpdate(str, pendingIntent);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Landroid/app/PendingIntent;)V");
        extraInfo.setHashTokenValue(126246912);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100002, "android/location/LocationManager", "requestSingleUpdate", locationManager, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        locationManager.requestSingleUpdate(str, pendingIntent);
    }

    public static String com_GlobalProxyLancet_1322749474_android_telephony_TelephonyManager_getImei(TelephonyManager telephonyManager, int i) {
        if (HeliosOptimize.shouldSkip(101601, telephonyManager)) {
            return telephonyManager.getImei(i);
        }
        Object[] objArr = {Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(101601, telephonyManager, objArr)) {
            return telephonyManager.getImei(i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)Ljava/lang/String;");
        extraInfo.setHashTokenValue(1322749474);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101601, "android/telephony/TelephonyManager", "getImei", telephonyManager, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101601, "android/telephony/TelephonyManager", "getImei", telephonyManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String imei = telephonyManager.getImei(i);
        heliosApiHook.postInvoke(101601, "android/telephony/TelephonyManager", "getImei", telephonyManager, objArr, imei, extraInfo, true);
        return imei;
    }

    public static boolean com_GlobalProxyLancet_1516054115_android_content_Context_bindService(Context context, Intent intent, ServiceConnection serviceConnection, int i) {
        if (HeliosOptimize.shouldSkip(101401, context)) {
            return context.bindService(intent, serviceConnection, i);
        }
        Object[] objArr = {intent, serviceConnection, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(101401, context, objArr)) {
            return context.bindService(intent, serviceConnection, i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z");
        extraInfo.setHashTokenValue(1516054115);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101401, "android/content/Context", "bindService", context, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : context.bindService(intent, serviceConnection, i);
    }

    public static boolean com_GlobalProxyLancet_1672651443_android_media_ExifInterface_getLatLong(ExifInterface exifInterface, float[] fArr) {
        if (HeliosOptimize.shouldSkip(100019, exifInterface)) {
            return exifInterface.getLatLong(fArr);
        }
        Object[] objArr = {fArr};
        if (HeliosOptimize.shouldSkip(100019, exifInterface, objArr)) {
            return exifInterface.getLatLong(fArr);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "([F)Z");
        extraInfo.setHashTokenValue(1672651443);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100019, "android/media/ExifInterface", "getLatLong", exifInterface, objArr, "boolean", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100019, "android/media/ExifInterface", "getLatLong", exifInterface, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Boolean) resultPreInvoke.getReturnValue()).booleanValue();
        }
        boolean latLong = exifInterface.getLatLong(fArr);
        heliosApiHook.postInvoke(100019, "android/media/ExifInterface", "getLatLong", exifInterface, objArr, Boolean.valueOf(latLong), extraInfo, true);
        return latLong;
    }

    public static String[] com_GlobalProxyLancet_1727587825_android_content_pm_PackageManager_getPackagesForUid(PackageManager packageManager, int i) {
        if (HeliosOptimize.shouldSkip(101310, packageManager)) {
            return packageManager.getPackagesForUid(i);
        }
        Object[] objArr = {Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(101310, packageManager, objArr)) {
            return packageManager.getPackagesForUid(i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)[Ljava/lang/String;");
        extraInfo.setHashTokenValue(1727587825);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101310, "android/content/pm/PackageManager", "getPackagesForUid", packageManager, objArr, "java.lang.String[]", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101310, "android/content/pm/PackageManager", "getPackagesForUid", packageManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String[]) resultPreInvoke.getReturnValue();
        }
        String[] packagesForUid = packageManager.getPackagesForUid(i);
        heliosApiHook.postInvoke(101310, "android/content/pm/PackageManager", "getPackagesForUid", packageManager, objArr, packagesForUid, extraInfo, true);
        return packagesForUid;
    }

    public static Cursor com_GlobalProxyLancet_1739854449_android_content_ContentResolver_query(ContentResolver contentResolver, Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
        if (HeliosOptimize.shouldSkip(240004, contentResolver)) {
            return contentResolver.query(uri, strArr, str, strArr2, str2, cancellationSignal);
        }
        Object[] objArr = {uri, strArr, str, strArr2, str2, cancellationSignal};
        if (HeliosOptimize.shouldSkip(240004, contentResolver, objArr)) {
            return contentResolver.query(uri, strArr, str, strArr2, str2, cancellationSignal);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/database/Cursor;");
        extraInfo.setHashTokenValue(1739854449);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(240004, "android/content/ContentResolver", "query", contentResolver, objArr, "android.database.Cursor", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(240004, "android/content/ContentResolver", "query", contentResolver, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (Cursor) resultPreInvoke.getReturnValue();
        }
        Cursor cursorQuery = contentResolver.query(uri, strArr, str, strArr2, str2, cancellationSignal);
        heliosApiHook.postInvoke(240004, "android/content/ContentResolver", "query", contentResolver, objArr, cursorQuery, extraInfo, true);
        return cursorQuery;
    }

    public static void com_GlobalProxyLancet_1771305326_android_location_LocationManager_requestLocationUpdates(LocationManager locationManager, String str, long j, float f, PendingIntent pendingIntent) {
        if (HeliosOptimize.shouldSkip(100001, locationManager)) {
            locationManager.requestLocationUpdates(str, j, f, pendingIntent);
            return;
        }
        Object[] objArr = {str, Long.valueOf(j), Float.valueOf(f), pendingIntent};
        if (HeliosOptimize.shouldSkip(100001, locationManager, objArr)) {
            locationManager.requestLocationUpdates(str, j, f, pendingIntent);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;JFLandroid/app/PendingIntent;)V");
        extraInfo.setHashTokenValue(1771305326);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100001, "android/location/LocationManager", "requestLocationUpdates", locationManager, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        locationManager.requestLocationUpdates(str, j, f, pendingIntent);
    }

    public static int com_GlobalProxyLancet_1826419253_android_content_Context_checkSelfPermission(Context context, String str) {
        if (HeliosOptimize.shouldSkip(102608, context)) {
            return context.checkSelfPermission(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(102608, context, objArr)) {
            return context.checkSelfPermission(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(1826419253));
        extraInfo.setHashTokenValue(1826419253);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102608, "android/content/Context", "checkSelfPermission", context, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : context.checkSelfPermission(str);
    }

    public static int com_GlobalProxyLancet_2007416786_android_content_ContentResolver_update(ContentResolver contentResolver, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        if (HeliosOptimize.shouldSkip(240018, contentResolver)) {
            return contentResolver.update(uri, contentValues, str, strArr);
        }
        Object[] objArr = {uri, contentValues, str, strArr};
        if (HeliosOptimize.shouldSkip(240018, contentResolver, objArr)) {
            return contentResolver.update(uri, contentValues, str, strArr);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(2007416786);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(240018, "android/content/ContentResolver", "update", contentResolver, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : contentResolver.update(uri, contentValues, str, strArr);
    }

    public static List com_GlobalProxyLancet_2056738312_android_hardware_SensorManager_getSensorList(SensorManager sensorManager, int i) {
        if (HeliosOptimize.shouldSkip(100702, sensorManager)) {
            return sensorManager.getSensorList(i);
        }
        Object[] objArr = {Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(100702, sensorManager, objArr)) {
            return sensorManager.getSensorList(i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)Ljava/util/List;");
        extraInfo.setHashTokenValue(2056738312);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100702, "android/hardware/SensorManager", "getSensorList", sensorManager, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : sensorManager.getSensorList(i);
    }

    public static void com_GlobalProxyLancet_2128715254_android_app_Fragment_requestPermissions(Fragment fragment, String[] strArr, int i) {
        if (HeliosOptimize.shouldSkip(102601, fragment)) {
            fragment.requestPermissions(strArr, i);
            return;
        }
        Object[] objArr = {strArr, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(102601, fragment, objArr)) {
            fragment.requestPermissions(strArr, i);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "([Ljava/lang/String;I)V");
        extraInfo.setHashTokenValue(2128715254);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102601, "android/app/Fragment", "requestPermissions", fragment, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        fragment.requestPermissions(strArr, i);
    }

    public static List com_GlobalProxyLancet_240646380_android_content_pm_PackageManager_getInstalledPackages(PackageManager packageManager, int i) {
        if (HeliosOptimize.shouldSkip(101309, packageManager)) {
            return packageManager.getInstalledPackages(i);
        }
        Object[] objArr = {Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(101309, packageManager, objArr)) {
            return packageManager.getInstalledPackages(i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)Ljava/util/List;");
        extraInfo.setHashTokenValue(240646380);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101309, "android/content/pm/PackageManager", "getInstalledPackages", packageManager, objArr, "java.util.List", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101309, "android/content/pm/PackageManager", "getInstalledPackages", packageManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (List) resultPreInvoke.getReturnValue();
        }
        List<PackageInfo> installedPackages = packageManager.getInstalledPackages(i);
        heliosApiHook.postInvoke(101309, "android/content/pm/PackageManager", "getInstalledPackages", packageManager, objArr, installedPackages, extraInfo, true);
        return installedPackages;
    }

    public static void com_GlobalProxyLancet_249116438_android_app_Activity_requestPermissions(Activity activity, String[] strArr, int i) {
        if (HeliosOptimize.shouldSkip(102600, activity)) {
            activity.requestPermissions(strArr, i);
            return;
        }
        Object[] objArr = {strArr, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(102600, activity, objArr)) {
            activity.requestPermissions(strArr, i);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "([Ljava/lang/String;I)V");
        extraInfo.setHashTokenValue(249116438);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102600, "android/app/Activity", "requestPermissions", activity, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        activity.requestPermissions(strArr, i);
    }

    public static ApplicationInfo com_GlobalProxyLancet_455020513_android_content_pm_PackageManager_getApplicationInfo(PackageManager packageManager, String str, int i) {
        if (HeliosOptimize.shouldSkip(101313, packageManager)) {
            return packageManager.getApplicationInfo(str, i);
        }
        Object[] objArr = {str, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(101313, packageManager, objArr)) {
            return packageManager.getApplicationInfo(str, i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;");
        extraInfo.setHashTokenValue(455020513);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101313, "android/content/pm/PackageManager", "getApplicationInfo", packageManager, objArr, "android.content.pm.ApplicationInfo", extraInfo);
        return resultPreInvoke.isIntercept() ? (ApplicationInfo) resultPreInvoke.getReturnValue() : packageManager.getApplicationInfo(str, i);
    }

    public static void com_GlobalProxyLancet_570245102_android_location_LocationManager_requestSingleUpdate(LocationManager locationManager, Criteria criteria, PendingIntent pendingIntent) {
        if (HeliosOptimize.shouldSkip(100002, locationManager)) {
            locationManager.requestSingleUpdate(criteria, pendingIntent);
            return;
        }
        Object[] objArr = {criteria, pendingIntent};
        if (HeliosOptimize.shouldSkip(100002, locationManager, objArr)) {
            locationManager.requestSingleUpdate(criteria, pendingIntent);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/location/Criteria;Landroid/app/PendingIntent;)V");
        extraInfo.setHashTokenValue(570245102);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100002, "android/location/LocationManager", "requestSingleUpdate", locationManager, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        locationManager.requestSingleUpdate(criteria, pendingIntent);
    }

    public static Cursor com_GlobalProxyLancet_715704134_android_content_ContentResolver_query(ContentResolver contentResolver, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        if (HeliosOptimize.shouldSkip(240004, contentResolver)) {
            return contentResolver.query(uri, strArr, str, strArr2, str2);
        }
        Object[] objArr = {uri, strArr, str, strArr2, str2};
        if (HeliosOptimize.shouldSkip(240004, contentResolver, objArr)) {
            return contentResolver.query(uri, strArr, str, strArr2, str2);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;");
        extraInfo.setHashTokenValue(715704134);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(240004, "android/content/ContentResolver", "query", contentResolver, objArr, "android.database.Cursor", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(240004, "android/content/ContentResolver", "query", contentResolver, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (Cursor) resultPreInvoke.getReturnValue();
        }
        Cursor cursorQuery = contentResolver.query(uri, strArr, str, strArr2, str2);
        heliosApiHook.postInvoke(240004, "android/content/ContentResolver", "query", contentResolver, objArr, cursorQuery, extraInfo, true);
        return cursorQuery;
    }

    public static void com_GlobalProxyLancet_864103436_android_location_LocationManager_requestLocationUpdates(LocationManager locationManager, long j, float f, Criteria criteria, Executor executor, LocationListener locationListener) {
        if (HeliosOptimize.shouldSkip(100001, locationManager)) {
            locationManager.requestLocationUpdates(j, f, criteria, executor, locationListener);
            return;
        }
        Object[] objArr = {Long.valueOf(j), Float.valueOf(f), criteria, executor, locationListener};
        if (HeliosOptimize.shouldSkip(100001, locationManager, objArr)) {
            locationManager.requestLocationUpdates(j, f, criteria, executor, locationListener);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(JFLandroid/location/Criteria;Ljava/util/concurrent/Executor;Landroid/location/LocationListener;)V");
        extraInfo.setHashTokenValue(864103436);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100001, "android/location/LocationManager", "requestLocationUpdates", locationManager, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        locationManager.requestLocationUpdates(j, f, criteria, executor, locationListener);
    }

    public static String com_GlobalProxyLancet_926936798_android_telephony_TelephonyManager_getDeviceId(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(101600, telephonyManager)) {
            return telephonyManager.getDeviceId();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101600, telephonyManager, objArr)) {
            return telephonyManager.getDeviceId();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(926936798);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101600, "android/telephony/TelephonyManager", "getDeviceId", telephonyManager, objArr, "java.lang.String", extraInfo);
        return resultPreInvoke.isIntercept() ? (String) resultPreInvoke.getReturnValue() : telephonyManager.getDeviceId();
    }

    public static void com_GlobalProxyLancet_951264266_android_location_LocationManager_requestSingleUpdate(LocationManager locationManager, String str, LocationListener locationListener, Looper looper) {
        if (HeliosOptimize.shouldSkip(100002, locationManager)) {
            locationManager.requestSingleUpdate(str, locationListener, looper);
            return;
        }
        Object[] objArr = {str, locationListener, looper};
        if (HeliosOptimize.shouldSkip(100002, locationManager, objArr)) {
            locationManager.requestSingleUpdate(str, locationListener, looper);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Landroid/location/LocationListener;Landroid/os/Looper;)V");
        extraInfo.setHashTokenValue(951264266);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100002, "android/location/LocationManager", "requestSingleUpdate", locationManager, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        locationManager.requestSingleUpdate(str, locationListener, looper);
    }

    public static Bitmap com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(Bitmap bitmap, int i, int i2, int i3, int i4) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, i, i2, i3, i4);
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return bitmapCreateBitmap;
        }
        C1275970jCS.LIZ(bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }

    public static Bitmap com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(int i, int i2, Bitmap.Config config, boolean z, ColorSpace colorSpace) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, config, z, colorSpace);
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return bitmapCreateBitmap;
        }
        C1275970jCS.LIZ(bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }

    public static Looper com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() {
        if (C699102hO.LIZ == 1) {
            Looper looper = MainLooperLancet.mainLooper;
            if (looper == null) {
                Looper mainLooper = Looper.getMainLooper();
                MainLooperLancet.mainLooper = mainLooper;
                return mainLooper;
            }
            return looper;
        }
        return Looper.getMainLooper();
    }

    public static Resources com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem() {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return Resources.getSystem();
        }
        Resources system = Resources.getSystem();
        C1275970jCS.LIZIZ(null, system);
        return system;
    }

    public static ExecutorService com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor() {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.FIXED);
        builderNewBuilder.nThread(1);
        return ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static void com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_prepare() {
        if (Looper.myLooper() == null) {
            Looper.prepare();
        } else {
            Ensure.ensureNotReachHere(new RuntimeException("Only one Looper may be created per thread"));
        }
    }

    public static CoroutineDispatcher com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault() {
        if (DispatcherLancetExp.LIZ()) {
            try {
                TextUtils.equals(AppContextManager.INSTANCE.getChannel(), "local_test");
                return DispatcherLancet.getDefault();
            } catch (Throwable th) {
                TextUtils.equals(AppContextManager.INSTANCE.getChannel(), "local_test");
                EnsureManager.ensureNotReachHere(th, "DispatcherLancet-hookDefault");
                return Dispatchers.getDefault();
            }
        }
        return Dispatchers.getDefault();
    }

    public static CoroutineDispatcher com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO() {
        if (DispatcherLancetExp.LIZ()) {
            try {
                TextUtils.equals(AppContextManager.INSTANCE.getChannel(), "local_test");
                return DispatcherLancet.getIO();
            } catch (Throwable th) {
                TextUtils.equals(AppContextManager.INSTANCE.getChannel(), "local_test");
                EnsureManager.ensureNotReachHere(th, "DispatcherLancet-hookIO");
                return Dispatchers.getIO();
            }
        }
        return Dispatchers.getIO();
    }

    public static ExecutorService com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool() {
        if (((Boolean) ThreadPoolConfig.LIZJ.getValue()).booleanValue()) {
            return ThreadPoolLancet.SingletonLoader.sGlobalCachedPool;
        }
        if (((Boolean) ThreadPoolConfig.LIZLLL.getValue()).booleanValue()) {
            return ThreadPoolHelper.getIOExecutor();
        }
        return ExecutorsHook.newCachedThreadPool();
    }

    public static ScheduledExecutorService com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor() {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.SCHEDULED);
        builderNewBuilder.nThread(1);
        return (ScheduledExecutorService) ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static String com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState() {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            FileDirLancet.externalStorageState = "";
            return Environment.getExternalStorageState();
        }
        if (!IPCOpt.isExternalStorageCacheAvailable()) {
            FileDirLancet.externalStorageState = "";
            return Environment.getExternalStorageState();
        }
        if (TextUtils.isEmpty(FileDirLancet.externalStorageState) || FileDirLancet.externalStorageState != "mounted" || !IPCOpt.optExternalStorage()) {
            FileDirLancet.externalStorageState = Environment.getExternalStorageState();
        }
        return FileDirLancet.externalStorageState;
    }

    public static boolean com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_isExternalStorageEmulated() {
        int i = -1;
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            FileDirLancet.externalStorageEmulated = -1;
            return Environment.isExternalStorageEmulated();
        }
        if (!IPCOpt.isExternalStorageCacheAvailable()) {
            FileDirLancet.externalStorageEmulated = -1;
            return Environment.isExternalStorageEmulated();
        }
        if (FileDirLancet.externalStorageEmulated == -1 || !IPCOpt.optExternalStorage()) {
            if (Environment.isExternalStorageEmulated()) {
                i = 1;
            }
            FileDirLancet.externalStorageEmulated = i;
        }
        if (FileDirLancet.externalStorageEmulated > 0) {
            return true;
        }
        return false;
    }

    public static File com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory() {
        String absolutePath = null;
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            FileDirLancet.externalStorageDirectory = null;
            return Environment.getExternalStorageDirectory();
        }
        if (!IPCOpt.isExternalStorageCacheAvailable()) {
            FileDirLancet.externalStorageDirectory = null;
            return Environment.getExternalStorageDirectory();
        }
        if (FileDirLancet.externalStorageDirectory != null && IPCOpt.optExternalStorage()) {
            if (IPCOpt.needCheck()) {
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                if (externalStorageDirectory != null) {
                    absolutePath = externalStorageDirectory.getAbsolutePath();
                }
                IPCOpt.compareOpt("sm_dir", absolutePath, FileDirLancet.externalStorageDirectory.getAbsolutePath());
            }
            return FileDirLancet.externalStorageDirectory;
        }
        File externalStorageDirectory2 = Environment.getExternalStorageDirectory();
        FileDirLancet.externalStorageDirectory = externalStorageDirectory2;
        return externalStorageDirectory2;
    }

    public static void com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(PopupWindow popupWindow) {
        popupWindow.dismiss();
    }

    public static void com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(Throwable th) {
    }

    public static void com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(Dialog dialog) {
        dialog.show();
        DialogLancet.injectIfEnable(dialog);
    }

    public static AlertDialog com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow(AlertDialog.Builder builder) {
        AlertDialog alertDialogShow = builder.show();
        C1254790ieI.LIZ(alertDialogShow);
        return alertDialogShow;
    }

    public static androidx.appcompat.app.AlertDialog com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShowX(AlertDialog.Builder builder) {
        androidx.appcompat.app.AlertDialog alertDialogShow = builder.show();
        C1254790ieI.LIZ(alertDialogShow);
        return alertDialogShow;
    }

    public static void com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        dialog.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(Dialog dialog) {
        com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dialog);
        C1254790ieI.LIZ(dialog);
    }

    public static void com_ss_android_ugc_aweme_lancet_JatoBoostLancet_load(String str) {
        System.load(str);
        JatoBoostLancet.checkIfLoadTTMPlayer(str);
    }

    public static void com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(ViewGroup viewGroup) {
        RemoveViewLancet.addHookInfoIfEnabled(viewGroup);
        viewGroup.removeAllViews();
    }

    public static void com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViewsInLayout(ViewGroup viewGroup) {
        RemoveViewLancet.addHookInfoIfEnabled(viewGroup);
        viewGroup.removeAllViewsInLayout();
    }

    public static Matrix com_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix(View view) {
        ViewLancet.check();
        return view.getMatrix();
    }

    public static int com_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet_getDataNetworkType(TelephonyManager telephonyManager) {
        try {
            return m147xaa8e336c(telephonyManager);
        } catch (Exception unused) {
            return 0;
        }
    }

    public static boolean com_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_hasPrimaryClip(ClipboardManager clipboardManager) {
        if (C2397761Imx.LIZIZ.canReadClipBoard()) {
            return m143xbf6b16e1(clipboardManager);
        }
        return false;
    }

    public static Bitmap com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(String str) {
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str);
        C1275970jCS.LIZ(bitmapDecodeFile);
        return bitmapDecodeFile;
    }

    public static Bitmap com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFileDescriptor(FileDescriptor fileDescriptor) {
        Bitmap bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(fileDescriptor);
        C1275970jCS.LIZ(bitmapDecodeFileDescriptor);
        return bitmapDecodeFileDescriptor;
    }

    public static void com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast toast) {
        if (Build.VERSION.SDK_INT == 25) {
            C826250WMq.LIZ(toast);
        }
        toast.show();
    }

    public static FileChannel com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(FileOutputStream fileOutputStream) {
        if (FileLancet.interceptorSaveAlbumFilePath(fileOutputStream)) {
            return null;
        }
        return fileOutputStream.getChannel();
    }

    public static ServiceLoader com_ss_android_ugc_aweme_lancet_ServiceLoaderLancet_load(Class cls) {
        if ((C461700Hwr.LIZIZ & 4) > 0) {
            C461700Hwr.LIZLLL();
        }
        return ServiceLoader.load(cls);
    }

    public static int com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(View view) {
        if (ViewLancet.isFakeScrollY(view)) {
            return ViewLancet.getFakeScrollY(view);
        }
        return view.getScrollY();
    }

    public static int com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(View view) {
        int iLIZJ = SystemFlagMerger.LIZJ(view);
        if (iLIZJ < 0) {
            return view.getSystemUiVisibility();
        }
        return iLIZJ;
    }

    public static ClipDescription com_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_getPrimaryClipDescription(ClipboardManager clipboardManager) {
        if (C2397761Imx.LIZIZ.canReadClipBoard()) {
            return m154x675a2d6f(clipboardManager);
        }
        return new ClipDescription("", new String[0]);
    }

    public static Bitmap com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(InputStream inputStream) {
        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStream);
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return bitmapDecodeStream;
        }
        C1275970jCS.LIZ(bitmapDecodeStream);
        return bitmapDecodeStream;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AdapterView.OnItemClickListener com_ss_android_ugc_aweme_lancet_BstHook_getOnItemClickListener(AdapterView adapterView) {
        AdapterView.OnItemClickListener onItemClickListener;
        AdapterView.OnItemClickListener onItemClickListener2 = adapterView.getOnItemClickListener();
        if ((onItemClickListener2 instanceof C823730WCy) && (onItemClickListener = (AdapterView.OnItemClickListener) ((C822130W6u) onItemClickListener2).a) != null) {
            return onItemClickListener;
        }
        return onItemClickListener2;
    }

    public static View com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(Window window) {
        Thread threadCurrentThread;
        View decorView = window.getDecorView();
        if (DecorViewLancet.isEnable && (threadCurrentThread = ThreadMethodProxy.currentThread()) != DecorViewLancet.sMainThread) {
            DecorViewLancet.generateDebugInfo(threadCurrentThread, "getDecorView");
        }
        return decorView;
    }

    public static boolean com_ss_android_ugc_aweme_lancet_DecorViewLancet_hasWindowFocus(Activity activity) {
        Thread threadCurrentThread;
        boolean zHasWindowFocus = activity.hasWindowFocus();
        if (DecorViewLancet.isEnable && (threadCurrentThread = ThreadMethodProxy.currentThread()) != DecorViewLancet.sMainThread) {
            DecorViewLancet.generateDebugInfo(threadCurrentThread, "hasWindowFocus");
        }
        return zHasWindowFocus;
    }

    public static void com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(String str) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
            return;
        }
        try {
            C974000bLP.LIZIZ(str);
            com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
            C974000bLP.LIZ(str, true);
            JatoBoostLancet.checkIfLoadTTMPlayer(str);
        } catch (Throwable th) {
            C974000bLP.LIZ(str, false);
            throw th;
        }
    }

    public static void com_ss_android_ugc_aweme_lancet_KeepAliveLancet_initTTWebView(Context context) {
        if (ComplianceBusinessServiceImpl.LIZ().isForbiddenKeepAlive(1)) {
            ALog.i("KeepAliveLancet", "Hook TTWebSdk.initTTWebView");
        } else {
            TTWebSdk.initTTWebView(context);
        }
    }

    public static Pattern com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(String str) {
        try {
            return Pattern.compile(str);
        } catch (Throwable th) {
            PatternProtectLancet.removeLancet(th);
            Ensure.ensureNotReachHereWithLogType("TYPE_CRASH_PROTECT", th, "PATTERN_PROTECT_THROWABLE");
            return Pattern.compile("90c1f79e-55f2-4922-bf16-7cc8291bba23_ce017984-8162-4459-bb96-4f53a723779f");
        }
    }

    public static void com_ss_android_ugc_aweme_lancet_ProcessLancet_exit(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("System exit killed, status is ");
        sb.append(i);
        CrashlyticsWrapper.logException(new ProcessLancet.KillProcessException(StringBuilderCache.release(sb)));
        System.exit(i);
    }

    public static void com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Process killProcess, pid is ");
        sb.append(i);
        CrashlyticsWrapper.logException(new ProcessLancet.KillProcessException(StringBuilderCache.release(sb)));
        Process.killProcess(i);
    }

    public static View com_ss_android_ugc_aweme_lancet_Target30CompatLancet_getToastView(Toast toast) {
        if (Build.VERSION.SDK_INT > 29) {
            return new View(AppContextManager.INSTANCE.getApplicationContext());
        }
        return toast.getView();
    }

    public static String com_ss_android_ugc_aweme_lancet_TeenPrivacyLancet_getDeviceId(TelephonyManager telephonyManager) {
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return null;
        }
        return com_GlobalProxyLancet_926936798_android_telephony_TelephonyManager_getDeviceId(telephonyManager);
    }

    public static String com_ss_android_ugc_aweme_lancet_TeenPrivacyLancet_getIccId(SubscriptionInfo subscriptionInfo) {
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return null;
        }
        return m148x4ecfb3b8(subscriptionInfo);
    }

    public static String com_ss_android_ugc_aweme_lancet_TeenPrivacyLancet_getImei(TelephonyManager telephonyManager) {
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return null;
        }
        return m158xaaa1c48a(telephonyManager);
    }

    public static String com_ss_android_ugc_aweme_lancet_TeenPrivacyLancet_getSubscriberId(TelephonyManager telephonyManager) {
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return null;
        }
        return m150xdcaebdc2(telephonyManager);
    }

    public static ExecutorService com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool(ThreadFactory threadFactory) {
        if (!(threadFactory instanceof SimpleThreadFactory) && !(threadFactory instanceof DefaultThreadFactory)) {
            return ExecutorsHook.newCachedThreadPool(threadFactory);
        }
        return ThreadPoolHelper.getIOExecutor();
    }

    public static ScheduledExecutorService com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor(ThreadFactory threadFactory) {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.SCHEDULED);
        builderNewBuilder.nThread(1);
        builderNewBuilder.LJI = threadFactory;
        return (ScheduledExecutorService) ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static WifiInfo com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo(WifiManager wifiManager) {
        if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() && !ComplianceServiceProvider.businessService().isGuestMode()) {
            return m155xe7796612(wifiManager);
        }
        Ensure.ensureNotReachHere("Helios_Skip_Err_getConnectionInfo");
        return null;
    }

    public static String com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDeviceId_com_ss_android_ugc_aweme_lancet_TeenPrivacyLancet_getDeviceId(TelephonyManager telephonyManager) {
        if (DeviceIdCache.getCacheDeviceId() == null) {
            DeviceIdCache.setDeviceId(com_ss_android_ugc_aweme_lancet_TeenPrivacyLancet_getDeviceId(telephonyManager));
            ComplianceServiceProvider.businessService().increaseCallImeiCount();
        }
        return DeviceIdCache.getCacheDeviceId();
    }

    public static String com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getImei_com_ss_android_ugc_aweme_lancet_TeenPrivacyLancet_getImei(TelephonyManager telephonyManager) {
        if (DeviceIdCache.getImei() == null) {
            DeviceIdCache.setImei(com_ss_android_ugc_aweme_lancet_TeenPrivacyLancet_getImei(telephonyManager));
            ComplianceServiceProvider.businessService().increaseCallImeiCount();
        }
        return DeviceIdCache.getImei();
    }

    public static void com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_clear(ArrayMap arrayMap) {
        if (ActivitiesArrayMap.getInstance().isTargetArrayMap(arrayMap)) {
            synchronized (ActivitiesArrayMap.getInstance().getResourcesManager()) {
                arrayMap.clear();
            }
            return;
        }
        arrayMap.clear();
    }

    public static void com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
    }

    public static void com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dialog);
    }

    public static LightenImageRequestBuilder com_ss_android_ugc_aweme_lancet_im_LightenLancet_load(String str) {
        AbTestMonitorImage.LIZ.getClass();
        if (AbTestMonitorImage.LIZ()) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
            lightenImageRequestBuilderLoad.callerId(LightenLancet.FROM_IM);
            return lightenImageRequestBuilderLoad;
        }
        return Lighten.load(str);
    }

    public static void com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        }
    }

    public static void com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dialog);
        }
    }

    public static void com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(PopupWindow popupWindow) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            popupWindow.dismiss();
            return;
        }
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZ(popupWindow);
        }
        popupWindow.dismiss();
    }

    public static void com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(PopupWindow popupWindow) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
            return;
        }
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZ(popupWindow);
        }
        com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
    }

    public static String com_ss_android_ugc_aweme_lancet_webview_WebSettingsLancet_getDefaultUserAgent(Context context) {
        if (EnableWebUserAgentOpt.enable() && !WebSettingsUserAgentOptHelper.fetchDefaultUserAgentDirect()) {
            return WebSettingsUserAgentOptHelper.getDefaultUserAgent(context, false);
        }
        return WebSettings.getDefaultUserAgent(context);
    }

    public static boolean com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_canGoBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack(WebView webView) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            return com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack(webView);
        }
        boolean zCom_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack = com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack(webView);
        if (zCom_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack) {
            return SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().canGoBack(webView);
        }
        return zCom_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack;
    }

    public static boolean com_ss_android_ugc_aweme_simradar_lancet_LocationManagerLancet_isLocationEnabled(LocationManager locationManager) {
        Boolean bool = LocationManagerLancet.isLocationEnableStatic;
        if (bool != null && LocationManagerLancet.isLocationEnableValid) {
            return bool.booleanValue();
        }
        boolean zIsLocationEnabled = locationManager.isLocationEnabled();
        if (!PlayerSettingCenter.isEnableLocationManagerLancet()) {
            return zIsLocationEnabled;
        }
        LocationManagerLancet.isLocationEnableStatic = Boolean.valueOf(zIsLocationEnabled);
        return zIsLocationEnabled;
    }

    public static void com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_pause(MediaPlayer mediaPlayer) throws IllegalStateException {
        SimRadar.keyScan("MediaPlayer", "pause", Integer.toHexString(mediaPlayer.hashCode()));
        mediaPlayer.pause();
    }

    public static void com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(MediaPlayer mediaPlayer) throws IllegalStateException {
        SimRadar.keyScan("MediaPlayer", "start", Integer.toHexString(mediaPlayer.hashCode()));
        mediaPlayer.start();
    }

    public static void com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_stop(MediaPlayer mediaPlayer) throws IllegalStateException {
        SimRadar.keyScan("MediaPlayer", "stop", Integer.toHexString(mediaPlayer.hashCode()));
        mediaPlayer.stop();
    }

    public static boolean com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack(WebView webView) {
        if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
            return webView.canGoBack();
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            boolean zCanGoBack = SecLinkProcessorStub.INSTANCE.canGoBack(webView);
            System.nanoTime();
            if (webView.canGoBack() && zCanGoBack) {
                return true;
            }
            return false;
        }
        return webView.canGoBack();
    }

    public static void com_bytedance_ies_security_lancet_web_SecLinkLancet_goBack(WebView webView) {
        if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
            webView.goBack();
            return;
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            boolean zGoBack = SecLinkProcessorStub.INSTANCE.goBack(webView);
            System.nanoTime();
            if (zGoBack) {
                return;
            }
        }
        webView.goBack();
    }

    public static OkHttpClient com_bytedance_oscar_channel_OscarOkhttpLancet_build(OkHttpClient.Builder builder) {
        String packageName;
        AppUtils.LJII.getClass();
        Context context = C0WE2.LIZIZ;
        if (context != null) {
            packageName = context.getPackageName();
        } else {
            packageName = null;
        }
        if (StringsKt__StringsJVMKt.equals$default(packageName, "com.bytedance.oscar", false, 2, null)) {
            LLog.LIZIZ("OscarOkhttpLancet", "inject OscarNetInterceptor", new Object[0]);
            builder.addInterceptor(new Interceptor() { // from class: X.0j3G
                @Override // okhttp3.Interceptor
                public final Response intercept(Interceptor.Chain chain) {
                    DirectorModuleApi directorModuleApi;
                    Object objInvoke;
                    Response oriResponse;
                    List<OscarNetRequest> data;
                    Object objInvoke2;
                    Request request = chain.request();
                    String host = request.url().host();
                    Intrinsics.checkExpressionValueIsNotNull(host, "host");
                    if (!StringsKt__StringsJVMKt.startsWith$default(host, "https://caseai/", false, 2, null)) {
                        StringsKt__StringsJVMKt.startsWith$default(host, "https://caseai-boe/", false, 2, null);
                    }
                    if (C0WE2.LIZ) {
                        Function0<Object> function0 = C823930WDs.LIZ.get(DirectorModuleApi.class);
                        if (function0 != null) {
                            objInvoke2 = function0.invoke();
                        } else {
                            objInvoke2 = null;
                        }
                        if (!(objInvoke2 instanceof DirectorModuleApi)) {
                            objInvoke2 = null;
                        }
                        directorModuleApi = (DirectorModuleApi) objInvoke2;
                        if (directorModuleApi == null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("get ");
                            sb.append(DirectorModuleApi.class.getName());
                            sb.append(" before init, ");
                            sb.append("please check your init logic, and ensure deploy by reflect in SpearCollector");
                            throw new RuntimeException(StringBuilderCache.release(sb));
                        }
                    } else {
                        try {
                            Function0<Object> function02 = C823930WDs.LIZ.get(DirectorModuleApi.class);
                            if (function02 != null) {
                                objInvoke = function02.invoke();
                            } else {
                                objInvoke = null;
                            }
                            if (!(objInvoke instanceof DirectorModuleApi)) {
                                objInvoke = null;
                            }
                            directorModuleApi = (DirectorModuleApi) objInvoke;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.os.cha1.OscarNetInterceptor", "int", "java/lang/Throwable", ProfileManager.VERSION);
                            directorModuleApi = null;
                        }
                    }
                    if (directorModuleApi != null && directorModuleApi.isCapturing()) {
                        Response oriResponse2 = chain.proceed(request);
                        Intrinsics.checkExpressionValueIsNotNull(oriResponse2, "oriResponse");
                        LIZ(oriResponse2, request, true);
                        return oriResponse2;
                    }
                    CmdManager.LJJI.getClass();
                    if (CmdManager.LJIIZILJ) {
                        OscarFinalNetResponse oscarFinalNetResponse = CmdManager.LJIIJJI;
                        if (oscarFinalNetResponse != null && (data = oscarFinalNetResponse.getData()) != null) {
                            String strEncodedPath = request.url().encodedPath();
                            String strMethod = request.method();
                            LLog.LIZIZ("OscarNetInterceptor", "netMockData.size:" + data.size(), new Object[0]);
                            int size = data.size();
                            for (int i = 0; i < size; i++) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("origin path:");
                                sb2.append(strEncodedPath);
                                sb2.append(", mock path:");
                                sb2.append(data.get(i).getPath());
                                LLog.LIZIZ("OscarNetInterceptor", StringBuilderCache.release(sb2), new Object[0]);
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("origin method:");
                                sb3.append(strMethod);
                                sb3.append(", mock method:");
                                sb3.append(data.get(i).getMethod());
                                LLog.LIZIZ("OscarNetInterceptor", StringBuilderCache.release(sb3), new Object[0]);
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("relatedGesture:");
                                sb4.append(data.get(i).getRelatedGesture());
                                sb4.append(", lastGestureId:");
                                CmdManager.LJJI.getClass();
                                sb4.append(CmdManager.LJIJJ);
                                LLog.LIZIZ("OscarNetInterceptor", StringBuilderCache.release(sb4), new Object[0]);
                                if (strEncodedPath.equals(data.get(i).getPath()) && strMethod.equals(data.get(i).getMethod()) && data.get(i).isActive() && Intrinsics.areEqual(data.get(i).getRelatedGesture(), CmdManager.LJIJJ)) {
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("命中了response的请求:");
                                    sb5.append(strEncodedPath);
                                    LLog.LIZJ("OscarNetInterceptor", StringBuilderCache.release(sb5), new Object[0]);
                                    Headers.Builder builder2 = new Headers.Builder();
                                    for (Map.Entry<String, String> entry : data.get(i).getHeaders().entrySet()) {
                                        builder2.add(entry.getKey(), entry.getValue());
                                    }
                                    byte[] bArrDecode = Base64.decode(data.get(i).getHttpBodyBase64(), 0);
                                    String url = data.get(i).getUrl();
                                    RequestBody requestBodyCreate = RequestBody.create((MediaType) null, bArrDecode);
                                    if (!HttpMethod.permitsRequestBody(data.get(i).getMethod())) {
                                        requestBodyCreate = null;
                                    }
                                    Request.Builder builder3 = new Request.Builder();
                                    builder3.headers(builder2.build());
                                    builder3.url(url);
                                    builder3.method(data.get(i).getMethod(), requestBodyCreate);
                                    Request requestBuild = builder3.build();
                                    Headers.Builder builder4 = new Headers.Builder();
                                    for (Map.Entry<String, String> entry2 : data.get(i).getResponse().getResHeaders().entrySet()) {
                                        builder4.add(entry2.getKey(), entry2.getValue());
                                    }
                                    byte[] bArrDecode2 = Base64.decode(data.get(i).getResponse().getHttpBodyBase64(), 0);
                                    int resHttpStatusCode = data.get(i).getResponse().getResHttpStatusCode();
                                    Response.Builder builder5 = new Response.Builder();
                                    builder5.message("caseai mocked data");
                                    builder5.code(resHttpStatusCode);
                                    builder5.protocol(Protocol.HTTP_1_1);
                                    builder5.headers(builder4.build());
                                    builder5.request(requestBuild);
                                    builder5.body(ResponseBody.create((MediaType) null, bArrDecode2));
                                    Response mockedResponse = builder5.build();
                                    Intrinsics.checkExpressionValueIsNotNull(mockedResponse, "mockedResponse");
                                    LIZ(mockedResponse, request, false);
                                    return mockedResponse;
                                }
                            }
                            oriResponse = chain.proceed(request);
                            Intrinsics.checkExpressionValueIsNotNull(oriResponse, "oriResponse");
                            LIZ(oriResponse, request, false);
                        } else {
                            Response responseProceed = chain.proceed(request);
                            Intrinsics.checkExpressionValueIsNotNull(responseProceed, "chain.proceed(request)");
                            return responseProceed;
                        }
                    } else {
                        oriResponse = chain.proceed(request);
                    }
                    Intrinsics.checkExpressionValueIsNotNull(oriResponse, "if (CmdManager.isCaseAIR…roceed(request)\n        }");
                    return oriResponse;
                }

                /* JADX WARN: Removed duplicated region for block: B:14:0x00a6  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static void LIZ(okhttp3.Response r14, okhttp3.Request r15, boolean r16) {
                    /*
                        Method dump skipped, instructions count: 485
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1270270j3G.LIZ(okhttp3.Response, okhttp3.Request, boolean):void");
                }
            });
            return m157x12742f63(builder);
        }
        return m157x12742f63(builder);
    }

    public static Typeface com_bytedance_sysoptimizer_TypeFaceLancet_createFromFile(File file) {
        String path;
        if (TypeFaceOptimizer.getSwitch() && (path = file.getPath()) != null) {
            if (TypeFaceLancet.cache.contains(path)) {
                return (Typeface) TypeFaceLancet.cache.get(path);
            }
            Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
            if (typefaceCreateFromFile != null) {
                TypeFaceLancet.cache.put(path, typefaceCreateFromFile);
                return typefaceCreateFromFile;
            }
        }
        return Typeface.createFromFile(file);
    }

    public static int com_ss_android_ugc_aweme_lancet_ByteHookLancet_init(ByteHook.Config config) {
        PrintStream printStream = System.err;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ByteHookLancet init ");
        sb.append(Log.getStackTraceString(new Throwable()));
        printStream.println(StringBuilderCache.release(sb));
        if (config != null) {
            config.LIZLLL = true;
        }
        return ByteHook.init(config);
    }

    public static int com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(String str) {
        if (!ColorLancet.sParam.enable) {
            return Color.parseColor(str);
        }
        try {
            return Color.parseColor(str);
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("colorString=");
            sb.append(str);
            ColorLancet.onError(new Throwable(StringBuilderCache.release(sb), th));
            throw th;
        }
    }

    public static void com_ss_android_ugc_aweme_lancet_FileLancet_deleteOnExit(File file) {
        try {
            StorageIntercepterManager.StorageIntercepterConfig config = StorageIntercepterManager.getConfig();
            if (config != null) {
                if (StorageIntercepterManager.needReportOnDelete(file.getAbsolutePath(), config)) {
                    StorageIntercepterManager.tryUploadDelete(file, new RuntimeException(), "exception_delete_log", StorageIntercepterManager.reportPath(config));
                }
                if (StorageIntercepterManager.needDowngradeOnDelete(file.getAbsolutePath(), config)) {
                    StorageIntercepterManager.tryUploadDelete(file, new RuntimeException(), "exception_handle", StorageIntercepterManager.reportPath(config));
                    return;
                }
            }
        } catch (Throwable unused) {
        }
        file.deleteOnExit();
    }

    public static boolean com_ss_android_ugc_aweme_lancet_OutOfMemoryErrorHeapGCLancet_moveToNext(Cursor cursor) throws Exception {
        try {
            return cursor.moveToNext();
        } catch (Exception e) {
            int iLIZ = OutOfMemoryErrorHeapGCExperiment.LIZ();
            if (iLIZ > 0) {
                HeapGCOptimizer.VssConfig vssConfig = new HeapGCOptimizer.VssConfig();
                vssConfig.periodOfCheck = -1;
                vssConfig.periodOfShrink = -1.0f;
                vssConfig.shrinkStep = iLIZ;
                HeapGCOptimizer.optimizeRegionSpaceVSS(AppContextManager.INSTANCE.getApplicationContext(), vssConfig);
                return cursor.moveToNext();
            }
            throw e;
        }
    }

    public static ExecutorService com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(int i) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return new TransmitThreadPoolExecutor(i, i, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
        }
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.FIXED);
        builderNewBuilder.nThread(i);
        return ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static ExecutorService com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(ThreadFactory threadFactory) {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.FIXED);
        builderNewBuilder.nThread(1);
        builderNewBuilder.LJI = threadFactory;
        return ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static LightenImageRequestBuilder com_ss_android_ugc_aweme_lancet_im_LightenLancet_load(Uri uri) {
        AbTestMonitorImage.LIZ.getClass();
        if (AbTestMonitorImage.LIZ()) {
            LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(uri);
            lightenImageRequestBuilderLIZJ.callerId(LightenLancet.FROM_IM);
            return lightenImageRequestBuilderLIZJ;
        }
        return Lighten.LIZJ(uri);
    }

    public static File com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(Context context) {
        String absolutePath;
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            File cacheDir = context.getCacheDir();
            FileDirLancet.cacheDir = cacheDir;
            return cacheDir;
        }
        if (FileDirLancet.cacheDir != null && IPCOpt.optDir()) {
            if (IPCOpt.needCheck()) {
                File cacheDir2 = context.getCacheDir();
                if (cacheDir2 != null) {
                    absolutePath = cacheDir2.getAbsolutePath();
                } else {
                    absolutePath = null;
                }
                IPCOpt.compareOpt("sm_dir", absolutePath, FileDirLancet.cacheDir.getAbsolutePath());
            }
            return FileDirLancet.cacheDir;
        }
        File cacheDir3 = context.getCacheDir();
        FileDirLancet.cacheDir = cacheDir3;
        return cacheDir3;
    }

    public static File com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(Context context) {
        String absolutePath;
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            File externalCacheDir = context.getExternalCacheDir();
            FileDirLancet.externalCacheDir = externalCacheDir;
            return externalCacheDir;
        }
        if (FileDirLancet.externalCacheDir != null && IPCOpt.optDir()) {
            if (IPCOpt.needCheck()) {
                File externalCacheDir2 = context.getExternalCacheDir();
                if (externalCacheDir2 != null) {
                    absolutePath = externalCacheDir2.getAbsolutePath();
                } else {
                    absolutePath = null;
                }
                IPCOpt.compareOpt("sm_dir", absolutePath, FileDirLancet.externalCacheDir.getAbsolutePath());
            }
            return FileDirLancet.externalCacheDir;
        }
        File externalCacheDir3 = context.getExternalCacheDir();
        FileDirLancet.externalCacheDir = externalCacheDir3;
        return externalCacheDir3;
    }

    public static File com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(Context context) {
        String absolutePath;
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            File filesDir = context.getFilesDir();
            FileDirLancet.filesDir = filesDir;
            return filesDir;
        }
        if (FileDirLancet.filesDir != null && IPCOpt.optDir()) {
            if (IPCOpt.needCheck()) {
                File filesDir2 = context.getFilesDir();
                if (filesDir2 != null) {
                    absolutePath = filesDir2.getAbsolutePath();
                } else {
                    absolutePath = null;
                }
                IPCOpt.compareOpt("sm_dir", absolutePath, FileDirLancet.filesDir.getAbsolutePath());
            }
            return FileDirLancet.filesDir;
        }
        File filesDir3 = context.getFilesDir();
        FileDirLancet.filesDir = filesDir3;
        return filesDir3;
    }

    public static WifiInfo com_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo(WifiManager wifiManager) {
        if (ConnectionInfoFrequencySettings.enable()) {
            LocationSensitiveApiProxy locationSensitiveApiProxy = LocationSensitiveApiProxy.getInstance();
            synchronized (LocationSensitiveApiProxy.class) {
                if (locationSensitiveApiProxy.cacheValid()) {
                    return locationSensitiveApiProxy.cacheData();
                }
                WifiInfo wifiInfoCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo = com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo(wifiManager);
                locationSensitiveApiProxy.cacheData(wifiInfoCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo);
                return wifiInfoCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo;
            }
        }
        return com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo(wifiManager);
    }

    public static void com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow(Toast toast) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            toast.show();
            return;
        }
        ModalEventMonitor.record(1, toast.getClass().getName());
        if (C1261570ipE.LIZIZ()) {
            C1261570ipE.LJ(C1282220jMX.LJIJ, System.currentTimeMillis(), toast.getClass().getName(), null);
        }
        toast.show();
    }

    public static void com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast toast) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toast);
            return;
        }
        ModalEventMonitor.record(1, toast.getClass().getName());
        if (C1261570ipE.LIZIZ()) {
            C1261570ipE.LJ(C1282220jMX.LJIJ, System.currentTimeMillis(), toast.getClass().getName(), null);
        }
        com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toast);
    }

    public static void com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        DialogType dialogType;
        com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        if (dialog instanceof com.bytedance.ies.uikit.dialog.AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((dialog instanceof BottomSheetDialog) || (dialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (dialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(dialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(dialog);
    }

    public static void com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dialog);
        if (dialog instanceof com.bytedance.ies.uikit.dialog.AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((dialog instanceof BottomSheetDialog) || (dialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (dialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(dialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(dialog);
    }

    public static Typeface com_bytedance_sysoptimizer_TypeFaceLancet_createFromFile(String str) {
        if (TypeFaceOptimizer.getSwitch() && str != null) {
            if (TypeFaceLancet.cache.contains(str)) {
                return (Typeface) TypeFaceLancet.cache.get(str);
            }
            Typeface typefaceCreateFromFile = Typeface.createFromFile(str);
            if (typefaceCreateFromFile != null) {
                TypeFaceLancet.cache.put(str, typefaceCreateFromFile);
                return typefaceCreateFromFile;
            }
        }
        return Typeface.createFromFile(str);
    }

    public static ClipData com_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_getPrimaryClip(ClipboardManager clipboardManager) {
        C2397761Imx c2397761Imx = C2397761Imx.LIZIZ;
        if (c2397761Imx.canReadClipBoard() && (c2397761Imx.clipboardNoDisplay() || ShareSettingSp.getBoolean("key_clipboard", Boolean.valueOf(c2397761Imx.clipboardOpenDisplay())).booleanValue())) {
            ClipData clipDataM145x4a8b8fc9 = m145x4a8b8fc9(clipboardManager);
            int i = 0;
            if (clipDataM145x4a8b8fc9 != null && clipDataM145x4a8b8fc9.getItemAt(0) != null && clipDataM145x4a8b8fc9.getItemAt(0).getText() != null) {
                i = 1;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("if_has_content", i);
            CommandObserver commandObserver = CommandObserver.j;
            eventMapBuilderNewBuilder.appendParam("is_cold_launch", C0WH6.LIZIZ().c ? 1 : 0);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("read_clipboard", eventMapBuilderNewBuilder.builder(), "com.GlobalProxyLancet", "com.GlobalProxyLancet", "com_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_getPrimaryClip", "(Landroid/content/ClipboardManager;)Landroid/content/ClipData;", ProfileManager.VERSION);
            return clipDataM145x4a8b8fc9;
        }
        return ClipData.newPlainText("", "");
    }

    public static Bitmap com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(Picture picture) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(picture);
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return bitmapCreateBitmap;
        }
        C1275970jCS.LIZ(bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }

    public static boolean com_ss_android_ugc_aweme_lancet_FileLancet_delete(File file) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return file.delete();
        }
        StorageIntercepterManager.StorageIntercepterConfig config = StorageIntercepterManager.getConfig();
        if (config == null) {
            if (FileLancet.interceptorFileDelete(file)) {
                return false;
            }
            return file.delete();
        }
        if (StorageIntercepterManager.needReportOnDelete(file.getAbsolutePath(), config)) {
            StorageIntercepterManager.tryUploadDelete(file, new RuntimeException(), "exception_delete_log", StorageIntercepterManager.reportPath(config));
        }
        if (StorageIntercepterManager.needDowngradeOnDelete(file.getAbsolutePath(), config)) {
            StorageIntercepterManager.tryUploadDelete(file, new RuntimeException(), "exception_handle", StorageIntercepterManager.reportPath(config));
            return false;
        }
        if (FileLancet.interceptorFileDelete(file)) {
            return false;
        }
        return file.delete();
    }

    public static void com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onPause(C0HBO c0hbo) {
        if (ComplianceBusinessServiceImpl.LIZ().isForbiddenKeepAlive(0)) {
            ALog.i("KeepAliveLancet", "Hook RedBadgeControlClient.onPause");
            return;
        }
        if (c0hbo.a != null) {
            if (c0hbo.i) {
                c0hbo.b.postDelayed(c0hbo.j, 30000L);
                c0hbo.b.sendEmptyMessage(2);
            }
            if (C0HZA.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPause AppAlive = ");
                sb.append(c0hbo.i);
                C0HZA.LIZIZ("RedBadgeControlClient", StringBuilderCache.release(sb));
            }
        }
    }

    public static void com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onResume(C0HBO c0hbo) {
        if (ComplianceBusinessServiceImpl.LIZ().isForbiddenKeepAlive(0)) {
            ALog.i("KeepAliveLancet", "Hook RedBadgeControlClient.onResume");
            return;
        }
        if (c0hbo.a != null) {
            if (!c0hbo.i) {
                c0hbo.i = true;
                c0hbo.b.sendEmptyMessage(0);
            } else if (c0hbo.h) {
                c0hbo.h = false;
                c0hbo.b.sendEmptyMessage(3);
            }
            if (C0HZA.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onResume mAppAlive = ");
                sb.append(c0hbo.i);
                C0HZA.LIZIZ("RedBadgeControlClient", StringBuilderCache.release(sb));
            }
            QmiHandler.removeCallbacks2(c0hbo.b, c0hbo.j);
        }
    }

    public static void com_ss_android_ugc_aweme_lancet_LoadSoLancet_load_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_load(String str) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            com_ss_android_ugc_aweme_lancet_JatoBoostLancet_load(str);
            return;
        }
        if (!C1774090w9s.LJ(str) || C0I7T.LIZIZ(str)) {
            return;
        }
        IPluginInternalService iPluginInternalServiceLJIIL = MiraPluginInternalServiceImpl.LJIIL();
        if (iPluginInternalServiceLJIIL.LIZJ(str)) {
            try {
                if (iPluginInternalServiceLJIIL.loadSo(str)) {
                    return;
                } else {
                    throw new RuntimeException("the so in plugin load failed");
                }
            } catch (Throwable th) {
                ALog.e("LoadSoLancet", Log.getStackTraceString(th));
                throw new RuntimeException(th);
            }
        }
        com_ss_android_ugc_aweme_lancet_JatoBoostLancet_load(str);
    }

    public static String com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JSONObject jSONObject) {
        boolean z;
        StringBuilder sb;
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return jSONObject.toString();
        }
        if (ObjMemoryOptAB.LIZIZ() && OptJSONStringer.LIZLLL()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return jSONObject.toString();
        }
        if (jSONObject == null) {
            throw new NullPointerException("toString");
        }
        try {
            if (!ObjMemoryOptAB.LIZ()) {
                sb = C1277250jEW.LIZ();
            } else {
                sb = new StringBuilder(MemoryOptLancet.stringBuilderInitSize);
            }
            OptJSONStringer optJSONStringer = new OptJSONStringer(sb);
            OptJSONStringer.LIZ(optJSONStringer, jSONObject);
            String string = optJSONStringer.toString();
            if (!ObjMemoryOptAB.LIZ()) {
                C1277250jEW.LIZIZ(sb);
                return string;
            }
            return string;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static ScheduledExecutorService com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(int i) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return new TransmitScheduledThreadPoolExecutor(i);
        }
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.SCHEDULED);
        builderNewBuilder.nThread(i);
        return (ScheduledExecutorService) ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static void com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((dialog instanceof Dialog) && dialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(dialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (dialog instanceof Dialog) && dialog != null) {
                c2252541CzJ.LJIIIIZZ(dialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (dialog instanceof Dialog) && dialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(dialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (dialog instanceof Dialog) && dialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(dialog));
        }
    }

    public static void com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(Dialog dialog) {
        com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((dialog instanceof Dialog) && dialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(dialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (dialog instanceof Dialog) && dialog != null) {
                c2252541CzJ.LJIIIIZZ(dialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (dialog instanceof Dialog) && dialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(dialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (dialog instanceof Dialog) && dialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(dialog));
        }
    }

    public static LightenImageRequestBuilder com_ss_android_ugc_aweme_lancet_im_LightenLancet_load(BaseImageUrlModel baseImageUrlModel) {
        AbTestMonitorImage.LIZ.getClass();
        if (AbTestMonitorImage.LIZ()) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(baseImageUrlModel);
            lightenImageRequestBuilderLoad.callerId(LightenLancet.FROM_IM);
            return lightenImageRequestBuilderLoad;
        }
        return Lighten.load(baseImageUrlModel);
    }

    public static int com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(Activity activity) {
        if (Build.VERSION.SDK_INT == 26) {
            return activity.getRequestedOrientation();
        }
        if (IPCLiveOptAB.INSTANCE.optGetRequestedOrientation()) {
            if (!activity.getClass().getSimpleName().equals("LivePlayActivity") && !activity.getClass().getSimpleName().equals("LivePlayActivityV2")) {
                return activity.getRequestedOrientation();
            }
            if (OrientationLancet.mOrientation != -1 && activity.hashCode() == OrientationLancet.lastActivityCode) {
                if (IPCOpt.needCheck()) {
                    IPCOpt.compareOpt("orientation", String.valueOf(activity.getRequestedOrientation()), String.valueOf(OrientationLancet.mOrientation));
                }
                return OrientationLancet.mOrientation;
            }
            OrientationLancet.mOrientation = activity.getRequestedOrientation();
            OrientationLancet.lastActivityCode = activity.hashCode();
        }
        return activity.getRequestedOrientation();
    }

    public static Network com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetwork(ConnectivityManager connectivityManager) {
        try {
        } catch (Exception e) {
            CrashlyticsWrapper.logException(e);
        }
        if (IPCOpt.optNetwork() && IPCLiveOptAB.INSTANCE.optGetActiveNetwork()) {
            if (!C709802j7.LIZIZ() && !NetInfoOptAB.INSTANCE.supportSubProcess()) {
                return connectivityManager.getActiveNetwork();
            }
            if (!IPCOpt.isNetworkCacheAvailable()) {
                ConnecttivityManagerLancet.network = null;
                return connectivityManager.getActiveNetwork();
            }
            if (ConnecttivityManagerLancet.network == null) {
                Network activeNetwork = connectivityManager.getActiveNetwork();
                ConnecttivityManagerLancet.network = activeNetwork;
                return activeNetwork;
            }
            if (IPCOpt.needCheck()) {
                IPCOpt.compareOpt("cm_network", connectivityManager.getActiveNetwork().toString(), ConnecttivityManagerLancet.network.toString());
            }
            return ConnecttivityManagerLancet.network;
        }
        return connectivityManager.getActiveNetwork();
    }

    public static int com_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet_getNetworkType(TelephonyManager telephonyManager) {
        try {
            if (TelephonyManagerLancet.sLancetSwitcher.enabled && Build.VERSION.SDK_INT >= TelephonyManagerLancet.sLancetSwitcher.sdkVersion) {
                if (!TelephonyManagerLancet.sInitialized.getAndSet(true)) {
                    TelephonyManagerLancet.getLocalHelper().initialize();
                }
                int networkType = TelephonyManagerLancet.getLocalHelper().getNetworkType();
                if (networkType != -1) {
                    if (TelephonyManagerLancet.sLancetSwitcher.localCheckEnabled) {
                        TelephonyManagerLancet.getLocalHelper().checkType(networkType, m151xe8263817(telephonyManager));
                        return networkType;
                    }
                    return networkType;
                }
                int iM151xe8263817 = m151xe8263817(telephonyManager);
                TelephonyManagerLancet.getLocalHelper().setNetworkType(iM151xe8263817);
                return iM151xe8263817;
            }
            return m151xe8263817(telephonyManager);
        } catch (Exception unused) {
            return 0;
        }
    }

    public static InputStream com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getErrorStream(HttpURLConnection httpURLConnection) {
        if (!NetWorkMonitorGlobalConfig.isReady()) {
            return httpURLConnection.getErrorStream();
        }
        InterceptContext<HttpURLConnection, InputStream> interceptContext = new InterceptContext<>(httpURLConnection, null, null, null, null, InterceptActionEnum.CONTINUE);
        NetWorkMonitorManager netWorkMonitorManager = NetWorkMonitorManager.instance;
        InterceptContext<HttpURLConnection, InputStream> interceptContextLJIILIIL = netWorkMonitorManager.LJIILIIL(interceptContext);
        if (interceptContextLJIILIIL.getAction() == InterceptActionEnum.INTERCEPT && interceptContextLJIILIIL.getResponse() != null) {
            return interceptContextLJIILIIL.getResponse();
        }
        InterceptActionEnum action = interceptContextLJIILIIL.getAction();
        InterceptActionEnum interceptActionEnum = InterceptActionEnum.EXCEPTION;
        if (action == interceptActionEnum && interceptContextLJIILIIL.getException() != null) {
            throw interceptContextLJIILIIL.getException();
        }
        interceptContextLJIILIIL.LIZJ(httpURLConnection.getErrorStream());
        InterceptContext<HttpURLConnection, InputStream> interceptContextLJIILL = netWorkMonitorManager.LJIILL(interceptContextLJIILIIL);
        if (interceptContextLJIILL.getAction() == interceptActionEnum && interceptContextLJIILL.getException() != null) {
            throw interceptContextLJIILL.getException();
        }
        return interceptContextLJIILL.getResponse();
    }

    public static InputStream com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(HttpURLConnection httpURLConnection) {
        if (!NetWorkMonitorGlobalConfig.isReady()) {
            return httpURLConnection.getInputStream();
        }
        InterceptContext<HttpURLConnection, InputStream> interceptContext = new InterceptContext<>(httpURLConnection, null, null, null, null, InterceptActionEnum.CONTINUE);
        NetWorkMonitorManager netWorkMonitorManager = NetWorkMonitorManager.instance;
        InterceptContext<HttpURLConnection, InputStream> interceptContextLJFF = netWorkMonitorManager.LJFF(interceptContext);
        if (interceptContextLJFF.getAction() == InterceptActionEnum.INTERCEPT && interceptContextLJFF.getResponse() != null) {
            return interceptContextLJFF.getResponse();
        }
        InterceptActionEnum action = interceptContextLJFF.getAction();
        InterceptActionEnum interceptActionEnum = InterceptActionEnum.EXCEPTION;
        if (action == interceptActionEnum && interceptContextLJFF.getException() != null) {
            throw interceptContextLJFF.getException();
        }
        interceptContextLJFF.LIZJ(httpURLConnection.getInputStream());
        InterceptContext<HttpURLConnection, InputStream> interceptContextLJII = netWorkMonitorManager.LJII(interceptContextLJFF);
        if (interceptContextLJII.getAction() == interceptActionEnum && interceptContextLJII.getException() != null) {
            throw interceptContextLJII.getException();
        }
        return interceptContextLJII.getResponse();
    }

    public static int com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(HttpURLConnection httpURLConnection) {
        if (!NetWorkMonitorGlobalConfig.isReady()) {
            return httpURLConnection.getResponseCode();
        }
        InterceptContext<HttpURLConnection, Integer> interceptContext = new InterceptContext<>(httpURLConnection, null, null, null, null, InterceptActionEnum.CONTINUE);
        NetWorkMonitorManager netWorkMonitorManager = NetWorkMonitorManager.instance;
        InterceptContext<HttpURLConnection, Integer> interceptContextLIZIZ = netWorkMonitorManager.LIZIZ(interceptContext);
        if (interceptContextLIZIZ.getAction() == InterceptActionEnum.INTERCEPT && interceptContextLIZIZ.getResponse() != null) {
            return interceptContextLIZIZ.getResponse().intValue();
        }
        InterceptActionEnum action = interceptContextLIZIZ.getAction();
        InterceptActionEnum interceptActionEnum = InterceptActionEnum.EXCEPTION;
        if (action == interceptActionEnum && interceptContextLIZIZ.getException() != null) {
            throw interceptContextLIZIZ.getException();
        }
        interceptContextLIZIZ.LIZJ(Integer.valueOf(httpURLConnection.getResponseCode()));
        InterceptContext<HttpURLConnection, Integer> interceptContextLJIIIIZZ = netWorkMonitorManager.LJIIIIZZ(interceptContextLIZIZ);
        if (interceptContextLJIIIIZZ.getAction() == interceptActionEnum && interceptContextLJIIIIZZ.getException() != null) {
            throw interceptContextLJIIIIZZ.getException();
        }
        return interceptContextLJIIIIZZ.getResponse().intValue();
    }

    public static URLConnection com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(URL url) {
        if (!NetWorkMonitorGlobalConfig.isReady()) {
            return m162com_GlobalProxyLancet_79999737_java_net_URL_openConnection(url);
        }
        InterceptContext<URL, URLConnection> interceptContextLJIIIZ = NetWorkMonitorManager.instance.LJIIIZ(new InterceptContext<>(url, null, null, null, null, InterceptActionEnum.CONTINUE));
        if (interceptContextLJIIIZ.getAction() == InterceptActionEnum.INTERCEPT && interceptContextLJIIIZ.getResponse() != null) {
            return interceptContextLJIIIZ.getResponse();
        }
        if (interceptContextLJIIIZ.getAction() == InterceptActionEnum.EXCEPTION && interceptContextLJIIIZ.getException() != null) {
            throw interceptContextLJIIIZ.getException();
        }
        return m162com_GlobalProxyLancet_79999737_java_net_URL_openConnection(url);
    }

    public static Class com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(String str) {
        FastClassNotFoundHandler.Status statusLIZ = FastClassNotFoundHandler.LIZ(str);
        if (!C459230Hss.LIZ()) {
            try {
                Class<?> cls = Class.forName(str);
                if (statusLIZ == FastClassNotFoundHandler.Status.STATUS_NEED_CHECK) {
                    FastClassNotFoundHandler.LIZIZ(str);
                }
                return cls;
            } finally {
                if (statusLIZ == FastClassNotFoundHandler.Status.STATUS_NEED_CHECK) {
                    FastClassNotFoundHandler.LIZJ(str);
                }
            }
        }
        try {
            Class<?> cls2 = Class.forName(str);
            if (statusLIZ == FastClassNotFoundHandler.Status.STATUS_NEED_CHECK) {
                FastClassNotFoundHandler.LIZIZ(str);
            }
            return cls2;
        } catch (Throwable th) {
            if (!(th instanceof PluginClassNotFoundException)) {
                if (!(th instanceof ClassNotFoundException) && !(th instanceof NoClassDefFoundError)) {
                    throw th;
                }
                return MiraPluginFix.forName(str);
            }
            throw th;
        }
    }

    public static void com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_goBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_goBack(WebView webView) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            com_bytedance_ies_security_lancet_web_SecLinkLancet_goBack(webView);
            return;
        }
        boolean zGoBack = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().goBack(webView);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(webView.getClass().getCanonicalName());
        sb.append("@");
        sb.append(webView.hashCode());
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("MultiPlatformSecurityLancet.goBack: permit=");
        sb2.append(!zGoBack);
        StringBuilderCache.release(sb2);
        if (zGoBack) {
            return;
        }
        com_bytedance_ies_security_lancet_web_SecLinkLancet_goBack(webView);
    }

    public static Bitmap com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(Bitmap bitmap) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap);
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return bitmapCreateBitmap;
        }
        C1275970jCS.LIZ(bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(java.lang.String r6) {
        /*
            com.ss.android.ugc.aweme.lancet.ExcludeSoLoadLancet$ExcludeSoLoadParam r0 = com.ss.android.ugc.aweme.lancet.ExcludeSoLoadLancet.sParam
            java.util.List<java.lang.String> r5 = r0.names
            java.util.concurrent.atomic.AtomicBoolean r1 = com.ss.android.ugc.aweme.lancet.ExcludeSoLoadLancet.sInit
            r0 = 1
            boolean r0 = r1.getAndSet(r0)
            if (r0 != 0) goto La4
            boolean r0 = com.ss.android.ugc.aweme.lancet.ExcludeSoLoadLancet.ExcludeSoLoadExperiment.CC.isEnable()
            if (r0 == 0) goto La4
            java.util.Set r2 = com.ss.android.ugc.aweme.lancet.ExcludeSoLoadSP.load()
            java.io.PrintStream r1 = java.lang.System.err
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r4 = "ExcludeSoLoadLancet loadLibrary "
            r0.append(r4)
            r0.append(r6)
            java.lang.String r3 = ", "
            r0.append(r3)
            r0.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r1.println(r0)
            if (r2 == 0) goto La4
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto La4
            if (r5 == 0) goto La7
            r5.clear()
            r5.addAll(r2)
            java.io.PrintStream r2 = java.lang.System.err
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            r1.append(r6)
            r1.append(r3)
            r1.append(r5)
            r1.append(r3)
            java.lang.Throwable r0 = new java.lang.Throwable
            r0.<init>()
            java.lang.String r0 = android.util.Log.getStackTraceString(r0)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.println(r0)
        L6c:
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto La7
            boolean r0 = r5.contains(r6)
            if (r0 == 0) goto La0
            java.io.PrintStream r2 = java.lang.System.err
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "ExcludeSoLoadLancet not loadLibrary "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = ", \n"
            r1.append(r0)
            java.lang.Throwable r0 = new java.lang.Throwable
            r0.<init>()
            java.lang.String r0 = android.util.Log.getStackTraceString(r0)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.println(r0)
            java.lang.String r6 = ""
        La0:
            java.lang.System.loadLibrary(r6)
            return
        La4:
            if (r5 == 0) goto La7
            goto L6c
        La7:
            java.lang.System.loadLibrary(r6)
            goto La0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(java.lang.String):void");
    }

    public static void com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(String str) {
        if (C821930W6a.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lib");
            sb.append(str);
            sb.append(".so");
            String libName = StringBuilderCache.release(sb);
            Lazy lazy = PluginMonitorEntrance.LIZ;
            Intrinsics.checkNotNullParameter(libName, "libName");
            IPluginTriggerMonitor iPluginTriggerMonitor = (IPluginTriggerMonitor) PluginMonitorEntrance.LIZ.getValue();
            if (iPluginTriggerMonitor != null) {
                iPluginTriggerMonitor.LIZLLL(libName);
            }
        }
        C974000bLP.LIZIZ(str);
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            try {
                com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
                C974000bLP.LIZ(str, true);
                return;
            } finally {
                C974000bLP.LIZ(str, false);
            }
        }
        if (!C1774090w9s.LJFF(str)) {
            return;
        }
        if (C0I7T.LIZ(str) || C02NV.LIZ(str)) {
            return;
        }
        if ("metasec_ml".equals(str)) {
            TTnetSoPreloadTask.LIZJ();
            C974000bLP.LIZ(str, true);
            return;
        }
        if ("wcdb2".equals(str)) {
            Lazy lazy2 = ABEnablePreloadWCDBSo.LIZ;
            if (((Number) lazy2.getValue()).intValue() == 1 || ((Number) lazy2.getValue()).intValue() == 2) {
                C1754190vdm.LIZ.LIZ();
                C974000bLP.LIZ(str, true);
                return;
            }
        }
        Librarian.LIZLLL(str);
        C974000bLP.LIZ(str, true);
    }

    public static LightenImageRequestBuilder com_ss_android_ugc_aweme_lancet_im_LightenLancet_load(Object obj) {
        AbTestMonitorImage.LIZ.getClass();
        if (AbTestMonitorImage.LIZ()) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(obj);
            lightenImageRequestBuilderLoad.callerId(LightenLancet.FROM_IM);
            return lightenImageRequestBuilderLoad;
        }
        return Lighten.load(obj);
    }

    public static NetworkInfo com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(ConnectivityManager connectivityManager) {
        try {
            if (!IPCOpt.optNetwork()) {
                return connectivityManager.getActiveNetworkInfo();
            }
            if (!C709802j7.LIZIZ() && !NetInfoOptAB.INSTANCE.supportSubProcess()) {
                return connectivityManager.getActiveNetworkInfo();
            }
            if (!IPCOpt.isNetworkCacheAvailable()) {
                ConnecttivityManagerLancet.networkInfo = null;
                return connectivityManager.getActiveNetworkInfo();
            }
            NetworkInfo networkInfo = ConnecttivityManagerLancet.networkInfo;
            if (networkInfo != null && networkInfo.isConnected()) {
                NetInfoOptPlusAB netInfoOptPlusAB = NetInfoOptPlusAB.INSTANCE;
                if (!netInfoOptPlusAB.enhanceNoNetJudge() || ConnecttivityManagerLancet.networkInfo.isAvailable()) {
                    if (IPCOpt.needCheck()) {
                        IPCOpt.compareOpt("cm_net_info", connectivityManager.getActiveNetworkInfo().toString(), ConnecttivityManagerLancet.networkInfo.toString());
                    }
                    if (netInfoOptPlusAB.enableLog()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("hit cache: isAvailable  ");
                        sb.append(ConnecttivityManagerLancet.networkInfo.isAvailable());
                        sb.append(" , isConnected ");
                        sb.append(ConnecttivityManagerLancet.networkInfo.isConnected());
                        ALog.i("ConnectivityLancet", StringBuilderCache.release(sb));
                    }
                    return ConnecttivityManagerLancet.networkInfo;
                }
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            ConnecttivityManagerLancet.networkInfo = activeNetworkInfo;
            return activeNetworkInfo;
        } catch (Exception e) {
            CrashlyticsWrapper.logException(e);
            return ConnecttivityManagerLancet.get();
        }
    }

    public static void com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(Context context, BroadcastReceiver broadcastReceiver) {
        ReceiverRegisterLancet.loge(broadcastReceiver, false);
        context.unregisterReceiver(broadcastReceiver);
    }

    public static void com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(PopupWindow popupWindow, View view) {
        popupWindow.showAsDropDown(view);
        C1254800ieJ.LIZ(popupWindow);
    }

    public static Bitmap com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(String str, BitmapFactory.Options options) {
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str, options);
        C1275970jCS.LIZ(bitmapDecodeFile);
        return bitmapDecodeFile;
    }

    public static void com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(WebView webView, String str) {
        H5UrlCheckLancet.safeCheckUrl(str);
        com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str);
    }

    public static void com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(WebView webView, String str) {
        H5UrlCheckLancet.safeCheckUrl(str);
        com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str);
    }

    public static void com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(Context context, BroadcastReceiver broadcastReceiver) {
        C459540HtN.LIZIZ(context, broadcastReceiver);
        com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context, broadcastReceiver);
    }

    public static void com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(ViewGroup viewGroup, View view) {
        RemoveViewLancet.addHookInfoIfEnabled(viewGroup, view);
        viewGroup.removeView(view);
    }

    public static void com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(ViewGroup viewGroup, int i) {
        RemoveViewLancet.addHookInfoIfEnabled(viewGroup);
        viewGroup.removeViewAt(i);
    }

    public static void com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewInLayout(ViewGroup viewGroup, View view) {
        RemoveViewLancet.addHookInfoIfEnabled(viewGroup, view);
        viewGroup.removeViewInLayout(view);
    }

    public static void com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(View view, Rect rect) {
        ViewLancet.check();
        view.getHitRect(rect);
    }

    public static void com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInSurface(View view, int[] iArr) {
        ViewLancet.check();
        view.getLocationInSurface(iArr);
    }

    public static void com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(View view, int[] iArr) {
        ViewLancet.check();
        view.getLocationInWindow(iArr);
    }

    public static void com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(View view, int[] iArr) {
        ViewLancet.check();
        view.getLocationOnScreen(iArr);
    }

    public static void com_ss_android_ugc_aweme_lancet_ViewLancet_transformMatrixToGlobal(View view, Matrix matrix) {
        ViewLancet.check();
        view.transformMatrixToGlobal(matrix);
    }

    public static void com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(Activity activity, int i) {
        activity.setContentView(i);
        C1254810ieK.LIZ(activity, activity.getWindow().getDecorView());
    }

    public static void com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(Dialog dialog, DialogInterface.OnDismissListener onDismissListener) {
        if (onDismissListener != null && C1254720ieB.LIZIZ) {
            onDismissListener = new DialogInterfaceOnDismissListenerC826280WMt(onDismissListener);
        }
        dialog.setOnDismissListener(onDismissListener);
    }

    public static void com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(Dialog dialog, DialogInterface.OnDismissListener onDismissListener) {
        if (onDismissListener != null && C1254720ieB.LIZIZ) {
            onDismissListener = new DialogInterfaceOnDismissListenerC826280WMt(onDismissListener);
        }
        com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(dialog, onDismissListener);
    }

    public static void com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(View view, View.OnClickListener onClickListener) {
        if (onClickListener != null && C1254720ieB.LIZIZ) {
            onClickListener = new ViewOnClickListenerC303160Bnj(onClickListener);
        }
        view.setOnClickListener(onClickListener);
    }

    public static void com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnItemClickListener(AdapterView adapterView, AdapterView.OnItemClickListener onItemClickListener) {
        if (onItemClickListener != null && C1254720ieB.LIZIZ) {
            onItemClickListener = new C825380WJh(onItemClickListener);
        }
        adapterView.setOnItemClickListener(onItemClickListener);
    }

    public static void com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(View view, View.OnTouchListener onTouchListener) {
        if (onTouchListener != null && C1254720ieB.LIZIZ) {
            onTouchListener = new ViewOnTouchListenerC825390WJi(onTouchListener);
        }
        view.setOnTouchListener(onTouchListener);
    }

    public static void com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(CompoundButton compoundButton, CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        compoundButton.setOnCheckedChangeListener(new C822100W6r(onCheckedChangeListener));
    }

    public static void com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(View view, View.OnClickListener onClickListener) {
        com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ViewOnClickListenerC823720WCx(onClickListener));
    }

    public static void com_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_promoteNameToValue(JsonReaderInternalAccess jsonReaderInternalAccess, JsonReader jsonReader) {
        if (jsonReader instanceof ProxyJsonReader) {
            ProxyJsonReader.promoteNameToValue((ProxyJsonReader) jsonReader);
        } else {
            jsonReaderInternalAccess.promoteNameToValue(jsonReader);
        }
    }

    public static void com_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_setLenient(JsonReader jsonReader, boolean z) {
        if (jsonReader instanceof ProxyJsonReader) {
            ProxyJsonReader.setLenient((ProxyJsonReader) jsonReader, z);
        } else {
            jsonReader.setLenient(z);
        }
    }

    public static Context com_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext(Context context, Configuration configuration) {
        Context contextCreateConfigurationContext = context.createConfigurationContext(configuration);
        C1275970jCS.LIZIZ(contextCreateConfigurationContext, contextCreateConfigurationContext.getResources());
        return contextCreateConfigurationContext;
    }

    public static boolean com_ss_android_ugc_aweme_lancet_FileLancet_getLatLong(ExifInterface exifInterface, float[] fArr) {
        try {
            if (FileLancet.interceptorExifInterfaceLocation(false)) {
                return false;
            }
        } catch (Throwable unused) {
        }
        return com_GlobalProxyLancet_1672651443_android_media_ExifInterface_getLatLong(exifInterface, fArr);
    }

    public static Keva com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(String str, int i) {
        if (KevaBinderLancet.shouldHook(str, i)) {
            return KevaMultiProcessFast.getRepo(str);
        }
        return Keva.getRepo(str, i);
    }

    public static Keva com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync(String str, int i) {
        if (KevaBinderLancet.shouldHook(str, i)) {
            return KevaMultiProcessFast.getRepoSync(str);
        }
        return Keva.getRepoSync(str, i);
    }

    public static void com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnDrawListener onDrawListener) {
        viewTreeObserver.addOnDrawListener(onDrawListener);
        C1276170jCm.LIZJ().LIZ(viewTreeObserver, onDrawListener, ViewTreeObserver.OnDrawListener.class);
    }

    public static void com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        viewTreeObserver.addOnGlobalLayoutListener(onGlobalLayoutListener);
        C1276170jCm.LIZJ().LIZ(viewTreeObserver, onGlobalLayoutListener, ViewTreeObserver.OnGlobalLayoutListener.class);
    }

    public static void com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
        viewTreeObserver.addOnPreDrawListener(onPreDrawListener);
        C1276170jCm.LIZJ().LIZ(viewTreeObserver, onPreDrawListener, ViewTreeObserver.OnPreDrawListener.class);
    }

    public static void com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnScrollChangedListener onScrollChangedListener) {
        viewTreeObserver.addOnScrollChangedListener(onScrollChangedListener);
        C1276170jCm.LIZJ().LIZ(viewTreeObserver, onScrollChangedListener, ViewTreeObserver.OnScrollChangedListener.class);
    }

    public static void com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeGlobalOnLayoutListener(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        viewTreeObserver.removeGlobalOnLayoutListener(onGlobalLayoutListener);
        C1276170jCm.LIZJ().LIZIZ(viewTreeObserver, onGlobalLayoutListener, ViewTreeObserver.OnGlobalLayoutListener.class);
    }

    public static void com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnDrawListener onDrawListener) {
        viewTreeObserver.removeOnDrawListener(onDrawListener);
        C1276170jCm.LIZJ().LIZIZ(viewTreeObserver, onDrawListener, ViewTreeObserver.OnDrawListener.class);
    }

    public static void com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
        C1276170jCm.LIZJ().LIZIZ(viewTreeObserver, onGlobalLayoutListener, ViewTreeObserver.OnGlobalLayoutListener.class);
    }

    public static void com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
        viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
        C1276170jCm.LIZJ().LIZIZ(viewTreeObserver, onPreDrawListener, ViewTreeObserver.OnPreDrawListener.class);
    }

    public static void com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnScrollChangedListener(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnScrollChangedListener onScrollChangedListener) {
        viewTreeObserver.removeOnScrollChangedListener(onScrollChangedListener);
        C1276170jCm.LIZJ().LIZIZ(viewTreeObserver, onScrollChangedListener, ViewTreeObserver.OnScrollChangedListener.class);
    }

    public static void com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(CompoundButton compoundButton, CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        if (C1261570ipE.LIZIZ()) {
            onCheckedChangeListener = new C0XFG(onCheckedChangeListener);
        }
        compoundButton.setOnCheckedChangeListener(onCheckedChangeListener);
    }

    public static void com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(CompoundButton compoundButton, CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        if (C1261570ipE.LIZIZ()) {
            onCheckedChangeListener = new C0XFG(onCheckedChangeListener);
        }
        com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(compoundButton, onCheckedChangeListener);
    }

    public static NetworkInfo com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo(ConnectivityManager connectivityManager, Network network) {
        try {
            return connectivityManager.getNetworkInfo(network);
        } catch (Exception e) {
            CrashlyticsWrapper.logException(e);
            return ConnecttivityManagerLancet.get();
        }
    }

    public static void com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (!(onCancelListener instanceof C0WFV)) {
                onCancelListener = new C0WFV(onCancelListener);
            }
            dialog.setOnCancelListener(onCancelListener);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(Dialog dialog, DialogInterface.OnDismissListener onDismissListener) {
        try {
            if (!(onDismissListener instanceof C0WFW)) {
                onDismissListener = new C0WFW(onDismissListener);
            }
            dialog.setOnDismissListener(onDismissListener);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Bundle com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(Intent intent, String str) {
        Bundle bundleExtra = intent.getBundleExtra(str);
        Context context = BadParcelableCrashOptimizer.getContext();
        if (bundleExtra != null && context != null) {
            bundleExtra.setClassLoader(context.getClassLoader());
        }
        return bundleExtra;
    }

    public static void com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(Activity activity, View view) {
        activity.setContentView(view);
        C1254810ieK.LIZ(activity, activity.getWindow().getDecorView());
    }

    public static void com_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_setPrimaryClip(ClipboardManager clipboardManager, ClipData clipData) {
        try {
            CrashlyticsWrapper.log("ClipboardManager", "hook setPrimaryClip");
            m164x48c02943(clipboardManager, clipData);
        } catch (Exception e) {
            CrashlyticsWrapper.log("ClipboardManager", "setPrimaryClip Exception");
            e.printStackTrace();
        }
    }

    public static void com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(View view, View.OnClickListener onClickListener) {
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && LocalTest.get().isAdSnapShotInited()) {
            onClickListener = new AdViewOnClickDelegate(onClickListener);
        }
        com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, onClickListener);
    }

    public static void com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(Context context, Intent intent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        } else {
            ContextLancet.checkRouteCid(intent);
            com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    public static void com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(Context context, Intent intent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        } else {
            ContextLancet.checkRouteCid(intent);
            com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    public static String com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(MediaMetadataRetriever mediaMetadataRetriever, int i) {
        if (i == 23) {
            try {
                if (FileLancet.interceptorExifInterfaceLocation(true)) {
                    return null;
                }
            } catch (Throwable unused) {
            }
        }
        return m152x7c0e8d09(mediaMetadataRetriever, i);
    }

    public static Location com_ss_android_ugc_aweme_lancet_LocationLancet_getLastKnownLocation(LocationManager locationManager, String str) {
        if (LocationLancet.shouldRequestLocation("Location android.location.LocationManager.getLastKnownLocation(String)")) {
            return m140x610ebe7(locationManager, str);
        }
        return new Location(str);
    }

    public static int com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(AudioManager audioManager, AudioFocusRequest audioFocusRequest) {
        C441980HEr c441980HEr = C0HAE.LJ;
        if (c441980HEr != null) {
            c441980HEr.b = 0;
        }
        return audioManager.requestAudioFocus(audioFocusRequest);
    }

    public static void com_ss_android_ugc_aweme_lancet_ProcessLancet_runtimeExit(Runtime runtime, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Runtime runtimeExit killed, status is ");
        sb.append(i);
        CrashlyticsWrapper.logException(new ProcessLancet.KillProcessException(StringBuilderCache.release(sb)));
        runtime.exit(i);
    }

    public static ServiceLoader com_ss_android_ugc_aweme_lancet_ServiceLoaderLancet_load(Class cls, ClassLoader classLoader) {
        if ((C461700Hwr.LIZIZ & 4) > 0) {
            C461700Hwr.LIZLLL();
        }
        return ServiceLoader.load(cls, classLoader);
    }

    public static void com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(ThreadPoolExecutor threadPoolExecutor, boolean z) {
        try {
            if (Build.VERSION.SDK_INT <= 23) {
                try {
                    threadPoolExecutor.allowCoreThreadTimeOut(z);
                    return;
                } catch (Exception e) {
                    if (e instanceof ClassCastException) {
                        return;
                    } else {
                        throw e;
                    }
                }
            }
            threadPoolExecutor.allowCoreThreadTimeOut(z);
        } catch (Exception e2) {
            if (e2 instanceof IllegalArgumentException) {
                Ensure.ensureNotReachHere(e2);
                return;
            }
            throw e2;
        }
    }

    public static Sensor com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor(SensorManager sensorManager, int i) {
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            Ensure.ensureNotReachHere("Helios_Skip_Err_getDefaultSensor");
            return null;
        }
        return m163x531e601a(sensorManager, i);
    }

    public static List com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getInstalledApplications(PackageManager packageManager, int i) {
        if (ComplianceServiceProvider.businessService().appListPermissionManager().LIZJ() != 0) {
            return null;
        }
        return m144xcc304c46(packageManager, i);
    }

    public static List com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getInstalledPackages(PackageManager packageManager, int i) {
        if (ComplianceServiceProvider.businessService().appListPermissionManager().LIZJ() != 0) {
            return null;
        }
        return com_GlobalProxyLancet_240646380_android_content_pm_PackageManager_getInstalledPackages(packageManager, i);
    }

    public static String[] com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getPackagesForUid(PackageManager packageManager, int i) {
        if (ComplianceServiceProvider.businessService().appListPermissionManager().LIZJ() != 0) {
            return null;
        }
        return com_GlobalProxyLancet_1727587825_android_content_pm_PackageManager_getPackagesForUid(packageManager, i);
    }

    public static List com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getSensorList(SensorManager sensorManager, int i) {
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            Ensure.ensureNotReachHere("Helios_Skip_Err_getSensorList");
            return new ArrayList();
        }
        return com_GlobalProxyLancet_2056738312_android_hardware_SensorManager_getSensorList(sensorManager, i);
    }

    public static View com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(ViewGroup viewGroup, int i) {
        View childAt = viewGroup.getChildAt(i);
        if (childAt instanceof C818160VwR) {
            View viewLIZIZ = ((C818160VwR) childAt).LIZIZ(true);
            GoneViewODFirstFeedExperiment.LIZ(viewLIZIZ.getId(), 2);
            return viewLIZIZ;
        }
        return childAt;
    }

    public static void com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(View view, ViewGroup.LayoutParams layoutParams) {
        if (Looper.getMainLooper() != Looper.myLooper() && (view instanceof ViewGroup)) {
            synchronized (C818160VwR.g) {
                view.setLayoutParams(layoutParams);
            }
            return;
        }
        view.setLayoutParams(layoutParams);
    }

    public static void com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(Window window, int i) {
        if (!SystemFlagMerger.LIZ(i, window)) {
            window.addFlags(i);
            if (WindowFlagLancet.isMonitor) {
                WindowFlagLancet.monitor(i, i, window);
            }
        }
    }

    public static void com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(Window window, int i) {
        if (!SystemFlagMerger.LIZIZ(i, window)) {
            window.clearFlags(i);
            if (WindowFlagLancet.isMonitor) {
                WindowFlagLancet.monitor(i, i, window);
            }
        }
    }

    public static void com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(Window window, int i) {
        boolean zQl;
        window.setNavigationBarColor(i);
        if (WindowFlagLancet.navigationBarColorMonitorLevel == 0) {
            return;
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            zQl = bottomTabAbility.Ql();
        } else {
            zQl = false;
        }
        if (WindowFlagLancet.navigationBarColorMonitorLevel == 1 && zQl) {
            return;
        }
        WindowFlagLancet.monitorNavigationBarColor(i, zQl);
    }

    public static void com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(View view, int i) {
        if (!SystemFlagMerger.LJ(i, UserPublishActiveness.INVALID_VALUE, "systemUiVisibility", view)) {
            view.setSystemUiVisibility(i);
            if (WindowFlagLancet.isMonitor) {
                WindowFlagLancet.monitor(i, view);
            }
            if (WindowFlagLancet.isLightStatusBarMonitorOpen) {
                WindowFlagLancet.lightStatusBarMonitor(i, view);
            }
        }
    }

    public static void com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_putAll(ArrayMap arrayMap, ArrayMap arrayMap2) {
        if (ActivitiesArrayMap.getInstance().isTargetArrayMap(arrayMap)) {
            synchronized (ActivitiesArrayMap.getInstance().getResourcesManager()) {
                arrayMap.putAll(arrayMap2);
            }
            return;
        }
        arrayMap.putAll(arrayMap2);
    }

    public static void com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(View view, Rect rect) {
        Rect rect2;
        if (WindowChangeMonitor.cacheAvailable() && (rect2 = IpcLancet.displayFrameRect) != null && !rect2.isEmpty()) {
            rect.set(IpcLancet.displayFrameRect);
        } else {
            view.getWindowVisibleDisplayFrame(rect);
            IpcLancet.displayFrameRect = rect;
        }
    }

    public static void com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(View view, View.OnClickListener onClickListener) {
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            onClickListener = new C0E4J(view, onClickListener);
        }
        com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, onClickListener);
    }

    public static void com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(View view, View.OnClickListener onClickListener) {
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            onClickListener = new C0E4J(view, onClickListener);
        }
        com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, onClickListener);
    }

    public static void com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(View view, View.OnLongClickListener onLongClickListener) {
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            onLongClickListener = new C0E4I(view, onLongClickListener);
        }
        view.setOnLongClickListener(onLongClickListener);
    }

    public static NetworkInfo com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo(ConnectivityManager connectivityManager, int i) {
        try {
            return connectivityManager.getNetworkInfo(i);
        } catch (Exception e) {
            CrashlyticsWrapper.logException(e);
            return ConnecttivityManagerLancet.get();
        }
    }

    public static void com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged(Activity activity, Configuration configuration) {
        activity.onConfigurationChanged(configuration);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return;
        }
        try {
            PadCommonServiceImpl.LIZJ().setOrientationForBehind(activity, configuration);
        } catch (ClassCastException unused) {
            ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
        }
    }

    public static int com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(AudioManager audioManager, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener) {
        C01VX.LIZ().getSimAudioFocusManager().LIZJ(onAudioFocusChangeListener, null);
        return audioManager.abandonAudioFocus(onAudioFocusChangeListener);
    }

    public static int com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocusRequest(AudioManager audioManager, AudioFocusRequest audioFocusRequest) {
        C01VX.LIZ().getSimAudioFocusManager().LIZJ(null, audioFocusRequest);
        return audioManager.abandonAudioFocusRequest(audioFocusRequest);
    }

    public static int com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(AudioManager audioManager, AudioFocusRequest audioFocusRequest) {
        C01VX.LIZ().getSimAudioFocusManager().LIZ(null, audioFocusRequest);
        return com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(audioManager, audioFocusRequest);
    }

    public static void com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(Context context, Intent intent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        } else {
            if (C1278760jGx.LIZ(intent)) {
                return;
            }
            com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    public static void com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(Context context, Intent intent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        } else {
            StartLaunchActivityLancet.fixLauncherIntent(intent);
            com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    public static void com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(Context context, Intent intent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        } else {
            StartLaunchActivityLancet.fixLauncherIntent(intent);
            com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    public static void com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(Context context, Intent intent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            context.startActivity(intent);
        } else {
            com.bytedance.ies.security.lancet.ContextLancet.startActivityDelegate(intent, context, "startActivitySelf1");
            context.startActivity(intent);
        }
    }

    public static void com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setUserAgentString(WebSettings webSettings, String str) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            webSettings.setUserAgentString(str);
            return;
        }
        if (WebViewCSRFSettings.INSTANCE.get() && (!str.contains("BytedanceWebview/d8a21c6") || !str.endsWith("BytedanceWebview/d8a21c6"))) {
            String strReplace = str.replace("BytedanceWebview/d8a21c6", "");
            new StringBuilder();
            str = O.C(strReplace, " BytedanceWebview/d8a21c6");
        }
        webSettings.setUserAgentString(str);
    }

    public static void com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.SecWebViewLancet)) {
            com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str);
    }

    public static Object com_bytedance_kmp_performance_LancetTrace_beginSection(C0FQV c0fqv, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (!C0FA7.LIZ().LIZ) {
            c0fqv.getClass();
            Trace.beginSection(name);
            return null;
        }
        C822030W6k.LIZ.addLast(new C824500WFx(name, System.nanoTime(), -1L));
        c0fqv.getClass();
        Trace.beginSection(name);
        return null;
    }

    public static void com_bytedance_kmp_performance_LancetTrace_endSection(C0FQV c0fqv, Object obj) {
        if (!C0FA7.LIZ().LIZ) {
            c0fqv.getClass();
            Trace.endSection();
            return;
        }
        ArrayDeque<C824500WFx> arrayDeque = C822030W6k.LIZ;
        if (!arrayDeque.isEmpty()) {
            C824500WFx c824500WFxRemoveLast = arrayDeque.removeLast();
            c824500WFxRemoveLast.LIZJ = System.nanoTime() - c824500WFxRemoveLast.LIZIZ;
            C822040W6l.b.LIZ(c824500WFxRemoveLast);
        }
        c0fqv.getClass();
        Trace.endSection();
    }

    public static void com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(Context context, Intent intent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        } else {
            com.ss.android.ugc.aweme.app.tea.deeplink_track.ContextLancet.startActivityDelegate(intent, context, "startActivitySelf1");
            com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    public static void com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(Context context, Intent intent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        } else {
            com.ss.android.ugc.aweme.app.tea.deeplink_track.ContextLancet.startActivityDelegate(intent, context, "startActivity1");
            com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    public static View com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(Activity activity, int i) {
        View viewHandleOdViewById;
        if (Looper.getMainLooper() != Looper.myLooper()) {
            synchronized (C818160VwR.g) {
                viewHandleOdViewById = OdViewStubUtil.handleOdViewById(activity.findViewById(i), activity.getWindow().getDecorView(), i);
            }
            return viewHandleOdViewById;
        }
        return OdViewStubUtil.handleOdViewById(activity.findViewById(i), activity.getWindow().getDecorView(), i);
    }

    public static int com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(Resources resources, int i) throws Resources.NotFoundException {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return resources.getColor(i);
        }
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return resources.getColor(i);
        }
        int color = resources.getColor(i);
        if (ActivityLancet.forceUpdateConfiguration(resources, i, color)) {
            return resources.getColor(i);
        }
        return color;
    }

    public static int com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor1(Context context, int i) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return context.getColor(i);
        }
        int color = context.getColor(i);
        if (ActivityLancet.forceUpdateConfiguration(context.getResources(), i, color)) {
            return context.getColor(i);
        }
        return color;
    }

    public static int com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(Context context, int i) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return ContextCompat.getColor(context, i);
        }
        int color = ContextCompat.getColor(context, i);
        System.currentTimeMillis();
        if (ActivityLancet.forceUpdateConfiguration(context.getResources(), i, color)) {
            color = ContextCompat.getColor(context, i);
        }
        System.currentTimeMillis();
        return color;
    }

    public static Process com_ss_android_ugc_aweme_lancet_ExecLancet_exec(Runtime runtime, String str) {
        if (((Boolean) ExecOptExperiment.LIZ.getValue()).booleanValue()) {
            byte[] bArr = C821950W6c.LIZ;
            if (str != null && str.startsWith("getprop ro.")) {
                return C821950W6c.LIZ(runtime, str);
            }
        }
        return m142com_GlobalProxyLancet_1318193387_java_lang_Runtime_exec(runtime, str);
    }

    public static Pattern com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(String str, int i) {
        try {
            return Pattern.compile(str, i);
        } catch (Throwable th) {
            PatternProtectLancet.removeLancet(th);
            Ensure.ensureNotReachHereWithLogType("TYPE_CRASH_PROTECT", th, "PATTERN_PROTECT_THROWABLE");
            return Pattern.compile("90c1f79e-55f2-4922-bf16-7cc8291bba23_ce017984-8162-4459-bb96-4f53a723779f", i);
        }
    }

    public static ComponentName com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(Context context, Intent intent) {
        if (C0H7Z.LIZLLL()) {
            return null;
        }
        if (context != null) {
            if (StartServiceLancet.getPushProcessLaunch().isIntercept(context, intent)) {
                return null;
            }
            return context.startService(intent);
        }
        throw new NullPointerException("startService");
    }

    public static String com_ss_android_ugc_aweme_lancet_TeenPrivacyLancet_getImei(TelephonyManager telephonyManager, int i) {
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return null;
        }
        return com_GlobalProxyLancet_1322749474_android_telephony_TelephonyManager_getImei(telephonyManager, i);
    }

    public static ScheduledExecutorService com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(int i, ThreadFactory threadFactory) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return new TransmitScheduledThreadPoolExecutor(i, threadFactory);
        }
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.SCHEDULED);
        builderNewBuilder.nThread(i);
        builderNewBuilder.LJI = threadFactory;
        return (ScheduledExecutorService) ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static String com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getImei_com_ss_android_ugc_aweme_lancet_TeenPrivacyLancet_getImei(TelephonyManager telephonyManager, int i) {
        if (DeviceIdCache.getImeiForSlot(i) == null) {
            DeviceIdCache.setImei(i, com_ss_android_ugc_aweme_lancet_TeenPrivacyLancet_getImei(telephonyManager, i));
            ComplianceServiceProvider.businessService().increaseCallImeiCount();
        }
        return DeviceIdCache.getImeiForSlot(i);
    }

    public static String com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString(ContentResolver contentResolver, String str) {
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() && str.equals("android_id")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("android.provider.Settings$Secure#getString@");
            sb.append(str);
            UserPrivacyLancet.getPrivacyApiInfo(StringBuilderCache.release(sb));
            return "";
        }
        return com_GlobalProxyLancet_121457016_android_provider_Settings$Secure_getString(contentResolver, str);
    }

    public static void com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(View view, View.OnClickListener onClickListener) {
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && (iUITrackerServiceLIZ.enableClickHook() || ViewClickLancet.isUserMonkeyFunc(iUITrackerServiceLIZ))) {
            onClickListener = new OnClickListenerDelegate(view, onClickListener);
        }
        com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, onClickListener);
    }

    public static void com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(View view, View.OnClickListener onClickListener) {
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && (iUITrackerServiceLIZ.enableClickHook() || ViewClickLancet.isUserMonkeyFunc(iUITrackerServiceLIZ))) {
            onClickListener = new OnClickListenerDelegate(view, onClickListener);
        }
        com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, onClickListener);
    }

    public static View com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(View view, int i) {
        View viewHandleOdViewById;
        if (Looper.getMainLooper() != Looper.myLooper()) {
            synchronized (C818160VwR.g) {
                viewHandleOdViewById = OdViewStubUtil.handleOdViewById(view.findViewById(i), view, i);
            }
            return viewHandleOdViewById;
        }
        return OdViewStubUtil.handleOdViewById(view.findViewById(i), view, i);
    }

    public static View com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(Window window, int i) {
        View viewHandleOdViewById;
        if (Looper.getMainLooper() != Looper.myLooper()) {
            synchronized (C818160VwR.g) {
                viewHandleOdViewById = OdViewStubUtil.handleOdViewById(window.findViewById(i), window.getDecorView(), i);
            }
            return viewHandleOdViewById;
        }
        return OdViewStubUtil.handleOdViewById(window.findViewById(i), window.getDecorView(), i);
    }

    public static void com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_putAll(ArrayMap arrayMap, Map map) {
        if (ActivitiesArrayMap.getInstance().isTargetArrayMap(arrayMap)) {
            synchronized (ActivitiesArrayMap.getInstance().getResourcesManager()) {
                arrayMap.putAll(map);
            }
            return;
        }
        arrayMap.putAll(map);
    }

    public static Object com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_remove(ArrayMap arrayMap, Object obj) {
        Object objRemove;
        if (ActivitiesArrayMap.getInstance().isTargetArrayMap(arrayMap)) {
            synchronized (ActivitiesArrayMap.getInstance().getResourcesManager()) {
                objRemove = arrayMap.remove(obj);
            }
            return objRemove;
        }
        return arrayMap.remove(obj);
    }

    public static boolean com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_removeAll(ArrayMap arrayMap, Collection collection) {
        boolean zRemoveAll;
        if (ActivitiesArrayMap.getInstance().isTargetArrayMap(arrayMap)) {
            synchronized (ActivitiesArrayMap.getInstance().getResourcesManager()) {
                zRemoveAll = arrayMap.removeAll(collection);
            }
            return zRemoveAll;
        }
        return arrayMap.removeAll(collection);
    }

    public static void com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(PopupWindow popupWindow, View view) {
        Intrinsics.checkNotNull(popupWindow, "null cannot be cast to non-null type android.widget.PopupWindow");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToPopupWindow(popupWindow);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToPopupWindow(popupWindow);
        }
        com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(popupWindow, view);
        TeenInnerServiceProxy.INSTANCE.monitorPopupWindowShow(popupWindow, view);
    }

    public static LightenImageRequestBuilder com_ss_android_ugc_aweme_lancet_im_LightenLancet_callerId(LightenImageRequestBuilder lightenImageRequestBuilder, String str) {
        AbTestMonitorImage.LIZ.getClass();
        if (AbTestMonitorImage.LIZ() && (str == null || !str.contains(LightenLancet.FROM_IM))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(LightenLancet.FROM_IM);
            str = StringBuilderCache.release(sb);
        }
        lightenImageRequestBuilder.callerId(str);
        return lightenImageRequestBuilder;
    }

    public static void com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(Activity activity, int i) {
        if (Build.VERSION.SDK_INT == 26) {
            activity.setRequestedOrientation(i);
            return;
        }
        if (IPCLiveOptAB.INSTANCE.optGetRequestedOrientation() && (activity.getClass().getSimpleName().equals("LivePlayActivity") || activity.getClass().getSimpleName().equals("LivePlayActivityV2"))) {
            OrientationLancet.mOrientation = i;
        }
        activity.setRequestedOrientation(i);
    }

    public static void com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForFragment(Fragment fragment, Intent intent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            fragment.startActivity(intent);
            return;
        }
        if (C0J1W.LIZ) {
            ScenePageContainerNew.tryActiveSceneDialogSupplementAbility(intent, fragment.getActivity());
        } else {
            ScenePageContainer.tryActiveSceneDialogSupplementAbility(intent, fragment.getActivity());
        }
        if (EnableUIActionAddFeMsgSetting.enable && fragment.getActivity() != null) {
            UIActionUtil.INSTANCE.LIZLLL(fragment.getActivity(), intent);
        }
        fragment.startActivity(intent);
    }

    public static void com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(Activity activity, Intent intent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
            return;
        }
        if (C0J1W.LIZ) {
            ScenePageContainerNew.tryActiveSceneDialogSupplementAbility(intent, activity);
        } else {
            ScenePageContainer.tryActiveSceneDialogSupplementAbility(intent, activity);
        }
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.LIZLLL(activity, intent);
        }
        com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
    }

    public static void com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        String strOnLoadUrl2 = TeenInnerServiceProxy.INSTANCE.onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl2)) {
            str = strOnLoadUrl2;
        }
        com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str);
    }

    public static void com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        String strOnLoadUrl2 = TeenInnerServiceProxy.INSTANCE.onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl2)) {
            str = strOnLoadUrl2;
        }
        com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str);
    }

    public static void com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        String strOnLoadUrl2 = TeenInnerServiceProxy.INSTANCE.onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl2)) {
            str = strOnLoadUrl2;
        }
        com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str);
    }

    public static void com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        String strOnLoadUrl2 = TeenInnerServiceProxy.INSTANCE.onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl2)) {
            str = strOnLoadUrl2;
        }
        com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str);
    }

    public static void com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
            com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyUrlHelper().onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str);
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callLoadWebViewUrl(str, webView);
        }
    }

    public static void com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
            com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyUrlHelper().onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str);
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callLoadWebViewUrl(str, webView);
        }
    }

    public static void com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
            com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyUrlHelper().onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str);
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callLoadWebViewUrl(str, webView);
        }
    }

    public static void com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
            com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyUrlHelper().onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str);
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callLoadWebViewUrl(str, webView);
        }
    }

    public static int com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(AudioManager audioManager, int i) {
        DebugUtils.time();
        if (!PlayerSettingCenter.isEnableAudioManagerLancet()) {
            return audioManager.getStreamMaxVolume(i);
        }
        if (!AudioManagerLancet.maxMap.containsKey(Integer.valueOf(i))) {
            int streamMaxVolume = audioManager.getStreamMaxVolume(i);
            AudioManagerLancet.maxMap.put(Integer.valueOf(i), Integer.valueOf(streamMaxVolume));
            return streamMaxVolume;
        }
        return AudioManagerLancet.maxMap.get(Integer.valueOf(i)).intValue();
    }

    public static int com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMinVolume(AudioManager audioManager, int i) {
        DebugUtils.time();
        if (!PlayerSettingCenter.isEnableAudioManagerLancet()) {
            return audioManager.getStreamMinVolume(i);
        }
        if (!AudioManagerLancet.minMap.containsKey(Integer.valueOf(i))) {
            int streamMinVolume = audioManager.getStreamMinVolume(i);
            AudioManagerLancet.minMap.put(Integer.valueOf(i), Integer.valueOf(streamMinVolume));
            return streamMinVolume;
        }
        return AudioManagerLancet.minMap.get(Integer.valueOf(i)).intValue();
    }

    public static void com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
            m156com_GlobalProxyLancet_53812870_android_webkit_WebView_loadUrl(webView, str);
            return;
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            String strOnLoadUrl = SecLinkProcessorStub.INSTANCE.onLoadUrl(webView, str);
            System.nanoTime();
            if (!TextUtils.isEmpty(strOnLoadUrl)) {
                str = strOnLoadUrl;
            }
        }
        m156com_GlobalProxyLancet_53812870_android_webkit_WebView_loadUrl(webView, str);
    }

    public static void com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(WebView webView, WebViewClient webViewClient) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            m139x62b4e4f7(webView, webViewClient);
            return;
        }
        if (WebViewCSRFSettings.INSTANCE.get() && webViewClient != null) {
            WebSettings settings = webView.getSettings();
            String userAgentString = settings.getUserAgentString();
            if (!userAgentString.contains("BytedanceWebview/d8a21c6")) {
                StringBuilder sb = new StringBuilder(userAgentString);
                if (!TextUtils.isEmpty(sb)) {
                    sb.append(" ");
                }
                sb.append("BytedanceWebview/d8a21c6");
                settings.setUserAgentString(sb.toString());
            }
        }
        m139x62b4e4f7(webView, webViewClient);
    }

    public static void com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(WebView webView, WebViewClient webViewClient) throws JSONException {
        if ((webView instanceof SSWebView) && webViewClient == null) {
            IMonitorReportService iMonitorReportService = (IMonitorReportService) ServiceCenter.instance().get(IMonitorReportService.class);
            if (iMonitorReportService != null) {
                JSONObject jSONObject = new JSONObject();
                String stackTraceString = Log.getStackTraceString(new Throwable());
                if (!TextUtils.isEmpty(stackTraceString)) {
                    try {
                        jSONObject.put("stackTrace", stackTraceString);
                    } catch (JSONException unused) {
                    }
                }
                iMonitorReportService.report(new ReportInfo("bdx_web_null_webviewclient", null, "web", jSONObject, new JSONObject(), Boolean.FALSE, null, null));
                return;
            }
            return;
        }
        com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(webView, webViewClient);
    }

    public static int com_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState(BluetoothAdapter bluetoothAdapter, int i) {
        ALogger.w("BluetoothTarget34Lancet", "lancet getProfileConnectionState invoke");
        if (Build.VERSION.SDK_INT >= 34) {
            if (com_GlobalProxyLancet_1826419253_android_content_Context_checkSelfPermission(AppContextManager.INSTANCE.getApplicationContext(), "android.permission.BLUETOOTH_CONNECT") != 0) {
                ALogger.e("BluetoothTarget34Lancet", Log.getStackTraceString(new Throwable("invoke getProfileConnectionState without BLUETOOTH_CONNECT granted")));
            }
            if (((Boolean) BluetoothFixHookAB.LIZ.getValue()).booleanValue()) {
                try {
                    return bluetoothAdapter.getProfileConnectionState(i);
                } catch (SecurityException e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("exception: ");
                    sb.append(e.getStackTrace());
                    ALogger.e("BluetoothTarget34Lancet", StringBuilderCache.release(sb));
                    return 0;
                }
            }
        }
        return bluetoothAdapter.getProfileConnectionState(i);
    }

    public static ExecutorService com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(int i, ThreadFactory threadFactory) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return new TransmitThreadPoolExecutor(i, i, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), threadFactory);
        }
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.FIXED);
        builderNewBuilder.nThread(i);
        builderNewBuilder.LJI = threadFactory;
        return ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static Intent com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(PackageManager packageManager, String str) {
        if (Build.VERSION.SDK_INT == 23) {
            String str2 = Build.BRAND;
            if ((str2.toLowerCase().equals("huawei") || str2.toLowerCase().equals("honor")) && (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() || ComplianceServiceProvider.businessService().isGuestMode())) {
                Intent intent = new Intent();
                intent.setComponent(new ComponentName("com.ss.android.ugc.aweme", "com.ss.android.ugc.aweme.splash.SplashActivity"));
                return intent;
            }
        }
        return packageManager.getLaunchIntentForPackage(str);
    }

    public static File com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(Context context, String str) {
        String absolutePath;
        if (!TextUtils.isEmpty(str)) {
            return context.getExternalFilesDir(str);
        }
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            File externalFilesDir = context.getExternalFilesDir(str);
            FileDirLancet.externalFilesDir = externalFilesDir;
            return externalFilesDir;
        }
        if (FileDirLancet.externalFilesDir != null && IPCOpt.optDir()) {
            if (IPCOpt.needCheck()) {
                File externalFilesDir2 = context.getExternalFilesDir(str);
                if (externalFilesDir2 != null) {
                    absolutePath = externalFilesDir2.getAbsolutePath();
                } else {
                    absolutePath = null;
                }
                IPCOpt.compareOpt("sm_dir", absolutePath, FileDirLancet.externalFilesDir.getAbsolutePath());
            }
            return FileDirLancet.externalFilesDir;
        }
        File externalFilesDir3 = context.getExternalFilesDir(str);
        FileDirLancet.externalFilesDir = externalFilesDir3;
        return externalFilesDir3;
    }

    public static void com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(PopupWindow popupWindow, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(popupWindow, view);
            return;
        }
        ModalEventMonitor.record(2, popupWindow.getClass().getName());
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZIZ(popupWindow, view);
        }
        com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(popupWindow, view);
    }

    public static Class com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(ClassLoader classLoader, String str) {
        FastClassNotFoundHandler.Status statusLIZ = FastClassNotFoundHandler.LIZ(str);
        if (!C459230Hss.LIZ()) {
            try {
                Class<?> clsLoadClass = classLoader.loadClass(str);
                if (statusLIZ == FastClassNotFoundHandler.Status.STATUS_NEED_CHECK) {
                    FastClassNotFoundHandler.LIZIZ(str);
                }
                return clsLoadClass;
            } finally {
                if (statusLIZ == FastClassNotFoundHandler.Status.STATUS_NEED_CHECK) {
                    FastClassNotFoundHandler.LIZJ(str);
                }
            }
        }
        try {
            Class<?> clsLoadClass2 = classLoader.loadClass(str);
            if (statusLIZ == FastClassNotFoundHandler.Status.STATUS_NEED_CHECK) {
                FastClassNotFoundHandler.LIZIZ(str);
            }
            return clsLoadClass2;
        } catch (Throwable th) {
            if (!(th instanceof PluginClassNotFoundException)) {
                if (!(th instanceof ClassNotFoundException) && !(th instanceof NoClassDefFoundError)) {
                    throw th;
                }
                return MiraPluginFix.loadClass(str);
            }
            throw th;
        }
    }

    public static int com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(AudioManager audioManager, int i) {
        DebugUtils.time();
        if (PlayerSettingCenter.isEnableAudioManagerLancet() && AudioManagerLancet.isCurrentVolumeValid) {
            if (!AudioManagerLancet.currentMap.containsKey(Integer.valueOf(i))) {
                int streamVolume = audioManager.getStreamVolume(i);
                AudioManagerLancet.currentMap.put(Integer.valueOf(i), Integer.valueOf(streamVolume));
                return streamVolume;
            }
            return AudioManagerLancet.currentMap.get(Integer.valueOf(i)).intValue();
        }
        return audioManager.getStreamVolume(i);
    }

    public static FragmentTransaction com_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_add(FragmentTransaction fragmentTransaction, Fragment fragment, String str) {
        C1254780ieH.LIZ(fragment);
        return fragmentTransaction.add(fragment, str);
    }

    public static Bitmap com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(byte[] bArr, int i, int i2) {
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, i, i2);
        C1275970jCS.LIZ(bitmapDecodeByteArray);
        return bitmapDecodeByteArray;
    }

    public static Bitmap com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFileDescriptor(FileDescriptor fileDescriptor, Rect rect, BitmapFactory.Options options) {
        Bitmap bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(fileDescriptor, rect, options);
        C1275970jCS.LIZ(bitmapDecodeFileDescriptor);
        return bitmapDecodeFileDescriptor;
    }

    public static Object com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Method method, Object obj, Object[] objArr) {
        return C461710Hws.LIZ(obj, method, objArr);
    }

    public static void com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViews(ViewGroup viewGroup, int i, int i2) {
        RemoveViewLancet.addHookInfoIfEnabled(viewGroup);
        viewGroup.removeViews(i, i2);
    }

    public static void com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewsInLayout(ViewGroup viewGroup, int i, int i2) {
        RemoveViewLancet.addHookInfoIfEnabled(viewGroup);
        viewGroup.removeViewsInLayout(i, i2);
    }

    public static Uri com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(ContentResolver contentResolver, Uri uri, ContentValues contentValues) {
        if (C0H7Z.LIZLLL()) {
            return null;
        }
        return m153xc177145d(contentResolver, uri, contentValues);
    }

    public static FragmentTransaction com_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_add(FragmentTransaction fragmentTransaction, int i, Fragment fragment) {
        C1254780ieH.LIZ(fragment);
        return fragmentTransaction.add(i, fragment);
    }

    public static Uri com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(ContentResolver contentResolver, Uri uri, ContentValues contentValues) {
        if (FileLancet.interceptorSaveAlbumFileUri(uri, contentValues)) {
            return null;
        }
        return com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(contentResolver, uri, contentValues);
    }

    public static void com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(WebView webView, String str, Map map) {
        H5UrlCheckLancet.safeCheckUrl(str);
        com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str, map);
    }

    public static void com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(WebView webView, String str, Map map) {
        H5UrlCheckLancet.safeCheckUrl(str);
        com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str, map);
    }

    public static Keva com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(Context context, String str, int i) {
        if (KevaBinderLancet.shouldHook(str, i)) {
            return KevaMultiProcessFast.getRepoFromSp(context, str);
        }
        return Keva.getRepoFromSp(context, str, i);
    }

    public static Keva com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSpSync(Context context, String str, int i) {
        if (KevaBinderLancet.shouldHook(str, i)) {
            return KevaMultiProcessFast.getRepoFromSpSync(context, str);
        }
        return Keva.getRepoFromSpSync(context, str, i);
    }

    public static void com_ss_android_ugc_aweme_lancet_LocationLancet_requestSingleUpdate(LocationManager locationManager, Criteria criteria, PendingIntent pendingIntent) {
        if (LocationLancet.shouldRequestLocation("void android.location.LocationManager.requestSingleUpdate(Criteria,PendingIntent)")) {
            com_GlobalProxyLancet_570245102_android_location_LocationManager_requestSingleUpdate(locationManager, criteria, pendingIntent);
        }
    }

    public static void com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(Context context, Intent intent, Bundle bundle) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            context.startActivity(intent, bundle);
        } else {
            com.bytedance.ies.security.lancet.ContextLancet.startActivityDelegate(intent, context, "startActivitySelf2");
            context.startActivity(intent, bundle);
        }
    }

    public static void com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(Context context, Intent intent, Bundle bundle) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent, bundle);
        } else {
            com.ss.android.ugc.aweme.app.tea.deeplink_track.ContextLancet.startActivityDelegate(intent, context, "startActivitySelf2");
            com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent, bundle);
        }
    }

    public static void com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(Context context, Intent intent, Bundle bundle) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent, bundle);
        } else {
            com.ss.android.ugc.aweme.app.tea.deeplink_track.ContextLancet.startActivityDelegate(intent, context, "startActivity2");
            com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent, bundle);
        }
    }

    public static int com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(Bitmap bitmap, int i, int i2) {
        if (!ABFrescoBitmapGetPixelOpt.LIZ()) {
            return bitmap.getPixel(i, i2);
        }
        try {
            return bitmap.getPixel(i, i2);
        } catch (Throwable unused) {
            try {
                return bitmap.copy(Bitmap.Config.ARGB_8888, false).getPixel(i, i2);
            } catch (Throwable unused2) {
                return 0;
            }
        }
    }

    public static double com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getDoubleValue(C02F2 c02f2, String str, double d) {
        Object value;
        if (ConfigRepoLancet.shouldHook && (value = IntegrateConfigs.getValue(str)) != null) {
            try {
                return ((Double) value).doubleValue();
            } catch (Exception unused) {
            }
        }
        return c02f2.getDoubleValue(str, d);
    }

    public static float com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getFloatValue(C02F2 c02f2, String str, float f) {
        Object value;
        if (ConfigRepoLancet.shouldHook && (value = IntegrateConfigs.getValue(str)) != null) {
            try {
                return ConfigRepoLancet.unsafeCaseFloat(value);
            } catch (Exception unused) {
            }
        }
        return c02f2.getFloatValue(str, f);
    }

    public static long com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getLongValue(C02F2 c02f2, String str, long j) {
        Object value;
        if (ConfigRepoLancet.shouldHook && (value = IntegrateConfigs.getValue(str)) != null) {
            try {
                return Long.parseLong(value.toString());
            } catch (Exception unused) {
            }
        }
        return c02f2.getLongValue(str, j);
    }

    public static String com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getStringValue(C02F2 c02f2, String str, String str2) {
        Object value;
        if (ConfigRepoLancet.shouldHook && (value = IntegrateConfigs.getValue(str)) != null) {
            try {
                return value.toString();
            } catch (Exception unused) {
            }
        }
        return c02f2.getStringValue(str, str2);
    }

    public static Object com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getValue(C02F2 c02f2, String str, Class cls) {
        Object value;
        if (ConfigRepoLancet.shouldHook && (value = IntegrateConfigs.getValue(str)) != null) {
            try {
                return C02F2.INSTANCE.getGson().fromJson(value.toString(), cls);
            } catch (Exception unused) {
            }
        }
        return c02f2.getValue(str, cls);
    }

    public static void com_ss_android_ugc_aweme_lancet_LocationLancet_requestSingleUpdate(LocationManager locationManager, String str, PendingIntent pendingIntent) {
        if (LocationLancet.shouldRequestLocation("void android.location.LocationManager.requestSingleUpdate(String,PendingIntent)")) {
            com_GlobalProxyLancet_126246912_android_location_LocationManager_requestSingleUpdate(locationManager, str, pendingIntent);
        }
    }

    public static Intent com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        C459540HtN.LIZ(context, broadcastReceiver);
        if (Build.VERSION.SDK_INT >= 34) {
            return android_content_Context_fork_by_transmit_registerReceiver(context, broadcastReceiver, intentFilter, 4);
        }
        return android_content_Context_fork_by_transmit_registerReceiver(context, broadcastReceiver, intentFilter);
    }

    public static Intent com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        C459540HtN.LIZ(context, broadcastReceiver);
        if (Build.VERSION.SDK_INT >= 34) {
            return android_content_Context_fork_by_transmit_registerReceiver(context, broadcastReceiver, intentFilter, 4);
        }
        return com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, broadcastReceiver, intentFilter);
    }

    public static Intent com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        C459540HtN.LIZ(context, broadcastReceiver);
        if (Build.VERSION.SDK_INT >= 34) {
            return android_content_Context_fork_by_transmit_registerReceiver(context, broadcastReceiver, intentFilter, 2);
        }
        return com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver(context, broadcastReceiver, intentFilter);
    }

    public static Intent com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        C459540HtN.LIZ(context, broadcastReceiver);
        if (Build.VERSION.SDK_INT >= 34) {
            return android_content_Context_fork_by_transmit_registerReceiver(context, broadcastReceiver, intentFilter, 2);
        }
        return com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, broadcastReceiver, intentFilter);
    }

    public static void com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(Window window, int i, int i2) {
        if (!SystemFlagMerger.LJ(i, i2, "windowAttrs", window)) {
            window.setFlags(i, i2);
            if (WindowFlagLancet.isMonitor) {
                WindowFlagLancet.monitor(i, i2, window);
            }
        }
    }

    public static void com_ss_android_ugc_aweme_lancet_privacy_PermissionLancet_requestPermissionsActivity(Activity activity, String[] strArr, int i) {
        HashMap map = new HashMap(1);
        map.put(Scene.SCENE_SERVICE, "requestPermissions");
        ALog.d("PermissionLancet", "requestPermissionsActivity");
        RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertIdOnce("1026220546", map, null);
        com_GlobalProxyLancet_249116438_android_app_Activity_requestPermissions(activity, strArr, i);
    }

    public static void com_ss_android_ugc_aweme_lancet_privacy_PermissionLancet_requestPermissionsFragment(Fragment fragment, String[] strArr, int i) {
        HashMap map = new HashMap(1);
        map.put(Scene.SCENE_SERVICE, "requestPermissions");
        ALog.d("PermissionLancet", "requestPermissionsFragment");
        RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertIdOnce("1026220546", map, null);
        com_GlobalProxyLancet_2128715254_android_app_Fragment_requestPermissions(fragment, strArr, i);
    }

    public static void com_ss_android_ugc_aweme_lancet_view_OperateLancet_fragmentRequestPermissions(androidx.fragment.app.Fragment fragment, String[] strArr, int i) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            fragment.requestPermissions(strArr, i);
        } else {
            PermissionDialogMonitor.LIZ(strArr);
            fragment.requestPermissions(strArr, i);
        }
    }

    public static void com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageFinished(WebViewClient webViewClient, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
            webViewClient.onPageFinished(webView, str);
        } else {
            WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str);
            webViewClient.onPageFinished(webView, str);
        }
    }

    public static void com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(WebView webView, String str, Map map) {
        if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
            m141com_GlobalProxyLancet_1267229957_android_webkit_WebView_loadUrl(webView, str, map);
            return;
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            String strOnLoadUrl = SecLinkProcessorStub.INSTANCE.onLoadUrl(webView, str);
            System.nanoTime();
            if (!TextUtils.isEmpty(strOnLoadUrl)) {
                str = strOnLoadUrl;
            }
        }
        m141com_GlobalProxyLancet_1267229957_android_webkit_WebView_loadUrl(webView, str, map);
    }

    public static Intent com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) throws Exception {
        if (ReceiverRegisterCrashOptimizer.fixedOpen()) {
            ReceiverRegisterCrashOptimizer.doHWReceiverFix();
        }
        try {
            if (ReceiverRegisterCrashOptimizer.doRegisterHandler()) {
                ReceiverRegisterLancet.initHandler();
                return android_content_Context_fork_by_transmit_registerReceiver(context, broadcastReceiver, intentFilter, null, ReceiverRegisterLancet.sReceiverHandler);
            }
            return android_content_Context_fork_by_transmit_registerReceiver(context, broadcastReceiver, intentFilter);
        } catch (Exception e) {
            if (ReceiverRegisterCrashOptimizer.fixedOpen()) {
                return ReceiverRegisterCrashOptimizer.registerReceiver(broadcastReceiver, intentFilter);
            }
            throw e;
        }
    }

    public static void com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(Activity activity, View view, ViewGroup.LayoutParams layoutParams) {
        activity.setContentView(view, layoutParams);
        C1254810ieK.LIZ(activity, activity.getWindow().getDecorView());
    }

    public static void com_ss_android_ugc_aweme_lancet_ActivityLancet_updateConfiguration(Resources resources, Configuration configuration, DisplayMetrics displayMetrics) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            resources.updateConfiguration(configuration, displayMetrics);
            return;
        }
        TiktokSkinHelper.supportResUpdateConfig(configuration);
        resources.updateConfiguration(configuration, displayMetrics);
        if (Build.VERSION.SDK_INT >= 26) {
            TiktokSkinHelper.flush(resources);
        }
        ActivityLancet.lastHasUpdateResourcesRef = null;
        ActivityLancet.lastActivityCls = null;
    }

    public static Bitmap com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(InputStream inputStream, Rect rect, BitmapFactory.Options options) {
        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStream, rect, options);
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return bitmapDecodeStream;
        }
        C1275970jCS.LIZ(bitmapDecodeStream);
        return bitmapDecodeStream;
    }

    public static Object com_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson(Gson gson, String str, Class cls) {
        ConfigCenterRepoLancet.AbObjectInfo abObjectInfo;
        String str2;
        Class cls2;
        Object objLJ;
        if (C1259150ilK.LIZIZ && gson == C02F2.INSTANCE.getGson() && (str2 = (abObjectInfo = ConfigCenterRepoLancet.sInfo.get()).key) != null && (cls2 = abObjectInfo.type) != null && cls2 == cls && (objLJ = C1259150ilK.LJ(str2, cls2)) != null) {
            return objLJ;
        }
        return GsonProtectorUtils.fromJson(gson, str, cls);
    }

    public static boolean com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getBooleanValue(C02F2 c02f2, String str, boolean z) {
        Object value;
        if (ConfigRepoLancet.shouldHook && (value = IntegrateConfigs.getValue(str)) != null) {
            try {
                if (value.equals(1)) {
                    return true;
                }
                if (value.equals(0)) {
                    return false;
                }
                return Boolean.parseBoolean(value.toString());
            } catch (Exception unused) {
            }
        }
        return c02f2.getBooleanValue(str, z);
    }

    public static int com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getIntValue(C02F2 c02f2, String str, int i) {
        Object value;
        if (ConfigRepoLancet.shouldHook && (value = IntegrateConfigs.getValue(str)) != null) {
            try {
                if (value.equals(Boolean.TRUE)) {
                    return 1;
                }
                if (value.equals(Boolean.FALSE)) {
                    return 0;
                }
                return Integer.parseInt(value.toString());
            } catch (Exception unused) {
            }
        }
        return c02f2.getIntValue(str, i);
    }

    public static void com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(Context context, Intent intent, Bundle bundle) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent, bundle);
        } else {
            ContextLancet.checkRouteCid(intent);
            com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent, bundle);
        }
    }

    public static void com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(Context context, Intent intent, Bundle bundle) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent, bundle);
        } else {
            ContextLancet.checkRouteCid(intent);
            com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent, bundle);
        }
    }

    public static ApplicationInfo com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(PackageManager packageManager, String str, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        PackageManagerLancet.time();
        ApplicationInfo applicationInfo = PackageManagerLancetOpt2.get(str, strRelease);
        if (applicationInfo != null) {
            return applicationInfo;
        }
        ApplicationInfo applicationInfoCom_GlobalProxyLancet_455020513_android_content_pm_PackageManager_getApplicationInfo = com_GlobalProxyLancet_455020513_android_content_pm_PackageManager_getApplicationInfo(packageManager, str, i);
        PackageManagerLancetOpt2.store(strRelease, applicationInfoCom_GlobalProxyLancet_455020513_android_content_pm_PackageManager_getApplicationInfo);
        return applicationInfoCom_GlobalProxyLancet_455020513_android_content_pm_PackageManager_getApplicationInfo;
    }

    public static PackageInfo com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(PackageManager packageManager, String str, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        PackageManagerLancet.time();
        PackageInfo packageInfo = PackageManagerLancetOpt.get(str, strRelease);
        if (packageInfo != null) {
            return packageInfo;
        }
        PackageInfo packageInfoM161xa76afa24 = m161xa76afa24(packageManager, str, i);
        PackageManagerLancetOpt.store(strRelease, packageInfoM161xa76afa24);
        return packageInfoM161xa76afa24;
    }

    public static Object com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(ClassLoader classLoader, Class[] clsArr, InvocationHandler invocationHandler) {
        try {
            if (Build.VERSION.SDK_INT == 23 && clsArr != null && clsArr.length == 1 && clsArr[0] == IHostLog.class) {
                IHostLog iHostLog = (IHostLog) ServiceManager.getService(IHostLog.class);
                if (iHostLog == null) {
                    return new ProxyLancet.LiveHostLog();
                }
                return iHostLog;
            }
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("newProxyInstance\n");
            sb.append(Log.getStackTraceString(th));
            Ensure.ensureNotReachHere(th, StringBuilderCache.release(sb));
        }
        return Proxy.newProxyInstance(classLoader, clsArr, invocationHandler);
    }

    public static Object com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(ArrayMap arrayMap, Object obj, Object obj2) {
        Object objPut;
        if (ActivitiesArrayMap.getInstance().isTargetArrayMap(arrayMap)) {
            synchronized (ActivitiesArrayMap.getInstance().getResourcesManager()) {
                objPut = arrayMap.put(obj, obj2);
            }
            return objPut;
        }
        return arrayMap.put(obj, obj2);
    }

    public static void com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(Activity activity, Intent intent, int i) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            activity.startActivityForResult(intent, i);
            return;
        }
        if (C0J1W.LIZ) {
            ScenePageContainerNew.tryActiveSceneDialogSupplementAbility(intent, activity);
        } else {
            ScenePageContainer.tryActiveSceneDialogSupplementAbility(intent, activity);
        }
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.LIZLLL(activity, intent);
        }
        activity.startActivityForResult(intent, i);
    }

    public static void com_ss_android_ugc_aweme_security_web_WebviewLancet_postUrl(WebView webView, String str, byte[] bArr) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
            webView.postUrl(str, bArr);
            return;
        }
        String strOnPostUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyUrlHelper().onPostUrl(webView, str);
        if (!TextUtils.isEmpty(strOnPostUrl)) {
            str = strOnPostUrl;
        }
        webView.postUrl(str, bArr);
    }

    public static void com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(Context context, Intent intent, Bundle bundle) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent, bundle);
        } else {
            if (C1278760jGx.LIZ(intent)) {
                return;
            }
            com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent, bundle);
        }
    }

    public static void com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(Context context, Intent intent, Bundle bundle) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent, bundle);
        } else {
            StartLaunchActivityLancet.fixLauncherIntent(intent);
            com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent, bundle);
        }
    }

    public static void com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(Context context, Intent intent, Bundle bundle) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent, bundle);
        } else {
            StartLaunchActivityLancet.fixLauncherIntent(intent);
            com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent, bundle);
        }
    }

    public static void com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(WebView webView, String str, Map map) {
        if (C0WN4.LIZIZ(webView, HostLancetType.SecWebViewLancet)) {
            com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str, map);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str, map);
    }

    public static void com_ss_android_ugc_aweme_lancet_StartForegroundTarget34Lancet_startForeground(Service service, int i, Notification notification) {
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (AppContextManager.INSTANCE.isPreinstall()) {
            if (((Boolean) JingxuanAnrFixAB.LIZ.getValue()).booleanValue()) {
                if (Build.VERSION.SDK_INT >= 34) {
                    try {
                        service.startForeground(i, notification);
                        return;
                    } catch (Throwable th) {
                        ALogger.e("StartForegroundTarget34Lancet", Log.getStackTraceString(new Throwable("startForeground 异常")));
                        ALogger.e("StartForegroundTarget34Lancet", th.getMessage());
                        return;
                    }
                }
                service.startForeground(i, notification);
                return;
            }
            service.startForeground(i, notification);
            return;
        }
        service.startForeground(i, notification);
    }

    public static void com_ss_android_ugc_aweme_lancet_network_NetworkUtilsLancet_setCookie(CookieManager cookieManager, String str, String str2) {
        String cookie;
        IECMallBootService iECMallBootServiceLJI;
        cookieManager.setCookie(str, str2);
        if (NetCookieSetSyncOptExp.LIZ()) {
            return;
        }
        if (ToolUtils.isMainProcess(ApplicationHolder.getApplication()) && (iECMallBootServiceLJI = ECMallBootService.LJI()) != null) {
            iECMallBootServiceLJI.LJFF(str);
        }
        if (ToolUtils.isMainProcess(ApplicationHolder.getApplication()) && C1232530i4O.LIZ() && (cookie = CookieManager.getInstance().getCookie(C826310WMw.LIZ)) != null && !cookie.equals(C826310WMw.LIZ())) {
            C826310WMw.LIZIZ(cookie);
        }
    }

    public static void com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(HttpURLConnection httpURLConnection, String str, String str2) throws JSONException {
        InterceptContext<HttpURLConnection, InputStream> interceptContextLIZ;
        if (!NetWorkMonitorGlobalConfig.isReady()) {
            httpURLConnection.addRequestProperty(str, str2);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", str);
            jSONObject.put("value", str2);
            interceptContextLIZ = NetWorkMonitorManager.instance.LIZ(new InterceptContext<>(httpURLConnection, null, null, jSONObject, null, InterceptActionEnum.CONTINUE));
        } catch (JSONException unused) {
        }
        if (interceptContextLIZ.getAction() == InterceptActionEnum.DROP) {
            return;
        }
        if (interceptContextLIZ.getAction() == InterceptActionEnum.EXCEPTION && interceptContextLIZ.getException() != null) {
            throw interceptContextLIZ.getException();
        }
        JSONObject jSONObject2 = interceptContextLIZ.LIZ;
        if (jSONObject2 != null) {
            str = jSONObject2.optString("key", str);
            str2 = interceptContextLIZ.LIZ.optString("value", str2);
        }
        httpURLConnection.addRequestProperty(str, str2);
    }

    public static void com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(HttpURLConnection httpURLConnection, String str, String str2) throws JSONException {
        InterceptContext<HttpURLConnection, InputStream> interceptContextLJI;
        if (!NetWorkMonitorGlobalConfig.isReady()) {
            httpURLConnection.setRequestProperty(str, str2);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", str);
            jSONObject.put("value", str2);
            interceptContextLJI = NetWorkMonitorManager.instance.LJI(new InterceptContext<>(httpURLConnection, null, null, jSONObject, null, InterceptActionEnum.CONTINUE));
        } catch (JSONException unused) {
        }
        if (interceptContextLJI.getAction() == InterceptActionEnum.DROP) {
            return;
        }
        if (interceptContextLJI.getAction() == InterceptActionEnum.EXCEPTION && interceptContextLJI.getException() != null) {
            throw interceptContextLJI.getException();
        }
        JSONObject jSONObject2 = interceptContextLJI.LIZ;
        if (jSONObject2 != null) {
            str = jSONObject2.optString("key", str);
            str2 = interceptContextLJI.LIZ.optString("value", str2);
        }
        httpURLConnection.setRequestProperty(str, str2);
    }

    public static void com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(WebView webView, String str, Map map) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str, map);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        String strOnLoadUrl2 = TeenInnerServiceProxy.INSTANCE.onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl2)) {
            str = strOnLoadUrl2;
        }
        com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str, map);
    }

    public static void com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(WebView webView, String str, Map map) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str, map);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        String strOnLoadUrl2 = TeenInnerServiceProxy.INSTANCE.onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl2)) {
            str = strOnLoadUrl2;
        }
        com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str, map);
    }

    public static void com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(WebView webView, String str, Map map) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str, map);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        String strOnLoadUrl2 = TeenInnerServiceProxy.INSTANCE.onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl2)) {
            str = strOnLoadUrl2;
        }
        com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str, map);
    }

    public static void com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(WebView webView, String str, Map map) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str, map);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        String strOnLoadUrl2 = TeenInnerServiceProxy.INSTANCE.onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl2)) {
            str = strOnLoadUrl2;
        }
        com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str, map);
    }

    public static void com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(WebView webView, String str, Map map) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
            com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str, map);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyUrlHelper().onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str, map);
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callLoadWebViewUrl(str, webView);
        }
    }

    public static void com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(WebView webView, String str, Map map) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
            com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str, map);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyUrlHelper().onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str, map);
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callLoadWebViewUrl(str, webView);
        }
    }

    public static void com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(WebView webView, String str, Map map) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
            com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str, map);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyUrlHelper().onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str, map);
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callLoadWebViewUrl(str, webView);
        }
    }

    public static Class com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(String str, boolean z, ClassLoader classLoader) {
        FastClassNotFoundHandler.Status statusLIZ = FastClassNotFoundHandler.LIZ(str);
        if (!C459230Hss.LIZ()) {
            try {
                Class<?> cls = Class.forName(str, z, classLoader);
                if (statusLIZ == FastClassNotFoundHandler.Status.STATUS_NEED_CHECK) {
                    FastClassNotFoundHandler.LIZIZ(str);
                }
                return cls;
            } finally {
                if (statusLIZ == FastClassNotFoundHandler.Status.STATUS_NEED_CHECK) {
                    FastClassNotFoundHandler.LIZJ(str);
                }
            }
        }
        try {
            Class<?> cls2 = Class.forName(str, z, classLoader);
            if (statusLIZ == FastClassNotFoundHandler.Status.STATUS_NEED_CHECK) {
                FastClassNotFoundHandler.LIZIZ(str);
            }
            return cls2;
        } catch (Throwable th) {
            if (!(th instanceof PluginClassNotFoundException)) {
                if (!(th instanceof ClassNotFoundException) && !(th instanceof NoClassDefFoundError)) {
                    throw th;
                }
                return MiraPluginFix.forName(str);
            }
            throw th;
        }
    }

    public static Bitmap com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(int i, int i2, Bitmap.Config config) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, config);
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return bitmapCreateBitmap;
        }
        C1275970jCS.LIZ(bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }

    public static View com_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_onCreateViewX(androidx.fragment.app.Fragment fragment, LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewOnCreateView = fragment.onCreateView(layoutInflater, viewGroup, bundle);
        C1254780ieH.LIZIZ(fragment, viewOnCreateView);
        return viewOnCreateView;
    }

    public static boolean com_ss_android_ugc_aweme_abhook_AbTestLancet_getBooleanValue(ConfigCenter configCenter, String str, boolean z, boolean z2) {
        AppContextManager.INSTANCE.getApplicationContext();
        return configCenter.getBooleanValue(str, z, z2);
    }

    public static double com_ss_android_ugc_aweme_abhook_AbTestLancet_getDoubleValue(ConfigCenter configCenter, String str, double d, boolean z) {
        AppContextManager.INSTANCE.getApplicationContext();
        return configCenter.getDoubleValue(str, d, z);
    }

    public static float com_ss_android_ugc_aweme_abhook_AbTestLancet_getFloatValue(ConfigCenter configCenter, String str, float f, boolean z) {
        AppContextManager.INSTANCE.getApplicationContext();
        return configCenter.getFloatValue(str, f, z);
    }

    public static int com_ss_android_ugc_aweme_abhook_AbTestLancet_getIntValue(ConfigCenter configCenter, String str, int i, boolean z) {
        AppContextManager.INSTANCE.getApplicationContext();
        return configCenter.getIntValue(str, i, z);
    }

    public static long com_ss_android_ugc_aweme_abhook_AbTestLancet_getLongValue(ConfigCenter configCenter, String str, long j, boolean z) {
        AppContextManager.INSTANCE.getApplicationContext();
        return configCenter.getLongValue(str, j, z);
    }

    public static String com_ss_android_ugc_aweme_abhook_AbTestLancet_getStringValue(ConfigCenter configCenter, String str, String str2, boolean z) {
        AppContextManager.INSTANCE.getApplicationContext();
        return configCenter.getStringValue(str, str2, z);
    }

    public static Bitmap com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(byte[] bArr, int i, int i2, BitmapFactory.Options options) {
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, i, i2, options);
        C1275970jCS.LIZ(bitmapDecodeByteArray);
        return bitmapDecodeByteArray;
    }

    public static int com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(AudioManager audioManager, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, int i, int i2) {
        C441980HEr c441980HEr = C0HAE.LJ;
        if (c441980HEr != null) {
            c441980HEr.b = 0;
        }
        return audioManager.requestAudioFocus(onAudioFocusChangeListener, i, i2);
    }

    public static Intent com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i) {
        C459540HtN.LIZ(context, broadcastReceiver);
        return android_content_Context_fork_by_transmit_registerReceiver(context, broadcastReceiver, intentFilter, i);
    }

    public static Intent com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i) {
        C459540HtN.LIZ(context, broadcastReceiver);
        return com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, broadcastReceiver, intentFilter, i);
    }

    public static void com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_setStreamVolume(AudioManager audioManager, int i, int i2, int i3) {
        C01VX.LIZ().getSimAudioFocusManager().LIZLLL(i, i2, i3);
        audioManager.setStreamVolume(i, i2, i3);
    }

    public static FragmentTransaction com_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_add(FragmentTransaction fragmentTransaction, int i, Fragment fragment, String str) {
        C1254780ieH.LIZ(fragment);
        return fragmentTransaction.add(i, fragment, str);
    }

    public static void com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(PopupWindow popupWindow, View view, int i, int i2) {
        popupWindow.showAsDropDown(view, i, i2);
        C1254800ieJ.LIZ(popupWindow);
    }

    public static Bitmap com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(Bitmap bitmap, int i, int i2, boolean z) {
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i, i2, z);
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return bitmapCreateScaledBitmap;
        }
        C1275970jCS.LIZ(bitmapCreateScaledBitmap);
        return bitmapCreateScaledBitmap;
    }

    public static PendingIntent com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(Context context, int i, Intent intent, int i2) {
        if (intent == null) {
            return PendingIntent.getActivity(context, i, intent, i2);
        }
        DeepLinkServiceImpl.LIZ().tryConvertToImplicitIntent(intent);
        return PendingIntent.getActivity(context, i, intent, i2);
    }

    public static void com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageStarted(WebViewClient webViewClient, WebView webView, String str, Bitmap bitmap) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
            webViewClient.onPageStarted(webView, str, bitmap);
        } else {
            WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str);
            webViewClient.onPageStarted(webView, str, bitmap);
        }
    }

    public static void com_ss_android_ugc_aweme_lancet_LocationLancet_requestSingleUpdate(LocationManager locationManager, Criteria criteria, LocationListener locationListener, Looper looper) {
        if (LocationLancet.shouldRequestLocation("void android.location.LocationManager.requestSingleUpdate(Criteria,LocationListener,Looper)")) {
            android_location_LocationManager_fork_by_transmit_requestSingleUpdate(locationManager, criteria, locationListener, looper);
        }
    }

    public static void com_ss_android_ugc_aweme_lancet_network_NetworkUtilsLancet_setCookie(CookieManager cookieManager, String str, String str2, ValueCallback valueCallback) {
        if (ToolUtils.isMainProcess(ApplicationHolder.getApplication()) && Looper.myLooper() != null) {
            IECMallBootService iECMallBootServiceLJI = ECMallBootService.LJI();
            if (iECMallBootServiceLJI != null && iECMallBootServiceLJI.LIZJ(str, str2, valueCallback)) {
                return;
            }
            if (C1232530i4O.LIZ()) {
                SetCookieCallbackLancet.setCookie(str, str2, valueCallback);
                return;
            }
        }
        cookieManager.setCookie(str, str2, valueCallback);
    }

    public static int com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(AudioManager audioManager, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, int i, int i2) {
        C01VX.LIZ().getSimAudioFocusManager().LIZ(onAudioFocusChangeListener, null);
        MuteModeServiceImpl.LJJ().LJIILIIL(new String[]{"app_log"});
        return com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(audioManager, onAudioFocusChangeListener, i, i2);
    }

    public static Intent com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i) throws Exception {
        if (ReceiverRegisterCrashOptimizer.fixedOpen()) {
            ReceiverRegisterCrashOptimizer.doHWReceiverFix();
        }
        try {
            if (ReceiverRegisterCrashOptimizer.doRegisterHandler()) {
                ReceiverRegisterLancet.initHandler();
                return android_content_Context_fork_by_transmit_registerReceiver(context, broadcastReceiver, intentFilter, null, ReceiverRegisterLancet.sReceiverHandler);
            }
            return android_content_Context_fork_by_transmit_registerReceiver(context, broadcastReceiver, intentFilter, i);
        } catch (Exception e) {
            if (ReceiverRegisterCrashOptimizer.fixedOpen()) {
                return ReceiverRegisterCrashOptimizer.registerReceiver(broadcastReceiver, intentFilter, i);
            }
            throw e;
        }
    }

    public static void com_ss_android_ugc_aweme_lancet_LocationLancet_requestSingleUpdate(LocationManager locationManager, String str, LocationListener locationListener, Looper looper) {
        if (LocationLancet.shouldRequestLocation("void android.location.LocationManager.requestSingleUpdate(String,LocationListener,Looper)")) {
            android_location_LocationManager_fork_by_transmit_requestSingleUpdate(locationManager, str, locationListener, looper);
        }
    }

    public static int com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(Resources resources, String str, String str2, String str3) {
        AssetManager assets;
        C0W6Z c0w6zLIZ = null;
        boolean z = false;
        if (C822170W6y.LIZJ && (c0w6zLIZ = C822170W6y.LIZ(str, str3)) != null) {
            if (c0w6zLIZ.LIZ) {
                return c0w6zLIZ.LIZIZ;
            }
            z = true;
        }
        if (resources != null && (assets = resources.getAssets()) != null && C822170W6y.LIZ) {
            if (str != null) {
                int iLIZIZ = C822170W6y.LIZIZ(assets, str, str2, str3);
                if (C822170W6y.LIZ) {
                    if (z) {
                        c0w6zLIZ.LIZ(iLIZIZ);
                    }
                    return iLIZIZ;
                }
            } else {
                throw new NullPointerException("name is null");
            }
        }
        int identifier = resources.getIdentifier(str, str2, str3);
        if (z) {
            c0w6zLIZ.LIZ(identifier);
        }
        return identifier;
    }

    public static boolean com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(Context context, Intent intent, ServiceConnection serviceConnection, int i) {
        String className;
        if (C0H7Z.LIZLLL()) {
            return true;
        }
        if (context != null) {
            if (intent.getComponent() == null) {
                className = "";
            } else {
                className = intent.getComponent().getClassName();
            }
            if ((C0H9N.LIZ && ("com.bytedance.bdauditsdkbase.stub.p1.StubService2".equals(className) || "com.bytedance.common.process.service.CrossProcessServiceForPush".equals(className))) || StartServiceLancet.getPushProcessLaunch().isIntercept(context, intent, serviceConnection, i)) {
                return true;
            }
            return android_content_Context_fork_by_transmit_bindService(context, intent, serviceConnection, i);
        }
        return android_content_Context_fork_by_transmit_bindService(context, intent, serviceConnection, i);
    }

    public static HttpResponse com_ss_android_ugc_aweme_net_lancet_HttpClientLancet_execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext) {
        if (!NetWorkMonitorGlobalConfig.isReady()) {
            return httpClient.execute(httpHost, httpRequest, httpContext);
        }
        InterceptContext<HttpRequest, HttpResponse> interceptContext = new InterceptContext<>(httpRequest, null, null, null, null, InterceptActionEnum.CONTINUE);
        NetWorkMonitorManager netWorkMonitorManager = NetWorkMonitorManager.instance;
        InterceptContext<HttpRequest, HttpResponse> interceptContextLJ = netWorkMonitorManager.LJ(interceptContext);
        if (interceptContextLJ.getAction() == InterceptActionEnum.INTERCEPT && interceptContextLJ.getResponse() != null) {
            return interceptContextLJ.getResponse();
        }
        InterceptActionEnum action = interceptContextLJ.getAction();
        InterceptActionEnum interceptActionEnum = InterceptActionEnum.EXCEPTION;
        if (action == interceptActionEnum && interceptContextLJ.getException() != null) {
            throw interceptContextLJ.getException();
        }
        interceptContextLJ.LIZJ(httpClient.execute(httpHost, interceptContextLJ.getRequest(), httpContext));
        InterceptContext<HttpRequest, HttpResponse> interceptContextLIZJ = netWorkMonitorManager.LIZJ(interceptContextLJ);
        if (interceptContextLIZJ.getAction() == interceptActionEnum && interceptContextLIZJ.getException() != null) {
            throw interceptContextLIZJ.getException();
        }
        return interceptContextLIZJ.getResponse();
    }

    public static View com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z) throws Throwable {
        boolean z2;
        View viewInflate;
        long jElapsedRealtime;
        Context context;
        Context context2;
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return layoutInflater.inflate(i, viewGroup, z);
        }
        ThreadLocal<LayoutInflater> threadLocal = ViewInflateLancet.layoutInflater;
        if (threadLocal.get() == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            threadLocal.set(layoutInflater);
        }
        InflateType inflateType = InflateType.sys;
        ViewInflateLancet.onInflateStart(i, inflateType);
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        Context context3 = null;
        if (!InflateLeakRevertAB.LIZ()) {
            try {
                viewInflate = layoutInflater.inflate(i, viewGroup, z);
                if (z2) {
                    threadLocal.set(null);
                }
                jElapsedRealtime = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                if (viewInflate != null) {
                    context2 = viewInflate.getContext();
                } else {
                    context2 = null;
                }
                ViewInflateLancet.onInfateEnd(viewInflate, i, inflateType, jElapsedRealtime, context2);
            } catch (Throwable th) {
                if (z2) {
                    ViewInflateLancet.layoutInflater.set(null);
                }
                ViewInflateLancet.onInfateEnd(null, i, InflateType.sys, SystemClock.elapsedRealtime() - jElapsedRealtime2, null);
                throw th;
            }
        } else {
            try {
                viewInflate = layoutInflater.inflate(i, viewGroup, z);
                if (z2) {
                    try {
                        threadLocal.set(null);
                    } catch (Throwable th2) {
                        th = th2;
                        long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                        InflateType inflateType2 = InflateType.sys;
                        if (viewInflate != null) {
                            context3 = viewInflate.getContext();
                        }
                        ViewInflateLancet.onInfateEnd(viewInflate, i, inflateType2, jElapsedRealtime3, context3);
                        throw th;
                    }
                }
                jElapsedRealtime = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                if (viewInflate != null) {
                    context = viewInflate.getContext();
                } else {
                    context = null;
                }
                ViewInflateLancet.onInfateEnd(viewInflate, i, inflateType, jElapsedRealtime, context);
            } catch (Throwable th3) {
                th = th3;
                viewInflate = null;
            }
        }
        if (viewInflate != null) {
            context3 = viewInflate.getContext();
        }
        ViewInflateLancet.report("sys", i, jElapsedRealtime, context3);
        ViewInflateLancet.postInflate(viewInflate, i);
        return viewInflate;
    }

    public static void com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(PopupWindow popupWindow, View view, int i, int i2) {
        Intrinsics.checkNotNull(popupWindow, "null cannot be cast to non-null type android.widget.PopupWindow");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToPopupWindow(popupWindow);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToPopupWindow(popupWindow);
        }
        com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(popupWindow, view, i, i2);
        TeenInnerServiceProxy.INSTANCE.monitorPopupWindowShow(popupWindow, view);
    }

    public static void com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(PopupWindow popupWindow, View view, int i, int i2) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(popupWindow, view, i, i2);
            return;
        }
        ModalEventMonitor.record(2, popupWindow.getClass().getName());
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZIZ(popupWindow, view);
        }
        com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(popupWindow, view, i, i2);
    }

    public static Bitmap com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(int i, int i2, Bitmap.Config config, boolean z) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, config, z);
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return bitmapCreateBitmap;
        }
        C1275970jCS.LIZ(bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }

    public static Bitmap com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(int[] iArr, int i, int i2, Bitmap.Config config) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr, i, i2, config);
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return bitmapCreateBitmap;
        }
        C1275970jCS.LIZ(bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }

    public static void com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(PopupWindow popupWindow, View view, int i, int i2, int i3) {
        popupWindow.showAtLocation(view, i, i2, i3);
        C1254800ieJ.LIZ(popupWindow);
    }

    public static int com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_update(ContentResolver contentResolver, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        if (C0H7Z.LIZLLL()) {
            return 0;
        }
        return com_GlobalProxyLancet_2007416786_android_content_ContentResolver_update(contentResolver, uri, contentValues, str, strArr);
    }

    public static void com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(PopupWindow popupWindow, View view, int i, int i2, int i3) {
        popupWindow.showAsDropDown(view, i, i2, i3);
        C1254800ieJ.LIZ(popupWindow);
    }

    public static Cursor com_ss_android_ugc_aweme_lancet_FileLancet_query(ContentResolver contentResolver, Uri uri, String[] strArr, Bundle bundle, CancellationSignal cancellationSignal) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return m159xf427574b(contentResolver, uri, strArr, bundle, cancellationSignal);
        }
        if (FileLancet.interceptorQueryMediaFile(uri)) {
            return null;
        }
        return m159xf427574b(contentResolver, uri, strArr, bundle, cancellationSignal);
    }

    public static Bundle com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(ContentResolver contentResolver, Uri uri, String str, String str2, Bundle bundle) {
        if (C0H7Z.LIZLLL()) {
            return null;
        }
        Application application = C0HAY.LIZ;
        if (application != null && com.ss.android.message.util.ToolUtils.LJJIIZ(application) && !TextUtils.isEmpty(uri.getAuthority()) && (uri.getAuthority().endsWith(".pm.PPMP") || uri.getAuthority().endsWith(".am.PAMP"))) {
            return null;
        }
        return contentResolver.call(uri, str, str2, bundle);
    }

    public static PendingIntent com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(Context context, int i, Intent intent, int i2, Bundle bundle) {
        if (intent == null) {
            return PendingIntent.getActivity(context, i, intent, i2, bundle);
        }
        DeepLinkServiceImpl.LIZ().tryConvertToImplicitIntent(intent);
        return PendingIntent.getActivity(context, i, intent, i2, bundle);
    }

    public static Intent com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler) {
        C459540HtN.LIZ(context, broadcastReceiver);
        return android_content_Context_fork_by_transmit_registerReceiver(context, broadcastReceiver, intentFilter, str, handler);
    }

    public static Intent com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler) {
        C459540HtN.LIZ(context, broadcastReceiver);
        return com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, broadcastReceiver, intentFilter, str, handler);
    }

    public static void com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(SpannableString spannableString, Object obj, int i, int i2, int i3) {
        if (i == i2 && (obj instanceof ClickableSpan) && i3 == 33) {
            try {
                CrashlyticsWrapper.log(Log.getStackTraceString(new Throwable("setSpan")));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        spannableString.setSpan(obj, i, i2, i3);
    }

    public static void com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(PopupWindow popupWindow, View view, int i, int i2, int i3) {
        Intrinsics.checkNotNull(popupWindow, "null cannot be cast to non-null type android.widget.PopupWindow");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToPopupWindow(popupWindow);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToPopupWindow(popupWindow);
        }
        com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(popupWindow, view, i, i2, i3);
        TeenInnerServiceProxy.INSTANCE.monitorPopupWindowShow(popupWindow, view);
    }

    public static void com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(PopupWindow popupWindow, View view, int i, int i2, int i3) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(popupWindow, view, i, i2, i3);
            return;
        }
        ModalEventMonitor.record(2, popupWindow.getClass().getName());
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZIZ(popupWindow, view);
        }
        com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(popupWindow, view, i, i2, i3);
        PopupWindowLeakHelper.INSTANCE.tryRegisterPopupOwner(popupWindow);
    }

    public static void com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(PopupWindow popupWindow, View view, int i, int i2, int i3) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(popupWindow, view, i, i2, i3);
            return;
        }
        ModalEventMonitor.record(2, popupWindow.getClass().getName());
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZJ(popupWindow, view);
        }
        com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(popupWindow, view, i, i2, i3);
        PopupWindowLeakHelper.INSTANCE.tryRegisterPopupOwner(popupWindow);
    }

    public static void com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(PopupWindow popupWindow, View view, int i, int i2, int i3) {
        Intrinsics.checkNotNull(popupWindow, "null cannot be cast to non-null type android.widget.PopupWindow");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToPopupWindow(popupWindow);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToPopupWindow(popupWindow);
        }
        com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(popupWindow, view, i, i2, i3);
        TeenInnerServiceProxy.INSTANCE.monitorPopupWindowShow(popupWindow, view);
    }

    public static Intent com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler) throws Exception {
        if (ReceiverRegisterCrashOptimizer.fixedOpen()) {
            ReceiverRegisterCrashOptimizer.doHWReceiverFix();
        }
        try {
            return android_content_Context_fork_by_transmit_registerReceiver(context, broadcastReceiver, intentFilter, str, handler);
        } catch (Exception e) {
            if (ReceiverRegisterCrashOptimizer.fixedOpen()) {
                return ReceiverRegisterCrashOptimizer.registerReceiver(broadcastReceiver, intentFilter, str, handler);
            }
            throw e;
        }
    }

    public static void com_ss_android_ugc_aweme_lancet_LocationLancet_requestLocationUpdates(LocationManager locationManager, String str, long j, float f, PendingIntent pendingIntent) {
        if (LocationLancet.shouldRequestLocation("void android.location.LocationManager.requestLocationUpdates(String,long,float,PendingIntent)")) {
            com_GlobalProxyLancet_1771305326_android_location_LocationManager_requestLocationUpdates(locationManager, str, j, f, pendingIntent);
        }
    }

    public static void com_ss_android_ugc_aweme_lancet_LocationLancet_requestLocationUpdates(LocationManager locationManager, long j, float f, Criteria criteria, PendingIntent pendingIntent) {
        if (LocationLancet.shouldRequestLocation("void android.location.LocationManager.requestLocationUpdates(long,float,Criteria,PendingIntent)")) {
            m149x9d9d0a9c(locationManager, j, f, criteria, pendingIntent);
        }
    }

    public static void com_ss_android_ugc_aweme_lancet_LocationLancet_requestLocationUpdates(LocationManager locationManager, String str, long j, float f, LocationListener locationListener) {
        if (LocationLancet.shouldRequestLocation("void android.location.LocationManager.requestLocationUpdates(String,long,float,LocationListener)")) {
            android_location_LocationManager_fork_by_transmit_requestLocationUpdates(locationManager, str, j, f, locationListener);
        }
    }

    public static Intent com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i) {
        C459540HtN.LIZ(context, broadcastReceiver);
        return android_content_Context_fork_by_transmit_registerReceiver(context, broadcastReceiver, intentFilter, str, handler, i);
    }

    public static Intent com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i) {
        C459540HtN.LIZ(context, broadcastReceiver);
        return com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, broadcastReceiver, intentFilter, str, handler, i);
    }

    public static Cursor com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(ContentResolver contentResolver, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        if (C0H7Z.LIZLLL()) {
            return null;
        }
        return com_GlobalProxyLancet_715704134_android_content_ContentResolver_query(contentResolver, uri, strArr, str, strArr2, str2);
    }

    public static void com_ss_android_ugc_aweme_lancet_LocationLancet_requestLocationUpdates(LocationManager locationManager, long j, float f, Criteria criteria, Executor executor, LocationListener locationListener) {
        if (LocationLancet.shouldRequestLocation("void android.location.LocationManager.requestLocationUpdates(long,float,Criteria,Executor,LocationListener)")) {
            com_GlobalProxyLancet_864103436_android_location_LocationManager_requestLocationUpdates(locationManager, j, f, criteria, executor, locationListener);
        }
    }

    public static Intent com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i) throws Exception {
        if (ReceiverRegisterCrashOptimizer.fixedOpen()) {
            ReceiverRegisterCrashOptimizer.doHWReceiverFix();
        }
        try {
            return android_content_Context_fork_by_transmit_registerReceiver(context, broadcastReceiver, intentFilter, str, handler, i);
        } catch (Exception e) {
            if (ReceiverRegisterCrashOptimizer.fixedOpen()) {
                return ReceiverRegisterCrashOptimizer.registerReceiver(broadcastReceiver, intentFilter, str, handler, i);
            }
            throw e;
        }
    }

    public static Cursor com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(ContentResolver contentResolver, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(contentResolver, uri, strArr, str, strArr2, str2);
        }
        if (FileLancet.interceptorQueryMediaFile(uri)) {
            return null;
        }
        return com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(contentResolver, uri, strArr, str, strArr2, str2);
    }

    public static void com_ss_android_ugc_aweme_lancet_LocationLancet_requestLocationUpdates(LocationManager locationManager, String str, long j, float f, LocationListener locationListener, Looper looper) {
        if (LocationLancet.shouldRequestLocation("void android.location.LocationManager.requestLocationUpdates(String,long,float,LocationListener,Looper)")) {
            android_location_LocationManager_fork_by_transmit_requestLocationUpdates(locationManager, str, j, f, locationListener, looper);
        }
    }

    public static Bitmap com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(int[] iArr, int i, int i2, int i3, int i4, Bitmap.Config config) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr, i, i2, i3, i4, config);
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return bitmapCreateBitmap;
        }
        C1275970jCS.LIZ(bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }

    public static void com_ss_android_ugc_aweme_lancet_LocationLancet_requestLocationUpdates(LocationManager locationManager, long j, float f, Criteria criteria, LocationListener locationListener, Looper looper) {
        if (LocationLancet.shouldRequestLocation("void android.location.LocationManager.requestLocationUpdates(long,float,Criteria,LocationListener,Looper)")) {
            com_GlobalProxyLancet_112617419_android_location_LocationManager_requestLocationUpdates(locationManager, j, f, criteria, locationListener, looper);
        }
    }

    public static void com_ss_android_ugc_aweme_lancet_LocationLancet_requestLocationUpdates(LocationManager locationManager, String str, long j, float f, Executor executor, LocationListener locationListener) {
        if (LocationLancet.shouldRequestLocation("void android.location.LocationManager.requestLocationUpdates(String,long,float,Executor,LocationListener)")) {
            android_location_LocationManager_fork_by_transmit_requestLocationUpdates(locationManager, str, j, f, executor, locationListener);
        }
    }

    public static Intent com_ss_android_ugc_aweme_lancet_AdsCommandLancet_buildIntent(AbstractC1270940j4L abstractC1270940j4L, Activity activity, Uri uri, String str, String str2, String str3, boolean z) {
        Intent intentBuildIntent = abstractC1270940j4L.buildIntent(activity, uri, str, str2, str3, z);
        C1BQP.LJIIJ(intentBuildIntent, uri, "AdsCommandLancet_");
        return intentBuildIntent;
    }

    public static Intent com_ss_android_ugc_aweme_lancet_AdsCommandLancet_buildIntent(AbstractC1270940j4L abstractC1270940j4L, Context context, Uri uri, String str, String str2, String str3, boolean z) {
        Intent intentBuildIntent = abstractC1270940j4L.buildIntent(context, uri, str, str2, str3, z);
        C1BQP.LJIIJ(intentBuildIntent, uri, "AdsCommandLancet_");
        return intentBuildIntent;
    }

    public static Bitmap com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(Bitmap bitmap, int i, int i2, int i3, int i4, Matrix matrix, boolean z) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, i, i2, i3, i4, matrix, z);
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return bitmapCreateBitmap;
        }
        C1275970jCS.LIZ(bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }

    public static Cursor com_ss_android_ugc_aweme_lancet_FileLancet_query(ContentResolver contentResolver, Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return com_GlobalProxyLancet_1739854449_android_content_ContentResolver_query(contentResolver, uri, strArr, str, strArr2, str2, cancellationSignal);
        }
        if (FileLancet.interceptorQueryMediaFile(uri)) {
            return null;
        }
        return com_GlobalProxyLancet_1739854449_android_content_ContentResolver_query(contentResolver, uri, strArr, str, strArr2, str2, cancellationSignal);
    }

    public static void com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixels(Bitmap bitmap, int[] iArr, int i, int i2, int i3, int i4, int i5, int i6) {
        if (!ABFrescoBitmapGetPixelOpt.LIZ()) {
            bitmap.getPixels(iArr, i, i2, i3, i4, i5, i6);
        }
        try {
            try {
                bitmap.getPixels(iArr, i, i2, i3, i4, i5, i6);
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            bitmap.copy(Bitmap.Config.ARGB_8888, false).getPixels(iArr, i, i2, i3, i4, i5, i6);
        }
    }

    public static void com_bytedance_android_atm_impl_hook_AtmAppLogLancet_onEvent(Context context, String str, String str2, String str3, long j, long j2, boolean z, JSONObject jSONObject) {
        C21430018n1 c21430018n1 = C21428418ml.LIZLLL;
        if (c21430018n1 != null && c21430018n1.LIZJ()) {
            if (AtmSDK.INSTANCE.onHookEvent(new C824510WFy(str2, jSONObject))) {
                return;
            }
            AppLog.onEvent(context, str, str2, str3, j, j2, z, jSONObject);
            return;
        }
        AppLog.onEvent(context, str, str2, str3, j, j2, z, jSONObject);
    }

    public static void com_bytedance_android_btm_aop_BtmEventLancet_onEvent_com_bytedance_android_atm_impl_hook_AtmAppLogLancet_onEvent(Context context, String str, String str2, String str3, long j, long j2, boolean z, JSONObject jSONObject) {
        EventModelV1 eventModelV1 = new EventModelV1(context, str, str2, str3, j, j2, z, jSONObject, true);
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        EventModelV1 eventModelV1AddBtmEventParam = btmSDK.addBtmEventParam(eventModelV1);
        IBstInnerService iBstInnerService = (IBstInnerService) ClaymoreServiceLoaderKt.load(IBstInnerService.class);
        if (iBstInnerService != null) {
            iBstInnerService.hookApplog(eventModelV1AddBtmEventParam);
        }
        btmSDK.getService().checkEventParam(eventModelV1AddBtmEventParam);
        BtmDebugTool.INSTANCE.onEventIntercepted(eventModelV1AddBtmEventParam);
        com_bytedance_android_atm_impl_hook_AtmAppLogLancet_onEvent(context, str, str2, str3, j, j2, z, eventModelV1AddBtmEventParam.getExt_json());
    }
}
