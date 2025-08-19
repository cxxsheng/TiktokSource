package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.ad.hybrid.impl.AdHybridParamsPacker;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qQg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1553870qQg extends AbstractC1553880qQh {
    public static final /* synthetic */ int LIZIZ = 0;

    public final Bundle LIZIZ() {
        ArrayList arrayList;
        Lazy lazy = AdHybridParamsPacker.LIZ;
        Bundle bundle = this.LIZ;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Lazy lazy2 = AdHybridParamsPacker.LIZIZ;
        synchronized (lazy2.getValue()) {
            arrayList = new ArrayList((ArrayList) lazy2.getValue());
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC1553860qQf) it.next()).LIZ(bundle);
        }
        return this.LIZ;
    }

    public final C1553870qQg LIZ(int i) {
        this.LIZ.putInt("bundle_app_ad_from", i);
        return this;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1553870qQg(Bundle bundle) {
        super(bundle);
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }
}
