package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.bullet.abmock.IMBulletScrollFpsOptimize;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.handler.StepTaskUtil;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImAbChatRoomCellInitInThreadFix;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uaM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1713630uaM extends AbstractC1714170ubE<C1713650uaO> {
    @Override // X.AbstractC1714550ubq
    public final C1713620uaL<C1713650uaO> LJIIJ() {
        final ArrayList arrayList = new ArrayList();
        if (LJII().LIZ.size() > 1) {
            Iterator<T> it = LJII().LIZ.iterator();
            while (it.hasNext()) {
                LJIIZILJ((Message) it.next());
            }
            Iterator<T> it2 = LJII().LIZ.iterator();
            while (it2.hasNext()) {
                CellInteract cellInteract = LJI().b.get(((Message) it2.next()).getUniqueId());
                if (cellInteract != null) {
                    arrayList.add(cellInteract);
                }
            }
            if (LJI().Z) {
                C1728090uxg.LIZIZ = arrayList.size();
                IMBulletScrollFpsOptimize.LIZ.getClass();
                if (IMBulletScrollFpsOptimize.LIZ()) {
                    if (ImAbChatRoomCellInitInThreadFix.LIZ()) {
                        if (!LJI().h.isFinishing() && !LJI().h.isDestroyed()) {
                            ImThreadManager.LIZ().execute(new Runnable() { // from class: X.0uaN
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    if (!this.a.LJI().h.isFinishing() && !this.a.LJI().h.isDestroyed()) {
                                        Iterator<T> it3 = arrayList.iterator();
                                        while (it3.hasNext()) {
                                            ((BasicCellInteract) it3.next()).LJIJJLI();
                                        }
                                    }
                                }
                            });
                        }
                    } else {
                        ImThreadManager.LIZ().execute(new Runnable() { // from class: X.0uMQ
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Iterator<T> it3 = arrayList.iterator();
                                while (it3.hasNext()) {
                                    ((BasicCellInteract) it3.next()).LJIJJLI();
                                }
                            }
                        });
                    }
                }
            }
            LJI().Z = false;
            return new C1713620uaL<>(new C1713650uaO(arrayList), false, 2);
        }
        Iterator<T> it3 = LJII().LIZ.iterator();
        while (it3.hasNext()) {
            arrayList.add(LJIIZILJ((Message) it3.next()));
        }
        if (LJI().Z) {
            C1728090uxg.LIZIZ = arrayList.size();
        }
        LJI().Z = false;
        return new C1713620uaL<>(new C1713650uaO(arrayList), false, 2);
    }

    public final CellInteract LJIIZILJ(Message message) {
        CellInteract cellInteract = LJI().b.get(message.getUniqueId());
        if (cellInteract == null) {
            android.os.Message message2 = StepTaskUtil.LIZ;
            Context contextLJIILIIL = LJIILIIL();
            SessionInfo sessionInfoLJIILL = LJIILL();
            InjectionAware injectionAware = this.LJIIJJI;
            if (injectionAware == null) {
                Intrinsics.throwUninitializedPropertyAccessException("injectionAware");
                injectionAware = null;
            }
            Pair pairLJII = StepTaskUtil.LJII(contextLJIILIIL, message, sessionInfoLJIILL, injectionAware);
            CellInteract cellInteract2 = (CellInteract) pairLJII.getFirst();
            if (cellInteract2 != null) {
                boolean z = !LJI().Z;
                cellInteract2.LJIILIIL();
                if (z) {
                    if (C1710800uVn.LIZ()) {
                        cellInteract2.LJIL();
                    } else {
                        cellInteract2.LJIJJLI();
                    }
                    cellInteract2.LJIIL();
                }
                if (LJI().Z && !((Boolean) pairLJII.getSecond()).booleanValue()) {
                    C1728090uxg.LIZ++;
                }
                IMModuleTag iMModuleTag = IMModuleTag.REFRESH;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("use new cache, msg = ");
                sb.append(message.getUuid());
                IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                LJI().b.put(message.getUniqueId(), cellInteract2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ProcessCellInteractStep, update message interact = ");
                sb2.append(cellInteract2.b.LIZ.getMsgId());
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                return cellInteract2;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("create interact failed...msg = ");
            sb3.append(message);
            throw new RuntimeException(StringBuilderCache.release(sb3));
        }
        IMLog2.LJIIJ(IMModuleTag.REFRESH, "ProcessCellInteractStep, use old cache", null);
        return cellInteract;
    }
}
