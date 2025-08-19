package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Abv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2187081Abv {
    public String LIZ;
    public C2187191Ac6 LIZIZ;
    public C2187191Ac6 LIZJ;
    public C2187191Ac6 LIZLLL;
    public final boolean LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C2187081Abv() {
        this(null, 0 == true ? 1 : 0, false, 31);
    }

    public final String LIZ() {
        String str;
        ArrayList arrayList = new ArrayList();
        C2187191Ac6 c2187191Ac6 = this.LIZIZ;
        if (c2187191Ac6 != null) {
            arrayList.add(c2187191Ac6);
        }
        C2187191Ac6 c2187191Ac62 = this.LIZJ;
        if (c2187191Ac62 != null) {
            arrayList.add(c2187191Ac62);
        }
        C2187191Ac6 c2187191Ac63 = this.LIZLLL;
        if (c2187191Ac63 != null) {
            arrayList.add(c2187191Ac63);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(':');
        String strRelease = StringBuilderCache.release(sb);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C2187191Ac6 c2187191Ac64 = (C2187191Ac6) it.next();
            String str2 = c2187191Ac64.LJFF;
            if (str2 != null && !Intrinsics.areEqual(str2, "single")) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append('_');
                sb2.append(c2187191Ac64.LJFF);
                sb2.append('_');
                strRelease = StringBuilderCache.release(sb2);
            }
            if (c2187191Ac64.LIZIZ()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                sb3.append(c2187191Ac64.LIZ());
                sb3.append('_');
                sb3.append(c2187191Ac64.LIZJ());
                strRelease = StringBuilderCache.release(sb3);
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(strRelease);
                sb4.append(c2187191Ac64.LIZLLL());
                sb4.append('_');
                if (c2187191Ac64.LJ()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                sb4.append(str);
                strRelease = StringBuilderCache.release(sb4);
            }
        }
        return strRelease;
    }

    public /* synthetic */ C2187081Abv(String str, C2187191Ac6 c2187191Ac6, boolean z, int i) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : c2187191Ac6, null, null, (i & 16) != 0 ? false : z);
    }

    public C2187081Abv(String str, C2187191Ac6 c2187191Ac6, C2187191Ac6 c2187191Ac62, C2187191Ac6 c2187191Ac63, boolean z) {
        this.LIZ = str;
        this.LIZIZ = c2187191Ac6;
        this.LIZJ = c2187191Ac62;
        this.LIZLLL = c2187191Ac63;
        this.LJ = z;
    }
}
