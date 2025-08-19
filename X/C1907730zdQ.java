package X;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.StateListDrawable;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.behavior.ui.UIBody;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.lynx.tasm.behavior.ui.background.BackgroundLayerManager;
import com.lynx.tasm.behavior.ui.utils.BackgroundDrawable;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zdQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1907730zdQ extends AbstractC1907790zdW {
    public static final C1907730zdQ LIZ = new C1907730zdQ();

    public static int LIZIZ(int i) {
        if (i == 0 || Color.alpha(i) < 5) {
            return 0;
        }
        int iRed = Color.red(i);
        int iGreen = Color.green(i);
        int iBlue = Color.blue(i);
        if (iRed > 240 && iGreen > 240 && iBlue > 240) {
            return 2;
        }
        return 1;
    }

    public static int LIZJ(Drawable drawable) throws NoSuchFieldException, SecurityException {
        while (drawable instanceof StateListDrawable) {
            drawable = ((DrawableContainer) drawable).getCurrent();
        }
        if (drawable == null) {
            return 0;
        }
        if (drawable instanceof ColorDrawable) {
            return LIZIZ(((ColorDrawable) drawable).getColor());
        }
        if (!(drawable instanceof BackgroundDrawable)) {
            return 1;
        }
        try {
            Field declaredField = BackgroundDrawable.class.getDeclaredField("mBackgroundLayerManager");
            Intrinsics.checkExpressionValueIsNotNull(declaredField, "BackgroundDrawable::clas…mBackgroundLayerManager\")");
            declaredField.setAccessible(true);
            BackgroundLayerManager backgroundLayerManager = (BackgroundLayerManager) declaredField.get(drawable);
            if (backgroundLayerManager != null && backgroundLayerManager.hasBackgroundLayers()) {
                return 1;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.ly.bla.LynxViewChecker", "chdra1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return LIZIZ(((BackgroundDrawable) drawable).getColor());
    }

    @Override // X.AbstractC1907790zdW
    public final boolean LIZ(C1907890zdg c1907890zdg, View view, int i, int i2, int i3, int i4, int i5, int i6, AbstractC1907790zdW abstractC1907790zdW) {
        if (view instanceof LynxView) {
            try {
                UIGroup<UIBody.UIBodyView> lynxUIRoot = ((LynxView) view).getLynxUIRoot();
                Intrinsics.checkExpressionValueIsNotNull(lynxUIRoot, "view.lynxUIRoot");
                LIZLLL((LynxView) view, c1907890zdg, lynxUIRoot, i, i2, i3, i4, i5, i6);
                return true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.mon.ly.bla.LynxViewChecker", "onCheck", "java/lang/Throwable", ProfileManager.VERSION);
                c1907890zdg.LIZ(i3, i4, i5, i6, 1);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x031c, code lost:
    
        if (r0 == null) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x031e, code lost:
    
        r3 = ((android.widget.TextView) r0).getText();
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r3, "(ui.view as TextView).text");
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x032d, code lost:
    
        if (r3.length() <= 0) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0331, code lost:
    
        r4 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0334, code lost:
    
        r0 = r3.getView();
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, "ui.view");
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x033f, code lost:
    
        if (r0.getBackground() == null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0341, code lost:
    
        r0 = r3.getView();
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, "ui.view");
        r4 = LIZJ(r0.getBackground());
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0354, code lost:
    
        if ((r23 instanceof com.lynx.tasm.behavior.ui.LynxFlattenUI) == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x035a, code lost:
    
        if (r23.getLynxBackground() == null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x035c, code lost:
    
        r0 = r23.getLynxBackground();
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, "ui.lynxBackground");
        r4 = LIZJ(r0.getDrawable());
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0374, code lost:
    
        throw new kotlin.TypeCastException("null cannot be cast to non-null type android.widget.ImageView");
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x037c, code lost:
    
        throw new kotlin.TypeCastException("null cannot be cast to non-null type android.widget.TextView");
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003f, code lost:
    
        if (r9.getScaleY() >= 0.01d) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00c8, code lost:
    
        if (((com.lynx.tasm.behavior.ui.LynxFlattenUI) r23).getAlpha() < 0.05d) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00e0, code lost:
    
        if (r23.getChildren().size() <= 0) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00e2, code lost:
    
        r0 = r23.getLynxBackground();
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, "ui.lynxBackground");
        r4 = LIZJ(r0.getDrawable());
        r22.LIZ(r26, r27, r28, r29, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00fb, code lost:
    
        if (r4 == 0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00fd, code lost:
    
        r3 = new X.C1907740zdR();
        r3.LIZ = r26;
        r3.LIZIZ = r28;
        r3.LIZJ = r27;
        r3.LIZLLL = r29;
        r3.LJ = r23.getClass().getName();
        r3.LJIIIZ = r4;
        X.C1907750zdS.LIZ(r21, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0119, code lost:
    
        r10 = r23.getChildren().size();
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0122, code lost:
    
        if (r4 >= r10) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0124, code lost:
    
        r17 = r23.getChildAt(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0128, code lost:
    
        if (r17 == null) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x012a, code lost:
    
        r3 = ((r24 + r17.getLeft()) - r23.getScrollX()) + ((int) r17.getTranslationX());
        r0 = ((r25 + r17.getTop()) - r23.getScrollY()) + ((int) r17.getTranslationY());
        r9 = (((r24 + r17.getLeft()) + r17.getWidth()) - r23.getScrollX()) + ((int) r17.getTranslationX());
        r8 = (((r25 + r17.getTop()) + r17.getHeight()) - r23.getScrollY()) + ((int) r17.getTranslationY());
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0178, code lost:
    
        if (r3 >= r28) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x017a, code lost:
    
        if (r0 >= r29) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x017c, code lost:
    
        if (r9 <= r26) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x017e, code lost:
    
        if (r8 <= r27) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0180, code lost:
    
        if (r3 >= r9) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0182, code lost:
    
        if (r0 >= r8) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0184, code lost:
    
        LIZLLL(r21, r22, r17, r3, r0, java.lang.Math.max(r26, r3), java.lang.Math.max(r27, r0), java.lang.Math.min(r28, r9), java.lang.Math.min(r29, r8));
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x019b, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x01a2, code lost:
    
        if ((r23 instanceof com.lynx.tasm.behavior.ui.text.UIText) == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x01a4, code lost:
    
        r0 = (com.lynx.tasm.behavior.ui.text.AndroidText) ((com.lynx.tasm.behavior.ui.LynxUI) r23).getView();
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, "ui.view");
        r3 = r0.getText();
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r3, "ui.view.text");
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x01bd, code lost:
    
        if (r3.length() <= 0) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x01bf, code lost:
    
        r4 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01cc, code lost:
    
        r3 = new X.C1907740zdR();
        r3.LIZ = r26;
        r3.LIZIZ = r28;
        r3.LIZJ = r27;
        r3.LIZLLL = r29;
        r3.LJ = r23.getClass().getName();
        r3.LJIIIZ = r4;
        X.C1907750zdS.LIZ(r21, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01e8, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01eb, code lost:
    
        if ((r23 instanceof com.lynx.tasm.behavior.ui.text.FlattenUIText) == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01ed, code lost:
    
        r3 = ((com.lynx.tasm.behavior.ui.text.FlattenUIText) r23).getText();
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r3, "ui.text");
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x01fd, code lost:
    
        if (r3.length() <= 0) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x020a, code lost:
    
        if ((r23 instanceof com.lynx.tasm.ui.image.UIImage) == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x020c, code lost:
    
        r14 = (com.lynx.tasm.behavior.ui.LynxUI) r23;
        r0 = (com.lynx.tasm.ui.image.FrescoImageView) r14.getView();
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, "ui.view");
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0220, code lost:
    
        if (android.text.TextUtils.isEmpty(r0.getSrc()) != false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0222, code lost:
    
        r9 = ((com.lynx.tasm.ui.image.FrescoImageView) ((com.lynx.tasm.ui.image.UIImage) r23).getView()).getClass().getDeclaredField("mSourceImageHeight");
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r9, "ui.view.javaClass.getDec…eld(\"mSourceImageHeight\")");
        r8 = ((com.lynx.tasm.ui.image.FrescoImageView) ((com.lynx.tasm.ui.image.UIImage) r23).getView()).getClass().getDeclaredField("mSourceImageWidth");
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r8, "ui.view.javaClass.getDec…ield(\"mSourceImageWidth\")");
        r9.setAccessible(true);
        r8.setAccessible(true);
        r0 = r9.get(((com.lynx.tasm.ui.image.UIImage) r23).getView());
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0265, code lost:
    
        if (r0 == null) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0267, code lost:
    
        r9 = ((java.lang.Integer) r0).intValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x026d, code lost:
    
        r0 = r8.get(((com.lynx.tasm.ui.image.UIImage) r23).getView());
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0278, code lost:
    
        if (r0 == null) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x027a, code lost:
    
        r4 = ((java.lang.Integer) r0).intValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0286, code lost:
    
        throw new kotlin.TypeCastException("null cannot be cast to non-null type kotlin.Int");
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x028c, code lost:
    
        throw new kotlin.TypeCastException("null cannot be cast to non-null type kotlin.Int");
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x028d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x028e, code lost:
    
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0290, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0291, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.b.a.mon.ly.bla.LynxViewChecker", "onCheckInner", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0294, code lost:
    
        if (r9 <= 0) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x029a, code lost:
    
        r0 = r14.getLynxBackground();
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, "ui.lynxBackground");
        r4 = LIZJ(r0.getDrawable());
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x02ad, code lost:
    
        if ((r23 instanceof com.lynx.tasm.ui.image.FlattenUIImage) == false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x02af, code lost:
    
        r4 = com.lynx.tasm.ui.image.FlattenUIImage.class.getDeclaredField("mSources");
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r4, "FlattenUIImage::class.ja…DeclaredField(\"mSources\")");
        r4.setAccessible(true);
        r0 = (java.lang.String) r4.get(r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x02c6, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x02c7, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.b.a.mon.ly.bla.LynxViewChecker", "onCheckInner", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x02f1, code lost:
    
        if ((r23 instanceof com.lynx.tasm.behavior.ui.LynxUI) == false) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x02f3, code lost:
    
        r3 = (com.lynx.tasm.behavior.ui.LynxUI) r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x02fc, code lost:
    
        if ((r3.getView() instanceof android.widget.ImageView) == false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x02fe, code lost:
    
        r0 = r3.getView();
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0302, code lost:
    
        if (r0 == null) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0304, code lost:
    
        r4 = LIZJ(((android.widget.ImageView) r0).getDrawable());
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0316, code lost:
    
        if ((r3.getView() instanceof android.widget.TextView) == false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0318, code lost:
    
        r0 = r3.getView();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(com.lynx.tasm.LynxView r21, X.C1907890zdg r22, com.lynx.tasm.behavior.ui.LynxBaseUI r23, int r24, int r25, int r26, int r27, int r28, int r29) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 893
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1907730zdQ.LIZLLL(com.lynx.tasm.LynxView, X.0zdg, com.lynx.tasm.behavior.ui.LynxBaseUI, int, int, int, int, int, int):void");
    }
}
