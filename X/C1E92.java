package X;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import androidx.core.util.Preconditions;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentManagerImpl;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.io.PrintWriter;

/* renamed from: X.1E92, reason: invalid class name */
/* loaded from: classes46.dex */
public abstract class C1E92<E> extends AbstractC2258381DKv {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final FragmentManager d;

    @Override // X.AbstractC2258381DKv
    public View LIZ(int i) {
        return null;
    }

    @Override // X.AbstractC2258381DKv
    public boolean LIZIZ() {
        return true;
    }

    public void LIZLLL(PrintWriter printWriter, String[] strArr) {
    }

    public abstract FragmentActivity LJ();

    public boolean LJII() {
        return true;
    }

    public boolean LJIIIIZZ(String str) {
        return false;
    }

    public void LJIIIZ() {
    }

    public LayoutInflater LJFF() {
        return LayoutInflater.from(this.b);
    }

    public C1E92(FragmentActivity fragmentActivity) {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "FragmentHostCallback_<init>");
        this.d = new FragmentManagerImpl();
        this.a = fragmentActivity;
        Preconditions.checkNotNull(fragmentActivity, "context == null");
        this.b = fragmentActivity;
        Preconditions.checkNotNull(transmitHandler, "handler == null");
        this.c = transmitHandler;
    }
}
