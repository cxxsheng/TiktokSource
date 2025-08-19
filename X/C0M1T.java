package X;

import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0M1T, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M1T implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Activity c;

    public C0M1T(Activity activity, boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
        this.c = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String string;
        String str;
        if (this.a) {
            StringBuilder sb = StringBuilderCache.get();
            if (this.b) {
                str = "视频";
            } else {
                str = "图片";
            }
            sb.append(str);
            sb.append((Object) PlatformAbility.LIZIZ.getApplication().getApplication().getText(R.string.__res_0x7f1148c0));
            string = StringBuilderCache.release(sb);
        } else {
            string = PlatformAbility.LIZIZ.getApplication().getApplication().getText(R.string.__res_0x7f1148ba).toString();
        }
        C1745020vOz.LJIIIIZZ(this.c, string, 0, 8);
    }
}
