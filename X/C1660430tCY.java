package X;

import com.bytedance.ies.ugc.aweme.horizon.photo.repository.SlidesPhotosMultiBitrateRepository;
import com.bytedance.ies.ugc.aweme.slides.repository.SlidesClipsRepository;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tCY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1660430tCY {
    public static final /* synthetic */ int LIZ = 0;

    public static InterfaceC1660390tCU LIZ(final C1660370tCS params) {
        Intrinsics.checkNotNullParameter(params, "params");
        int i = C774020UHt.LIZ[params.LIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return new InterfaceC1660390tCU(params) { // from class: X.0tCZ
                    @Override // X.InterfaceC1660390tCU
                    public final void LIZ(InterfaceC1660450tCa interfaceC1660450tCa) {
                    }

                    @Override // X.InterfaceC1660390tCU
                    public final void bind(Aweme aweme) {
                    }

                    @Override // X.InterfaceC1660390tCU
                    public final void onClear() {
                    }

                    {
                        Intrinsics.checkNotNullParameter(params, "params");
                    }
                };
            }
            return new SlidesPhotosMultiBitrateRepository(params);
        }
        return new SlidesClipsRepository(params);
    }
}
