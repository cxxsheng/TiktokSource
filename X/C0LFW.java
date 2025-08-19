package X;

import android.os.Bundle;

/* renamed from: X.0LFW, reason: invalid class name */
/* loaded from: classes5.dex */
public class C0LFW {
    public static C544140LFp LIZ(Bundle bundle) {
        C0LFS c0ldh;
        C544140LFp c544140LFp = new C544140LFp();
        int i = bundle.getInt("_aweme_open_sdk_params_media_content_type");
        if (i == 2) {
            c0ldh = new C544010LFc();
        } else if (i == 3) {
            c0ldh = new C544090LFk();
        } else if (i == 6) {
            c0ldh = new C543990LFa();
        } else if (i == 7) {
            c0ldh = new C544130LFo();
        } else if (i == 8) {
            c0ldh = new C544120LFn();
        } else if (i == 9) {
            c0ldh = new C544780LIb();
        } else if (i == 10) {
            c0ldh = new C544770LIa();
        } else if (i == 1) {
            c0ldh = new C0LDH();
        } else {
            c0ldh = null;
            c544140LFp.LIZ = c0ldh;
            return c544140LFp;
        }
        c0ldh.unserialize(bundle);
        c544140LFp.LIZ = c0ldh;
        return c544140LFp;
    }
}
