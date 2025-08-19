package X;

import android.graphics.Rect;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NND, reason: invalid class name */
/* loaded from: classes7.dex */
public class C0NND extends C0NNB {
    public final List<C0NN9> a;
    public C0NNF b;

    @Override // X.C0NN9
    public final C0NNF LJLL() {
        return this.b;
    }

    @Override // X.C0NN9
    public final void LJJIJ() {
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            ((C0NN9) it.next()).pausePlay();
        }
    }

    @Override // X.C0NN9
    public final void LJJJLL() {
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            ((C0NN9) it.next()).LIZLLL();
        }
    }

    @Override // X.C0NN9
    public final void LJJLIIIJILLIZJL() {
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            ((C0NN9) it.next()).stopPlay();
        }
    }

    @Override // X.C0NN9
    public final boolean isPlaying() {
        List<C0NN9> list = this.a;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((C0NN9) it.next()).isPlaying()) {
                    return true;
                }
            }
        }
        return false;
    }

    public C0NND(List<C0NN9> playableList) {
        Intrinsics.checkNotNullParameter(playableList, "playableList");
        this.a = playableList;
    }

    @Override // X.C0NN9
    public final void U1(C0NN8 c0nn8) {
        this.b = c0nn8;
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            ((C0NN9) it.next()).U1(c0nn8);
        }
    }

    @Override // X.C0NN9
    public final List<C0NN9> LJJJJIZL(Rect visibleArea) {
        Intrinsics.checkNotNullParameter(visibleArea, "visibleArea");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            C0NNE.LIZ(visibleArea, (C0NN9) it.next(), arrayList);
        }
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("测试播放");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("list 寻找可播放组件：");
        sb.append(arrayList.size());
        eCLoggerTag.d(StringBuilderCache.release(sb));
        return arrayList;
    }
}
