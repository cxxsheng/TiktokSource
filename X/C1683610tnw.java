package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.ugc.aweme.FakeHorizontalStruct;

/* renamed from: X.0tnw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1683610tnw {
    public static FakeHorizontalStruct LIZJ(InterfaceC1683600tnv interfaceC1683600tnv) {
        Aweme aweme = interfaceC1683600tnv.getAweme();
        if (aweme != null) {
            return aweme.fakeHorizontalInfo;
        }
        return null;
    }

    public static String LIZLLL(InterfaceC1683600tnv interfaceC1683600tnv) {
        Aweme aweme = interfaceC1683600tnv.getAweme();
        if (aweme != null) {
            return aweme.getAid();
        }
        return null;
    }

    public static UrlModel LIZIZ(InterfaceC1683600tnv interfaceC1683600tnv) {
        Video video;
        Aweme aweme = interfaceC1683600tnv.getAweme();
        if (aweme != null && (video = aweme.getVideo()) != null) {
            return video.getCover();
        }
        return null;
    }

    public static C1683440tnf LJ(InterfaceC1683600tnv interfaceC1683600tnv) {
        Video video;
        Aweme aweme = interfaceC1683600tnv.getAweme();
        if (aweme != null && (video = aweme.getVideo()) != null) {
            return new C1683440tnf(video.getWidth(), video.getHeight());
        }
        return null;
    }

    public static Float LIZ(InterfaceC1683600tnv interfaceC1683600tnv) {
        Video video;
        Aweme aweme = interfaceC1683600tnv.getAweme();
        if (aweme == null || (video = aweme.getVideo()) == null || video.getWidth() == 0 || video.getHeight() == 0) {
            return null;
        }
        return Float.valueOf(video.getWidth() / video.getHeight());
    }
}
