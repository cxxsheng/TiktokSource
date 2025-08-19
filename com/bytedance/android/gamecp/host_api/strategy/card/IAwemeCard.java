package com.bytedance.android.gamecp.host_api.strategy.card;

import X.InterfaceC19710211xJ;
import X.InterfaceC20233313zU;
import android.widget.FrameLayout;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GameStrategyVideoViewHolder;
import com.bytedance.android.gamecp.host_api.strategy.IFeedPlayerController;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes35.dex */
public interface IAwemeCard extends InterfaceC20233313zU {
    void LIZ(FrameLayout frameLayout, boolean z);

    void LIZJ(boolean z);

    void LIZLLL(FrameLayout frameLayout, boolean z);

    void LJ(AwemeAction$ActionType awemeAction$ActionType);

    void LJII(InterfaceC19710211xJ interfaceC19710211xJ, CardType cardType, IFeedPlayerController iFeedPlayerController);

    void LJIIIIZZ(AwemeAction$ActionType awemeAction$ActionType, Function1<? super AwemeAction$ActionResult, Unit> function1);

    void LJIIIZ(boolean z);

    void LJIIJ(GameStrategyVideoViewHolder gameStrategyVideoViewHolder);

    void LJIIJJI(String str, HashMap map);

    Long getJumpUri(InterfaceC19710211xJ interfaceC19710211xJ);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes28.dex */
    public static final class CardType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CardType[] $VALUES;
        public static final CardType IMAGE_TEXT;
        public static final CardType UNDEFINED;
        public static final CardType VIDEO;
        public final int type;

        public static EnumEntries<CardType> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }

        public static CardType[] values() {
            return (CardType[]) $VALUES.clone();
        }

        static {
            CardType cardType = new CardType("UNDEFINED", 0, 0);
            UNDEFINED = cardType;
            CardType cardType2 = new CardType("VIDEO", 1, 1);
            VIDEO = cardType2;
            CardType cardType3 = new CardType("IMAGE_TEXT", 2, 2);
            IMAGE_TEXT = cardType3;
            CardType[] cardTypeArr = {cardType, cardType2, cardType3};
            $VALUES = cardTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(cardTypeArr);
        }

        public static CardType valueOf(String str) {
            return (CardType) Enum.valueOf(CardType.class, str);
        }

        public CardType(String str, int i, int i2) {
            this.type = i2;
        }
    }
}
