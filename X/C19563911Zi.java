package X;

import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.android.gamecp.download.activity.TTDelegateActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.appdownloader.AppDownloadUtils;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.11Zi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19563911Zi implements InterfaceC19564111Zk {
    public final WeakReference<Activity> LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ TTDelegateActivity LIZJ;

    public C19563911Zi(TTDelegateActivity tTDelegateActivity, String str) {
        this.LIZJ = tTDelegateActivity;
        this.LIZIZ = str;
        this.LIZ = new WeakReference<>(this.LIZJ);
    }

    public final void LIZ(boolean z, List list) {
        InterfaceC19563811Zh interfaceC19563811ZhRemove;
        InterfaceC19563811Zh interfaceC19563811ZhRemove2;
        if (z) {
            C11W1.LJ("TTDelegateActivity", "requestPermissionInner", "申请的权限全部通过");
            String str = this.LIZIZ;
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str) && (interfaceC19563811ZhRemove2 = C11ZP.LIZ.remove(str)) != null) {
                interfaceC19563811ZhRemove2.onGranted();
            }
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append("权限申请被拒绝");
                C11W1.LJ("TTDelegateActivity", "requestPermissionInner", StringBuilderCache.release(sb));
                String str3 = this.LIZIZ;
                if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str3) && (interfaceC19563811ZhRemove = C11ZP.LIZ.remove(str3)) != null) {
                    interfaceC19563811ZhRemove.onDenied(str2);
                }
            }
        }
        AppDownloadUtils.safeFinish(this.LIZ.get());
    }
}
