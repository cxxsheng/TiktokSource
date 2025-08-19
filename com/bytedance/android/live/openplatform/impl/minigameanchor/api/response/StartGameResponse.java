package com.bytedance.android.live.openplatform.impl.minigameanchor.api.response;

import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes25.dex */
public final class StartGameResponse {

    @SerializedName("start_id")
    public String LIZ = "";

    @SerializedName("mp_id")
    public String LIZIZ = "";

    @SerializedName("card_set_status")
    public int LIZJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes8.dex */
    public static final class CardSetStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CardSetStatus[] $VALUES;
        public static final CardSetStatus Failed;
        public static final CardSetStatus Success;
        public final int status;

        public static EnumEntries<CardSetStatus> getEntries() {
            return $ENTRIES;
        }

        public final int getStatus() {
            return this.status;
        }

        public static CardSetStatus[] values() {
            return (CardSetStatus[]) $VALUES.clone();
        }

        static {
            CardSetStatus cardSetStatus = new CardSetStatus("Success", 0, 1);
            Success = cardSetStatus;
            CardSetStatus cardSetStatus2 = new CardSetStatus("Failed", 1, 2);
            Failed = cardSetStatus2;
            CardSetStatus[] cardSetStatusArr = {cardSetStatus, cardSetStatus2};
            $VALUES = cardSetStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(cardSetStatusArr);
        }

        public static CardSetStatus valueOf(String str) {
            return (CardSetStatus) Enum.valueOf(CardSetStatus.class, str);
        }

        public CardSetStatus(String str, int i, int i2) {
            this.status = i2;
        }
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }
}
