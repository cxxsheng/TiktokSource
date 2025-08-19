package com.bytedance.android.live.liveinteract.animation.glflymic;

import X.AbstractC1895190zJC;
import X.C0QHI;
import X.C1891940zDx;
import X.C1895310zJO;
import X.C671870QGw;
import X.C671890QGy;
import X.InterfaceC1891990zE2;
import X.InterfaceC1895210zJE;
import Y.AConsumerS124S0100000_37;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.net.Uri;
import android.opengl.GLSurfaceView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.gl.common.FullScreenWithoutStatusBar;
import com.bytedance.android.live.core.gl.core.Managers;
import com.bytedance.android.live.core.gl.core.RenderConstKt;
import com.bytedance.android.live.core.gl.core.RendererParams;
import com.bytedance.android.live.core.gl.core.scene.Scene;
import com.bytedance.android.live.core.gl.core.texture.TextureManager;
import com.bytedance.android.live.core.gl.fresco.BitmapDecoderFactory;
import com.bytedance.android.live.core.gl.fresco.IAnimationDecoder;
import com.bytedance.android.live.core.gl.layer.AnimationLayer;
import com.bytedance.android.live.core.gl.texture.Texture;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.utils.EPointF;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS260S0300000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class GLPathAnimationTasklet extends AbstractC1895190zJC {
    public final AnimationLayer LIZJ;
    public final InterfaceC1891990zE2 LIZLLL;
    public final Map<String, Integer> LJ;
    public final Function2<InterfaceC1895210zJE, Boolean, Unit> LJFF;
    public final C1895310zJO LJI;
    public final List<String> LJII;
    public EPointF LJIIIIZZ;
    public final CompositeDisposable LJIIIZ;
    public volatile boolean LJIIJ;
    public IImageModel LJIIJJI;

    @Override // X.InterfaceC1895210zJE
    public final void stop() {
        ALogger.d("InteractAnimation.GLPathAnimationTasklet", "stop animation");
    }

    public final Scene LIZIZ() {
        int iIntValue;
        GLSurfaceView gLSurfaceViewLIZIZ;
        GLSurfaceView view;
        Scene scene;
        Scene scene2;
        Integer num;
        C671870QGw c671870QGw = this.LIZ.LIZJ;
        Scene scene3 = null;
        if (c671870QGw != null && (num = c671870QGw.LJFF) != null && num.intValue() > 0) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 5;
        }
        int level = this.LIZIZ.getLevel();
        if (level <= 0) {
            level = 6;
        }
        C0QHI c0qhi = this.LIZ.LIZ;
        if (c0qhi != null) {
            gLSurfaceViewLIZIZ = c0qhi.LIZIZ();
        } else {
            gLSurfaceViewLIZIZ = null;
        }
        AnimationLayer animationLayer = this.LIZJ;
        if (animationLayer != null) {
            view = animationLayer.getView();
        } else {
            view = null;
        }
        if (gLSurfaceViewLIZIZ != null) {
            scene = RenderConstKt.getScene(gLSurfaceViewLIZIZ);
        } else {
            scene = null;
        }
        if (view != null && (scene2 = RenderConstKt.getScene(view)) != null) {
            scene3 = scene2;
        } else {
            AnimationLayer animationLayer2 = this.LIZJ;
            if (animationLayer2 != null) {
                scene3 = animationLayer2.getScene();
            }
        }
        if (level >= iIntValue && scene != null) {
            return scene;
        }
        return scene3;
    }

    @Override // X.InterfaceC1895210zJE
    public final void start() {
        long jIntValue;
        ALogger.d("InteractAnimation.GLPathAnimationTasklet", "start animation");
        InterfaceC1891990zE2 interfaceC1891990zE2 = this.LIZLLL;
        Intrinsics.checkNotNull(interfaceC1891990zE2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(interfaceC1891990zE2.I4(), new int[2]);
        int size = ((ArrayList) this.LJII).size();
        for (int i = 0; i < size; i++) {
            String str = (String) ((ArrayList) this.LJII).get(i);
            EPointF ePointFUd = interfaceC1891990zE2.Ud(str);
            if (ePointFUd != null) {
                ((PointF) ePointFUd).x -= r6[0];
                ((PointF) ePointFUd).y -= r6[1];
                IImageModel iImageModel = this.LJIIJJI;
                if (iImageModel != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("loadAnimationResources#select:");
                    sb.append(iImageModel);
                    sb.append(".width:");
                    sb.append(iImageModel.getWidth());
                    sb.append(",height:");
                    sb.append(iImageModel.getHeight());
                    ALogger.i("InteractAnimation.PathEffectAnimationTasklet", StringBuilderCache.release(sb));
                    Integer num = this.LJ.get(str);
                    if (num != null) {
                        jIntValue = num.intValue();
                    } else {
                        jIntValue = 0;
                    }
                    RxUtilKt.LIZIZ(Observable.timer(jIntValue, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS260S0300000_37(iImageModel, this, ePointFUd, 1), 11)), this.LJIIIZ);
                }
            }
        }
    }

    @Override // X.AbstractC1895190zJC
    public final void LIZ() {
        PointF pointF;
        float f;
        IImageModel iImageModel;
        List<String> urls;
        final String str;
        Scene sceneLIZIZ;
        final Map<String, List<Integer>> textureMap;
        RendererParams rendererParams;
        Managers managers;
        List<IImageModel> resources;
        ALogger.d("InteractAnimation.GLPathAnimationTasklet", "prepare resource");
        ((ArrayList) this.LJII).clear();
        ((ArrayList) this.LJII).addAll(this.LIZ.LIZLLL.LIZIZ);
        final TextureManager textureManager = null;
        if (((ArrayList) this.LJII).isEmpty()) {
            ALogger.e("InteractAnimation.PathEffectAnimationTasklet", "parseAnimationResourceData#toUserIds is empty");
        } else {
            InterfaceC1891990zE2 interfaceC1891990zE2 = this.LIZLLL;
            Intrinsics.checkNotNull(interfaceC1891990zE2);
            C671870QGw c671870QGw = this.LIZ.LIZJ;
            if (c671870QGw != null) {
                pointF = c671870QGw.LIZ;
            } else {
                pointF = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(interfaceC1891990zE2.I4(), new int[2]);
            C671870QGw c671870QGw2 = this.LIZ.LIZJ;
            if (c671870QGw2 != null) {
                int i = c671870QGw2.LIZIZ;
                int i2 = c671870QGw2.LIZJ;
                float f2 = c671870QGw2.LIZLLL;
                float f3 = c671870QGw2.LJ;
                float y = (this.LIZIZ.getY() * 1.0f) / i2;
                float x = (((this.LIZIZ.getX() * 1.0f) / i) * f2) - r11[0];
                float f4 = 0.0f;
                if (pointF != null) {
                    f = pointF.x;
                } else {
                    f = 0.0f;
                }
                float f5 = x + f;
                float f6 = (y * f3) - r11[1];
                if (pointF != null) {
                    f4 = pointF.y;
                }
                EPointF ePointF = new EPointF(f5, f6 + f4);
                PointF pointF2 = this.LIZ.LIZLLL.LIZ;
                if (pointF2 != null) {
                    ePointF = C1891940zDx.LIZIZ(pointF2);
                }
                int offsetStart = this.LIZIZ.getOffsetStart();
                double d = 0.5f;
                double d2 = 2;
                float fRandom = ((float) ((Math.random() - d) * d2)) * UtilityKotlinExtentionsKt.LJIIJ(offsetStart);
                float fRandom2 = ((float) ((Math.random() - d) * d2)) * UtilityKotlinExtentionsKt.LJIIJ(offsetStart);
                ((PointF) ePointF).x += fRandom;
                ((PointF) ePointF).y += fRandom2;
                this.LJIIIIZZ = ePointF;
                IInteractEmojiAnim iInteractEmojiAnim = this.LIZIZ;
                if (iInteractEmojiAnim != null && (resources = iInteractEmojiAnim.getResources()) != null) {
                    iImageModel = resources.get(0);
                } else {
                    iImageModel = null;
                }
                this.LJIIJJI = iImageModel;
                if (iImageModel != null && (urls = iImageModel.getUrls()) != null && (str = urls.get(0)) != null && (sceneLIZIZ = LIZIZ()) != null && (textureMap = sceneLIZIZ.getTextureMap()) != null) {
                    if (textureMap.containsKey(str)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("prepare resource cached: ");
                        sb.append(str);
                        ALogger.d("InteractAnimation.GLPathAnimationTasklet", StringBuilderCache.release(sb));
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("prepare resource: ");
                    sb2.append(str);
                    ALogger.d("InteractAnimation.GLPathAnimationTasklet", StringBuilderCache.release(sb2));
                    IAnimationDecoder iAnimationDecoderNewFrescoDecoder = new BitmapDecoderFactory().newFrescoDecoder();
                    Scene sceneLIZIZ2 = LIZIZ();
                    if (sceneLIZIZ2 != null && (rendererParams = sceneLIZIZ2.getRendererParams()) != null && (managers = rendererParams.getManagers()) != null) {
                        textureManager = managers.getTextureManager();
                    }
                    Uri uri = Uri.parse(str);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                    iAnimationDecoderNewFrescoDecoder.decode(uri, new Function4<Uri, Bitmap, Integer, Integer, Unit>() { // from class: com.bytedance.android.live.liveinteract.animation.glflymic.GLPathAnimationTasklet$prepare$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(4);
                        }

                        @Override // kotlin.jvm.functions.Function4
                        public /* bridge */ /* synthetic */ Unit invoke(Uri uri2, Bitmap bitmap, Integer num, Integer num2) {
                            Uri uri3 = uri2;
                            Bitmap bitmap2 = bitmap;
                            int iIntValue = num.intValue();
                            int iIntValue2 = num2.intValue();
                            Intrinsics.checkNotNullParameter(uri3, "uri");
                            if (bitmap2 != null) {
                                TextureManager textureManager2 = textureManager;
                                Map<String, List<Integer>> map = textureMap;
                                String str2 = str;
                                GLPathAnimationTasklet gLPathAnimationTasklet = this;
                                String path = uri3.getPath();
                                if (textureManager2 != null) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append(path);
                                    sb3.append('-');
                                    sb3.append(iIntValue2);
                                    int iAdd = textureManager2.add(new Texture(bitmap2, StringBuilderCache.release(sb3)));
                                    if (map.get(str2) == null) {
                                        map.put(str2, new ArrayList());
                                    }
                                    List<Integer> list = map.get(str2);
                                    if (list != null) {
                                        list.add(Integer.valueOf(iAdd));
                                    }
                                    List<Integer> list2 = map.get(str2);
                                    if (list2 != null && iIntValue == list2.size()) {
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("prepare resource complete. url:");
                                        sb4.append(str2);
                                        sb4.append(", total:");
                                        sb4.append(iIntValue);
                                        ALogger.e("InteractAnimation.GLPathAnimationTasklet", StringBuilderCache.release(sb4));
                                        gLPathAnimationTasklet.LJIIJ = true;
                                    }
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    });
                    return;
                }
                return;
            }
        }
        ALogger.e("InteractAnimation.GLPathAnimationTasklet", "start#resource parse failed.");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GLPathAnimationTasklet(C671890QGy revenueData, IInteractEmojiAnim animationData, AnimationLayer animationLayer, InterfaceC1891990zE2 interfaceC1891990zE2, Map<String, Integer> mDelayMap, Function2<? super InterfaceC1895210zJE, ? super Boolean, Unit> function2) {
        GLSurfaceView view;
        float width;
        GLSurfaceView view2;
        super(revenueData, animationData);
        Intrinsics.checkNotNullParameter(revenueData, "revenueData");
        Intrinsics.checkNotNullParameter(animationData, "animationData");
        Intrinsics.checkNotNullParameter(mDelayMap, "mDelayMap");
        this.LIZJ = animationLayer;
        this.LIZLLL = interfaceC1891990zE2;
        this.LJ = mDelayMap;
        this.LJFF = function2;
        if (animationLayer != null) {
            view = animationLayer.getView();
        } else {
            view = null;
        }
        Intrinsics.checkNotNull(view);
        FullScreenWithoutStatusBar fullScreenWithoutStatusBar = new FullScreenWithoutStatusBar(view);
        float height = 0.0f;
        if (animationLayer != null && (view2 = animationLayer.getView()) != null) {
            width = view2.getWidth();
        } else {
            width = 0.0f;
            if (animationLayer != null) {
            }
            this.LJI = new C1895310zJO(width, height, fullScreenWithoutStatusBar.getOpenGLWidth(), fullScreenWithoutStatusBar.getOpenGLHeight());
            this.LJII = new ArrayList();
            this.LJIIIZ = new CompositeDisposable();
        }
        GLSurfaceView view3 = animationLayer.getView();
        if (view3 != null) {
            height = view3.getHeight();
        }
        this.LJI = new C1895310zJO(width, height, fullScreenWithoutStatusBar.getOpenGLWidth(), fullScreenWithoutStatusBar.getOpenGLHeight());
        this.LJII = new ArrayList();
        this.LJIIIZ = new CompositeDisposable();
    }
}
