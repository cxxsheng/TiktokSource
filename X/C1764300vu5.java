package X;

import com.ss.android.vesdk.IVERecorderBusiness;
import com.ss.android.vesdk.VERecorderCommonCallBack;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vu5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1764300vu5 implements VERecorderCommonCallBack {
    public final IVERecorderBusiness a;
    public final CopyOnWriteArrayList<InterfaceC694090R4i> b;

    @Override // com.ss.android.vesdk.VERecorderCommonCallBack
    public final void onError(int i, int i2, double d, String str) {
    }

    public C1764300vu5(IVERecorderBusiness recBizApi) {
        Intrinsics.checkNotNullParameter(recBizApi, "recBizApi");
        this.a = recBizApi;
        this.b = new CopyOnWriteArrayList<>();
    }

    @Override // com.ss.android.vesdk.VERecorderCommonCallBack
    public final void onInfo(int i, int i2, double d, String str, Object obj) {
        Iterator<InterfaceC694090R4i> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onCallback(i, i2, (float) d, str);
        }
    }
}
