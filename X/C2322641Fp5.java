package X;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletPerfClient;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.hunter.ability.ApiType;
import com.bytedance.ies.hunter.ability.HunterBindStartEventAbility;
import com.bytedance.ies.hunter.ability.HunterClientDataProcessors;
import com.bytedance.ies.hunter.ability.HunterDecodeBundleAbility;
import com.bytedance.ies.hunter.ability.HunterLoadStateAbility;
import com.bytedance.ies.hunter.ability.HunterLynxPreciseExposeAbility;
import com.bytedance.ies.hunter.ability.HunterSchemaProcessors;
import com.bytedance.ies.hunter.ability.HunterStorageDataProcessors;
import com.bytedance.ies.hunter.ability.IHunterAbility;
import com.bytedance.ies.hunter.ability.IHunterAbilityService;
import com.bytedance.ies.hunter.ability.IHunterLifecycle;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.base.IHunterUri;
import com.bytedance.ies.hunter.base.IHunterViewController;
import com.bytedance.ies.hunter.data.HunterConfig;
import com.bytedance.ies.hunter.model.HunterBindParams;
import com.bytedance.ies.hunter.model.HunterCreateViewParams;
import com.bytedance.ies.hunter.model.HunterLoadParams;
import com.bytedance.ies.hunter.model.HunterProcessParams;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.ugc.aweme.hunter.HunterViewControllerImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.TemplateBundle;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fp5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2322641Fp5 {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List<? extends com.bytedance.ies.hunter.ability.IHunterAbility>] */
    public static List LIZ(HunterContext hunterContext) {
        ?? arrayList;
        List<IHunterLifecycle> list;
        if (hunterContext == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        LinkedList linkedList = new LinkedList();
        HunterConfig hunterConfig = hunterContext.LIZLLL;
        if (hunterConfig == null || (arrayList = hunterConfig.LJIIJ) == 0) {
            arrayList = new ArrayList();
            arrayList.add(new HunterSchemaProcessors());
            arrayList.add(new HunterClientDataProcessors());
            arrayList.add(new HunterLoadStateAbility());
            arrayList.add(new HunterBindStartEventAbility());
            arrayList.add(new HunterStorageDataProcessors());
            arrayList.add(new HunterLynxPreciseExposeAbility());
            arrayList.add(new HunterDecodeBundleAbility());
            arrayList.add(new IHunterAbility() { // from class: X.1Fp6
                public static final /* synthetic */ int b = 0;
                public HunterContext a;

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final IAnnieXLifeCycle getAnnieXLifecycle() {
                    return null;
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onLoadFail(Throwable th) {
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onDestroy() {
                    IHunterAbility.DefaultImpls.onDestroy(this);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onJSRuntimeReady() {
                    IHunterAbility.DefaultImpls.onJSRuntimeReady(this);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterAbility
                public final String getAbilityId() {
                    return IHunterAbility.DefaultImpls.getAbilityId(this);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final IBulletLifeCycle getBulletLifecycle() {
                    return IHunterAbility.DefaultImpls.getBulletLifecycle(this);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final IBulletPerfClient getBulletPerfClient() {
                    return IHunterAbility.DefaultImpls.getBulletPerfClient(this);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterAbility
                public final List<View> getChildViews() {
                    return IHunterAbility.DefaultImpls.getChildViews(this);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterAbility
                public final boolean matchRules(HunterContext hunterContext2) {
                    this.a = hunterContext2;
                    return true;
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onHunterBind(HunterContext hunterContext2) {
                    IHunterAbility.DefaultImpls.onHunterBind(this, hunterContext2);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onHunterBindEnd(HunterBindParams hunterBindParams) {
                    IHunterAbility.DefaultImpls.onHunterBindEnd(this, hunterBindParams);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onHunterCreateViewEnd(HunterCreateViewParams hunterCreateViewParams) {
                    IHunterAbility.DefaultImpls.onHunterCreateViewEnd(this, hunterCreateViewParams);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onHunterCreateViewStart(HunterCreateViewParams hunterCreateViewParams) {
                    IHunterAbility.DefaultImpls.onHunterCreateViewStart(this, hunterCreateViewParams);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onHunterLoadEnd(HunterLoadParams hunterLoadParams) {
                    IHunterAbility.DefaultImpls.onHunterLoadEnd(this, hunterLoadParams);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onHunterLoadStart(HunterLoadParams hunterLoadParams) {
                    IHunterAbility.DefaultImpls.onHunterLoadStart(this, hunterLoadParams);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                @Deprecated(message = "废弃，不建议使用")
                public final void onHunterProcessContextProviderFactory(ContextProviderFactory contextProviderFactory) {
                    IHunterAbility.DefaultImpls.onHunterProcessContextProviderFactory(this, contextProviderFactory);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onHunterProcessEnd(HunterProcessParams hunterProcessParams) {
                    IHunterAbility.DefaultImpls.onHunterProcessEnd(this, hunterProcessParams);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onHunterProcessStart(HunterProcessParams hunterProcessParams) {
                    IHunterAbility.DefaultImpls.onHunterProcessStart(this, hunterProcessParams);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onHunterProcessTemplateData(LynxInitDataWrapper lynxInitDataWrapper) {
                    IHunterAbility.DefaultImpls.onHunterProcessTemplateData(this, lynxInitDataWrapper);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onHunterProcessUri(IHunterUri iHunterUri) {
                    IHunterAbility.DefaultImpls.onHunterProcessUri(this, iHunterUri);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onLoadSuccess(String str) {
                    IHunterAbility.DefaultImpls.onLoadSuccess(this, str);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterAbility
                public final void processRawSchema(IHunterUri iHunterUri) {
                    IHunterAbility.DefaultImpls.processRawSchema(this, iHunterUri);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                @Deprecated(message = "废弃，不建议使用")
                public final void LLIZ(Bundle bundle) {
                    Intrinsics.checkNotNullParameter(bundle, "bundle");
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onHunterBindStart(HunterBindParams params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    C21326618Rh.LIZ(this.a, new C18N9(ApiType.CONTAINER, "container"));
                }
            });
            arrayList.add(new IHunterAbility() { // from class: X.1Fp4
                public HunterContext a;

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final IAnnieXLifeCycle getAnnieXLifecycle() {
                    return null;
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onLoadFail(Throwable th) {
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onDestroy() {
                    IHunterAbility.DefaultImpls.onDestroy(this);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onJSRuntimeReady() {
                    IHunterAbility.DefaultImpls.onJSRuntimeReady(this);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterAbility
                public final String getAbilityId() {
                    return IHunterAbility.DefaultImpls.getAbilityId(this);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final IBulletLifeCycle getBulletLifecycle() {
                    return IHunterAbility.DefaultImpls.getBulletLifecycle(this);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final IBulletPerfClient getBulletPerfClient() {
                    return IHunterAbility.DefaultImpls.getBulletPerfClient(this);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterAbility
                public final List<View> getChildViews() {
                    return IHunterAbility.DefaultImpls.getChildViews(this);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onHunterBind(HunterContext hunterContext2) {
                    this.a = hunterContext2;
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onHunterBindEnd(HunterBindParams hunterBindParams) {
                    IHunterAbility.DefaultImpls.onHunterBindEnd(this, hunterBindParams);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onHunterBindStart(HunterBindParams hunterBindParams) {
                    IHunterAbility.DefaultImpls.onHunterBindStart(this, hunterBindParams);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onHunterCreateViewEnd(HunterCreateViewParams hunterCreateViewParams) {
                    IHunterAbility.DefaultImpls.onHunterCreateViewEnd(this, hunterCreateViewParams);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onHunterCreateViewStart(HunterCreateViewParams hunterCreateViewParams) {
                    IHunterAbility.DefaultImpls.onHunterCreateViewStart(this, hunterCreateViewParams);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onHunterLoadEnd(HunterLoadParams hunterLoadParams) {
                    IHunterAbility.DefaultImpls.onHunterLoadEnd(this, hunterLoadParams);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                @Deprecated(message = "废弃，不建议使用")
                public final void onHunterProcessContextProviderFactory(ContextProviderFactory contextProviderFactory) {
                    IHunterAbility.DefaultImpls.onHunterProcessContextProviderFactory(this, contextProviderFactory);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onHunterProcessEnd(HunterProcessParams hunterProcessParams) {
                    IHunterAbility.DefaultImpls.onHunterProcessEnd(this, hunterProcessParams);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onHunterProcessStart(HunterProcessParams hunterProcessParams) {
                    IHunterAbility.DefaultImpls.onHunterProcessStart(this, hunterProcessParams);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onHunterProcessTemplateData(LynxInitDataWrapper lynxInitDataWrapper) {
                    IHunterAbility.DefaultImpls.onHunterProcessTemplateData(this, lynxInitDataWrapper);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onHunterProcessUri(IHunterUri iHunterUri) {
                    IHunterAbility.DefaultImpls.onHunterProcessUri(this, iHunterUri);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onLoadSuccess(String str) {
                    IHunterAbility.DefaultImpls.onLoadSuccess(this, str);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterAbility
                public final void processRawSchema(IHunterUri iHunterUri) {
                    IHunterAbility.DefaultImpls.processRawSchema(this, iHunterUri);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                @Deprecated(message = "废弃，不建议使用")
                public final void LLIZ(Bundle bundle) {
                    Intrinsics.checkNotNullParameter(bundle, "bundle");
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterAbility
                public final boolean matchRules(HunterContext hunterContext2) {
                    return IHunterAbility.DefaultImpls.matchRules(this, hunterContext2);
                }

                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                public final void onHunterLoadStart(HunterLoadParams params) {
                    IHunterUri iHunterUri;
                    IHunterViewController iHunterViewControllerLIZIZ;
                    String channel;
                    String bundle;
                    String strLIZJ;
                    String strLIZJ2;
                    Intrinsics.checkNotNullParameter(params, "params");
                    HunterContext hunterContext2 = this.a;
                    String strLIZJ3 = null;
                    if (hunterContext2 != null) {
                        iHunterUri = hunterContext2.LJIIL;
                    } else {
                        iHunterUri = null;
                    }
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHunterViewController.class, false);
                    if (serviceFromMap != null) {
                        iHunterViewControllerLIZIZ = (IHunterViewController) serviceFromMap;
                    } else {
                        iHunterViewControllerLIZIZ = HunterViewControllerImpl.LIZIZ();
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    if (iHunterUri != null) {
                        channel = iHunterUri.getChannel();
                    } else {
                        channel = null;
                    }
                    sb.append(channel);
                    sb.append('/');
                    if (iHunterUri != null) {
                        bundle = iHunterUri.getBundle();
                    } else {
                        bundle = null;
                    }
                    sb.append(bundle);
                    String strRelease = StringBuilderCache.release(sb);
                    if (iHunterUri != null) {
                        strLIZJ = iHunterUri.LIZJ("hunter_pre_active_channel");
                        strLIZJ2 = iHunterUri.LIZJ("hunter_pre_active_action");
                        strLIZJ3 = iHunterUri.LIZJ("hunter_pre_active_deploy_type");
                    } else {
                        strLIZJ = null;
                        strLIZJ2 = null;
                    }
                    iHunterViewControllerLIZIZ.LIZ(strRelease, strLIZJ, strLIZJ2, strLIZJ3);
                }
            });
            if (C1561920qdf.LIZJ) {
                arrayList.add(new IHunterAbility() { // from class: X.1For
                    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                    public final IAnnieXLifeCycle getAnnieXLifecycle() {
                        return null;
                    }

                    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                    public final void onDestroy() {
                        IHunterAbility.DefaultImpls.onDestroy(this);
                    }

                    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                    public final void onJSRuntimeReady() {
                        IHunterAbility.DefaultImpls.onJSRuntimeReady(this);
                    }

                    @Override // com.bytedance.ies.hunter.ability.IHunterAbility
                    public final String getAbilityId() {
                        return IHunterAbility.DefaultImpls.getAbilityId(this);
                    }

                    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                    public final IBulletLifeCycle getBulletLifecycle() {
                        return IHunterAbility.DefaultImpls.getBulletLifecycle(this);
                    }

                    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                    public final IBulletPerfClient getBulletPerfClient() {
                        return IHunterAbility.DefaultImpls.getBulletPerfClient(this);
                    }

                    @Override // com.bytedance.ies.hunter.ability.IHunterAbility
                    public final List<View> getChildViews() {
                        return IHunterAbility.DefaultImpls.getChildViews(this);
                    }

                    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                    public final void LLIZ(Bundle bundle) {
                        Intrinsics.checkNotNullParameter(bundle, "bundle");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onHunterProcessBundle: ");
                        sb.append(bundle);
                        C1536150py6.LIZ(StringBuilderCache.release(sb));
                    }

                    @Override // com.bytedance.ies.hunter.ability.IHunterAbility
                    public final boolean matchRules(HunterContext hunterContext2) {
                        Uri uri;
                        if (hunterContext2 == null || (uri = hunterContext2.LIZIZ) == null || C1561980qdl.LIZ(uri).length() <= 0) {
                            return false;
                        }
                        return true;
                    }

                    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                    public final void onHunterBind(HunterContext hunterContext2) {
                        IHunterAbility.DefaultImpls.onHunterBind(this, hunterContext2);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onHunterBind: ");
                        sb.append(hunterContext2);
                        C1536150py6.LIZ(StringBuilderCache.release(sb));
                    }

                    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                    public final void onHunterBindEnd(HunterBindParams params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        IHunterAbility.DefaultImpls.onHunterBindEnd(this, params);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onHunterBindEnd: ");
                        sb.append(params);
                        C1536150py6.LIZ(StringBuilderCache.release(sb));
                    }

                    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                    public final void onHunterBindStart(HunterBindParams params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        IHunterAbility.DefaultImpls.onHunterBindStart(this, params);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onHunterBindStart: ");
                        sb.append(params);
                        C1536150py6.LIZ(StringBuilderCache.release(sb));
                    }

                    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                    public final void onHunterCreateViewEnd(HunterCreateViewParams params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        IHunterAbility.DefaultImpls.onHunterCreateViewEnd(this, params);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onHunterCreateViewEnd: ");
                        sb.append(params);
                        C1536150py6.LIZ(StringBuilderCache.release(sb));
                    }

                    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                    public final void onHunterCreateViewStart(HunterCreateViewParams params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        IHunterAbility.DefaultImpls.onHunterCreateViewStart(this, params);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onHunterCreateViewStart: ");
                        sb.append(params);
                        C1536150py6.LIZ(StringBuilderCache.release(sb));
                    }

                    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                    public final void onHunterLoadEnd(HunterLoadParams params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        IHunterAbility.DefaultImpls.onHunterLoadEnd(this, params);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onHunterLoadEnd: ");
                        sb.append(params);
                        C1536150py6.LIZ(StringBuilderCache.release(sb));
                    }

                    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                    public final void onHunterLoadStart(HunterLoadParams params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        IHunterAbility.DefaultImpls.onHunterLoadStart(this, params);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onHunterLoadStart: ");
                        sb.append(params);
                        C1536150py6.LIZ(StringBuilderCache.release(sb));
                    }

                    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                    public final void onHunterProcessEnd(HunterProcessParams params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        IHunterAbility.DefaultImpls.onHunterProcessEnd(this, params);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onHunterProcessEnd: ");
                        sb.append(params);
                        C1536150py6.LIZ(StringBuilderCache.release(sb));
                    }

                    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                    public final void onHunterProcessStart(HunterProcessParams params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        IHunterAbility.DefaultImpls.onHunterProcessStart(this, params);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onHunterProcessStart: ");
                        sb.append(params);
                        C1536150py6.LIZ(StringBuilderCache.release(sb));
                    }

                    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                    public final void onHunterProcessUri(IHunterUri iHunterUri) {
                        String url;
                        IHunterAbility.DefaultImpls.onHunterProcessUri(this, iHunterUri);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onHunterProcessUri: ");
                        if (iHunterUri != null) {
                            url = iHunterUri.getUrl();
                        } else {
                            url = null;
                        }
                        sb.append(url);
                        C1536150py6.LIZ(StringBuilderCache.release(sb));
                    }

                    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                    public final void onLoadFail(Throwable th) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onLoadFail: ");
                        sb.append(th);
                        C1536150py6.LIZ(StringBuilderCache.release(sb));
                    }

                    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                    public final void onLoadSuccess(String str) {
                        IHunterAbility.DefaultImpls.onLoadSuccess(this, str);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onLoadSuccess: ");
                        sb.append(str);
                        C1536150py6.LIZ(StringBuilderCache.release(sb));
                    }

                    @Override // com.bytedance.ies.hunter.ability.IHunterAbility
                    public final void processRawSchema(IHunterUri rawUri) {
                        Intrinsics.checkNotNullParameter(rawUri, "rawUri");
                        IHunterAbility.DefaultImpls.processRawSchema(this, rawUri);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("processRawSchema: ");
                        sb.append(rawUri.getUrl());
                        C1536150py6.LIZ(StringBuilderCache.release(sb));
                    }

                    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                    public final void onHunterProcessContextProviderFactory(ContextProviderFactory contextProviderFactory) {
                        TemplateBundle templateBundle;
                        String url;
                        Integer numValueOf;
                        Boolean boolValueOf;
                        Map<String, Object> extraInfo;
                        IHunterAbility.DefaultImpls.onHunterProcessContextProviderFactory(this, contextProviderFactory);
                        String errorMessage = null;
                        if (contextProviderFactory != null) {
                            templateBundle = (TemplateBundle) contextProviderFactory.provideInstance(TemplateBundle.class);
                        } else {
                            templateBundle = null;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onHunterProcessContextProviderFactory: ");
                        sb.append(templateBundle);
                        sb.append("(url = ");
                        if (templateBundle != null) {
                            url = templateBundle.getUrl();
                        } else {
                            url = null;
                        }
                        sb.append(url);
                        sb.append(", size = ");
                        if (templateBundle != null) {
                            numValueOf = Integer.valueOf(templateBundle.getTemplateSize());
                        } else {
                            numValueOf = null;
                        }
                        sb.append(numValueOf);
                        sb.append(", isValid = ");
                        if (templateBundle != null) {
                            boolValueOf = Boolean.valueOf(templateBundle.isValid());
                        } else {
                            boolValueOf = null;
                        }
                        sb.append(boolValueOf);
                        sb.append(", extra = ");
                        if (templateBundle != null) {
                            extraInfo = templateBundle.getExtraInfo();
                        } else {
                            extraInfo = null;
                        }
                        sb.append(extraInfo);
                        sb.append(", error = ");
                        if (templateBundle != null) {
                            errorMessage = templateBundle.getErrorMessage();
                        }
                        sb.append(errorMessage);
                        sb.append(", )");
                        C1536150py6.LIZ(StringBuilderCache.release(sb));
                    }

                    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                    public final void onHunterProcessTemplateData(LynxInitDataWrapper lynxInitDataWrapper) {
                        String str;
                        Map<String, Object> dataProxy;
                        IHunterAbility.DefaultImpls.onHunterProcessTemplateData(this, lynxInitDataWrapper);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("initData: ");
                        if (lynxInitDataWrapper != null) {
                            str = lynxInitDataWrapper.LIZIZ;
                        } else {
                            str = null;
                        }
                        sb.append(str);
                        C1536150py6.LIZ(StringBuilderCache.release(sb));
                        if (lynxInitDataWrapper != null && (dataProxy = lynxInitDataWrapper.getDataProxy()) != null) {
                            for (Map.Entry<String, Object> entry : dataProxy.entrySet()) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("key: ");
                                sb2.append(entry.getKey());
                                sb2.append(", value: ");
                                sb2.append(entry.getValue());
                                C1536150py6.LIZ(StringBuilderCache.release(sb2));
                            }
                        }
                    }
                });
            }
            List<? extends IHunterAbility> list2 = C1561920qdf.LJIIIIZZ;
            if (list2 != null) {
                arrayList.addAll(list2);
            }
            ServiceManager.get();
            Set setCom_bytedance_ies_hunter_ability_IHunterAbilityService = MonsterSingleTon.com_bytedance_ies_hunter_ability_IHunterAbilityService(false);
            if (setCom_bytedance_ies_hunter_ability_IHunterAbilityService != null) {
                Iterator it = setCom_bytedance_ies_hunter_ability_IHunterAbilityService.iterator();
                while (it.hasNext()) {
                    arrayList.addAll(((IHunterAbilityService) it.next()).LIZ());
                }
            }
        }
        linkedList.addAll(arrayList);
        IHunterAbility iHunterAbility = hunterContext.LJ;
        if (iHunterAbility != null) {
            linkedList.add(iHunterAbility);
        }
        HunterConfig hunterConfig2 = hunterContext.LIZLLL;
        if (hunterConfig2 != null && (list = hunterConfig2.LJIIIZ) != null) {
            for (Object obj : list) {
                if (obj instanceof IHunterAbility) {
                    linkedList.add(obj);
                }
            }
        }
        return linkedList;
    }
}
