package X;

import com.bytedance.android.shopping.anchorv4.voavhs.head.CommonFindSameElement;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ccn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C321860Ccn implements InterfaceC320350CaM {
    public final C321970Ccy a;
    public final C321830Cck b;

    @Override // X.InterfaceC320350CaM
    public final CommonFindSameElement getFindSameElement() {
        CommonFindSameElement findSameElement = this.a.getFindSameElement();
        if (findSameElement == null) {
            C321830Cck c321830Cck = this.b;
            if (c321830Cck != null) {
                return c321830Cck.getFindSameElement();
            }
            return null;
        }
        return findSameElement;
    }

    @Override // X.InterfaceC320350CaM
    public final void LIZ(boolean z) {
        this.a.LIZ(z);
        C321830Cck c321830Cck = this.b;
        if (c321830Cck != null) {
            c321830Cck.LIZ(z);
        }
    }

    @Override // X.InterfaceC320350CaM
    public final void LJFF(boolean z) {
        this.a.LJFF(z);
        C321830Cck c321830Cck = this.b;
        if (c321830Cck != null) {
            c321830Cck.LJFF(z);
        }
    }

    public C321860Ccn(C321970Ccy headIndicator, C321830Cck c321830Cck) {
        Intrinsics.checkNotNullParameter(headIndicator, "headIndicator");
        this.a = headIndicator;
        this.b = c321830Cck;
    }

    @Override // X.InterfaceC320350CaM
    public final void LIZJ(List<String> titleTags, List<C321160Cbf> originTags, List<String> tabTypes) {
        Intrinsics.checkNotNullParameter(titleTags, "titleTags");
        Intrinsics.checkNotNullParameter(originTags, "originTags");
        Intrinsics.checkNotNullParameter(tabTypes, "tabTypes");
        this.a.LIZJ(titleTags, originTags, tabTypes);
        C321830Cck c321830Cck = this.b;
        if (c321830Cck != null) {
            c321830Cck.LIZJ(titleTags, originTags, tabTypes);
        }
    }

    @Override // X.InterfaceC320350CaM
    public final void LIZIZ(int i, Integer num, String str, boolean z) {
        this.a.LIZIZ(i, num, str, z);
        C321830Cck c321830Cck = this.b;
        if (c321830Cck != null) {
            c321830Cck.LIZIZ(i, num, str, z);
        }
    }
}
