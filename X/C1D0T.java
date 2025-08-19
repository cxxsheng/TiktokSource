package X;

import android.content.res.Configuration;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabStatus;
import java.util.List;

/* renamed from: X.1D0T, reason: invalid class name */
/* loaded from: classes44.dex */
public interface C1D0T extends InterfaceC2252981D0b {
    SocialTabStatus LJJJI();

    void LLILZLL();

    void LLIZ(Configuration configuration);

    int LLJ();

    InterfaceC2252991D0c LLJI();

    void LLJIJIL(C1D0V c1d0v);

    void LLJILJIL(Object obj);

    void LLJILLL(Fragment fragment, Observer observer);

    void LLJJ(SocialTabStatus socialTabStatus);

    RecyclerView LLJJIII();

    List<Object> getAdapterData();
}
