package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.CardFrameAttr;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTabInfo;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* renamed from: X.0bWX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC980900bWX extends InterfaceC983710bb4 {
    void AF(Integer num, Integer num2, boolean z, int i, int i2);

    void CE(int i, int i2);

    Pair<Integer, Integer> Cy0();

    View F5(String str);

    void Fb(int i);

    String G7();

    int J6();

    boolean Jd(String str);

    Map<String, String> Je();

    Integer LJII();

    void LJLZ(RecyclerView.OnScrollListener onScrollListener);

    boolean Nf();

    View Re(int i);

    int SC();

    void TO0(Integer num, boolean z, int i, int i2);

    void WP0(InterfaceC983760bb9 interfaceC983760bb9);

    void aO(InterfaceC983770bbA interfaceC983770bbA);

    boolean bj(String str);

    boolean eb(String str);

    void fd1(int i, int i2, CardFrameAttr cardFrameAttr);

    RecyclerView gX();

    int getScrollOffset();

    List<InterfaceC983900bbN> ha();

    boolean i5(String str);

    void j5(boolean z);

    void kb(Integer num);

    List<FeedTabInfo> o7();

    void removeScrollListener(RecyclerView.OnScrollListener onScrollListener);

    void showLoading();

    C978060bRx ta();

    InterfaceC983250baK vi1(int i);
}
