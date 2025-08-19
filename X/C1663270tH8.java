package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotoBgColorPerfOpt;
import com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal.EventHandlePresenter;
import com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal.ImageLoadVHPresenter;
import com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal.PadResizePresenter;
import com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal.StickerTagPresenter;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.facebook.imagepipeline.image.ColorCalculator;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.ability.ExtendImageHolderAbility;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.ugc.aweme.ImageUrlStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tH8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1663270tH8 implements ExtendImageHolderAbility {
    @Override // com.ss.android.ugc.aweme.horizon.ability.ExtendImageHolderAbility
    public final void LJ() {
    }

    @Override // com.ss.android.ugc.aweme.horizon.ability.ExtendImageHolderAbility
    public final void LJFF() {
    }

    @Override // com.ss.android.ugc.aweme.horizon.ability.ExtendImageHolderAbility
    public boolean LJI() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.horizon.ability.ExtendImageHolderAbility
    public boolean LJIIJJI() {
        return false;
    }

    public boolean LJIILJJIL() {
        return false;
    }

    @Override // com.bytedance.android.horizon.holder.image.ImageHolderAbility
    public int layoutId() {
        return R.layout.__res_0x7f0d3537;
    }

    @Override // com.bytedance.android.horizon.holder.image.ImageHolderAbility
    public AbstractC1662360tFf LIZIZ(C1662890tGW vhContext) {
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.horizon.ability.ExtendImageHolderAbility
    public final void LIZLLL(CommonHorizonParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.horizon.ability.ExtendImageHolderAbility
    public Integer LJII(CommonHorizonParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.horizon.ability.ExtendImageHolderAbility
    public final void LJIIIZ(CommonHorizonParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public InterfaceC1662780tGL LJIILIIL(C1662890tGW vhContext) {
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        return new PadResizePresenter(vhContext, this);
    }

    @Override // com.bytedance.android.horizon.holder.image.ImageHolderAbility
    public C1663620tHh LIZJ(C1662890tGW vhContext) {
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        C1663620tHh c1663620tHh = new C1663620tHh(vhContext);
        c1663620tHh.LIZ(new C1662990tGg(vhContext));
        c1663620tHh.LIZ(LJIILIIL(vhContext));
        c1663620tHh.LIZ(new StickerTagPresenter(vhContext));
        c1663620tHh.LIZ(new ImageLoadVHPresenter(vhContext, this));
        c1663620tHh.LIZ(new EventHandlePresenter(vhContext, this));
        return c1663620tHh;
    }

    public boolean LJIIL(int i, CommonHorizonParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return false;
    }

    @Override // com.bytedance.android.horizon.holder.image.ImageHolderAbility
    public final boolean LIZ(HorizonStruct data, HorizonParams params) {
        CommonHorizonStruct commonHorizonStruct;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(params, "params");
        ImageUrlStruct urlStruct = null;
        if ((data instanceof CommonHorizonStruct) && (commonHorizonStruct = (CommonHorizonStruct) data) != null) {
            urlStruct = commonHorizonStruct.getUrlStruct();
        }
        if (C1660490tCe.LJIIIIZZ(urlStruct) && data.getPhotoModel() != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.horizon.ability.ExtendImageHolderAbility
    public boolean LJIIJ(Context context, CommonHorizonParams params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        if (PadCommonServiceImpl.LIZJ().isPad() || IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.horizon.holder.image.ImageHolderAbility
    public void LJIIIIZZ(LightenImageRequestBuilder builder, int i, HorizonStruct horizonStruct, HorizonParams params) {
        CommonHorizonParams commonHorizonParams;
        CommonHorizonStruct commonHorizonStruct;
        String str;
        Aweme aweme;
        ImageUrlStruct urlStruct;
        Uri lowImageUri;
        CommonHorizonStruct commonHorizonStruct2;
        ImageUrlStruct urlStruct2;
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(params, "params");
        Aweme aweme2 = null;
        if (params instanceof CommonHorizonParams) {
            commonHorizonParams = (CommonHorizonParams) params;
        } else {
            commonHorizonParams = null;
        }
        boolean z = horizonStruct instanceof CommonHorizonStruct;
        if (z) {
            commonHorizonStruct = (CommonHorizonStruct) horizonStruct;
        } else {
            commonHorizonStruct = null;
        }
        ScaleType scaleTypeLIZ = ScaleType.CENTER_CROP;
        if (z && (commonHorizonStruct2 = (CommonHorizonStruct) horizonStruct) != null && (urlStruct2 = commonHorizonStruct2.getUrlStruct()) != null) {
            scaleTypeLIZ = C1663300tHB.LIZ(urlStruct2.width, urlStruct2.height, params.LIZIZ().LJIILJJIL);
        }
        builder.actualImageScaleType(scaleTypeLIZ);
        if (LJIILJJIL()) {
            if (commonHorizonStruct != null) {
                lowImageUri = commonHorizonStruct.getLowImageUri();
            } else {
                lowImageUri = null;
            }
            builder.LIZIZ = lowImageUri;
        }
        C1664320tIp c1664320tIp = C1664320tIp.LIZIZ;
        if (c1664320tIp.LJIIIIZZ(commonHorizonParams)) {
            if (commonHorizonStruct != null && (urlStruct = commonHorizonStruct.getUrlStruct()) != null) {
                str = urlStruct.uri;
            } else {
                str = null;
            }
            if (commonHorizonParams != null) {
                aweme = commonHorizonParams.getAweme();
            } else {
                aweme = null;
            }
            if (c1664320tIp.LIZIZ(aweme, str) == null) {
                builder.LJJJLZIJ = new C1663380tHJ(C1663390tHK.LIZ.LIZIZ(), ((C1663310tHC) PhotoBgColorPerfOpt.LIZIZ.getValue()).LIZ(), ColorCalculator.PhotoBgColorStyle.DEFAULT);
            }
        }
        if (commonHorizonParams != null) {
            aweme2 = commonHorizonParams.getAweme();
        }
        C1664950tJq.LIZ(i, builder, aweme2);
    }
}
