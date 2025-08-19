package X;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.message.util.ToolUtils;
import com.um.mini.UmPushAdapter;
import com.umeng.message.IUmengCallback;
import com.umeng.message.IUmengRegisterCallback;
import com.umeng.message.PushAgent;

/* renamed from: X.0HOq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C444570HOq implements IUmengRegisterCallback {
    public final /* synthetic */ Context LIZ;
    public final /* synthetic */ PushAgent LIZIZ;
    public final /* synthetic */ int LIZJ;

    @Override // com.umeng.message.IUmengRegisterCallback
    public final void onSuccess(String str) {
        C0HZ3 c0hz3 = C0HZ3.LJIJJLI;
        c0hz3.LIZ.getClass();
        C0HZA.LJI("UmengPush", "onSuccess is to be invoked.");
        C447780HaP c447780HaPLJIJJ = C0HZ3.LJIJJ();
        Context context = this.LIZ;
        c447780HaPLJIJJ.getClass();
        if (ToolUtils.LJJIFFI(context)) {
            try {
                this.LIZIZ.enable(new IUmengCallback() { // from class: X.0HOr
                    @Override // com.umeng.message.IUmengCallback
                    public final void onSuccess() {
                        C0HZ3.LJIJJLI.LIZ.getClass();
                        C0HZA.LJI("UmengPush", "enable onSuccess ");
                    }

                    @Override // com.umeng.message.IUmengCallback
                    public final void onFailure(String str2, String str3) {
                        C447270HZa c447270HZa = C0HZ3.LJIJJLI.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("enable onFailure ");
                        sb.append(str2);
                        sb.append(" ");
                        sb.append(str3);
                        String strRelease = StringBuilderCache.release(sb);
                        c447270HZa.getClass();
                        C0HZA.LJI("UmengPush", strRelease);
                        InterfaceC447840HaV interfaceC447840HaVLJIIZILJ = C0HZ3.LJIIZILJ();
                        int i = this.LIZ.LIZJ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("s = ");
                        sb2.append(str2);
                        sb2.append(" ,s1 = ");
                        sb2.append(str3);
                        interfaceC447840HaVLJIIZILJ.LJIJ(i, 104, str2, StringBuilderCache.release(sb2));
                    }
                });
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                C0HZ3.LJIIZILJ().LJIJ(this.LIZJ, 104, "3", Log.getStackTraceString(th));
            }
        } else {
            c0hz3.LIZ.getClass();
            C0HZA.LJI("UmengPush", "onSuccess is invoked on non-main process.");
        }
        try {
            C0HZ3 c0hz32 = C0HZ3.LJIJJLI;
            C447270HZa c447270HZa = c0hz32.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("register onSuccess ");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            c447270HZa.getClass();
            C0HZA.LJI("UmengPush", strRelease);
            this.LIZIZ.onAppStart();
            if (!TextUtils.isEmpty(str)) {
                C0HZ3.LJIJJ().LJ(UmPushAdapter.getUmMiniPush(), this.LIZ, str);
                return;
            }
            C447780HaP c447780HaPLJIJJ2 = C0HZ3.LJIJJ();
            Context context2 = this.LIZ;
            c447780HaPLJIJJ2.getClass();
            if (ToolUtils.LJJIFFI(context2)) {
                C0HZ3.LJIIZILJ().LJIJ(this.LIZJ, 102, "0", "token is null");
            } else {
                c0hz32.LIZ.getClass();
                C0HZA.LJI("UmengPush", "onSuccess is invoked on non-main process and token is null.");
            }
        } catch (Throwable th2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            C447780HaP c447780HaPLJIJJ3 = C0HZ3.LJIJJ();
            Context context3 = this.LIZ;
            c447780HaPLJIJJ3.getClass();
            if (ToolUtils.LJJIFFI(context3)) {
                C0HZ3.LJIIZILJ().LJIJ(this.LIZJ, 104, "4", Log.getStackTraceString(th2));
                return;
            }
            C447270HZa c447270HZa2 = C0HZ3.LJIJJLI.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onSuccess is invoked on non-main process and exception is ");
            sb2.append(th2.getMessage());
            String strRelease2 = StringBuilderCache.release(sb2);
            c447270HZa2.getClass();
            C0HZA.LJI("UmengPush", strRelease2);
        }
    }

    @Override // com.umeng.message.IUmengRegisterCallback
    public final void onFailure(String str, String str2) {
        C447780HaP c447780HaPLJIJJ = C0HZ3.LJIJJ();
        Context context = this.LIZ;
        c447780HaPLJIJJ.getClass();
        if (ToolUtils.LJJIFFI(context)) {
            InterfaceC447840HaV interfaceC447840HaVLJIIZILJ = C0HZ3.LJIIZILJ();
            int i = this.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("s = ");
            sb.append(str);
            sb.append(" ,s1 = ");
            sb.append(str2);
            interfaceC447840HaVLJIIZILJ.LJIJ(i, 104, str, StringBuilderCache.release(sb));
        } else {
            C0HZ3.LJIJJLI.LIZ.getClass();
            C0HZA.LJI("UmengPush", "onFailure is invoked on non-main process.");
        }
        try {
            C447270HZa c447270HZa = C0HZ3.LJIJJLI.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("register onFailure ");
            sb2.append(str);
            sb2.append(" ");
            sb2.append(str2);
            String strRelease = StringBuilderCache.release(sb2);
            c447270HZa.getClass();
            C0HZA.LJ("UmengPush", strRelease);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str);
            sb3.append(" ");
            sb3.append(str2);
            C0HZ3.LJIJJ().LIZLLL(UmPushAdapter.getUmMiniPush(), str, StringBuilderCache.release(sb3));
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            C447270HZa c447270HZa2 = C0HZ3.LJIJJLI.LIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("onFailure is invoked and the exception is ");
            sb4.append(th.getMessage());
            String strRelease2 = StringBuilderCache.release(sb4);
            c447270HZa2.getClass();
            C0HZA.LJ("UmengPush", strRelease2);
        }
    }

    public C444570HOq(Context context, PushAgent pushAgent, int i) {
        this.LIZ = context;
        this.LIZIZ = pushAgent;
        this.LIZJ = i;
    }
}
