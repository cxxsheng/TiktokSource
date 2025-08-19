package X;

import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import io.reactivex.subjects.PublishSubject;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EnB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C379260EnB {
    public final String LIZ;
    public final Map<UCTable, Long> LIZIZ;
    public final Set<UCTable> LIZJ;
    public final PublishSubject<Pair<UCTable, Boolean>> LIZLLL;

    public C379260EnB(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZ = uid;
        this.LIZIZ = new LinkedHashMap();
        this.LIZJ = new LinkedHashSet();
        PublishSubject<Pair<UCTable, Boolean>> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LIZLLL = publishSubjectCreate;
    }
}
