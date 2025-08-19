package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommandData;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h99, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1197040h99<T> {
    public final HashSet<InterfaceC535040Krr<T>> LIZ = new HashSet<>();
    public final ConcurrentLinkedDeque<C1197110h9G<T>> LIZIZ = new ConcurrentLinkedDeque<>();
    public final ConcurrentLinkedDeque<C1197110h9G<T>> LIZJ = new ConcurrentLinkedDeque<>();
    public final ConcurrentLinkedDeque<C1197110h9G<String>> LIZLLL = new ConcurrentLinkedDeque<>();
    public final ConcurrentLinkedDeque<C1197110h9G<String>> LJ = new ConcurrentLinkedDeque<>();
    public final C1197050h9A LJFF = new InterfaceC1197350h9e(this) { // from class: X.0h9A
        public final /* synthetic */ AbstractC1197040h99<T> LIZ;

        @Override // X.InterfaceC1197350h9e
        public final void LIZ() {
        }

        {
            this.LIZ = this;
        }

        @Override // X.InterfaceC1197350h9e
        public void onEvent(String str, String str2, String data) {
            AiStreamCommandData aiStreamCommandDataLIZ;
            Intrinsics.checkNotNullParameter(data, "data");
            try {
                AbstractC1197040h99<T> abstractC1197040h99 = this.LIZ;
                abstractC1197040h99.getClass();
                if (Intrinsics.areEqual(str2, "done")) {
                    aiStreamCommandDataLIZ = null;
                } else {
                    aiStreamCommandDataLIZ = abstractC1197040h99.LIZ(data);
                }
                C1197110h9G c1197110h9G = new C1197110h9G(str, str2, aiStreamCommandDataLIZ);
                this.LIZ.LIZJ.add(c1197110h9G);
                this.LIZ.LIZIZ.add(c1197110h9G);
                this.LIZ.LJ.add(new C1197110h9G<>(str, str2, data));
                this.LIZ.onEvent(str, str2, aiStreamCommandDataLIZ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.sse.com.SearchStreamDataRepo$stringHandler$1", "oe", "java/lang/Exception", ProfileManager.VERSION);
                this.LIZ.LIZJ(e);
                SearchTool.LJIIL("SearchCommonCustomCrash", e);
            }
        }
    };

    public abstract AiStreamCommandData LIZ(String str);

    public abstract boolean LIZIZ(Map<String, ? extends Object> map, Map<String, ? extends Object> map2);

    public final void LIZJ(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        Iterator<InterfaceC535040Krr<T>> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onError(e);
        }
    }

    public final void onEvent(String str, String str2, T t2) {
        Iterator<InterfaceC535040Krr<T>> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onEvent(str, str2, t2);
        }
    }
}
