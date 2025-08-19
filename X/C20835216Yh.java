package X;

import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorListService;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager;
import com.ss.android.ugc.aweme.commercialize.anchor.PublishExtensionServiceImpl;
import com.ss.android.ugc.aweme.commercialize.anchor.ui.IPublishExtensionService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.publish.AVPublishContentType;
import com.ss.android.ugc.aweme.services.publish.AbsAVPublishAnchorMobCommonExtension;
import com.ss.android.ugc.aweme.services.publish.PublishOutput;
import com.ss.android.ugc.aweme.shortvideo.ui.PublishGeneralAnchorSettingItem;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Yh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20835216Yh extends AbsAVPublishAnchorMobCommonExtension<C1026290chk> {
    public static final /* synthetic */ int f = 0;
    public InterfaceC20835416Yj a;
    public View b;
    public AnchorPublishStruct c;
    public CommerceModel d;
    public AVPublishContentType e;

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final String getName() {
        return "ARAnchorPublishExtension";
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
        return new Object() { // from class: X.0chk
        };
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAnchorExtension
    public final void refreshAnchorShow() {
        int i;
        boolean z;
        Integer numValueOf;
        boolean zShouldShowAnchorExtension = shouldShowAnchorExtension();
        getExtensionMisc().getExtensionDataRepo().getArExtension().setValue(Boolean.valueOf(zShouldShowAnchorExtension));
        View view = this.b;
        if (view != null) {
            if (zShouldShowAnchorExtension) {
                i = 0;
                if (getExtensionMisc().getExtensionDataRepo().getUpdateAnchor().getValue() != null) {
                    z = true;
                } else {
                    z = false;
                }
                AnchorPublishStruct anchorPublishStruct = this.c;
                if (anchorPublishStruct != null) {
                    numValueOf = Integer.valueOf(anchorPublishStruct.getType());
                } else {
                    numValueOf = null;
                }
                AbsAVPublishAnchorMobCommonExtension.mobShow$default(this, z, numValueOf, false, null, 12, null);
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAnchorExtension
    public final boolean shouldShowAnchorExtension() {
        IAnchorListManager iAnchorListManagerLJIIIIZZ;
        List<AnchorPublishStruct> listLJ;
        CommerceModel commerceModel = this.d;
        if (commerceModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commerceModel");
            commerceModel = null;
        }
        Anchor anchor = commerceModel.getAnchor();
        if (anchor != null && anchor.getType() == AnchorBusinessType.AR_ANCHOR.getTYPE()) {
            return true;
        }
        if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().isPublishAnchorsPolymerizeV1Open(this.e)) {
            return false;
        }
        IPublishExtensionService iPublishExtensionServiceLJFF = PublishExtensionServiceImpl.LJFF();
        if ((iPublishExtensionServiceLJFF == null || !iPublishExtensionServiceLJFF.LIZJ(getExtensionMisc())) && (iAnchorListManagerLJIIIIZZ = AnchorListService.LJIIIIZZ()) != null && (listLJ = iAnchorListManagerLJIIIIZZ.LJ(getExtensionMisc())) != null && listLJ.size() == 1) {
            if ((listLJ instanceof Collection) && listLJ.isEmpty()) {
                return false;
            }
            Iterator<T> it = listLJ.iterator();
            while (it.hasNext()) {
                if (((AnchorPublishStruct) it.next()).getType() == AnchorBusinessType.AR_ANCHOR.getTYPE()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final void LIZ(boolean z) {
        PublishGeneralAnchorSettingItem publishGeneralAnchorSettingItem;
        RemoteImageView leftDrawableView;
        PublishGeneralAnchorSettingItem publishGeneralAnchorSettingItem2;
        RemoteImageView leftDrawableView2;
        if (z) {
            View view = this.b;
            if (view != null) {
                view.setAlpha(1.0f);
            }
            View view2 = this.b;
            if (view2 != null) {
                view2.setEnabled(true);
            }
            View view3 = this.b;
            if ((view3 instanceof PublishGeneralAnchorSettingItem) && (publishGeneralAnchorSettingItem2 = (PublishGeneralAnchorSettingItem) view3) != null && (leftDrawableView2 = publishGeneralAnchorSettingItem2.getLeftDrawableView()) != null) {
                leftDrawableView2.setEnabled(true);
                return;
            }
            return;
        }
        View view4 = this.b;
        if (view4 != null) {
            view4.setAlpha(0.5f);
        }
        View view5 = this.b;
        if (view5 != null) {
            view5.setEnabled(false);
        }
        View view6 = this.b;
        if (!(view6 instanceof PublishGeneralAnchorSettingItem) || (publishGeneralAnchorSettingItem = (PublishGeneralAnchorSettingItem) view6) == null || (leftDrawableView = publishGeneralAnchorSettingItem.getLeftDrawableView()) == null) {
            return;
        }
        leftDrawableView.setEnabled(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0168  */
    @Override // com.ss.android.ugc.aweme.services.publish.AbsAVPublishAnchorMobCommonExtension, com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent r42, com.ss.android.ugc.aweme.services.publish.AVPublishExtensionUIContainer r43, android.os.Bundle r44, com.ss.android.ugc.aweme.services.publish.AVPublishContentType r45, com.ss.android.ugc.aweme.services.publish.PublishOutput r46, com.ss.android.ugc.aweme.services.publish.ExtensionMisc r47, com.ss.android.ugc.aweme.services.publish.IAVPublishExtension.Callback r48) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20835216Yh.onCreate(com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent, com.ss.android.ugc.aweme.services.publish.AVPublishExtensionUIContainer, android.os.Bundle, com.ss.android.ugc.aweme.services.publish.AVPublishContentType, com.ss.android.ugc.aweme.services.publish.PublishOutput, com.ss.android.ugc.aweme.services.publish.ExtensionMisc, com.ss.android.ugc.aweme.services.publish.IAVPublishExtension$Callback):void");
    }
}
