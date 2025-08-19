package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.DateUtils;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cTq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1017670cTq implements InterfaceC1007240cD1<List<? extends Aweme>> {
    public boolean LIZ;
    public final Keva LIZIZ;

    @Override // X.InterfaceC1007240cD1
    public final void LIZ() {
        this.LIZ = false;
    }

    public C1017670cTq() {
        Keva repo = Keva.getRepo("nearby_feed_topic_card_entry");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        this.LIZIZ = repo;
    }

    @Override // X.InterfaceC1007240cD1
    public final void LIZIZ(List<? extends Aweme> list) {
        List<? extends Aweme> list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            for (Object obj : list2) {
                if (((Aweme) obj).getChallengeCardStruct() != null) {
                    if (obj != null) {
                        this.LIZ = !DateUtils.isSameDay(this.LIZIZ.getLong("key_nearby_feed_topic_card_show", 0L));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        this.LIZ = false;
    }
}
