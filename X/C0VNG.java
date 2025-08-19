package X;

import android.view.View;
import android.view.ViewStub;
import androidx.appcompat.app.AppCompatActivity;
import com.ss.android.ugc.aweme.views.DmtLoadingDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0VNG, reason: invalid class name */
/* loaded from: classes13.dex */
public class C0VNG {
    public final ViewStub a;
    public final InterfaceC800920VNf b;
    public boolean c;
    public final WeakReference<AppCompatActivity> d;
    public DmtLoadingDialog e;
    public JSONObject f;
    public String g;

    public View LIZJ() {
        throw null;
    }

    public void LIZLLL() {
    }

    public void LJ() {
    }

    public final void LIZ() {
        C0VO9.LIZJ(new Runnable() { // from class: X.0VNI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0X1W.LIZ(this.a.e);
            }
        });
    }

    public final AppCompatActivity LIZIZ() {
        return this.d.get();
    }

    public C0VNG(AppCompatActivity activity, ViewStub viewStub, InterfaceC800920VNf interfaceC800920VNf) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        this.a = viewStub;
        this.b = interfaceC800920VNf;
        this.d = new WeakReference<>(activity);
    }
}
