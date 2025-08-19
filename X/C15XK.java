package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15XK, reason: invalid class name */
/* loaded from: classes38.dex */
public abstract class C15XK extends RecyclerView.ViewHolder {
    public final C15XH a;

    public abstract void h2(int i, C15X9 c15x9, int i2, String str, JsonObject jsonObject, JsonObject jsonObject2);

    public abstract void i2();

    public abstract void onCreate();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15XK(View itemView, C15XN c15xn) {
        C15XL c15xlLIZLLL;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (c15xn != null) {
            c15xlLIZLLL = c15xn.LIZLLL();
        } else {
            c15xlLIZLLL = null;
        }
        this.a = c15xlLIZLLL;
    }
}
