package X;

import com.bytedance.android.shopping.mall.homepage.card.flexible.ECMallFlexibleNativeCard;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mzv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C591000Mzv {
    public final List<C590980Mzt> LIZ = new ArrayList();
    public final List<C590990Mzu> LIZIZ = new ArrayList();

    public final void LIZ(ECMallFlexibleNativeCard holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Iterator<C590980Mzt> it = this.LIZ.iterator();
        while (it.hasNext()) {
            holder.p2(it.next());
        }
        for (C590990Mzu c590990Mzu : this.LIZIZ) {
            holder.sendGlobalCardEvent(c590990Mzu.LIZ(), c590990Mzu.LIZIZ());
        }
    }
}
