package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.discover.widget.HotSearchTitleTextView;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.legacy.discover.adapter.HotSearchImageItemNewViewHolder_ViewBinding;

/* renamed from: X.0kMo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1320830kMo extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int g = 0;
    public RemoteImageView a;
    public View b;
    public HotSearchTitleTextView c;
    public LogPbBean d;
    public final String e;
    public final InterfaceC1320880kMt f;

    public C1320830kMo(View view, String str, InterfaceC1320880kMt interfaceC1320880kMt) {
        super(view);
        new HotSearchImageItemNewViewHolder_ViewBinding(this, view);
        this.e = str;
        this.f = interfaceC1320880kMt;
    }
}
