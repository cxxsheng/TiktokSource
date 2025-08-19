package X;

import android.content.Context;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0TVg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C752050TVg {
    public static C429090GlM LIZ(String str, WeakReference weakReference) {
        String string;
        Context context = (Context) weakReference.get();
        if (context != null) {
            string = context.getString(R.string.__res_0x7f11261f);
        } else {
            string = null;
        }
        return new C429090GlM(-301, string, null, true, 4, CollectionsKt__CollectionsKt.listOfNotNull(str), 32);
    }
}
