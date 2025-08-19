package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import java.util.List;

/* renamed from: X.0MlK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public interface InterfaceC581950MlK {
    CellInteract LIZ();

    void LIZIZ(View.OnTouchListener onTouchListener);

    <C extends InterfaceC1710670uVa<?>> C LIZJ(Class<C> cls);

    void LIZLLL(C0MFH c0mfh);

    List<InterfaceC1710670uVa<? extends C05I4>> LJ();

    <T extends InterfaceC1710680uVb> T LJFF(Class<T> cls);

    void LJI(C1710630uVW c1710630uVW);

    int LJII();

    FragmentActivity getActivity();

    View getContentView();

    Context getContext();

    LifecycleOwner getLifecycleOwner();

    RecyclerView getRecyclerView();

    void setLongClickListener(View.OnLongClickListener onLongClickListener);
}
