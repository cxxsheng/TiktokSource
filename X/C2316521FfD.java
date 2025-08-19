package X;

import Y.AObjectS52S0000000_50;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.iac.iacGen.api.IaCCreativeTools;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.effectplatform.AICreationCustomizedPropUploadExtKt;
import com.ss.android.ugc.aweme.effectplatform.MobEventFavoriteStickerListener;
import com.ss.android.ugc.aweme.effectplatform.MobEventFetchEffectListListener;
import com.ss.android.ugc.aweme.property.EffectFileCacheOptiConfig;
import com.ss.android.ugc.aweme.property.EnableEffectReadyCheckSkipLru;
import com.ss.android.ugc.aweme.property.ToolsShootCleanStorage;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.EffectConfiguration;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchFavoriteList;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchResourceListener;
import com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener;
import com.ss.android.ugc.effectmanager.effect.listener.IModFavoriteList;
import com.ss.android.ugc.effectmanager.effect.listener.ISearchEffectListenerV2;
import com.ss.android.ugc.effectmanager.effect.listener.IUpdateTagListener;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.bduploader.BDObjectInfo;
import com.ss.bduploader.BDObjectUploader;
import com.ss.bduploader.BDObjectUploaderListener;
import com.ss.ugc.effectplatform.EffectPlatform;
import com.ss.ugc.effectplatform.exception.NetException;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.AddCustomizedEffectResponse;
import com.ss.ugc.effectplatform.model.net.GetCustomizedEffectIDData;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import com.ss.ugc.effectplatform.model.net.QueryInfoStickerResponse;
import com.ss.ugc.effectplatform.model.net.RecommendSearchWordsResponse;
import com.ss.ugc.effectplatform.uploader.IEffectPlatformUploadListener;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1FfD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2316521FfD implements C0GU1, ByteXGenericLifecycleObserver {
    public static final File c = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2268221DjV.LIZIZ()), "effect");
    public static final File d = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2268221DjV.LIZIZ()), "effectmodel");
    public static final File e = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2268221DjV.LIZIZ()), "pin");
    public static ArrayList<String> f;
    public static ArrayList<String> g;
    public final C2316551FfG a;
    public final EffectConfiguration b;

    @Override // X.C0GDR
    public final void LJIL(Effect effect, IFetchEffectListener iFetchEffectListener) {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            destroy();
        }
    }

    @Override // X.C0GDR
    public final EffectConfiguration getEffectConfiguration() {
        return this.b;
    }

    @Override // X.C0GU1, X.C0GDR
    public final EffectManager getEffectManager() {
        return this.a.LIZIZ;
    }

    public static ArrayList<String> LJJLIIIJLJLI() {
        ArrayList<String> arrayList = f;
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList<String> arrayList2 = new ArrayList<>();
        f = arrayList2;
        return arrayList2;
    }

    @Override // X.C0GU1, X.C0GDR
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void destroy() {
        C2316551FfG c2316551FfG = this.a;
        EffectManager effectManager = c2316551FfG.LIZIZ;
        if (effectManager != null) {
            effectManager.destroy();
            c2316551FfG.LIZIZ = null;
        }
        c2316551FfG.LIZ = false;
    }

    @Override // X.C0GU1
    public final void removeListener() {
        EffectManager effectManager;
        C2316551FfG c2316551FfG = this.a;
        if (c2316551FfG.LIZ && (effectManager = c2316551FfG.LIZIZ) != null) {
            effectManager.removeListener();
        }
    }

    public static String LJJLIIIJJIZ() {
        AtomicReference atomicReference = new AtomicReference("");
        atomicReference.set(IaCCreativeTools.get().getEffect_platform().getApp_id());
        return (String) atomicReference.get();
    }

    public static String LJJLIIIJJI() {
        final String strLIZJ = ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZJ();
        boolean z = C0U9C.LIZ;
        if (C0U9C.LIZ) {
            return (String) C19870712i6.LIZ(new AObjectS52S0000000_50(8), new Function0() { // from class: X.1Fg9
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return strLIZJ;
                }
            });
        }
        return strLIZJ;
    }

    public final void LJJLIIIJLLLLLLLZ() {
        EffectConfiguration effectConfiguration = this.b;
        if (effectConfiguration != null) {
            String serverDeviceId = "0";
            if (TextUtils.isEmpty(effectConfiguration.getDeviceId()) || TextUtils.equals("0", this.b.getDeviceId())) {
                EffectConfiguration effectConfiguration2 = this.b;
                if (AppLog.getServerDeviceId() != null) {
                    serverDeviceId = AppLog.getServerDeviceId();
                }
                effectConfiguration2.setDeviceId(serverDeviceId);
            }
        }
    }

    @Override // X.C0GU1
    public final void LJI(LifecycleOwner lifecycleOwner) {
        lifecycleOwner.getLifecycle().addObserver(this);
    }

    @Override // X.C0GDR
    public final boolean LJIJI(Effect effect) {
        return LJJIIJZLJL(effect, false, false);
    }

    @Override // X.C0GDR
    public final boolean LJIJJ(Effect effect) {
        return LJJIIJZLJL(effect, false, false);
    }

    @Override // X.C0GDR
    public final void LJIJJLI(String str) {
        EffectManager effectManager;
        C2316551FfG c2316551FfG = this.a;
        if (c2316551FfG != null && c2316551FfG.LIZ && (effectManager = c2316551FfG.LIZIZ) != null) {
            effectManager.clearVersion(str);
        }
    }

    @Override // X.C0GU1
    public final void LJJIJIIJIL(String str) {
        C2316551FfG c2316551FfG = this.a;
        if (c2316551FfG.LIZ) {
            c2316551FfG.LIZIZ.onEnterScene(str);
        }
    }

    @Override // X.C0GDR
    public final boolean LJJJJJ(Effect effect) {
        return this.a.LIZIZ.isEffectDownloaded(effect, true);
    }

    @Override // X.C0GU1
    public final void clearCache(String str) {
        EffectManager effectManager;
        C2316551FfG c2316551FfG = this.a;
        if (c2316551FfG != null && c2316551FfG.LIZ && (effectManager = c2316551FfG.LIZIZ) != null) {
            effectManager.clearCache(str);
        }
    }

    public C2316521FfD(EffectConfiguration effectConfiguration) {
        this.b = effectConfiguration;
        C2316551FfG c2316551FfG = new C2316551FfG();
        this.a = c2316551FfG;
        EffectManager effectManager = new EffectManager();
        c2316551FfG.LIZIZ = effectManager;
        c2316551FfG.LIZ = effectManager.init(effectConfiguration);
    }

    @Override // X.C0GDR
    public final void LIZLLL(Effect effect) {
        EffectManager effectManager;
        LJJLIIIJLLLLLLLZ();
        C2316551FfG c2316551FfG = this.a;
        if (c2316551FfG.LIZ && (effectManager = c2316551FfG.LIZIZ) != null) {
            effectManager.cancelEffectTask(effect);
        }
    }

    @Override // X.C0GU1
    public final boolean LJJIIJ(Effect effect) {
        EffectManager effectManager;
        C2316551FfG c2316551FfG = this.a;
        if (c2316551FfG == null || effect == null || (effectManager = c2316551FfG.LIZIZ) == null) {
            return false;
        }
        return effectManager.isEffectDownloading(effect);
    }

    @Override // X.C0GDR
    public final boolean LJJIZ(String str) {
        C2316551FfG c2316551FfG = this.a;
        if (str == null) {
            c2316551FfG.getClass();
        } else {
            EffectManager effectManager = c2316551FfG.LIZIZ;
            if (effectManager != null) {
                return effectManager.isEffectListCacheFileExist(str);
            }
        }
        return false;
    }

    @Override // X.C0GDR
    public final boolean LJJJJI(List<String> list) {
        C2316551FfG c2316551FfG = this.a;
        c2316551FfG.getClass();
        return DownloadableModelSupport.getInstance().areRequirementsReady(c2316551FfG.LIZIZ, DownloadableModelSupport.getInstance().createEffectByModel(list, ""));
    }

    @Override // X.C0GDR
    public final boolean LJJJJLI(String str) {
        C2316551FfG c2316551FfG = this.a;
        c2316551FfG.getClass();
        return DownloadableModelSupport.getInstance().areRequirementsReady(c2316551FfG.LIZIZ, DownloadableModelSupport.getInstance().createEffectByModel((List<String>) null, str));
    }

    @Override // X.C0GDR
    public final void LJIIL(Effect effect) {
        EffectManager effectManager;
        this.a.getClass();
        try {
            if (ToolsShootCleanStorage.LIZ() >= 2) {
                C2268221DjV.LIZ().LIZ().getWhiteListService().LIZ(effect.getUnzipPath());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.eff1.eff27", "marefuse2", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIIIZ(C1DWT.LIZIZ, e2);
        }
        if (((Boolean) EnableEffectReadyCheckSkipLru.LIZ.getValue()).booleanValue() && (effectManager = this.a.LIZIZ) != null) {
            effectManager.markEffectUsed(effect);
            if (effect != null) {
                effect.getName();
            }
        }
    }

    @Override // X.C0GDR
    public final void LJJJLZIJ(Effect effect, IFetchEffectListener iFetchEffectListener) {
        fetchEffect(effect, iFetchEffectListener);
    }

    @Override // X.C0GDR
    public final void downloadEffect(String str, IFetchEffectListener iFetchEffectListener) {
        LJIIJJI(str, null, iFetchEffectListener);
    }

    @Override // X.C0GU1
    public final void LJJIFFI(String str, ICheckChannelListener iCheckChannelListener) {
        LJJLIIIJLLLLLLLZ();
        this.a.LIZJ(str, iCheckChannelListener);
    }

    @Override // X.C0GU1
    public final void LJJIJLIJ(Map map, C1FGV c1fgv) {
        this.a.LIZIZ.queryCustomizedEffects("speaking-voice", map, c1fgv);
    }

    @Override // X.C0GU1
    public final void LJJLIIIJ(String str, IFetchEffectChannelListener iFetchEffectChannelListener) {
        LJJLIIIJLLLLLLLZ();
        this.a.LJFF(str, iFetchEffectChannelListener);
    }

    @Override // X.C0GU1, X.C0GDR
    public final void LJ(ProviderEffect providerEffect, C1357710lKI c1357710lKI) {
        LJJLIIIJLLLLLLLZ();
        C2316551FfG c2316551FfG = this.a;
        if (!c2316551FfG.LIZ) {
            c1357710lKI.onFail(providerEffect, C2316551FfG.LJIIIIZZ());
        } else {
            c2316551FfG.LIZIZ.downloadProviderEffect(providerEffect, c1357710lKI);
        }
    }

    @Override // X.C0GU1
    public final void LJJIIZI(List<Effect> list, IFetchEffectListListener iFetchEffectListListener) {
        C2316551FfG c2316551FfG = this.a;
        if (!c2316551FfG.LIZ) {
            iFetchEffectListListener.onFail(C2316551FfG.LJIIIIZZ());
            return;
        }
        EffectManager effectManager = c2316551FfG.LIZIZ;
        if (effectManager == null) {
            return;
        }
        effectManager.downloadEffectList(list, iFetchEffectListListener, null);
    }

    @Override // X.C0GDR
    public final void LJJJJ(InterfaceC1379040lsh interfaceC1379040lsh, InfoStickerEffect infoStickerEffect) {
        C2316551FfG c2316551FfG = this.a;
        if (!c2316551FfG.LIZ) {
            interfaceC1379040lsh.onFail(null, new ExceptionResult(-1));
            return;
        }
        EffectManager effectManager = c2316551FfG.LIZIZ;
        if (effectManager == null) {
            return;
        }
        effectManager.getEffectPlatform().LIZLLL(interfaceC1379040lsh, infoStickerEffect);
    }

    @Override // X.C0GU1, X.C0GDR
    public final void LJFF(String str, IFetchResourceListener iFetchResourceListener) {
        C2316551FfG c2316551FfG = this.a;
        if (!c2316551FfG.LIZ) {
            iFetchResourceListener.onFail(C2316551FfG.LJIIIIZZ());
        } else {
            if (c2316551FfG.LIZIZ == null) {
                return;
            }
            HashMap map = new HashMap();
            map.put("id_map", str);
            c2316551FfG.LIZIZ.fetchResourceList(map, iFetchResourceListener);
        }
    }

    @Override // X.C0GDR
    public final void LJJIJ(String panel, C412910G0w c412910G0w) {
        C2316551FfG c2316551FfG = this.a;
        if (!c2316551FfG.LIZ) {
            c412910G0w.onFail(null, new ExceptionResult(-1));
            return;
        }
        EffectManager effectManager = c2316551FfG.LIZIZ;
        if (effectManager == null) {
            return;
        }
        EffectPlatform effectPlatform = effectManager.getEffectPlatform();
        effectPlatform.getClass();
        Intrinsics.checkNotNullParameter(panel, "panel");
        effectPlatform.LIZIZ(panel, null, 3, null, c412910G0w);
    }

    @Override // X.C0GDR
    public final void fetchEffect(Effect effect, IFetchEffectListener iFetchEffectListener) {
        LJJLIIIJLLLLLLLZ();
        C2316551FfG c2316551FfG = this.a;
        if (!c2316551FfG.LIZ) {
            iFetchEffectListener.onFail(effect, C2316551FfG.LJIIIIZZ());
            return;
        }
        if (effect == null) {
            com.ss.android.ugc.effectmanager.common.task.ExceptionResult exceptionResult = new com.ss.android.ugc.effectmanager.common.task.ExceptionResult(new RuntimeException());
            exceptionResult.setErrorCode(-1);
            exceptionResult.setMsg("effect is null.");
            iFetchEffectListener.onFail(null, exceptionResult);
            return;
        }
        c2316551FfG.LIZIZ.fetchEffect(effect, iFetchEffectListener);
    }

    @Override // X.C0GDR
    public final boolean LJJ(Effect effect, boolean z, boolean z2) {
        return LJJIIJZLJL(effect, z, z2);
    }

    @Override // X.C0GU1
    public final void LJJI(String str, boolean z, IFetchEffectChannelListener iFetchEffectChannelListener) {
        LJJLIIIJLLLLLLLZ();
        this.a.LJ(iFetchEffectChannelListener, str, z);
    }

    @Override // X.C0GU1
    public final void LJJII(boolean z, Effect effect, String str) {
        C2316551FfG c2316551FfG = this.a;
        if (c2316551FfG.LIZ) {
            c2316551FfG.LIZIZ.onEffectUsed(z, effect, str);
        }
    }

    @Override // X.C0GU1, X.C0GDR
    public final void LIZ(List<String> list, Map<String, String> map, IFetchEffectListByIdsListener iFetchEffectListByIdsListener) {
        LJJLIIIJLLLLLLLZ();
        C2316551FfG c2316551FfG = this.a;
        if (!c2316551FfG.LIZ) {
            iFetchEffectListByIdsListener.onFail(C2316551FfG.LJIIIIZZ());
            return;
        }
        EffectManager effectManager = c2316551FfG.LIZIZ;
        if (effectManager == null) {
            return;
        }
        effectManager.fetchEffectList2(list, map, iFetchEffectListByIdsListener);
    }

    @Override // X.C0GU1, X.C0GDR
    public final void LIZIZ(String str, String str2, IUpdateTagListener iUpdateTagListener) {
        C2316551FfG c2316551FfG = this.a;
        c2316551FfG.getClass();
        if (str != null && str2 != null) {
            if (!c2316551FfG.LIZ) {
                iUpdateTagListener.onFinally();
                return;
            }
            EffectManager effectManager = c2316551FfG.LIZIZ;
            if (effectManager == null) {
                return;
            }
            effectManager.updateTag(str, str2, iUpdateTagListener);
        }
    }

    @Override // X.C0GU1, X.C0GDR
    public final void LJII(String str, Map<String, String> map, IFetchFavoriteList iFetchFavoriteList) {
        C2316551FfG c2316551FfG = this.a;
        if (!c2316551FfG.LIZ) {
            iFetchFavoriteList.onFailed(C2316551FfG.LJIIIIZZ());
            return;
        }
        EffectManager effectManager = c2316551FfG.LIZIZ;
        if (effectManager == null) {
            return;
        }
        effectManager.fetchFavoriteList(str, map, iFetchFavoriteList);
    }

    @Override // X.C0GDR
    public final void LJIIJJI(String str, Map<String, String> map, IFetchEffectListener iFetchEffectListener) {
        LJJLIIIJLLLLLLLZ();
        C2316551FfG c2316551FfG = this.a;
        if (!c2316551FfG.LIZ) {
            iFetchEffectListener.onFail(null, C2316551FfG.LJIIIIZZ());
        } else {
            c2316551FfG.LIZIZ.fetchEffectWithDownload(str, map, iFetchEffectListener);
        }
    }

    @Override // X.C0GDR
    public final void LJIILL(String str, boolean z, IFetchEffectChannelListener iFetchEffectChannelListener) {
        LJJLIIIJLLLLLLLZ();
        C2316551FfG c2316551FfG = this.a;
        if (!c2316551FfG.LIZ) {
            iFetchEffectChannelListener.onFail(C2316551FfG.LJIIIIZZ());
        } else {
            c2316551FfG.LIZJ(str, new C2318061Fhh(c2316551FfG, str, z, iFetchEffectChannelListener));
        }
    }

    @Override // X.C0GU1
    public final void LJIJ(final String str, final boolean z, final IFetchPanelInfoListener iFetchPanelInfoListener) {
        final C2316551FfG c2316551FfG = this.a;
        if (!c2316551FfG.LIZ) {
            iFetchPanelInfoListener.onFail(C2316551FfG.LJIIIIZZ());
        } else {
            c2316551FfG.LIZIZ(str, new ICheckChannelListener() { // from class: X.1Ffl
                public final /* synthetic */ String LIZJ = "";
                public final /* synthetic */ int LIZLLL = 0;
                public final /* synthetic */ int LJ = 0;
                public final /* synthetic */ boolean LJI = false;

                @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
                public final void checkChannelFailed(com.ss.android.ugc.effectmanager.common.task.ExceptionResult exceptionResult) {
                    C2316551FfG c2316551FfG2 = c2316551FfG;
                    String str2 = str;
                    boolean z2 = z;
                    c2316551FfG2.LJII(this.LIZLLL, this.LJ, iFetchPanelInfoListener, str2, this.LIZJ, z2, false);
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
                public final void checkChannelSuccess(boolean z2) {
                    if (z2) {
                        C2316551FfG c2316551FfG2 = c2316551FfG;
                        String str2 = str;
                        boolean z3 = z;
                        c2316551FfG2.LJI(this.LIZLLL, this.LJ, iFetchPanelInfoListener, str2, this.LIZJ, z3, this.LJI, false);
                        return;
                    }
                    C2316551FfG c2316551FfG3 = c2316551FfG;
                    String str3 = str;
                    boolean z4 = z;
                    c2316551FfG3.LJII(this.LIZLLL, this.LJ, iFetchPanelInfoListener, str3, this.LIZJ, z4, false);
                }
            });
        }
    }

    @Override // X.C0GU1
    public final void LJJIJIIJI(long j, Map<String, String> map, IEffectPlatformBaseListener<GetCustomizedEffectIDData> iEffectPlatformBaseListener) {
        EffectManager effectManager;
        C2316551FfG c2316551FfG = this.a;
        if (c2316551FfG.LIZ && (effectManager = c2316551FfG.LIZIZ) != null) {
            effectManager.getCustomizedEffectId(j, map, iEffectPlatformBaseListener);
        } else {
            iEffectPlatformBaseListener.onFail(null, C2316551FfG.LJIIIZ());
        }
    }

    @Override // X.C0GU1
    public final void LJJIJIL(long j, List list, C1877040ypv c1877040ypv) {
        EffectManager effectManager;
        C2316551FfG c2316551FfG = this.a;
        if (c2316551FfG.LIZ && (effectManager = c2316551FfG.LIZIZ) != null) {
            effectManager.deleteCustomizedEffect(j, list, 2, null, c1877040ypv);
        } else {
            c1877040ypv.onFail(null, C2316551FfG.LJIIIZ());
        }
    }

    @Override // X.C0GU1
    public final void LJJLIIIIJ(List<String> list, Map<String, String> map, IFetchEffectListByIdsListener iFetchEffectListByIdsListener) {
        C2316551FfG c2316551FfG = this.a;
        if (c2316551FfG != null) {
            if (!c2316551FfG.LIZ) {
                iFetchEffectListByIdsListener.onFail(C2316551FfG.LJIIIIZZ());
                return;
            }
            EffectManager effectManager = c2316551FfG.LIZIZ;
            if (effectManager == null) {
                return;
            }
            effectManager.fetchEffectList(list, map, iFetchEffectListByIdsListener);
        }
    }

    @Override // X.C0GDR
    public final void LJIILLIIL(Effect effect, boolean z, IFetchEffectListener iFetchEffectListener) {
        String name;
        LJJLIIIJLLLLLLLZ();
        C2316551FfG c2316551FfG = this.a;
        if (c2316551FfG.LIZ && c2316551FfG.LIZIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EffectDownloadTrace EffectManager fetchEffectFirst name:");
            if (effect == null) {
                name = "null";
            } else {
                name = effect.getName();
            }
            sb.append(name);
            StringBuilderCache.release(sb);
            c2316551FfG.LIZIZ.fetchEffectFirst(effect, z, iFetchEffectListener);
            return;
        }
        iFetchEffectListener.onFail(null, C2316551FfG.LJIIIIZZ());
    }

    @Override // X.C0GU1
    public final void LJIIZILJ(String str, String str2, C413290G2i c413290G2i) {
        IFetchCategoryEffectListener iFetchCategoryEffectListenerLIZ = c413290G2i;
        C2316551FfG c2316551FfG = this.a;
        if (c2316551FfG.LIZ && c2316551FfG.LIZIZ != null) {
            if (!(iFetchCategoryEffectListenerLIZ instanceof C1370560lf1)) {
                iFetchCategoryEffectListenerLIZ = C1370560lf1.LIZ(str, str2, 0, 0, iFetchCategoryEffectListenerLIZ, false, false, false, null);
            }
            c2316551FfG.LIZIZ.fetchCustomizedEffects(str, str2, null, iFetchCategoryEffectListenerLIZ);
            return;
        }
        iFetchCategoryEffectListenerLIZ.onFail(C2316551FfG.LJIIIIZZ());
    }

    @Override // X.C0GDR
    public final boolean LJJIIJZLJL(Effect effect, boolean z, boolean z2) {
        C2316551FfG c2316551FfG = this.a;
        if (effect != null) {
            if (c2316551FfG.LIZIZ != null) {
                if (z && EffectFileCacheOptiConfig.LIZLLL) {
                    return DownloadableModelSupport.getInstance().isEffectReadyLite(c2316551FfG.LIZIZ, effect);
                }
                return DownloadableModelSupport.getInstance().isEffectReady(c2316551FfG.LIZIZ, effect, z2);
            }
            return false;
        }
        c2316551FfG.getClass();
        return false;
    }

    @Override // X.C0GDR
    public final void LJJJJIZL(String str, Map<String, String> map, IEffectPlatformBaseListener<RecommendSearchWordsResponse> iEffectPlatformBaseListener) {
        C2316551FfG c2316551FfG = this.a;
        if (!c2316551FfG.LIZ) {
            iEffectPlatformBaseListener.onFail(null, new ExceptionResult(-1));
        } else {
            if (c2316551FfG.LIZIZ == null) {
                return;
            }
            if (TextUtils.equals("teen-mode-default", str)) {
                c2316551FfG.LIZIZ.recommendSearchWords(str, map, iEffectPlatformBaseListener);
            } else {
                c2316551FfG.LIZIZ.recommendSearchWords(map, iEffectPlatformBaseListener);
            }
        }
    }

    @Override // X.C0GU1
    public final void LJJL(long j, Map map, C2238031Cbu c2238031Cbu) {
        EffectManager effectManager;
        C2316551FfG c2316551FfG = this.a;
        if (c2316551FfG.LIZ && (effectManager = c2316551FfG.LIZIZ) != null) {
            effectManager.addCustomizedEffect(j, "", "", 0, "", "", 0, "", "", map, c2238031Cbu);
        } else {
            c2238031Cbu.onFail(null, C2316551FfG.LJIIIZ());
        }
    }

    @Override // X.C0GDR
    public final void LJJJIL(IFetchEffectChannelListener iFetchEffectChannelListener, String str, boolean z, boolean z2) {
        if (z) {
            LJJLIIIJ(str, iFetchEffectChannelListener);
        } else {
            LJJI(str, z2, iFetchEffectChannelListener);
        }
    }

    @Override // X.C0GU1, X.C0GDR
    public final void LIZJ(List list, boolean z, Map map, IFetchEffectListListener iFetchEffectListListener) {
        LJJLIIIJLLLLLLLZ();
        C2316551FfG c2316551FfG = this.a;
        if (!c2316551FfG.LIZ) {
            iFetchEffectListListener.onFail(C2316551FfG.LJIIIIZZ());
        } else {
            c2316551FfG.LIZIZ.fetchEffectList((List<String>) list, z, (Map<String, String>) map, iFetchEffectListListener);
        }
    }

    @Override // X.C0GU1, X.C0GDR
    public final void LJIIIIZZ(String str, List<String> list, String str2, IIsTagNeedUpdatedListener iIsTagNeedUpdatedListener) {
        C2316551FfG c2316551FfG = this.a;
        c2316551FfG.getClass();
        if (str != null && !C676810QZw.LIZ(list)) {
            if (!c2316551FfG.LIZ) {
                iIsTagNeedUpdatedListener.onTagNeedNotUpdate();
                return;
            }
            EffectManager effectManager = c2316551FfG.LIZIZ;
            if (effectManager == null) {
                return;
            }
            effectManager.isTagUpdated(str, str2, iIsTagNeedUpdatedListener);
        }
    }

    @Override // X.C0GU1
    public final void LJJJJJL(long j, String str, String str2, C1392720mEl c1392720mEl) {
        EffectManager effectManager;
        C2316551FfG c2316551FfG = this.a;
        if (c2316551FfG.LIZ && (effectManager = c2316551FfG.LIZIZ) != null) {
            effectManager.updateCustomizedEffect(j, str, 2, str2, null, c1392720mEl);
        } else {
            c1392720mEl.onFail(null, C2316551FfG.LJIIIZ());
        }
    }

    @Override // X.C0GU1, X.C0GDR
    public final void LJIIIZ(IModFavoriteList iModFavoriteList, String str, List list, boolean z) {
        C2316551FfG c2316551FfG = this.a;
        Boolean boolValueOf = Boolean.valueOf(z);
        if (!c2316551FfG.LIZ) {
            iModFavoriteList.onFail(C2316551FfG.LJIIIIZZ());
            return;
        }
        EffectManager effectManager = c2316551FfG.LIZIZ;
        if (effectManager == null) {
            return;
        }
        effectManager.modifyFavoriteList(str, (List<String>) list, boolValueOf, new MobEventFavoriteStickerListener(str, iModFavoriteList, list, boolValueOf.booleanValue()));
    }

    @Override // X.C0GDR
    public final void LJJLI(IFetchEffectChannelListener iFetchEffectChannelListener, String str, Map map, boolean z) {
        if (z) {
            LJJLIIIJLLLLLLLZ();
            C2316551FfG c2316551FfG = this.a;
            if (!c2316551FfG.LIZ) {
                iFetchEffectChannelListener.onFail(C2316551FfG.LJIIIIZZ());
                return;
            } else {
                c2316551FfG.LIZIZ.fetchEffectListFromCache(str, map, iFetchEffectChannelListener);
                return;
            }
        }
        LJJLIIIJLLLLLLLZ();
        C2316551FfG c2316551FfG2 = this.a;
        c2316551FfG2.getClass();
        C1370530ley c1370530ley = new C1370530ley(str, new MobEventFetchEffectListListener(str, false, iFetchEffectChannelListener));
        if (!c2316551FfG2.LIZ) {
            c1370530ley.onFail(C2316551FfG.LJIIIIZZ());
            return;
        }
        EffectManager effectManager = c2316551FfG2.LIZIZ;
        if (effectManager == null) {
            return;
        }
        effectManager.fetchEffectList(str, false, (Map<String, String>) map, (IFetchEffectChannelListener) c1370530ley);
    }

    @Override // X.C0GDR
    public final void LJJIL(String str, String str2, int i, int i2, C0GDM c0gdm) {
        LJJLIIIJLLLLLLLZ();
        C2316551FfG c2316551FfG = this.a;
        if (!c2316551FfG.LIZ) {
            c0gdm.onFail(C2316551FfG.LJIIIIZZ());
        } else {
            c2316551FfG.LIZIZ.fetchProviderEffect(str, false, i, i2, str2, c0gdm);
        }
    }

    @Override // X.C0GDR
    public final void LJJJJZI(String panel, int i, int i2, Map<String, String> map, IEffectPlatformBaseListener<QueryInfoStickerResponse> iEffectPlatformBaseListener) {
        C2316551FfG c2316551FfG = this.a;
        if (!c2316551FfG.LIZ) {
            if (iEffectPlatformBaseListener != null) {
                iEffectPlatformBaseListener.onFail(null, new ExceptionResult(-1));
                return;
            }
            return;
        }
        EffectManager effectManager = c2316551FfG.LIZIZ;
        if (effectManager == null) {
            return;
        }
        EffectPlatform effectPlatform = effectManager.getEffectPlatform();
        Integer numValueOf = Integer.valueOf(i);
        Integer numValueOf2 = Integer.valueOf(i2);
        effectPlatform.getClass();
        Intrinsics.checkNotNullParameter(panel, "panel");
        effectPlatform.LJIIL().LJIIIZ(panel, numValueOf, numValueOf2, map, true, iEffectPlatformBaseListener);
    }

    @Override // X.C0GDR
    public final void LJJJLL(String panel, int i, int i2, Map<String, String> map, IEffectPlatformBaseListener<QueryInfoStickerResponse> iEffectPlatformBaseListener) {
        C2316551FfG c2316551FfG = this.a;
        if (!c2316551FfG.LIZ) {
            if (iEffectPlatformBaseListener != null) {
                iEffectPlatformBaseListener.onFail(null, new ExceptionResult(-1));
                return;
            }
            return;
        }
        EffectManager effectManager = c2316551FfG.LIZIZ;
        if (effectManager == null) {
            return;
        }
        EffectPlatform effectPlatform = effectManager.getEffectPlatform();
        effectPlatform.getClass();
        Intrinsics.checkNotNullParameter(panel, "panel");
        effectPlatform.LJIIL().LJIIIZ(panel, Integer.valueOf(i), Integer.valueOf(i2), map, false, iEffectPlatformBaseListener);
    }

    @Override // X.C0GDR
    public final void LJJJZ(String str, String str2, int i, Map map, ICheckChannelListener iCheckChannelListener) {
        C0GDR.Z2.getClass();
        if (i == 2) {
            this.a.LIZIZ(str, iCheckChannelListener);
            return;
        }
        if (i == 1) {
            this.a.LIZ(str, str2, iCheckChannelListener);
            return;
        }
        LJJLIIIJLLLLLLLZ();
        C2316551FfG c2316551FfG = this.a;
        if (!c2316551FfG.LIZ) {
            iCheckChannelListener.checkChannelFailed(C2316551FfG.LJIIIIZZ());
            return;
        }
        Map<String, String> mapLJIIJ = C2316551FfG.LJIIJ();
        if (map != null) {
            mapLJIIJ.putAll(map);
        }
        EffectManager effectManager = c2316551FfG.LIZIZ;
        if (effectManager == null) {
            return;
        }
        effectManager.checkedEffectListUpdate(str, mapLJIIJ, new C432710GrC(iCheckChannelListener));
    }

    @Override // X.C0GU1
    public final void LJIILJJIL(final String str, final String str2, final int i, final int i2, final String str3, final IFetchCategoryEffectListener iFetchCategoryEffectListener) {
        final C2316551FfG c2316551FfG = this.a;
        if (!c2316551FfG.LIZ) {
            iFetchCategoryEffectListener.onFail(C2316551FfG.LJIIIIZZ());
        } else {
            c2316551FfG.LIZ(str, str2, new ICheckChannelListener() { // from class: X.1Ffq
                public final /* synthetic */ int LJ = 0;

                @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
                public final void checkChannelFailed(com.ss.android.ugc.effectmanager.common.task.ExceptionResult exceptionResult) {
                    C2316551FfG c2316551FfG2 = c2316551FfG;
                    String str4 = str;
                    String str5 = str2;
                    c2316551FfG2.LIZLLL(i, i2, this.LJ, iFetchCategoryEffectListener, str4, str5, str3, null, true);
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
                public final void checkChannelSuccess(boolean z) {
                    if (z) {
                        C2316551FfG c2316551FfG2 = c2316551FfG;
                        String str4 = str;
                        String str5 = str2;
                        c2316551FfG2.LIZLLL(i, i2, this.LJ, iFetchCategoryEffectListener, str4, str5, str3, null, false);
                        return;
                    }
                    C2316551FfG c2316551FfG3 = c2316551FfG;
                    String str6 = str;
                    String str7 = str2;
                    c2316551FfG3.LIZLLL(i, i2, this.LJ, iFetchCategoryEffectListener, str6, str7, str3, null, true);
                }
            });
        }
    }

    @Override // X.C0GDR
    public final void LJJIII(String str, String str2, String str3, Integer num, Integer num2, C0GDO c0gdo) {
        C2316551FfG c2316551FfG = this.a;
        if (!c2316551FfG.LIZ) {
            c0gdo.onFail(null, new ExceptionResult(-1));
            return;
        }
        EffectManager effectManager = c2316551FfG.LIZIZ;
        if (effectManager == null) {
            return;
        }
        effectManager.getEffectPlatform().LJJII(str, str2, str3, num, num2, c0gdo);
    }

    @Override // X.C0GDR
    public final void LJJJLIIL(int i, String str, String str2, Integer num, Integer num2, C0GDJ c0gdj) {
        C2316551FfG c2316551FfG = this.a;
        if (!c2316551FfG.LIZ) {
            c0gdj.onFail(null, new ExceptionResult(-1));
            return;
        }
        EffectManager effectManager = c2316551FfG.LIZIZ;
        if (effectManager == null) {
            return;
        }
        effectManager.getEffectPlatform().LJJI(i, str, str2, num, num2, null, c0gdj);
    }

    @Override // X.C0GDR
    public final void LJJJ(String str, String str2, int i, int i2, String str3, C0GDN c0gdn) {
        LJJLIIIJLLLLLLLZ();
        C2316551FfG c2316551FfG = this.a;
        c2316551FfG.getClass();
        if (C2268221DjV.LIZ().getAccountService() != null && C2268221DjV.LIZ().getAccountService().isChildrenMode()) {
            c0gdn.onFail(C2316551FfG.LJIIIIZZ());
        } else if (!c2316551FfG.LIZ) {
            c0gdn.onFail(C2316551FfG.LJIIIIZZ());
        } else {
            c2316551FfG.LIZIZ.searchProviderEffect(str, str2, i, i2, false, str3, c0gdn);
        }
    }

    @Override // X.C0GU1, X.C0GDR
    public final void LJIIJ(int i, int i2, IFetchPanelInfoListener iFetchPanelInfoListener, String str, String str2, boolean z, boolean z2) {
        IFetchPanelInfoListener iFetchPanelInfoListenerLIZIZ = iFetchPanelInfoListener;
        C2316551FfG c2316551FfG = this.a;
        if (!c2316551FfG.LIZ) {
            iFetchPanelInfoListenerLIZIZ.onFail(C2316551FfG.LJIIIIZZ());
            return;
        }
        if (!(iFetchPanelInfoListenerLIZIZ instanceof C1370510lew)) {
            iFetchPanelInfoListenerLIZIZ = C1370510lew.LIZIZ(str, iFetchPanelInfoListenerLIZIZ, z2, z, true, false);
        }
        c2316551FfG.LIZIZ.fetchPanelInfoChecked(str, z, str2, i, i2, z2, C2316551FfG.LJIIJ(), iFetchPanelInfoListenerLIZIZ);
    }

    @Override // X.C0GDR
    public final void LJJJJZ(String str, String str2, int i, int i2, String str3, Map map, ISearchEffectListenerV2 iSearchEffectListenerV2) {
        C2316551FfG c2316551FfG = this.a;
        if (!c2316551FfG.LIZ) {
            iSearchEffectListenerV2.onFail(C2316551FfG.LJIIIIZZ());
        } else {
            if (c2316551FfG.LIZIZ == null) {
                return;
            }
            if (TextUtils.equals("teen-mode-default", str)) {
                c2316551FfG.LIZIZ.searchEffects(str2, str3, i, i2, str, map, iSearchEffectListenerV2);
            } else {
                c2316551FfG.LIZIZ.searchEffects(str2, str3, i, i2, map, iSearchEffectListenerV2);
            }
        }
    }

    @Override // X.C0GDR
    public final void LJJIJL(int i, int i2, int i3, IFetchCategoryEffectListener iFetchCategoryEffectListener, String str, String str2, String str3, boolean z) {
        LJJLIIIJILLIZJL(i, i2, i3, iFetchCategoryEffectListener, str, str2, str3, null, z);
    }

    @Override // X.C0GDR
    public final void LJJJI(int i, int i2, IFetchPanelInfoListener iFetchPanelInfoListener, String str, String str2, boolean z, boolean z2, boolean z3) {
        if (z2) {
            this.a.LJII(i, i2, iFetchPanelInfoListener, str, str2, z, z3);
        } else {
            this.a.LJI(i, i2, iFetchPanelInfoListener, str, str2, z, false, z3);
        }
    }

    @Override // X.C0GU1
    public final String LJJJJLL(final long j, final String effectId, final String effectSourceId, final String effectZipPath, final String str, C2316901Ffp uploaderConfig, final Map map, final IEffectPlatformUploadListener iEffectPlatformUploadListener) {
        EffectManager effectManager;
        List listListOf;
        C2316551FfG c2316551FfG = this.a;
        if (c2316551FfG.LIZ && (effectManager = c2316551FfG.LIZIZ) != null) {
            final EffectPlatform effectPlatform = effectManager.getEffectPlatform();
            Intrinsics.checkNotNullParameter(effectPlatform, "<this>");
            Intrinsics.checkNotNullParameter(effectId, "effectId");
            Intrinsics.checkNotNullParameter(effectSourceId, "effectSourceId");
            Intrinsics.checkNotNullParameter(effectZipPath, "effectZipPath");
            Intrinsics.checkNotNullParameter(uploaderConfig, "uploaderConfig");
            if (!StringsKt__StringsKt.isBlank(effectZipPath) && new File(effectZipPath).exists()) {
                if (str != null && !StringsKt__StringsKt.isBlank(str) && new File(str).exists()) {
                    listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{effectZipPath, str});
                } else {
                    C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("iconPath: ");
                    sb.append((Object) str);
                    sb.append(" is not exist");
                    String strRelease = StringBuilderCache.release(sb);
                    c2318031Fhe.getClass();
                    C2318031Fhe.LIZIZ("EffectPlatformUploader", strRelease, null);
                    listListOf = CollectionsKt__CollectionsJVMKt.listOf(effectZipPath);
                }
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                BDObjectUploader bDObjectUploader = new BDObjectUploader();
                bDObjectUploader.setTopAccessKey(uploaderConfig.LIZ);
                bDObjectUploader.setTopSecretKey(uploaderConfig.LIZIZ);
                bDObjectUploader.setTopSessionToken(uploaderConfig.LIZJ);
                bDObjectUploader.setSpaceName(uploaderConfig.LIZLLL);
                bDObjectUploader.setUploadDomain(uploaderConfig.LJ);
                bDObjectUploader.setNetworkType(403, uploaderConfig.LJFF);
                bDObjectUploader.setNetworkType(404, uploaderConfig.LJI);
                bDObjectUploader.setOpenBoe(uploaderConfig.LJII);
                int size = listListOf.size();
                Object[] array = listListOf.toArray(new String[0]);
                if (array != null) {
                    bDObjectUploader.setFilePath(size, (String[]) array);
                    bDObjectUploader.setListener(new BDObjectUploaderListener() { // from class: X.1Fhy
                        public final /* synthetic */ String LJIIJ = null;

                        @Override // com.ss.bduploader.BDObjectUploaderListener
                        public final int objectUploadCheckNetState(int i, int i2) {
                            return 1;
                        }

                        @Override // com.ss.bduploader.BDObjectUploaderListener
                        public final void onLog(int i, int i2, String str2) {
                            C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("what: ");
                            sb2.append(i);
                            sb2.append(", code: ");
                            sb2.append(i2);
                            sb2.append(", info: ");
                            sb2.append((Object) str2);
                            String strRelease2 = StringBuilderCache.release(sb2);
                            c2318031Fhe2.getClass();
                            C2318031Fhe.LIZ("EffectPlatformUploader", strRelease2);
                        }

                        /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.String] */
                        /* JADX WARN: Type inference failed for: r1v27, types: [T, java.lang.String] */
                        @Override // com.ss.bduploader.BDObjectUploaderListener
                        public final void onNotify(int i, long j2, BDObjectInfo bDObjectInfo) {
                            Object objCreateFailure;
                            Long lValueOf;
                            String str2;
                            String str3;
                            C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(bDObjectInfo);
                            sb2.append(i);
                            sb2.append(j2);
                            String strRelease2 = StringBuilderCache.release(sb2);
                            c2318031Fhe2.getClass();
                            C2318031Fhe.LIZ("EffectPlatformUploader", strRelease2);
                            int i2 = 0;
                            if (i != 0) {
                                Long lValueOf2 = null;
                                if (i != 1) {
                                    if (i != 6) {
                                        if (i == 7) {
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("errorcode: ");
                                            if (bDObjectInfo == null) {
                                                lValueOf = null;
                                            } else {
                                                lValueOf = Long.valueOf(bDObjectInfo.mErrorCode);
                                            }
                                            sb3.append(lValueOf);
                                            sb3.append(", mMetaInfo: ");
                                            if (bDObjectInfo == null) {
                                                str2 = null;
                                            } else {
                                                str2 = bDObjectInfo.mMetaInfo;
                                            }
                                            sb3.append((Object) str2);
                                            sb3.append(", mEncryptionMeta: ");
                                            if (bDObjectInfo == null) {
                                                str3 = null;
                                            } else {
                                                str3 = bDObjectInfo.mEncryptionMeta;
                                            }
                                            sb3.append((Object) str3);
                                            sb3.append(", what: ");
                                            sb3.append(i);
                                            sb3.append(", parameter: ");
                                            sb3.append(j2);
                                            String strRelease3 = StringBuilderCache.release(sb3);
                                            C2318031Fhe.LIZIZ("EffectPlatformUploader", strRelease3, null);
                                            booleanRef.element = true;
                                            IEffectPlatformUploadListener<AddCustomizedEffectResponse> iEffectPlatformUploadListener2 = iEffectPlatformUploadListener;
                                            if (iEffectPlatformUploadListener2 != null) {
                                                iEffectPlatformUploadListener2.onFail(new AddCustomizedEffectResponse(0, null, null, effectZipPath, str), new ExceptionResult(new NetException(-1, strRelease3)));
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    if (bDObjectInfo == null) {
                                        return;
                                    }
                                    if (bDObjectInfo.mFileIndex == 0) {
                                        objectRef2.element = bDObjectInfo.mImageTosKey;
                                    }
                                    if (bDObjectInfo.mFileIndex != 1) {
                                        return;
                                    }
                                    objectRef.element = bDObjectInfo.mImageTosKey;
                                    return;
                                }
                                if (bDObjectInfo != null) {
                                    lValueOf2 = Long.valueOf(bDObjectInfo.mProgress);
                                }
                                C2318031Fhe.LIZ("EffectPlatformUploader", Intrinsics.stringPlus("progress: ", lValueOf2));
                                IEffectPlatformUploadListener<AddCustomizedEffectResponse> iEffectPlatformUploadListener3 = iEffectPlatformUploadListener;
                                if (iEffectPlatformUploadListener3 == null) {
                                    return;
                                }
                                iEffectPlatformUploadListener3.LIZ();
                                return;
                            }
                            if (booleanRef.element) {
                                return;
                            }
                            String str4 = objectRef2.element;
                            if (str4 != null && !StringsKt__StringsKt.isBlank(str4)) {
                                try {
                                    objCreateFailure = C2315281FdD.LJFF(effectZipPath);
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.u.eff1.upl.EffectPlatformExtKt$uploadCustomizedEffect$uploader$1$1", "ono", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                String str5 = "";
                                if (Result.m1872isFailureimpl(objCreateFailure)) {
                                    objCreateFailure = "";
                                }
                                String str6 = (String) objCreateFailure;
                                if (str6 != null && !StringsKt__StringsKt.isBlank(str6)) {
                                    String str7 = objectRef.element;
                                    if (str7 == null || StringsKt__StringsKt.isBlank(str7)) {
                                        i2 = 1;
                                    }
                                    int i3 = i2 ^ 1;
                                    EffectPlatform effectPlatform2 = effectPlatform;
                                    long j3 = j;
                                    String str8 = effectId;
                                    String str9 = effectSourceId;
                                    String str10 = objectRef2.element;
                                    Intrinsics.checkNotNull(str10);
                                    String str11 = str10;
                                    if (str6 != null) {
                                        str5 = str6;
                                    }
                                    String str12 = objectRef.element;
                                    String str13 = this.LJIIJ;
                                    Map<String, ? extends Object> map2 = map;
                                    final String str14 = effectZipPath;
                                    final String str15 = str;
                                    final IEffectPlatformUploadListener<AddCustomizedEffectResponse> iEffectPlatformUploadListener4 = iEffectPlatformUploadListener;
                                    effectPlatform2.LIZ(j3, str8, str9, 1, str11, str5, i3, str12, str13, map2, new IEffectPlatformBaseListener<AddCustomizedEffectResponse>() { // from class: X.1Fhz
                                        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                                        public final void onSuccess(AddCustomizedEffectResponse addCustomizedEffectResponse) {
                                            AddCustomizedEffectResponse response = addCustomizedEffectResponse;
                                            Intrinsics.checkNotNullParameter(response, "response");
                                            response.setEffectZipPath(str14);
                                            response.setIconPath(str15);
                                            IEffectPlatformUploadListener<AddCustomizedEffectResponse> iEffectPlatformUploadListener5 = iEffectPlatformUploadListener4;
                                            if (iEffectPlatformUploadListener5 != null) {
                                                iEffectPlatformUploadListener5.onSuccess(response);
                                            }
                                        }

                                        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                                        public final void onFail(AddCustomizedEffectResponse addCustomizedEffectResponse, ExceptionResult exception) {
                                            AddCustomizedEffectResponse addCustomizedEffectResponse2;
                                            AddCustomizedEffectResponse addCustomizedEffectResponse3 = addCustomizedEffectResponse;
                                            Intrinsics.checkNotNullParameter(exception, "exception");
                                            if (addCustomizedEffectResponse3 == null) {
                                                addCustomizedEffectResponse2 = new AddCustomizedEffectResponse(0, null, null, null, null);
                                            } else {
                                                addCustomizedEffectResponse2 = addCustomizedEffectResponse3;
                                            }
                                            addCustomizedEffectResponse2.setEffectZipPath(str14);
                                            addCustomizedEffectResponse2.setIconPath(str15);
                                            IEffectPlatformUploadListener<AddCustomizedEffectResponse> iEffectPlatformUploadListener5 = iEffectPlatformUploadListener4;
                                            if (iEffectPlatformUploadListener5 != null) {
                                                iEffectPlatformUploadListener5.onFail(addCustomizedEffectResponse3, exception);
                                            }
                                        }
                                    });
                                    return;
                                }
                                IEffectPlatformUploadListener<AddCustomizedEffectResponse> iEffectPlatformUploadListener5 = iEffectPlatformUploadListener;
                                if (iEffectPlatformUploadListener5 != null) {
                                    iEffectPlatformUploadListener5.onFail(new AddCustomizedEffectResponse(0, null, null, effectZipPath, str), new ExceptionResult(new NetException(-3, "get md5 failed")));
                                    return;
                                }
                                return;
                            }
                            IEffectPlatformUploadListener<AddCustomizedEffectResponse> iEffectPlatformUploadListener6 = iEffectPlatformUploadListener;
                            if (iEffectPlatformUploadListener6 != null) {
                                iEffectPlatformUploadListener6.onFail(new AddCustomizedEffectResponse(0, null, null, effectZipPath, str), new ExceptionResult(new NetException(-2, "effectOId is null")));
                            }
                        }
                    });
                    String id = C2316971Ffw.LIZ();
                    Intrinsics.checkNotNullParameter(id, "id");
                    C1263560isR.LIZ.put(id, bDObjectUploader);
                    bDObjectUploader.start();
                    return id;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
            C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("effectZipPath: ");
            sb2.append(effectZipPath);
            sb2.append(" is not exist");
            String strRelease2 = StringBuilderCache.release(sb2);
            c2318031Fhe2.getClass();
            C2318031Fhe.LIZIZ("EffectPlatformUploader", strRelease2, null);
            iEffectPlatformUploadListener.onFail(null, new ExceptionResult(new IllegalArgumentException("effectZipPath is not exist")));
            return "";
        }
        iEffectPlatformUploadListener.onFail(null, C2316551FfG.LJIIIZ());
        return "";
    }

    @Override // X.C0GDR
    public final void LJJLIIIJILLIZJL(int i, int i2, int i3, IFetchCategoryEffectListener iFetchCategoryEffectListener, String str, String str2, String str3, Map map, boolean z) {
        this.a.LIZLLL(i, i2, i3, iFetchCategoryEffectListener, str, str2, str3, map, z);
    }

    @Override // X.C0GU1
    public final void LJJIIZ(final int i, final int i2, final int i3, C413300G2j c413300G2j, final String str, final String str2, final String str3, final Map map, boolean z) {
        final IFetchCategoryEffectListener iFetchCategoryEffectListenerLIZ = c413300G2j;
        final C2316551FfG c2316551FfG = this.a;
        if (c2316551FfG.LIZ && c2316551FfG.LIZIZ != null) {
            if (!(iFetchCategoryEffectListenerLIZ instanceof C1370560lf1)) {
                iFetchCategoryEffectListenerLIZ = C1370560lf1.LIZ(str, str2, i, i2, iFetchCategoryEffectListenerLIZ, z, true, true, map);
            }
            if (z) {
                c2316551FfG.LIZIZ.fetchCategoryPagingEffectFromCache(str, str2, i, i2, i3, str3, map, new IFetchCategoryEffectListener() { // from class: X.1Ffm
                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(CategoryPageModel categoryPageModel) {
                        iFetchCategoryEffectListenerLIZ.onSuccess(categoryPageModel);
                    }

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener
                    public final void onFail(com.ss.android.ugc.effectmanager.common.task.ExceptionResult exceptionResult) {
                        c2316551FfG.LIZIZ.fetchCategoryPagingEffect(str, str2, i, i2, i3, str3, map, iFetchCategoryEffectListenerLIZ);
                    }
                });
                return;
            } else {
                c2316551FfG.LIZIZ.fetchCategoryPagingEffect(str, str2, i, i2, i3, str3, map, iFetchCategoryEffectListenerLIZ);
                return;
            }
        }
        iFetchCategoryEffectListenerLIZ.onFail(C2316551FfG.LJIIIIZZ());
    }

    @Override // X.C0GU1, X.C0GDR
    public final void LJIILIIL(String str, boolean z, String str2, int i, int i2, int i3, String str3, boolean z2, boolean z3, IFetchPanelInfoListener iFetchPanelInfoListener) {
        IFetchPanelInfoListener iFetchPanelInfoListenerLIZIZ = iFetchPanelInfoListener;
        C2316551FfG c2316551FfG = this.a;
        if (!c2316551FfG.LIZ) {
            iFetchPanelInfoListenerLIZIZ.onFail(C2316551FfG.LJIIIIZZ());
            return;
        }
        String str4 = str;
        if (!(iFetchPanelInfoListenerLIZIZ instanceof C1370510lew)) {
            str4 = str4;
            iFetchPanelInfoListenerLIZIZ = C1370510lew.LIZIZ(str4, iFetchPanelInfoListenerLIZIZ, z2, z, true, true);
        }
        HashMap map = new HashMap(C2316551FfG.LJIIJ());
        if (z3) {
            map.put("is_on_success_current_thread", ProfileManager.VERSION);
        }
        c2316551FfG.LIZIZ.fetchPanelInfoPagingChecked(str4, str2, i, i2, i3, str3, z2, map, iFetchPanelInfoListenerLIZIZ);
    }

    @Override // X.C0GU1
    public final String LJJJJL(final long j, final String effectId, final String effectSourceId, final String effectZipPath, final boolean z, final String str, C2316901Ffp uploaderConfig, final Map map, String[] strArr, final String[] strArr2, final C0GU3 c0gu3) {
        EffectManager effectManager;
        Object obj;
        final long jLongValue;
        List listMutableListOf;
        String str2;
        Long l;
        C2316551FfG c2316551FfG = this.a;
        if (c2316551FfG.LIZ && (effectManager = c2316551FfG.LIZIZ) != null) {
            final EffectPlatform effectPlatform = effectManager.getEffectPlatform();
            Intrinsics.checkNotNullParameter(effectPlatform, "<this>");
            Intrinsics.checkNotNullParameter(effectId, "effectId");
            Intrinsics.checkNotNullParameter(effectSourceId, "effectSourceId");
            Intrinsics.checkNotNullParameter(effectZipPath, "effectZipPath");
            Intrinsics.checkNotNullParameter(uploaderConfig, "uploaderConfig");
            if (map != null) {
                obj = map.get("startTime");
            } else {
                obj = null;
            }
            if ((obj instanceof Long) && (l = (Long) obj) != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            if (!StringsKt__StringsKt.isBlank(effectZipPath) && new File(effectZipPath).exists()) {
                char c2 = 0;
                if (str != null && !StringsKt__StringsKt.isBlank(str) && new File(str).exists()) {
                    listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(effectZipPath, str);
                } else {
                    C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("iconPath: ");
                    sb.append(str);
                    sb.append(" is not exist");
                    String strRelease = StringBuilderCache.release(sb);
                    c2318031Fhe.getClass();
                    C2318031Fhe.LIZIZ("EffectPlatformUploader", strRelease, null);
                    c2 = 0;
                    listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(effectZipPath);
                }
                if (strArr != null && strArr.length != 0 && new File(strArr[c2]).exists()) {
                    listMutableListOf.add(strArr[c2]);
                } else {
                    C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("coverPath: ");
                    if (strArr != null && strArr.length != 0) {
                        str2 = "is not exist";
                    } else {
                        str2 = "empty";
                    }
                    sb2.append(str2);
                    String strRelease2 = StringBuilderCache.release(sb2);
                    c2318031Fhe2.getClass();
                    C2318031Fhe.LIZIZ("EffectPlatformUploader", strRelease2, null);
                }
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                BDObjectUploader bDObjectUploader = new BDObjectUploader();
                bDObjectUploader.setTopAccessKey(uploaderConfig.LIZ);
                bDObjectUploader.setTopSecretKey(uploaderConfig.LIZIZ);
                bDObjectUploader.setTopSessionToken(uploaderConfig.LIZJ);
                bDObjectUploader.setSpaceName(uploaderConfig.LIZLLL);
                bDObjectUploader.setUploadDomain(uploaderConfig.LJ);
                bDObjectUploader.setNetworkType(403, uploaderConfig.LJFF);
                bDObjectUploader.setNetworkType(404, uploaderConfig.LJI);
                bDObjectUploader.setOpenBoe(uploaderConfig.LJII);
                bDObjectUploader.setFilePath(listMutableListOf.size(), (String[]) listMutableListOf.toArray(new String[0]));
                bDObjectUploader.setListener(new BDObjectUploaderListener() { // from class: X.1Fhx
                    public final /* synthetic */ String LJIILL = null;

                    @Override // com.ss.bduploader.BDObjectUploaderListener
                    public final int objectUploadCheckNetState(int i, int i2) {
                        return 1;
                    }

                    @Override // com.ss.bduploader.BDObjectUploaderListener
                    public final void onLog(int i, int i2, String str3) {
                        C2318031Fhe c2318031Fhe3 = C2318031Fhe.LIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("what: ");
                        sb3.append(i);
                        sb3.append(", code: ");
                        sb3.append(i2);
                        sb3.append(", info: ");
                        sb3.append(str3);
                        String strRelease3 = StringBuilderCache.release(sb3);
                        c2318031Fhe3.getClass();
                        C2318031Fhe.LIZ("EffectPlatformUploader", strRelease3);
                    }

                    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r1v46, types: [T, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r1v47, types: [T, java.lang.String] */
                    @Override // com.ss.bduploader.BDObjectUploaderListener
                    public final void onNotify(int i, long j2, BDObjectInfo bDObjectInfo) {
                        Object objCreateFailure;
                        int i2;
                        int i3;
                        Map<String, ? extends Object> linkedHashMap;
                        String[] strArr3;
                        Long lValueOf;
                        String str3;
                        String str4;
                        C2318031Fhe c2318031Fhe3 = C2318031Fhe.LIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(bDObjectInfo);
                        sb3.append(i);
                        sb3.append(j2);
                        String strRelease3 = StringBuilderCache.release(sb3);
                        c2318031Fhe3.getClass();
                        C2318031Fhe.LIZ("EffectPlatformUploader", strRelease3);
                        if (i != 0) {
                            Long lValueOf2 = null;
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 6) {
                                        if (i == 7) {
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append("errorcode: ");
                                            if (bDObjectInfo != null) {
                                                lValueOf = Long.valueOf(bDObjectInfo.mErrorCode);
                                            } else {
                                                lValueOf = null;
                                            }
                                            sb4.append(lValueOf);
                                            sb4.append(", mMetaInfo: ");
                                            if (bDObjectInfo != null) {
                                                str3 = bDObjectInfo.mMetaInfo;
                                            } else {
                                                str3 = null;
                                            }
                                            sb4.append(str3);
                                            sb4.append(", mEncryptionMeta: ");
                                            if (bDObjectInfo != null) {
                                                str4 = bDObjectInfo.mEncryptionMeta;
                                            } else {
                                                str4 = null;
                                            }
                                            sb4.append(str4);
                                            sb4.append(", what: ");
                                            sb4.append(i);
                                            sb4.append(", parameter: ");
                                            sb4.append(j2);
                                            String strRelease4 = StringBuilderCache.release(sb4);
                                            C2318031Fhe.LIZIZ("EffectPlatformUploader", strRelease4, null);
                                            booleanRef.element = true;
                                            IEffectPlatformUploadListener<AddCustomizedEffectResponse> iEffectPlatformUploadListener = c0gu3;
                                            if (iEffectPlatformUploadListener != null) {
                                                iEffectPlatformUploadListener.onFail(new AddCustomizedEffectResponse(0, null, null, effectZipPath, str), new ExceptionResult(new NetException(-2002, strRelease4)));
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    if (bDObjectInfo == null) {
                                        return;
                                    }
                                    if (bDObjectInfo.mFileIndex == 0) {
                                        objectRef2.element = bDObjectInfo.mImageTosKey;
                                    }
                                    if (bDObjectInfo.mFileIndex == 1) {
                                        objectRef.element = bDObjectInfo.mImageTosKey;
                                    }
                                    if (bDObjectInfo.mFileIndex != 2) {
                                        return;
                                    }
                                    objectRef3.element = bDObjectInfo.mImageTosKey;
                                    return;
                                }
                                AICreationCustomizedPropUploadExtKt.LIZ(1, 1, System.currentTimeMillis() - jLongValue, effectSourceId, -2002, effectId, strArr2, z);
                                return;
                            }
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("progress: ");
                            if (bDObjectInfo != null) {
                                lValueOf2 = Long.valueOf(bDObjectInfo.mProgress);
                            }
                            sb5.append(lValueOf2);
                            C2318031Fhe.LIZ("EffectPlatformUploader", StringBuilderCache.release(sb5));
                            IEffectPlatformUploadListener<AddCustomizedEffectResponse> iEffectPlatformUploadListener2 = c0gu3;
                            if (iEffectPlatformUploadListener2 == null) {
                                return;
                            }
                            iEffectPlatformUploadListener2.LIZ();
                            return;
                        }
                        if (booleanRef.element) {
                            return;
                        }
                        String str5 = objectRef2.element;
                        if (str5 != null && !StringsKt__StringsKt.isBlank(str5)) {
                            try {
                                objCreateFailure = C2315281FdD.LJFF(effectZipPath);
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.eff1.AICreationCustomizedPropUploadExtKt$uploadAICreationCustomizedEffect$uploader$1$1", "ono", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            String str6 = "";
                            if (Result.m1872isFailureimpl(objCreateFailure)) {
                                objCreateFailure = "";
                            }
                            String str7 = (String) objCreateFailure;
                            if (str7 != null && !StringsKt__StringsKt.isBlank(str7)) {
                                AICreationCustomizedPropUploadExtKt.LIZ(1, 0, System.currentTimeMillis() - jLongValue, effectSourceId, null, effectId, strArr2, z);
                                String str8 = objectRef.element;
                                if (str8 != null && !StringsKt__StringsKt.isBlank(str8)) {
                                    i2 = 0;
                                } else {
                                    i2 = 1;
                                }
                                int i4 = i2 ^ 1;
                                String str9 = objectRef3.element;
                                if (str9 != null && !StringsKt__StringsKt.isBlank(str9)) {
                                    i3 = 0;
                                } else {
                                    i3 = 1;
                                }
                                int i5 = i3 ^ 1;
                                Map<String, Object> map2 = map;
                                if (map2 == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(map2)) == null) {
                                    linkedHashMap = new LinkedHashMap<>();
                                }
                                Ref.ObjectRef<String> objectRef4 = objectRef3;
                                String[] strArr4 = strArr2;
                                linkedHashMap.put("cover_url_type", Integer.valueOf(i5));
                                String str10 = objectRef4.element;
                                if (str10 != null) {
                                    strArr3 = new String[]{str10};
                                } else {
                                    strArr3 = new String[0];
                                }
                                linkedHashMap.put("cover_icon", strArr3);
                                if (strArr4 == null) {
                                    strArr4 = new String[0];
                                }
                                linkedHashMap.put("keywords", strArr4);
                                EffectPlatform effectPlatform2 = effectPlatform;
                                long j3 = j;
                                String str11 = effectId;
                                String str12 = effectSourceId;
                                String str13 = objectRef2.element;
                                Intrinsics.checkNotNull(str13);
                                String str14 = str13;
                                if (str7 != null) {
                                    str6 = str7;
                                }
                                String str15 = objectRef.element;
                                String str16 = this.LJIILL;
                                final String str17 = effectZipPath;
                                final String str18 = str;
                                final IEffectPlatformUploadListener<AddCustomizedEffectResponse> iEffectPlatformUploadListener3 = c0gu3;
                                final long j4 = jLongValue;
                                final String str19 = effectSourceId;
                                final String str20 = effectId;
                                final String[] strArr5 = strArr2;
                                final boolean z2 = z;
                                effectPlatform2.LIZ(j3, str11, str12, 1, str14, str6, i4, str15, str16, linkedHashMap, new IEffectPlatformBaseListener<AddCustomizedEffectResponse>() { // from class: X.1Fhw
                                    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                                    public final void onSuccess(AddCustomizedEffectResponse addCustomizedEffectResponse) {
                                        AddCustomizedEffectResponse response = addCustomizedEffectResponse;
                                        Intrinsics.checkNotNullParameter(response, "response");
                                        response.setEffectZipPath(str17);
                                        response.setIconPath(str18);
                                        IEffectPlatformUploadListener<AddCustomizedEffectResponse> iEffectPlatformUploadListener4 = iEffectPlatformUploadListener3;
                                        if (iEffectPlatformUploadListener4 != null) {
                                            iEffectPlatformUploadListener4.onSuccess(response);
                                        }
                                        AICreationCustomizedPropUploadExtKt.LIZ(2, 0, System.currentTimeMillis() - j4, str19, null, str20, strArr5, z2);
                                    }

                                    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                                    public final void onFail(AddCustomizedEffectResponse addCustomizedEffectResponse, ExceptionResult exception) {
                                        AddCustomizedEffectResponse addCustomizedEffectResponse2 = addCustomizedEffectResponse;
                                        Intrinsics.checkNotNullParameter(exception, "exception");
                                        if (addCustomizedEffectResponse2 == null) {
                                            addCustomizedEffectResponse2 = new AddCustomizedEffectResponse(0, null, null, null, null);
                                        }
                                        addCustomizedEffectResponse2.setEffectZipPath(str17);
                                        addCustomizedEffectResponse2.setIconPath(str18);
                                        IEffectPlatformUploadListener<AddCustomizedEffectResponse> iEffectPlatformUploadListener4 = iEffectPlatformUploadListener3;
                                        if (iEffectPlatformUploadListener4 != null) {
                                            iEffectPlatformUploadListener4.onFail(addCustomizedEffectResponse2, exception);
                                        }
                                        AICreationCustomizedPropUploadExtKt.LIZ(2, 1, System.currentTimeMillis() - j4, str19, Integer.valueOf(exception.LIZ), str20, strArr5, z2);
                                    }
                                });
                                return;
                            }
                            IEffectPlatformUploadListener<AddCustomizedEffectResponse> iEffectPlatformUploadListener4 = c0gu3;
                            if (iEffectPlatformUploadListener4 != null) {
                                iEffectPlatformUploadListener4.onFail(new AddCustomizedEffectResponse(0, null, null, effectZipPath, str), new ExceptionResult(new NetException(-2004, "get md5 failed")));
                            }
                            AICreationCustomizedPropUploadExtKt.LIZ(1, 1, System.currentTimeMillis() - jLongValue, effectSourceId, -2004, effectId, strArr2, z);
                            return;
                        }
                        IEffectPlatformUploadListener<AddCustomizedEffectResponse> iEffectPlatformUploadListener5 = c0gu3;
                        if (iEffectPlatformUploadListener5 != null) {
                            iEffectPlatformUploadListener5.onFail(new AddCustomizedEffectResponse(0, null, null, effectZipPath, str), new ExceptionResult(new NetException(-2003, "effectOId is null")));
                        }
                        AICreationCustomizedPropUploadExtKt.LIZ(1, 1, System.currentTimeMillis() - jLongValue, effectSourceId, -2003, effectId, strArr2, z);
                    }
                });
                String strLIZ = C2316971Ffw.LIZ();
                bDObjectUploader.start();
                return strLIZ;
            }
            C2318031Fhe c2318031Fhe3 = C2318031Fhe.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("effectZipPath: ");
            sb3.append(effectZipPath);
            sb3.append(" is not exist");
            String strRelease3 = StringBuilderCache.release(sb3);
            c2318031Fhe3.getClass();
            C2318031Fhe.LIZIZ("EffectPlatformUploader", strRelease3, null);
            ExceptionResult exceptionResult = new ExceptionResult(new IllegalArgumentException("effectZipPath is not exist"));
            exceptionResult.LIZ = -2001;
            c0gu3.onFail(null, exceptionResult);
            AICreationCustomizedPropUploadExtKt.LIZ(1, 1, System.currentTimeMillis() - jLongValue, effectSourceId, -2001, effectId, strArr2, z);
            return "";
        }
        c0gu3.onFail(null, C2316551FfG.LJIIIZ());
        return "";
    }
}
