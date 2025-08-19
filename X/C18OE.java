package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18OE, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18OE {
    public final String LIZ;
    public String LIZIZ;
    public int LIZJ;

    public C18OE(int i, int i2, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ = "";
        this.LIZIZ = "";
        switch (i) {
            case 0:
                this.LIZ = "IMEI";
                break;
            case 1:
                this.LIZ = "OAID";
                break;
            case 2:
                this.LIZ = "MAC_ADDRESS";
                break;
            case 3:
                this.LIZ = "ICCID";
                break;
            case 4:
                this.LIZ = "MEID";
                break;
            case 5:
                this.LIZ = "SN";
                break;
            case 6:
                this.LIZ = "ANDROID_ID";
                break;
            case 7:
                this.LIZ = "CONTACTS";
                break;
            case 8:
                this.LIZ = "IMSI";
                break;
        }
        this.LIZJ = i2;
        this.LIZIZ = value;
    }
}
