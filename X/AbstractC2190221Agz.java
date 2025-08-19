package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.miniluna.collection.LunaUserPlaylistAdapter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Agz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public abstract class AbstractC2190221Agz extends RecyclerView.ViewHolder {
    public abstract void h2(AbstractC2190231Ah0 abstractC2190231Ah0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2190221Agz(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    public void i2(AbstractC2190231Ah0 showInfo, LunaUserPlaylistAdapter.ItemUpdatePayLoad itemUpdatePayLoad) {
        Intrinsics.checkNotNullParameter(showInfo, "showInfo");
        h2(showInfo);
    }
}
