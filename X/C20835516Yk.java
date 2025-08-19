package X;

import Y.AObjectS179S0100000_42;
import Y.AObserverS271S0100000_42;
import android.content.Context;
import android.os.Bundle;
import android.widget.LinearLayout;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorListService;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IABTestService;
import com.ss.android.ugc.aweme.services.publish.AVPublishContentType;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionUIContainer;
import com.ss.android.ugc.aweme.services.publish.AbsAVPublishAnchorMobCommonExtension;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.services.publish.PublishOutput;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Yk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20835516Yk extends AbsAVPublishAnchorMobCommonExtension<C1026320chn> {
    public C20835616Yl a;
    public AVPublishContentType b;
    public CommerceModel c;

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final String getName() {
        return "OrderShowPublishExtension";
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onBackPressed(PublishOutput publishOutput) {
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onDestroy() {
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onSaveDraft(PublishOutput publishOutput) {
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final Object provideExtensionData() {
        return new Object() { // from class: X.0chn
        };
    }

    public final CommerceModel LIZ() {
        CommerceModel commerceModel;
        C16YZ publishExtensionDataContainer = getExtensionMisc().getPublishExtensionDataContainer();
        if (publishExtensionDataContainer == null || (commerceModel = publishExtensionDataContainer.getCommerceModel()) == null) {
            return new CommerceModel(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, new ArrayList(), false, false, null, null, null, null);
        }
        return commerceModel;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAnchorExtension
    public final void refreshAnchorShow() {
        int i;
        boolean z;
        boolean zShouldShowAnchorExtension = shouldShowAnchorExtension();
        getExtensionMisc().getExtensionDataRepo().getMicroAppExtension().setValue(Boolean.valueOf(zShouldShowAnchorExtension));
        C20835616Yl c20835616Yl = this.a;
        if (c20835616Yl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            c20835616Yl = null;
        }
        if (zShouldShowAnchorExtension) {
            i = 0;
            if (getExtensionMisc().getExtensionDataRepo().getUpdateAnchor().getValue() != null) {
                z = true;
            } else {
                z = false;
            }
            AbsAVPublishAnchorMobCommonExtension.mobShow$default(this, z, Integer.valueOf(AnchorBusinessType.ORDER_SHOW_ANCHOR.getTYPE()), false, null, 12, null);
        } else {
            i = 8;
        }
        c20835616Yl.setVisibility(i);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAnchorExtension
    public final boolean shouldShowAnchorExtension() {
        CommerceModel commerceModel;
        IAnchorListManager iAnchorListManagerLJIIIIZZ;
        List<AnchorPublishStruct> listLJ;
        AVPublishContentType aVPublishContentType = null;
        IABTestService iABTestServiceAbTestService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService();
        AVPublishContentType aVPublishContentType2 = this.b;
        if (aVPublishContentType2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentType");
        } else {
            aVPublishContentType = aVPublishContentType2;
        }
        if (iABTestServiceAbTestService.isPublishAnchorsPolymerizeV1Open(aVPublishContentType)) {
            return false;
        }
        C16YZ publishExtensionDataContainer = getExtensionMisc().getPublishExtensionDataContainer();
        if (publishExtensionDataContainer == null || (commerceModel = publishExtensionDataContainer.getCommerceModel()) == null) {
            commerceModel = new CommerceModel(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, new ArrayList(), false, false, null, null, null, null);
        }
        Anchor anchor = commerceModel.getAnchor();
        if ((anchor == null || anchor.getSource() != 10) && (iAnchorListManagerLJIIIIZZ = AnchorListService.LJIIIIZZ()) != null && (listLJ = iAnchorListManagerLJIIIIZZ.LJ(getExtensionMisc())) != null && listLJ.size() == 1) {
            if ((listLJ instanceof Collection) && listLJ.isEmpty()) {
                return false;
            }
            Iterator<T> it = listLJ.iterator();
            while (it.hasNext()) {
                if (((AnchorPublishStruct) it.next()).getType() == AnchorBusinessType.ORDER_SHOW_ANCHOR.getTYPE()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.AbsAVPublishAnchorMobCommonExtension, com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onCreate(AVPublishExtensionComponent component, AVPublishExtensionUIContainer uiContainer, Bundle bundle, AVPublishContentType contentType, PublishOutput publishOutput, ExtensionMisc extensionMisc, IAVPublishExtension.Callback callback) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(uiContainer, "uiContainer");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        Intrinsics.checkNotNullParameter(callback, "callback");
        super.onCreate(component, uiContainer, bundle, contentType, publishOutput, extensionMisc, callback);
        setExtensionMisc(extensionMisc);
        this.b = contentType;
        LinearLayout extensionWidgetContainer = uiContainer.getExtensionWidgetContainer();
        Intrinsics.checkNotNull(extensionWidgetContainer);
        Context context = extensionWidgetContainer.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C20835616Yl c20835616Yl = new C20835616Yl(context);
        extensionWidgetContainer.addView(c20835616Yl, new LinearLayout.LayoutParams(-1, (int) UIUtils.dip2Px(extensionWidgetContainer.getContext(), 52.0f)));
        c20835616Yl.setGravity(16);
        c20835616Yl.setOrientation(0);
        this.a = c20835616Yl;
        refreshAnchorShow();
        extensionMisc.getExtensionDataRepo().getUpdateAnchor().LIZ(component, new AObjectS179S0100000_42(this, 74));
        extensionMisc.getExtensionDataRepo().getAnchorListChange().observe(component, new AObserverS271S0100000_42(this, 43));
    }
}
