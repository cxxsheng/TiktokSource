package X;

import Y.AObjectS157S0100000_19;
import Y.AObjectS164S0100000_26;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.common.live_data.NextLiveData;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.search.component.SearchComponentContext;
import com.ss.android.ugc.aweme.search.component.keyboard.KeyboardComponentCompat;
import com.ss.android.ugc.aweme.search.component.keyboard.KeyboardState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gGj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1163300gGj extends AbstractC1163050gGK implements InterfaceC1163310gGk {
    public final NextLiveData<C777570UVk> b;
    public final KeyboardComponentCompat c;

    public abstract void KT(View view, String str);

    public abstract void RH0(View view, String str);

    @Override // X.InterfaceC1163310gGk
    public final boolean jI0() {
        return this.c.LIZ.b;
    }

    @Override // X.InterfaceC1163310gGk
    public final String BQ0() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString(AppContextManager.INSTANCE.getApplicationContext().getContentResolver(), "default_input_method");
    }

    @Override // X.InterfaceC1163310gGk
    public final int getSoftInputMode() {
        WindowManager.LayoutParams attributes;
        Window window = this.a.LIZ.getWindow();
        if (window != null && (attributes = window.getAttributes()) != null) {
            return attributes.softInputMode;
        }
        return 0;
    }

    @Override // X.InterfaceC1163310gGk
    public final View iA0() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window = this.a.LIZ.getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            return viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.findFocus();
        }
        return null;
    }

    @Override // X.InterfaceC1163310gGk
    public final int iJ0() {
        Integer value = this.c.LIZ.e.getValue();
        if (value != null) {
            return value.intValue();
        }
        return -1;
    }

    @Override // X.InterfaceC1163310gGk
    public final boolean isKeyboardShowing() {
        if (this.c.LIZ.i.getValue() == KeyboardState.SHOW) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1163310gGk
    public final void Ak1(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        View viewIA0 = iA0();
        if (viewIA0 != null) {
            KT(viewIA0, scene);
        }
    }

    @Override // X.InterfaceC1163310gGk
    public final void RL(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        View viewIA0 = iA0();
        if (viewIA0 != null) {
            RH0(viewIA0, scene);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1163300gGj(SearchComponentContext componentContext) {
        super(componentContext);
        Intrinsics.checkNotNullParameter(componentContext, "componentContext");
        this.b = new NextLiveData<>();
        this.c = new KeyboardComponentCompat(componentContext.LIZ);
    }

    @Override // X.InterfaceC1163310gGk
    public final void Jm(FragmentActivity lifecycleOwner, AObjectS157S0100000_19 observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.b.observe(lifecycleOwner, observer);
    }

    @Override // X.InterfaceC1163310gGk
    public final void KI0(Fragment lifecycleOwner, AObjectS164S0100000_26 observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        KeyboardComponentCompat keyboardComponentCompat = this.c;
        keyboardComponentCompat.getClass();
        KeyboardComponentCompat.KeyboardCompatImpl keyboardCompatImpl = keyboardComponentCompat.LIZ;
        keyboardCompatImpl.getClass();
        keyboardCompatImpl.e.observe(lifecycleOwner, observer);
    }

    @Override // X.InterfaceC1163310gGk
    public final void N41(LifecycleOwner lifecycleOwner, Observer<KeyboardState> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        KeyboardComponentCompat keyboardComponentCompat = this.c;
        keyboardComponentCompat.getClass();
        KeyboardComponentCompat.KeyboardCompatImpl keyboardCompatImpl = keyboardComponentCompat.LIZ;
        keyboardCompatImpl.getClass();
        keyboardCompatImpl.i.observe(lifecycleOwner, observer);
    }

    @Override // X.InterfaceC1163310gGk
    public final void Xf0(LifecycleOwner lifecycleOwner, Observer<C1163320gGl> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        KeyboardComponentCompat keyboardComponentCompat = this.c;
        keyboardComponentCompat.getClass();
        KeyboardComponentCompat.KeyboardCompatImpl keyboardCompatImpl = keyboardComponentCompat.LIZ;
        keyboardCompatImpl.getClass();
        keyboardCompatImpl.h.observe(lifecycleOwner, observer);
    }
}
