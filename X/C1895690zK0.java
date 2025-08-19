package X;

import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0zK0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1895690zK0 {
    public static boolean LIZ(ISlcViewManager iSlcViewManager) {
        boolean z;
        SlcTemplateContext templateContext = iSlcViewManager.getTemplateContext();
        String uniqueNodeId = templateContext.getUniqueNodeId();
        if (uniqueNodeId != null && uniqueNodeId.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("模版:");
            sb.append(templateContext.getTemplateName());
            sb.append(",带有动画需要bindData传入uniqueNodeId");
            C1896230zKs.LIZ(new C1896230zKs("PARAMS_INVALID", "animation_missing_params", StringBuilderCache.release(sb), null, null, null, 56), templateContext, null, false, 6);
            return false;
        }
        String key = iSlcViewManager.getKey();
        if (key != null && key.length() != 0) {
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("模版:");
        sb2.append(templateContext.getTemplateName());
        sb2.append(",带有动画的element需要配置slice-key");
        C1896230zKs.LIZ(new C1896230zKs("PARAMS_INVALID", "animation_missing_params", StringBuilderCache.release(sb2), null, null, null, 56), templateContext, null, false, 6);
        return false;
    }

    public static String LIZIZ(ISlcViewManager iSlcViewManager, String str) {
        String uniqueNodeId = iSlcViewManager.getTemplateContext().getUniqueNodeId();
        String key = iSlcViewManager.getKey();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(uniqueNodeId);
        sb.append('_');
        sb.append(key);
        sb.append('_');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
