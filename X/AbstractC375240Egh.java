package X;

import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Egh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public abstract class AbstractC375240Egh implements InterfaceC375460Eh3 {
    public final LinkedHashMap<String, IMContact> a;
    public final int b;

    public boolean LIZJ() {
        return false;
    }

    public List<IMContact> LIZLLL() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public List<IMContact> LJ() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public AbstractC375240Egh(LinkedHashMap<String, IMContact> selectedMap, int i) {
        Intrinsics.checkNotNullParameter(selectedMap, "selectedMap");
        this.a = selectedMap;
        this.b = i;
    }
}
