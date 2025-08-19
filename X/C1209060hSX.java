package X;

import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hSX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1209060hSX extends AbstractC1209070hSY {
    public final AiContainerScene LJ;
    public final InterfaceC1205450hMi LJFF;
    public final HandlerC1209110hSc LJI;
    public int LJII;
    public List<String> LJIIIIZZ;

    /* JADX WARN: Removed duplicated region for block: B:73:0x014f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ() {
        /*
            Method dump skipped, instructions count: 589
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1209060hSX.LJIIIZ():void");
    }

    @Override // X.InterfaceC1209200hSl
    public final void LIZIZ(String str, C1208440hRX c1208440hRX) {
        Object next;
        C404470Fmk c404470FmkLIZ;
        Integer numLJ;
        List<C1209370hT2> listEmptyList;
        this.LIZIZ = str;
        this.LIZJ = c1208440hRX;
        List<C1205890hNQ> listLIZIZ = c1208440hRX.LIZIZ();
        List<String> listLIZIZ2 = null;
        if (listLIZIZ != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listLIZIZ.iterator();
            while (it.hasNext()) {
                C1209150hSg c1209150hSgLIZ = ((C1205890hNQ) it.next()).LIZ();
                if (c1209150hSgLIZ == null || (listEmptyList = c1209150hSgLIZ.LIZIZ()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, listEmptyList);
            }
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    C1209370hT2 c1209370hT2 = (C1209370hT2) next;
                    if (c1209370hT2 != null && (numLJ = c1209370hT2.LJ()) != null && numLJ.intValue() == 4) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1209370hT2 c1209370hT22 = (C1209370hT2) next;
            if (c1209370hT22 != null && (c404470FmkLIZ = c1209370hT22.LIZ()) != null) {
                listLIZIZ2 = c404470FmkLIZ.LIZIZ();
            }
        }
        this.LJIIIIZZ = listLIZIZ2;
        LJIIIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1209060hSX(AiContainerScene aiContainerScene, Function2<? super C1209030hSU, ? super C1208440hRX, Unit> copilotListener, InterfaceC1205450hMi interfaceC1205450hMi) {
        super(copilotListener);
        Intrinsics.checkNotNullParameter(aiContainerScene, "aiContainerScene");
        Intrinsics.checkNotNullParameter(copilotListener, "copilotListener");
        this.LJ = aiContainerScene;
        this.LJFF = interfaceC1205450hMi;
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0hSc
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                if (msg.what == 1) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("QueryCopilotStateHolder: after 2s handler delay, searchId=");
                    sb.append(this.r.LIZIZ);
                    C1200500hEj.LJII("AiCopilotState", StringBuilderCache.release(sb));
                    this.r.LJIIIZ();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "QueryCopilotStateHolder_<init>_mainHandler");
        this.LJI = (HandlerC1209110hSc) transmitHandler;
        this.LJII = -1;
    }
}
