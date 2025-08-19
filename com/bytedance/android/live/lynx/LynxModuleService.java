package com.bytedance.android.live.lynx;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.lynx.element.pullrefresh.LynxPullRefreshView;
import com.bytedance.android.live.lynx.ui.CustomUiImage;
import com.bytedance.android.live.lynx.ui.EcomCustomUIImage;
import com.bytedance.android.live.lynx.ui.MultiLinkCustomUIImage;
import com.bytedance.android.live.lynx.ui.WebcastImage;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.paas.HostInfoPresenterKt;
import com.bytedance.android.lola.LolaCanvas;
import com.bytedance.ies.xelement.LynxImpressionView;
import com.bytedance.ies.xelement.banner.LynxSwiperView;
import com.bytedance.ies.xelement.input.AutoHeightInputShadowNode;
import com.bytedance.ies.xelement.input.LynxInputView;
import com.bytedance.ies.xelement.input.LynxTextAreaView;
import com.bytedance.ies.xelement.localize.LocalizeAdapter;
import com.bytedance.ies.xelement.pickview.LynxPickView;
import com.bytedance.ies.xelement.pickview.LynxPickerViewColumn;
import com.bytedance.ies.xelement.text.inlineimage.LynxInlineImageShadowNode;
import com.bytedance.ies.xelement.text.inlinetext.LynxInlineTextShadowNode;
import com.bytedance.ies.xelement.text.text.LynxTextShadowNode;
import com.bytedance.ies.xelement.text.text.LynxTextUI;
import com.bytedance.lynx.map.LynxMapView;
import com.lynx.component.svg.UISvg;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.LynxFlattenUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.view.AndroidView;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.lynx.tasm.behavior.ui.view.UIView;
import com.lynx.tasm.image.AutoSizeImage;
import com.lynx.tasm.ui.image.FlattenUIImage;
import com.lynx.tasm.ui.image.FrescoInlineImageShadowNode;
import com.lynx.tasm.ui.image.UIFilterImage;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS143S0110000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class LynxModuleService implements ILynxModuleService {
    @Override // com.bytedance.android.live.lynx.ILynxModuleService
    public Behavior getLynxPullRefreshView() {
        return new Behavior() { // from class: X.0qZ2
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxPullRefreshView(context);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v25, types: [T, kotlin.Unit] */
    @Override // com.bytedance.android.live.lynx.ILynxModuleService
    public List<Behavior> getBehaviorList() {
        List<Behavior> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new Behavior() { // from class: X.0qrr
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new UIFilterImage(context);
            }
        }, new Behavior() { // from class: X.0qry
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new FrescoInlineImageShadowNode();
            }
        }, new Behavior() { // from class: com.bytedance.android.live.lynx.LynxModuleService$behaviorList$list$3
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(final LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new UISimpleView<AndroidView>(context) { // from class: com.bytedance.android.live.lynx.LynxModuleService$behaviorList$list$3$createUI$1
                    @Override // com.lynx.tasm.behavior.ui.LynxUI
                    public AndroidView createView(Context context2) {
                        return new AndroidView(context2);
                    }
                };
            }
        }, new Behavior() { // from class: X.0qHu
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxSwiperView(context);
            }
        }, new Behavior() { // from class: X.0qIZ
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new UIView(context);
            }
        }, new Behavior() { // from class: X.0qIf
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxInputView(context);
            }
        }, new Behavior() { // from class: X.0qId
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxInputView(context);
            }
        }, new Behavior() { // from class: X.0qZ3
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new WebcastImage(context);
            }
        }, new Behavior() { // from class: X.0qGF
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new UISvg(lynxContext);
            }
        }, new Behavior() { // from class: X.0qYs
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxPickView(context);
            }
        }, new Behavior() { // from class: X.0qZS
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxPickerViewColumn(context, new LocalizeAdapter() { // from class: X.0lDc
                    @Override // com.bytedance.ies.xelement.localize.LocalizeAdapter
                    public final Map<String, String> localize() {
                        return MapsKt__MapsKt.emptyMap();
                    }
                });
            }
        }, new Behavior() { // from class: X.0qG6
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxImpressionView(context);
            }
        }, new Behavior() { // from class: X.1EhA
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new LynxTextShadowNode();
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxTextUI(context);
            }
        }, new Behavior() { // from class: X.1EhH
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new LynxInlineTextShadowNode();
            }
        }, new Behavior() { // from class: X.0qZi
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new LynxInlineImageShadowNode();
            }
        });
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        HostInfoPresenterKt.onSaaS(callScope, new ALambdaS143S0110000_31((List) listMutableListOf, (List<Behavior>) true, false));
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        listMutableListOf.add(new Behavior() { // from class: X.0qZc
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new AutoHeightInputShadowNode();
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxTextAreaView(context);
            }
        });
        listMutableListOf.add(new Behavior() { // from class: X.0qYz
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new LynxMapView(lynxContext);
            }
        });
        listMutableListOf.add(new Behavior() { // from class: X.1Eav
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                LolaCanvas lolaCanvas = new LolaCanvas(context);
                InterfaceC1614420s0L interfaceC1614420s0L = new InterfaceC1614420s0L() { // from class: X.0s0I
                    @Override // X.InterfaceC1614420s0L
                    public final void LIZ(String url, final C2291351Efi callback) {
                        Intrinsics.checkNotNullParameter(url, "url");
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(url);
                        IImageModel iImageModel = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
                        iImageModel.setUrls(arrayList);
                        ((InterfaceC1604770rkm) ServiceManager.LJIIJ(InterfaceC1604770rkm.class)).LJJLIIIJL(iImageModel, new InterfaceC915670ZpK() { // from class: X.0s0J
                            @Override // X.InterfaceC915670ZpK
                            public final void LIZ(Bitmap bitmap) {
                                if (bitmap != null && !bitmap.isRecycled()) {
                                    callback.onSuccess(bitmap);
                                }
                            }
                        });
                    }
                };
                C2288391Eaw c2288391Eaw = lolaCanvas.b;
                if (c2288391Eaw != null) {
                    c2288391Eaw.getDrawContext().LIZLLL.LJIIJJI = interfaceC1614420s0L;
                }
                return lolaCanvas;
            }
        });
        listMutableListOf.add(new Behavior() { // from class: X.0qZa
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new AutoHeightInputShadowNode();
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxTextAreaView(context);
            }
        });
        listMutableListOf.add(new Behavior() { // from class: X.0qsA
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new AutoSizeImage();
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxFlattenUI createFlattenUI(LynxContext lynxContext) {
                return new FlattenUIImage(lynxContext);
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new CustomUiImage(lynxContext);
            }
        });
        listMutableListOf.add(new Behavior() { // from class: X.0qZ5
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new EcomCustomUIImage(lynxContext);
            }
        });
        listMutableListOf.add(new Behavior() { // from class: X.0qZ0
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<View> createUI(LynxContext lynxContext) {
                return new MultiLinkCustomUIImage(lynxContext);
            }
        });
        return listMutableListOf;
    }
}
