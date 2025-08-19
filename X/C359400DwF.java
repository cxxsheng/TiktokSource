package X;

import com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0DwF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C359400DwF {
    public static final C359400DwF LIZLLL = new C359400DwF();
    public static final HashMap<String, Function1<SlcTemplateContext, BaseSlcViewManager<?>>> LIZ = new HashMap<>();
    public static final HashMap<String, BaseSlcPoolCreator> LIZIZ = MapsKt__MapsKt.hashMapOf(TuplesKt.to("Text", new BaseSlcPoolCreator() { // from class: X.0CTI
        @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
        public final boolean canPreCreate() {
            return true;
        }

        @Override // com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
        public final String getElementType() {
            return "Text";
        }

        @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
        public final int poolSize() {
            return 50;
        }

        @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
        public final float threshold() {
            return 0.2f;
        }
    }), TuplesKt.to("Image", new BaseSlcPoolCreator() { // from class: X.0CTH
        @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
        public final boolean canPreCreate() {
            return true;
        }

        @Override // com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
        public final String getElementType() {
            return "Image";
        }

        @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
        public final int poolSize() {
            return 20;
        }

        @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
        public final float threshold() {
            return 0.2f;
        }
    }), TuplesKt.to("View", new BaseSlcPoolCreator() { // from class: X.0CTG
        @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
        public final boolean canPreCreate() {
            return true;
        }

        @Override // com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
        public final String getElementType() {
            return "View";
        }

        @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
        public final int poolSize() {
            return 50;
        }

        @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
        public final float threshold() {
            return 0.2f;
        }
    }));
    public static final HashMap<String, HashMap<String, BaseSlcPoolCreator>> LIZJ = new HashMap<>();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0007  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager LIZ(final com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext r3, java.lang.String r4) {
        /*
            int r0 = r4.hashCode()
            switch(r0) {
                case -1873236506: goto Ld8;
                case -1823812883: goto Lc9;
                case -1334240144: goto Lba;
                case -1052092231: goto Lab;
                case 2368702: goto L9d;
                case 2603341: goto L8f;
                case 2666181: goto L81;
                case 70760763: goto L63;
                case 945911421: goto L55;
                case 1032891970: goto L37;
                default: goto L7;
            }
        L7:
            com.bytedance.android.ecom.arch.slice.render.SliceRender r0 = com.bytedance.android.ecom.arch.slice.render.SliceRender.INSTANCE
            com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig r0 = r0.getConfig()
            if (r0 == 0) goto L15
            com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager r2 = r0.createViewManager(r4, r3)
            if (r2 != 0) goto L2c
        L15:
            java.util.HashMap<java.lang.String, kotlin.jvm.functions.Function1<com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager<?>>> r0 = X.C359400DwF.LIZ
            java.lang.Object r0 = r0.get(r4)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            if (r0 == 0) goto L27
            java.lang.Object r2 = r0.invoke(r3)
            com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager r2 = (com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager) r2
            if (r2 != 0) goto L2c
        L27:
            X.0DwJ r2 = new X.0DwJ
            r2.<init>(r3)
        L2c:
            android.view.View r1 = r2.getView()
            r0 = 2131395449(0x7f0a8379, float:1.841161E38)
            r1.setTag(r0, r2)
            return r2
        L37:
            java.lang.String r0 = "BackdropBlurView"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L7
            com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext r0 = r3.getRenderContext()
            boolean r0 = r0.getEnableBlurView$slice_render_release()
            if (r0 == 0) goto L4f
            com.bytedance.android.ecom.arch.slice.render.elements.blurview.SlcBackdropBlurElementViewManager r2 = new com.bytedance.android.ecom.arch.slice.render.elements.blurview.SlcBackdropBlurElementViewManager
            r2.<init>(r3)
            goto L2c
        L4f:
            com.bytedance.android.ecom.arch.slice.render.elements.flexbox.SlcFlexElementViewManager r2 = new com.bytedance.android.ecom.arch.slice.render.elements.flexbox.SlcFlexElementViewManager
            r2.<init>(r3)
            goto L2c
        L55:
            java.lang.String r0 = "TextInput"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L7
            com.bytedance.android.ecom.arch.slice.render.elements.input.SlcInputElementViewManager r2 = new com.bytedance.android.ecom.arch.slice.render.elements.input.SlcInputElementViewManager
            r2.<init>(r3)
            goto L2c
        L63:
            java.lang.String r0 = "Image"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L7
            com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext r0 = r3.getRenderContext()
            boolean r0 = r0.getEnableImageOpt()
            if (r0 == 0) goto L7b
            X.0z36 r2 = new X.0z36
            r2.<init>(r3)
            goto L2c
        L7b:
            X.0z37 r2 = new X.0z37
            r2.<init>(r3)
            goto L2c
        L81:
            java.lang.String r0 = "View"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L7
            com.bytedance.android.ecom.arch.slice.render.elements.flexbox.SlcFlexElementViewManager r2 = new com.bytedance.android.ecom.arch.slice.render.elements.flexbox.SlcFlexElementViewManager
            r2.<init>(r3)
            goto L2c
        L8f:
            java.lang.String r0 = "Text"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L7
            com.bytedance.android.ecom.arch.slice.render.elements.text.SlcTextElementViewManager r2 = new com.bytedance.android.ecom.arch.slice.render.elements.text.SlcTextElementViewManager
            r2.<init>(r3)
            goto L2c
        L9d:
            java.lang.String r0 = "List"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L7
            X.0DwU r2 = new X.0DwU
            r2.<init>(r3)
            goto L2c
        Lab:
            java.lang.String r0 = "XCountdown"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L7
            X.0zKH r2 = new X.0zKH
            r2.<init>(r3)
            goto L2c
        Lba:
            java.lang.String r0 = "XFlowLayout"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L7
            X.0DwT r2 = new X.0DwT
            r2.<init>(r3)
            goto L2c
        Lc9:
            java.lang.String r0 = "Scroll"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L7
            com.bytedance.android.ecom.arch.slice.render.elements.scroll.SlcScrollElementViewManager r2 = new com.bytedance.android.ecom.arch.slice.render.elements.scroll.SlcScrollElementViewManager
            r2.<init>(r3)
            goto L2c
        Ld8:
            java.lang.String r0 = "ScrollBar"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L7
            X.0E3h r2 = new X.0E3h
            r2.<init>(r3)
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C359400DwF.LIZ(com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext, java.lang.String):com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager");
    }
}
