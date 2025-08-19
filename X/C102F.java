package X;

import com.ss.android.ugc.aweme.recuser.core.model.RecUserRepository;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.102F, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C102F implements C100C {
    public final C102G LIZ;
    public final /* synthetic */ RecUserRepository LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C100C
    public final List<C100K> LIZ(List<? extends C100K> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (this.LIZ.LIZ && this.LIZIZ.LJ == 1 && (true ^ list.isEmpty())) {
            List<C100K> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            mutableList.add(0, new C100M(this.LIZIZ.LIZJ()));
            return mutableList;
        }
        return list;
    }

    public C102F(RecUserRepository recUserRepository, C102G config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZIZ = recUserRepository;
        this.LIZ = config;
    }
}
