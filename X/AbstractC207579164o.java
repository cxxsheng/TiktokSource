package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.poi.model.AlbumTabListModel;
import com.ss.android.ugc.aweme.poi.model.PoiPhoto;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.164o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public abstract class AbstractC207579164o extends RecyclerView.ViewHolder {
    public int a;
    public C0WEQ b;

    public abstract void LJJIZ();

    public void h2(C20646115js itemData, int i, int i2, List<AlbumTabListModel> subTabItemList, int i3, int i4) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(subTabItemList, "subTabItemList");
    }

    public abstract void i2(PoiPhoto poiPhoto, int i, int i2);

    public boolean j2() {
        return false;
    }

    public abstract void k2();

    public abstract void l2();

    public abstract void m2();

    public void o2(int i, int i2) {
    }

    public abstract void onDestroy();

    public abstract void p2();

    public abstract void q2();

    public void r2(int i) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC207579164o(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = -1;
    }
}
