package X;

import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.browser.webview.PageInfo;
import com.bytedance.ug.sdk.luckycat.impl.lynx.CloseType;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger;
import com.bytedance.ug.sdk.luckycat.impl.model.ContainerType;
import com.bytedance.ug.sdk.luckycat.impl.model.PageLoadReason;
import com.bytedance.ug.sdk.luckycat.impl.model.SchemaUIConfig;
import com.bytedance.ug.sdk.luckycat.service.ILynxPopupCallback;
import com.bytedance.ug.sdk.luckycat.service.flower.IFlowerService;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0g60, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1156650g60 implements InterfaceC1152050fya, InterfaceC1150110fvS {
    public InterfaceC1152050fya a;
    public final String b;
    public String c;
    public final SchemaUIConfig d;
    public InterfaceC1155450g44 e;
    public Map<String, Object> f;
    public final C1157710g7i g;
    public InterfaceC1156690g64 h;
    public boolean i;
    public final FragmentActivity j;
    public final String k;
    public final ILynxPopupCallback l;

    /* renamed from: m, reason: collision with root package name */
    public final JSONObject f2964m;

    @Override // X.InterfaceC1152050fya
    public final boolean enableAutoRetry() {
        return false;
    }

    @Override // X.InterfaceC1150110fvS
    public final void handleMsg(Message message) {
    }

    @Override // X.InterfaceC1152050fya
    public final boolean isTab() {
        return false;
    }

    @Override // X.InterfaceC1152050fya
    public final boolean isThisFragmentSelected() {
        return false;
    }

    @Override // X.InterfaceC1152050fya
    public final void onPageReady(boolean z) {
    }

    @Override // X.InterfaceC1152050fya
    public final String getContainerID() {
        return this.b;
    }

    @Override // X.InterfaceC1152050fya
    public final String getCurrentUrl() {
        return this.c;
    }

    @Override // X.InterfaceC1152050fya
    public final InterfaceC1155450g44 getLuckyCatView() {
        return this.e;
    }

    @Override // X.InterfaceC1152050fya
    public final String getSchema() {
        return this.k;
    }

    @Override // X.InterfaceC1152050fya
    public final C1157710g7i getViewPageHook() {
        return this.g;
    }

    @Override // X.InterfaceC1152050fya
    public final boolean isPageVisible() {
        return this.i;
    }

    @Override // X.InterfaceC1152050fya
    public final Bundle getExtra() {
        return new Bundle();
    }

    @Override // X.InterfaceC1152050fya
    public final boolean isDebug() {
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        return luckyCatConfigManager.isDebug();
    }

    @Override // X.InterfaceC1152050fya
    public final void close(CloseType closeType) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("close popup by real popup container: is null ");
        if (this.a == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
        InterfaceC1152050fya interfaceC1152050fya = this.a;
        if (interfaceC1152050fya != null) {
            interfaceC1152050fya.close(closeType);
        }
        ILynxPopupCallback iLynxPopupCallback = this.l;
        if (iLynxPopupCallback != null) {
            iLynxPopupCallback.onClose(closeType.getValue());
        }
    }

    @Override // X.InterfaceC1152050fya
    public final void loadUrl(PageLoadReason pageLoadReason) throws JSONException {
        Object objCreateFailure;
        JSONObject injectData;
        Iterator<String> itKeys;
        PageInfo pageInfo;
        String strReplaceUrl = C1155850g4i.b.replaceUrl(this.c, false);
        if (!TextUtils.isEmpty(strReplaceUrl) && (!Intrinsics.areEqual(this.c, strReplaceUrl))) {
            this.c = strReplaceUrl;
            C1157710g7i c1157710g7i = this.g;
            if (c1157710g7i != null && (pageInfo = c1157710g7i.c) != null) {
                pageInfo.LIZIZ = strReplaceUrl;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("new url ");
            sb.append(this.c);
            StringBuilderCache.release(sb);
        }
        this.g.LJIILLIIL(this.c, pageLoadReason);
        ILynxPopupCallback iLynxPopupCallback = this.l;
        if (iLynxPopupCallback != null) {
            iLynxPopupCallback.onStartLoad();
        }
        InterfaceC1157170g6q interfaceC1157170g6q = (InterfaceC1157170g6q) UgServiceMgr.get(InterfaceC1157170g6q.class);
        JSONObject injectData2 = null;
        if (interfaceC1157170g6q != null) {
            injectData2 = interfaceC1157170g6q.getInjectData(this.c, false);
        }
        InterfaceC1155450g44 interfaceC1155450g44 = this.e;
        if (interfaceC1155450g44 != null) {
            JSONObject jSONObjectLIZIZ = C451001iT.LIZIZ(injectData2, this.f2964m);
            Intrinsics.checkExpressionValueIsNotNull(jSONObjectLIZIZ, "JsonUtils.mergeJSONObjec…njectData, extraInitData)");
            interfaceC1155450g44.LIZ(jSONObjectLIZIZ);
        }
        FragmentActivity fragmentActivity = this.j;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IFlowerService iFlowerService = (IFlowerService) UgServiceMgr.get(IFlowerService.class);
        if (iFlowerService != null) {
            linkedHashMap.putAll(iFlowerService.getGlobalProperties(this.j));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        String str = this.k;
        if (str != null) {
            StringsKt__StringsKt.isBlank(str);
        }
        Uri url = Uri.parse(this.k);
        Intrinsics.checkExpressionValueIsNotNull(url, "url");
        Set<String> queryParameterNames = url.getQueryParameterNames();
        if (queryParameterNames != null) {
            for (String str2 : queryParameterNames) {
                if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                    linkedHashMap2.put(str2, url.getQueryParameter(str2));
                }
            }
        }
        String str3 = this.c;
        if (str3 != null) {
            StringsKt__StringsKt.isBlank(str3);
        }
        Uri url2 = Uri.parse(this.c);
        Intrinsics.checkExpressionValueIsNotNull(url2, "url");
        Set<String> queryParameterNames2 = url2.getQueryParameterNames();
        if (queryParameterNames2 != null) {
            for (String str4 : queryParameterNames2) {
                if (str4 != null && !StringsKt__StringsKt.isBlank(str4)) {
                    linkedHashMap2.put(str4, url2.getQueryParameter(str4));
                }
            }
        }
        linkedHashMap.put("queryItems", linkedHashMap2);
        linkedHashMap.putAll(C1155430g42.LIZIZ.generateLynxGlobalProperties(fragmentActivity));
        InterfaceC1157170g6q interfaceC1157170g6q2 = (InterfaceC1157170g6q) UgServiceMgr.get(InterfaceC1157170g6q.class);
        if (interfaceC1157170g6q2 != null && (injectData = interfaceC1157170g6q2.getInjectData(this.c, false)) != null && (itKeys = injectData.keys()) != null) {
            while (itKeys.hasNext()) {
                String it = itKeys.next();
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                linkedHashMap.put(it, injectData.opt(it));
            }
        }
        linkedHashMap.put("containerID", this.b);
        InterfaceC1155450g44 interfaceC1155450g442 = this.e;
        if (interfaceC1155450g442 != null) {
            interfaceC1155450g442.setGlobalProps(linkedHashMap);
        }
        this.f = linkedHashMap;
        String str5 = this.c;
        if (str5 != null && (!StringsKt__StringsKt.isBlank(str5))) {
            InterfaceC1155450g44 interfaceC1155450g443 = this.e;
            if (interfaceC1155450g443 != null) {
                interfaceC1155450g443.loadUrl(str5);
            }
            try {
                objCreateFailure = Boolean.valueOf(Uri.parse(this.k).getBooleanQueryParameter("disable_prefetch", false));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.ly.fak5", "lour", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Boolean bool = Boolean.FALSE;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = bool;
            }
            if (!((Boolean) objCreateFailure).booleanValue()) {
                InterfaceC1157240g6x interfaceC1157240g6x = (InterfaceC1157240g6x) UgServiceMgr.get(InterfaceC1157240g6x.class);
                if (interfaceC1157240g6x != null) {
                    interfaceC1157240g6x.LIZIZ(str5);
                    return;
                }
                return;
            }
            C1160410gC4.LIZJ("LuckyCatLynxFragment", "disable prefetch. schema = " + this.k);
        }
    }

    public C1156650g60(FragmentActivity fragmentActivity, String str, ILynxPopupCallback iLynxPopupCallback, JSONObject jSONObject) throws JSONException {
        boolean zBooleanValue;
        this.j = fragmentActivity;
        this.k = str;
        this.l = iLynxPopupCallback;
        this.f2964m = jSONObject;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
        this.b = string;
        this.c = "";
        this.f = new LinkedHashMap();
        final String str2 = this.b;
        C1157710g7i c1157710g7i = new C1157710g7i(str2) { // from class: X.0g62
            @Override // X.C1157710g7i
            public final void LJIILL(int i, String str3, boolean z) throws JSONException {
                super.LJIILL(i, str3, z);
                InterfaceC1156690g64 interfaceC1156690g64 = this.j.h;
                if (interfaceC1156690g64 != null) {
                    interfaceC1156690g64.LIZ(i, z);
                }
                this.j.h = null;
            }
        };
        this.g = c1157710g7i;
        String strLJFF = C1155470g46.LJFF(str);
        this.c = strLJFF != null ? strLJFF : "";
        SchemaUIConfig schemaUIConfigCreateConfig = SchemaUIConfig.createConfig(str);
        this.d = schemaUIConfigCreateConfig;
        LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
        luckyCatSettingsManger.getClass();
        Object objLJIIJ = luckyCatSettingsManger.LJIIJ("common", "enable_lynx_popup_prelaod");
        if (objLJIIJ instanceof Boolean) {
            zBooleanValue = ((Boolean) objLJIIJ).booleanValue();
        } else {
            zBooleanValue = true;
        }
        if (!zBooleanValue && schemaUIConfigCreateConfig != null) {
            schemaUIConfigCreateConfig.setPreloadPopup(false);
        }
        ContainerType containerType = ContainerType.LYNX_POPUP;
        c1157710g7i.e = false;
        c1157710g7i.g = containerType;
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        if (luckyCatConfigManager.isLynxInited()) {
            InterfaceC1155450g44 lynxView = C1155430g42.LIZIZ.getLynxView(fragmentActivity, this, new C1155420g41(this), null, c1157710g7i, str, true);
            this.e = lynxView;
            if (lynxView != null) {
                lynxView.initView();
            }
            if (schemaUIConfigCreateConfig != null && schemaUIConfigCreateConfig.isPreloadPopup()) {
                C1160410gC4.LIZJ("luckycat_lynx_popup", "pre load popup");
                loadUrl(PageLoadReason.NEW_PAGE);
            }
        }
    }
}
