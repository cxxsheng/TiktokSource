package com.aweme.im.platform.host.model.pad;

import X.C1DEC;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.dialog.PadBubbleDialogAnchorConfig;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes44.dex */
public interface IMPadComponent {
    void executePadAdaptOperation();

    Object getHandle();

    float getPadAdaptContentPaddingTop();

    C1DEC getPadAdaptDialogConfig();

    int getPadAdaptMaxHeight(float f, float f2);

    PadBubbleDialogAnchorConfig getPadBubbleAnchorConfig();

    Object getPointer();

    boolean isNeedTopBar();

    void setHandle(Object obj);

    Type type();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes31.dex */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type IPadBubblyDialogAdapter;
        public static final Type IPadCustomDialogAdapter;
        public static final Type IPadDialogAdapter;
        public static final Type IPadInnerCloseDialogAdapter;
        public static final Type IPadTopBarDialogAdapter;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("IPadDialogAdapter", 0);
            IPadDialogAdapter = type;
            Type type2 = new Type("IPadTopBarDialogAdapter", 1);
            IPadTopBarDialogAdapter = type2;
            Type type3 = new Type("IPadInnerCloseDialogAdapter", 2);
            IPadInnerCloseDialogAdapter = type3;
            Type type4 = new Type("IPadCustomDialogAdapter", 3);
            IPadCustomDialogAdapter = type4;
            Type type5 = new Type("IPadBubblyDialogAdapter", 4);
            IPadBubblyDialogAdapter = type5;
            Type[] typeArr = {type, type2, type3, type4, type5};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i) {
        }
    }
}
