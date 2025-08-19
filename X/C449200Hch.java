package X;

import android.text.TextUtils;
import com.bytedance.common.push.ThreadPlus;
import com.bytedance.common.push.interfaze.IAccountService;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0Hch, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C449200Hch {
    public static volatile C449200Hch LJFF;
    public InterfaceC447380HZl LIZ;
    public IAccountService LIZIZ;
    public String LIZJ;
    public final AtomicBoolean LIZLLL = new AtomicBoolean(false);
    public volatile String LJ;

    public static C449200Hch LIZ() {
        if (LJFF == null) {
            synchronized (C449200Hch.class) {
                if (LJFF == null) {
                    LJFF = new C449200Hch();
                }
            }
        }
        return LJFF;
    }

    public final void LIZJ(final String str) {
        if (this.LIZ == null) {
            this.LIZ = C0HZ3.LJIJJLI;
        }
        if (TextUtils.equals(str, this.LIZJ)) {
            C447270HZa c447270HZa = ((C0HZ3) this.LIZ).LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[onAccountSwitch]secUid is equals last login uid,do noting,secUid:");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            c447270HZa.getClass();
            C0HZA.LJI("UidSync", strRelease);
            return;
        }
        boolean zOptUidChangeByHostInvoke = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mIPushCommonConfiguration.optUidChangeByHostInvoke();
        C447270HZa c447270HZa2 = ((C0HZ3) this.LIZ).LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[onAccountSwitch]optUidChangeByHostInvoke:");
        sb2.append(zOptUidChangeByHostInvoke);
        sb2.append(" secUid:");
        sb2.append(str);
        String strRelease2 = StringBuilderCache.release(sb2);
        c447270HZa2.getClass();
        C0HZA.LJI("UidSync", strRelease2);
        this.LIZJ = str;
        if (zOptUidChangeByHostInvoke) {
            C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0Hcg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C449200Hch c449200Hch = this.b;
                    String str2 = str;
                    synchronized (c449200Hch) {
                        ((C0HZ3) c449200Hch.LIZ).LIZ.getClass();
                        C0HZA.LJI("UidSync", "[onAccountSwitchV2]");
                        if (!TextUtils.equals(c449200Hch.LJ, str2)) {
                            ((C0HZ3) c449200Hch.LIZ).LIZ.getClass();
                            C0HZA.LJI("UidSync", "[onAccountSwitchV2]find uid changed,upload token now");
                            c449200Hch.LJ = str2;
                            ThreadPlus.submitRunnable(new RunnableC447760HaN(c449200Hch.LIZ, "passport_switch"));
                        } else {
                            ((C0HZ3) c449200Hch.LIZ).LIZ.getClass();
                            C0HZA.LJI("UidSync", "[onAccountSwitchV2]uid not changed,do nothing");
                        }
                    }
                }
            });
        } else {
            ThreadPlus.submitRunnable(new RunnableC447760HaN(this.LIZ, "passport_switch"));
        }
    }

    public final void LIZIZ(C0HZ3 c0hz3, IAccountService iAccountService) {
        C0HZA.LJI("UidSync", "[observerUidChangeEvent]");
        if (!this.LIZLLL.compareAndSet(false, true)) {
            C0HZA.LJI("UidSync", "[observerUidChangeEvent]do nothing because repeat invoke");
            return;
        }
        this.LIZ = c0hz3;
        this.LIZIZ = iAccountService;
        this.LIZJ = iAccountService.getSecUid();
        this.LIZIZ.registerOnAccountSwitchListener(new InterfaceC453850HkC<C449250Hcm>() { // from class: X.0Hck
            @Override // X.InterfaceC453850HkC
            public final void onCall(C449250Hcm c449250Hcm) {
                this.LIZ.LIZJ(c449250Hcm.LIZ);
            }
        });
        this.LIZIZ.registerOnLoginListener(new InterfaceC453850HkC<C449240Hcl>() { // from class: X.0Hci
            @Override // X.InterfaceC453850HkC
            public final void onCall(C449240Hcl c449240Hcl) {
                C449200Hch c449200Hch = this.LIZ;
                String str = c449240Hcl.LIZ;
                C447270HZa c447270HZa = ((C0HZ3) c449200Hch.LIZ).LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLogin ");
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                c447270HZa.getClass();
                C0HZA.LJI("UidSync", strRelease);
                c449200Hch.LIZJ = str;
                ThreadPlus.submitRunnable(new RunnableC447760HaN(c449200Hch.LIZ, "passport_login"));
            }
        });
        this.LIZIZ.registerOnLogoutListener(new InterfaceC453850HkC<C804050VZg>() { // from class: X.0Hcj
            @Override // X.InterfaceC453850HkC
            public final void onCall(C804050VZg c804050VZg) {
                C449200Hch c449200Hch = this.LIZ;
                ((C0HZ3) c449200Hch.LIZ).LIZ.getClass();
                C0HZA.LJI("UidSync", "onLogout");
                c449200Hch.LIZJ = "";
                ThreadPlus.submitRunnable(new RunnableC447760HaN(c449200Hch.LIZ, "passport_logout"));
            }
        });
    }
}
