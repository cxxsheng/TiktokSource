package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.param.FTFeedCRUDScene;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.friends.service.MateObdCardInsertState;
import com.ss.android.ugc.aweme.mate.experiment.MateEnableExperiment;
import com.ss.android.ugc.aweme.mate.feedcard.insert.MateObdPageShowFluencyStrategy;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* renamed from: X.10mt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19390810mt {
    public static boolean LIZIZ;
    public static volatile MateObdCardInsertState LIZ = MateObdCardInsertState.NONE;
    public static final FTFeedCRUDScene LIZJ = FTFeedCRUDScene.MATE_OBD_CARD_INSERTER;

    public static Aweme LIZ() {
        Aweme aweme = new Aweme();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mate_obd_card_");
        sb.append(UUID.randomUUID());
        aweme.setAid(StringBuilderCache.release(sb));
        aweme.setAwemeType(4022);
        return aweme;
    }

    public static String LIZIZ() {
        List<Aweme> listCt;
        Object next;
        String aid;
        InterfaceC1023790cdi interfaceC1023790cdiLIZJ = C1025110cfq.LIZJ();
        if (interfaceC1023790cdiLIZJ != null && (listCt = interfaceC1023790cdiLIZJ.ct(LIZJ)) != null) {
            Iterator<T> it = listCt.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    Aweme aweme = (Aweme) next;
                    if (aweme != null && aweme.getAwemeType() == 4022) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Aweme aweme2 = (Aweme) next;
            if (aweme2 != null && (aid = aweme2.getAid()) != null) {
                return aid;
            }
            return "";
        }
        return "";
    }

    public static boolean LIZJ() {
        Map<String, Integer> map = MateEnableExperiment.LIZ;
        if (!MateEnableExperiment.LIZ()) {
            RelationLog.i("MateObdCardInserter", "noAllowInsert 日常2.0实验没开 ");
            return true;
        }
        if (!ABManager.getInstance().getBooleanValue(true, "insert_familiar_feed_obd_card_enabled", 31744, false)) {
            RelationLog.i("MateObdCardInserter", "noAllowInsert 插obd卡 实验没开 ");
            return true;
        }
        if (MateObdPageShowFluencyStrategy.LJ.LIZIZ()) {
            return false;
        }
        RelationLog.i("MateObdCardInserter", "noAllowInsert 频控不满足条件 ");
        return true;
    }

    public static void LIZLLL() {
        InterfaceC1023790cdi interfaceC1023790cdiLIZJ;
        List<Aweme> listCt;
        Object next;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeCardIfInsert currentInsertState=");
        sb.append(LIZ.name());
        RelationLog.i("MateObdCardInserter", StringBuilderCache.release(sb));
        if (LIZ == MateObdCardInsertState.DECISION_INSERT && (interfaceC1023790cdiLIZJ = C1025110cfq.LIZJ()) != null && (listCt = interfaceC1023790cdiLIZJ.ct(LIZJ)) != null) {
            Iterator<T> it = listCt.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    Aweme aweme = (Aweme) next;
                    if (aweme != null && aweme.getAwemeType() == 4022) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Aweme aweme2 = (Aweme) next;
            if (aweme2 != null) {
                InterfaceC1023790cdi interfaceC1023790cdiLIZJ2 = C1025110cfq.LIZJ();
                if (interfaceC1023790cdiLIZJ2 != null) {
                    interfaceC1023790cdiLIZJ2.Nf0(aweme2.getAid(), LIZJ);
                }
                LIZ = MateObdCardInsertState.DECISION_NO_INSERT;
            }
        }
    }
}
