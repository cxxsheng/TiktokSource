package X;

/* renamed from: X.0iw1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265780iw1 extends C1265760ivz {
    public final void LJIIIIZZ() {
        LIZ(',');
    }

    public final void LJIIIZ() {
        LIZ('{');
    }

    public final void LJIIJ() {
        LIZ('}');
    }

    public C1265780iw1(String str) {
        super(str);
    }

    public final void LJII(String str) {
        this.LIZ.LIZ('\"');
        LIZLLL(str);
        this.LIZ.LIZ('\"');
        this.LIZ.LIZ(':');
        LIZ(' ');
    }

    public final void LJIIJJI(String str) {
        LIZ('\"');
        if (str != null) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                if (cCharAt != '\f') {
                    if (cCharAt != '\r') {
                        if (cCharAt != '\"' && cCharAt != '\\') {
                            if (cCharAt != 8232 && cCharAt != 8233) {
                                switch (cCharAt) {
                                    case '\b':
                                        LIZLLL("\\b");
                                        break;
                                    case '\t':
                                        LIZLLL("\\t");
                                        break;
                                    case '\n':
                                        LIZLLL("\\n");
                                        break;
                                    default:
                                        if (cCharAt <= 31) {
                                            LIZLLL(String.format("\\u%04x", Integer.valueOf(cCharAt)));
                                            break;
                                        } else {
                                            LIZ(cCharAt);
                                            break;
                                        }
                                }
                            } else {
                                LIZLLL(String.format("\\u%04x", Integer.valueOf(cCharAt)));
                            }
                        } else {
                            LIZ('\\');
                            LIZ(cCharAt);
                        }
                    } else {
                        LIZLLL("\\r");
                    }
                } else {
                    LIZLLL("\\f");
                }
            }
        }
        LIZ('\"');
    }
}
