package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.cut_reportor_interface.ICutReporter;
import com.ss.android.ugc.cut_ui.CutSource;
import com.ss.android.ugc.cut_ui_impl.core.TemplateService;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ebQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class BinderC1099250ebQ extends AbstractBinderC1099260ebR {
    public final Context b;
    public ICutReporter c;
    public final Map<String, TemplateService.TemplateSourceBinder> d;

    @Override // X.InterfaceC1099230ebO
    public final void LJIIZILJ(AbstractBinderC1112620ewz abstractBinderC1112620ewz) {
        this.c = abstractBinderC1112620ewz;
    }

    public BinderC1099250ebQ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
        this.d = new LinkedHashMap();
    }

    @Override // X.InterfaceC1099230ebO
    public final TemplateService.TemplateSourceBinder LLFII(CutSource cutSource, String str) {
        Intrinsics.checkNotNullParameter(cutSource, "cutSource");
        Map<String, TemplateService.TemplateSourceBinder> map = this.d;
        cutSource.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(cutSource.a);
        sb.append('|');
        sb.append(cutSource.b);
        TemplateService.TemplateSourceBinder templateSourceBinder = (TemplateService.TemplateSourceBinder) ((LinkedHashMap) map).get(StringBuilderCache.release(sb));
        if (templateSourceBinder == null) {
            TemplateService.TemplateSourceBinder templateSourceBinder2 = new TemplateService.TemplateSourceBinder(this.b, cutSource, str, this.c);
            Map<String, TemplateService.TemplateSourceBinder> map2 = this.d;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(cutSource.a);
            sb2.append('|');
            sb2.append(cutSource.b);
            map2.put(StringBuilderCache.release(sb2), templateSourceBinder2);
            return templateSourceBinder2;
        }
        return templateSourceBinder;
    }
}
