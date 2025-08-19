package com.bytedance.android.live.liveinteract.animation.glflymic;

import X.AbstractC1895190zJC;
import X.C1895310zJO;
import X.C671890QGy;
import X.InterfaceC1891990zE2;
import X.InterfaceC1895210zJE;
import android.graphics.Bitmap;
import android.net.Uri;
import android.opengl.GLSurfaceView;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.gl.common.FullScreenWithoutStatusBar;
import com.bytedance.android.live.core.gl.core.Managers;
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
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class GLIconMoveAnimationTasklet extends AbstractC1895190zJC {
    public final AnimationLayer LIZJ;
    public final InterfaceC1891990zE2 LIZLLL;
    public final Map<String, Integer> LJ;
    public final Function2<InterfaceC1895210zJE, Boolean, Unit> LJFF;
    public final C1895310zJO LJI;
    public final List<String> LJII;
    public final CompositeDisposable LJIIIIZZ;
    public volatile boolean LJIIIZ;

    @Override // X.InterfaceC1895210zJE
    public final void stop() {
        ALogger.d("InteractAnimation.GLIconMoveAnimationTasklet", "stop animation");
    }

    @Override // X.AbstractC1895190zJC
    public final void LIZ() {
        IImageModel iImageModel;
        List<String> urls;
        final String str;
        Scene scene;
        final Map<String, List<Integer>> textureMap;
        Scene scene2;
        RendererParams rendererParams;
        Managers managers;
        ALogger.d("InteractAnimation.GLIconMoveAnimationTasklet", "prepare resource");
        ((ArrayList) this.LJII).clear();
        ((ArrayList) this.LJII).addAll(this.LIZ.LIZLLL.LIZIZ);
        if (!(!((ArrayList) this.LJII).isEmpty())) {
            ALogger.e("InteractAnimation.IconMoveAnimationTasklet", "start#resource parse failed.");
            return;
        }
        List<IImageModel> resources = this.LIZIZ.getResources();
        if (resources != null && (iImageModel = resources.get(0)) != null && (urls = iImageModel.getUrls()) != null && (str = urls.get(0)) != null) {
            AnimationLayer animationLayer = this.LIZJ;
            final TextureManager textureManager = null;
            if (animationLayer != null && (scene = animationLayer.getScene()) != null && (textureMap = scene.getTextureMap()) != null) {
                if (textureMap.containsKey(str)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("prepare resource cached: ");
                    sb.append(str);
                    ALogger.d("InteractAnimation.GLIconMoveAnimationTasklet", StringBuilderCache.release(sb));
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("prepare resource: ");
                sb2.append(str);
                ALogger.d("InteractAnimation.GLIconMoveAnimationTasklet", StringBuilderCache.release(sb2));
                IAnimationDecoder iAnimationDecoderNewFrescoDecoder = new BitmapDecoderFactory().newFrescoDecoder();
                AnimationLayer animationLayer2 = this.LIZJ;
                if (animationLayer2 != null && (scene2 = animationLayer2.getScene()) != null && (rendererParams = scene2.getRendererParams()) != null && (managers = rendererParams.getManagers()) != null) {
                    textureManager = managers.getTextureManager();
                }
                Uri uri = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                iAnimationDecoderNewFrescoDecoder.decode(uri, new Function4<Uri, Bitmap, Integer, Integer, Unit>() { // from class: com.bytedance.android.live.liveinteract.animation.glflymic.GLIconMoveAnimationTasklet$prepare$1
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
                            GLIconMoveAnimationTasklet gLIconMoveAnimationTasklet = this;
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
                                    ALogger.e("InteractAnimation.GLIconMoveAnimationTasklet", StringBuilderCache.release(sb4));
                                    gLIconMoveAnimationTasklet.LJIIIZ = true;
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013b A[SYNTHETIC] */
    @Override // X.InterfaceC1895210zJE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void start() {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.animation.glflymic.GLIconMoveAnimationTasklet.start():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GLIconMoveAnimationTasklet(C671890QGy revenueData, IInteractEmojiAnim animationData, AnimationLayer animationLayer, InterfaceC1891990zE2 interfaceC1891990zE2, Map<String, Integer> mDelayMap, Function2<? super InterfaceC1895210zJE, ? super Boolean, Unit> function2) {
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
            this.LJIIIIZZ = new CompositeDisposable();
        }
        GLSurfaceView view3 = animationLayer.getView();
        if (view3 != null) {
            height = view3.getHeight();
        }
        this.LJI = new C1895310zJO(width, height, fullScreenWithoutStatusBar.getOpenGLWidth(), fullScreenWithoutStatusBar.getOpenGLHeight());
        this.LJII = new ArrayList();
        this.LJIIIIZZ = new CompositeDisposable();
    }
}
