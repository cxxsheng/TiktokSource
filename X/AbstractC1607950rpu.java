package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.bytedance.android.livesdk.chatroom.msgboard.VSMsgBoardDress;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rpu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1607950rpu<T, VH extends RecyclerView.ViewHolder> extends C0XF0<T, VH> {
    public final CopyOnWriteArrayList<String> b = new CopyOnWriteArrayList<>();

    public abstract void LJIIIIZZ(View view, VSMsgBoardDress vSMsgBoardDress);

    public final int LJII(VSMsgBoardDress itemData) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        int size = this.a.a.size();
        for (int i = 0; i < size; i++) {
            if (Intrinsics.areEqual(this.a.a.get(i), itemData)) {
                return i;
            }
        }
        return -1;
    }
}
