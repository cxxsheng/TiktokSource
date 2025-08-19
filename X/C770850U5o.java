package X;

import X.C0S7R;
import X.C0U5N;
import X.C0UBK;
import X.C0UC3;
import X.C0UC4;
import android.app.Activity;
import android.content.res.Resources;
import com.bytedance.als.LogicComponent;
import com.bytedance.ies.nleimage.jni.NLEImage;
import com.bytedance.ies.nleimage.jni.NLEImageSwigJNI;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateParams;
import com.ss.android.ugc.aweme.imgtemplate.TemplateListCallback;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.imagetemplate.bean.TemplateData;
import com.ss.android.ugc.aweme.tools.imagetemplate.preview.PreviewScene;
import com.ss.android.ugc.aweme.tools.imagetemplate.root.ImageTemplateRootScene;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.ImageTemplateUtils;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.ResourceManager;
import com.ss.android.ugc.aweme.tools.imagetemplate.widget.NLEImagePreviewView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U5o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C770850U5o extends LogicComponent<InterfaceC770810U5k> implements InterfaceC770810U5k, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final int c;
    public final Lazy d;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0UBq] */
    @Override // X.InterfaceC770810U5k
    public final C772430UBq ne0() {
        return new TemplateListCallback() { // from class: X.0UBq
            @Override // com.ss.android.ugc.aweme.imgtemplate.TemplateListCallback
            public final void LIZ(boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.imgtemplate.TemplateListCallback
            public final void LIZJ(Function1<? super TemplateListCallback.TemplateResult, Unit> function1) {
                TemplateListCallback.TemplateResult templateResult;
                PreviewScene previewScene = (PreviewScene) this.LIZ.d.getValue();
                previewScene.p.LIZ();
                previewScene.q.LIZ();
                previewScene.LLJJIJIL();
                NLEImagePreviewView nLEImagePreviewView = previewScene.g;
                if (nLEImagePreviewView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPvPreview");
                    nLEImagePreviewView = null;
                }
                if (!nLEImagePreviewView.LIZLLL()) {
                    function1.invoke(TemplateListCallback.TemplateResult.FAILED);
                }
                String str = nLEImagePreviewView.a;
                Intrinsics.checkNotNull(str);
                if (nLEImagePreviewView.LJ(str)) {
                    nLEImagePreviewView.j = null;
                    nLEImagePreviewView.LIZ();
                    templateResult = TemplateListCallback.TemplateResult.SUCCESS;
                } else {
                    templateResult = TemplateListCallback.TemplateResult.FAILED;
                }
                function1.invoke(templateResult);
            }

            @Override // com.ss.android.ugc.aweme.imgtemplate.TemplateListCallback
            public final void LIZIZ(C0U52 template, final C0U5X c0u5x) {
                Intrinsics.checkNotNullParameter(template, "template");
                final PreviewScene previewScene = (PreviewScene) this.LIZ.d.getValue();
                final String mediaId = String.valueOf(template.LIZLLL());
                final String templateId = String.valueOf(template.LJFF());
                previewScene.getClass();
                Intrinsics.checkNotNullParameter(mediaId, "mediaId");
                Intrinsics.checkNotNullParameter(templateId, "templateId");
                final C0U5N c0u5n = new C0U5N();
                C739260SsT c739260SsT = previewScene.f13123m;
                if (c739260SsT == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLayerBubbleManager");
                    c739260SsT = null;
                }
                c739260SsT.LIZ();
                previewScene.p.LIZ();
                previewScene.q.LIZ();
                previewScene.LLJJIJIL();
                previewScene.LLJLLIL("添加模板中", new ALambdaS543S0200000_18(previewScene, c0u5x, 39));
                C0UC4 c0uc4 = previewScene.p;
                ImageTemplateUtils imageTemplateUtils = ImageTemplateUtils.LIZ;
                ImageTemplateParams imageTemplateParamsLIZ = previewScene.b.LIZ();
                Function1<String, Unit> function1 = new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.tools.imagetemplate.preview.PreviewScene$applyTemplate$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX WARN: Type inference failed for: r4v0, types: [X.0UBo] */
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str) {
                        String str2 = str;
                        previewScene.p.LIZ();
                        PreviewScene previewScene2 = previewScene;
                        C0UC4 c0uc42 = previewScene2.q;
                        final NLEImagePreviewView nLEImagePreviewView = previewScene2.g;
                        if (nLEImagePreviewView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mPvPreview");
                            nLEImagePreviewView = null;
                        }
                        final TemplateData templateData = new TemplateData(templateId, mediaId);
                        final PreviewScene previewScene3 = previewScene;
                        final C0U5N c0u5n2 = c0u5n;
                        final C0S7R c0s7r = c0u5x;
                        final ?? r4 = new C0UC3<Boolean>() { // from class: X.0UBo
                            @Override // X.C0UC3
                            public final void onComplete(Boolean bool) {
                                TemplateListCallback.TemplateResult templateResult;
                                boolean zBooleanValue = bool.booleanValue();
                                previewScene3.q.LIZ();
                                previewScene3.LLJJIJIL();
                                C745480T5z.LIZ(c0u5n2.LIZ(), zBooleanValue);
                                if (zBooleanValue) {
                                    ImageTemplateUtils.LIZ.getClass();
                                    if (C0U5P.LIZ.getBoolean("key_should_layer_notice_show", true)) {
                                        final PreviewScene previewScene4 = previewScene3;
                                        SceneExtensionsKt.LIZLLL(previewScene4, new Runnable() { // from class: X.0UBp
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                Activity activity = previewScene4.getActivity();
                                                if (activity != null) {
                                                    ImageTemplateUtils.LIZ.getClass();
                                                    C0U5P.LIZ.storeBoolean("key_should_layer_notice_show", false);
                                                    CreativeStyleToastFactory.LIZJ(activity, "点击文字或图片可进行编辑");
                                                }
                                            }
                                        }, 1000L);
                                    }
                                }
                                C0S7R c0s7r2 = c0s7r;
                                if (c0s7r2 != null) {
                                    if (zBooleanValue) {
                                        templateResult = TemplateListCallback.TemplateResult.SUCCESS;
                                    } else {
                                        templateResult = TemplateListCallback.TemplateResult.FAILED;
                                    }
                                    c0s7r2.LIZ(templateResult);
                                }
                            }
                        };
                        nLEImagePreviewView.getClass();
                        ImageTemplateUtils imageTemplateUtils2 = ImageTemplateUtils.LIZ;
                        ResourceManager resourceManager = nLEImagePreviewView.c;
                        String mediaId2 = templateData.getMediaId();
                        C0UC3<C0UBK> c0uc3 = new C0UC3<C0UBK>() { // from class: X.0UBu
                            @Override // X.C0UC3
                            public final void onComplete(C0UBK c0ubk) {
                                long j;
                                C0UBK c0ubk2 = c0ubk;
                                NLEImagePreviewView nLEImagePreviewView2 = nLEImagePreviewView;
                                NLEImage nLEImage = nLEImagePreviewView2.b;
                                if (c0ubk2 != null && nLEImagePreviewView2.LIZLLL() && nLEImage != null) {
                                    ResourceManager resourceManager2 = nLEImagePreviewView.c;
                                    String str3 = resourceManager2.LIZIZ;
                                    resourceManager2.LIZIZ = c0ubk2.LIZIZ;
                                    NLEImage nLEImage2 = c0ubk2.LIZ;
                                    long j2 = nLEImage.LIZ;
                                    if (nLEImage2 == null) {
                                        j = 0;
                                    } else {
                                        j = nLEImage2.LIZ;
                                    }
                                    int iNLEImage_applyTemplate__SWIG_1 = NLEImageSwigJNI.NLEImage_applyTemplate__SWIG_1(j2, nLEImage, j, nLEImage2);
                                    boolean z = true;
                                    if (iNLEImage_applyTemplate__SWIG_1 == 0 && nLEImage.LJIIL() == 0) {
                                        NLEImagePreviewView nLEImagePreviewView3 = nLEImagePreviewView;
                                        nLEImagePreviewView3.j = templateData;
                                        nLEImagePreviewView3.LIZ();
                                    } else {
                                        z = false;
                                        nLEImagePreviewView.c.LIZIZ = str3;
                                    }
                                    r4.onComplete(Boolean.valueOf(z));
                                    return;
                                }
                                r4.onComplete(Boolean.FALSE);
                            }
                        };
                        imageTemplateUtils2.getClass();
                        c0uc42.LIZ = ImageTemplateUtils.LJFF(resourceManager, mediaId2, str2, c0uc3);
                        return Unit.INSTANCE;
                    }
                };
                imageTemplateUtils.getClass();
                c0uc4.LIZ = ImageTemplateUtils.LIZ(imageTemplateParamsLIZ, mediaId, function1);
            }
        };
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        this.b.add(this.c, (Scene) this.d.getValue(), "PreviewScene");
    }

    public C770850U5o(ObjectContainer diContainer, ImageTemplateRootScene parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = parentScene;
        this.c = R.id.i4z;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 392));
    }
}
