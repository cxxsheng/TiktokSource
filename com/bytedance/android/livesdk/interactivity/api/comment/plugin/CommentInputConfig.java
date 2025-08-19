package com.bytedance.android.livesdk.interactivity.api.comment.plugin;

import androidx.core.view.ViewCompat;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class CommentInputConfig {
    public final State LIZ;
    public final State LIZIZ;
    public final State LIZJ;
    public final State LIZLLL;
    public final State LJ;
    public final State LJFF;
    public final State LJI;
    public final State LJII;
    public final State LJIIIIZZ;
    public final State LJIIIZ;
    public final State LJIIJ;
    public final State LJIIJJI;
    public final boolean LJIIL;
    public final boolean LJIILIIL;
    public final boolean LJIILJJIL;
    public final boolean LJIILL;
    public final State LJIILLIIL;
    public final String LJIIZILJ;
    public final boolean LJIJ;
    public final boolean LJIJI;
    public final State LJIJJ;
    public final boolean LJIJJLI;
    public final State LJIL;
    public final State LJJ;

    public CommentInputConfig() {
        this(null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, null, null, false, null, null, null, ViewCompat.MEASURED_SIZE_MASK);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommentInputConfig)) {
            return false;
        }
        CommentInputConfig commentInputConfig = (CommentInputConfig) obj;
        return this.LIZ == commentInputConfig.LIZ && this.LIZIZ == commentInputConfig.LIZIZ && this.LIZJ == commentInputConfig.LIZJ && this.LIZLLL == commentInputConfig.LIZLLL && this.LJ == commentInputConfig.LJ && this.LJFF == commentInputConfig.LJFF && this.LJI == commentInputConfig.LJI && this.LJII == commentInputConfig.LJII && this.LJIIIIZZ == commentInputConfig.LJIIIIZZ && this.LJIIIZ == commentInputConfig.LJIIIZ && this.LJIIJ == commentInputConfig.LJIIJ && this.LJIIJJI == commentInputConfig.LJIIJJI && this.LJIIL == commentInputConfig.LJIIL && this.LJIILIIL == commentInputConfig.LJIILIIL && this.LJIILJJIL == commentInputConfig.LJIILJJIL && this.LJIILL == commentInputConfig.LJIILL && this.LJIILLIIL == commentInputConfig.LJIILLIIL && Intrinsics.areEqual(this.LJIIZILJ, commentInputConfig.LJIIZILJ) && this.LJIJ == commentInputConfig.LJIJ && this.LJIJI == commentInputConfig.LJIJI && this.LJIJJ == commentInputConfig.LJIJJ && this.LJIJJLI == commentInputConfig.LJIJJLI && this.LJIL == commentInputConfig.LJIL && this.LJJ == commentInputConfig.LJJ;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ.hashCode()) * 31) + this.LJIIJ.hashCode()) * 31) + this.LJIIJJI.hashCode()) * 31) + (this.LJIIL ? 1231 : 1237)) * 31) + (this.LJIILIIL ? 1231 : 1237)) * 31) + (this.LJIILJJIL ? 1231 : 1237)) * 31) + (this.LJIILL ? 1231 : 1237)) * 31) + this.LJIILLIIL.hashCode()) * 31;
        String str = this.LJIIZILJ;
        return ((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.LJIJ ? 1231 : 1237)) * 31) + (this.LJIJI ? 1231 : 1237)) * 31) + this.LJIJJ.hashCode()) * 31) + (this.LJIJJLI ? 1231 : 1237)) * 31) + this.LJIL.hashCode()) * 31) + this.LJJ.hashCode();
    }

    public final String toString() {
        return "CommentInputConfig(enableDanmu=" + this.LIZ + ", enableSubscribeEmoji=" + this.LIZIZ + ", enableVoiceEntry=" + this.LIZJ + ", enableAsr=" + this.LIZLLL + ", enableVideoEntry=" + this.LJ + ", enableHotMsg=" + this.LJFF + ", enableEmotionalText=" + this.LJI + ", enableCustomerEntrance=" + this.LJII + ", enableFrequentChat=" + this.LJIIIIZZ + ", enableAI=" + this.LJIIIZ + ", enableInteractivityShare=" + this.LJIIJ + ", enableRaisePublicScreen=" + this.LJIIJJI + ", ignoreUserBanned=" + this.LJIIL + ", ignoreAnchorBanned=" + this.LJIILIIL + ", ignoreFixComment=" + this.LJIILJJIL + ", ignoreLandscapeBarrageBlock=" + this.LJIILL + ", enableQuickComment=" + this.LJIILLIIL + ", hintText=" + this.LJIIZILJ + ", enableMention=" + this.LJIJ + ", enableMentionFriend=" + this.LJIJI + ", enableActivityEmoji=" + this.LJIJJ + ", enableHighlight=" + this.LJIJJLI + ", enableFusionEmoji=" + this.LJIL + ", enableWordAssociate=" + this.LJJ + ')';
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State ForceOpen;
        public static final State ForeClose;
        public static final State NotCare;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("ForceOpen", 0);
            ForceOpen = state;
            State state2 = new State("ForeClose", 1);
            ForeClose = state2;
            State state3 = new State("NotCare", 2);
            NotCare = state3;
            State[] stateArr = {state, state2, state3};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public State(String str, int i) {
        }
    }

    public CommentInputConfig(State state, State state2, State state3, State state4, State state5, State state6, State state7, State state8, State state9, State state10, State state11, boolean z, boolean z2, boolean z3, boolean z4, State state12, String str, boolean z5, State state13, State state14, State state15, int i) {
        State enableAsr;
        State enableVideoEntry = state4;
        State enableVoiceEntry = state3;
        State state16 = state2;
        boolean z6 = z;
        State enableRaisePublicScreen = state11;
        State enableInteractivityShare = state10;
        State enableAI = state9;
        State enableFrequentChat = state8;
        State enableCustomerEntrance = state7;
        boolean z7 = z2;
        State enableEmotionalText = state6;
        State enableHotMsg = state5;
        State enableFusionEmoji = state14;
        State enableActivityEmoji = state13;
        String str2 = str;
        State enableWordAssociate = state15;
        State enableQuickComment = state12;
        boolean z8 = z4;
        boolean z9 = z5;
        boolean z10 = z3;
        State state17 = (i & 1) != 0 ? State.NotCare : state;
        state16 = (i & 2) != 0 ? State.NotCare : state16;
        enableVoiceEntry = (i & 4) != 0 ? State.NotCare : enableVoiceEntry;
        if ((i & 8) != 0) {
            enableAsr = State.NotCare;
        } else {
            enableAsr = null;
        }
        enableVideoEntry = (i & 16) != 0 ? State.NotCare : enableVideoEntry;
        enableHotMsg = (i & 32) != 0 ? State.NotCare : enableHotMsg;
        enableEmotionalText = (i & 64) != 0 ? State.NotCare : enableEmotionalText;
        enableCustomerEntrance = (i & 128) != 0 ? State.NotCare : enableCustomerEntrance;
        enableFrequentChat = (i & 256) != 0 ? State.NotCare : enableFrequentChat;
        enableAI = (i & 512) != 0 ? State.NotCare : enableAI;
        enableInteractivityShare = (i & 1024) != 0 ? State.NotCare : enableInteractivityShare;
        enableRaisePublicScreen = (i & 2048) != 0 ? State.NotCare : enableRaisePublicScreen;
        z6 = (i & 4096) != 0 ? false : z6;
        z7 = (i & 8192) != 0 ? false : z7;
        z10 = (i & 16384) != 0 ? false : z10;
        z8 = (32768 & i) != 0 ? false : z8;
        enableQuickComment = (65536 & i) != 0 ? State.NotCare : enableQuickComment;
        str2 = (131072 & i) != 0 ? null : str2;
        z9 = (262144 & i) != 0 ? false : z9;
        enableActivityEmoji = (1048576 & i) != 0 ? State.NotCare : enableActivityEmoji;
        enableFusionEmoji = (4194304 & i) != 0 ? State.NotCare : enableFusionEmoji;
        enableWordAssociate = (i & 8388608) != 0 ? State.NotCare : enableWordAssociate;
        State enableDanmu = state17;
        Intrinsics.checkNotNullParameter(enableDanmu, "enableDanmu");
        State enableSubscribeEmoji = state16;
        Intrinsics.checkNotNullParameter(enableSubscribeEmoji, "enableSubscribeEmoji");
        Intrinsics.checkNotNullParameter(enableVoiceEntry, "enableVoiceEntry");
        Intrinsics.checkNotNullParameter(enableAsr, "enableAsr");
        Intrinsics.checkNotNullParameter(enableVideoEntry, "enableVideoEntry");
        Intrinsics.checkNotNullParameter(enableHotMsg, "enableHotMsg");
        Intrinsics.checkNotNullParameter(enableEmotionalText, "enableEmotionalText");
        Intrinsics.checkNotNullParameter(enableCustomerEntrance, "enableCustomerEntrance");
        Intrinsics.checkNotNullParameter(enableFrequentChat, "enableFrequentChat");
        Intrinsics.checkNotNullParameter(enableAI, "enableAI");
        Intrinsics.checkNotNullParameter(enableInteractivityShare, "enableInteractivityShare");
        Intrinsics.checkNotNullParameter(enableRaisePublicScreen, "enableRaisePublicScreen");
        Intrinsics.checkNotNullParameter(enableQuickComment, "enableQuickComment");
        Intrinsics.checkNotNullParameter(enableActivityEmoji, "enableActivityEmoji");
        Intrinsics.checkNotNullParameter(enableFusionEmoji, "enableFusionEmoji");
        Intrinsics.checkNotNullParameter(enableWordAssociate, "enableWordAssociate");
        this.LIZ = state17;
        this.LIZIZ = state16;
        this.LIZJ = enableVoiceEntry;
        this.LIZLLL = enableAsr;
        this.LJ = enableVideoEntry;
        this.LJFF = enableHotMsg;
        this.LJI = enableEmotionalText;
        this.LJII = enableCustomerEntrance;
        this.LJIIIIZZ = enableFrequentChat;
        this.LJIIIZ = enableAI;
        this.LJIIJ = enableInteractivityShare;
        this.LJIIJJI = enableRaisePublicScreen;
        this.LJIIL = z6;
        this.LJIILIIL = z7;
        this.LJIILJJIL = z10;
        this.LJIILL = z8;
        this.LJIILLIIL = enableQuickComment;
        this.LJIIZILJ = str2;
        this.LJIJ = z9;
        this.LJIJI = false;
        this.LJIJJ = enableActivityEmoji;
        this.LJIJJLI = false;
        this.LJIL = enableFusionEmoji;
        this.LJJ = enableWordAssociate;
    }
}
