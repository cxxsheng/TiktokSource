package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.regex.Pattern;

/* renamed from: X.1GI3, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GI3 extends C1GIA {
    public final ArrayList<Pattern> LIZJ = new ArrayList<>();
    public final Collection<String> LIZLLL;

    @Override // X.C1GIA
    public final boolean LIZIZ(C1GI8 c1gi8) {
        C1GI6 c1gi6LIZ = c1gi8.LIZ(this);
        if (super.LIZIZ(c1gi8) && c1gi6LIZ.LIZIZ) {
            return true;
        }
        return false;
    }

    public C1GI3(Collection<String> collection) {
        this.LIZLLL = collection;
        Iterator<String> it = collection.iterator();
        while (it.hasNext()) {
            try {
                this.LIZJ.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(it.next()));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.rul3.fff.nod.MatchesGraphNode", "<i", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.C1GIA
    public final void LJ(C1GI8 c1gi8, C1GIA c1gia) {
        c1gi8.LIZ(this).LIZ = true;
        C1GI6 c1gi6LIZ = c1gi8.LIZ(this);
        try {
            String str = (String) c1gia.LIZLLL(c1gi8);
            Iterator<Pattern> it = this.LIZJ.iterator();
            while (it.hasNext()) {
                if (it.next().matcher(str).matches()) {
                    c1gi6LIZ.LIZIZ = true;
                    return;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.rul3.fff.nod.MatchesGraphNode", "onVisit", "java/lang/Exception", ProfileManager.VERSION);
            c1gi6LIZ.LIZIZ = false;
        }
    }
}
