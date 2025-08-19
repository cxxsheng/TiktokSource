package X;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.GlobalProxyLancet;
import com.bytedance.dux.banner.BannerData;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.BlurOptions;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lvideo.theater.model.BlockItem;
import com.ss.android.ugc.aweme.o.oplayer.config.RenderType;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.FakeHorizontalStruct;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09K6, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09K6 implements BannerData, InterfaceC2394209Jp, QModel, C0Y56 {
    public final BlockItem a;
    public final int b;
    public final String c;

    @Override // com.bytedance.dux.banner.BannerData
    public final String getHolderKey() {
        return "_video";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    @Override // X.InterfaceC2394209Jp
    public final int getBannerItemSize() {
        return this.b;
    }

    @Override // X.InterfaceC2394209Jp
    public final BlockItem getBlockItem() {
        return this.a;
    }

    @Override // X.InterfaceC2394209Jp
    public final String getLogPbString() {
        return this.c;
    }

    @Override // X.C0Y56
    public final InterfaceC1684060tof getPlayModel() {
        return new InterfaceC1684060tof() { // from class: X.09K7
            @Override // X.InterfaceC1684060tof
            public final C1683440tnf LIZ() {
                return null;
            }

            @Override // X.InterfaceC1684060tof
            public final RenderType LIZIZ() {
                return null;
            }

            @Override // X.InterfaceC1684060tof
            public final FakeHorizontalStruct LJFF() {
                return null;
            }

            @Override // X.InterfaceC1684060tof
            public final BlurOptions LJI() {
                return null;
            }

            @Override // X.InterfaceC1684060tof
            public final Pair<Float, Float> getContainerSize() {
                return null;
            }

            @Override // X.InterfaceC1684060tof
            public final String id() {
                return null;
            }

            @Override // X.InterfaceC1684060tof
            public final Float LIZJ() {
                return Float.valueOf(1.7777778f);
            }

            @Override // X.InterfaceC1684060tof
            public final Drawable LJ() {
                return new C1109104Fi();
            }

            @Override // X.InterfaceC1684060tof
            public final Drawable LIZLLL() {
                Context topActivity = ActivityStack.getTopActivity();
                if (topActivity == null) {
                    topActivity = AppContextManager.INSTANCE.getApplicationContext();
                }
                return new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(topActivity, R.color.__res_0x7f060091));
            }

            @Override // X.InterfaceC1684060tof
            public final UrlModel LJII() {
                UrlModel urlModel;
                UrlModel icon = this.LIZ.a.getIcon();
                if (icon == null) {
                    AlbumInfoStruct albumInfo = this.LIZ.a.getAlbumInfo();
                    if (albumInfo == null || (urlModel = albumInfo.cover) == null) {
                        return new UrlModel();
                    }
                    return urlModel;
                }
                return icon;
            }
        };
    }

    public C09K6(BlockItem blockItem, int i, String str) {
        Intrinsics.checkNotNullParameter(blockItem, "blockItem");
        this.a = blockItem;
        this.b = i;
        this.c = str;
    }
}
