package X;

import android.text.format.DateUtils;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.CreationFeedCardLocalDebugTool;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.DisableFrequencyControlStrategy;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.Negative;

/* renamed from: X.1Ca6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public abstract class AbstractC2236911Ca6 {
    public static final /* synthetic */ int LIZLLL = 0;
    public final InterfaceC2236921Ca7 LIZ;
    public final boolean LIZIZ;
    public boolean LIZJ = true;

    public abstract Keva LIZIZ();

    public final long LIZ() {
        return LIZIZ().getLong("display_date", 0L);
    }

    public final void LJ() {
        LIZIZ().storeInt("next_display_card_type_index", (LIZIZ().getInt("next_display_card_type_index", 0) + 1) % this.LIZ.LJJIFFI());
    }

    public final boolean LIZJ() {
        CreationFeedCardLocalDebugTool.LIZ();
        if (System.currentTimeMillis() < LIZIZ().getLong("next_creation_card_insert_time", 0L)) {
            return false;
        }
        CreationFeedCardLocalDebugTool.LIZ();
        int iLJJII = this.LIZ.LJJII();
        if (DateUtils.isToday(LIZ()) && iLJJII <= LIZIZ().getInt("display_count", 0)) {
            return false;
        }
        return true;
    }

    public final void LIZLLL() {
        int i = 1;
        if (DateUtils.isToday(LIZ())) {
            i = 1 + LIZIZ().getInt("display_count", 0);
        }
        LIZIZ().storeInt("display_count", i);
        LIZIZ().storeLong("display_date", System.currentTimeMillis());
        LIZIZ().storeInt("card_null_or_empty_count", 0);
    }

    public AbstractC2236911Ca6(InterfaceC2236921Ca7 interfaceC2236921Ca7, boolean z) {
        this.LIZ = interfaceC2236921Ca7;
        this.LIZIZ = z;
    }

    public final void LJFF(boolean z, Negative negative) {
        float fLJJI;
        if (z) {
            fLJJI = this.LIZ.LJIJ();
        } else if (negative != null) {
            fLJJI = this.LIZ.LJIJJLI(negative);
        } else {
            DisableFrequencyControlStrategy.LIZ();
            fLJJI = this.LIZ.LJJI();
        }
        LIZIZ().storeLong("next_creation_card_insert_time", ((long) (fLJJI * 24 * 3600 * 1000)) + System.currentTimeMillis());
    }
}
