package X;

import android.content.Context;
import com.bytedance.android.ec.yata.view.render.delegate.SliceYaTaRenderDelegate$actionHandler$1;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprCacheManager;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprContext;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.slice.ext.template.gecko.ISlcTemplateLoader;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcDefaultTemplateProvider;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0zLv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1896880zLv extends SlcRenderContext {
    public static final /* synthetic */ KProperty[] LIZJ;
    public final Lazy LIZ;
    public final InterfaceC1896900zLx LIZIZ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C1896880zLv.class), "templateLoader", "getTemplateLoader()Lcom/bytedance/android/ecom/slice/ext/template/gecko/ISlcTemplateLoader;");
        Reflection.property1(propertyReference1Impl);
        LIZJ = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext
    public final void destroy() {
        super.destroy();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1896880zLv(Context context, C1896890zLw c1896890zLw, SliceYaTaRenderDelegate$actionHandler$1 sliceYaTaRenderDelegate$actionHandler$1, String str) {
        SlcExprCacheManager exprCache = c1896890zLw.LIZ.LIZIZ.getExprCache();
        super(context, str, new SlcExprContext(exprCache == null ? new SlcExprCacheManager(1000) : exprCache));
        this.LIZIZ = c1896890zLw;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS868S0100000_37(this, 27));
        this.LIZ = lazy;
        KProperty[] kPropertyArr = LIZJ;
        setTemplateProvider(new SlcDefaultTemplateProvider((ISlcTemplateLoader) lazy.getValue()));
    }
}
