package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert.InsertBizType;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert.InsertPosition;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert.InsertType;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14IC, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14IC extends C14ID {
    public final List<Aweme> LIZJ;
    public final InsertPosition LIZLLL;
    public final int LJ;

    public C14IC() {
        throw null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C14IC(List list, InsertPosition insertPosition, int i, InsertBizType insertBizType, Map map, int i2) {
        insertPosition = (i2 & 2) != 0 ? InsertPosition.VISIBLE_CENTER : insertPosition;
        i = (i2 & 8) != 0 ? -1 : i;
        map = (i2 & 64) != 0 ? null : map;
        Intrinsics.checkNotNullParameter(insertPosition, "insertPosition");
        Intrinsics.checkNotNullParameter(insertBizType, "insertBizType");
        super(InsertType.LOCAL, insertBizType, map);
        this.LIZJ = list;
        this.LIZLLL = insertPosition;
        this.LJ = i;
    }
}
