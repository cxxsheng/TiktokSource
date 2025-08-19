package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ai.data.ECAiSseData;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gnz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1183920gnz<T> {
    public final HashSet<InterfaceC1183950go2<T>> LIZ = new HashSet<>();
    public final ConcurrentLinkedDeque<C439701ge<T>> LIZIZ = new ConcurrentLinkedDeque<>();
    public final ConcurrentLinkedDeque<C439701ge<T>> LIZJ = new ConcurrentLinkedDeque<>();
    public final ConcurrentLinkedDeque<C439701ge<String>> LIZLLL = new ConcurrentLinkedDeque<>();
    public final ConcurrentLinkedDeque<C439701ge<String>> LJ = new ConcurrentLinkedDeque<>();
    public final C1183930go0 LJFF = new InterfaceC1184030goA(this) { // from class: X.0go0
        public final /* synthetic */ AbstractC1183920gnz<T> LIZ;

        @Override // X.InterfaceC1184030goA
        public final void LIZ() {
        }

        {
            this.LIZ = this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // X.InterfaceC1184030goA
        public void onEvent(String str, String str2, String data) {
            ECAiSseData eCAiSseDataLIZ;
            Intrinsics.checkNotNullParameter(data, "data");
            try {
                AbstractC1183920gnz<T> abstractC1183920gnz = this.LIZ;
                abstractC1183920gnz.getClass();
                if (Intrinsics.areEqual(str2, "done")) {
                    eCAiSseDataLIZ = null;
                } else {
                    eCAiSseDataLIZ = abstractC1183920gnz.LIZ(data);
                }
                Object obj = new Object(str, str2, eCAiSseDataLIZ) { // from class: X.01ge
                    public final String LIZ;
                    public final String LIZIZ;
                    public final T LIZJ;

                    public final boolean equals(Object obj2) {
                        if (this == obj2) {
                            return true;
                        }
                        if (!(obj2 instanceof C439701ge)) {
                            return false;
                        }
                        C439701ge c439701ge = (C439701ge) obj2;
                        return Intrinsics.areEqual(this.LIZ, c439701ge.LIZ) && Intrinsics.areEqual(this.LIZIZ, c439701ge.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c439701ge.LIZJ);
                    }

                    public final int hashCode() {
                        String str3 = this.LIZ;
                        int iHashCode = (str3 == null ? 0 : str3.hashCode()) * 31;
                        String str4 = this.LIZIZ;
                        int iHashCode2 = (iHashCode + (str4 == null ? 0 : str4.hashCode())) * 31;
                        T t2 = this.LIZJ;
                        return iHashCode2 + (t2 != null ? t2.hashCode() : 0);
                    }

                    public final String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ChunkData(id=");
                        sb.append(this.LIZ);
                        sb.append(", type=");
                        sb.append(this.LIZIZ);
                        sb.append(", data=");
                        sb.append(this.LIZJ);
                        sb.append(')');
                        return StringBuilderCache.release(sb);
                    }

                    {
                        this.LIZ = str;
                        this.LIZIZ = str2;
                        this.LIZJ = eCAiSseDataLIZ;
                    }
                };
                this.LIZ.LIZJ.add(obj);
                this.LIZ.LIZIZ.add(obj);
                this.LIZ.LJ.add(new Object(str, str2, data) { // from class: X.01ge
                    public final String LIZ;
                    public final String LIZIZ;
                    public final T LIZJ;

                    public final boolean equals(Object obj2) {
                        if (this == obj2) {
                            return true;
                        }
                        if (!(obj2 instanceof C439701ge)) {
                            return false;
                        }
                        C439701ge c439701ge = (C439701ge) obj2;
                        return Intrinsics.areEqual(this.LIZ, c439701ge.LIZ) && Intrinsics.areEqual(this.LIZIZ, c439701ge.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c439701ge.LIZJ);
                    }

                    public final int hashCode() {
                        String str3 = this.LIZ;
                        int iHashCode = (str3 == null ? 0 : str3.hashCode()) * 31;
                        String str4 = this.LIZIZ;
                        int iHashCode2 = (iHashCode + (str4 == null ? 0 : str4.hashCode())) * 31;
                        T t2 = this.LIZJ;
                        return iHashCode2 + (t2 != null ? t2.hashCode() : 0);
                    }

                    public final String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ChunkData(id=");
                        sb.append(this.LIZ);
                        sb.append(", type=");
                        sb.append(this.LIZIZ);
                        sb.append(", data=");
                        sb.append(this.LIZJ);
                        sb.append(')');
                        return StringBuilderCache.release(sb);
                    }

                    {
                        this.LIZ = str;
                        this.LIZIZ = str2;
                        this.LIZJ = data;
                    }
                });
                this.LIZ.onEvent(str, str2, eCAiSseDataLIZ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ai.req1.sse.SearchStreamDataRepo$stringHandler$1", "oe", "java/lang/Exception", ProfileManager.VERSION);
                this.LIZ.LIZIZ(e);
            }
        }
    };

    public abstract ECAiSseData LIZ(String str);

    public final void LIZIZ(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        Iterator<InterfaceC1183950go2<T>> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onError(e);
        }
    }

    public final void onEvent(String str, String str2, T t2) {
        Iterator<InterfaceC1183950go2<T>> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onEvent(str, str2, t2);
        }
    }
}
