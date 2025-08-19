package X;

import com.adobe.xmp.XMPException;

/* renamed from: X.1Hsx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2376001Hsx extends AbstractC2375981Hsv {
    public int LIZJ;
    public String LIZLLL;
    public String LJ;
    public int LJFF;

    public C2376001Hsx() {
        this.LIZJ = 2048;
        this.LIZLLL = "\n";
        this.LJ = "  ";
    }

    public C2376001Hsx(int i) {
        super(i);
        this.LIZJ = 2048;
        this.LIZLLL = "\n";
        this.LJ = "  ";
    }

    @Override // X.AbstractC2375981Hsv
    public final String LIZJ(int i) {
        if (i == 16) {
            return "OMIT_PACKET_WRAPPER";
        }
        if (i == 32) {
            return "READONLY_PACKET";
        }
        if (i == 64) {
            return "USE_COMPACT_FORMAT";
        }
        if (i == 256) {
            return "INCLUDE_THUMBNAIL_PAD";
        }
        if (i == 512) {
            return "EXACT_PACKET_LENGTH";
        }
        if (i == 4096) {
            return "OMIT_XMPMETA_ELEMENT";
        }
        if (i != 8192) {
            return null;
        }
        return "NORMALIZED";
    }

    @Override // X.AbstractC2375981Hsv
    public final int LJFF() {
        return 13168;
    }

    public final String LJII() {
        int i = this.LIZ;
        if ((i & 3) == 2) {
            return "UTF-16BE";
        }
        if ((i & 3) == 3) {
            return "UTF-16LE";
        }
        return "UTF-8";
    }

    public final Object clone() {
        try {
            C2376001Hsx c2376001Hsx = new C2376001Hsx(this.LIZ);
            c2376001Hsx.LJFF = this.LJFF;
            c2376001Hsx.LJ = this.LJ;
            c2376001Hsx.LIZLLL = this.LIZLLL;
            c2376001Hsx.LIZJ = this.LIZJ;
            return c2376001Hsx;
        } catch (XMPException unused) {
            return null;
        }
    }
}
