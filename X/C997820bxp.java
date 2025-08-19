package X;

import android.net.Uri;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.view.C2TextStyleLoader;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.basic.experiment.NearbyLargeFontModeCompat;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyFeedDualVideoTypeIconSetting;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.VideoTypeIconConfig;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.base.NearbyTabPopupMenuManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.NearbyVideoAttribute;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bxp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C997820bxp extends AbstractC992160boh {
    public SmartImageView n;
    public DuxTextView o;

    @Override // X.AbstractC992160boh, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final UrlModel LJIJJ() {
        Aweme aweme;
        NearbyVideoAttribute nearbyVideoAttribute;
        List<NearbyVideoAttribute.NearbyTags> list;
        NearbyVideoAttribute.NearbyTags nearbyTags;
        NearbyVideoAttribute.GrouponTagStruct grouponTagStruct;
        NearbyC2CardData nearbyC2CardData = this.f;
        if (nearbyC2CardData != null && (aweme = nearbyC2CardData.getAweme()) != null && (nearbyVideoAttribute = aweme.nearbyVideoAttribute) != null && (list = nearbyVideoAttribute.nearbyTags) != null && (nearbyTags = (NearbyVideoAttribute.NearbyTags) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null && (grouponTagStruct = nearbyTags.e) != null) {
            return grouponTagStruct.a;
        }
        return null;
    }

    public final void LJJ() {
        boolean z;
        Aweme aweme;
        Aweme aweme2;
        SmartImageView smartImageView = this.n;
        if (smartImageView == null) {
            return;
        }
        NearbyC2CardData nearbyC2CardData = this.f;
        if (nearbyC2CardData != null && (aweme2 = nearbyC2CardData.getAweme()) != null && aweme2.isMultiImage()) {
            smartImageView.setVisibility(0);
            smartImageView.setImageResource(R.drawable.__res_0x7f084a22);
            return;
        }
        NearbyC2CardData nearbyC2CardData2 = this.f;
        if (nearbyC2CardData2 != null && (aweme = nearbyC2CardData2.getAweme()) != null && aweme.isNormalVideo()) {
            z = true;
        } else {
            z = false;
        }
        if (z && ((VideoTypeIconConfig) NearbyFeedDualVideoTypeIconSetting.LIZIZ.getValue()).getShow()) {
            C972830bJW<NearbyTabPopupMenuManager> c972830bJW = NearbyTabPopupMenuManager.LJIJI;
            NearbyTabPopupMenuManager nearbyTabPopupMenuManagerLIZ = C985030bdC.LIZ(this.c.getPageType());
            if (nearbyTabPopupMenuManagerLIZ != null && nearbyTabPopupMenuManagerLIZ.LJ()) {
                smartImageView.setVisibility(8);
            } else {
                smartImageView.setVisibility(0);
            }
            smartImageView.setImageResource(R.drawable.__res_0x7f084a29);
            return;
        }
        smartImageView.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C997820bxp(InterfaceC997190bwo videoContext) {
        super(videoContext);
        Intrinsics.checkNotNullParameter(videoContext, "videoContext");
    }

    @Override // X.AbstractC992160boh
    public final void LJIIJJI(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.n = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.r1c);
        this.o = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.r0i);
        if (NearbyLargeFontModeCompat.LIZ()) {
            SmartImageView smartImageView = this.n;
            if (smartImageView != null) {
                C1111104Gc.LIZ(18, 18, smartImageView);
            }
            DuxTextView duxTextView = this.o;
            if (duxTextView != null) {
                C1111104Gc.LIZJ(duxTextView, DuxUnitExtensionKt.LIZ(Float.valueOf(duxTextView.getTextSize())));
            }
        }
    }

    @Override // X.AbstractC992160boh
    public final void LJII(C988120biB model) {
        Aweme aweme;
        NearbyVideoAttribute nearbyVideoAttribute;
        List<NearbyVideoAttribute.NearbyTags> list;
        NearbyVideoAttribute.NearbyTags nearbyTags;
        NearbyVideoAttribute.GrouponTagStruct grouponTagStruct;
        String str;
        NearbyVideoAttribute.NearbyTags nearbyTags2;
        NearbyVideoAttribute.GrouponTextStruct grouponTextStruct;
        NearbyVideoAttribute.GrouponTagStruct grouponTagStruct2;
        Aweme aweme2;
        NearbyVideoAttribute nearbyVideoAttribute2;
        List<NearbyVideoAttribute.NearbyTags> list2;
        NearbyVideoAttribute.GrouponTextStruct grouponTextStruct2;
        UrlModel urlModelLJIJJ;
        Intrinsics.checkNotNullParameter(model, "model");
        if (LJIJJ() != null) {
            SmartImageView smartImageView = this.n;
            if (smartImageView != null && (urlModelLJIJJ = LJIJJ()) != null) {
                ViewExtensionsKt.LJIIIIZZ(smartImageView);
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModelLJIJJ));
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_XY);
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display(new C997980by5() { // from class: X.0by3
                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onFailed(Uri uri, View view, Throwable th) {
                        this.LIZIZ.LJJ();
                    }
                });
            }
        } else {
            LJJ();
        }
        DuxTextView duxTextView = this.o;
        if (duxTextView != null) {
            NearbyC2CardData nearbyC2CardData = this.f;
            if (nearbyC2CardData == null || (aweme = nearbyC2CardData.getAweme()) == null || (nearbyVideoAttribute = aweme.nearbyVideoAttribute) == null || (list = nearbyVideoAttribute.nearbyTags) == null || (nearbyTags = (NearbyVideoAttribute.NearbyTags) CollectionsKt___CollectionsKt.getOrNull(list, 1)) == null || (((grouponTagStruct = nearbyTags.e) == null || (grouponTextStruct2 = grouponTagStruct.b) == null || (str = grouponTextStruct2.a) == null) && (str = nearbyTags.a) == null)) {
                ViewExtensionsKt.makeGone(duxTextView);
                return;
            }
            duxTextView.setText(str);
            NearbyC2CardData nearbyC2CardData2 = this.f;
            if (nearbyC2CardData2 != null && (aweme2 = nearbyC2CardData2.getAweme()) != null && (nearbyVideoAttribute2 = aweme2.nearbyVideoAttribute) != null && (list2 = nearbyVideoAttribute2.nearbyTags) != null) {
                nearbyTags2 = (NearbyVideoAttribute.NearbyTags) CollectionsKt___CollectionsKt.getOrNull(list2, 1);
            } else {
                nearbyTags2 = null;
            }
            if (nearbyTags2 != null && (grouponTagStruct2 = nearbyTags2.e) != null) {
                grouponTextStruct = grouponTagStruct2.b;
            } else {
                grouponTextStruct = null;
            }
            C2TextStyleLoader.LIZ(duxTextView, grouponTextStruct, AbstractC992160boh.LJIIIIZZ(this, R.color.__res_0x7f0614ac, true, null, 12), false, false);
            LJIJI(duxTextView, nearbyTags2);
            ViewExtensionsKt.LJIIIIZZ(duxTextView);
        }
    }
}
