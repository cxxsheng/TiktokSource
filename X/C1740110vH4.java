package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelVM;
import com.ss.android.ugc.aweme.emoji.experiment.AIEmojiSetting;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vH4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1740110vH4 extends AbstractC1739910vGk implements InterfaceC1740140vH7 {
    public List<? extends Emoji> LJIIL;
    public Resources LJIILIIL;
    public int LJIILJJIL;

    @Override // X.InterfaceC1740140vH7
    public final void LIZ(int i, Resources resources, List<Emoji> list) {
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IEmojiType
    public final int LIZIZ() {
        return 10;
    }

    @Override // X.InterfaceC1740140vH7
    public final void LJ(List<String> list, List<String> list2) {
    }

    @Override // X.InterfaceC1740140vH7
    public final void LJFF(HashMap<String, LinkedHashMap<Resources, List<Emoji>>> map) {
    }

    @Override // X.AbstractC1739910vGk
    public final void LJIIIZ() {
        this.LJIIL = null;
        super.LJIIIZ();
    }

    @Override // X.AbstractC1739910vGk, com.ss.android.ugc.aweme.emoji.base.IEmojiType
    public final String LIZJ() {
        return C0K63.LIZ(10, Long.valueOf(getResourceId()));
    }

    @Override // X.AbstractC1739910vGk, com.ss.android.ugc.aweme.emoji.base.IEmojiType
    public final long getResourceId() {
        Resources resources = this.LJIILIIL;
        if (resources != null) {
            return resources.getId();
        }
        return -1L;
    }

    @Override // X.AbstractC1739910vGk, com.ss.android.ugc.aweme.emoji.base.IEmojiType
    public final Emoji LIZLLL() {
        List<? extends Emoji> list;
        if (AIEmojiSetting.LIZ().LJFF() && (list = this.LJIIL) != null) {
            return (Emoji) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        }
        return null;
    }

    public final void LJIILLIIL() {
        List<Emoji> listEmptyList;
        AbstractC1740950vIQ abstractC1740950vIQ = this.LIZIZ;
        if ((abstractC1740950vIQ instanceof C1740990vIU) && abstractC1740950vIQ != null) {
            Resources resources = this.LJIILIIL;
            C1741020vIX c1741020vIX = C1741020vIX.LIZ;
            if (resources == null || (listEmptyList = C1741020vIX.LIZIZ.get(resources)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                if (listEmptyList == null) {
                    return;
                }
            }
            Iterator<T> it = listEmptyList.iterator();
            while (it.hasNext()) {
                ((Emoji) it.next()).setStickerInfoSource("heycan_collections");
            }
            this.LJIIL = listEmptyList;
            LJIILL("updateEmojiList");
            List<BaseEmoji> listLJIILIIL = LJIILIIL(listEmptyList);
            if (!((ArrayList) listLJIILIIL).isEmpty()) {
                this.LJFF.setValue(new C1739970vGq(C1740530vHk.LIZ, listLJIILIIL));
            }
        }
    }

    @Override // X.AbstractC1739910vGk
    public final void LJI(BaseEmoji emojiItem) {
        Intrinsics.checkNotNullParameter(emojiItem, "emojiItem");
        Emoji detailEmoji = emojiItem.getDetailEmoji();
        if (detailEmoji != null && detailEmoji.getStickerType() == 18) {
            emojiItem.LJIIIIZZ = "click_ai_emoji_panel";
        } else {
            emojiItem.LJIIIIZZ = "click_store_emoji_panel";
        }
    }

    @Override // X.AbstractC1739910vGk
    public final void LJIILL(String str) {
        List<? extends Emoji> list = this.LJIIL;
        if (list == null || list.isEmpty()) {
            C1741050vIa.LIZJ().LIZIZ(10, this.LJIILIIL, true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1740110vH4(EmoticonPanelVM panelVM, AbstractC1740950vIQ abstractC1740950vIQ) {
        super(panelVM, abstractC1740950vIQ);
        Intrinsics.checkNotNullParameter(panelVM, "panelVM");
        this.LJIILJJIL = -1;
        if (abstractC1740950vIQ != null) {
            abstractC1740950vIQ.LIZJ(new InterfaceC1742070vKE() { // from class: X.0vH5
                @Override // X.InterfaceC1742070vKE
                public final void LIZ(C1740410vHY updateCase) {
                    Intrinsics.checkNotNullParameter(updateCase, "updateCase");
                    Resources resources = this.LIZ.LJIILIIL;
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
    public final void LJIILJJIL(String str, C1740410vHY c1740410vHY) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryRefreshUIState-");
        sb.append(str);
        LJIILL(StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC1739910vGk
    public final boolean LJIIJ(View v, int i, BaseEmoji emoji) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        if (emoji.LIZ()) {
            int i2 = this.LIZLLL;
            C1739530vG8 c1739530vG8LIZ = C1739340vFp.LIZ(this.LIZ.LIZIZ, v, emoji, 10);
            c1739530vG8LIZ.LJ = i % i2;
            c1739530vG8LIZ.LJFF = i2;
            this.LIZ.LJII.tryEmit(new C1740430vHa(c1739530vG8LIZ));
            return super.LJIIJ(v, i, emoji);
        }
        return false;
    }
}
