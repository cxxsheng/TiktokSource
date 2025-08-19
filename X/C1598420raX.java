package X;

import com.bytedance.android.livesdk.interactivity.barrage.utils.DanmakuStateHelper;
import com.bytedance.android.livesdk.interactivity.zdanmaku.layout.danmakuline.IHeatChangeController;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0raX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1598420raX extends C1598390raU {
    public final InterfaceC1598720rb1 LIZLLL;
    public long LJ;
    public final DanmakuStateHelper LJFF;

    @Override // X.C1598390raU, X.AbstractC1599010rbU
    public final /* bridge */ /* synthetic */ InterfaceC1594020rTR LJIIIZ() {
        return LJIIIZ();
    }

    @Override // X.C1598390raU
    /* renamed from: LJIIL */
    public final InterfaceC1594020rTR LJIIIZ() {
        return (InterfaceC1594020rTR) ((LinkedList) this.LIZJ).pollFirst();
    }

    @Override // X.C1598390raU, X.AbstractC1599010rbU
    public final /* bridge */ /* synthetic */ void LJ(InterfaceC1594020rTR interfaceC1594020rTR) {
        LJ(interfaceC1594020rTR);
    }

    @Override // X.C1598390raU
    /* renamed from: LJIIJJI */
    public final void LJ(InterfaceC1594020rTR danmaku) {
        Intrinsics.checkNotNullParameter(danmaku, "danmaku");
        if (this.LIZLLL.LIZ() == IHeatChangeController.DanmakuHeat.NORMAL) {
            super.LJ(danmaku);
            return;
        }
        if (((LinkedList) this.LIZJ).size() >= 200) {
            ((LinkedList) this.LIZJ).removeFirst();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.LJ > PageSessionHandleDelay.DEFAULT) {
            this.LJ = jCurrentTimeMillis;
            int i = C1598950rbO.LIZ[this.LIZLLL.LIZ().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            super.LJ(danmaku);
                            return;
                        }
                        if (((LinkedList) this.LIZJ).size() >= this.LIZLLL.LIZLLL() * 10) {
                            if (((LinkedList) this.LIZJ).size() > 0) {
                                Iterator<InterfaceC1594020rTR> it = this.LIZJ.iterator();
                                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                                while (((LinkedList) this.LIZJ).size() > this.LIZLLL.LIZLLL() * 10 * 0.5d && it.hasNext()) {
                                    InterfaceC1594020rTR next = it.next();
                                    if (next instanceof InterfaceC1598760rb5) {
                                        InterfaceC1598760rb5 interfaceC1598760rb5 = (InterfaceC1598760rb5) next;
                                        if (System.currentTimeMillis() - interfaceC1598760rb5.LIZ() < PageSessionHandleDelay.DEFAULT) {
                                            long priorityScore = interfaceC1598760rb5.getPriorityScore() % 100;
                                            if (priorityScore >= 50 || priorityScore == 0) {
                                            }
                                        }
                                        it.remove();
                                    }
                                }
                                if (((LinkedList) this.LIZJ).size() > this.LIZLLL.LIZLLL() * 10 * 0.5d) {
                                    while (((LinkedList) this.LIZJ).size() > this.LIZLLL.LIZLLL() * 10 * 0.5d && it.hasNext()) {
                                        InterfaceC1594020rTR next2 = it.next();
                                        if ((next2 instanceof InterfaceC1598760rb5) && next2.getChatContent().length() > 15) {
                                            it.remove();
                                        }
                                    }
                                }
                            }
                        } else if (((LinkedList) this.LIZJ).size() < this.LIZLLL.LIZLLL() * 10 * 0.5d) {
                            this.LIZLLL.LIZIZ();
                        } else if (((LinkedList) this.LIZJ).size() >= this.LIZLLL.LIZLLL() * 20) {
                            while (((LinkedList) this.LIZJ).size() >= this.LIZLLL.LIZLLL() * 10 && ((LinkedList) this.LIZJ).size() > 0) {
                                ((LinkedList) this.LIZJ).removeFirst();
                            }
                        }
                    } else if (((LinkedList) this.LIZJ).size() >= this.LIZLLL.LIZLLL() * 10) {
                        this.LIZLLL.LIZJ();
                    } else if (((LinkedList) this.LIZJ).size() < this.LIZLLL.LIZLLL() * 10 * 0.5d) {
                        this.LIZLLL.LIZIZ();
                    }
                } else if (((LinkedList) this.LIZJ).size() >= this.LIZLLL.LIZLLL() * 5) {
                    this.LIZLLL.LIZJ();
                } else if (((LinkedList) this.LIZJ).size() < this.LIZLLL.LIZLLL() * 5 * 0.5d) {
                    this.LIZLLL.LIZIZ();
                }
            } else if (((LinkedList) this.LIZJ).size() >= this.LIZLLL.LIZLLL() * 5) {
                this.LIZLLL.LIZJ();
            }
        }
        ((LinkedList) this.LIZJ).add(danmaku);
        LJIIJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1598420raX(C1598550rak danmakuReceiver, C1598600rap heatController) {
        super(danmakuReceiver);
        Intrinsics.checkNotNullParameter(danmakuReceiver, "danmakuReceiver");
        Intrinsics.checkNotNullParameter(heatController, "heatController");
        this.LIZLLL = heatController;
        this.LJFF = new DanmakuStateHelper(this, heatController);
    }
}
