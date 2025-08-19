package com.bytedance.android.ecom.slice.ext.template.gecko.loader;

import X.C0CU8;
import X.C1896840zLr;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* loaded from: classes32.dex */
public final class SlcGeckoTemplatePageLoader$doCreateTemplateViews$$inlined$let$lambda$2 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ String $nameNotNull$inlined;
    public final /* synthetic */ Ref.IntRef $num$inlined;
    public final /* synthetic */ Map $preRenderFieldsMap$inlined;
    public final /* synthetic */ SlcRenderContext $renderContext$inlined;
    public final /* synthetic */ List $targetPreRenderFields;
    public final /* synthetic */ Ref.ObjectRef $templateResult$inlined;
    public final /* synthetic */ String $url$inlined;
    public final /* synthetic */ SlcGeckoTemplatePageLoader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlcGeckoTemplatePageLoader$doCreateTemplateViews$$inlined$let$lambda$2(List list, SlcGeckoTemplatePageLoader slcGeckoTemplatePageLoader, Ref.IntRef intRef, SlcRenderContext slcRenderContext, String str, String str2, Ref.ObjectRef objectRef, Map map) {
        super(0);
        this.$targetPreRenderFields = list;
        this.this$0 = slcGeckoTemplatePageLoader;
        this.$num$inlined = intRef;
        this.$renderContext$inlined = slcRenderContext;
        this.$nameNotNull$inlined = str;
        this.$url$inlined = str2;
        this.$templateResult$inlined = objectRef;
        this.$preRenderFieldsMap$inlined = map;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        if (!this.this$0.LIZLLL) {
            C0CU8 c0cu8 = this.this$0.LIZIZ;
            String str = this.$url$inlined;
            ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(this, 28);
            synchronized (c0cu8) {
                C1896840zLr c1896840zLr = c0cu8.LIZ.get(str);
                if (c1896840zLr != null) {
                    Iterator<SlcTemplateViewCacheItem> it = c1896840zLr.LIZ.iterator();
                    while (it.hasNext()) {
                        aLambdaS921S0100000_37.invoke(it.next());
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}
