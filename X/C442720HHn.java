package X;

import android.app.ActivityManager;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.GlobalProxyLancet;
import java.lang.reflect.Field;

/* renamed from: X.0HHn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C442720HHn {
    public static final boolean LIZ;

    static {
        boolean z = C00FS.LIZ;
        LIZ = C00FS.LIZ;
    }

    public static IBinder LIZ(Intent intent, String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.IActivityManager$Stub").getDeclaredField("TRANSACTION_peekService");
            declaredField.setAccessible(true);
            int iIntValue = ((Integer) declaredField.get(null)).intValue();
            parcelObtain.writeInterfaceToken("android.app.IActivityManager");
            parcelObtain.writeTypedObject(intent, 0);
            parcelObtain.writeString(null);
            parcelObtain.writeString(str);
            ((IInterface) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(ActivityManager.class.getDeclaredMethod("getService", new Class[0]), null, new Object[0])).asBinder().transact(iIntValue, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readStrongBinder();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
