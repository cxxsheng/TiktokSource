package X;

import android.os.Bundle;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0km3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1336480km3 {
    public final Bundle LIZ;

    public AbstractC1336480km3() {
        this(new Bundle(), "");
    }

    public /* synthetic */ AbstractC1336480km3(Bundle bundle) {
        this(bundle, "");
    }

    public AbstractC1336480km3(Bundle bundleP, String fromWhereDoc) {
        Intrinsics.checkNotNullParameter(bundleP, "bundleP");
        Intrinsics.checkNotNullParameter(fromWhereDoc, "fromWhereDoc");
        this.LIZ = bundleP;
        new LinkedHashMap();
        if (fromWhereDoc.length() > 0) {
            bundleP.putString("from_where_doc_intent_key", fromWhereDoc);
        }
    }
}
