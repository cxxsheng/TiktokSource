package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.classpreload.experiment.PreloadClassConfig;
import com.ss.android.ugc.aweme.service.IABParcelWrapperService;

@ABKey("preload_class_config")
/* renamed from: X.1CsW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2248331CsW {

    @Group("default")
    public static final PreloadClassConfig[] LIZ;
    public static final PreloadClassConfig[] LIZIZ;

    static {
        PreloadClassConfig[] preloadClassConfigArr;
        PreloadClassConfig[] preloadClassConfigArr2 = new PreloadClassConfig[0];
        LIZ = preloadClassConfigArr2;
        if (C1270130j32.LIZ()) {
            PreloadClassConfig preloadClassConfig = new PreloadClassConfig();
            preloadClassConfig.LJI("MainFragmentClasses");
            preloadClassConfig.LJFF();
            preloadClassConfig.LJIIIZ();
            preloadClassConfig.LJIIIIZZ(10);
            preloadClassConfig.LJII(1);
            PreloadClassConfig preloadClassConfig2 = new PreloadClassConfig();
            preloadClassConfig2.LJI("QUiManagerBindInvokeClasses");
            preloadClassConfig2.LJFF();
            preloadClassConfig2.LJIIIZ();
            preloadClassConfig2.LJIIIIZZ(9);
            preloadClassConfig2.LJII(1);
            PreloadClassConfig preloadClassConfig3 = new PreloadClassConfig();
            preloadClassConfig3.LJI("AbTestManagerClasses");
            preloadClassConfig3.LJFF();
            preloadClassConfig3.LJIIIZ();
            preloadClassConfig3.LJIIIIZZ(8);
            preloadClassConfig3.LJII(10);
            PreloadClassConfig preloadClassConfig4 = new PreloadClassConfig();
            preloadClassConfig4.LJI("ProfileBeforeOnCreateViewClasses");
            preloadClassConfig4.LJFF();
            preloadClassConfig4.LJIIIZ();
            preloadClassConfig4.LJIIIIZZ(7);
            preloadClassConfig4.LJII(20);
            PreloadClassConfig preloadClassConfig5 = new PreloadClassConfig();
            preloadClassConfig5.LJI("Feed0VvManagerClasses");
            preloadClassConfig5.LJFF();
            preloadClassConfig5.LJIIIZ();
            preloadClassConfig5.LJIIIIZZ(4);
            preloadClassConfig5.LJII(10);
            PreloadClassConfig preloadClassConfig6 = new PreloadClassConfig();
            preloadClassConfig6.LJI("OnUIPlayListenerWrapperRenderFirstFrameClasses");
            preloadClassConfig6.LJFF();
            preloadClassConfig6.LJIIIZ();
            preloadClassConfig6.LJIIIIZZ(3);
            preloadClassConfig6.LJII(30);
            preloadClassConfigArr = new PreloadClassConfig[]{preloadClassConfig, preloadClassConfig2, preloadClassConfig3, preloadClassConfig4, preloadClassConfig5, preloadClassConfig6};
        } else {
            preloadClassConfigArr = (PreloadClassConfig[]) IABParcelWrapperService.CC.get().LIZIZ(false, C2248331CsW.class, PreloadClassConfig[].class, preloadClassConfigArr2);
            if (preloadClassConfigArr == null) {
                preloadClassConfigArr = (PreloadClassConfig[]) ABManager.getInstance().getValueSafely(true, "preload_class_config", 31744, PreloadClassConfig[].class, preloadClassConfigArr2);
            }
            if (preloadClassConfigArr != null) {
            }
            LIZIZ = preloadClassConfigArr2;
        }
        preloadClassConfigArr2 = preloadClassConfigArr;
        LIZIZ = preloadClassConfigArr2;
    }
}
