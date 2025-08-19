package coil3.network;

import X.C1I61;
import X.InterfaceC2381891I5w;
import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Build;
import androidx.core.content.ContextCompat;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes49.dex */
public final /* synthetic */ class NetworkFetcher$Factory$2 extends FunctionReferenceImpl implements Function1<Context, InterfaceC2381891I5w> {
    public static final NetworkFetcher$Factory$2 INSTANCE = new NetworkFetcher$Factory$2();

    public NetworkFetcher$Factory$2() {
        super(1, C1I61.class, "ConnectivityChecker", "ConnectivityChecker(Landroid/content/Context;)Lcoil3/network/ConnectivityChecker;", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final InterfaceC2381891I5w invoke(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (ContextCompat.getSystemService(applicationContext, ConnectivityManager.class) != null && ContextCompat.checkSelfPermission(applicationContext, "android.permission.ACCESS_NETWORK_STATE") == 0) {
            try {
                if (Build.VERSION.SDK_INT > 23) {
                    return new InterfaceC2381891I5w() { // from class: X.1I5z
                    };
                }
                return new InterfaceC2381891I5w() { // from class: X.1I5y
                };
            } catch (Exception unused) {
                return InterfaceC2381891I5w.LIZ;
            }
        }
        return InterfaceC2381891I5w.LIZ;
    }
}
