package com.bytedance.android.live.liveinteract.animation.glflymic;

import X.AbstractC1895190zJC;
import X.C0Q6W;
import X.C0QB3;
import X.C1895310zJO;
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
import kotlin.jvm.internal.ALambdaS49S0301000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class GLMicSeatAnimationTasklet extends AbstractC1895190zJC {
    public final AnimationLayer LIZJ;
    public final InterfaceC1891990zE2 LIZLLL;
    public final Map<String, Integer> LJ;
    public final String LJFF;
    public final int LJI;
    public final boolean LJII;
    public final Function2<InterfaceC1895210zJE, Boolean, Unit> LJIIIIZZ;
    public final C1895310zJO LJIIIZ;
    public final List<String> LJIIJ;
    public final CompositeDisposable LJIIJJI;
    public volatile boolean LJIIL;
    public IImageModel LJIILIIL;

    @Override // X.InterfaceC1895210zJE
    public final void stop() {
        if (this.LIZJ != null && this.LIZLLL != null) {
            ALogger.d("InteractAnimation.GLMicSeatAnimationTasklet", "stop animation");
        }
    }

    @Override // X.AbstractC1895190zJC
    public final void LIZ() {
        IImageModel iImageModel;
        AnimationLayer animationLayer;
        Scene scene;
        final Map<String, List<Integer>> textureMap;
        Scene scene2;
        RendererParams rendererParams;
        Managers managers;
        ((ArrayList) this.LJIIJ).clear();
        ((ArrayList) this.LJIIJ).addAll(this.LIZ.LIZLLL.LIZIZ);
        if (!(!((ArrayList) this.LJIIJ).isEmpty())) {
            ALogger.e("InteractAnimation.GLMicSeatAnimationTasklet", "start#resource parse failed.");
            return;
        }
        List<IImageModel> resources = this.LIZIZ.getResources();
        final TextureManager textureManager = null;
        if (resources != null) {
            int i = this.LIZ.LIZIZ.LJI - 1;
            if (((Boolean) C0Q6W.R1.getValue(null, C0Q6W.LIZ[379])).booleanValue() && i >= 0) {
                if (i < resources.size()) {
                    iImageModel = resources.get(i);
                } else {
                    return;
                }
            } else {
                iImageModel = resources.get((int) (this.LIZ.LIZIZ.LJFF % resources.size()));
            }
            if (iImageModel != null) {
                this.LJIILIIL = iImageModel;
                final String strLIZ = C0QB3.LIZ(iImageModel);
                if (strLIZ != null && (animationLayer = this.LIZJ) != null && (scene = animationLayer.getScene()) != null && (textureMap = scene.getTextureMap()) != null) {
                    if (textureMap.containsKey(strLIZ)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("prepare resource cached: ");
                        sb.append(strLIZ);
                        ALogger.d("InteractAnimation.GLMicSeatAnimationTasklet", StringBuilderCache.release(sb));
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("prepare resource: ");
                    sb2.append(strLIZ);
                    ALogger.d("InteractAnimation.GLMicSeatAnimationTasklet", StringBuilderCache.release(sb2));
                    IAnimationDecoder iAnimationDecoderNewFrescoDecoder = new BitmapDecoderFactory().newFrescoDecoder();
                    AnimationLayer animationLayer2 = this.LIZJ;
                    if (animationLayer2 != null && (scene2 = animationLayer2.getScene()) != null && (rendererParams = scene2.getRendererParams()) != null && (managers = rendererParams.getManagers()) != null) {
                        textureManager = managers.getTextureManager();
                    }
                    Uri uri = Uri.parse(strLIZ);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                    iAnimationDecoderNewFrescoDecoder.decode(uri, new Function4<Uri, Bitmap, Integer, Integer, Unit>() { // from class: com.bytedance.android.live.liveinteract.animation.glflymic.GLMicSeatAnimationTasklet$prepare$1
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
                                String str = strLIZ;
                                GLMicSeatAnimationTasklet gLMicSeatAnimationTasklet = this;
                                String path = uri3.getPath();
                                if (textureManager2 != null) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append(path);
                                    sb3.append('-');
                                    sb3.append(iIntValue2);
                                    int iAdd = textureManager2.add(new Texture(bitmap2, StringBuilderCache.release(sb3)));
                                    if (map.get(str) == null) {
                                        map.put(str, new ArrayList());
                                    }
                                    List<Integer> list = map.get(str);
                                    if (list != null) {
                                        list.add(Integer.valueOf(iAdd));
                                    }
                                    List<Integer> list2 = map.get(str);
                                    if (list2 != null && iIntValue == list2.size()) {
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("prepare resource complete. url:");
                                        sb4.append(str);
                                        sb4.append(", total:");
                                        sb4.append(iIntValue);
                                        ALogger.e("InteractAnimation.GLMicSeatAnimationTasklet", StringBuilderCache.release(sb4));
                                        gLMicSeatAnimationTasklet.LJIIL = true;
                                    }
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
        }
    }

    @Override // X.InterfaceC1895210zJE
    public final void start() {
        Scene scene;
        Map<String, List<Integer>> textureMap;
        int iFe;
        int iIntValue;
        long offset;
        if (this.LIZJ != null && this.LIZLLL != null) {
            ALogger.d("InteractAnimation.GLMicSeatAnimationTasklet", "start animation");
            InterfaceC1891990zE2 interfaceC1891990zE2 = this.LIZLLL;
            Intrinsics.checkNotNull(interfaceC1891990zE2);
            int i = 2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(interfaceC1891990zE2.I4(), new int[2]);
            AnimationLayer animationLayer = this.LIZJ;
            if (animationLayer != null && (scene = animationLayer.getScene()) != null && (textureMap = scene.getTextureMap()) != null) {
                int size = ((ArrayList) this.LJIIJ).size();
                int i2 = 0;
                while (i2 < size) {
                    String str = (String) ((ArrayList) this.LJIIJ).get(i2);
                    EPointF ePointFUd = interfaceC1891990zE2.Ud(str);
                    if (ePointFUd != null && ((iFe = interfaceC1891990zE2.Fe(str)) <= 0 || interfaceC1891990zE2.M2(iFe))) {
                        Integer num = this.LJ.get(str);
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        if (this.LIZ.LIZIZ.LJ) {
                            offset = 0;
                        } else {
                            offset = this.LIZIZ.getOffset();
                        }
                        double d = 0.5f;
                        double d2 = i;
                        int i3 = (int) offset;
                        float fRandom = ((float) ((Math.random() - d) * d2)) * UtilityKotlinExtentionsKt.LJIIJ(i3);
                        float fRandom2 = ((float) (d2 * (Math.random() - d))) * UtilityKotlinExtentionsKt.LJIIJ(i3);
                        ((PointF) ePointFUd).x = (((PointF) ePointFUd).x - r10[0]) + fRandom;
                        ((PointF) ePointFUd).y = (((PointF) ePointFUd).y - r10[1]) + fRandom2;
                        RxUtilKt.LIZIZ(Observable.timer(iIntValue, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS49S0301000_37(this, (GLMicSeatAnimationTasklet) textureMap, (Map<String, List<Integer>>) ePointFUd, (EPointF) iFe, 1), 10)), this.LJIIJJI);
                    }
                    i2++;
                    i = 2;
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GLMicSeatAnimationTasklet(C671890QGy revenueData, IInteractEmojiAnim animationData, AnimationLayer animationLayer, InterfaceC1891990zE2 interfaceC1891990zE2, Map<String, Integer> mDelayMap, String mTaskID, int i, boolean z, Function2<? super InterfaceC1895210zJE, ? super Boolean, Unit> function2) {
        GLSurfaceView view;
        float width;
        GLSurfaceView view2;
        super(revenueData, animationData);
        Intrinsics.checkNotNullParameter(revenueData, "revenueData");
        Intrinsics.checkNotNullParameter(animationData, "animationData");
        Intrinsics.checkNotNullParameter(mDelayMap, "mDelayMap");
        Intrinsics.checkNotNullParameter(mTaskID, "mTaskID");
        this.LIZJ = animationLayer;
        this.LIZLLL = interfaceC1891990zE2;
        this.LJ = mDelayMap;
        this.LJFF = mTaskID;
        this.LJI = i;
        this.LJII = z;
        this.LJIIIIZZ = function2;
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
            this.LJIIIZ = new C1895310zJO(width, height, fullScreenWithoutStatusBar.getOpenGLWidth(), fullScreenWithoutStatusBar.getOpenGLHeight());
            this.LJIIJ = new ArrayList();
            this.LJIIJJI = new CompositeDisposable();
        }
        GLSurfaceView view3 = animationLayer.getView();
        if (view3 != null) {
            height = view3.getHeight();
        }
        this.LJIIIZ = new C1895310zJO(width, height, fullScreenWithoutStatusBar.getOpenGLWidth(), fullScreenWithoutStatusBar.getOpenGLHeight());
        this.LJIIJ = new ArrayList();
        this.LJIIJJI = new CompositeDisposable();
    }
}
