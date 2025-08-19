package com.bytedance.android.live.liveinteract.animation.glflymic;

import X.AbstractC1895190zJC;
import X.C0QHI;
import X.C1895310zJO;
import X.C671870QGw;
import X.C671890QGy;
import X.InterfaceC1891990zE2;
import X.InterfaceC1895210zJE;
import android.graphics.Bitmap;
import android.net.Uri;
import android.opengl.GLSurfaceView;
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
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class GLWebPAnimationTasklet extends AbstractC1895190zJC {
    public final AnimationLayer LIZJ;
    public final InterfaceC1891990zE2 LIZLLL;
    public final Function2<InterfaceC1895210zJE, Boolean, Unit> LJ;
    public C671870QGw LJFF;
    public IImageModel LJI;
    public final C1895310zJO LJII;
    public volatile boolean LJIIIIZZ;

    @Override // X.InterfaceC1895210zJE
    public final void stop() {
        ALogger.d("InteractAnimation.GLWebPAnimationTasklet", "stop animation");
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
            level = 7;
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

    @Override // X.AbstractC1895190zJC
    public final void LIZ() {
        List<IImageModel> resources;
        IImageModel iImageModel;
        IImageModel iImageModel2;
        List<String> urls;
        final String str;
        Scene sceneLIZIZ;
        final Map<String, List<Integer>> textureMap;
        final TextureManager textureManager;
        RendererParams rendererParams;
        Managers managers;
        ALogger.d("InteractAnimation.GLWebPAnimationTasklet", "prepare resource");
        C671870QGw c671870QGw = this.LIZ.LIZJ;
        if (c671870QGw != null) {
            this.LJFF = c671870QGw;
            if (this.LIZLLL != null && (resources = this.LIZIZ.getResources()) != null && !resources.isEmpty() && (iImageModel = resources.get(0)) != null && iImageModel.isValid()) {
                this.LJI = iImageModel;
                List<IImageModel> resources2 = this.LIZIZ.getResources();
                if (resources2 != null && (iImageModel2 = resources2.get(0)) != null && (urls = iImageModel2.getUrls()) != null && (str = urls.get(0)) != null && (sceneLIZIZ = LIZIZ()) != null && (textureMap = sceneLIZIZ.getTextureMap()) != null) {
                    if (textureMap.containsKey(str)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("prepare resource cached: ");
                        sb.append(str);
                        ALogger.d("InteractAnimation.GLWebPAnimationTasklet", StringBuilderCache.release(sb));
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("prepare resource: ");
                    sb2.append(str);
                    ALogger.d("InteractAnimation.GLWebPAnimationTasklet", StringBuilderCache.release(sb2));
                    IAnimationDecoder iAnimationDecoderNewFrescoDecoder = new BitmapDecoderFactory().newFrescoDecoder();
                    Scene sceneLIZIZ2 = LIZIZ();
                    if (sceneLIZIZ2 != null && (rendererParams = sceneLIZIZ2.getRendererParams()) != null && (managers = rendererParams.getManagers()) != null) {
                        textureManager = managers.getTextureManager();
                    } else {
                        textureManager = null;
                    }
                    Uri uri = Uri.parse(str);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                    iAnimationDecoderNewFrescoDecoder.decode(uri, new Function4<Uri, Bitmap, Integer, Integer, Unit>() { // from class: com.bytedance.android.live.liveinteract.animation.glflymic.GLWebPAnimationTasklet$prepare$1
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
                                GLWebPAnimationTasklet gLWebPAnimationTasklet = this;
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
                                        ALogger.e("InteractAnimation.GLWebPAnimationTasklet", StringBuilderCache.release(sb4));
                                        gLWebPAnimationTasklet.LJIIIIZZ = true;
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
        ALogger.e("InteractAnimation.GLWebPAnimationTasklet", "start#resource parse failed.");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x01a7  */
    @Override // X.InterfaceC1895210zJE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void start() {
        /*
            Method dump skipped, instructions count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.animation.glflymic.GLWebPAnimationTasklet.start():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GLWebPAnimationTasklet(C671890QGy revenueData, IInteractEmojiAnim animationData, AnimationLayer animationLayer, InterfaceC1891990zE2 interfaceC1891990zE2, Function2<? super InterfaceC1895210zJE, ? super Boolean, Unit> function2) {
        GLSurfaceView view;
        float width;
        GLSurfaceView view2;
        super(revenueData, animationData);
        Intrinsics.checkNotNullParameter(revenueData, "revenueData");
        Intrinsics.checkNotNullParameter(animationData, "animationData");
        this.LIZJ = animationLayer;
        this.LIZLLL = interfaceC1891990zE2;
        this.LJ = function2;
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
            this.LJII = new C1895310zJO(width, height, fullScreenWithoutStatusBar.getOpenGLWidth(), fullScreenWithoutStatusBar.getOpenGLHeight());
        }
        GLSurfaceView view3 = animationLayer.getView();
        if (view3 != null) {
            height = view3.getHeight();
        }
        this.LJII = new C1895310zJO(width, height, fullScreenWithoutStatusBar.getOpenGLWidth(), fullScreenWithoutStatusBar.getOpenGLHeight());
    }
}
