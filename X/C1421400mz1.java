package X;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory;
import com.bytedance.android.annie.api.bridge.FragmentStateFulProvider;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.android.annie.business.container.AnnieXLiveFragment;
import com.bytedance.android.live.browser.jsbridge.newmethods.UploadScreenMethod;
import com.bytedance.android.live.browser.webview.fragment.LiveAnnieFragment;
import com.bytedance.android.live.browser.webview.fragment.LiveAnnieXFragment;
import com.bytedance.android.live.room.api.ILiveShareService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.jsb.ExternalJsBridgeMethodInjector;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0mz1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1421400mz1 extends BaseJSBridgeMethodFactory {
    public static final C1421400mz1 LIZ = new C1421400mz1();
    public static final String LIZIZ = "JsBridgeFactoryForAnnie";

    @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
    public final String getBusinessType() {
        return LIZIZ;
    }

    @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
    public final Map<String, BaseStatelessMethod<?, ?>> provideStatelessMethods(IJSBridgeManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
    public final Map<String, IJavaMethod> provideLegacySpecifiedMethods(IJSBridgeManager manager) {
        JSBridgeManager jSBridgeManager;
        Activity activity;
        Intrinsics.checkNotNullParameter(manager, "manager");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if ((manager instanceof JSBridgeManager) && (activity = (jSBridgeManager = (JSBridgeManager) manager).getActivity()) != null) {
            linkedHashMap.put("share", ((ILiveShareService) ServiceManager.LJIIJ(ILiveShareService.class)).getShareMethod(new WeakReference<>(activity), jSBridgeManager.LJIJI));
        }
        return linkedHashMap;
    }

    @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
    public final Map<String, BaseStatefulMethod.Provider> provideStatefulSpecifiedMethods(final IJSBridgeManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (manager instanceof JSBridgeManager) {
            linkedHashMap.put("shareInfo", new BaseStatefulMethod.Provider() { // from class: X.0mz3
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return ((ILiveShareService) ServiceManager.LJIIJ(ILiveShareService.class)).getShareInfoMethod(((JSBridgeManager) manager).LJIJI);
                }
            });
            linkedHashMap.put("sharePanel", new BaseStatefulMethod.Provider() { // from class: X.0mz4
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return ((ILiveShareService) ServiceManager.LJIIJ(ILiveShareService.class)).getSharePanelMethod(((JSBridgeManager) manager).LJIJI);
                }
            });
            linkedHashMap.put("shareLive", new BaseStatefulMethod.Provider() { // from class: X.0mlI
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return ((ILiveShareService) ServiceManager.LJIIJ(ILiveShareService.class)).getShareLiveMethod();
                }
            });
        }
        return linkedHashMap;
    }

    @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
    public final Map<String, BaseStatefulMethod.Provider> provideStateFulFragmentMethods(HybridFragment fragment) {
        final LiveAnnieXFragment liveAnnieXFragment;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Map<String, BaseStatefulMethod.Provider> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("fullParamsSharePanel", new BaseStatefulMethod.Provider() { // from class: X.0mng
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return ((ILiveShareService) ServiceManager.LJIIJ(ILiveShareService.class)).getShareFullParamsMethod();
            }
        }), TuplesKt.to("uploadScreenshot", new BaseStatefulMethod.Provider() { // from class: X.0mz7
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new UploadScreenMethod();
            }
        }), TuplesKt.to("addAnchor", new BaseStatefulMethod.Provider() { // from class: X.06oM
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1761306oK();
            }
        }), TuplesKt.to("addTopicToPublish", new BaseStatefulMethod.Provider() { // from class: X.0mpR
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1415420mpN();
            }
        }));
        final LiveAnnieFragment liveAnnieFragment = null;
        if (fragment instanceof LiveAnnieFragment) {
            liveAnnieFragment = (LiveAnnieFragment) fragment;
        }
        if (liveAnnieFragment != null) {
            mapMutableMapOf.put("muteLiveRoom", new BaseStatefulMethod.Provider() { // from class: X.0myq
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1421250mym(liveAnnieFragment);
                }
            });
        }
        if ((fragment instanceof LiveAnnieXFragment) && (liveAnnieXFragment = (LiveAnnieXFragment) fragment) != null) {
            mapMutableMapOf.put("muteLiveRoom", new BaseStatefulMethod.Provider() { // from class: X.0myp
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1421250mym(liveAnnieXFragment);
                }
            });
        }
        return mapMutableMapOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
    public final Map<String, BaseStatelessMethod<?, ?>> provideStateLessFragmentMethods(HybridFragment fragment) {
        AnnieXLiveFragment annieXLiveFragment;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        LiveAnnieFragment liveAnnieFragment = null;
        try {
            if (fragment instanceof AnnieXLiveFragment) {
                annieXLiveFragment = (AnnieXLiveFragment) fragment;
            } else {
                annieXLiveFragment = null;
            }
            if (annieXLiveFragment != null) {
                annieXLiveFragment.registerWeakHolder(InterfaceC1421370myy.class, (InterfaceC1421370myy) fragment);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.jsb22", "pro12sta1lesfrmet5", "java/lang/Exception", ProfileManager.VERSION);
            e.getMessage();
        }
        if (fragment instanceof LiveAnnieFragment) {
            liveAnnieFragment = (LiveAnnieFragment) fragment;
        }
        if (liveAnnieFragment != null) {
            return MapsKt__MapsKt.mapOf(TuplesKt.to("showLiveFloatWindow", new C1421390mz0(liveAnnieFragment)), TuplesKt.to("hideLiveFloatWindow", new C1421380myz(liveAnnieFragment)), TuplesKt.to("isLiveFloatWindowShow", new C1421360myx(liveAnnieFragment)));
        }
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
    public final Map<String, FragmentStateFulProvider<? extends BaseStatefulMethod<?, ?>>> provideProxyStateFulFragmentMethods(Context context, HybridFragment fragment) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return provideProxyStateFulFragmentMethods(context, (Fragment) fragment);
    }

    @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
    public final Map<String, IJavaMethod> provideDialogFragmentLegacyMethods(Activity activity, HybridDialog dialogFragment) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("open_live", new C945680abj(new WeakReference(activity), dialogFragment)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
    public final Map<String, FragmentStateFulProvider<? extends BaseStatefulMethod<?, ?>>> provideProxyStateFulFragmentMethods(final Context context, final Fragment fragment) {
        InterfaceC1421440mz5 interfaceC1421440mz5;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Map<String, FragmentStateFulProvider<? extends BaseStatefulMethod<?, ?>>> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("phoneNumberPicker", new FragmentStateFulProvider<C1442660nXJ>() { // from class: X.0nRU
            @Override // com.bytedance.android.annie.api.bridge.FragmentStateFulProvider
            public final BaseStatefulMethod<?, ?> provideRealMethod() {
                return new C1442660nXJ(fragment);
            }

            @Override // com.bytedance.android.annie.api.bridge.FragmentStateFulProvider, com.bytedance.android.annie.api.container.HybridFragment.ILifeCycleListener
            public final void onActivityResult(int i, int i2, Intent intent) throws JSONException {
                String strReplaceAll;
                String string;
                C1442660nXJ mRealMethod = getMRealMethod();
                if (mRealMethod != null) {
                    Context context2 = context;
                    if (i == 998 && intent != null) {
                        try {
                            Uri data = intent.getData();
                            ContentResolver contentResolver = context2.getContentResolver();
                            Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = null;
                            if (data == null) {
                                strReplaceAll = null;
                                string = null;
                            } else {
                                strReplaceAll = null;
                                string = null;
                                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(contentResolver, data, new String[]{"display_name", "data1"}, null, null, null);
                            }
                            while (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext()) {
                                string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(C1442660nXJ.LJIIIIZZ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "display_name"));
                                strReplaceAll = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(C1442660nXJ.LJIIIIZZ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "data1"));
                            }
                            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                            if (strReplaceAll != null) {
                                strReplaceAll = strReplaceAll.replaceAll(Constants.ACCEPT_TIME_SEPARATOR_SERVER, " ").replaceAll(" ", "");
                            }
                            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(strReplaceAll)) {
                                try {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("name", string);
                                    jSONObject.put("phone", strReplaceAll);
                                    mRealMethod.finishWithResult(jSONObject);
                                    return;
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.get18", "cal1su", "org/json/JSONException", ProfileManager.VERSION);
                                    mRealMethod.finishWithFailure();
                                    return;
                                }
                            }
                            mRealMethod.finishWithFailure();
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.l.bro1.j.new.get18", "oacres", "java/lang/Exception", ProfileManager.VERSION);
                            mRealMethod.finishWithFailure();
                        }
                    }
                }
            }
        }), TuplesKt.to("ocrTakePhoto", new FragmentStateFulProvider<C1427780n9J>() { // from class: X.0mz9
            @Override // com.bytedance.android.annie.api.bridge.FragmentStateFulProvider
            public final BaseStatefulMethod<?, ?> provideRealMethod() {
                return new C1427780n9J(fragment);
            }

            @Override // com.bytedance.android.annie.api.bridge.FragmentStateFulProvider, com.bytedance.android.annie.api.container.HybridFragment.ILifeCycleListener
            public final void onActivityResult(int i, int i2, Intent intent) throws Throwable {
                C1427780n9J mRealMethod = getMRealMethod();
                if (mRealMethod != null) {
                    mRealMethod.onActivityResult(i, i2, intent);
                }
            }
        }));
        Iterator<T> it = ExternalJsBridgeMethodInjector.LIZ.getStatefulMethodsProvidersForFragmentScene().iterator();
        while (it.hasNext()) {
            for (final Map.Entry entry : ((Map) ((Function0) it.next()).invoke()).entrySet()) {
                if (((BaseStatefulMethod.Provider) entry.getValue()).provideMethod() instanceof InterfaceC1421440mz5) {
                    Object objProvideMethod = ((BaseStatefulMethod.Provider) entry.getValue()).provideMethod();
                    if ((objProvideMethod instanceof InterfaceC1421440mz5) && (interfaceC1421440mz5 = (InterfaceC1421440mz5) objProvideMethod) != null) {
                        interfaceC1421440mz5.setFragment(fragment);
                    }
                    mapMutableMapOf.put(entry.getKey(), new FragmentStateFulProvider<BaseStatefulMethod<?, ?>>() { // from class: X.0mz8
                        @Override // com.bytedance.android.annie.api.bridge.FragmentStateFulProvider
                        public final BaseStatefulMethod<?, ?> provideRealMethod() {
                            BaseStatefulMethod<?, ?> baseStatefulMethodProvideMethod = entry.getValue().provideMethod();
                            Intrinsics.checkNotNullExpressionValue(baseStatefulMethodProvideMethod, "provideMethod(...)");
                            return baseStatefulMethodProvideMethod;
                        }

                        @Override // com.bytedance.android.annie.api.bridge.FragmentStateFulProvider, com.bytedance.android.annie.api.container.HybridFragment.ILifeCycleListener
                        public final void onActivityResult(int i, int i2, Intent intent) {
                            InterfaceC1421440mz5 interfaceC1421440mz52;
                            Object mRealMethod = getMRealMethod();
                            if ((mRealMethod instanceof InterfaceC1421440mz5) && (interfaceC1421440mz52 = (InterfaceC1421440mz5) mRealMethod) != null) {
                                interfaceC1421440mz52.onActivityResult(i, i2, intent);
                            }
                        }
                    });
                }
            }
        }
        return mapMutableMapOf;
    }
}
