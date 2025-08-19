package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i10, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1230430i10 implements InterfaceC1230490i16 {
    public final ArrayList<InterfaceC1230490i16> LIZ = new ArrayList<>();

    @Override // X.InterfaceC1230490i16
    public final void unBind() {
        Iterator<InterfaceC1230490i16> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().unBind();
        }
    }

    @Override // X.InterfaceC1230490i16
    public final void LIZ(Aweme aweme, Integer num) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Iterator<InterfaceC1230490i16> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(aweme, num);
        }
    }
}
