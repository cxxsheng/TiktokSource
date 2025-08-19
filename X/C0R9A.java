package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R9A, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R9A implements InterfaceC761720Tnb {
    public static boolean LJ = true;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final ShortVideoContext LIZLLL;

    @Override // X.InterfaceC761720Tnb
    public final String LIZJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC761720Tnb
    public final String LJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC761720Tnb
    public final String LJFF() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC761720Tnb
    public final String LIZ() {
        return this.LIZLLL.d;
    }

    @Override // X.InterfaceC761720Tnb
    public final String LIZLLL() {
        return this.LIZLLL.F;
    }

    @Override // X.InterfaceC761720Tnb
    public final String ne() {
        return this.LIZLLL.m5;
    }

    @Override // X.InterfaceC761720Tnb
    public final String LIZIZ() {
        return this.LIZLLL.getEditReportModel().getContentSource();
    }

    @Override // X.InterfaceC761720Tnb
    public final String LJI() {
        return this.LIZLLL.getEditReportModel().getEnterFrom();
    }

    @Override // X.InterfaceC761720Tnb
    public final String contentType() {
        return this.LIZLLL.getEditReportModel().getContentType();
    }

    @Override // X.InterfaceC761720Tnb
    public final String isColdBoot() {
        if (LJ) {
            LJ = false;
            return ProfileManager.VERSION;
        }
        return "0";
    }

    @Override // X.InterfaceC761720Tnb
    public final String isDraft() {
        ShortVideoContext shortVideoContext = this.LIZLLL;
        if (!shortVideoContext.u1 && !C701330RWe.LJJIIZ(shortVideoContext) && !C701330RWe.LJJII(this.LIZLLL) && !this.LIZLLL.H3) {
            return "0";
        }
        return ProfileManager.VERSION;
    }

    public C0R9A(String netCode, String netName, String jumpId, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(netCode, "netCode");
        Intrinsics.checkNotNullParameter(netName, "netName");
        Intrinsics.checkNotNullParameter(jumpId, "jumpId");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.LIZ = netCode;
        this.LIZIZ = netName;
        this.LIZJ = jumpId;
        this.LIZLLL = shortVideoContext;
    }
}
