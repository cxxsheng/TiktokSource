package X;

import android.content.Context;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.business.AbsBannerGiftPlugin;
import com.bytedance.ies.sdk.widgets.DataCenter;
import dagger.internal.Preconditions;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0srf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1647480srf implements InterfaceC343630DSk<InterfaceC1647570sro> {
    public final C2400091Iqi LIZ;

    @Override // X.InterfaceC343270DRa
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public InterfaceC1647570sro get() {
        return LIZJ(this.LIZ);
    }

    public C1647480srf(C2400091Iqi c2400091Iqi) {
        this.LIZ = c2400091Iqi;
    }

    public static C1647480srf LIZ(C2400091Iqi c2400091Iqi) {
        return new C1647480srf(c2400091Iqi);
    }

    public static InterfaceC1647570sro LIZJ(C2400091Iqi c2400091Iqi) {
        c2400091Iqi.getClass();
        InterfaceC1647570sro interfaceC1647570sro = new InterfaceC1647570sro() { // from class: X.0sj8
            @Override // X.InterfaceC1647570sro
            public final InterfaceC1642450sjY LIZ(Context context, DataCenter dataCenter) {
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                Intrinsics.checkNotNullParameter(context, "context");
                return new AbsBannerGiftPlugin(context, dataCenter) { // from class: X.0sj5
                    @Override // com.bytedance.android.livesdk.gift.platform.business.AbsBannerGiftPlugin
                    public final boolean LJJ(IGift gift) {
                        C0AYD giftBanner;
                        Intrinsics.checkNotNullParameter(gift, "gift");
                        String bannerScheme = gift.getBannerScheme();
                        if ((bannerScheme != null && bannerScheme.length() != 0) || (giftBanner = gift.getGiftBanner()) == null || giftBanner.d == null || gift.getType() == 11 || gift.getType() == 12) {
                            return false;
                        }
                        return true;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, dataCenter);
                        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                        Intrinsics.checkNotNullParameter(context, "context");
                    }
                };
            }
        };
        Preconditions.checkNotNullFromProvides(interfaceC1647570sro);
        return interfaceC1647570sro;
    }
}
