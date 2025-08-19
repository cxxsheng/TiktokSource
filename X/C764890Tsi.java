package X;

import com.ss.android.ugc.aweme.effect.SlideEffectDowngradeCategory;
import com.ss.android.ugc.aweme.property.EditPageSupportSlipGenericTemplateForMultiImage;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditPageSupportSlipGenericTemplateForMultiMaterials;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditPageSupportSlipGenericTemplateForSingleImage;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditPageSupportSlipGenericTemplateForSingleVideo;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Tsi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764890Tsi {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ() {
        if ((((Boolean) EditPageSupportSlipGenericTemplateForSingleImage.LIZ.getValue()).booleanValue() || ((Boolean) EditPageSupportSlipGenericTemplateForSingleVideo.LIZ.getValue()).booleanValue() || ((Boolean) EditPageSupportSlipGenericTemplateForMultiImage.LIZ.getValue()).booleanValue() || ((Boolean) EditPageSupportSlipGenericTemplateForMultiMaterials.LIZ.getValue()).booleanValue()) && !SlideEffectDowngradeCategory.LJFF) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ac  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZIZ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r4) {
        /*
            java.lang.String r0 = "creationData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            boolean r0 = com.ss.android.ugc.gamora.editor.effectsticker.ab.EditPageSupportSlipGenericTemplateForSingleImage.LIZ(r4)
            r3 = 0
            if (r0 != 0) goto L18
            boolean r0 = com.ss.android.ugc.gamora.editor.effectsticker.ab.EditPageSupportSlipGenericTemplateForSingleVideo.LIZ(r4)
            if (r0 != 0) goto L18
            boolean r0 = com.ss.android.ugc.gamora.editor.effectsticker.ab.EditPageSupportSlipGenericTemplateForMultiMaterials.LIZ(r4)
            if (r0 == 0) goto L96
        L18:
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLZLL(r4)
            if (r0 != 0) goto L96
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLLLZLLIL(r4)
            if (r0 != 0) goto L96
            com.ss.ugc.aweme.creative.LivePhotoDraftModel r0 = r4.getLivePhotoModel()
            boolean r0 = X.C0TWZ.LIZJ(r0)
            if (r0 != 0) goto L96
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r4.getEditorData()
            java.util.List r1 = r0.getPackData()
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto Lae
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lae
        L43:
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLJL(r4)
            if (r0 != 0) goto L96
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLLFF(r4)
            if (r0 != 0) goto L96
            com.ss.android.ugc.aweme.services.composer.common.Creation r0 = r4.getCreation()
            if (r0 == 0) goto Lac
            com.ss.ugc.aweme.EditorComposer r0 = r0.getInfiniEditor()
            if (r0 == 0) goto Lac
            com.ss.ugc.aweme.effect.EditorEffect r0 = r0.getEffect()
            if (r0 == 0) goto Lac
            java.lang.String r0 = r0.getEffectId()
        L65:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L96
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.effect.SlideEffectDowngradeCategory.LIZ
            boolean r0 = com.ss.android.ugc.aweme.effect.SlideEffectDowngradeCategory.LJFF
            if (r0 != 0) goto L96
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLLLJI(r4)
            if (r0 != 0) goto L96
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.z(r4)
            if (r0 != 0) goto L96
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLII(r4)
            if (r0 == 0) goto L95
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.FollowPixelSupportChangeTemplate.getEnable()
            if (r0 != 0) goto L95
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLLLIIL(r4)
            if (r0 != 0) goto L95
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.N(r4)
            if (r0 == 0) goto L96
        L95:
            r3 = 1
        L96:
            com.ss.android.ugc.aweme.log.ToolsLogBusiness$PixelPlastic r2 = com.ss.android.ugc.aweme.log.ToolsLogBusiness.PixelPlastic.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "EditPageSupportSlipGenericTemplate open "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1G59.LJIILIIL(r2, r0)
            return r3
        Lac:
            r0 = 0
            goto L65
        Lae:
            java.util.Iterator r1 = r1.iterator()
        Lb2:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L43
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r0
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt.LJJJJLL(r0)
            if (r0 == 0) goto Lb2
            goto L96
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C764890Tsi.LIZIZ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData):boolean");
    }
}
