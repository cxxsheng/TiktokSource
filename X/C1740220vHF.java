package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelVM;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.utils.EmojiColumnsHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.local.LocaleBusinessUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vHF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1740220vHF extends AbstractC1739910vGk {
    public final List<BaseEmoji> LJIIL;
    public boolean LJIILIIL;
    public List<Emoji> LJIILJJIL;

    @Override // com.ss.android.ugc.aweme.emoji.base.IEmojiType
    public final int LIZIZ() {
        return 4;
    }

    @Override // X.AbstractC1739910vGk
    public final void LJIIIZ() {
        super.LJIIIZ();
        List<Emoji> list = this.LJIILJJIL;
        if (list != null) {
            list.clear();
        }
    }

    @Override // X.AbstractC1739910vGk
    public final void LJI(BaseEmoji emojiItem) {
        Intrinsics.checkNotNullParameter(emojiItem, "emojiItem");
        emojiItem.LJIIIIZZ = "click_gif_emoji_panel";
    }

    @Override // X.AbstractC1739910vGk
    public final void LJIILL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryFetchData,source=");
        sb.append(str);
        IMLog.LIZIZ("GifPageVM", StringBuilderCache.release(sb));
        AbstractC1740950vIQ abstractC1740950vIQ = this.LIZIZ;
        if (abstractC1740950vIQ != null) {
            abstractC1740950vIQ.LJI(C1742000vK7.LIZ);
        }
    }

    public final void LJIILLIIL(String str) {
        List<Emoji> arrayList;
        String language;
        Emoji emoji;
        C1741110vIg c1741110vIg;
        List<? extends Emoji> list;
        Emoji emoji2;
        List<Emoji> list2;
        C1741110vIg c1741110vIg2;
        CopyOnWriteArrayList<Emoji> copyOnWriteArrayList;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleCacheData,source=");
        sb.append(str);
        IMLog.LIZIZ("GifPageVM", StringBuilderCache.release(sb));
        AbstractC1740950vIQ abstractC1740950vIQ = this.LIZIZ;
        if (!(abstractC1740950vIQ instanceof C1741110vIg) || (c1741110vIg2 = (C1741110vIg) abstractC1740950vIQ) == null || (copyOnWriteArrayList = c1741110vIg2.LJ) == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) copyOnWriteArrayList)) == null) {
            arrayList = new ArrayList<>();
        }
        this.LJIILJJIL = arrayList;
        if (1 == this.LIZJ.getCallerType() && ((C3106012f.LIZ || !this.LIZJ.isLandscape) && (list2 = this.LJIILJJIL) != null)) {
            list2.add(0, null);
        }
        if (C1741210vIq.LIZIZ == null) {
            synchronized (C1741210vIq.class) {
                if (C1741210vIq.LIZIZ == null) {
                    C1741210vIq.LIZIZ = new C1741210vIq();
                }
            }
        }
        C1741210vIq c1741210vIq = C1741210vIq.LIZIZ;
        List<Emoji> listSubList = this.LJIILJJIL;
        c1741210vIq.getClass();
        if (listSubList != null && listSubList.size() > 88) {
            listSubList = listSubList.subList(0, 88);
        }
        this.LJIILJJIL = listSubList;
        if (this.LIZJ.showLastEmoji) {
            AbstractC1740950vIQ abstractC1740950vIQ2 = this.LIZIZ;
            if ((abstractC1740950vIQ2 instanceof C1741110vIg) && (c1741110vIg = (C1741110vIg) abstractC1740950vIQ2) != null && (list = c1741110vIg.LJFF) != null && !list.isEmpty()) {
                ArrayList arrayList2 = new ArrayList(list);
                EmojiColumnsHelper emojiColumnsHelper = EmojiColumnsHelper.LIZ;
                int iLIZLLL = EmojiColumnsHelper.LIZLLL(0, this.LIZ.LJIJJ);
                if (1 == this.LIZJ.getCallerType()) {
                    if (this.LIZJ.isLandscape) {
                        iLIZLLL = 16;
                    } else {
                        iLIZLLL = 8;
                    }
                }
                if (arrayList2.isEmpty() || arrayList2.size() < iLIZLLL) {
                    int size = iLIZLLL - list.size();
                    for (int i = 0; i < size; i++) {
                        arrayList2.add(null);
                    }
                }
                ((ArrayList) this.LJIIL).clear();
                this.LJIILIIL = false;
                if (1 != this.LIZJ.getCallerType() && (!arrayList2.isEmpty())) {
                    EmojiColumnsHelper emojiColumnsHelper2 = EmojiColumnsHelper.LIZ;
                    int iLIZLLL2 = EmojiColumnsHelper.LIZLLL(0, this.LIZ.LJIJJ);
                    for (int i2 = 0; i2 < iLIZLLL2; i2++) {
                        if (i2 >= arrayList2.size()) {
                            BaseEmoji baseEmoji = new BaseEmoji();
                            baseEmoji.LJIIJ = 2;
                            ((ArrayList) this.LJIIL).add(baseEmoji);
                        } else {
                            if (arrayList2.get(i2) != null) {
                                this.LJIILIIL = true;
                            }
                            if (i2 == 0) {
                                BaseEmoji baseEmoji2 = new BaseEmoji();
                                baseEmoji2.LJIIJ = 1;
                                ((ArrayList) this.LJIIL).add(baseEmoji2);
                            }
                            BaseEmoji baseEmoji3 = new BaseEmoji();
                            if (i2 < arrayList2.size() && (emoji2 = (Emoji) arrayList2.get(i2)) != null) {
                                baseEmoji3.LIZJ = C1739600vGF.LIZIZ(emoji2);
                                baseEmoji3.LIZLLL = emoji2;
                            }
                            baseEmoji3.LJIIJ = 2;
                            ((ArrayList) this.LJIIL).add(baseEmoji3);
                        }
                    }
                    if (this.LJIILIIL) {
                        BaseEmoji baseEmoji4 = new BaseEmoji();
                        baseEmoji4.LJIIJ = 3;
                        ((ArrayList) this.LJIIL).add(baseEmoji4);
                    } else {
                        ((ArrayList) this.LJIIL).clear();
                    }
                }
            } else {
                ((ArrayList) this.LJIIL).clear();
                this.LJIILIIL = false;
            }
        }
        ArrayList arrayList3 = new ArrayList(8);
        if (this.LJIILIIL) {
            arrayList3.addAll(this.LJIIL);
        }
        List<Emoji> list3 = this.LJIILJJIL;
        if (list3 != null) {
            Locale currentLocale = LocaleBusinessUtils.getCurrentLocale();
            if (currentLocale == null || (language = currentLocale.getLanguage()) == null) {
                language = "";
            }
            int size2 = list3.size();
            for (int i3 = 0; i3 < size2; i3++) {
                BaseEmoji baseEmoji5 = new BaseEmoji();
                if (i3 >= 0 && i3 < list3.size() && (emoji = list3.get(i3)) != null) {
                    baseEmoji5.LIZJ = C1739600vGF.LIZJ(emoji, language);
                    baseEmoji5.LIZLLL = emoji;
                } else if (1 == this.LIZJ.getCallerType()) {
                    baseEmoji5.LIZJ = "";
                    baseEmoji5.LIZ = R.drawable.__res_0x7f081c1c;
                }
                arrayList3.add(baseEmoji5);
            }
        }
        this.LJFF.setValue(new C1739970vGq(C1740530vHk.LIZ, arrayList3));
    }

    @Override // X.AbstractC1739910vGk
    public final void LJIILJJIL(String str, C1740410vHY c1740410vHY) {
        LJIILLIIL(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1740220vHF(EmoticonPanelVM panelVM, AbstractC1740950vIQ abstractC1740950vIQ) {
        super(panelVM, abstractC1740950vIQ);
        Intrinsics.checkNotNullParameter(panelVM, "panelVM");
        this.LJIIL = new ArrayList();
        InterfaceC1742070vKE interfaceC1742070vKE = new InterfaceC1742070vKE() { // from class: X.0vHd
            @Override // X.InterfaceC1742070vKE
            public final void LIZ(C1740410vHY updateCase) {
                Intrinsics.checkNotNullParameter(updateCase, "updateCase");
                this.LIZ.LJIILLIIL("onGetGifEmojis");
            }
        };
        if (abstractC1740950vIQ != null) {
            abstractC1740950vIQ.LIZJ(interfaceC1742070vKE);
        }
    }

    @Override // X.AbstractC1739910vGk
    public final BaseEmoji LJII(int i, C1739790vGY c1739790vGY) {
        if (i == 0 && 1 == this.LIZJ.getCallerType() && !this.LIZJ.isLandscape) {
            return null;
        }
        return super.LJII(i, c1739790vGY);
    }

    @Override // X.AbstractC1739910vGk
    public final boolean LJIIJ(View v, int i, BaseEmoji emoji) {
        int iMin;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        if (emoji.LIZ()) {
            int i2 = this.LIZLLL;
            C1739530vG8 c1739530vG8LIZ = C1739340vFp.LIZ(this.LIZJ, v, emoji, 4);
            if (!this.LJIILIIL || (iMin = Math.min(((ArrayList) this.LJIIL).size(), i2)) == 0) {
                c1739530vG8LIZ.LJ = i % i2;
            } else if (i >= 1 && i <= iMin) {
                c1739530vG8LIZ.LJ = (i - 1) % i2;
            } else if (i >= iMin + 2) {
                c1739530vG8LIZ.LJ = ((i - iMin) - 2) % i2;
            }
            c1739530vG8LIZ.LJFF = i2;
            c1739530vG8LIZ.LJIILIIL = "long_press_gif_emoji";
            this.LIZ.LJII.tryEmit(new C1740430vHa(c1739530vG8LIZ));
            return super.LJIIJ(v, i, emoji);
        }
        return false;
    }
}
