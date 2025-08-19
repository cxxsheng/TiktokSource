package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.incentive_chat.api.p026private.IIncentiveChatPrizeDrawManager;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yGY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855110yGY implements IIncentiveChatPrizeDrawManager {
    public static final C1855090yGW LIZIZ = new AbstractC1855080yGV<C1855110yGY>() { // from class: X.0yGW
        @Override // X.AbstractC1855080yGV
        public final C1855110yGY LIZ() {
            return new C1855110yGY();
        }
    };
    public C1855120yGZ LIZ;

    public final C1855120yGZ LIZJ() {
        C1855120yGZ c1855120yGZ = this.LIZ;
        if (c1855120yGZ == null) {
            return null;
        }
        if (c1855120yGZ.LIZJ() <= C1737530vCu.LIZIZ()) {
            C1855160yGd.LIZ().LIZ.storeString("private_prize_draw_data", null);
            return null;
        }
        return c1855120yGZ;
    }

    public C1855110yGY() {
        C1855120yGZ c1855120yGZ;
        String string = C1855160yGd.LIZ().LIZ.getString("private_prize_draw_data", "");
        if (string != null && string.length() != 0) {
            c1855120yGZ = (C1855120yGZ) C0K4F.LIZIZ(C1855120yGZ.class, string);
        } else {
            c1855120yGZ = null;
        }
        this.LIZ = c1855120yGZ;
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.p026private.IIncentiveChatPrizeDrawManager
    public final IIncentiveChatPrizeDrawManager.DrawStatus LIZIZ() {
        IIncentiveChatPrizeDrawManager.DrawStatus drawStatus;
        C1855120yGZ c1855120yGZLIZJ = LIZJ();
        if (c1855120yGZLIZJ != null) {
            if (c1855120yGZLIZJ.LIZIZ() <= 0) {
                drawStatus = IIncentiveChatPrizeDrawManager.DrawStatus.DRAW_DISABLE;
            } else if (c1855120yGZLIZJ.LIZIZ() > 0 && c1855120yGZLIZJ.LJFF() >= c1855120yGZLIZJ.LIZIZ()) {
                drawStatus = IIncentiveChatPrizeDrawManager.DrawStatus.DRAW_FINISHED;
            } else {
                drawStatus = IIncentiveChatPrizeDrawManager.DrawStatus.DRAW_ALLOW;
            }
            if (drawStatus != null) {
                return drawStatus;
            }
        }
        return IIncentiveChatPrizeDrawManager.DrawStatus.DRAW_DISABLE;
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.p026private.IIncentiveChatPrizeDrawManager
    public final boolean LIZ(String str) {
        C1855120yGZ c1855120yGZLIZJ;
        List<C403410Fl2> listLJ;
        boolean z;
        if (str == null || (c1855120yGZLIZJ = LIZJ()) == null || (listLJ = c1855120yGZLIZJ.LJ()) == null) {
            return false;
        }
        if ((listLJ instanceof Collection) && listLJ.isEmpty()) {
            z = false;
        } else {
            Iterator<T> it = listLJ.iterator();
            loop0: while (it.hasNext()) {
                List<C408160Fsh> listLIZ = ((C403410Fl2) it.next()).LIZ();
                z = true;
                if (listLIZ != null && (!(listLIZ instanceof Collection) || !listLIZ.isEmpty())) {
                    Iterator<T> it2 = listLIZ.iterator();
                    while (it2.hasNext()) {
                        if (Intrinsics.areEqual(((C408160Fsh) it2.next()).LIZ(), str)) {
                            break loop0;
                        }
                    }
                }
            }
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf == null) {
            return false;
        }
        return boolValueOf.booleanValue();
    }

    public final void LIZLLL(C1855120yGZ c1855120yGZ) {
        long jLIZLLL;
        C1855120yGZ c1855120yGZ2 = this.LIZ;
        if (c1855120yGZ != null && Intrinsics.areEqual(c1855120yGZ.LIZ(), String.valueOf(C568800MCl.LIZLLL())) && c1855120yGZ.LIZJ() >= C1737530vCu.LIZIZ()) {
            long jLIZLLL2 = c1855120yGZ.LIZLLL();
            if (c1855120yGZ2 != null) {
                jLIZLLL = c1855120yGZ2.LIZLLL();
            } else {
                jLIZLLL = 0;
            }
            if (jLIZLLL2 > jLIZLLL || (c1855120yGZ2 != null && c1855120yGZ.LIZLLL() == c1855120yGZ2.LIZLLL() && !Intrinsics.areEqual(c1855120yGZ2, c1855120yGZ))) {
                this.LIZ = c1855120yGZ;
                String strLIZJ = null;
                EventBusWrapper.post(new C1720320ul9("key_refresh_actionbar", null, true, false, null, true, 26));
                C1855170yGe c1855170yGeLIZ = C1855160yGd.LIZ();
                if (c1855120yGZ != null) {
                    c1855170yGeLIZ.getClass();
                    strLIZJ = C0K4F.LIZJ(c1855120yGZ);
                }
                c1855170yGeLIZ.LIZ.storeString("private_prize_draw_data", strLIZJ);
                IMModuleTag iMModuleTag = IMModuleTag.INCENTIVE_CHAT_PRIVATE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handlePrizeDrawData, update: ");
                sb.append(true);
                sb.append(", newPrizeData: ");
                sb.append(c1855120yGZ);
                C1749990vX0.LIZ(iMModuleTag, StringBuilderCache.release(sb), null, null, 28);
            }
        }
    }
}
