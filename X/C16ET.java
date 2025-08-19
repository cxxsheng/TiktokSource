package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.OpenResultCallback;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16ET, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16ET {
    public WeakReference<Context> LIZ = new WeakReference<>(null);
    public String LIZIZ = "";
    public final Intent LIZJ = new Intent();
    public final Intent LIZLLL = new Intent();
    public String LJ = "default";
    public String LJFF = "default";
    public OpenResultCallback LJI;
    public Bundle LJII;

    public final void LIZ() {
        if (!this.LIZJ.hasExtra("route_cid")) {
            Intent intent = this.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMRoute_");
            sb.append(this.LJFF);
            sb.append('_');
            sb.append(this.LJ);
            intent.putExtra("route_cid", StringBuilderCache.release(sb));
        }
    }

    public final void LIZJ() {
        Activity activity;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start open deeplink sourceType ");
        sb.append(this.LJ);
        IMLog.LIZ(StringBuilderCache.release(sb));
        try {
            C0LKL c0lkl = C0LKL.LIZ;
            String str = this.LIZIZ;
            c0lkl.getClass();
            if (C0LKL.LIZJ(str) && !C0LKL.LIZ(this.LIZIZ, this.LJ)) {
                this.LIZLLL.putExtra("need_sec_link", true);
                this.LIZLLL.putExtra("sec_link_scene", "im");
                this.LIZLLL.putExtra("need_detect_2_jump", true);
                this.LIZLLL.putExtra("safeTemplate", true);
            }
            LIZ();
            String string = this.LIZIZ;
            if (string != null) {
                if (C0LKL.LIZJ(string)) {
                    if (string.length() != 0) {
                        string = Uri.parse(string).buildUpon().appendQueryParameter("sqr_id", "im").toString();
                    }
                } else {
                    Intent intent = this.LIZJ;
                    if (intent != null) {
                        intent.putExtra("sqr_id", "im");
                    }
                }
                String strLIZLLL = C0LKL.LIZLLL(this.LIZJ, string);
                if (strLIZLLL != null && strLIZLLL.length() != 0) {
                    this.LIZLLL.setData(Uri.parse(strLIZLLL));
                } else {
                    this.LIZLLL.setData(Uri.parse(string));
                }
            }
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (!platformAbility.getSecurity().LIZ(this.LIZIZ, this.LJ)) {
                return;
            }
            Context context = this.LIZ.get();
            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                platformAbility.getUg().LJIIJ(activity, this.LIZLLL);
            }
            C1496305mg.LIZ(this.LIZIZ, this.LJ, this.LJFF, "success");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("finish open deeplink sourceType ");
            sb2.append(this.LJ);
            IMLog.LIZ(StringBuilderCache.release(sb2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.dee.imr5", "opbdeelin", "java/lang/Throwable", ProfileManager.VERSION);
            String stackTraceString = Log.getStackTraceString(th);
            Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
            C1496305mg.LIZ(this.LIZIZ, this.LJ, this.LJFF, stackTraceString);
            IMLog.LIZJ(stackTraceString);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("打开deeplink异常 \n ");
            sb3.append(stackTraceString);
            C559630LqQ.LJFF(StringBuilderCache.release(sb3), false, false, false, 14);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            Method dump skipped, instructions count: 811
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C16ET.LIZIZ():void");
    }

    public final void LIZLLL(Bundle bundle) {
        if (bundle != null) {
            this.LIZJ.putExtras(bundle);
        }
    }

    public final void LJ(String str, String str2) {
        this.LIZJ.putExtra(str, str2);
    }
}
