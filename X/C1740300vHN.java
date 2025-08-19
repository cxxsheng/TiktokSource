package X;

import android.view.View;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.clonex.CloneXEmojiManager;
import com.ss.android.ugc.aweme.emoji.clonex.model.CloneXDataState;
import com.ss.android.ugc.aweme.emoji.clonex.model.CloneXEmojiRawData;
import com.ss.android.ugc.aweme.emoji.clonex.model.CloneXMultiEmojiRawData;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;

/* renamed from: X.0vHN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1740300vHN extends AbstractC1739910vGk {
    public static boolean LJIILL;
    public InterfaceC1741420vJB LJIIL;
    public Job LJIILIIL;
    public List<? extends Emoji> LJIILJJIL;

    @Override // com.ss.android.ugc.aweme.emoji.base.IEmojiType
    public final int LIZIZ() {
        return 17;
    }

    @Override // X.AbstractC1739910vGk
    public final void LJIIIZ() {
        super.LJIIIZ();
        LJIIZILJ(new ArrayList());
    }

    public final C1740860vIH LJIILLIIL() {
        AbstractC1740950vIQ abstractC1740950vIQ = this.LIZIZ;
        if (abstractC1740950vIQ instanceof C1740860vIH) {
            return (C1740860vIH) abstractC1740950vIQ;
        }
        return null;
    }

    @Override // X.AbstractC1739910vGk
    public final void LJI(BaseEmoji emojiItem) {
        Intrinsics.checkNotNullParameter(emojiItem, "emojiItem");
        emojiItem.LJIIIIZZ = "click_avatar_emoji_panel";
    }

    @Override // X.AbstractC1739910vGk
    public final void LJIILL(String str) {
        C1740860vIH c1740860vIHLJIILLIIL = LJIILLIIL();
        if (c1740860vIHLJIILLIIL != null) {
            c1740860vIHLJIILLIIL.LJI(C1742000vK7.LIZ);
        }
    }

    public final void LJIIZILJ(List<? extends Emoji> list) {
        List<? extends Emoji> list2 = this.LJIILJJIL;
        if (list2 != null && !list2.isEmpty() && list != null && !list.isEmpty() && list2.size() == list.size()) {
            int size = list2.size();
            for (int i = 0; i < size; i++) {
                if (Intrinsics.areEqual(list2.get(i), list.get(i))) {
                }
            }
            IMLog.i("CloneXPageVM", "update emojiList, but data not change");
            return;
        }
        this.LJIILJJIL = list;
        LJIILJJIL("setEmojiList", null);
    }

    @Override // X.AbstractC1739910vGk
    public final BaseEmoji LJII(int i, C1739790vGY c1739790vGY) {
        if (i == 0) {
            return null;
        }
        return super.LJII(i, c1739790vGY);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1740300vHN(com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelVM r9, X.AbstractC1740950vIQ r10) {
        /*
            r8 = this;
            java.lang.String r0 = "panelVM"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r8.<init>(r9, r10)
            Y.AObjectS148S0100000_8 r6 = new Y.AObjectS148S0100000_8
            r0 = 3
            r6.<init>(r8, r0)
            Y.AObjectS88S0200000_34 r7 = new Y.AObjectS88S0200000_34
            r0 = 0
            r7.<init>(r8, r9, r0)
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0vds r1 = r0.getLegacy()
            r0 = 3
            boolean r0 = r1.LJJJJ(r0)
            if (r0 == 0) goto L69
            android.view.ViewGroup r0 = r9.LJ
            if (r0 == 0) goto L69
            androidx.lifecycle.LifecycleOwner r4 = androidx.lifecycle.ViewTreeLifecycleOwner.get(r0)
        L29:
            X.0vIH r5 = r8.LJIILLIIL()
            if (r5 == 0) goto L5c
            android.content.Context r3 = r9.LIZ
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r5.LIZJ = r3
            r5.LIZLLL = r6
            r5.LJ = r7
            com.ss.android.ugc.aweme.emoji.clonex.CloneXEmojiManager r2 = com.ss.android.ugc.aweme.emoji.clonex.CloneXEmojiManager.a
            r2.getClass()
            if (r4 != 0) goto L5f
            androidx.lifecycle.LifecycleOwner r1 = X.C1740940vIP.LIZ(r3)
            if (r1 != 0) goto L60
        L49:
            com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams r0 = r5.LIZ
            java.lang.String r0 = r0.otherSecUid
            int r0 = r0.length()
            if (r0 <= 0) goto L5d
            r0 = 1
        L54:
            if (r4 != 0) goto L6b
            androidx.lifecycle.LifecycleOwner r4 = X.C1740940vIP.LIZ(r3)
            if (r4 != 0) goto L6b
        L5c:
            return
        L5d:
            r0 = 0
            goto L54
        L5f:
            r1 = r4
        L60:
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = com.ss.android.ugc.aweme.emoji.clonex.CloneXEmojiManager.g
            r0.removeObservers(r1)
            r0.observe(r1, r7)
            goto L49
        L69:
            r4 = 0
            goto L29
        L6b:
            if (r0 == 0) goto L83
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = com.ss.android.ugc.aweme.emoji.clonex.CloneXEmojiManager.e
            r0.removeObservers(r4)
            r0.observe(r4, r6)
        L75:
            int r0 = com.ss.android.ugc.aweme.emoji.clonex.CloneXEmojiManager.d
            int r0 = r0 + 1
            com.ss.android.ugc.aweme.emoji.clonex.CloneXEmojiManager.d = r0
            androidx.lifecycle.Lifecycle r0 = r4.getLifecycle()
            r0.addObserver(r2)
            return
        L83:
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = com.ss.android.ugc.aweme.emoji.clonex.CloneXEmojiManager.f
            r0.removeObservers(r4)
            r0.observe(r4, r6)
            goto L75
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1740300vHN.<init>(com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelVM, X.0vIQ):void");
    }

    @Override // X.AbstractC1739910vGk
    public final void LJIILJJIL(String str, C1740410vHY c1740410vHY) {
        CloneXDataState state;
        CloneXDataState state2;
        if (!C1734930v8i.LIZ()) {
            this.LJFF.setValue(new C1739970vGq(C1740500vHh.LIZ, CollectionsKt__CollectionsKt.emptyList()));
            return;
        }
        CloneXEmojiManager cloneXEmojiManager = CloneXEmojiManager.a;
        String str2 = this.LIZJ.otherSecUid;
        cloneXEmojiManager.getClass();
        C1739970vGq c1739970vGq = null;
        if (((ArrayList) CloneXEmojiManager.LIZIZ(str2)).isEmpty()) {
            C1740900vIL c1740900vIL = CloneXEmojiManager.j;
            if (c1740900vIL == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selfPresenter");
                c1740900vIL = null;
            }
            CloneXEmojiRawData value = c1740900vIL.LIZIZ.getValue();
            if (value != null) {
                state = value.getState();
            } else {
                state = null;
            }
            CloneXDataState cloneXDataState = CloneXDataState.ERROR;
            if (state == cloneXDataState) {
                C1740880vIJ c1740880vIJ = CloneXEmojiManager.k;
                if (c1740880vIJ == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("multiPresenter");
                    c1740880vIJ = null;
                }
                c1740880vIJ.getClass();
                if (str2 != null && str2.length() != 0) {
                    CloneXMultiEmojiRawData cloneXMultiEmojiRawData = c1740880vIJ.LIZIZ.get(str2);
                    if (cloneXMultiEmojiRawData != null) {
                        state2 = cloneXMultiEmojiRawData.getState();
                    } else {
                        state2 = null;
                    }
                    if (state2 == cloneXDataState) {
                        this.LJFF.setValue(new C1739970vGq(C1740510vHi.LIZ, CollectionsKt__CollectionsKt.emptyList()));
                        return;
                    }
                }
            }
        }
        List<? extends Emoji> list = this.LJIILJJIL;
        if (list != null) {
            List<BaseEmoji> listLJIILIIL = LJIILIIL(list);
            if (!((ArrayList) listLJIILIIL).isEmpty()) {
                c1739970vGq = new C1739970vGq(C1740530vHk.LIZ, listLJIILIIL);
            }
        }
        MutableStateFlow<C1739970vGq> mutableStateFlow = this.LJFF;
        if (c1739970vGq == null) {
            c1739970vGq = new C1739970vGq(C1740500vHh.LIZ, CollectionsKt__CollectionsKt.emptyList());
        }
        mutableStateFlow.setValue(c1739970vGq);
    }

    @Override // X.AbstractC1739910vGk
    public final boolean LJIIJ(View v, int i, BaseEmoji emoji) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        if (emoji.LIZ()) {
            C1739530vG8 c1739530vG8LIZ = C1739340vFp.LIZ(this.LIZJ, v, emoji, 17);
            int i2 = this.LIZLLL;
            c1739530vG8LIZ.LJ = i % i2;
            c1739530vG8LIZ.LJFF = i2;
            this.LIZ.LJII.tryEmit(new C1740430vHa(c1739530vG8LIZ));
            return super.LJIIJ(v, i, emoji);
        }
        return false;
    }
}
