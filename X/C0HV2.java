package X;

import java.lang.Character;

/* renamed from: X.0HV2, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HV2 {
    public static boolean LIZ(char c) {
        Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(c);
        if (unicodeBlockOf != Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS && unicodeBlockOf != Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS && unicodeBlockOf != Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_A && unicodeBlockOf != Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_B && unicodeBlockOf != Character.UnicodeBlock.CJK_SYMBOLS_AND_PUNCTUATION && unicodeBlockOf != Character.UnicodeBlock.HALFWIDTH_AND_FULLWIDTH_FORMS && unicodeBlockOf != Character.UnicodeBlock.GENERAL_PUNCTUATION) {
            return false;
        }
        return true;
    }
}
