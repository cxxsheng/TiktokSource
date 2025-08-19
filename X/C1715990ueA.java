package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.load.SimplePaging;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.thread.ImThreadPoolExecutor;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ueA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1715990ueA extends C1716000ueB {
    public final Function2<? super List<Message>, ? super Boolean, Unit> i;
    public final Function2<? super List<Message>, ? super Boolean, Unit> j;
    public final Function2<? super List<Message>, ? super Boolean, Unit> k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f3702m;
    public String n;
    public final SimplePaging<Message> o;

    @Override // X.C1716000ueB
    public final void LIZIZ() {
        IMLog.i(this.a, "init in paging loader");
        SimplePaging<Message> simplePaging = this.o;
        simplePaging.getClass();
        new ALambdaS865S0100000_34(simplePaging, (SimplePaging<Object>) 196).invoke();
    }

    @Override // X.C1716000ueB
    public final void LIZ(List<Message> copyDataList) {
        this.o.LJIIJJI = this.c.LJIILIIL();
        SimplePaging<Message> simplePaging = this.o;
        simplePaging.getClass();
        Intrinsics.checkNotNullParameter(copyDataList, "copyDataList");
        if (!simplePaging.LJIIJJI) {
            ((ArrayList) simplePaging.LJIIL).clear();
            ((ArrayList) simplePaging.LJIIL).addAll(copyDataList);
            simplePaging.LJIIIIZZ -= ((ArrayList) simplePaging.LJIIL).size();
        }
    }

    public static void LIZLLL(List list, boolean z, Function2 function2) {
        IMModuleTag iMModuleTag = IMModuleTag.REFRESH;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cb callback is ");
        sb.append(function2);
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        if (function2 != null) {
            if (list == null) {
                list = new ArrayList();
            }
            boolean z2 = false;
            if (!z) {
                list = new ArrayList();
            } else if (list.isEmpty()) {
                z2 = true;
            }
            function2.invoke(list, Boolean.valueOf(z2));
        }
    }

    public C1715990ueA(InterfaceC1716020ueD interfaceC1716020ueD, C1715000ucZ c1715000ucZ, AbstractC1714740uc9 abstractC1714740uc9, long j, C1714670uc2 c1714670uc2) {
        super(interfaceC1716020ueD, c1715000ucZ, abstractC1714740uc9, j, c1714670uc2);
        this.l = "";
        this.f3702m = "";
        this.n = "";
        ImThreadManager imThreadManager = ImThreadManager.LIZ;
        SimplePaging<Message> simplePaging = new SimplePaging<>(new ImThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), Executors.defaultThreadFactory(), ImThreadManager.LIZIZ), new C1716010ueC(this), new C1715980ue9(this));
        this.o = simplePaging;
        this.i = simplePaging.LJIILIIL;
        this.j = simplePaging.LJIILJJIL;
        this.k = simplePaging.LJIILL;
    }
}
