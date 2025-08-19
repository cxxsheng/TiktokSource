package X;

import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.tools.extension.SupportedBusiness;

/* renamed from: X.0RXs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C701730RXs {
    public static final C701720RXr LIZ = new InterfaceC702520RaJ() { // from class: X.0RXr
        @Override // X.InterfaceC702520RaJ
        public final String LIZ(SupportedBusiness supportedBusiness) {
            return null;
        }
    };

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0RXr] */
    static {
        new InterfaceC702510RaI() { // from class: X.0RXt
            @Override // X.InterfaceC702510RaI
            public final void LIZ(SupportedBusiness supportedBusiness, String str) {
            }
        };
    }

    public static InterfaceC702510RaI LIZ(ShortVideoContext shortVideoContext) {
        return new C702450RaC(shortVideoContext);
    }

    public static C0TL4 LIZIZ(VideoPublishEditModel videoPublishEditModel) {
        return new C0TL4(videoPublishEditModel);
    }

    public static InterfaceC702520RaJ LIZJ(final BaseShortVideoContext baseShortVideoContext) {
        if (baseShortVideoContext == null) {
            return LIZ;
        }
        return new InterfaceC702520RaJ() { // from class: X.0TL6
            @Override // X.InterfaceC702520RaJ
            public final String LIZ(SupportedBusiness supportedBusiness) {
                int i = C702480RaF.LIZ[supportedBusiness.ordinal()];
                if (i != 1) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                if (i != 6) {
                                    return null;
                                }
                                return baseShortVideoContext.globalData;
                            }
                            return baseShortVideoContext.techData;
                        }
                        return baseShortVideoContext.ugData;
                    }
                    return baseShortVideoContext.poiData;
                }
                return baseShortVideoContext.getMainBusinessData();
            }
        };
    }
}
