package X;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.19ZE, reason: invalid class name */
/* loaded from: classes40.dex */
public class C19ZE implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C19ZB a;

    @Override // java.lang.Runnable
    public final void run() {
        Drawable drawable;
        String strLJJJIL = ShareUtilImpl.LJJJLIIL().LJJJIL();
        C19ZB c19zb = this.a;
        if (c19zb.a == 2) {
            strLJJJIL = "chat_merge";
        }
        Activity activity = (Activity) c19zb.b.i;
        InterfaceC1094210eTI interfaceC1094210eTIKeyToChannel = ShareProxyService.extService().keyToChannel(strLJJJIL, activity);
        if (interfaceC1094210eTIKeyToChannel != null && interfaceC1094210eTIKeyToChannel.isInstalled(activity) && (drawable = ContextCompat.getDrawable(activity, interfaceC1094210eTIKeyToChannel.LJIIJ())) != null) {
            C19Z4 c19z4 = this.a.b;
            c19z4.D = strLJJJIL;
            c19z4.s.setImageDrawable(drawable);
            this.a.b.LJJIFFI();
        } else {
            IMProxy.get().getShareService().LL(this.a.b.s, new Callback() { // from class: X.19ZH
                @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                public final void run(Object obj) {
                    final C19ZE c19ze = this.LIZ;
                    final Boolean bool = (Boolean) obj;
                    c19ze.getClass();
                    C1653010t0a.LIZ.LIZ(new RunnableC780560Uct(new Runnable() { // from class: X.19ZF
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Drawable drawable2;
                            if (!bool.booleanValue()) {
                                Activity activity2 = (Activity) c19ze.a.b.i;
                                InterfaceC1094210eTI interfaceC1094210eTIKeyToChannel2 = ShareProxyService.extService().keyToChannel("weixin", activity2);
                                if (interfaceC1094210eTIKeyToChannel2 != null && interfaceC1094210eTIKeyToChannel2.isInstalled(activity2) && (drawable2 = ContextCompat.getDrawable(activity2, interfaceC1094210eTIKeyToChannel2.LJIIJ())) != null) {
                                    C19Z4 c19z42 = c19ze.a.b;
                                    c19z42.D = "weixin";
                                    c19z42.s.setImageDrawable(drawable2);
                                } else {
                                    c19ze.a.b.D = "";
                                }
                            } else {
                                c19ze.a.b.D = "chat_merge";
                            }
                            c19ze.a.b.LJJIFFI();
                        }
                    }, false));
                }
            });
        }
        this.a.b.u.animate().scaleX(1.02f).scaleY(1.02f).setDuration(150L).withEndAction(new C19ZG(this)).start();
    }

    public C19ZE(C19ZB c19zb) {
        this.a = c19zb;
    }
}
