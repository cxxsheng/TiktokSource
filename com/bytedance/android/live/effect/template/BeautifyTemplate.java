package com.bytedance.android.live.effect.template;

import X.C1434120nJX;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class BeautifyTemplate {
    public final List<BeautifyContentType> LIZ;
    public boolean LIZIZ;
    public C1434120nJX LIZJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class BeautifyContentType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BeautifyContentType[] $VALUES;
        public static final BeautifyContentType BEAUTY;
        public static final BeautifyContentType BEAUTY_TEMPLATE;
        public static final BeautifyContentType BODY_BEAUTY;
        public static final BeautifyContentType FILTER;
        public static final BeautifyContentType MAKEUPS;
        public static final BeautifyContentType STICKER;

        public static EnumEntries<BeautifyContentType> getEntries() {
            return $ENTRIES;
        }

        public static BeautifyContentType[] values() {
            return (BeautifyContentType[]) $VALUES.clone();
        }

        static {
            BeautifyContentType beautifyContentType = new BeautifyContentType("BEAUTY_TEMPLATE", 0);
            BEAUTY_TEMPLATE = beautifyContentType;
            BeautifyContentType beautifyContentType2 = new BeautifyContentType("BEAUTY", 1);
            BEAUTY = beautifyContentType2;
            BeautifyContentType beautifyContentType3 = new BeautifyContentType("FILTER", 2);
            FILTER = beautifyContentType3;
            BeautifyContentType beautifyContentType4 = new BeautifyContentType("MAKEUPS", 3);
            MAKEUPS = beautifyContentType4;
            BeautifyContentType beautifyContentType5 = new BeautifyContentType("BODY_BEAUTY", 4);
            BODY_BEAUTY = beautifyContentType5;
            BeautifyContentType beautifyContentType6 = new BeautifyContentType("STICKER", 5);
            STICKER = beautifyContentType6;
            BeautifyContentType[] beautifyContentTypeArr = {beautifyContentType, beautifyContentType2, beautifyContentType3, beautifyContentType4, beautifyContentType5, beautifyContentType6};
            $VALUES = beautifyContentTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(beautifyContentTypeArr);
        }

        public static BeautifyContentType valueOf(String str) {
            return (BeautifyContentType) Enum.valueOf(BeautifyContentType.class, str);
        }

        public BeautifyContentType(String str, int i) {
        }
    }

    public final int hashCode() {
        Iterator<T> it = this.LIZ.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += ((BeautifyContentType) it.next()).hashCode();
        }
        return iHashCode;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BeautyFilterDialogTemplate(types=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BeautifyTemplate(List<? extends BeautifyContentType> types) {
        Intrinsics.checkNotNullParameter(types, "types");
        this.LIZ = types;
        this.LIZIZ = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        Class<?> cls = null;
        if (obj != null) {
            cls = obj.getClass();
        }
        if (!Intrinsics.areEqual(BeautifyTemplate.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.live.effect.template.BeautifyTemplate");
        BeautifyTemplate beautifyTemplate = (BeautifyTemplate) obj;
        if (beautifyTemplate.LIZ.size() != this.LIZ.size()) {
            return false;
        }
        for (Object obj2 : beautifyTemplate.LIZ) {
            if (!this.LIZ.contains(obj2)) {
                if (obj2 == null) {
                    return true;
                }
                return false;
            }
        }
        return true;
    }
}
