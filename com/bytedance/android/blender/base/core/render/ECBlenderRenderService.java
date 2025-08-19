package com.bytedance.android.blender.base.core.render;

import X.AbstractC618110O6c;
import X.C029E;
import X.C1EGO;
import X.C1EGP;
import X.C2296041EnH;
import X.InterfaceC1899400zPz;
import X.InterfaceC1899420zQ1;
import android.content.Context;
import android.view.View;
import com.bytedance.android.blender.base.core.util.Logger;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprCacheManager;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprContext;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateInfo;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.elements.SlcElementContainer;
import com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ECBlenderRenderService extends C029E implements InterfaceC1899420zQ1 {
    public final WeakReference<C1EGP> LIZIZ;
    public SlcRenderContext LIZJ;
    public Context LIZLLL;
    public SlcTemplateViewInfo LJ;
    public final Map<String, SlcElementContainer> LJFF;
    public final Lazy LJI;

    @Override // X.InterfaceC1899420zQ1
    public final SlcRenderContext LIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1899420zQ1
    public final SlcTemplateViewInfo LJIIJJI() {
        return this.LJ;
    }

    @Override // X.InterfaceC1899420zQ1
    public final Map<String, SlcElementContainer> LJJJJZI() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1899420zQ1
    public final void destroy() {
        destory();
        ((LinkedHashMap) this.LJFF).clear();
        this.LIZLLL = null;
        SlcRenderContext slcRenderContext = this.LIZJ;
        if (slcRenderContext != null) {
            slcRenderContext.destroy();
        }
    }

    @Override // X.InterfaceC1899420zQ1
    public final View LJIJ() {
        View contentView;
        try {
            SlcElementContainer slcElementContainer = (SlcElementContainer) ((LinkedHashMap) this.LJFF).get("takeout_shop_live");
            if (slcElementContainer != null) {
                contentView = slcElementContainer.getContentView();
            } else {
                contentView = null;
            }
            if (!(contentView instanceof View)) {
                return null;
            }
            return contentView;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.ren.ecb1", "finvbk", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZIZ("[block][engine] sync render error", th);
            return null;
        }
    }

    @Override // X.InterfaceC1899420zQ1
    public final void LJIIZILJ() {
        SlcTemplateInfo slcTemplateInfoLJJJJJ;
        InterfaceC1899400zPz interfaceC1899400zPz;
        try {
            Logger.LJ("[block][engine] create template view info start", "CreateTemplateViewInfoStart");
            if (this.LIZLLL != null && this.LIZJ != null) {
                C1EGP c1egp = this.LIZIZ.get();
                String str = null;
                if (c1egp != null && (interfaceC1899400zPz = (InterfaceC1899400zPz) c1egp.getService(InterfaceC1899400zPz.class)) != null) {
                    slcTemplateInfoLJJJJJ = interfaceC1899400zPz.LJJJJJ();
                } else {
                    slcTemplateInfoLJJJJJ = null;
                }
                Gson gson = (Gson) this.LJI.getValue();
                if (slcTemplateInfoLJJJJJ != null) {
                    str = slcTemplateInfoLJJJJJ.LJI;
                }
                SlcElement slcElement = (SlcElement) gson.fromJson(str, SlcElement.class);
                if (slcElement != null) {
                    SliceRender sliceRender = SliceRender.INSTANCE;
                    SlcRenderContext slcRenderContext = this.LIZJ;
                    if (slcRenderContext == null) {
                        return;
                    }
                    sliceRender.getClass();
                    this.LJ = SliceRender.LIZIZ(slcRenderContext, slcElement, slcTemplateInfoLJJJJJ);
                }
                Logger.LJ("[block][engine] create template view info end", "CreateTemplateViewInfoEnd");
                return;
            }
            Logger.LJ("[block][engine] create template view info, context null", "CreateTemplateViewInfoFail");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.ren.ecb1", "ctemvi", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZIZ("[block][engine] sync render error", th);
        }
    }

    @Override // X.InterfaceC1899420zQ1
    public final View LJJII() {
        C1EGO c1ego;
        try {
            Logger.LJ("[block][engine] render dsl start", "RenderDslStart");
            if (this.LIZLLL == null) {
                Logger.LJ("[block][engine] render dsl, context null", "RenderDslFail");
                return null;
            }
            C1EGP c1egp = this.LIZIZ.get();
            if (c1egp != null) {
                c1ego = (C1EGO) c1egp.getService(C1EGO.class);
            } else {
                c1ego = null;
            }
            SlcTemplateViewInfo slcTemplateViewInfo = this.LJ;
            if (slcTemplateViewInfo != null) {
                slcTemplateViewInfo.bindData(MapsKt__MapsKt.emptyMap(), null);
            }
            if (c1ego != null) {
                c1ego.LJFF();
            }
            if (c1ego != null) {
                c1ego.LJJIII();
            }
            Logger.LJ("[block][engine] render dsl, context null", "RenderDslEnd");
            SlcTemplateViewInfo slcTemplateViewInfo2 = this.LJ;
            if (slcTemplateViewInfo2 == null) {
                return null;
            }
            return slcTemplateViewInfo2.getView();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.ren.ecb1", "createBlenderView", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZIZ("[block][engine] sync render error", th);
            return null;
        }
    }

    @Override // X.InterfaceC1899420zQ1
    public final void LJJJI() {
        try {
            Context context = this.LIZLLL;
            if (context != null) {
                float fLJ = C2296041EnH.LJ(context);
                float fLIZIZ = C2296041EnH.LIZIZ(context);
                float f = r1.widthPixels / C2296041EnH.LIZJ(context).density;
                SlcRenderContext slcRenderContext = this.LIZJ;
                if (slcRenderContext != null) {
                    slcRenderContext.setCustomGlobalProps(MapsKt__MapsKt.mapOf(TuplesKt.to("screen_height", Float.valueOf(fLIZIZ)), TuplesKt.to("screen_width", Float.valueOf(f)), TuplesKt.to("status_bar_height", Float.valueOf(fLJ))));
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.ren.ecb1", "secusglpro7", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZIZ("[block][engine] sync render error", th);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECBlenderRenderService(WeakReference<C1EGP> blenderContext) {
        super(blenderContext);
        Intrinsics.checkNotNullParameter(blenderContext, "blenderContext");
        this.LIZIZ = blenderContext;
        this.LJFF = new LinkedHashMap();
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(4));
    }

    @Override // X.InterfaceC1899420zQ1
    public final void LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Logger.LJ("[block][engine]init render service", "InitRenderContext");
            this.LIZLLL = context;
            Context context2 = this.LIZLLL;
            Intrinsics.checkNotNull(context2);
            this.LIZJ = new SlcRenderContext(context2, "BlenderRenderDelegate", new SlcExprContext(new SlcExprCacheManager(1000)));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.ren.ecb1", "inrencon5", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZIZ("[block][engine] sync render error", th);
        }
    }

    @Override // X.InterfaceC1899420zQ1
    public final <T extends View> AbstractC618110O6c<T> LJJJLZIJ(String key) {
        ISlcViewManager slcViewManager;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            SlcElementContainer slcElementContainer = (SlcElementContainer) ((LinkedHashMap) this.LJFF).get(key);
            if (slcElementContainer == null || (slcViewManager = SlcViewExtensionsKt.getSlcViewManager(slcElementContainer)) == null || !(slcViewManager instanceof AbstractC618110O6c)) {
                return null;
            }
            return (AbstractC618110O6c) slcViewManager;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.ren.ecb1", "finvmanbk", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZIZ("[block][engine] sync render error", th);
        }
        return null;
    }

    @Override // X.InterfaceC1899420zQ1
    public final void LJJL(String key, SlcElementContainer view) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(view, "view");
        Map<String, SlcElementContainer> map = this.LJFF;
        if (map != null) {
            map.put(key, view);
        }
    }
}
