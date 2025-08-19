package X;

import android.content.Context;
import android.database.Cursor;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.Mode;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.fastscroll.ImFastScrollRecyclerView;
import java.util.List;

/* renamed from: X.0M6G, reason: invalid class name */
/* loaded from: classes6.dex */
public interface C0M6G {
    RecyclerView.Adapter<RecyclerView.ViewHolder> LIZ();

    void LIZIZ(List list);

    void LIZJ(C0M6Y c0m6y);

    void LIZLLL(Context context, MediaChooseViewModel2 mediaChooseViewModel2, ImFastScrollRecyclerView imFastScrollRecyclerView);

    void LJ(Mode mode, FragmentManager fragmentManager);

    void LJFF(Cursor cursor);

    void notifyDataSetChanged();
}
