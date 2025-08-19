package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aRl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C939500aRl extends ViewModel {
    public static final /* synthetic */ int c = 0;
    public final List<String> a = new ArrayList();
    public final PublishSubject<C0AZJ> b;

    public C939500aRl() {
        PublishSubject<C0AZJ> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.b = publishSubjectCreate;
    }

    public final void Yk1(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShow ");
        sb.append(str);
        sb.append(", [");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(this.a, null, null, null, 0, null, null, 63, null));
        sb.append(']');
        C939510aRm.LIZ("cf_pop", StringBuilderCache.release(sb));
        if (str.length() == 0) {
            return;
        }
        ((ArrayList) this.a).add(str);
        if (((ArrayList) this.a).size() == 1) {
            C939510aRm.LIZ("cf_pop", "on first popView show");
            this.b.onNext(new C0AZJ(true, str));
        }
    }

    public final void onDismiss(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDismiss ");
        sb.append(str);
        sb.append(", [");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(this.a, null, null, null, 0, null, null, 63, null));
        sb.append(']');
        C939510aRm.LIZ("cf_pop", StringBuilderCache.release(sb));
        if (str.length() == 0) {
            return;
        }
        ArrayList arrayList = (ArrayList) this.a;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (listIterator.hasPrevious()) {
            if (Intrinsics.areEqual(listIterator.previous(), str)) {
                int iNextIndex = listIterator.nextIndex();
                if (iNextIndex >= 0) {
                    ((ArrayList) this.a).remove(iNextIndex);
                    if (((ArrayList) this.a).size() == 0) {
                        C939510aRm.LIZ("cf_pop", "on last popView hide");
                        this.b.onNext(new C0AZJ(false, str));
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }
}
