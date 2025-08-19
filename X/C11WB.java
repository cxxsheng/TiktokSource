package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.download.activity.AppInfoDialogActivity;
import com.bytedance.android.gamecp.download.activity.TTDelegateActivity;
import com.bytedance.android.gamecp.download.addownload.compliance.BitmapCache;
import com.bytedance.android.gamecp.download.addownload.compliance.ComplianceResultCache;
import com.bytedance.android.gamecp.download.addownload.compliance.OriginUrlCache;
import com.bytedance.android.gamecp.download.constants.MimeType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11WB, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11WB {
    public static final String LJFF = C11WB.class.getSimpleName();
    public SoftReference<Activity> LIZ;
    public WeakReference<Context> LIZIZ;
    public long LIZJ;
    public final Map<String, Long> LIZLLL = new HashMap();
    public final AtomicInteger LJ = new AtomicInteger(0);

    public static void LJFF(final String str) {
        C19567811aL c19567811aL = C19565611Zz.LIZ;
        final InterfaceC19564511Zo interfaceC19564511Zo = (InterfaceC19564511Zo) C19565611Zz.LIZIZ(InterfaceC19564511Zo.class);
        C19550011Tz.LJIIIIZZ().LIZ.post(new Runnable() { // from class: X.11Vn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC19564511Zo interfaceC19564511Zo2 = interfaceC19564511Zo;
                if (interfaceC19564511Zo2 != null) {
                    interfaceC19564511Zo2.LIZ(6, C11XO.LIZ(), null, str, 0);
                }
            }
        });
    }

    public static void LJ(long j) {
        String str;
        C11UL c11ul = C11MF.LIZ;
        C11XA c11xaLJFF = c11ul.LJFF(j);
        if (c11xaLJFF == null) {
            return;
        }
        C11UM c11umLIZJ = c11ul.LIZJ(c11xaLJFF.LIZ.LIZ);
        C11XA c11xaLJFF2 = c11ul.LJFF(c11xaLJFF.LIZ.LIZ);
        if (c11umLIZJ instanceof C11UI) {
            ((C11UI) c11umLIZJ).LJIILJJIL = "application/vnd.android.package-archive";
        }
        if (c11xaLJFF2 != null) {
            c11xaLJFF2.LIZ.LJIILJJIL = "application/vnd.android.package-archive";
        }
        C11UI c11ui = c11xaLJFF.LIZ;
        if (c11ui != null) {
            str = c11ui.LJIIJ;
        } else {
            str = null;
        }
        if (C11X4.LJIILIIL(c11xaLJFF).optInt("stop_download_when_url_is_market_link", 1) == 1 && !TextUtils.isEmpty(str) && C11ZS.LIZ(Uri.parse(str))) {
            C11WU.LIZJ(113, j);
            C19567811aL c19567811aL = C19565611Zz.LIZ;
            C11PA c11pa = (C11PA) C19565611Zz.LIZIZ(C11PA.class);
            String strOptString = "获取应用信息不全，暂时无法下载";
            if (c11pa != null) {
                strOptString = c11pa.getTTDownloaderAdSettings().optString("ad_lp_not_response_toast", "获取应用信息不全，暂时无法下载");
            }
            LJFF(strOptString);
            return;
        }
        C19560511Ya c19560511YaLJFF = C19550011Tz.LJIIIIZZ().LJFF(str);
        if (c19560511YaLJFF != null) {
            c19560511YaLJFF.LJIIIZ(true, true);
            return;
        }
        C11WU.LIZJ(112, j);
        C1303280juV.LIZ.getClass();
        C19555011Vx.LJFF("startDownload handler null");
    }

    public final void LIZIZ(Context context, final C11XA c11xa) {
        this.LIZIZ = new WeakReference<>(context);
        C19567811aL c19567811aL = C19565611Zz.LIZ;
        final C11WD c11wd = (C11WD) C19565611Zz.LIZIZ(C11WD.class);
        if (c11wd == null) {
            C1303280juV.LIZ.getClass();
            C19555011Vx.LJ(true, true, "未获取到网络能力");
            C11PA c11pa = (C11PA) C19565611Zz.LIZIZ(C11PA.class);
            String strOptString = "获取应用信息不全，暂时无法下载";
            if (c11pa != null) {
                strOptString = c11pa.getTTDownloaderAdSettings().optString("ad_lp_not_response_toast", "获取应用信息不全，暂时无法下载");
            }
            LJFF(strOptString);
            return;
        }
        C11PA c11pa2 = (C11PA) C19565611Zz.LIZIZ(C11PA.class);
        long jOptLong = 500;
        if (c11pa2 != null) {
            jOptLong = c11pa2.getTTDownloaderAdSettings().optLong("intercept_mistake_click", 500L);
        }
        if (System.currentTimeMillis() - this.LIZJ < jOptLong) {
            C11WU.LIZLLL(205, c11xa.LIZ.LIZ);
            return;
        }
        this.LIZJ = System.currentTimeMillis();
        ((HashMap) this.LIZLLL).put(c11xa.LIZ.LJIIJ, Long.valueOf(System.currentTimeMillis()));
        C11L7.LIZ.LIZJ(new Runnable() { // from class: X.11W6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String str;
                C11WB c11wb = this.c;
                C11XA c11xa2 = c11xa;
                c11wb.getClass();
                StringBuilder sb = StringBuilderCache.get();
                if (c11wb.LJ.get() < 3) {
                    str = "https://apps.bytesfield.com";
                } else {
                    str = "https://apps.bytesfield-b.com";
                }
                sb.append(str);
                sb.append("/customer/api/app/uniform");
                String strRelease = StringBuilderCache.release(sb);
                C11WB c11wb2 = this.c;
                C11XA c11xa3 = c11xa;
                c11wb2.getClass();
                JSONObject jSONObject = new JSONObject();
                C19567811aL c19567811aL2 = C19565611Zz.LIZ;
                InterfaceC19555211Vz interfaceC19555211Vz = (InterfaceC19555211Vz) C19565611Zz.LIZIZ(InterfaceC19555211Vz.class);
                if (interfaceC19555211Vz != null && interfaceC19555211Vz.getAppUserInfo() != null) {
                    interfaceC19555211Vz.getAppUserInfo();
                }
                try {
                    String originUrl = OriginUrlCache.getInstance().getOriginUrl(c11xa3.LIZ.LJIIJ);
                    if (TextUtils.isEmpty(originUrl)) {
                        originUrl = c11xa3.LIZ.LJIIJ;
                    }
                    jSONObject.put("download_url", originUrl);
                    jSONObject.put(Constants.PACKAGE_NAME, c11xa3.LIZ.LJFF);
                    jSONObject.put("call_scene", c11xa3.LIZ.LJJIJIL);
                    jSONObject.put("id", String.valueOf(c11xa3.LIZ.LIZ));
                    jSONObject.put("compliance_data", c11xa3.LIZ.getComplianceData());
                    C11UK c11uk = c11xa3.LIZ.LJII;
                    if (c11uk != null) {
                        if (TextUtils.isEmpty(c11uk.LIZIZ)) {
                            C1303280juV.LIZ.getClass();
                            C19555011Vx.LJ(true, true, "web_url is null");
                            C11WU.LIZLLL(202, c11xa3.LIZ.LIZ);
                        }
                        jSONObject.put("web_url", c11xa3.LIZ.LJII.LIZIZ);
                    } else {
                        C1303280juV.LIZ.getClass();
                        C19555011Vx.LJ(true, true, "deeplink is null");
                        C11WU.LIZLLL(201, c11xa3.LIZ.LIZ);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.com6.AdLpComplianceManager", "getRequestBody", "java/lang/Exception", ProfileManager.VERSION);
                    C11WU.LIZJ(101, c11xa3.LIZ.LIZ);
                }
                c11wb.LIZ(c11xa2, strRelease, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes(), c11wd);
            }
        }, false);
    }

    public final void LIZ(C11XA c11xa, String str, byte[] bArr, C11WD c11wd) {
        c11wd.LIZ(new C11WE(this, c11xa, str, bArr, c11wd));
    }

    public final boolean LIZJ(Context context, C11UI c11ui, C11XE c11xe, C11WT c11wt) {
        this.LIZIZ = new WeakReference<>(context);
        if (c11ui == null || c11xe == null) {
            return false;
        }
        if (TextUtils.isEmpty(c11ui.getComplianceData()) && !c11ui.LIZJ && c11ui.LJJIJIL <= 0) {
            return false;
        }
        boolean zLIZJ = C11UP.LIZJ(c11ui.LJIIJ);
        String str = LJFF;
        if (!zLIZJ && c11ui.LJIILJJIL != null && C11X4.LJIIL(c11ui).optInt("not_apk_should_request") == 0) {
            Iterator<String> it = MimeType.NOT_APK_TYPE.iterator();
            while (it.hasNext()) {
                try {
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.com6.AdLpComplianceManager", "shouldRequestComplianceInfo", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("判断是否是apk失败:");
                    sb.append(e.getMessage());
                    C11W1.LJFF(str, "shouldRequestComplianceInfo", StringBuilderCache.release(sb));
                }
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(it.next()).matcher(c11ui.LJIILJJIL).matches()) {
                    return false;
                }
            }
        }
        if (C11YZ.LJ(c11xe, c11wt)) {
            return true;
        }
        if (c11wt.LIZJ == 1 && C11X4.LJIIL(c11ui).optInt("ad_lp_should_request_info", 1) == 0) {
            C11W1.LJ(str, "shouldRequestComplianceInfo", "形式合规，且请求合规信息开关关闭，豁免不出六要素弹窗");
            return false;
        }
        return c11xe.LJII;
    }

    public final void LIZLLL(JSONObject jSONObject, C11UM c11um, DownloadInfo downloadInfo, int i) {
        long resultId = ComplianceResultCache.getResultId(c11um.getDownloadUrl());
        BitmapCache.getInstance().loadBitmap(resultId, c11um.getId(), c11um.getAppIcon());
        WeakReference<Context> weakReference = this.LIZIZ;
        int status = 0;
        if (weakReference != null) {
            Context contextLIZ = weakReference.get();
            long id = c11um.getId();
            if (downloadInfo != null) {
                status = downloadInfo.getStatus();
            }
            if (contextLIZ != null || (contextLIZ = C11XO.LIZ()) != null) {
                Intent intent = new Intent(contextLIZ, (Class<?>) AppInfoDialogActivity.class);
                if (!(contextLIZ instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                intent.putExtra("type", 14);
                intent.putExtra("app_pkg_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                intent.putExtra("feed_compliance_cid", id);
                intent.putExtra("app_info_id", resultId);
                intent.putExtra("app_download_status", status);
                intent.putExtra("app_show_compliance_dialog_scene", i);
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(contextLIZ, intent);
                return;
            }
            return;
        }
        long id2 = c11um.getId();
        if (downloadInfo != null) {
            status = downloadInfo.getStatus();
        }
        Intent intent2 = new Intent(C11XO.LIZ(), (Class<?>) TTDelegateActivity.class);
        intent2.setFlags(335544320);
        intent2.putExtra("type", 14);
        intent2.putExtra("app_pkg_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        intent2.putExtra("feed_compliance_cid", id2);
        intent2.putExtra("app_info_id", resultId);
        intent2.putExtra("app_download_status", status);
        intent2.putExtra("app_show_compliance_dialog_scene", i);
        if (C11XO.LIZ() == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(C11XO.LIZ(), intent2);
    }
}
