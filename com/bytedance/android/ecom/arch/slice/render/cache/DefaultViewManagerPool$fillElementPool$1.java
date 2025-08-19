package com.bytedance.android.ecom.arch.slice.render.cache;

import X.C1896270zKw;
import X.C359400DwF;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes32.dex */
public final class DefaultViewManagerPool$fillElementPool$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ SlcTemplateContext $context;
    public final /* synthetic */ C1896270zKw this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultViewManagerPool$fillElementPool$1(C1896270zKw c1896270zKw, SlcTemplateContext slcTemplateContext) {
        super(0);
        this.this$0 = c1896270zKw;
        this.$context = slcTemplateContext;
    }

    /* JADX WARN: Finally extract failed */
    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        try {
            int i = this.this$0.LIZLLL;
            ArrayList<BaseSlcViewManager<?>> arrayList = new ArrayList<>(i);
            for (int i2 = 0; i2 < i; i2++) {
                C359400DwF c359400DwF = C359400DwF.LIZLLL;
                SlcTemplateContext slcTemplateContext = this.$context;
                String str = this.this$0.LJ;
                c359400DwF.getClass();
                arrayList.add(C359400DwF.LIZ(slcTemplateContext, str));
            }
            this.this$0.LIZIZ = arrayList;
            this.this$0.LIZJ = false;
        } finally {
            try {
                this.this$0.LIZJ = false;
                return Unit.INSTANCE;
            } catch (Throwable th) {
            }
        }
        this.this$0.LIZJ = false;
        return Unit.INSTANCE;
    }
}
