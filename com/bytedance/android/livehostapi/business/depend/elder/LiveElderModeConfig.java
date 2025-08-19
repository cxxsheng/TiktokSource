package com.bytedance.android.livehostapi.business.depend.elder;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class LiveElderModeConfig {

    @SerializedName("live_enable_edit_resources")
    public boolean LIZ;

    @SerializedName("live_enable_elder_mode")
    public boolean LIZIZ;

    @SerializedName("live_elder_mode_font_scale")
    public FontScale LIZJ = FontScale.FONT_SCALE_BY_RESOURCE;

    @SerializedName("live_enable_sp_unit")
    public boolean LIZLLL;

    public final void LIZJ() {
        this.LIZ = true;
    }

    public final void LIZLLL() {
        this.LIZIZ = true;
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final FontScale LIZIZ() {
        return this.LIZJ;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class FontScale {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FontScale[] $VALUES;
        public static final FontScale FONT_SCALE_BY_RESOURCE;
        public static final FontScale FONT_SCALE_LARGE_115;
        public static final FontScale FONT_SCALE_LARGE_125;
        public static final FontScale FONT_SCALE_NORMAL;

        public static EnumEntries<FontScale> getEntries() {
            return $ENTRIES;
        }

        public static FontScale[] values() {
            return (FontScale[]) $VALUES.clone();
        }

        static {
            FontScale fontScale = new FontScale("FONT_SCALE_BY_RESOURCE", 0);
            FONT_SCALE_BY_RESOURCE = fontScale;
            FontScale fontScale2 = new FontScale("FONT_SCALE_NORMAL", 1);
            FONT_SCALE_NORMAL = fontScale2;
            FontScale fontScale3 = new FontScale("FONT_SCALE_LARGE_115", 2);
            FONT_SCALE_LARGE_115 = fontScale3;
            FontScale fontScale4 = new FontScale("FONT_SCALE_LARGE_125", 3);
            FONT_SCALE_LARGE_125 = fontScale4;
            FontScale[] fontScaleArr = {fontScale, fontScale2, fontScale3, fontScale4};
            $VALUES = fontScaleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(fontScaleArr);
        }

        public static FontScale valueOf(String str) {
            return (FontScale) Enum.valueOf(FontScale.class, str);
        }

        public FontScale(String str, int i) {
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveElderModeConfig(enableEditResources=");
        sb.append(this.LIZ);
        sb.append(", enableElderMode=");
        sb.append(this.LIZIZ);
        sb.append(", enableSpUnit=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LJ(FontScale fontScale) {
        Intrinsics.checkNotNullParameter(fontScale, "<set-?>");
        this.LIZJ = fontScale;
    }
}
