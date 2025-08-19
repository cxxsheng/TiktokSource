package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BAr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public abstract class AbstractC288060BAr<T extends BaseSticker> extends RecyclerView.ViewHolder {
    public abstract void h2(T t2, boolean z);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC288060BAr(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
    }
}
