package X;

import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.publish.settingsmanager.items.FuncNoticeType;

/* renamed from: X.0TBe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC746830TBe {
    public abstract C747570TEa LIZ();

    public abstract DisplayPosition LIZIZ();

    public abstract FuncNoticeType LIZJ();

    public abstract boolean LIZLLL();

    public abstract void LJ();

    public abstract boolean LJFF();

    public final int hashCode() {
        return LIZJ().hashCode();
    }

    public final boolean equals(Object obj) {
        AbstractC746830TBe abstractC746830TBe;
        FuncNoticeType funcNoticeTypeLIZJ = LIZJ();
        FuncNoticeType funcNoticeTypeLIZJ2 = null;
        if ((obj instanceof AbstractC746830TBe) && (abstractC746830TBe = (AbstractC746830TBe) obj) != null) {
            funcNoticeTypeLIZJ2 = abstractC746830TBe.LIZJ();
        }
        if (funcNoticeTypeLIZJ == funcNoticeTypeLIZJ2) {
            return true;
        }
        return false;
    }
}
