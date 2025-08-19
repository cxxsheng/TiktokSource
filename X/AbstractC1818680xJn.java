package X;

import X.AbstractC1394320mHL;
import X.C0GDR;
import X.C1395550mJK;
import X.C1812490x9o;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.xferrari.effect.impl.XRBaseStickerPanel$effectPanelInterface$2;
import com.bytedance.android.xferrari.effect.impl.XRBaseStickerPanel$xrAppEnvApi$2;
import com.bytedance.android.xr.business.effect.data.XrEffectResourceManager;
import com.bytedance.android.xr.fusion.XrAvCallActivity;
import com.bytedance.android.xr.impl.env.XrAppEnvImpl;
import com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi;
import com.bytedance.android.xr.xrsdk_api.business.IRtcEffectPanelInterface;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.StickerTagChangeData;
import com.ss.android.ugc.aweme.sticker.presenter.BaseStickerModule;
import com.ss.android.ugc.aweme.sticker.presenter.DefaultStickerDataManager;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xJn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1818680xJn implements InterfaceC1815970xFQ, ByteXGenericLifecycleObserver {
    public final AppCompatActivity a;
    public final String b;
    public final FrameLayout c;
    public final C1813090xAm d;
    public final Lazy e;
    public final Lazy f;
    public final List<InterfaceC1814260xCf> g;
    public DefaultStickerDataManager h;
    public C1825270xUQ i;
    public C0RV4 j;
    public C1370200leR k;
    public BaseStickerModule l;

    /* renamed from: m, reason: collision with root package name */
    public C1826370xWC f3761m;
    public StickerTagChangeData n;
    public String o;
    public final List<String> p;
    public int q;
    public final Lazy r;

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    static {
        new Object() { // from class: X.0xFG
        };
    }

    public final boolean LIZJ() {
        C1825270xUQ c1825270xUQ = this.i;
        if (c1825270xUQ == null || !c1825270xUQ.isShowing()) {
            return false;
        }
        C1825270xUQ c1825270xUQ2 = this.i;
        if (c1825270xUQ2 != null) {
            c1825270xUQ2.hide();
        }
        return true;
    }

    public final String LIZIZ() {
        EffectCategoryModel effectCategoryModel;
        String name;
        String tabName;
        StickerTagChangeData stickerTagChangeData = this.n;
        if (stickerTagChangeData != null && (tabName = stickerTagChangeData.getTabName()) != null && tabName.length() != 0) {
            return tabName;
        }
        DefaultStickerDataManager defaultStickerDataManager = this.h;
        if (defaultStickerDataManager == null || (effectCategoryModel = (EffectCategoryModel) CollectionsKt___CollectionsKt.firstOrNull((List) C414600G7j.LIZIZ(defaultStickerDataManager.i.LJIIIZ()))) == null || (name = effectCategoryModel.getName()) == null) {
            return "";
        }
        return name;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0148  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF() {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1818680xJn.LJFF():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0287  */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.ss.android.ugc.aweme.sticker.model.PropInfoData] */
    /* JADX WARN: Type inference failed for: r11v3, types: [com.bytedance.android.xr.business.effect.panel.XRStickerPanel$onStickerManagerInited$2] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r1v13, types: [com.bytedance.android.xr.business.effect.panel.XRStickerPanel$onStickerManagerInited$3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() {
        /*
            Method dump skipped, instructions count: 739
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1818680xJn.LIZLLL():void");
    }

    public final void LJ(String effectId, final Function1<? super Boolean, Unit> result) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(result, "result");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[xr_sticker] XQBaseStickerPanel setDefaultEffect  effectId:");
        sb.append(effectId);
        C1814570xDA.LIZ("[xr_sticker] XQBaseStickerPanel", StringBuilderCache.release(sb));
        C1812130x9E.LIZ = effectId;
        this.o = effectId;
        C0GDR c0gdr = (C0GDR) this.f.getValue();
        if (c0gdr != null) {
            final C1812490x9o c1812490x9o = (C1812490x9o) this;
            c0gdr.downloadEffect(effectId, new IFetchEffectListener() { // from class: X.0xCi
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect) {
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect) {
                    C699790RQg c699790RQg;
                    Effect effect2 = effect;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[xr_sticker] XQBaseStickerPanel setDefaultEffect  onSuccess response ");
                    sb2.append(effect2);
                    C1814570xDA.LIZ("[xr_sticker] XQBaseStickerPanel", StringBuilderCache.release(sb2));
                    if (effect2 != null) {
                        AbstractC1818680xJn abstractC1818680xJn = c1812490x9o;
                        Function1<Boolean, Unit> function1 = result;
                        String str = C1812130x9E.LIZ;
                        if (str != null && str.length() != 0) {
                            Iterator it = ((ArrayList) abstractC1818680xJn.g).iterator();
                            while (it.hasNext()) {
                                ((InterfaceC1814260xCf) it.next()).LIZJ(effect2, abstractC1818680xJn.LIZIZ());
                            }
                            function1.invoke(Boolean.TRUE);
                            DefaultStickerDataManager defaultStickerDataManager = abstractC1818680xJn.h;
                            if (defaultStickerDataManager != null) {
                                defaultStickerDataManager.LJIJJLI(new C0G7Y(CollectionsKt__CollectionsJVMKt.listOf(effect2), 0, 0, 28));
                            }
                            C1825270xUQ c1825270xUQ = abstractC1818680xJn.i;
                            if (c1825270xUQ != null && (c699790RQg = c1825270xUQ.k) != null) {
                                c699790RQg.LLJ(new InterfaceC696770REq(effect2) { // from class: X.0RRn
                                    public final int a;
                                    public final Effect b;

                                    {
                                        Intrinsics.checkNotNullParameter(effect2, "autoUseEffect");
                                        this.a = 0;
                                        this.b = effect2;
                                    }

                                    @Override // X.InterfaceC696770REq
                                    public final boolean LLJLIL(int i, int i2, Effect effect3) {
                                        Intrinsics.checkNotNullParameter(effect3, "effect");
                                        if (i == this.a) {
                                            if (!Intrinsics.areEqual(effect3.getEffectId(), this.b.getParentId())) {
                                                if (C0RQX.LJJIIJZLJL(effect3) && Intrinsics.areEqual(effect3.getEffectId(), this.b.getEffectId())) {
                                                    return true;
                                                }
                                                return false;
                                            }
                                            return true;
                                        }
                                        return false;
                                    }
                                });
                            }
                            DefaultStickerDataManager defaultStickerDataManager2 = abstractC1818680xJn.h;
                            if (defaultStickerDataManager2 != null) {
                                defaultStickerDataManager2.k = 0;
                            }
                        }
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect, ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    result.invoke(Boolean.FALSE);
                }
            });
        }
    }

    public AbstractC1818680xJn(XrAvCallActivity appActivity, String panel, FrameLayout mRootView, C1813090xAm config) {
        Intrinsics.checkNotNullParameter(appActivity, "appActivity");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(mRootView, "mRootView");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = appActivity;
        this.b = panel;
        this.c = mRootView;
        this.d = config;
        this.e = LazyKt__LazyJVMKt.lazy((XRBaseStickerPanel$xrAppEnvApi$2) new Function0<IXrAppEnvApi>() { // from class: com.bytedance.android.xferrari.effect.impl.XRBaseStickerPanel$xrAppEnvApi$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ IXrAppEnvApi invoke() {
                return XrAppEnvImpl.LIZ();
            }
        });
        this.f = LazyKt__LazyJVMKt.lazy(new Function0<C0GDR>() { // from class: com.bytedance.android.xferrari.effect.impl.XRBaseStickerPanel$effectPlatform$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C0GDR invoke() {
                C1812490x9o c1812490x9o = (C1812490x9o) this.this$0;
                c1812490x9o.getClass();
                XrEffectResourceManager.LIZJ.getClass();
                XrEffectResourceManager value = XrEffectResourceManager.LJ.getValue();
                AppCompatActivity context = c1812490x9o.L;
                value.getClass();
                Intrinsics.checkNotNullParameter(context, "context");
                AbstractC1394320mHL.LJIIJJI.getClass();
                return C1395550mJK.LIZ(context, null);
            }
        });
        this.g = new ArrayList();
        this.o = "";
        new LinkedHashMap();
        this.p = new ArrayList();
        this.r = LazyKt__LazyJVMKt.lazy((XRBaseStickerPanel$effectPanelInterface$2) new Function0<IRtcEffectPanelInterface>() { // from class: com.bytedance.android.xferrari.effect.impl.XRBaseStickerPanel$effectPanelInterface$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ IRtcEffectPanelInterface invoke() {
                return (IRtcEffectPanelInterface) ServiceManager.get().getService(IRtcEffectPanelInterface.class);
            }
        });
    }
}
