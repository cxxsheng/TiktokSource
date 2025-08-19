package X;

import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.proto.ImDynamicPatch;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* renamed from: X.0uil, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public interface InterfaceC1718840uil {
    int LIZ();

    void LIZIZ(int i, int i2, ImDynamicPatch imDynamicPatch, String str);

    void LIZJ(String str);

    void LIZLLL(int i, int i2, String str);

    void LJ(String str);

    void LJFF(String str);

    void LJI(RecyclerView recyclerView, SessionInfo sessionInfo, Pair pair);

    void LJII(C1721390ums c1721390ums);

    void LJIIIIZZ(List list, SessionInfo sessionInfo, Context context);

    boolean LJIIIZ(String str);

    void LJIIJ();

    C2323381FqH LJIIJJI();

    void LJIIL(RecyclerView recyclerView, int i, SessionInfo sessionInfo, boolean z, int i2, Pair pair);

    Uri LJIILIIL(String str);

    void LJIILJJIL(Context context, Conversation conversation);

    void LJIILL(FragmentActivity fragmentActivity, String str, String str2, int i, Long l, HashMap map, boolean z, SessionInfo sessionInfo);

    void LJIILLIIL(String str, Map map);

    boolean checkGeckoIsExists(String str);

    void clearBulletCache(String str);
}
