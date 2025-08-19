package X;

import android.os.Binder;
import android.os.Parcel;
import com.GlobalProxyLancet;
import com.bytedance.android.push.permission.boot.component.GoogleTstSysActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0Hi1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class BinderC452500Hi1 extends Binder {
    public boolean a;
    public final /* synthetic */ AbstractActivityC452480Hhz b;

    public BinderC452500Hi1(GoogleTstSysActivity googleTstSysActivity) {
        this.b = googleTstSysActivity;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        String strLJFF = this.b.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onTransact]code:");
        sb.append(i);
        sb.append(" hasShowToastDialog:");
        sb.append(this.a);
        C0HZA.LIZIZ(strLJFF, StringBuilderCache.release(sb));
        if (i == 1) {
            if (!this.a) {
                this.a = true;
                parcel.enforceInterface("android.app.ITransientNotification");
                this.b.o = parcel.readStrongBinder();
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "BaseTstDialogActivity$FakeTNBinder_onTransact");
                transmitHandler.post(new RunnableC452560Hi7(this));
                return false;
            }
            return false;
        }
        if (i != 2) {
            return false;
        }
        C0HZA.LIZIZ(this.b.LJFF(), "[onTransact]find toast dismiss");
        if (!this.a) {
            return false;
        }
        C0HZA.LIZIZ(this.b.LJFF(), "[onTransact]find toast dismiss");
        return false;
    }
}
