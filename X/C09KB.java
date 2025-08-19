package X;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.dux.banner.BannerData;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.BlurOptions;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lvideo.EntItemBaseInfo;
import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import com.ss.android.ugc.aweme.o.oplayer.config.RenderType;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.ugc.aweme.FakeHorizontalStruct;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.09KB, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09KB implements BannerData, C09J1, QModel, C0Y56 {
    public final EntItemStruct a;
    public final int b;
    public final String c;

    @Override // com.bytedance.dux.banner.BannerData
    public final String getHolderKey() {
        return "_trailer";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    @Override // X.C09J1
    public final int getBannerItemSize() {
        return this.b;
    }

    @Override // X.C09J1
    public final EntItemStruct getBlockItem() {
        return this.a;
    }

    @Override // X.C09J1
    public final String getLogPbString() {
        return this.c;
    }

    @Override // X.C0Y56
    public final InterfaceC1684060tof getPlayModel() {
        return new InterfaceC1684060tof() { // from class: X.09KA
            @Override // X.InterfaceC1684060tof
            public final C1683440tnf LIZ() {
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
            public final String id() {
                return null;
            }

            @Override // X.InterfaceC1684060tof
            public final RenderType LIZIZ() {
                return RenderType.FIT_CROP;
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
                return new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(topActivity, R.color.__res_0x7f060040));
            }

            @Override // X.InterfaceC1684060tof
            public final UrlModel LJII() {
                UrlModel cover;
                EntItemBaseInfo baseInfo = this.LIZ.a.getBaseInfo();
                if (baseInfo == null || (cover = baseInfo.getCover()) == null) {
                    return new UrlModel();
                }
                return cover;
            }

            @Override // X.InterfaceC1684060tof
            public final Pair<Float, Float> getContainerSize() {
                Video video;
                Aweme aweme = this.LIZ.a.getAweme();
                if (aweme != null && (video = aweme.getVideo()) != null && video.getHeight() != 0 && video.getWidth() != 0 && video.getHeight() > video.getWidth()) {
                    float screenWidth = (ScreenUtils.getScreenWidth() - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) / 1.78f;
                    return TuplesKt.to(Float.valueOf(screenWidth), Float.valueOf(screenWidth));
                }
                return null;
            }
        };
    }

    public C09KB(EntItemStruct blockItem, int i, String str) {
        Intrinsics.checkNotNullParameter(blockItem, "blockItem");
        this.a = blockItem;
        this.b = i;
        this.c = str;
    }
}
