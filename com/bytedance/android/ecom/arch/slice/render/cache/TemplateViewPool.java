package com.bytedance.android.ecom.arch.slice.render.cache;

import X.C1896220zKr;
import X.C1896270zKw;
import X.C359400DwF;
import android.os.MessageQueue;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes32.dex */
public final class TemplateViewPool {
    public static final /* synthetic */ KProperty[] LJFF;
    public boolean LIZ;
    public boolean LIZIZ;
    public final HashMap<String, C1896270zKw> LIZJ = new HashMap<>();
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS868S0100000_37(this, 8));
    public final SlcRenderContext LJ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TemplateViewPool.class), "mIdleHandler", "getMIdleHandler()Lcom/bytedance/android/ecom/arch/slice/render/cache/SlcViewPoolIdleHandler;");
        Reflection.property1(propertyReference1Impl);
        LJFF = new KProperty[]{propertyReference1Impl};
    }

    public final void LIZ() {
        this.LIZJ.clear();
        MessageQueue queue = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().getQueue();
        Lazy lazy = this.LIZLLL;
        KProperty[] kPropertyArr = LJFF;
        queue.removeIdleHandler((C1896220zKr) lazy.getValue());
        this.LIZIZ = false;
        this.LIZ = false;
    }

    public final void LIZJ() {
        if (!this.LIZ) {
            this.LIZ = true;
            C359400DwF c359400DwF = C359400DwF.LIZLLL;
            String biz = this.LJ.getBiz();
            c359400DwF.getClass();
            HashMap<String, BaseSlcPoolCreator> map = C359400DwF.LIZJ.get(biz);
            HashMap map2 = new HashMap(C359400DwF.LIZIZ);
            if (map != null) {
                map2.putAll(map);
            }
            for (BaseSlcPoolCreator baseSlcPoolCreator : map2.values()) {
                C1896270zKw c1896270zKwLIZIZ = LIZIZ(baseSlcPoolCreator.getElementType(), baseSlcPoolCreator);
                SlcTemplateContext emptyTemplateContext$slice_render_release = this.LJ.getEmptyTemplateContext$slice_render_release();
                if (baseSlcPoolCreator.canPreCreate() && c1896270zKwLIZIZ.LIZIZ.size() < c1896270zKwLIZIZ.LIZLLL && !c1896270zKwLIZIZ.LIZJ) {
                    c1896270zKwLIZIZ.LIZJ = true;
                    emptyTemplateContext$slice_render_release.getRenderContext().postOnBgSingleExecutor$slice_render_release(new DefaultViewManagerPool$fillElementPool$1(c1896270zKwLIZIZ, emptyTemplateContext$slice_render_release));
                }
            }
            if (!this.LIZIZ) {
                this.LIZIZ = true;
                MessageQueue queue = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().getQueue();
                Lazy lazy = this.LIZLLL;
                KProperty[] kPropertyArr = LJFF;
                queue.removeIdleHandler((C1896220zKr) lazy.getValue());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().getQueue().addIdleHandler((C1896220zKr) this.LIZLLL.getValue());
            }
        }
    }

    public TemplateViewPool(SlcRenderContext slcRenderContext) {
        this.LJ = slcRenderContext;
    }

    public final C1896270zKw LIZIZ(String str, BaseSlcPoolCreator baseSlcPoolCreator) {
        SlcDebug.assertMainThread();
        C1896270zKw c1896270zKw = this.LIZJ.get(str);
        if (c1896270zKw == null) {
            C1896270zKw c1896270zKw2 = new C1896270zKw(baseSlcPoolCreator.poolSize(), str);
            this.LIZJ.put(str, c1896270zKw2);
            return c1896270zKw2;
        }
        return c1896270zKw;
    }
}
