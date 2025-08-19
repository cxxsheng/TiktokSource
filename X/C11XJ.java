package X;

import android.content.Context;
import android.os.Build;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;

/* renamed from: X.11XJ, reason: invalid class name */
/* loaded from: classes35.dex */
public class C11XJ implements C11Y4 {
    public final /* synthetic */ C11XA LIZ;
    public final /* synthetic */ String LIZIZ;

    public final void LIZ(boolean z) {
        String str = C11X9.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appBackForeground->");
        sb.append(z);
        Logger.d(str, StringBuilderCache.release(sb));
        if (z) {
            C11XA c11xa = this.LIZ;
            int i = C19530111Mi.LIZ;
            if (C11X4.LJIILIIL(c11xa).optInt("app_link_opt_invoke_switch") == 1 && this.LIZ.LJIIZILJ.compareAndSet(false, true)) {
                C11W1.LJ(str, "onAppInstalled", "安装完成自动调起命中调起融合实验");
                C11ZO c11zo = C19559211Xn.LIZ;
                C11XA c11xa2 = this.LIZ;
                String str2 = this.LIZIZ;
                Context contextLIZ = C11XO.LIZ();
                c11zo.getClass();
                if (C11ZO.LIZLLL(c11xa2, 4, str2, contextLIZ)) {
                    return;
                }
            }
            if (C11X4.LJIILIIL(this.LIZ).optInt("app_link_opt_dialog_switch") == 1 && this.LIZ.LJJIIZ == 4) {
                C11WH c11whLIZ = C11WH.LIZ();
                C11XA c11xa3 = this.LIZ;
                c11whLIZ.getClass();
                C11WH.LIZJ(c11xa3);
                return;
            }
            return;
        }
        if ((Build.VERSION.SDK_INT >= 29 && DownloadSetting.obtainGlobal().optBugFix("not_auto_deeplink_above_androidq", true)) || !this.LIZ.LJIIZILJ.compareAndSet(false, true)) {
            return;
        }
        C11W1.LJ(str, "onAppInstalled", "安装完成自动调起命中调起融合实验");
        C11ZO c11zo2 = C19559211Xn.LIZ;
        C11XA c11xa4 = this.LIZ;
        String str3 = this.LIZIZ;
        Context contextLIZ2 = C11XO.LIZ();
        c11zo2.getClass();
        if (C11ZO.LIZLLL(c11xa4, 4, str3, contextLIZ2) || this.LIZ.LJJIIZ != 4) {
            return;
        }
        C11WH c11whLIZ2 = C11WH.LIZ();
        C11XA c11xa5 = this.LIZ;
        c11whLIZ2.getClass();
        C11WH.LIZJ(c11xa5);
    }

    public C11XJ(C11XA c11xa, String str) {
        this.LIZ = c11xa;
        this.LIZIZ = str;
    }
}
