package X;

/* renamed from: X.1Hsy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2376011Hsy extends AbstractC2375981Hsv {
    public C2376011Hsy() {
    }

    public C2376011Hsy(int i) {
        super(i);
    }

    @Override // X.AbstractC2375981Hsv
    public final String LIZJ(int i) {
        if (i == 0) {
            return "PROP_DIRECT";
        }
        if (i == 512) {
            return "ARRAY";
        }
        if (i == 1024) {
            return "ARRAY_ORDERED";
        }
        if (i == 2048) {
            return "ARRAY_ALTERNATE";
        }
        if (i != 4096) {
            return null;
        }
        return "ARRAY_ALT_TEXT";
    }

    @Override // X.AbstractC2375981Hsv
    public final int LJFF() {
        return 7680;
    }
}
