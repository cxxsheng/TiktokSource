package X;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: X.11V0, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11V0 {
    public static final String LJFF = C11V0.class.getSimpleName();
    public volatile DownloadInfo LIZ;
    public volatile DownloadInfo LIZIZ;
    public volatile boolean LIZJ;
    public final ConcurrentHashMap<String, String> LIZLLL = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, String> LJ = new ConcurrentHashMap<>();

    public final void LIZIZ(C11XA c11xa) {
        String strValueOf = String.valueOf(c11xa.LIZ.LIZ);
        if (!this.LIZLLL.isEmpty() && this.LIZLLL.containsKey(strValueOf)) {
            String str = LJFF;
            C11W1.LJ(str, "removeUnFinishedRetainTimeStamp", "---执行删除操作---");
            this.LIZLLL.remove(strValueOf);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(this.LIZLLL));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("---进行删除未下载完成记录操作后的整体记录");
            sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            C11W1.LJ(str, "removeUnFinishedRetainTimeStamp", StringBuilderCache.release(sb));
            C11L7.LIZ.LIZLLL(new C11L9("unfinished_push_retain_models_timestamp", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString), false);
        }
    }

    public final void LIZJ(C11XA c11xa) {
        String strValueOf = String.valueOf(c11xa.LIZ.LIZ);
        if (!this.LJ.isEmpty() && this.LJ.containsKey(strValueOf)) {
            String str = LJFF;
            C11W1.LJ(str, "removeUnInstalledRetainTimeStamp", "---执行删除操作---");
            this.LJ.remove(strValueOf);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(this.LJ));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("---进行删除未安装完成记录操作后的整体记录");
            sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            C11W1.LJ(str, "removeUnInstalledRetainTimeStamp", StringBuilderCache.release(sb));
            C11L7.LIZ.LIZLLL(new C11L9("uninstalled_push_retain_models_timestamp", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString), false);
        }
    }

    public final void LIZ(final C11UM c11um, final DownloadInfo downloadInfo, final boolean z) {
        if (C11X4.LJIIL(c11um).optInt("unfinished_retain_with_push", 0) == 0) {
            return;
        }
        long jOptLong = C11X4.LJIIL(c11um).optLong("unfinished_push_delay_time", Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
        if (C11X4.LJIIL(c11um).optInt("whether_unfinished_retain_push_per_download_record", 0) == 1) {
            String str = LJFF;
            C11W1.LJ(str, "delayNotifyResumeDownload", "---走入每天每个下载任务可以弹一次push的逻辑");
            final long jLJIJI = C11ZL.LJIJI();
            C11W1.LJ(str, "delayNotifyResumeDownloadPerRecord", "---开始正式以下载任务维度，检测暂停行为---");
            final C11XA c11xaLJI = C11MF.LIZ.LJI(downloadInfo);
            if (c11xaLJI != null && downloadInfo != null) {
                if (c11xaLJI.LJJJJJ) {
                    C11W1.LJ(str, "delayNotifyResumeDownloadPerRecord", "---正在延时检测中，检测结束---");
                    return;
                }
                if (c11xaLJI.LJJJJJL != jLJIJI && c11xaLJI.LJJJJL != jLJIJI) {
                    c11xaLJI.LJJJJJ = true;
                    String strValueOf = String.valueOf(c11xaLJI.LIZ.LIZ);
                    if (!this.LIZLLL.containsKey(strValueOf)) {
                        C11W1.LJ(str, "saveUnFinishedRetainTimeStamp", "---执行添加操作---");
                        this.LIZLLL.put(strValueOf, String.valueOf(System.currentTimeMillis()));
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(this.LIZLLL));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("---进行添加未下载完成记录操作后的整体记录");
                        sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        C11W1.LJ(str, "saveUnFinishedRetainTimeStamp", StringBuilderCache.release(sb));
                        C11L7.LIZ.LIZLLL(new C11L9("unfinished_push_retain_models_timestamp", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString), false);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("延时检测时间为:");
                    sb2.append(jOptLong);
                    C11W1.LJ(str, "delayNotifyResumeDownloadPerRecord", StringBuilderCache.release(sb2));
                    C11L7.LIZ.LJ(new Runnable() { // from class: X.11V1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            c11xaLJI.LJJJJJ = false;
                            JSONObject jSONObject = C11XO.LIZ;
                            C11V0 c11v0 = this.f;
                            DownloadInfo downloadInfo2 = downloadInfo;
                            c11v0.getClass();
                            if (downloadInfo2 != null && downloadInfo2.getStatus() == -2) {
                                new JSONObject();
                                C11XA c11xa = c11xaLJI;
                                long j = c11xa.LJJJJJL;
                                long j2 = jLJIJI;
                                if (j != j2) {
                                    c11xa.LJJJJJL = j2;
                                    if (TextUtils.isEmpty(c11um.getAppIcon())) {
                                        C11W1.LJ(C11V0.LJFF, "delayNotifyResumeDownloadPerRecord", "---model内传入的appIcon为空---");
                                    }
                                    boolean z2 = z;
                                    C11L4.LIZ.LIZJ(c11xaLJI);
                                    return;
                                }
                                return;
                            }
                            this.f.LIZIZ(c11xaLJI);
                        }
                    }, jOptLong);
                    return;
                }
                C11W1.LJ(str, "delayNotifyResumeDownloadPerRecord", "---当前任务当天已经发过push了(未下载完成和未安装完成都算)，不能再发了---");
                return;
            }
            C11W1.LJ(str, "delayNotifyResumeDownloadPerRecord", "---无法获取NativeDownloadModel / downloadInfo，缺少关键数据，检测结束---");
            return;
        }
        final C19552511Uy c19552511Uy = new C19552511Uy(this, c11um, downloadInfo, z, jOptLong);
        if (this.LIZJ) {
            c19552511Uy.LIZ();
        }
        JSONObject jSONObjectLJIIIZ = C11X4.LJIIIZ();
        if (jSONObjectLJIIIZ.optInt("unfinished_retain_with_push") == 1 || jSONObjectLJIIIZ.optInt("uninstalled_retain_with_push") == 1) {
            C11L7.LIZ.LIZLLL(new Runnable() { // from class: X.11Uw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws NumberFormatException {
                    String strValueOf2 = String.valueOf(C11ZL.LJIJI());
                    if (TextUtils.isEmpty(strValueOf2)) {
                        return;
                    }
                    String str2 = C11V0.LJFF;
                    C11W1.LJ(str2, "recoverUnFinishedRetainRecord", "正式开始恢复天维度频控策略的记录");
                    SharedPreferences sharedPreferencesLIZIZ = C11L3.LIZIZ("sp_game_download_retain");
                    String string = sharedPreferencesLIZIZ.getString("unfinished_pushed_update_time", "0");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("主观未下载完成任务时间记录:");
                    sb3.append(string);
                    C11W1.LJ(str2, "recoverUnFinishedRetainRecord", StringBuilderCache.release(sb3));
                    if (strValueOf2.equals(string)) {
                        int i = Integer.parseInt(sharedPreferencesLIZIZ.getString("uninstalled_pushed_id", "0"));
                        if (i == 0) {
                            C11W1.LJ(str2, "recoverUnFinishedRetainRecord", "主观暂停,恢复数据,downloadId为0");
                        }
                        this.b.LIZ = Downloader.getInstance(C11XO.LIZ()).getDownloadInfo(i);
                        if (this.b.LIZ == null) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("主观暂停,恢复数据,用downloadId:");
                            sb4.append(i);
                            sb4.append("获取downloadInfo为空");
                            C11W1.LJ(str2, "recoverUnFinishedRetainRecord", StringBuilderCache.release(sb4));
                        } else {
                            C11W1.LJ(str2, "recoverUnFinishedRetainRecord", "主观暂停，为unfinishedModelPushedInToday注入了DownloadInfo信息");
                        }
                    }
                    String string2 = sharedPreferencesLIZIZ.getString("unfinished_non_subjective_unfinished_pushed_update_time", "0");
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("非主观未下载完成任务时间记录");
                    sb5.append(string2);
                    C11W1.LJ(str2, "recoverUnFinishedRetainRecord", StringBuilderCache.release(sb5));
                    if (strValueOf2.equals(string2)) {
                        int i2 = Integer.parseInt(sharedPreferencesLIZIZ.getString("unfinished_non_subjective_unfinished_pushed_id", "0"));
                        if (i2 == 0) {
                            C11W1.LJ(str2, "recoverUnFinishedRetainRecord", "非主观暂停,恢复数据,downloadId为0");
                        }
                        this.b.LIZIZ = Downloader.getInstance(C11XO.LIZ()).getDownloadInfo(i2);
                        if (this.b.LIZIZ == null) {
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("非主观暂停,恢复数据,用downloadId:");
                            sb6.append(i2);
                            sb6.append("获取downloadInfo为空");
                            C11W1.LJ(str2, "recoverUnFinishedRetainRecord", StringBuilderCache.release(sb6));
                        } else {
                            C11W1.LJ(str2, "recoverUnFinishedRetainRecord", "非主观暂停，为nonSubjectiveUnfinishedModelPushedInToday注入了DownloadInfo信息");
                        }
                    }
                    if (strValueOf2.equals(sharedPreferencesLIZIZ.getString("unfinished_pop_up_update_time", "0"))) {
                        int i3 = Integer.parseInt(sharedPreferencesLIZIZ.getString("unfinished_pop_up_id", "0"));
                        C11V0 c11v0 = this.b;
                        Downloader.getInstance(C11XO.LIZ()).getDownloadInfo(i3);
                        c11v0.getClass();
                    }
                    this.b.LIZJ = true;
                    ((C19552511Uy) c19552511Uy).LIZ();
                }
            }, false);
        }
    }
}
