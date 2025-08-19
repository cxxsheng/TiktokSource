package X;

import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;

/* renamed from: X.1DbQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public interface InterfaceC2263211DbQ extends IAbility {
    C1DZN jq();

    void onItemDeleted(int i);

    void onItemInserted(List<Aweme> list, int i);

    boolean tryRefreshList();
}
