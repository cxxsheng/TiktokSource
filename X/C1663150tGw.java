package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.photos.ab.AlignStrategy;
import com.bytedance.ies.ugc.aweme.photos.ab.SlidesFeedAlignAndDescConfigHelper;
import com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.feed.AlignToDescPresenter;
import com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal.AdaptBgColorPresenter;
import com.bytedance.ies.ugc.aweme.photos.horizon.holder.video.normal.ScaleTranslateVHPresenter;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeFeedServiceImpl;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tGw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1663150tGw extends C1663270tH8 {
    @Override // X.C1663270tH8, com.ss.android.ugc.aweme.horizon.ability.ExtendImageHolderAbility
    public final boolean LJIIJJI() {
        return true;
    }

    @Override // X.C1663270tH8
    public final boolean LJIILJJIL() {
        return true;
    }

    @Override // X.C1663270tH8, com.bytedance.android.horizon.holder.image.ImageHolderAbility
    public final int layoutId() {
        if (C012I.LIZ) {
            return R.layout.__res_0x7f0d3539;
        }
        return R.layout.__res_0x7f0d3538;
    }

    @Override // X.C1663270tH8, com.ss.android.ugc.aweme.horizon.ability.ExtendImageHolderAbility
    public final Integer LJII(CommonHorizonParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return Integer.valueOf(R.color.ConstBGInverse);
    }

    @Override // X.C1663270tH8
    public final InterfaceC1662780tGL LJIILIIL(C1662890tGW vhContext) {
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        return new AlignToDescPresenter(vhContext, this);
    }

    @Override // X.C1663270tH8, com.bytedance.android.horizon.holder.image.ImageHolderAbility
    public final C1663620tHh LIZJ(final C1662890tGW vhContext) {
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        C1663620tHh c1663620tHhLIZJ = super.LIZJ(vhContext);
        c1663620tHhLIZJ.LIZ(new ScaleTranslateVHPresenter(vhContext) { // from class: X.0tG8
            @Override // com.bytedance.ies.ugc.aweme.photos.horizon.holder.video.normal.ScaleTranslateVHPresenter
            public final float LJIIJ() {
                float statusBarHeight;
                float f;
                float f2;
                int iLJIIJJI;
                Float imageCenterY;
                float f3 = this.n.a;
                boolean zLJJIIJ = PhotosService.LIZIZ.LJJIIJ(this.k.getAweme(), this.k.getEventType());
                CommonHorizonStruct commonHorizonStruct = this.l;
                if (commonHorizonStruct != null && (imageCenterY = commonHorizonStruct.getImageCenterY()) != null) {
                    return imageCenterY.floatValue();
                }
                if (zLJJIIJ) {
                    SlidesFeedAlignAndDescConfigHelper.AlignAndDescConfig alignAndDescConfig = SlidesFeedAlignAndDescConfigHelper.LIZ;
                    this.k.getAweme();
                    CommonHorizonParams commonHorizonParams = this.k;
                    int i = commonHorizonParams.LJJIIJZLJL;
                    int i2 = commonHorizonParams.LJJIIJ;
                    int alignType = SlidesFeedAlignAndDescConfigHelper.LIZJ(f3).getAlignType();
                    float f4 = i;
                    float f5 = f4 / f3;
                    int iLJIIJJI2 = C14HE.LJIIJJI();
                    AlignStrategy alignStrategy = AlignStrategy.TAB_BOTTOM;
                    if (alignType == alignStrategy.getType()) {
                        f2 = SlidesFeedAlignAndDescConfigHelper.LIZJ + iLJIIJJI2;
                    } else {
                        AlignStrategy alignStrategy2 = AlignStrategy.STATUS_BAR_BOTTOM;
                        if (alignType == alignStrategy2.getType()) {
                            f2 = iLJIIJJI2;
                        } else if (alignType == AlignStrategy.CONTAINER_CENTER.getType()) {
                            int i3 = (int) (f4 / 0.75f);
                            int alignTypeForContainer = ((SlidesFeedAlignAndDescConfigHelper.AlignAndDescConfig) SlidesFeedAlignAndDescConfigHelper.LIZIZ.getValue()).getAlignTypeForContainer();
                            if (alignTypeForContainer == alignStrategy.getType()) {
                                iLJIIJJI = SlidesFeedAlignAndDescConfigHelper.LIZJ + C14HE.LJIIJJI();
                            } else if (alignTypeForContainer == alignStrategy2.getType()) {
                                iLJIIJJI = C14HE.LJIIJJI();
                            } else {
                                iLJIIJJI = 0;
                            }
                            f2 = iLJIIJJI;
                            f5 = i3;
                        } else {
                            if (i2 < 0) {
                                i2 = C14HE.LJIJI;
                            }
                            f = iLJIIJJI2;
                            f2 = i2 / 2.0f;
                            statusBarHeight = f2 + f;
                        }
                    }
                    f = f5 / 2.0f;
                    statusBarHeight = f2 + f;
                } else {
                    int i4 = this.k.LJJIIJ;
                    if (i4 <= 0) {
                        i4 = C14HE.LJIJI;
                    }
                    statusBarHeight = StatusBarUtil.getStatusBarHeight() + (i4 / 2.0f);
                }
                CommonHorizonStruct commonHorizonStruct2 = this.l;
                if (commonHorizonStruct2 != null) {
                    commonHorizonStruct2.setImageCenterY(Float.valueOf(statusBarHeight));
                }
                return statusBarHeight;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(vhContext, R.id.i20);
                Intrinsics.checkNotNullParameter(vhContext, "vhContext");
            }
        });
        c1663620tHhLIZJ.LIZ(new AdaptBgColorPresenter(vhContext, this));
        CommercializeFeedServiceImpl.LJJJJZI().LIZ(c1663620tHhLIZJ, vhContext);
        return c1663620tHhLIZJ;
    }

    @Override // X.C1663270tH8, com.ss.android.ugc.aweme.horizon.ability.ExtendImageHolderAbility
    public final boolean LJIIJ(Context context, CommonHorizonParams params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        if (super.LJIIJ(context, params)) {
            return true;
        }
        if ((params.getFragment() instanceof C148R) && (context instanceof Activity)) {
            int rotation = ((Activity) context).getWindowManager().getDefaultDisplay().getRotation();
            if (rotation == 3 || rotation == 1) {
                return true;
            }
            return false;
        }
        return false;
    }
}
