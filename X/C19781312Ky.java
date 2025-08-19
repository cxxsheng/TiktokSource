package X;

import Y.AConsumerS126S0100000_39;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.push.IPushParamsManager;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS923S0100000_39;

/* renamed from: X.12Ky, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19781312Ky extends ViewModel {
    public IPushParamsManager a;
    public boolean b;
    public Integer c;
    public Disposable d = AppMonitor.INSTANCE.getActivityStoppedOb().subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 457), BuildConfig.VERSION_CODE));

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
    }
}
