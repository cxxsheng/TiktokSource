package X;

import com.bytedance.bdp.serviceapi.defaults.ui.model.AddressInfo;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0x3D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1808400x3D implements InterfaceC1803810wvo {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ int b = 0;
    public final /* synthetic */ int c = 0;
    public final /* synthetic */ C1808430x3G d;

    public C1808400x3D(C1808430x3G c1808430x3G) {
        this.d = c1808430x3G;
    }

    @Override // X.InterfaceC1803810wvo
    public final void onLoaded(String str, List<AddressInfo> list, int i) {
        String[] strArr;
        List<AddressInfo> listLIZ = this.d.LIZ(list);
        int i2 = this.a;
        int i3 = 0;
        while (true) {
            if (i3 >= listLIZ.size() || (strArr = this.d.c) == null || strArr.length < 1) {
                break;
            }
            if (listLIZ.get(i3).name.equals(this.d.c[0])) {
                this.d.d = listLIZ.get(i3);
                i2 = i3;
                break;
            } else {
                this.d.d = listLIZ.get(0);
                i3++;
            }
        }
        C1808430x3G c1808430x3G = this.d;
        AddressInfo addressInfo = c1808430x3G.b;
        if (addressInfo != null && (addressInfo.name.equals(c1808430x3G.c[0]) || this.d.c[0] == null)) {
            C1808430x3G c1808430x3G2 = this.d;
            c1808430x3G2.d = c1808430x3G2.b;
            i2 = 0;
        }
        this.d.updateMultiPickerView(0, listLIZ, i2);
        String[] strArr2 = this.d.c;
        if (strArr2 != null && strArr2.length >= 2) {
            AsyncTaskC1803800wvn asyncTaskC1803800wvn = new AsyncTaskC1803800wvn(this.d.a, new C1808410x3E(this));
            if (this.d.b != null && i2 - 1 < 0) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.d.b);
                this.d.updateMultiPickerView(1, arrayList, 0);
                this.d.updateMultiPickerView(2, arrayList, 0);
                return;
            }
            AsyncTaskHook.execute(asyncTaskC1803800wvn, list.get(i2).getAddrHashCode());
        }
    }
}
