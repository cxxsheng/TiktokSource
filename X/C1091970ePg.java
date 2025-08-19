package X;

import Y.ACallableS54S0101000_24;
import com.ss.android.ugc.aweme.feed.model.AwemeAdStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ePg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1091970ePg extends C0G80<AwemeAdStatus> {
    public String a;
    public Integer b;

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        boolean z;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 0) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }

    @Override // X.C0G80
    public final boolean sendRequest(Object... params) {
        String str;
        Integer num;
        int iIntValue;
        Integer num2;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!super.sendRequest(params)) {
            return false;
        }
        Object obj = params[0];
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        this.a = str;
        Object obj2 = params[1];
        if (obj2 instanceof Integer) {
            num = (Integer) obj2;
        } else {
            num = null;
        }
        this.b = num;
        Object obj3 = params[2];
        if ((obj3 instanceof Integer) && (num2 = (Integer) obj3) != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = 1;
        }
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS54S0101000_24(this, iIntValue, 1), 0);
        return true;
    }
}
