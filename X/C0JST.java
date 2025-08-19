package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.keyboarddetect.KeyboardHeightProvider;
import com.bytedance.bdp.serviceapi.defaults.keyboarddetect.BdpKeyboardHeightProviderService;
import com.bytedance.bdp.serviceapi.defaults.keyboarddetect.IKeyboardObserver;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0JST, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JST implements BdpKeyboardHeightProviderService {
    public KeyboardHeightProvider a;

    @Override // com.bytedance.bdp.serviceapi.defaults.keyboarddetect.BdpKeyboardHeightProviderService
    public final void unBind() {
        KeyboardHeightProvider keyboardHeightProvider = this.a;
        if (keyboardHeightProvider != null) {
            keyboardHeightProvider.close();
        }
        this.a = null;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.keyboarddetect.BdpKeyboardHeightProviderService
    public final void addObserver(IKeyboardObserver iKeyboardObserver) {
        KeyboardHeightProvider keyboardHeightProvider = this.a;
        if (keyboardHeightProvider != null) {
            keyboardHeightProvider.addObserver(iKeyboardObserver);
        }
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.keyboarddetect.BdpKeyboardHeightProviderService
    public final void removeObserver(IKeyboardObserver iKeyboardObserver) {
        KeyboardHeightProvider keyboardHeightProvider = this.a;
        if (keyboardHeightProvider != null) {
            keyboardHeightProvider.removeObserver(iKeyboardObserver);
        }
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.keyboarddetect.BdpKeyboardHeightProviderService
    public final void bind(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = new KeyboardHeightProvider(activity);
        TimonTransmit.android_view_View_post(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()), new Runnable() { // from class: X.0JSW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws InterruptedException {
                KeyboardHeightProvider keyboardHeightProvider = this.a.a;
                if (keyboardHeightProvider != null) {
                    keyboardHeightProvider.start();
                }
            }
        });
    }
}
