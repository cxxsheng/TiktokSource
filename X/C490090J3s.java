package X;

import android.app.Activity;
import android.content.MutableContextWrapper;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ability.GlobalPropsHelper;
import com.bytedance.android.anniex.api.AnnieXApiKt;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.bdp.app.miniapp.anniex.AnnieContainerContextService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.prefetchv2.PrefetchV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.TemplateData;
import com.tt.miniapp.page.MiniAppViewService;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0J3s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C490090J3s {
    public final BdpAppContext LIZ;
    public final AnnieXLynxModel LIZIZ;
    public final C894320Yvz LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public final MutableContextWrapper LJFF;
    public boolean LJI;
    public final AnnieXLynxView LJII;
    public final String LJIIIIZZ;
    public final ContextProviderFactory LJIIIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ() {
        this.LJ = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load lynx model with Activity Context: ");
        sb.append(this.LJFF.getBaseContext() instanceof Activity);
        BdpLogger.i("BdpAnnieLynxView", StringBuilderCache.release(sb));
        if (this.LIZLLL || !this.LJI) {
            return;
        }
        AnnieXLynxView annieXLynxView = this.LJII;
        AnnieXLynxModel annieXLynxModel = this.LIZIZ;
        TemplateData templateDataEmpty = TemplateData.empty();
        templateDataEmpty.markConcurrent();
        TemplateData globalProps = this.LIZIZ.getGlobalProps();
        Map<Object, Object> map = null;
        if (globalProps != null) {
            map = globalProps.toMap();
        }
        if ((map instanceof Map) && map != null) {
            templateDataEmpty.updateData(map);
        }
        templateDataEmpty.updateData(PrefetchV2.INSTANCE.getPrefetchData(this.LIZIZ.getOriginalUri()));
        annieXLynxView.load(AnnieXLynxModel.copy$default(annieXLynxModel, null, null, null, templateDataEmpty, null, null, null, null, null, false, false, null, null, false, null, 32759, null), this.LJIIIZ, this.LIZJ);
        this.LIZLLL = true;
    }

    public final void LIZ(final Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LJFF.setBaseContext(activity);
        this.LJI = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()).getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0J3t
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                try {
                    try {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Map<String, Object> pageGlobalPropsByActivity = GlobalPropsHelper.INSTANCE.getPageGlobalPropsByActivity(activity);
                        if (pageGlobalPropsByActivity != null) {
                            for (Map.Entry<String, Object> entry : pageGlobalPropsByActivity.entrySet()) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        if (!linkedHashMap.isEmpty()) {
                            this.LJII.updateGlobalProps(linkedHashMap);
                        }
                        if (DebugUtil.DEBUG) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("updateGlobalProps ");
                            sb.append(linkedHashMap);
                            BdpLogger.d("BdpAnnieLynxView", StringBuilderCache.release(sb));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.ann1.ren1.BdpAnnieXLynxView$updateActivityGlobalProps$1", "onGlobalLayout", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("BdpAnnieLynxView", e);
                    }
                } finally {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()).getViewTreeObserver(), this);
                }
            }
        });
    }

    public C490090J3s(BdpAppContext appContext, AnnieXLynxModel model, C894320Yvz annieXLifeCycle) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(annieXLifeCycle, "annieXLifeCycle");
        this.LIZ = appContext;
        this.LIZIZ = model;
        this.LIZJ = annieXLifeCycle;
        this.LJFF = new MutableContextWrapper(appContext.getApplicationContext());
        AnnieXLynxView annieXLynxViewCreateLynxView = AnnieXApiKt.createLynxView(AnnieX.INSTANCE, this.LJFF, this.LIZIZ);
        annieXLynxViewCreateLynxView.LJJIFFI(new C0J40(appContext));
        this.LJII = annieXLynxViewCreateLynxView;
        this.LJIIIIZZ = model.getSessionId();
        this.LJIIIZ = new ContextProviderFactory();
        ((AnnieContainerContextService) appContext.getService(AnnieContainerContextService.class)).registerLynxView(this);
        MiniAppViewService miniAppViewService = (MiniAppViewService) appContext.getService(MiniAppViewService.class);
        Activity bindActivity = miniAppViewService.getBindActivity();
        if (bindActivity != null) {
            BdpLogger.i("BdpAnnieLynxView", "get current Activity");
            LIZ(bindActivity);
        } else {
            miniAppViewService.registerOnBindActivityListener(new MiniAppViewService.ActivityBindListener() { // from class: X.0J3x
                @Override // com.tt.miniapp.page.MiniAppViewService.ActivityBindListener
                public final void onBindActivity(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    BdpLogger.i("BdpAnnieLynxView", "onActivityCreate listener");
                    this.LIZ.LIZ(activity);
                    C490090J3s c490090J3s = this.LIZ;
                    if (c490090J3s.LJ) {
                        c490090J3s.LIZIZ();
                    }
                }
            });
        }
    }
}
