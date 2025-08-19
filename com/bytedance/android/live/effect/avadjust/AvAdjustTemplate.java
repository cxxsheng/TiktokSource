package com.bytedance.android.live.effect.avadjust;

import X.C1621630sBy;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AvAdjustTemplate {
    public static final Map<AvAdjustContentType, String> LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(AvAdjustContentType.COLOR_ADJUST, C1621630sBy.LJJIII(R.string.__res_0x7f1195df)), TuplesKt.to(AvAdjustContentType.LENS, C1621630sBy.LJJIII(R.string.__res_0x7f1195e0)));
    public final List<AvAdjustContentType> LIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AvAdjustContentType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AvAdjustContentType[] $VALUES;
        public static final AvAdjustContentType COLOR_ADJUST;
        public static final AvAdjustContentType LENS;

        public static EnumEntries<AvAdjustContentType> getEntries() {
            return $ENTRIES;
        }

        public static AvAdjustContentType[] values() {
            return (AvAdjustContentType[]) $VALUES.clone();
        }

        static {
            AvAdjustContentType avAdjustContentType = new AvAdjustContentType("COLOR_ADJUST", 0);
            COLOR_ADJUST = avAdjustContentType;
            AvAdjustContentType avAdjustContentType2 = new AvAdjustContentType("LENS", 1);
            LENS = avAdjustContentType2;
            AvAdjustContentType[] avAdjustContentTypeArr = {avAdjustContentType, avAdjustContentType2};
            $VALUES = avAdjustContentTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(avAdjustContentTypeArr);
        }

        public static AvAdjustContentType valueOf(String str) {
            return (AvAdjustContentType) Enum.valueOf(AvAdjustContentType.class, str);
        }

        public AvAdjustContentType(String str, int i) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AvAdjustTemplate(List<? extends AvAdjustContentType> types) {
        Intrinsics.checkNotNullParameter(types, "types");
        this.LIZ = types;
    }
}
