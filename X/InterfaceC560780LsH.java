package X;

import android.content.Intent;
import android.database.Cursor;
import androidx.activity.result.ActivityResultLauncher;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import java.util.List;

/* renamed from: X.0LsH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public interface InterfaceC560780LsH {
    RecyclerView.Adapter<MediaChooseViewHolder2> LIZ();

    void LIZIZ(List<MediaModel> list);

    void LIZJ(Cursor cursor);

    void LIZLLL(MediaChooseViewModel2 mediaChooseViewModel2, ActivityResultLauncher<Intent> activityResultLauncher, String str);

    int getItemCount();

    void notifyDataSetChanged();
}
