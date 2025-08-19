package X;

import com.bytedance.bdp.app.onecard.init.lynx.OneCardLynxInitConfigService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.shadow.text.TextShadowNode;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.text.UIText;
import com.lynx.tasm.behavior.ui.view.UIView;
import com.lynx.tasm.ui.image.FrescoInlineImageShadowNode;
import com.lynx.tasm.ui.image.UIFilterImage;
import com.lynx.tasm.ui.image.UIImage;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0qs4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1570850qs4 {
    public static List LIZ() {
        boolean zUseLynxImage;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Behavior() { // from class: X.0qs5
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new UIView(lynxContext);
            }
        });
        arrayList.add(new Behavior() { // from class: X.0zQK
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new TextShadowNode();
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new UIText(lynxContext);
            }
        });
        OneCardLynxInitConfigService oneCardLynxInitConfigService = (OneCardLynxInitConfigService) BdpManager.getInst().getService(OneCardLynxInitConfigService.class);
        if (oneCardLynxInitConfigService != null) {
            zUseLynxImage = oneCardLynxInitConfigService.useLynxImage();
        } else {
            zUseLynxImage = true;
        }
        if (zUseLynxImage) {
            try {
                arrayList.add(new Behavior() { // from class: X.0qs6
                    @Override // com.lynx.tasm.behavior.Behavior
                    public final LynxUI<?> createUI(LynxContext lynxContext) {
                        return new UIImage(lynxContext);
                    }
                });
                arrayList.add(new Behavior() { // from class: X.0qrx
                    @Override // com.lynx.tasm.behavior.Behavior
                    public final LynxUI<?> createUI(LynxContext lynxContext) {
                        return new UIFilterImage(lynxContext);
                    }
                });
                arrayList.add(new Behavior() { // from class: X.0qs3
                    @Override // com.lynx.tasm.behavior.Behavior
                    public final ShadowNode createShadowNode() {
                        return new FrescoInlineImageShadowNode();
                    }
                });
                return arrayList;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bd.ap.one1.com3.OneCardDefaultBehaviors", "standardBehaviors", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return arrayList;
    }
}
