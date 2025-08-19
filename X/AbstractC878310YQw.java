package X;

import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;

/* renamed from: X.0YQw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC878310YQw extends AbstractC878150YQg {
    public abstract String LJFF(ItemMobParam itemMobParam);

    @Override // X.AbstractC878150YQg
    public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) {
        if (AppMonitor.INSTANCE.getCurrentActivity() instanceof InterfaceC1181330gjo) {
            return LJFF(itemMobParam);
        }
        return "";
    }
}
