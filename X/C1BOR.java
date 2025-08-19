package X;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BOR, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BOR {
    public static final List<C1BOS> LIZ;

    static {
        ArrayList arrayList = new ArrayList();
        LIZ = arrayList;
        arrayList.add(new C1BOS() { // from class: X.1BOQ
            @Override // X.C1BOS
            public final void tag() {
            }

            @Override // X.C1BOS
            public final void LIZ(List<C2208231BNy> list) {
                boolean z;
                C806920VeJ.LIZIZ.LIZLLL("LiveChannelPluginInstallDefaultHandler", "check_live_plugin");
                Object obj = null;
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (Intrinsics.areEqual(((C1BNK) next).LIZLLL(), "homepage_tablive")) {
                            obj = next;
                            break;
                        }
                    }
                }
                C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("contains_homepage_live: ");
                if (obj != null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                c806920VeJ.LIZLLL("LiveChannelPluginInstallDefaultHandler", StringBuilderCache.release(sb));
                if (obj != null && !LiveOuterService.LLLLLLIL().LLIIJI()) {
                    if (list != null) {
                        list.remove(obj);
                    }
                    c806920VeJ.LIZLLL("LiveChannelPluginInstallDefaultHandler", "remove_live_tab");
                }
            }
        });
    }

    public static void LIZ(List list) {
        Iterator it = ((ArrayList) LIZ).iterator();
        while (it.hasNext()) {
            C1BOS c1bos = (C1BOS) it.next();
            try {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                c1bos.LIZ(list);
                C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                c1bos.tag();
                sb.append("LiveChannelPluginInstallDefaultHandler");
                sb.append(" consume ");
                sb.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
                sb.append("ms");
                c806920VeJ.LIZLLL("HomeTabDefaultDataPreHandler", StringBuilderCache.release(sb));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tab.dat.hom40", "pr", "java/lang/Exception", ProfileManager.VERSION);
                C806920VeJ c806920VeJ2 = C806920VeJ.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("pre handle failed. ");
                sb2.append(e.getMessage());
                c806920VeJ2.LIZ("HomeTabDefaultDataPreHandler", StringBuilderCache.release(sb2));
            }
        }
    }
}
