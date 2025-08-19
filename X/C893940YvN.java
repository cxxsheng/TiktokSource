package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.TemplateBundle;
import com.ss.android.ugc.aweme.search.optimize.ab.SearchLynxEnvReuseExp;
import com.ss.android.ugc.aweme.search.optimize.ab.SearchLynxTemplatePreloadEnableExp;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YvN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C893940YvN extends ViewModel {
    public static final /* synthetic */ int c = 0;
    public final ConcurrentHashMap<String, TemplateBundle> a = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, TemplateBundle> b = new ConcurrentHashMap<>();

    public final TemplateBundle Yk1(String str, String str2) {
        TemplateBundle templateBundle;
        int iHashCode;
        TemplateBundle templateBundle2;
        Boolean boolValueOf = null;
        if (str == null) {
            return null;
        }
        if (!SearchLynxTemplatePreloadEnableExp.LIZ(str2) || (templateBundle = this.a.get(str)) == null) {
            templateBundle = null;
        }
        if (SearchLynxEnvReuseExp.LIZ(str2) && (templateBundle2 = this.b.get(str)) != null) {
            templateBundle = templateBundle2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("schema: ");
        sb.append(str);
        sb.append(", hasCache is ");
        if (templateBundle != null) {
            iHashCode = templateBundle.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append(", hasTree is ");
        if (templateBundle != null) {
            boolValueOf = Boolean.valueOf(templateBundle.isElementBundleValid());
        }
        sb.append(boolValueOf);
        StringBuilderCache.release(sb);
        return templateBundle;
    }

    public final void Zk1(TemplateBundle templateBundle, String schema, String str) {
        int iHashCode;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(templateBundle, "templateBundle");
        if (!SearchLynxTemplatePreloadEnableExp.LIZ(str)) {
            return;
        }
        TemplateBundle templateBundle2 = this.a.get(schema);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePreloadCache, schema is ");
        sb.append(schema);
        sb.append(", originTemplateBundle hashCode: ");
        if (templateBundle2 != null) {
            iHashCode = templateBundle2.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append("， hasTree is ");
        if (templateBundle2 != null) {
            boolValueOf = Boolean.valueOf(templateBundle2.isElementBundleValid());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(", newTemplateBundle hashCode: ");
        sb.append(templateBundle.hashCode());
        sb.append("， hasTree is ");
        sb.append(templateBundle.isElementBundleValid());
        StringBuilderCache.release(sb);
        if (templateBundle2 != null && templateBundle2.isValid() && templateBundle2.isElementBundleValid()) {
            return;
        }
        this.a.put(schema, templateBundle);
    }
}
