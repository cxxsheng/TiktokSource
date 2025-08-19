package X;

import Y.AObjectS303S0100000_12;
import Y.ARunnableS147S0000000_10;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.network.NetworkCommonParams;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.monitor.cloudmessage.CloudMessageManager;
import com.monitor.cloudmessage.callback.IAlogConsumer;
import com.monitor.cloudmessage.entity.ConsumerResult;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.cloudcontrol.model.TemplateModel;
import com.ss.android.ugc.aweme.cloudcontrol.model.TemplateResponse;
import com.ss.android.ugc.aweme.services.IExternalService;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0HRp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445340HRp implements C0HS7 {
    public static volatile C445340HRp LIZ;

    @Override // X.C0HS7
    public final void LIZ() {
        HashMap<String, String> map = new HashMap<>();
        NetworkCommonParams.LIZ("/monitor/collect/c/cloudcontrol/file", "mon.snssdk.com", map, false);
        CloudMessageManager.getInstance().LIZLLL = map;
    }

    public C445340HRp() {
        CloudMessageManager.LIZIZ(ApplicationHolder.getApplication());
        CloudMessageManager cloudMessageManager = CloudMessageManager.getInstance();
        CloudMessageManager.LJIILLIIL = AccountProxyService.userService().getCurUserId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C0HLC.LIZ().getAbsolutePath());
        sb.append("/dump.xzip");
        CloudMessageManager.LJIIZILJ = StringBuilderCache.release(sb);
        cloudMessageManager.getClass();
        cloudMessageManager.LJ = new WeakReference<>(this);
        C0HS4 c0hs4 = new C0HS4();
        if (CloudMessageManager.LJIILL) {
            CloudMessageManager.getInstance().LIZJ(c0hs4);
        } else {
            CloudMessageManager.LJIIJ = c0hs4;
        }
        C445440HRz c445440HRz = new C445440HRz();
        if (CloudMessageManager.LJIILL) {
            CloudMessageManager.getInstance().LJFF(c445440HRz);
        } else {
            CloudMessageManager.LJIIIZ = c445440HRz;
        }
        C0HS0 c0hs0 = new C0HS0();
        if (CloudMessageManager.LJIILL) {
            CloudMessageManager.getInstance().LJI(c0hs0);
        } else {
            CloudMessageManager.LJIIIIZZ = c0hs0;
        }
        C0HS5 c0hs5 = new C0HS5();
        if (CloudMessageManager.LJIILL) {
            CloudMessageManager.getInstance().LJII(c0hs5);
        } else {
            CloudMessageManager.LJIILIIL = c0hs5;
        }
        CloudMessageManager.setAlogConsumerSafely(new IAlogConsumer() { // from class: X.0HRy
            public List<String> LIZ;

            @Override // com.monitor.cloudmessage.callback.IConsumerResultCallback
            public final ConsumerResult getConsumerResult() {
                boolean z;
                String str;
                HashMap<String, String> lastFetchErrorInfo;
                List<String> list = this.LIZ;
                if (list != null && list.size() > 0) {
                    z = true;
                    str = "";
                    lastFetchErrorInfo = null;
                } else {
                    z = false;
                    str = "alog file not get";
                    lastFetchErrorInfo = ALog.getLastFetchErrorInfo();
                }
                return ConsumerResult.build(z, str, lastFetchErrorInfo);
            }

            @Override // com.monitor.cloudmessage.callback.IAlogConsumer
            public final List<String> handleAlogData(long j, long j2, JSONObject jSONObject) {
                if (j < j2) {
                    ALog.syncFlush();
                    this.LIZ = ALog.getALogFiles(j, j2);
                }
                return this.LIZ;
            }
        });
        C0HSK c0hsk = new C0HSK();
        ((ArrayList) c0hsk.LIZ.LIZIZ).add(new C0HSO() { // from class: X.0HSL
            @Override // X.C0HSO
            public final boolean LIZIZ(TemplateModel templateModel) {
                if (templateModel.getOp() == 5) {
                    return true;
                }
                return false;
            }

            @Override // X.C0HSO
            public final TemplateResponse LIZ(TemplateModel templateModel) {
                C2231691CGe.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                TemplateResponse templateResponse = new TemplateResponse();
                templateResponse.code = 1;
                templateResponse.message = "success";
                return templateResponse;
            }
        });
        ((ArrayList) c0hsk.LIZ.LIZIZ).add(new C0HSO() { // from class: X.0HSP
            @Override // X.C0HSO
            public final boolean LIZIZ(TemplateModel templateModel) {
                if (templateModel.getOp() == 3) {
                    return true;
                }
                return false;
            }

            @Override // X.C0HSO
            public final TemplateResponse LIZ(TemplateModel templateModel) {
                try {
                    JSONObject jSONObject = new JSONObject(templateModel.getData());
                    final String strOptString = jSONObject.optString("message", "");
                    final String strOptString2 = jSONObject.optString("url", "");
                    int iOptInt = jSONObject.optInt("version");
                    double dOptDouble = jSONObject.optDouble("timelimit");
                    if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2) && iOptInt != AppContextManager.INSTANCE.getUpdateVersionCode() && dOptDouble > 0.0d) {
                        if (!AppMonitor.INSTANCE.isAppBackground()) {
                            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0Vru
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final String str = strOptString2;
                                    String str2 = strOptString;
                                    final Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: X.0HFA
                                        @Override // android.content.DialogInterface.OnClickListener
                                        public final void onClick(DialogInterface dialogInterface, int i) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity, new Intent("android.intent.action.VIEW", Uri.parse(str)));
                                        }
                                    };
                                    AlertDialog.Builder builder = new AlertDialog.Builder(currentActivity);
                                    builder.setTitle(R.string.__res_0x7f11b52d);
                                    builder.setMessage(str2);
                                    builder.setPositiveButton(R.string.__res_0x7f114fd2, onClickListener);
                                    builder.setNegativeButton(R.string.__res_0x7f110cca, (DialogInterface.OnClickListener) null);
                                    builder.show();
                                }
                            });
                            C0HSR.LIZIZ = Boolean.TRUE;
                        } else {
                            C0HSR.LIZIZ = Boolean.FALSE;
                        }
                        long jCurrentTimeMillis = (long) ((dOptDouble * 3600.0d * 1000.0d) + System.currentTimeMillis());
                        if (strOptString != null && strOptString2 != null) {
                            C0HSR.LIZ.edit().putString("message", strOptString).putString("uri", strOptString2).putInt("version", iOptInt).putLong("time-end", jCurrentTimeMillis).apply();
                        }
                    }
                    return TemplateResponse.builder(1, "success");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo13.tem4.im.hoo9", "h", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return TemplateResponse.builder(0, Log.getStackTraceString(e));
                }
            }
        });
        ((ArrayList) c0hsk.LIZ.LIZIZ).add(new C0HSO() { // from class: X.0HSN
            @Override // X.C0HSO
            public final boolean LIZIZ(TemplateModel templateModel) {
                if (templateModel.getOp() == 6) {
                    return true;
                }
                return false;
            }

            @Override // X.C0HSO
            public final TemplateResponse LIZ(TemplateModel templateModel) {
                new TemplateResponse();
                try {
                    if (!AppMonitor.INSTANCE.isAppBackground()) {
                        ThreadUtils.runOnUiThread(new ARunnableS147S0000000_10(12));
                    }
                    return TemplateResponse.builder(1, "success");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo13.tem4.im.tes14", "h", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return TemplateResponse.builder(0, Log.getStackTraceString(e));
                }
            }
        });
        ((ArrayList) c0hsk.LIZ.LIZIZ).add(new C0HSO() { // from class: X.0HSQ
            @Override // X.C0HSO
            public final boolean LIZIZ(TemplateModel templateModel) {
                if (templateModel.getOp() == 12) {
                    return true;
                }
                return false;
            }

            @Override // X.C0HSO
            public final TemplateResponse LIZ(TemplateModel templateModel) {
                try {
                    IExternalService.Companion.runOnReady(new AObjectS303S0100000_12(new JSONObject(templateModel.getData()), 29));
                    return TemplateResponse.builder(1, "success");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo13.tem4.im.ves2", "h", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return TemplateResponse.builder(0, Log.getStackTraceString(e));
                }
            }
        });
        if (CloudMessageManager.LJIILL) {
            CloudMessageManager.getInstance().LJIIIIZZ(c0hsk);
        } else {
            CloudMessageManager.LJIILJJIL = c0hsk;
        }
    }
}
