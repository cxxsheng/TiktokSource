package X;

import com.bytedance.android.xferrari.network.INetworkCallBack;
import com.bytedance.android.xferrari.network.XQNameValuePair;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.utils.toast.ToastType;
import com.bytedance.android.xr.utils.toast.XrToast;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* renamed from: X.0xGc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1816710xGc<T> implements INetworkCallBack<T> {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public abstract C1816720xGd LIZ();

    @Override // com.bytedance.android.xferrari.network.INetworkCallBack
    public void onError(C1824690xTU errorData, List<? extends XQNameValuePair> list) throws JSONException {
        String string;
        Intrinsics.checkNotNullParameter(errorData, "errorData");
        String string2 = null;
        if ((!StringsKt__StringsKt.isBlank(errorData.LIZJ)) && this.LIZ) {
            XrToast xrToast = XrToast.a;
            String str = errorData.LIZJ;
            ToastType toastType = ToastType.TYPE_NORMAL;
            xrToast.getClass();
            XrToast.LIZJ(null, str, toastType, null);
        }
        if (this.LIZIZ) {
            XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
            String str2 = LIZ().LIZ;
            Long l = LIZ().LIZIZ;
            if (l != null) {
                string = l.toString();
            } else {
                string = null;
            }
            String str3 = LIZ().LJ;
            String str4 = LIZ().LIZLLL;
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() - LIZ().LIZJ);
            XrRtcMonitorHelper.LJJIJIL(string, str4, str3, Integer.valueOf(iCurrentTimeMillis), Boolean.FALSE, Integer.valueOf(errorData.LIZ), Integer.valueOf(errorData.LIZLLL), str2, LIZ().LJFF, LIZ().LJI, LIZ().LJII, 14336);
        }
        if (this.LIZJ) {
            XrRtcMonitorHelper xrRtcMonitorHelper2 = XrRtcMonitorHelper.LIZ;
            String str5 = LIZ().LIZ;
            Long l2 = LIZ().LIZIZ;
            if (l2 != null) {
                string2 = l2.toString();
            }
            String str6 = LIZ().LJ;
            String str7 = string2;
            XrRtcMonitorHelper.LJJIJL(str7, LIZ().LIZLLL, str6, Integer.valueOf((int) (System.currentTimeMillis() - LIZ().LIZJ)), Boolean.FALSE, Integer.valueOf(errorData.LIZ), Integer.valueOf(errorData.LIZLLL), str5, LIZ().LJFF, LIZ().LJI, 1, 14336);
        }
    }

    @Override // com.bytedance.android.xferrari.network.INetworkCallBack
    public void onSuccess(T t2, List<? extends XQNameValuePair> list) throws JSONException {
        String string;
        String string2 = null;
        if (this.LIZIZ) {
            XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
            String str = LIZ().LIZ;
            Long l = LIZ().LIZIZ;
            if (l != null) {
                string = l.toString();
            } else {
                string = null;
            }
            String str2 = LIZ().LJ;
            String str3 = LIZ().LIZLLL;
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() - LIZ().LIZJ);
            XrRtcMonitorHelper.LJJIJIL(string, str3, str2, Integer.valueOf(iCurrentTimeMillis), Boolean.TRUE, null, null, str, LIZ().LJFF, LIZ().LJI, LIZ().LJII, 14432);
        }
        if (this.LIZJ) {
            XrRtcMonitorHelper xrRtcMonitorHelper2 = XrRtcMonitorHelper.LIZ;
            String str4 = LIZ().LIZ;
            Long l2 = LIZ().LIZIZ;
            if (l2 != null) {
                string2 = l2.toString();
            }
            String str5 = LIZ().LJ;
            XrRtcMonitorHelper.LJJIJL(string2, LIZ().LIZLLL, str5, Integer.valueOf((int) (System.currentTimeMillis() - LIZ().LIZJ)), Boolean.TRUE, null, null, str4, LIZ().LJFF, LIZ().LJI, 1, 14432);
        }
    }

    public AbstractC1816710xGc(boolean z, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AbstractC1816710xGc(boolean z, boolean z2, int i) {
        boolean z3;
        z = (i & 1) != 0 ? false : z;
        if ((i & 2) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this(z, z3, (i & 4) != 0 ? false : z2);
    }
}
