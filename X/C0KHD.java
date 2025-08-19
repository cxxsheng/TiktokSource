package X;

import com.bytedance.im.core.model.metrics.TraceLog;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.WorkBenchSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.workbench.WorkBenchCellModel;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KHD, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KHD {
    public static final Boolean LIZLLL(int i) {
        WorkBenchCellModel workBenchCellModelLIZJ = LIZJ(Integer.valueOf(i));
        if (workBenchCellModelLIZJ != null) {
            return Boolean.valueOf(workBenchCellModelLIZJ.isMute());
        }
        return null;
    }

    public static final void LJFF(AbstractC1861480yQp abstractC1861480yQp) {
        Pair<Long, Long> pairLJIJJLI;
        if ((abstractC1861480yQp instanceof WorkBenchSessionInteract) && (pairLJIJJLI = ((WorkBenchSessionInteract) abstractC1861480yQp).LJIJJLI()) != null) {
            int iLongValue = (int) pairLJIJJLI.getFirst().longValue();
            C1865790yXm.LJIL(iLongValue);
            C1861990yRe.LJFF().LJIIJJI(iLongValue);
        }
    }

    public static final void LIZ(Integer num) {
        long jLongValue;
        Long unreadCnt;
        if (num == null || num.intValue() == 0) {
            return;
        }
        WorkBenchCellModel workBenchCellModelLIZJ = LIZJ(2);
        if (workBenchCellModelLIZJ != null && (unreadCnt = workBenchCellModelLIZJ.getUnreadCnt()) != null) {
            jLongValue = unreadCnt.longValue();
        } else {
            jLongValue = 0;
        }
        if (jLongValue >= num.intValue()) {
            if (workBenchCellModelLIZJ != null) {
                workBenchCellModelLIZJ.setUnreadCnt(Long.valueOf(jLongValue - num.intValue()));
            }
            C1859830yOA.LJIIIIZZ().getClass();
            AbstractC1861480yQp abstractC1861480yQpLJII = C1859830yOA.LJII("work_bench_cell_session_id");
            TraceLog traceLog = new TraceLog(System.currentTimeMillis());
            traceLog.LIZIZ("_clearWorkBenchConver", true);
            C1859830yOA.LJIIIIZZ().getClass();
            C1859830yOA.LJIIL(abstractC1861480yQpLJII, traceLog);
            LJFF(abstractC1861480yQpLJII);
        }
    }

    public static final void LIZIZ(int i) {
        C1859830yOA.LJIIIIZZ().getClass();
        AbstractC1861480yQp abstractC1861480yQpLJII = C1859830yOA.LJII("work_bench_cell_session_id");
        WorkBenchCellModel workBenchCellModelLIZJ = LIZJ(Integer.valueOf(i));
        TraceLog traceLog = new TraceLog(System.currentTimeMillis());
        traceLog.LIZIZ("_clearWorkBenchUnread", true);
        if (i != 1) {
            if (i == 2) {
                if (workBenchCellModelLIZJ != null) {
                    if (!Intrinsics.areEqual(workBenchCellModelLIZJ.getUnRead(), Boolean.FALSE)) {
                        if (workBenchCellModelLIZJ != null) {
                            workBenchCellModelLIZJ.setUnRead(Boolean.FALSE);
                        }
                    } else {
                        return;
                    }
                }
                if (abstractC1861480yQpLJII != null) {
                    C1859830yOA.LJIIIIZZ().getClass();
                    C1859830yOA.LJIIL(abstractC1861480yQpLJII, traceLog);
                    return;
                }
                return;
            }
            return;
        }
        if (workBenchCellModelLIZJ != null) {
            Long unreadCnt = workBenchCellModelLIZJ.getUnreadCnt();
            if (unreadCnt != null && unreadCnt.longValue() == 0) {
                return;
            } else {
                workBenchCellModelLIZJ.setUnreadCnt(0L);
            }
        }
        if (abstractC1861480yQpLJII != null) {
            C1859830yOA.LJIIIIZZ().getClass();
            C1859830yOA.LJIIL(abstractC1861480yQpLJII, traceLog);
        }
        LJFF(abstractC1861480yQpLJII);
    }

    public static final WorkBenchCellModel LIZJ(Integer num) {
        List<WorkBenchCellModel> cardsInfo;
        C1859830yOA.LJIIIIZZ().getClass();
        AbstractC1861480yQp abstractC1861480yQpLJII = C1859830yOA.LJII("work_bench_cell_session_id");
        Object obj = null;
        if (!(abstractC1861480yQpLJII instanceof WorkBenchSessionInteract) || num == null) {
            return null;
        }
        if (num.intValue() == 1) {
            List<WorkBenchCellModel> cardsInfo2 = ((WorkBenchSessionInteract) abstractC1861480yQpLJII).l.getCardsInfo();
            if (cardsInfo2 == null) {
                return null;
            }
            Iterator<T> it = cardsInfo2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                Integer cardType = ((WorkBenchCellModel) next).getCardType();
                if (cardType != null && cardType.intValue() == 1) {
                    obj = next;
                    break;
                }
            }
            return (WorkBenchCellModel) obj;
        }
        if (num.intValue() != 2 || (cardsInfo = ((WorkBenchSessionInteract) abstractC1861480yQpLJII).l.getCardsInfo()) == null) {
            return null;
        }
        Iterator<T> it2 = cardsInfo.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            Integer cardType2 = ((WorkBenchCellModel) next2).getCardType();
            if (cardType2 != null && cardType2.intValue() == 2) {
                obj = next2;
                break;
            }
        }
        return (WorkBenchCellModel) obj;
    }

    public static final void LJ(int i, boolean z) {
        WorkBenchCellModel workBenchCellModelLIZJ = LIZJ(Integer.valueOf(i));
        if (workBenchCellModelLIZJ == null) {
            return;
        }
        Integer mute = workBenchCellModelLIZJ.getMute();
        if (mute == null || mute.intValue() != z) {
            workBenchCellModelLIZJ.setMute(Integer.valueOf(z ? 1 : 0));
            C1859830yOA.LJIIIIZZ().getClass();
            AbstractC1861480yQp abstractC1861480yQpLJII = C1859830yOA.LJII("work_bench_cell_session_id");
            TraceLog traceLog = new TraceLog(System.currentTimeMillis());
            traceLog.LIZIZ("_setWorkBenchMute", true);
            C1859830yOA.LJIIIIZZ().getClass();
            C1859830yOA.LJIIL(abstractC1861480yQpLJII, traceLog);
            LJFF(abstractC1861480yQpLJII);
        }
    }
}
