package com.bytedance.android.livesdk.gift.platform.business.effect.service;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes37.dex */
public interface IGiftEffectInfoListener {
    void LIZ(int i, String str, String str2);

    void LIZIZ(int i, boolean z, float f, String str, boolean z2, String str2, String str3);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ViewIdentifier {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ViewIdentifier[] $VALUES;
        public static final ViewIdentifier MediaDecorationBehindSeat;
        public static final ViewIdentifier MediaDecorationFrontSeat;
        public static final ViewIdentifier Operation;
        public final String value;

        public static EnumEntries<ViewIdentifier> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static ViewIdentifier[] values() {
            return (ViewIdentifier[]) $VALUES.clone();
        }

        static {
            ViewIdentifier viewIdentifier = new ViewIdentifier("Operation", 0, "operation");
            Operation = viewIdentifier;
            ViewIdentifier viewIdentifier2 = new ViewIdentifier("MediaDecorationBehindSeat", 1, "media_decoration_behind_seat");
            MediaDecorationBehindSeat = viewIdentifier2;
            ViewIdentifier viewIdentifier3 = new ViewIdentifier("MediaDecorationFrontSeat", 2, "media_decoration_front_seat");
            MediaDecorationFrontSeat = viewIdentifier3;
            ViewIdentifier[] viewIdentifierArr = {viewIdentifier, viewIdentifier2, viewIdentifier3};
            $VALUES = viewIdentifierArr;
            $ENTRIES = EnumEntriesKt.enumEntries(viewIdentifierArr);
        }

        public static ViewIdentifier valueOf(String str) {
            return (ViewIdentifier) Enum.valueOf(ViewIdentifier.class, str);
        }

        public ViewIdentifier(String str, int i, String str2) {
            this.value = str2;
        }
    }
}
