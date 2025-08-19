package X;

import org.commonmark.internal.LinkReferenceDefinitionParser;

/* renamed from: X.1FzR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public /* synthetic */ class C2329061FzR {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LinkReferenceDefinitionParser.State.values().length];
        LIZ = iArr;
        try {
            iArr[LinkReferenceDefinitionParser.State.PARAGRAPH.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZ[LinkReferenceDefinitionParser.State.START_DEFINITION.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            LIZ[LinkReferenceDefinitionParser.State.LABEL.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            LIZ[LinkReferenceDefinitionParser.State.DESTINATION.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            LIZ[LinkReferenceDefinitionParser.State.START_TITLE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            LIZ[LinkReferenceDefinitionParser.State.TITLE.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
