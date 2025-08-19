package X;

import com.bytedance.android.live.lynx.ui.replay.ReplayVideoLynxView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.ies.xelement.LynxVideoManager;
import com.bytedance.ies.xelement.LynxVideoManagerLite;
import com.bytedance.ies.xelement.alphavideo.LynxAlphaVideo;
import com.bytedance.ies.xelement.audiott.LynxAudioTTView;
import com.bytedance.ies.xelement.banner.LynxSwiperView;
import com.bytedance.ies.xelement.bytedlottie.LynxBytedLottieView;
import com.bytedance.ies.xelement.live.LynxLiveView;
import com.bytedance.ies.xelement.localize.LocalizeAdapter;
import com.bytedance.ies.xelement.picker.LynxPickerView;
import com.bytedance.ies.xelement.video.pro.LynxVideoUI;
import com.lynx.tasm.LynxGroup;
import com.lynx.tasm.LynxViewBuilder;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.XElementBehavior;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.canvas.LynxHeliumCanvas;
import com.ss.android.ugc.aweme.R;
import com.ss.android.videoshop.datasource.SimplePlayUrlConstructor;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qGZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1547600qGZ {
    public static final C1547560qGV LIZ = new InterfaceC1549010qIq() { // from class: X.0qGV
        /* JADX WARN: Type inference failed for: r0v17, types: [T, kotlin.Unit] */
        @Override // X.InterfaceC1549010qIq
        public final List<Behavior> LJ() {
            List<Behavior> listCreate = new XElementBehavior().create();
            Intrinsics.checkNotNullExpressionValue(listCreate, "create(...)");
            listCreate.addAll(CollectionsKt__CollectionsKt.mutableListOf(new Behavior() { // from class: X.0aXw
                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    ((IHostAction) ServiceManager.LJIIJ(IHostAction.class)).initLynxHelium();
                    return new LynxHeliumCanvas(context);
                }
            }, new Behavior() { // from class: X.0qGW
                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return new LynxSwiperView(context);
                }
            }, new Behavior() { // from class: X.0qGY
                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return new LynxVideoManager(context);
                }
            }, new Behavior() { // from class: X.0qGX
                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return new LynxVideoManagerLite(context);
                }
            }, new Behavior() { // from class: X.0qZV
                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(final LynxContext context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return new LynxPickerView(context, new LocalizeAdapter() { // from class: X.0X1x
                        @Override // com.bytedance.ies.xelement.localize.LocalizeAdapter
                        public final Map<String, String> localize() {
                            return MapsKt__MapsKt.mapOf(TuplesKt.to("confirm", context.getResources().getString(R.string.__res_0x7f11b3bb)), TuplesKt.to("cancel", context.getResources().getString(R.string.__res_0x7f11b3ba)));
                        }
                    });
                }
            }, new Behavior() { // from class: X.0qGf
                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return new LynxAlphaVideo(context, "live");
                }
            }));
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                listCreate.addAll(CollectionsKt__CollectionsKt.mutableListOf(new Behavior() { // from class: X.0qGL
                    @Override // com.lynx.tasm.behavior.Behavior
                    public final LynxUI<?> createUI(LynxContext context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return new LynxBytedLottieView(context, "");
                    }
                }, new Behavior() { // from class: X.0aZ8
                    @Override // com.lynx.tasm.behavior.Behavior
                    public final LynxUI<?> createUI(LynxContext lynxContext) {
                        return new LynxLiveView(lynxContext);
                    }
                }, new Behavior() { // from class: X.0aXx
                    @Override // com.lynx.tasm.behavior.Behavior
                    public final LynxUI<?> createUI(LynxContext context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return new ReplayVideoLynxView(context);
                    }
                }, new Behavior() { // from class: X.0qEI
                    @Override // com.lynx.tasm.behavior.Behavior
                    public final LynxUI<?> createUI(LynxContext context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return new LynxAudioTTView(context);
                    }
                }, new Behavior() { // from class: X.0qGU
                    @Override // com.lynx.tasm.behavior.Behavior
                    public final LynxUI<?> createUI(LynxContext context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        LynxVideoUI lynxVideoUI = new LynxVideoUI(context);
                        lynxVideoUI.setUrlConstructor(new SimplePlayUrlConstructor());
                        return lynxVideoUI;
                    }
                }));
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            return listCreate;
        }

        @Override // X.InterfaceC1549010qIq
        public final void LIZJ(TemplateData templateData) {
            templateData.markReadOnly();
        }

        @Override // X.InterfaceC1549010qIq
        public final void LIZ(LynxViewBuilder builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            builder.setEnableJSRuntime(false);
        }

        @Override // X.InterfaceC1549010qIq
        public final void LIZIZ(LynxViewBuilder builder, String str) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            if (str != null && str.length() == 0) {
                return;
            }
            builder.setEnableUserCodeCache(true);
            builder.setCodeCacheSourceUrl(str);
        }

        @Override // X.InterfaceC1549010qIq
        public final LynxGroup LIZLLL(String str, boolean z, boolean z2, int i) {
            if (i != 0) {
                if (i != 1) {
                    LynxGroup lynxGroupCreate = LynxGroup.Create(str, (String[]) null, false, z, z2);
                    Intrinsics.checkNotNullExpressionValue(lynxGroupCreate, "Create(...)");
                    return lynxGroupCreate;
                }
                LynxGroup lynxGroupCreate2 = LynxGroup.Create(str, (String[]) null, false, z, z2, true);
                Intrinsics.checkNotNullExpressionValue(lynxGroupCreate2, "Create(...)");
                return lynxGroupCreate2;
            }
            LynxGroup lynxGroupCreate3 = LynxGroup.Create(str, (String[]) null, false, z, z2, false);
            Intrinsics.checkNotNullExpressionValue(lynxGroupCreate3, "Create(...)");
            return lynxGroupCreate3;
        }
    };
}
