package X;

import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.familiar.param.FTFeedCRUDScene;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.Deprecated;

/* renamed from: X.0cdi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC1023790cdi extends IAbility {
    List<FamiliarFeed> H60(FTFeedCRUDScene fTFeedCRUDScene);

    boolean Nf0(String str, FTFeedCRUDScene fTFeedCRUDScene);

    List<Aweme> ct(FTFeedCRUDScene fTFeedCRUDScene);

    @Deprecated(message = "FTFeedOptExp 全量后删除")
    void deleteItemByUid(String str);

    boolean gt0(Aweme aweme, int i, int i2, FTFeedCRUDScene fTFeedCRUDScene);

    boolean j30();

    boolean qn0();

    void rN(Aweme aweme, int i, int i2, FTFeedCRUDScene fTFeedCRUDScene);

    @Deprecated(message = "FTFeedOptExp 全量后删除")
    void zF(int i, Aweme aweme);
}
