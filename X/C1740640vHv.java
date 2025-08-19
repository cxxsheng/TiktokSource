package X;

import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfPageVM;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vHv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1740640vHv implements InterfaceC1741560vJP {
    @Override // X.InterfaceC1741560vJP
    public final void onGetSelfEmojis(List<? extends Emoji> emojis) {
        Intrinsics.checkNotNullParameter(emojis, "emojis");
        SelfPageVM.LJIJ(null, "onGetSelfEmojis", true);
        throw null;
    }

    @Override // X.InterfaceC1741560vJP
    public final void r0(List<? extends Emoji> emojis) {
        Intrinsics.checkNotNullParameter(emojis, "emojis");
        SelfPageVM.LJIJ(null, "onGetSelfEmojisMore", true);
        throw null;
    }

    @Override // X.InterfaceC1741560vJP
    public final void C3(String statusMsg, List emojis, boolean z) {
        Intrinsics.checkNotNullParameter(emojis, "emojis");
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        SelfPageVM.LJIJ(null, "onCollectSelfEmoji", z);
        throw null;
    }

    @Override // X.InterfaceC1741560vJP
    public final void LLZZ(String statusMsg, List emojis, boolean z) {
        Intrinsics.checkNotNullParameter(emojis, "emojis");
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        SelfPageVM.LJIJ(null, "onTopSelfEmoji", z);
        throw null;
    }

    @Override // X.InterfaceC1741560vJP
    public final void l(String statusMsg, List emojis, boolean z) {
        Intrinsics.checkNotNullParameter(emojis, "emojis");
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        SelfPageVM.LJIJ(null, "onDeleteSelfEmoji", z);
        throw null;
    }

    @Override // X.InterfaceC1741560vJP
    public final void p(String statusMsg, boolean z, List emojis, List addEmojis) {
        Intrinsics.checkNotNullParameter(emojis, "emojis");
        Intrinsics.checkNotNullParameter(addEmojis, "addEmojis");
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        SelfPageVM.LJIJ(null, "onBatchAddSelfEmoji", z);
        throw null;
    }

    @Override // X.InterfaceC1741560vJP
    public final void y3(List<? extends Emoji> emojis, Emoji emoji, boolean z, String statusMsg) {
        Intrinsics.checkNotNullParameter(emojis, "emojis");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        SelfPageVM.LJIJ(null, "onAddSelfEmoji", z);
        throw null;
    }
}
