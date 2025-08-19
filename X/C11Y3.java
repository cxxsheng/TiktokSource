package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.gamecp.download.event.AdEventHandler;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11Y3, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11Y3 {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new BroadcastReceiver() { // from class: X.11ah
            public final String LIZ = "MiuiMarketDownloadReceiver";
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(context, intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(Context context, Intent intent) throws JSONException {
                Integer numValueOf;
                final String string;
                C11XA c11xaLJIIIIZZ;
                JSONObject jSONObjectOptJSONObject;
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                if (context != null && intent != null && TextUtils.equals(intent.getAction(), "com.xiaomi.market.DIRECT_MAIL_STATUS")) {
                    Bundle extras = intent.getExtras();
                    JSONObject tTDownloaderAdSettings = null;
                    if (extras != null) {
                        numValueOf = Integer.valueOf(extras.getInt("statusCode"));
                        string = extras.getString("packageName");
                    } else {
                        numValueOf = null;
                        string = null;
                    }
                    String str = this.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("接收到小米商店的广播,包名为");
                    sb.append(string);
                    sb.append(",对应的转化状态为");
                    sb.append(numValueOf);
                    C11W1.LJ(str, "onReceive", StringBuilderCache.release(sb));
                    if (string != null && numValueOf != null) {
                        numValueOf.intValue();
                        if (!TextUtils.isEmpty(string)) {
                            c11xaLJIIIIZZ = C11MF.LIZ.LJIIIIZZ(string);
                        } else {
                            c11xaLJIIIIZZ = null;
                        }
                        if (numValueOf.intValue() != 1001 && numValueOf.intValue() != 1004 && numValueOf.intValue() != 1005) {
                            if (numValueOf.intValue() == 3001) {
                                C11W1.LJ(this.LIZ, "handleMiuiBroadcast", "用户在商店内开始下载");
                                AdEventHandler adEventHandler = C19531211Mt.LIZ;
                                JSONObject jSONObjectLIZIZ = LIZIZ(numValueOf.intValue(), c11xaLJIIIIZZ, string);
                                adEventHandler.getClass();
                                AdEventHandler.LJIILLIIL(c11xaLJIIIIZZ, "bdal_miui_market_download_start", jSONObjectLIZIZ);
                                return;
                            }
                            if (numValueOf.intValue() == 3002) {
                                C11W1.LJ(this.LIZ, "handleMiuiBroadcast", "当前任务下载完成");
                                AdEventHandler adEventHandler2 = C19531211Mt.LIZ;
                                JSONObject jSONObjectLIZIZ2 = LIZIZ(numValueOf.intValue(), c11xaLJIIIIZZ, string);
                                adEventHandler2.getClass();
                                AdEventHandler.LJIILLIIL(c11xaLJIIIIZZ, "bdal_miui_market_download_finish", jSONObjectLIZIZ2);
                                return;
                            }
                            if (numValueOf.intValue() == 3008) {
                                C11W1.LJ(this.LIZ, "handleMiuiBroadcast", "当前任务安装完成");
                                AdEventHandler adEventHandler3 = C19531211Mt.LIZ;
                                JSONObject jSONObjectLIZIZ3 = LIZIZ(numValueOf.intValue(), c11xaLJIIIIZZ, string);
                                adEventHandler3.getClass();
                                AdEventHandler.LJIILLIIL(c11xaLJIIIIZZ, "bdal_miui_market_install_finish", jSONObjectLIZIZ3);
                                C11PA c11pa = (C11PA) C19565611Zz.LIZIZ(C11PA.class);
                                if (c11pa != null) {
                                    tTDownloaderAdSettings = c11pa.getTTDownloaderAdSettings();
                                }
                                if (c11xaLJIIIIZZ == null || c11xaLJIIIIZZ.LJIJ.get() || tTDownloaderAdSettings == null || (jSONObjectOptJSONObject = tTDownloaderAdSettings.optJSONObject("ad")) == null || jSONObjectOptJSONObject.optInt("enable_send_install_finish_by_miui_market_broadcast", 0) != 1) {
                                    return;
                                }
                                C11L7.LIZ.LIZJ(new Runnable() { // from class: X.11WP
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C11X9.LJIILIIL().LJIILL(string, 4);
                                    }
                                }, false);
                                return;
                            }
                            if (numValueOf.intValue() == 5001) {
                                C11W1.LJ(this.LIZ, "handleMiuiBroadcast", "用户在商店详情页内调起了应用");
                                AdEventHandler adEventHandler4 = C19531211Mt.LIZ;
                                JSONObject jSONObjectLIZIZ4 = LIZIZ(numValueOf.intValue(), c11xaLJIIIIZZ, string);
                                adEventHandler4.getClass();
                                AdEventHandler.LJIILLIIL(c11xaLJIIIIZZ, "bdal_miui_market_deeplink_success", jSONObjectLIZIZ4);
                                return;
                            }
                            String str2 = this.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("返回预期之外的状态码数据");
                            sb2.append(numValueOf);
                            sb2.append("，不进行处理");
                            C11W1.LJFF(str2, "handleMiuiBroadcast", StringBuilderCache.release(sb2));
                            return;
                        }
                        C11W1.LJ(this.LIZ, "handleMiuiBroadcast", "前置检查失败，未能成功开始下载");
                        AdEventHandler adEventHandler5 = C19531211Mt.LIZ;
                        JSONObject jSONObjectLIZIZ5 = LIZIZ(numValueOf.intValue(), c11xaLJIIIIZZ, string);
                        adEventHandler5.getClass();
                        AdEventHandler.LJIILLIIL(c11xaLJIIIIZZ, "bdal_miui_market_check_failed", jSONObjectLIZIZ5);
                    }
                }
            }

            public static JSONObject LIZIZ(int i, C11XA c11xa, String str) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("miui_market_download_status_code", Integer.valueOf(i));
                jSONObject.putOpt("miui_market_download_real_package_name", str);
                if (c11xa == null) {
                    jSONObject.putOpt("miui_market_package_name_error_sign", 1);
                }
                return jSONObject;
            }
        };
    }
}
