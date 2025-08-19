package X;

import android.view.View;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelVM;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vH0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1740070vH0 extends AbstractC1739910vGk {
    public Resources LJIIL;
    public List<? extends Emoji> LJIILIIL;

    @Override // com.ss.android.ugc.aweme.emoji.base.IEmojiType
    public final int LIZIZ() {
        return 8;
    }

    @Override // X.AbstractC1739910vGk
    public final void LJIIIZ() {
        super.LJIIIZ();
        LJIIZILJ(null);
    }

    @Override // X.AbstractC1739910vGk, com.ss.android.ugc.aweme.emoji.base.IEmojiType
    public final long getResourceId() {
        Resources resources = this.LJIIL;
        if (resources != null) {
            return resources.getId();
        }
        return -1L;
    }

    @Override // X.AbstractC1739910vGk, com.ss.android.ugc.aweme.emoji.base.IEmojiType
    public final String LIZJ() {
        Long lValueOf;
        Resources resources = this.LJIIL;
        if (resources != null) {
            lValueOf = Long.valueOf(resources.getId());
        } else {
            lValueOf = null;
        }
        return C0K63.LIZ(8, lValueOf);
    }

    public final void LJIILLIIL() {
        C1740850vIG c1740850vIG;
        this.LJIIL = C1737250vCS.LIZ.LJIIIZ;
        AbstractC1740950vIQ abstractC1740950vIQ = this.LIZIZ;
        if ((abstractC1740950vIQ instanceof C1740850vIG) && (c1740850vIG = (C1740850vIG) abstractC1740950vIQ) != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(c1740850vIG.LIZJ);
            if (((List) new Pair(c1740850vIG.LIZLLL, arrayList).getSecond()) != null && (!r0.isEmpty())) {
                LJIJ("initResource");
            }
        }
    }

    @Override // X.AbstractC1739910vGk
    public final void LJI(BaseEmoji emojiItem) {
        Intrinsics.checkNotNullParameter(emojiItem, "emojiItem");
        emojiItem.LJIIIIZZ = "click_lite_emoji_panel";
    }

    public final void LJIIZILJ(List<? extends Emoji> list) {
        List<BaseEmoji> listLJIILIIL;
        this.LJIILIIL = list;
        if (list != null && (listLJIILIIL = LJIILIIL(list)) != null && (!listLJIILIIL.isEmpty())) {
            this.LJFF.setValue(new C1739970vGq(C1740530vHk.LIZ, listLJIILIIL));
        } else {
            this.LJFF.setValue(new C1739970vGq(C1740520vHj.LIZ, CollectionsKt__CollectionsKt.emptyList()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ(java.lang.String r8) {
        /*
            r7 = this;
            java.lang.String r0 = "from"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            X.0vIQ r2 = r7.LIZIZ
            boolean r0 = r2 instanceof X.C1740850vIG
            r5 = 0
            if (r0 == 0) goto L6d
            X.0vIG r2 = (X.C1740850vIG) r2
            if (r2 == 0) goto L6d
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.emoji.model.Emoji> r0 = r2.LIZJ
            r1.addAll(r0)
            kotlin.Pair r3 = new kotlin.Pair
            com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources r0 = r2.LIZLLL
            r3.<init>(r0, r1)
            java.lang.Object r2 = r3.getFirst()
            if (r2 == 0) goto L6d
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.Object r0 = r3.getSecond()
            r1.<init>(r2, r0)
            java.lang.Object r4 = r1.getSecond()
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r0 = r1.getFirst()
            com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources r0 = (com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources) r0
        L3c:
            r7.LJIIL = r0
            java.util.List<? extends com.ss.android.ugc.aweme.emoji.model.Emoji> r0 = r7.LJIILIIL
            r6 = 1
            if (r0 == 0) goto L71
            if (r4 == 0) goto L71
            int r1 = r0.size()
            int r0 = r4.size()
            if (r1 != r0) goto L71
            int r3 = r4.size()
            r2 = 0
        L54:
            if (r2 >= r3) goto L70
            java.util.List<? extends com.ss.android.ugc.aweme.emoji.model.Emoji> r0 = r7.LJIILIIL
            if (r0 == 0) goto L6b
            java.lang.Object r1 = r0.get(r2)
        L5e:
            java.lang.Object r0 = r4.get(r2)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L71
            int r2 = r2 + 1
            goto L54
        L6b:
            r1 = r5
            goto L5e
        L6d:
            r4 = r5
            r0 = r5
            goto L3c
        L70:
            r6 = 0
        L71:
            java.lang.String r2 = ",queryData?.size="
            if (r6 == 0) goto L9c
            r7.LJIIZILJ(r4)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "update from:"
            r1.append(r0)
            r1.append(r8)
            r1.append(r2)
            if (r4 == 0) goto L91
            int r0 = r4.size()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
        L91:
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            return
        L9c:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "not update from:"
            r1.append(r0)
            r1.append(r8)
            r1.append(r2)
            if (r4 == 0) goto Lb5
            int r0 = r4.size()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
        Lb5:
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1740070vH0.LJIJ(java.lang.String):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1740070vH0(EmoticonPanelVM panelVM, AbstractC1740950vIQ abstractC1740950vIQ) {
        super(panelVM, abstractC1740950vIQ);
        Intrinsics.checkNotNullParameter(panelVM, "panelVM");
        if (abstractC1740950vIQ != null) {
            abstractC1740950vIQ.LIZJ(new InterfaceC1742070vKE() { // from class: X.0vH1
                @Override // X.InterfaceC1742070vKE
                public final void LIZ(C1740410vHY updateCase) {
                    Intrinsics.checkNotNullParameter(updateCase, "updateCase");
                    this.LIZ.LJIJ("interactive data change");
                }
            });
        }
    }

    @Override // X.AbstractC1739910vGk
    public final boolean LJIIJ(View v, int i, BaseEmoji emoji) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        if (emoji.LIZ()) {
            C1739530vG8 c1739530vG8LIZ = C1739340vFp.LIZ(this.LIZJ, v, emoji, 8);
            int i2 = this.LIZLLL;
            c1739530vG8LIZ.LJ = i % i2;
            c1739530vG8LIZ.LJFF = i2;
            this.LIZ.LJII.tryEmit(new C1740430vHa(c1739530vG8LIZ));
            return super.LJIIJ(v, i, emoji);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002e  */
    @Override // X.AbstractC1739910vGk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(com.ss.android.ugc.aweme.base.ui.RemoteImageView r3, com.ss.android.ugc.aweme.emoji.base.BaseEmoji r4, X.AbstractC1739910vGk r5, int r6) {
        /*
            r2 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "emoji"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "emojiType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            boolean r0 = r4.LIZ()
            if (r0 == 0) goto L2d
            java.lang.String r0 = "click_emoji_panel"
            r4.LJFF = r0
            com.ss.android.ugc.aweme.emoji.model.Emoji r0 = r4.getDetailEmoji()
            if (r0 == 0) goto L2e
            boolean r1 = r0.isSpecialEmojiType()
            r0 = 1
            if (r1 != r0) goto L2e
        L26:
            r4.LJII = r0
            com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelVM r0 = r2.LIZ
            r0.LJ(r3, r4, r5, r6)
        L2d:
            return
        L2e:
            r0 = 0
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1740070vH0.LJIIJJI(com.ss.android.ugc.aweme.base.ui.RemoteImageView, com.ss.android.ugc.aweme.emoji.base.BaseEmoji, X.0vGk, int):void");
    }
}
