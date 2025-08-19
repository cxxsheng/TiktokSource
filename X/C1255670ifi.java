package X;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.backflow.luckyfissonreflow.LuckyFissonReflowTrigger;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.deeplink.DeepLinkEnv$FromScene;
import com.ss.android.ugc.aweme.deeplink.IDeepLinkService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS203S1100000_27;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ifi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1255670ifi {
    public static final TransmitHandler LIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LuckyFissonReflowUtils_<clinit>_mHandle");
        LIZ = transmitHandler;
    }

    @JvmStatic
    public static final void LIZ(String url, final C1497405mr c1497405mr) {
        String className;
        Intrinsics.checkNotNullParameter(url, "url");
        Uri uri = Uri.parse(url);
        final String strDecode = Uri.decode(uri.getQueryParameter("target_page"));
        final String str = "";
        if (strDecode == null) {
            strDecode = "";
        }
        final String strDecode2 = Uri.decode(uri.getQueryParameter("pop_up_url"));
        if (strDecode2 == null) {
            strDecode2 = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("jumpToTarget() begin targetPage = [");
        sb.append(strDecode);
        sb.append("], popUpUrl = [");
        sb.append(strDecode2);
        sb.append("], url = [");
        sb.append(url);
        sb.append(']');
        CrashlyticsWrapper.log("LuckyFissonReflow", StringBuilderCache.release(sb));
        Intent intent = new Intent();
        intent.setData(Uri.parse(strDecode));
        IDeepLinkService iDeepLinkServiceLIZ = DeepLinkServiceImpl.LIZ();
        final Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity != null) {
            ComponentName componentName = validTopActivity.getComponentName();
            if (componentName != null && (className = componentName.getClassName()) != null) {
                str = className;
            } else if (validTopActivity != null) {
            }
            iDeepLinkServiceLIZ.deeplink(validTopActivity, intent, DeepLinkEnv$FromScene.LUCKY_FISSION_REFLOW, new IDeepLinkService.OpenResult() { // from class: X.0ifj
                @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService.OpenResult
                public final void onResult(boolean z) {
                    InterfaceC1497505ms interfaceC1497505ms = c1497405mr;
                    if (interfaceC1497505ms != null) {
                        interfaceC1497505ms.LIZ(z);
                    }
                    if (z) {
                        CrashlyticsWrapper.log("LuckyFissonReflow", "jumpToTarget() onSuccess");
                        TransmitHandler transmitHandler = C1255670ifi.LIZ;
                        final String str2 = strDecode2;
                        transmitHandler.postDelayed(new Runnable() { // from class: X.0ifk
                            public CallbackRunnable _d_p;

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.lang.Runnable
                            public final void run() {
                                String str3 = str2;
                                TransmitHandler transmitHandler2 = C1255670ifi.LIZ;
                                if (TextUtils.isEmpty(str3)) {
                                    CrashlyticsWrapper.log("LuckyFissonReflow", "openPopUp() popUpUrl is null");
                                    return;
                                }
                                CrashlyticsWrapper.log("LuckyFissonReflow", "openPopUp() begin");
                                Activity mainActivity = ActivityStack.getMainActivity();
                                if ((mainActivity instanceof FragmentActivity) && HomepageCommonService.LJII().isHomeDialogTriggerEnable((FragmentActivity) mainActivity)) {
                                    CrashlyticsWrapper.log("LuckyFissonReflow", "openPopUp() 冷起队列还没开始触发，return EnterHomeTrigger has not trigger");
                                    return;
                                }
                                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                                if (currentActivity != 0 && !currentActivity.isDestroyed() && (currentActivity instanceof LifecycleOwner)) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("openPopUp() 赋值 popUpUrl，并触发 trigger, url = [");
                                    sb2.append(str3);
                                    sb2.append("] LifecycleOwner:");
                                    sb2.append(currentActivity);
                                    CrashlyticsWrapper.log("LuckyFissonReflow", StringBuilderCache.release(sb2));
                                    if (str3 == null) {
                                        str3 = "";
                                    }
                                    C19507211Dn.LIZIZ = str3;
                                    System.currentTimeMillis();
                                    LuckyFissonReflowTrigger luckyFissonReflowTrigger = LuckyFissonReflowTrigger.LIZ;
                                    if (luckyFissonReflowTrigger != null) {
                                        PopViewManager.LIZ(luckyFissonReflowTrigger);
                                    }
                                    PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, currentActivity, (LifecycleOwner) currentActivity), luckyFissonReflowTrigger);
                                } else {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("openPopUp() activity条件不满足；activity is LifecycleOwner ? ");
                                    sb3.append(currentActivity instanceof LifecycleOwner);
                                    CrashlyticsWrapper.log("LuckyFissonReflow", StringBuilderCache.release(sb3));
                                }
                                CrashlyticsWrapper.log("LuckyFissonReflow", "openPopUp() end");
                            }
                        }, 500L);
                    } else {
                        CrashlyticsWrapper.log("LuckyFissonReflow", "jumpToTarget() onFail");
                        Activity context = validTopActivity;
                        Intrinsics.checkNotNullParameter(context, "context");
                        AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS203S1100000_27((Context) context, "网络错误，请重新尝试", 8));
                    }
                    String name = str;
                    String targetPage = strDecode;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.checkNotNullParameter(targetPage, "targetPage");
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("success", z);
                        jSONObject.put("current_page_name", name);
                        jSONObject.put("target_page_url", targetPage);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("lucky_fission_page", jSONObject, "com.ss.android.ugc.aweme.backflow.luckyfissonreflow.LuckyFissonReflowUtils", "com.ss.android.ugc.aweme.backflow.luckyfissonreflow.LuckyFissonReflowUtils", "reportCurrentPageName", "(ZLjava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
                        CrashlyticsWrapper.log("LuckyFissonReflow", "reportCurrentPageName() success = [" + z + "], name = [" + name + "], target = [" + targetPage + ']');
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bac.luc45.luc46", "rcupagna", "java/lang/Throwable", ProfileManager.VERSION);
                        CrashlyticsWrapper.log(6, "LuckyFissonReflow", "reportCurrentPageName() tr = [" + th + ']');
                    }
                }
            });
        }
        CrashlyticsWrapper.log("LuckyFissonReflow", "jumpToTarget() end ");
    }
}
