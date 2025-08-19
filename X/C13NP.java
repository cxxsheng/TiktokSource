package X;

import com.ss.android.ugc.lib.video.bitrate.regulator.BitrateNotMatchException;
import java.util.Collections;
import java.util.List;

/* renamed from: X.13NP, reason: invalid class name */
/* loaded from: classes36.dex */
public class C13NP implements C13NO {
    public C13NO a;
    public BitrateNotMatchException b;
    public int c;
    public double d;
    public final StringBuilder e = new StringBuilder();
    public String f = "non";

    @Override // X.C13NO
    public final int getBitRate() {
        C13NO c13no = this.a;
        if (c13no != null) {
            return c13no.getBitRate();
        }
        return 0;
    }

    @Override // X.C13NO
    public final String getChecksum() {
        C13NO c13no = this.a;
        if (c13no != null) {
            return c13no.getChecksum();
        }
        return "";
    }

    @Override // X.C13NO
    public final long getFps() {
        C13NO c13no = this.a;
        if (c13no != null) {
            return c13no.getFps();
        }
        return -1L;
    }

    @Override // X.C13NO
    public final String getGearName() {
        C13NO c13no = this.a;
        if (c13no != null) {
            return c13no.getGearName();
        }
        return "";
    }

    @Override // X.C13NO
    public final int getHdrBit() {
        C13NO c13no = this.a;
        if (c13no != null) {
            return c13no.getHdrBit();
        }
        return 8;
    }

    @Override // X.C13NO
    public final int getHdrType() {
        C13NO c13no = this.a;
        if (c13no != null) {
            return c13no.getHdrType();
        }
        return 0;
    }

    @Override // X.C13NO
    public final int getQualityType() {
        C13NO c13no = this.a;
        if (c13no != null) {
            return c13no.getQualityType();
        }
        return 0;
    }

    @Override // X.C13NO
    public final long getSize() {
        C13NO c13no = this.a;
        if (c13no != null) {
            return c13no.getSize();
        }
        return 0L;
    }

    @Override // X.C13NO
    public final String getUrlKey() {
        C13NO c13no = this.a;
        if (c13no != null) {
            return c13no.getUrlKey();
        }
        return "";
    }

    @Override // X.C13NO
    public final int getVideoHeight() {
        C13NO c13no = this.a;
        if (c13no != null) {
            return c13no.getVideoHeight();
        }
        return -1;
    }

    @Override // X.C13NO
    public final int getVideoWidth() {
        C13NO c13no = this.a;
        if (c13no != null) {
            return c13no.getVideoWidth();
        }
        return -1;
    }

    @Override // X.C13NO
    public final int isBytevc1() {
        C13NO c13no = this.a;
        if (c13no != null) {
            return c13no.isBytevc1();
        }
        return 0;
    }

    @Override // X.C13NO
    public final List<String> urlList() {
        C13NO c13no = this.a;
        if (c13no != null) {
            return c13no.urlList();
        }
        return Collections.emptyList();
    }
}
