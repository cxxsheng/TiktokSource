package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.util.DataFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.01g6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C436301g6 {
    public static final List<String> LIZ(String str, char c) {
        return LIZIZ(str, c, DataFilter.LIZLLL);
    }

    public static final <T> List<T> LIZIZ(String str, char c, Function1<? super String, ? extends T> transform) {
        boolean z;
        T tInvoke;
        boolean z2;
        Intrinsics.checkNotNullParameter(transform, "transform");
        ArrayList arrayList = new ArrayList();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return arrayList;
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsKt.trim((CharSequence) str).toString(), new char[]{c}, false, 0, 6, (Object) null);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator<T> it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList2.add(StringsKt__StringsKt.trim((CharSequence) it.next()).toString());
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((String) next).length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                arrayList3.add(next);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            try {
                tInvoke = transform.invoke(it3.next());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.sd.uti.KotlinUtilsKt", "splitToListBy", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (tInvoke == null) {
                tInvoke = null;
            }
            if (tInvoke != null) {
                arrayList4.add(tInvoke);
            }
        }
        Iterator it4 = arrayList4.iterator();
        while (it4.hasNext()) {
            Object next2 = it4.next();
            if (!arrayList.contains(next2)) {
                arrayList.add(next2);
            }
        }
        return arrayList;
    }
}
