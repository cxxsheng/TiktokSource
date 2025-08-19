package X;

import com.bytedance.android.shopping.api.mall.model.MallCategoryTab;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.tablayout.MallCategoryTabLogicComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N7a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC592870N7a implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ MallCategoryTabLogicComponent a;
    public final /* synthetic */ String b;

    public RunnableC592870N7a(MallCategoryTabLogicComponent mallCategoryTabLogicComponent, String str) {
        this.a = mallCategoryTabLogicComponent;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List<MallCategoryTab> listLIZJ = this.a.LIZJ();
        if (listLIZJ != null) {
            String str = this.b;
            Iterator<MallCategoryTab> it = listLIZJ.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next().getTabId(), str)) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    i = -1;
                    break;
                }
            }
            this.a.k.LIZ(i);
        }
    }
}
