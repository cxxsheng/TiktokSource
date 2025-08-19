package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0cVP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC1018640cVP extends RecyclerView.ViewHolder {
    public abstract void h2(C1018670cVS c1018670cVS, C1018590cVK c1018590cVK);

    public void i2(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
    }

    public void onDetachedFromWindow() {
    }

    public void onViewAttachedToWindow() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1018640cVP(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}
