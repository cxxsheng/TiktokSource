package X;

import com.ss.android.vesdk.IVERecorderBusiness;
import com.ss.android.vesdk.VERecorderCommonCallBack;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vu6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1764310vu6 implements VERecorderCommonCallBack {
    public final IVERecorderBusiness a;
    public final CopyOnWriteArrayList<InterfaceC688790QtG> b;

    public C1764310vu6(IVERecorderBusiness recBizApi) {
        Intrinsics.checkNotNullParameter(recBizApi, "recBizApi");
        this.a = recBizApi;
        this.b = new CopyOnWriteArrayList<>();
    }

    @Override // com.ss.android.vesdk.VERecorderCommonCallBack
    public final void onError(int i, int i2, double d, String str) {
        Iterator<InterfaceC688790QtG> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onCallback(i, i2, (float) d, str);
        }
    }

    @Override // com.ss.android.vesdk.VERecorderCommonCallBack
    public final void onInfo(int i, int i2, double d, String str, Object obj) {
        Iterator<InterfaceC688790QtG> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onCallback(i, i2, (float) d, str);
        }
    }
}
