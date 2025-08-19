package com.bytedance.android.ecom.slice.ext.template.gecko;

import com.bytedance.android.ecom.arch.slice.render.ISlcTemplateCreateListener;
import com.bytedance.android.ecom.arch.slice.render.ISlcTemplateProvider;
import com.bytedance.android.ecom.arch.slice.render.SlcCreateViewInfo;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS974S0100000_37;

/* loaded from: classes53.dex */
public final class SlcDefaultTemplateProvider implements ISlcTemplateProvider {
    public final ISlcTemplateLoader LIZ;

    @Override // com.bytedance.android.ecom.arch.slice.render.ISlcTemplateProvider
    public final void release() {
        this.LIZ.release();
    }

    public SlcDefaultTemplateProvider(ISlcTemplateLoader iSlcTemplateLoader) {
        this.LIZ = iSlcTemplateLoader;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.ISlcTemplateProvider
    public final void loadTemplate(SlcCreateViewInfo slcCreateViewInfo, Map<String, ? extends Object> map, ISlcTemplateCreateListener iSlcTemplateCreateListener) {
        this.LIZ.LIZ(slcCreateViewInfo, map, new ALambdaS974S0100000_37(iSlcTemplateCreateListener, 1));
    }
}
