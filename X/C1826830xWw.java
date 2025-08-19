package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xWw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1826830xWw extends GenericEffectPanelModel {
    public final GenericTemplate LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1826830xWw) && Intrinsics.areEqual(this.LJIIIIZZ, ((C1826830xWw) obj).LJIIIIZZ);
    }

    public final int hashCode() {
        GenericTemplate genericTemplate = this.LJIIIIZZ;
        if (genericTemplate == null) {
            return 0;
        }
        return genericTemplate.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenericTemplateModel(template=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1826830xWw() {
        this(null);
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel
    public final boolean LIZ() {
        GenericTemplate genericTemplate;
        TaskStatus task;
        Effect effect = GenericEffectPanelModelKt.getEffect(this);
        if (effect == null || (genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect)) == null || (task = genericTemplate.getTask()) == null || !task.isRefreshState()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0041 A[PHI: r4 r5 r6 r7
      0x0041: PHI (r4v5 java.lang.String) = (r4v3 java.lang.String), (r4v6 java.lang.String) binds: [B:39:0x0072, B:19:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x0041: PHI (r5v4 java.lang.Integer) = (r5v2 java.lang.Integer), (r5v5 java.lang.Integer) binds: [B:39:0x0072, B:19:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x0041: PHI (r6v3 java.lang.String) = (r6v1 java.lang.String), (r6v4 java.lang.String) binds: [B:39:0x0072, B:19:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x0041: PHI (r7v2 java.lang.String) = (r7v0 java.lang.String), (r7v3 java.lang.String) binds: [B:39:0x0072, B:19:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0069 A[PHI: r4
      0x0069: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v8 java.lang.String) binds: [B:30:0x0066, B:8:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006d A[PHI: r4 r5
      0x006d: PHI (r4v2 java.lang.String) = (r4v1 java.lang.String), (r4v7 java.lang.String) binds: [B:33:0x006a, B:11:0x0021] A[DONT_GENERATE, DONT_INLINE]
      0x006d: PHI (r5v1 java.lang.Integer) = (r5v0 java.lang.Integer), (r5v6 java.lang.Integer) binds: [B:33:0x006a, B:11:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0071 A[PHI: r4 r5 r6
      0x0071: PHI (r4v3 java.lang.String) = (r4v2 java.lang.String), (r4v6 java.lang.String), (r4v6 java.lang.String), (r4v6 java.lang.String) binds: [B:36:0x006e, B:14:0x002b, B:16:0x0031, B:18:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x0071: PHI (r5v2 java.lang.Integer) = (r5v1 java.lang.Integer), (r5v5 java.lang.Integer), (r5v5 java.lang.Integer), (r5v5 java.lang.Integer) binds: [B:36:0x006e, B:14:0x002b, B:16:0x0031, B:18:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x0071: PHI (r6v1 java.lang.String) = (r6v0 java.lang.String), (r6v4 java.lang.String), (r6v4 java.lang.String), (r6v4 java.lang.String) binds: [B:36:0x006e, B:14:0x002b, B:16:0x0031, B:18:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1826830xWw(com.ss.android.ugc.aweme.sticker.template.GenericTemplate r11) {
        /*
            r10 = this;
            r3 = 0
            r8 = 0
            if (r11 == 0) goto L65
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = r11.getGenericTemplateModel()
            if (r0 == 0) goto L65
            java.lang.String r4 = r0.getTemplate_id()
        Le:
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = r11.getGenericTemplateModel()
            if (r0 == 0) goto L69
            long r1 = r0.getType()
            int r0 = (int) r1
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
        L1d:
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = r11.getGenericTemplateModel()
            if (r0 == 0) goto L6d
            java.lang.String r6 = r0.getTitle()
        L27:
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = r11.getGenericTemplateModel()
            if (r0 == 0) goto L71
            java.util.HashMap r1 = r0.getCover_map()
            if (r1 == 0) goto L71
            java.lang.String r0 = "cover"
            java.lang.Object r0 = r1.get(r0)
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateCover r0 = (com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateCover) r0
            if (r0 == 0) goto L71
            java.lang.String r7 = r0.getUrl()
        L41:
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = r11.getGenericTemplateModel()
            if (r0 == 0) goto L5b
            java.util.HashMap r1 = r0.getCover_map()
            if (r1 == 0) goto L5b
            java.lang.String r0 = "icon"
            java.lang.Object r0 = r1.get(r0)
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateCover r0 = (com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateCover) r0
            if (r0 == 0) goto L5b
            java.lang.String r8 = r0.getUrl()
        L5b:
            r9 = 1047661(0xffc6d, float:1.468086E-39)
            r2 = r10
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            r2.LJIIIIZZ = r11
            return
        L65:
            r4 = r3
            if (r11 == 0) goto L69
            goto Le
        L69:
            r5 = r3
            if (r11 == 0) goto L6d
            goto L1d
        L6d:
            r6 = r3
            if (r11 == 0) goto L71
            goto L27
        L71:
            r7 = r3
            if (r11 == 0) goto L5b
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1826830xWw.<init>(com.ss.android.ugc.aweme.sticker.template.GenericTemplate):void");
    }
}
