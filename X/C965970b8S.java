package X;

import com.ss.android.ugc.aweme.experiment.VideoBottomMaskExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b8S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965970b8S {
    public final List<InterfaceC965980b8T> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C965970b8S(List<? extends InterfaceC965980b8T> eventList) {
        Intrinsics.checkNotNullParameter(eventList, "eventList");
        this.LIZ = eventList;
    }

    public static boolean LIZIZ(Aweme aweme) {
        Lazy lazy = VideoBottomMaskExp.LIZIZ;
        if (((C959350axm) lazy.getValue()).LIZ() > 0) {
            if (!((C959350axm) lazy.getValue()).LIZLLL() || (((C959350axm) lazy.getValue()).LIZLLL() && aweme.isAd())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean LIZ(Aweme aweme) {
        List<InterfaceC965980b8T> list = this.LIZ;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((InterfaceC965980b8T) it.next()).LJJIFFI(aweme)) {
                    return false;
                }
            }
        }
        return true;
    }
}
