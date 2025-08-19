package X;

import com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZOd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C903080ZOd {
    public final List<C903100ZOf> LIZ = new ArrayList();
    public C903100ZOf LIZIZ;

    public final void LIZ() {
        C903100ZOf c903100ZOf = this.LIZIZ;
        if (c903100ZOf != null) {
            c903100ZOf.LIZ.reset();
            c903100ZOf.LIZIZ = null;
            InterfaceC903120ZOh interfaceC903120ZOh = c903100ZOf.LIZJ;
            if (interfaceC903120ZOh != null) {
                interfaceC903120ZOh.LIZ();
            }
            c903100ZOf.LIZJ = null;
        }
        this.LIZIZ = null;
    }

    public final boolean LIZJ(String str, LivePlayerLayoutContext layoutContext) {
        Object next;
        Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
        C903100ZOf c903100ZOf = this.LIZIZ;
        if (c903100ZOf != null) {
            if (C903100ZOf.LIZ(c903100ZOf.LIZ, str, layoutContext) != null) {
                return true;
            }
            LIZ();
        }
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C903100ZOf c903100ZOf2 = (C903100ZOf) next;
                c903100ZOf2.getClass();
                if (C903100ZOf.LIZ(c903100ZOf2.LIZ, str, layoutContext) != null) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C903100ZOf c903100ZOf3 = (C903100ZOf) next;
        this.LIZIZ = c903100ZOf3;
        if (c903100ZOf3 == null) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x00dc, code lost:
    
        if (r14 != 2) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.livesdkapi.model.PlayerMainApplyConfig LIZIZ(java.lang.String r18, com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext r19, X.C903210ZOq r20, java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C903080ZOd.LIZIZ(java.lang.String, com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext, X.0ZOq, java.lang.String):com.bytedance.android.livesdkapi.model.PlayerMainApplyConfig");
    }
}
