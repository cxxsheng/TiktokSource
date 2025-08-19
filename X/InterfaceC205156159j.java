package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeFoldStruct;
import java.util.List;

/* renamed from: X.159j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public interface InterfaceC205156159j {
    boolean canShowTopFold();

    RecyclerView.ViewHolder createGeneralNotificationHolder(ViewGroup viewGroup, int i);

    String getPageEnterFrom();

    RecyclerView.LayoutManager getRecyclerViewLayoutManager();

    List<NoticeFoldStruct> getTopFoldList();

    void handleClickFoldNotice(NoticeFoldStruct noticeFoldStruct);

    void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, BaseNotice baseNotice, String str, int i, int i2, int i3);
}
