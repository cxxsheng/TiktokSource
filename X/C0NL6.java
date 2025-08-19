package X;

import X.C0NPE;
import android.graphics.Rect;
import android.view.View;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NL6, reason: invalid class name */
/* loaded from: classes7.dex */
public abstract class C0NL6<T extends C0NPE> extends C0NL7 {
    public static final float q = DimensUtilKt.getDpFloat(1);
    public T p;

    public abstract void l2(T t2);

    public boolean o2() {
        return this instanceof C596700NLt;
    }

    public void p2() {
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onUnbind() {
        super.onUnbind();
        p2();
        this.p = null;
    }

    public Rect m2(int i) {
        return new Rect(0, 0, 0, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NL6(final View view) {
        new BaseViewHolder(view) { // from class: X.0NL7
            @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
            public final boolean needScrollEvent() {
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(view);
                Intrinsics.checkNotNullParameter(view, "view");
            }
        };
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onBind(Object obj, String itemId, ECHybridListVO.ECHybridListItemConfig eCHybridListItemConfig) {
        Object objLIZ;
        T t2;
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        if (obj instanceof C606740NkD) {
            objLIZ = ((C606740NkD) obj).LIZ();
        } else {
            objLIZ = obj;
        }
        super.onBind(objLIZ, itemId, eCHybridListItemConfig);
        if ((objLIZ instanceof C0NPE) && (t2 = (T) objLIZ) != null) {
            l2((C0NPE) objLIZ);
            this.p = t2;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("window vo data can not be null, holder is ");
        sb.append(getClass());
        sb.append(", data = ");
        sb.append(obj);
        ECExceptionMonitor.ensureNotReachHere(new Exception(StringBuilderCache.release(sb)));
    }
}
