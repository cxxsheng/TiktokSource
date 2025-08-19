package X;

import android.text.TextUtils;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: X.13yu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20229713yu {
    public static final C20229713yu LJI = new C20229713yu();
    public Keva LIZ;
    public String LIZIZ = "";
    public String LIZJ = "";
    public InterfaceC20229913yw LIZLLL;
    public InterfaceC20230113yy LJ;
    public InterfaceC20230013yx LJFF;

    public final void LIZ(String str) {
        InterfaceC20229913yw interfaceC20229913yw;
        C20229213yp c20229213yp;
        BaseListPresenter<C19922212qP> baseListPresenter;
        this.LIZIZ = str;
        if (!TextUtils.isEmpty(str) && (interfaceC20229913yw = this.LIZLLL) != null && (baseListPresenter = (c20229213yp = ((C20229613yt) interfaceC20229913yw).LIZ).e) != null) {
            c20229213yp.r = str;
            baseListPresenter.sendRequest(1, str);
        }
    }

    public final void LIZIZ(String str) {
        ArrayList arrayList = new ArrayList(Arrays.asList(this.LIZ.getStringArray(this.LIZJ, new String[0])));
        if (arrayList.contains(str)) {
            arrayList.remove(str);
        }
        arrayList.add(0, str);
        if (arrayList.size() > 30) {
            arrayList.remove(arrayList.size() - 1);
        }
        this.LIZ.storeStringArray(this.LIZJ, (String[]) arrayList.toArray(new String[arrayList.size()]));
    }
}
