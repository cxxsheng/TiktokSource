package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.BulletLoadCallback;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyBottomDialogFragment;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHighlightMaskBitmap;
import com.bytedance.locallife.aweme.groupon.struct.ArrowStyleConfigStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct;
import com.ss.android.ugc.aweme.basic.experiment.NearbyHalfDialogCompactSetting;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import kotlin.jvm.internal.ALambdaS1S0701000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0cRL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1016120cRL extends AbstractC1016020cRB {
    public final C994360bsF LJIIJJI;

    @Override // X.InterfaceC994250bs4
    public final NearbyBottomDialogFragment create(Context context) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        int iIntValue5;
        int iIntValue6;
        int iIntValue7;
        int iIntValue8;
        boolean z;
        Integer fixHeight;
        int iLIZIZ;
        Integer fixHeight2;
        Integer fixHeight3;
        ArrowStyleConfigStruct arrowStyleconfig;
        Integer arrowStyle;
        Integer numLJFF;
        NearbyHalfScreenStruct halfScreen;
        ArrowStyleConfigStruct arrowStyleconfig2;
        Integer layoutAdaptType;
        ArrowStyleConfigStruct arrowStyleconfig3;
        Integer arrowStyle2;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        Integer num5;
        Integer num6;
        Integer maxHeightPercent;
        Integer originHeightPercent;
        Intrinsics.checkNotNullParameter(context, "context");
        int iLIZ = C0WTV.LIZ(context);
        NearbyHalfScreenStruct halfScreen2 = this.LIZ.getHalfScreen();
        if (halfScreen2 != null && (originHeightPercent = halfScreen2.getOriginHeightPercent()) != null) {
            iIntValue = originHeightPercent.intValue();
        } else {
            iIntValue = 0;
        }
        NearbyHalfScreenStruct halfScreen3 = this.LIZ.getHalfScreen();
        if (halfScreen3 != null && (maxHeightPercent = halfScreen3.getMaxHeightPercent()) != null) {
            iIntValue2 = maxHeightPercent.intValue();
        } else {
            iIntValue2 = 0;
        }
        int iLJII = LJII(context, iLIZ, iIntValue, iIntValue2);
        NearbyHighlightMaskBitmap nearbyHighlightMaskBitmap = new NearbyHighlightMaskBitmap(context);
        C994360bsF c994360bsF = this.LJIIJJI;
        if (c994360bsF != null && (num6 = c994360bsF.LIZLLL) != null) {
            iIntValue3 = num6.intValue();
        } else {
            iIntValue3 = 0;
        }
        C994360bsF c994360bsF2 = this.LJIIJJI;
        if (c994360bsF2 != null && (num5 = c994360bsF2.LJ) != null) {
            iIntValue4 = num5.intValue();
        } else {
            iIntValue4 = 0;
        }
        C994360bsF c994360bsF3 = this.LJIIJJI;
        if (c994360bsF3 != null && (num4 = c994360bsF3.LJFF) != null) {
            iIntValue5 = num4.intValue();
        } else {
            iIntValue5 = 0;
        }
        C994360bsF c994360bsF4 = this.LJIIJJI;
        if (c994360bsF4 != null && (num3 = c994360bsF4.LJI) != null) {
            iIntValue6 = num3.intValue();
        } else {
            iIntValue6 = 0;
        }
        C994360bsF c994360bsF5 = this.LJIIJJI;
        if (c994360bsF5 != null && (num2 = c994360bsF5.LJII) != null) {
            iIntValue7 = num2.intValue();
        } else {
            iIntValue7 = 0;
        }
        C994360bsF c994360bsF6 = this.LJIIJJI;
        if (c994360bsF6 != null && (num = c994360bsF6.LJIIIIZZ) != null) {
            iIntValue8 = num.intValue();
        } else {
            iIntValue8 = 0;
        }
        Bitmap bitmapLIZJ = nearbyHighlightMaskBitmap.LIZJ(iIntValue3, iIntValue4, iIntValue5, iIntValue6, iIntValue7, iIntValue8);
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.IntRef intRef2 = new Ref.IntRef();
        NearbyHalfScreenStruct halfScreen4 = this.LIZ.getHalfScreen();
        if (halfScreen4 != null && (arrowStyleconfig3 = halfScreen4.getArrowStyleconfig()) != null && (arrowStyle2 = arrowStyleconfig3.getArrowStyle()) != null && arrowStyle2.intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        String id = null;
        if (z && (halfScreen = this.LIZ.getHalfScreen()) != null && (arrowStyleconfig2 = halfScreen.getArrowStyleconfig()) != null && (layoutAdaptType = arrowStyleconfig2.getLayoutAdaptType()) != null && layoutAdaptType.intValue() == 0) {
            float f = iLJII;
            intRef.element = (int) ((iIntValue / 100.0f) * f);
            intRef2.element = (int) (f * (iIntValue2 / 100.0f));
        } else {
            NearbyHalfDialogCompactSetting.LIZ.getClass();
            if (((Boolean) NearbyHalfDialogCompactSetting.LIZLLL.getValue()).booleanValue() && iLIZ > 0) {
                NearbyHalfScreenStruct halfScreen5 = this.LIZ.getHalfScreen();
                if (halfScreen5 != null) {
                    fixHeight3 = halfScreen5.getFixHeight();
                } else {
                    fixHeight3 = null;
                }
                iLIZIZ = C547560LSt.LIZIZ(0, fixHeight3);
            } else if (Build.VERSION.SDK_INT <= 29) {
                NearbyHalfScreenStruct halfScreen6 = this.LIZ.getHalfScreen();
                if (halfScreen6 != null) {
                    fixHeight2 = halfScreen6.getFixHeight();
                } else {
                    fixHeight2 = null;
                }
                iLIZIZ = iLIZ + C547560LSt.LIZIZ(0, fixHeight2);
            } else {
                NearbyHalfScreenStruct halfScreen7 = this.LIZ.getHalfScreen();
                if (halfScreen7 != null) {
                    fixHeight = halfScreen7.getFixHeight();
                } else {
                    fixHeight = null;
                }
                iLIZIZ = C547560LSt.LIZIZ(0, fixHeight);
            }
            intRef.element = iLIZIZ;
            intRef2.element = iLIZIZ;
        }
        NearbyHalfScreenStruct halfScreen8 = this.LIZ.getHalfScreen();
        if (halfScreen8 != null && (arrowStyleconfig = halfScreen8.getArrowStyleconfig()) != null && (arrowStyle = arrowStyleconfig.getArrowStyle()) != null && arrowStyle.intValue() == 0) {
            NearbyHalfScreenStruct halfScreen9 = this.LIZ.getHalfScreen();
            if (halfScreen9 != null) {
                id = halfScreen9.getId();
            }
            if (Intrinsics.areEqual(id, "groupon_tab") && (numLJFF = LJFF(iLJII)) != null) {
                int iIntValue9 = numLJFF.intValue();
                intRef.element = iIntValue9;
                intRef2.element = iIntValue9;
            }
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        NearbyHalfScreenStruct halfScreen10 = this.LIZ.getHalfScreen();
        if (halfScreen10 != null && halfScreen10.getFullScreenEnable() == 1) {
            intRef2.element = C840900Ws1.LIZIZ();
            booleanRef.element = true;
        }
        NearbyBottomDialogFragment.Companion companion = NearbyBottomDialogFragment.Companion;
        NearbyFeedStyle nearbyFeedStyle = this.LIZIZ;
        companion.getClass();
        NearbyBottomDialogFragment nearbyBottomDialogFragmentLIZ = NearbyBottomDialogFragment.Companion.LIZ(context, nearbyFeedStyle);
        nearbyBottomDialogFragmentLIZ.setNearbyHalfScreenConfig(C1016450cRs.LIZ(new ALambdaS1S0701000_23(intRef2, intRef, booleanRef, this, bitmapLIZJ, context, iLJII, nearbyBottomDialogFragmentLIZ, 0)));
        return nearbyBottomDialogFragmentLIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1016120cRL(NearbyBottomDialogStruct struct, NearbyFeedStyle feedStyle, C994360bsF c994360bsF, NearbyPageType pageType, BulletLoadCallback bulletLoadCallback) {
        super(struct, feedStyle, pageType, bulletLoadCallback);
        Intrinsics.checkNotNullParameter(struct, "struct");
        Intrinsics.checkNotNullParameter(feedStyle, "feedStyle");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LJIIJJI = c994360bsF;
    }
}
