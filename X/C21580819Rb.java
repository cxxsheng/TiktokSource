package X;

import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Rb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21580819Rb implements InterfaceC21580919Rc {
    public static final C21580819Rb LIZIZ = new C21580819Rb();
    public final /* synthetic */ InterfaceC21580919Rc LIZ = PhotosService.LIZIZ.LJJLJ();

    @Override // X.InterfaceC21580919Rc
    public final int LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.LIZ.LIZ(aweme);
    }

    @Override // X.InterfaceC21580919Rc
    public final String LIZIZ(Aweme aweme) {
        return this.LIZ.LIZIZ(aweme);
    }

    @Override // X.InterfaceC21580919Rc
    public final int LIZJ(Aweme aweme, String str) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.LIZ.LIZJ(aweme, str);
    }

    @Override // X.InterfaceC21580919Rc
    public final boolean LIZLLL(Aweme aweme, FeedParam feedParam) {
        return this.LIZ.LIZLLL(aweme, feedParam);
    }

    @Override // X.InterfaceC21580919Rc
    public final String LJ(Aweme aweme) {
        return this.LIZ.LJ(aweme);
    }

    @Override // X.InterfaceC21580919Rc
    public final boolean LJFF(Aweme aweme, String str) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.LIZ.LJFF(aweme, str);
    }

    @Override // X.InterfaceC21580919Rc
    public final String LJI(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.LIZ.LJI(aweme);
    }
}
