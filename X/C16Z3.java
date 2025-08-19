package X;

import Y.ACListenerS24S0400000_42;
import Y.AObjectS179S0100000_42;
import Y.AObjectS93S0200000_42;
import Y.AObserverS271S0100000_42;
import android.os.Bundle;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorListService;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.publish.AVPublishContentType;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionUIContainer;
import com.ss.android.ugc.aweme.services.publish.AbsAVPublishAnchorMobCommonExtension;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.services.publish.PostPublishModel;
import com.ss.android.ugc.aweme.services.publish.PublishOutput;
import com.ss.ttm.player.MediaPlayer;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Z3, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16Z3 extends AbsAVPublishAnchorMobCommonExtension<PostPublishModel> {
    public C16Z7 a;
    public AnchorPublishStruct b;
    public AVPublishContentType c;

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final String getName() {
        return "PostPublishExtension";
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
        return new PostPublishModel();
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAnchorExtension
    public final void refreshAnchorShow() {
        int i;
        boolean z;
        boolean zShouldShowAnchorExtension = shouldShowAnchorExtension();
        getExtensionMisc().getExtensionDataRepo().getPostExtension().setValue(Boolean.valueOf(zShouldShowAnchorExtension));
        C16Z7 c16z7 = this.a;
        Integer numValueOf = null;
        if (c16z7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            c16z7 = null;
        }
        if (zShouldShowAnchorExtension) {
            i = 0;
            if (getExtensionMisc().getExtensionDataRepo().getUpdateAnchor().getValue() != null) {
                z = true;
            } else {
                z = false;
            }
            AnchorPublishStruct anchorPublishStruct = this.b;
            if (anchorPublishStruct != null) {
                numValueOf = Integer.valueOf(anchorPublishStruct.getType());
            }
            AbsAVPublishAnchorMobCommonExtension.mobShow$default(this, z, numValueOf, false, null, 12, null);
        } else {
            i = 8;
        }
        c16z7.setVisibility(i);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAnchorExtension
    public final boolean shouldShowAnchorExtension() {
        List<AnchorPublishStruct> listLJ;
        if (!IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().isPublishAnchorsPolymerizeV1Open(this.c) && !C20837016Yz.LJ(getExtensionMisc()) && !C20837016Yz.LIZLLL(getExtensionMisc()) && !C20837016Yz.LIZJ(getExtensionMisc()) && (listLJ = AnchorListService.LJIIIIZZ().LJ(getExtensionMisc())) != null && listLJ.size() == 1) {
            if ((listLJ instanceof Collection) && listLJ.isEmpty()) {
                return false;
            }
            Iterator<T> it = listLJ.iterator();
            while (it.hasNext()) {
                if (((AnchorPublishStruct) it.next()).getType() == AnchorBusinessType.ARTICLE.getTYPE()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final void LIZ(boolean z) {
        C16Z7 c16z7 = null;
        if (z) {
            C16Z7 c16z72 = this.a;
            if (c16z72 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
                c16z72 = null;
            }
            c16z72.setAlpha(1.0f);
            C16Z7 c16z73 = this.a;
            if (c16z73 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
                c16z73 = null;
            }
            c16z73.setEnable(true);
            C16Z7 c16z74 = this.a;
            if (c16z74 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
            } else {
                c16z7 = c16z74;
            }
            c16z7.getLeftDrawableView().setEnabled(true);
            return;
        }
        C16Z7 c16z75 = this.a;
        if (c16z75 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            c16z75 = null;
        }
        c16z75.setAlpha(0.5f);
        C16Z7 c16z76 = this.a;
        if (c16z76 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            c16z76 = null;
        }
        c16z76.setEnable(false);
        C16Z7 c16z77 = this.a;
        if (c16z77 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
        } else {
            c16z7 = c16z77;
        }
        c16z7.getLeftDrawableView().setEnabled(false);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.AbsAVPublishAnchorMobCommonExtension, com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onCreate(AVPublishExtensionComponent component, AVPublishExtensionUIContainer uiContainer, Bundle bundle, AVPublishContentType contentType, PublishOutput publishOutput, ExtensionMisc extensionMisc, IAVPublishExtension.Callback callback) {
        AnchorPublishStruct anchorPublishStruct;
        Object next;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(uiContainer, "uiContainer");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
        ExtensionMisc extensionMisc2 = extensionMisc;
        Intrinsics.checkNotNullParameter(extensionMisc2, "extensionMisc");
        Intrinsics.checkNotNullParameter(callback, "callback");
        super.onCreate(component, uiContainer, bundle, contentType, publishOutput, extensionMisc2, callback);
        setExtensionMisc(extensionMisc2);
        this.c = contentType;
        List<AnchorPublishStruct> anchorList = C20846016b1.LIZIZ.getAnchorList();
        C16Z7 c16z7 = null;
        if (anchorList != null) {
            Iterator<T> it = anchorList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((AnchorPublishStruct) next).getType() == AnchorBusinessType.ARTICLE.getTYPE()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            anchorPublishStruct = (AnchorPublishStruct) next;
        } else {
            anchorPublishStruct = null;
        }
        this.b = anchorPublishStruct;
        LinearLayout extensionWidgetContainer = uiContainer.getExtensionWidgetContainer();
        Intrinsics.checkNotNull(extensionWidgetContainer);
        C16Z7 c16z72 = new C16Z7(extensionWidgetContainer.getContext());
        extensionWidgetContainer.addView(c16z72, new LinearLayout.LayoutParams(-1, (int) UIUtils.dip2Px(extensionWidgetContainer.getContext(), 52.0f)));
        c16z72.setGravity(16);
        c16z72.setOrientation(0);
        c16z72.setVisibility(8);
        c16z72.LJII(this.b);
        this.a = c16z72;
        extensionMisc2.getExtensionDataRepo().getUpdateAnchor().LIZ(component, new AObjectS93S0200000_42(this, extensionMisc2, 17));
        extensionMisc2.getExtensionDataRepo().getAnchorState().observe(component, new AObjectS179S0100000_42(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        refreshAnchorShow();
        AnchorPublishStruct anchorPublishStruct2 = this.b;
        if (anchorPublishStruct2 != null) {
            C16Z7 c16z73 = this.a;
            if (c16z73 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
            } else {
                c16z7 = c16z73;
            }
            extensionMisc2 = extensionMisc2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c16z7, new ACListenerS24S0400000_42(anchorPublishStruct2, this, extensionMisc2, component, 5));
        }
        extensionMisc2.getExtensionDataRepo().getAnchorListChange().observe(component, new AObserverS271S0100000_42(this, 53));
    }
}
