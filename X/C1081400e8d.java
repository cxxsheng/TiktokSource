package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e8d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1081400e8d {
    public static final Aweme LIZIZ(AbstractC1069140dor abstractC1069140dor) {
        Intrinsics.checkNotNullParameter(abstractC1069140dor, "<this>");
        return LIZ((ShareChannelModel) abstractC1069140dor);
    }

    public static final InterfaceC2238708j8<C21629419e5> LIZJ(ShareChannelModel shareChannelModel) {
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8;
        Intrinsics.checkNotNullParameter(shareChannelModel, "<this>");
        AbstractC1082920eB5 abstractC1082920eB5 = shareChannelModel.p;
        Intrinsics.checkNotNull(abstractC1082920eB5, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.AwemeCommonModel");
        Object obj = abstractC1082920eB5.LJ.get("listener");
        if (!(obj instanceof InterfaceC2238708j8) || (interfaceC2238708j8 = (InterfaceC2238708j8) obj) == null) {
            return new InterfaceC2238708j8() { // from class: X.085I
                @Override // X.InterfaceC2238708j8
                public final void onInternalEvent(C21629419e5 c21629419e5) {
                }
            };
        }
        return interfaceC2238708j8;
    }

    public static final SharePackage LIZLLL(AbstractC1069140dor abstractC1069140dor) {
        ShareChannelModel shareChannelModel;
        SharePackage sharePackageLJJ;
        Intrinsics.checkNotNullParameter(abstractC1069140dor, "<this>");
        if (!(abstractC1069140dor instanceof ShareChannelModel) || (shareChannelModel = (ShareChannelModel) abstractC1069140dor) == null || (sharePackageLJJ = shareChannelModel.LJJ()) == null) {
            return new SharePackage(new SharePackage.Builder());
        }
        return sharePackageLJJ;
    }

    public static final Aweme LIZ(ShareChannelModel shareChannelModel) {
        Intrinsics.checkNotNullParameter(shareChannelModel, "<this>");
        AbstractC1082920eB5 abstractC1082920eB5 = shareChannelModel.p;
        if (abstractC1082920eB5 instanceof C1082910eB4) {
            Intrinsics.checkNotNull(abstractC1082920eB5, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.LunaCommonModel");
            return ((C1082910eB4) abstractC1082920eB5).LJIIIIZZ();
        }
        if (abstractC1082920eB5 instanceof C1082940eB7) {
            Intrinsics.checkNotNull(abstractC1082920eB5, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.AwemeCommonModel");
            return ((C1082940eB7) abstractC1082920eB5).LJIIIIZZ();
        }
        return new Aweme();
    }
}
