package X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.qrcode.QrCodeLoginViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0V8T, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V8T extends AndroidViewModel {
    public QrCodeLoginViewModel a;
    public BaseAccountFlowFragment b;
    public Function0<Unit> c;

    public final void Yk1() {
        QrCodeLoginViewModel qrCodeLoginViewModel = this.a;
        if (qrCodeLoginViewModel != null) {
            qrCodeLoginViewModel.Zk1();
        }
    }

    public final void al1() {
        QrCodeLoginViewModel qrCodeLoginViewModel = this.a;
        if (qrCodeLoginViewModel != null) {
            qrCodeLoginViewModel.f = false;
        }
    }

    public final void bl1() {
        QrCodeLoginViewModel qrCodeLoginViewModel = this.a;
        if (qrCodeLoginViewModel != null) {
            qrCodeLoginViewModel.f = true;
            qrCodeLoginViewModel.Yk1();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0V8T(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
    }

    public final void Zk1(BaseAccountFlowFragment fragment, InterfaceC797020V8f qrLoginView, Function0<Unit> toSendSms) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(qrLoginView, "qrLoginView");
        Intrinsics.checkNotNullParameter(toSendSms, "toSendSms");
        QrCodeLoginViewModel qrCodeLoginViewModel = (QrCodeLoginViewModel) ViewModelProviders.of(fragment).get(QrCodeLoginViewModel.class);
        qrCodeLoginViewModel.getClass();
        qrCodeLoginViewModel.a = fragment;
        qrCodeLoginViewModel.b = qrLoginView;
        this.a = qrCodeLoginViewModel;
        this.b = fragment;
        this.c = toSendSms;
    }

    public final boolean cl1(int i, String errorMsg, Scene scene, Step step, JSONObject extra) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(extra, "extra");
        QrCodeLoginViewModel qrCodeLoginViewModel = this.a;
        if (qrCodeLoginViewModel != null) {
            return qrCodeLoginViewModel.bl1(i, errorMsg, scene, step, extra);
        }
        return false;
    }
}
