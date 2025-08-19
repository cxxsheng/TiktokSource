package X;

import android.graphics.Rect;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nrg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public class C611370Nrg extends AbstractC611470Nrq {
    public final List<InterfaceC611420Nrl> a;
    public InterfaceC611610Ns4 b;

    @Override // X.InterfaceC611420Nrl
    public final InterfaceC611610Ns4 LJLL() {
        return this.b;
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJIJ() {
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            ((InterfaceC611420Nrl) it.next()).pausePlay();
        }
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJJLL() {
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            ((InterfaceC611420Nrl) it.next()).LIZLLL();
        }
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJLIIIJILLIZJL() {
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            ((InterfaceC611420Nrl) it.next()).stopPlay();
        }
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean LLF() {
        Iterator<T> it = this.a.iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                if (((InterfaceC611420Nrl) it.next()).resumePlay() || z) {
                    z = true;
                }
            }
            return z;
        }
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean isPlaying() {
        List<InterfaceC611420Nrl> list = this.a;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((InterfaceC611420Nrl) it.next()).isPlaying()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean s() {
        List<InterfaceC611420Nrl> list = this.a;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((InterfaceC611420Nrl) it.next()).s()) {
                    return true;
                }
            }
        }
        return false;
    }

    public C611370Nrg(List<InterfaceC611420Nrl> playableList) {
        Intrinsics.checkNotNullParameter(playableList, "playableList");
        this.a = playableList;
    }

    @Override // X.InterfaceC611420Nrl
    public final void g0(C611450Nro c611450Nro) {
        this.b = c611450Nro;
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            ((InterfaceC611420Nrl) it.next()).g0(c611450Nro);
        }
    }

    @Override // X.InterfaceC611420Nrl
    public final List<InterfaceC611420Nrl> LJJJJIZL(Rect visibleArea) {
        Intrinsics.checkNotNullParameter(visibleArea, "visibleArea");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            C611430Nrm.LIZ(visibleArea, (InterfaceC611420Nrl) it.next(), arrayList);
        }
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("测试播放");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("list 寻找可播放组件：");
        sb.append(arrayList.size());
        eCLoggerTag.d(StringBuilderCache.release(sb));
        return arrayList;
    }
}
