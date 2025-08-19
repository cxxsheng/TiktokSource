package X;

import com.adobe.xmp.XMPException;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;

/* renamed from: X.1Hsw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2375991Hsw extends AbstractC2375981Hsv {
    public C2375991Hsw() {
    }

    public C2375991Hsw(int i) {
        super(i);
    }

    @Override // X.AbstractC2375981Hsv
    public final void LIZ(int i) throws XMPException {
        if ((i & 256) > 0 && (i & 512) > 0) {
            throw new XMPException("IsStruct and IsArray options are mutually exclusive", 103);
        }
        if ((i & 2) > 0 && (i & CameraPositionConfigMaxFrameSize.DEFAULT) > 0) {
            throw new XMPException("Structs and arrays can't have \"value\" options", 103);
        }
    }

    @Override // X.AbstractC2375981Hsv
    public final String LIZJ(int i) {
        switch (i) {
            case Integer.MIN_VALUE:
                return "SCHEMA_NODE";
            case 2:
                return "URI";
            case 16:
                return "HAS_QUALIFIER";
            case 32:
                return "QUALIFIER";
            case 64:
                return "HAS_LANGUAGE";
            case 128:
                return "HAS_TYPE";
            case 256:
                return "STRUCT";
            case 512:
                return "ARRAY";
            case 1024:
                return "ARRAY_ORDERED";
            case 2048:
                return "ARRAY_ALTERNATE";
            case 4096:
                return "ARRAY_ALT_TEXT";
            default:
                return null;
        }
    }

    @Override // X.AbstractC2375981Hsv
    public final int LJFF() {
        return -2147475470;
    }

    public final boolean LJII() {
        return LIZLLL(64);
    }

    public final boolean LJIIIIZZ() {
        return LIZLLL(512);
    }

    public final boolean LJIIIZ() {
        return LIZLLL(4096);
    }

    public final boolean LJIIJJI() {
        return LIZLLL(Integer.MIN_VALUE);
    }

    public final void LJIIL(boolean z) {
        LJI(256, z);
    }

    public final boolean LJIIJ() {
        if ((this.LIZ & CameraPositionConfigMaxFrameSize.DEFAULT) > 0) {
            return true;
        }
        return false;
    }
}
