package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.ISlcTemplateCreateListener;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateCreateResult;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.elements.xelements.ectag.SlcECTagElementViewManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS164S1200000_37;

/* renamed from: X.0zKo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1896190zKo implements ISlcTemplateCreateListener {
    public final WeakReference<SlcECTagElementViewManager> LIZ;
    public boolean LIZIZ = false;

    public C1896190zKo(WeakReference weakReference) {
        this.LIZ = weakReference;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.ISlcTemplateCreateListener
    public final void notifyTemplateCreate(SlcTemplateCreateResult slcTemplateCreateResult) {
        SlcECTagElementViewManager slcECTagElementViewManager;
        SlcElement slcElement;
        Integer numValueOf;
        Integer numValueOf2;
        boolean z;
        boolean z2;
        BaseSlcViewManager<?> baseSlcViewManager;
        if (!this.LIZIZ && (slcECTagElementViewManager = this.LIZ.get()) != null) {
            if (slcTemplateCreateResult != null) {
                slcElement = slcTemplateCreateResult.LIZIZ;
            } else {
                slcElement = null;
            }
            if (slcElement != null) {
                SlcElement slcElement2 = slcTemplateCreateResult.LIZIZ;
                slcECTagElementViewManager.L4 = false;
                slcECTagElementViewManager.I4 = null;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(slcECTagElementViewManager.getView());
                int childCount = slcECTagElementViewManager.f.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    slcECTagElementViewManager.f.removeChildAt(i);
                }
                if (slcECTagElementViewManager.f.getChildCount() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                SlcDebug.LIZ(z, null, null);
                if (slcECTagElementViewManager.f.getChildCount() == slcECTagElementViewManager.getView().getChildCount()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                SlcDebug.LIZ(z2, null, null);
                BaseSlcViewManager<?> baseSlcViewManagerCreateByType = slcECTagElementViewManager.LJIJ().createByType(slcElement2.getType(), true);
                slcECTagElementViewManager.f.setMeasureFunction(null);
                slcECTagElementViewManager.f.addChildAt(baseSlcViewManagerCreateByType.f, 0);
                slcECTagElementViewManager.getView().addView(baseSlcViewManagerCreateByType.getView(), 0);
                baseSlcViewManagerCreateByType.initView$slice_render_release(slcElement2);
                slcECTagElementViewManager.I4 = baseSlcViewManagerCreateByType;
                slcECTagElementViewManager.L4 = true;
                SlcDebug.LIZ(true, null, null);
                Map<String, ? extends Object> map = slcECTagElementViewManager.J4;
                if (map != null && (baseSlcViewManager = slcECTagElementViewManager.I4) != null) {
                    baseSlcViewManager.bindData(map);
                    return;
                }
                return;
            }
            SlcECTagElementViewManager slcECTagElementViewManager2 = this.LIZ.get();
            if (slcECTagElementViewManager2 != null) {
                SlcTemplateContext slcTemplateContextLJIJ = slcECTagElementViewManager2.LJIJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fail to create ECTag,scene:");
                sb.append(slcECTagElementViewManager2.O4);
                sb.append(",position:");
                sb.append(slcECTagElementViewManager2.P4);
                sb.append(",geckoErrorCode:");
                if (slcTemplateCreateResult != null) {
                    numValueOf = Integer.valueOf(slcTemplateCreateResult.LJ);
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                String strRelease = StringBuilderCache.release(sb);
                slcTemplateContextLJIJ.getRenderContext().postOnLogThread$slice_render_release(new ALambdaS164S1200000_37(strRelease, slcTemplateCreateResult, slcTemplateContextLJIJ, 1));
                if (slcTemplateCreateResult != null) {
                    numValueOf2 = Integer.valueOf(slcTemplateCreateResult.LJ);
                } else {
                    numValueOf2 = null;
                }
                C1896230zKs.LIZ(new C1896230zKs("RENDER_ERROR", "create_ectag_error", strRelease, null, numValueOf2, null, 40), slcTemplateContextLJIJ, null, false, 6);
            }
        }
    }
}
