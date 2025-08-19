package X;

import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B2l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public abstract class AbstractC285920B2l {
    public final C2284211EMe LIZ;
    public final C286050B2y LIZIZ;
    public final List<String> LIZJ;
    public final LinkedList<FeedItem> LIZLLL;
    public FeedExtra LJ;
    public int LJFF;
    public int LJI;

    public abstract String LIZ(int i);

    public abstract String LIZIZ();

    public abstract void LIZJ();

    public abstract String LIZLLL();

    public abstract String LJ(String str);

    public abstract String LJFF();

    public abstract long LJI();

    public AbstractC285920B2l(C2284211EMe itemTab, C286050B2y tabListModel) {
        Intrinsics.checkNotNullParameter(itemTab, "itemTab");
        Intrinsics.checkNotNullParameter(tabListModel, "tabListModel");
        this.LIZ = itemTab;
        this.LIZIZ = tabListModel;
        this.LIZJ = Arrays.asList("homepage_follow", "homepage_follow_ecom", "homepage_ecom_follow");
        this.LIZLLL = new LinkedList<>();
        FeedExtra feedExtra = new FeedExtra();
        feedExtra.hasMore = true;
        this.LJ = feedExtra;
    }
}
