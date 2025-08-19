package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10BO, reason: invalid class name */
/* loaded from: classes33.dex */
public abstract class C10BO extends AbstractC192398108r<C19244910Aq> {
    public static final float e = AppContextManager.INSTANCE.getApplicationContext().getResources().getDisplayMetrics().density;
    public Integer c;
    public int d;

    public void j2() {
    }

    public void k2() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10BO(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    public static int i2(Integer num) {
        int iIntValue;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        return (int) ((iIntValue * e) + 0.5f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void h2(RecyclerView mRecyclerView, C19244910Aq section, int i) {
        Intrinsics.checkNotNullParameter(mRecyclerView, "mRecyclerView");
        Intrinsics.checkNotNullParameter(section, "section");
        this.a = section;
        this.b = false;
        this.c = Integer.valueOf(i);
    }
}
