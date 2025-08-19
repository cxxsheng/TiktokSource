package X;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UpM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C788290UpM<T> implements Observer {
    public static final C788290UpM<T> a = new C788290UpM<>();

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        List list = (List) obj;
        ArrayList arrayList = (ArrayList) C1312800k9r.l;
        arrayList.clear();
        Intrinsics.checkNotNull(list);
        arrayList.addAll(list);
    }
}
