package X;

import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0M6C, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M6C extends AbstractC678220QcD {
    public static final /* synthetic */ int b = 0;
    public final int a;

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final String viewTag() {
        return "Fast_Album_Item_Nita_View";
    }

    @Override // com.bytedance.nita.api.INitaView
    public final int[] layoutResIds() {
        ArrayList arrayList = new ArrayList();
        int i = this.a;
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d1937));
                if (i2 == i) {
                    break;
                }
                i2++;
            }
        }
        return CollectionsKt___CollectionsKt.toIntArray(arrayList);
    }

    public C0M6C(int i) {
        this.a = i;
    }
}
