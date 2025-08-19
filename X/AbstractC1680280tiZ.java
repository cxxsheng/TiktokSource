package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.nita.api.INitaView;
import com.bytedance.nita.api.NitaThreadMode;
import com.bytedance.nita.api.TtlType;
import com.bytedance.nita.view.NitaViewFactory;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0tiZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1680280tiZ implements INitaView {
    public final ArrayList<Integer> a = new ArrayList<>();

    @Override // com.bytedance.nita.api.INitaView
    public final Object acquireLock(int i) {
        return this;
    }

    @Override // com.bytedance.nita.api.INitaView
    public NitaThreadMode threadMode() {
        return NitaThreadMode.SINGLE;
    }

    @Override // com.bytedance.nita.api.INitaView
    public final TtlType ttlType() {
        return TtlType.ACTIVITY_DESTORY;
    }

    @Override // com.bytedance.nita.api.INitaView
    public NitaViewFactory viewFactory() {
        return C1300930jqi.LIZ;
    }

    @Override // com.bytedance.nita.api.INitaView
    public int[] layoutResIds() {
        return CollectionsKt___CollectionsKt.toIntArray(this.a);
    }

    @Override // com.bytedance.nita.api.INitaView
    public ViewGroup parent(Context context) {
        return new FrameLayout(context);
    }

    @Override // com.bytedance.nita.api.INitaView
    public final View getView(int i, Activity activity, boolean z) {
        return C1680320tid.LIZ(this, i, activity, z);
    }
}
