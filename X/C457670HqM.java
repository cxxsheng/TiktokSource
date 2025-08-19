package X;

import android.content.IntentFilter;
import java.util.Comparator;

/* renamed from: X.0HqM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C457670HqM implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int priority = ((IntentFilter) obj).getPriority();
        int priority2 = ((IntentFilter) obj2).getPriority();
        if (priority > priority2) {
            return -1;
        }
        if (priority < priority2) {
            return 1;
        }
        return 0;
    }
}
