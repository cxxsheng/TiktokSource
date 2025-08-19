package X;

import android.view.View;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.elfemoji.ElfEmojiDataManager;
import com.ss.android.ugc.aweme.emoji.elfemoji.ElfEmojiResponse;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiExtParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelVM;
import com.ss.android.ugc.aweme.emoji.experiment.IMElfEmojiLoadingCountSetting;
import com.ss.android.ugc.aweme.emoji.experiment.IMElfEmojiTableBlackListSetting;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.service.IImMiscService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0vHG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1740230vHG extends AbstractC1739910vGk {
    public int LJIIL;
    public Resources LJIILIIL;

    @Override // com.ss.android.ugc.aweme.emoji.base.IEmojiType
    public final int LIZIZ() {
        return 10;
    }

    @Override // X.AbstractC1739910vGk
    public final void LJIIIZ() {
        super.LJIIIZ();
        EventBusWrapper.unregister(this);
    }

    @Override // X.AbstractC1739910vGk, com.ss.android.ugc.aweme.emoji.base.IEmojiType
    public final String LIZJ() {
        return C0K63.LIZ(10, Long.valueOf(getResourceId()));
    }

    @Override // X.AbstractC1739910vGk, com.ss.android.ugc.aweme.emoji.base.IEmojiType
    public final Emoji LIZLLL() {
        Emoji emoji = new Emoji();
        emoji.setStickerType(23);
        return emoji;
    }

    @Override // X.AbstractC1739910vGk, com.ss.android.ugc.aweme.emoji.base.IEmojiType
    public final long getResourceId() {
        Resources resources = this.LJIILIIL;
        if (resources != null) {
            return resources.getId();
        }
        return -1L;
    }

    @Override // X.AbstractC1739910vGk
    public final void LJIILL(String str) throws NumberFormatException {
        LJIJ(str, false);
    }

    @Override // X.AbstractC1739910vGk
    public final void LJI(BaseEmoji emojiItem) {
        Intrinsics.checkNotNullParameter(emojiItem, "emojiItem");
        emojiItem.LJIIIIZZ = "click_monster_emoji_panel";
    }

    public static List LJIILLIIL(List list) {
        String str;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Emoji emoji = (Emoji) it.next();
                if (emoji.getElfEmojiStatus() == 0) {
                    str = "personalized_monster";
                } else {
                    str = "unpersonalized_monster";
                }
                emoji.setStickerInfoSource(str);
                long[] jArr = IMElfEmojiTableBlackListSetting.LIZ;
                if (!ArraysKt___ArraysKt.contains((long[]) IMElfEmojiTableBlackListSetting.LIZIZ.getValue(), emoji.getId())) {
                    arrayList.add(emoji);
                }
            }
        }
        return arrayList;
    }

    @Subscribe
    public final void onElfEmojiUpdate(C1740720vI3 c1740720vI3) throws NumberFormatException {
        Long lValueOf;
        Long convShortId = null;
        if (c1740720vI3 != null) {
            lValueOf = Long.valueOf(c1740720vI3.LIZ);
        } else {
            lValueOf = null;
        }
        EmojiExtParams emojiExtParams = this.LIZJ.extParams;
        if (emojiExtParams != null) {
            convShortId = emojiExtParams.getConvShortId();
        }
        if (Intrinsics.areEqual(lValueOf, convShortId)) {
            LJIJ("onElfEmojiUpdate", true);
        }
    }

    public final void LJIIZILJ(int i) {
        boolean z;
        Resources resources = this.LJIILIIL;
        if (resources != null && resources.getStickerType() == 23) {
            z = true;
        } else {
            z = false;
        }
        Integer numValueOf = null;
        List<? extends Emoji> stickerList = null;
        if (z && i == 2) {
            Resources resources2 = this.LJIILIIL;
            if (resources2 != null) {
                stickerList = resources2.getStickerList();
            }
            ArrayList arrayList = new ArrayList();
            BaseEmoji baseEmoji = new BaseEmoji();
            baseEmoji.LJIIJ = 13;
            arrayList.add(baseEmoji);
            if (stickerList != null && C1748690vUu.LIZIZ(stickerList)) {
                arrayList.addAll(LJIILIIL(stickerList));
                this.LJFF.setValue(new C1739970vGq(C1740530vHk.LIZ, arrayList));
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            int iIntValue = ((Number) IMElfEmojiLoadingCountSetting.LIZ.getValue()).intValue();
            for (int i2 = 0; i2 < iIntValue; i2++) {
                Emoji emoji = new Emoji();
                emoji.setId(i2);
                emoji.setStickerType(23);
                arrayList2.add(emoji);
            }
            arrayList.addAll(LJIILIIL(arrayList2));
            this.LJFF.setValue(new C1739970vGq(C1740530vHk.LIZ, arrayList));
            return;
        }
        IMModuleTag iMModuleTag = IMModuleTag.IM_ELF_EMOJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error! emojiType= ");
        Resources resources3 = this.LJIILIIL;
        if (resources3 != null) {
            numValueOf = Integer.valueOf(resources3.getStickerType());
        }
        sb.append(numValueOf);
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC1739910vGk
    public final void LJIILJJIL(String str, C1740410vHY c1740410vHY) throws NumberFormatException {
        LJIJ(str, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1740230vHG(EmoticonPanelVM panelModel, AbstractC1740950vIQ abstractC1740950vIQ) {
        super(panelModel, abstractC1740950vIQ);
        Intrinsics.checkNotNullParameter(panelModel, "panelModel");
        this.LJIIL = -1;
        EventBusWrapper.register(this);
    }

    public final void LJIJI(Integer num, Resources resources) {
        Long convShortId;
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.LJIILIIL = resources;
        if (num != null) {
            this.LJIIL = num.intValue();
        }
        EmojiExtParams emojiExtParams = this.LIZJ.extParams;
        if (emojiExtParams != null && (convShortId = emojiExtParams.getConvShortId()) != null) {
            ElfEmojiDataManager.LIZLLL(convShortId.longValue(), new InterfaceC1741840vJr() { // from class: X.0vHM
                @Override // X.InterfaceC1741840vJr
                public final void LIZIZ(ElfEmojiResponse data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    ArrayList arrayList = new ArrayList();
                    this.LIZ.getClass();
                    BaseEmoji baseEmoji = new BaseEmoji();
                    baseEmoji.LJIIJ = 13;
                    arrayList.add(baseEmoji);
                    C1740230vHG c1740230vHG = this.LIZ;
                    List<Emoji> emojiList = data.getEmojiList();
                    c1740230vHG.getClass();
                    List<? extends Emoji> listLJIILLIIL = C1740230vHG.LJIILLIIL(emojiList);
                    if (C1748690vUu.LIZIZ(listLJIILLIIL)) {
                        arrayList.addAll(this.LIZ.LJIILIIL(listLJIILLIIL));
                        this.LIZ.LJFF.setValue(new C1739970vGq(C1740530vHk.LIZ, arrayList));
                    } else {
                        IMLog2.LIZJ(IMModuleTag.IM_ELF_EMOJI, "queryData:get cache success! but emojiList is null");
                    }
                }

                @Override // X.InterfaceC1741840vJr
                public final void LIZ(ElfEmojiResponse data, int i, boolean z) {
                    Intrinsics.checkNotNullParameter(data, "data");
                }

                @Override // X.InterfaceC1741840vJr
                public final void LIZJ(int i, long j, String source) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    IMModuleTag iMModuleTag = IMModuleTag.IM_ELF_EMOJI;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("queryData:getElfDataError:source = ");
                    sb.append(source);
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                    this.LIZ.LJIIZILJ(i);
                    ElfEmojiDataManager.LIZ.remove(Long.valueOf(j));
                }
            }, false);
        }
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [X.0vHJ, X.0vJr] */
    public final void LJIJ(final String str, boolean z) throws NumberFormatException {
        Long convShortId;
        long jLongValue;
        long jLJ;
        long jLongValue2;
        int i;
        Long lLJJLIIIJLLLLLLLZ;
        EmojiExtParams emojiExtParams = this.LIZJ.extParams;
        if (emojiExtParams != null) {
            convShortId = emojiExtParams.getConvShortId();
        } else {
            convShortId = null;
        }
        IMModuleTag iMModuleTag = IMModuleTag.IM_ELF_EMOJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryRequestData: :source = ");
        sb.append(str);
        sb.append(", convShortId = ");
        sb.append(convShortId);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (convShortId != null) {
            long jLongValue3 = convShortId.longValue();
            ?? r6 = new InterfaceC1741840vJr() { // from class: X.0vHJ
                @Override // X.InterfaceC1741840vJr
                public final void LIZIZ(ElfEmojiResponse data) {
                    Integer numValueOf;
                    Intrinsics.checkNotNullParameter(data, "data");
                    IMModuleTag iMModuleTag2 = IMModuleTag.IM_ELF_EMOJI;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getElfEmojiData:source = ");
                    sb2.append(str);
                    sb2.append(", it.size = ");
                    List<Emoji> emojiList = data.getEmojiList();
                    if (emojiList != null) {
                        numValueOf = Integer.valueOf(emojiList.size());
                    } else {
                        numValueOf = null;
                    }
                    sb2.append(numValueOf);
                    sb2.append(", getcache success");
                    IMLog2.LIZ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                    ArrayList arrayList = new ArrayList();
                    this.getClass();
                    BaseEmoji baseEmoji = new BaseEmoji();
                    baseEmoji.LJIIJ = 13;
                    arrayList.add(baseEmoji);
                    C1740230vHG c1740230vHG = this;
                    List<Emoji> emojiList2 = data.getEmojiList();
                    c1740230vHG.getClass();
                    List<? extends Emoji> listLJIILLIIL = C1740230vHG.LJIILLIIL(emojiList2);
                    if (C1748690vUu.LIZIZ(listLJIILLIIL)) {
                        arrayList.addAll(this.LJIILIIL(listLJIILLIIL));
                        this.LJFF.setValue(new C1739970vGq(C1740530vHk.LIZ, arrayList));
                    }
                    IIMInternalService.Companion.getClass();
                    IImMiscService miscService = C1844710xzm.LIZ().getMiscService();
                    if (miscService != null) {
                        miscService.forceRefreshActionBar();
                    }
                }

                @Override // X.InterfaceC1741840vJr
                public final void LIZJ(int i2, long j, String source) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    IMModuleTag iMModuleTag2 = IMModuleTag.IM_ELF_EMOJI;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getElfDataError:source = ");
                    sb2.append(source);
                    sb2.append(", convShortId=");
                    sb2.append(j);
                    sb2.append(", data is null");
                    IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
                    ElfEmojiDataManager.LIZ.remove(Long.valueOf(j));
                    this.LJIIZILJ(i2);
                }

                @Override // X.InterfaceC1741840vJr
                public final void LIZ(ElfEmojiResponse data, int i2, boolean z2) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    ArrayList arrayList = new ArrayList();
                    this.getClass();
                    BaseEmoji baseEmoji = new BaseEmoji();
                    baseEmoji.LJIIJ = 13;
                    arrayList.add(baseEmoji);
                    C1740230vHG c1740230vHG = this;
                    List<Emoji> emojiList = data.getEmojiList();
                    c1740230vHG.getClass();
                    List<? extends Emoji> listLJIILLIIL = C1740230vHG.LJIILLIIL(emojiList);
                    if (C1748690vUu.LIZIZ(listLJIILLIIL)) {
                        if (z2) {
                            arrayList.addAll(this.LJIILIIL(listLJIILLIIL));
                            this.LJFF.setValue(new C1739970vGq(C1740530vHk.LIZ, arrayList));
                            return;
                        } else {
                            arrayList.addAll(this.LJIILIIL(listLJIILLIIL));
                            this.LJFF.setValue(new C1739970vGq(C1740540vHl.LIZ, arrayList));
                            return;
                        }
                    }
                    IMModuleTag iMModuleTag2 = IMModuleTag.IM_ELF_EMOJI;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getNetElfData:source = ");
                    sb2.append(str);
                    sb2.append(", success, but emojiList is null");
                    IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
                    this.LJIIZILJ(i2);
                }
            };
            if (ElfEmojiDataManager.LIZLLL(jLongValue3, r6, z)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getCacheElfEmoji valid, convShortId=");
                sb2.append(jLongValue3);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                return;
            }
            Long l = ElfEmojiDataManager.LIZIZ.get(Long.valueOf(jLongValue3));
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            Conversation conversationLJI = C1723450uqC.LIZ().LJI(Long.valueOf(jLongValue3));
            if (conversationLJI != null) {
                jLJ = ElfEmojiDataManager.LJ(conversationLJI);
            } else {
                jLJ = 0;
            }
            ElfEmojiResponse elfEmojiResponseLJFF = ElfEmojiDataManager.LJFF(jLongValue3);
            if (elfEmojiResponseLJFF != null && (lLJJLIIIJLLLLLLLZ = elfEmojiResponseLJFF.LJJLIIIJLLLLLLLZ()) != null) {
                jLongValue2 = lLJJLIIIJLLLLLLLZ.longValue();
            } else {
                jLongValue2 = 0;
            }
            if (jLJ != 0 && ((jLongValue2 < 100000 && !ElfEmojiDataManager.LJIIIIZZ(jLongValue2)) || (jLJ >= jLongValue && jLJ >= jLongValue2))) {
                i = 2;
            } else {
                i = 1;
            }
            new C1741610vJU(r6).LIZIZ(i, 1, jLongValue3);
        }
    }

    @Override // X.AbstractC1739910vGk
    public final boolean LJIIJ(View v, int i, BaseEmoji emoji) {
        Emoji detailEmoji;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        if (emoji.LIZ() && (detailEmoji = emoji.getDetailEmoji()) != null && detailEmoji.getAnimateUrl() != null) {
            C1739530vG8 c1739530vG8LIZ = C1739340vFp.LIZ(this.LIZJ, v, emoji, 10);
            int i2 = this.LIZLLL;
            c1739530vG8LIZ.LJ = (i - 1) % i2;
            c1739530vG8LIZ.LJFF = i2;
            this.LIZ.LJII.tryEmit(new C1740430vHa(c1739530vG8LIZ));
            return super.LJIIJ(v, i, emoji);
        }
        return false;
    }
}
