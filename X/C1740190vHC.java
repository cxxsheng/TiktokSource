package X;

import android.view.View;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelVM;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vHC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1740190vHC extends AbstractC1739910vGk {
    public int LJIIL;
    public List<? extends Emoji> LJIILIIL;
    public Resources LJIILJJIL;

    @Override // com.ss.android.ugc.aweme.emoji.base.IEmojiType
    public final int LIZIZ() {
        return 25;
    }

    @Override // X.AbstractC1739910vGk, com.ss.android.ugc.aweme.emoji.base.IEmojiType
    public final String LIZJ() {
        return C0K63.LIZ(25, Long.valueOf(getResourceId()));
    }

    @Override // X.AbstractC1739910vGk, com.ss.android.ugc.aweme.emoji.base.IEmojiType
    public final long getResourceId() {
        Resources resources = this.LJIILJJIL;
        if (resources != null) {
            return resources.getId();
        }
        return -1L;
    }

    public final void LJIILLIIL() {
        List<Emoji> listEmptyList;
        AbstractC1740950vIQ abstractC1740950vIQ = this.LIZIZ;
        if ((abstractC1740950vIQ instanceof C1740990vIU) && abstractC1740950vIQ != null) {
            Resources resources = this.LJIILJJIL;
            C1741020vIX c1741020vIX = C1741020vIX.LIZ;
            if (resources == null || (listEmptyList = C1741020vIX.LIZIZ.get(resources)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                if (listEmptyList == null) {
                    return;
                }
            }
            Iterator<T> it = listEmptyList.iterator();
            while (it.hasNext()) {
                ((Emoji) it.next()).setStickerInfoSource("vip_emoji");
            }
            this.LJIILIIL = listEmptyList;
            List<BaseEmoji> listLJIILIIL = LJIILIIL(listEmptyList);
            if (!((ArrayList) listLJIILIIL).isEmpty()) {
                this.LJFF.setValue(new C1739970vGq(C1740530vHk.LIZ, listLJIILIIL));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1740190vHC(EmoticonPanelVM panelModel, AbstractC1740950vIQ abstractC1740950vIQ) {
        super(panelModel, abstractC1740950vIQ);
        Intrinsics.checkNotNullParameter(panelModel, "panelModel");
        this.LJIIL = -1;
        if (abstractC1740950vIQ != null) {
            abstractC1740950vIQ.LIZJ(new InterfaceC1742070vKE() { // from class: X.0vHD
                @Override // X.InterfaceC1742070vKE
                public final void LIZ(C1740410vHY updateCase) {
                    Intrinsics.checkNotNullParameter(updateCase, "updateCase");
                    Resources resources = this.LIZ.LJIILJJIL;
                    if (resources != null) {
                        long id = resources.getId();
                        AbstractC1741440vJD abstractC1741440vJD = updateCase.LIZ;
                        if ((abstractC1741440vJD instanceof C1741410vJA) && ((C1741410vJA) abstractC1741440vJD).LIZ.contains(Long.valueOf(id))) {
                            this.LIZ.LJIILLIIL();
                        }
                    }
                }
            });
        }
    }

    @Override // X.AbstractC1739910vGk
    public final boolean LJIIJ(View v, int i, BaseEmoji emoji) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        if (emoji.LIZ()) {
            C1739530vG8 c1739530vG8LIZ = C1739340vFp.LIZ(this.LIZJ, v, emoji, 25);
            int i2 = this.LIZLLL;
            c1739530vG8LIZ.LJ = i % i2;
            c1739530vG8LIZ.LJFF = i2;
            this.LIZ.LJII.tryEmit(new C1740430vHa(c1739530vG8LIZ));
            return super.LJIIJ(v, i, emoji);
        }
        return false;
    }
}
