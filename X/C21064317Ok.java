package X;

import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.subjects.PublishSubject;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Ok, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21064317Ok<T> {
    public final int LIZ;
    public final ArrayDeque<T> LIZIZ;
    public final PublishSubject<T> LIZJ;
    public final String LIZLLL;

    public final void LIZ(T item) {
        Intrinsics.checkNotNullParameter(item, "item");
        while (this.LIZIZ.size() >= this.LIZ) {
            this.LIZIZ.removeFirst();
        }
        this.LIZIZ.add(item);
        this.LIZJ.onNext(item);
    }

    public C21064317Ok(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = 10;
        this.LIZIZ = new ArrayDeque<>();
        PublishSubject<T> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LIZJ = publishSubjectCreate;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LivePet/CachedEvent/");
        sb.append(name);
        this.LIZLLL = StringBuilderCache.release(sb);
    }
}
