package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ITabSwitcher;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1BMz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2207981BMz implements ITabSwitcher {
    public final /* synthetic */ C2207971BMy a;

    public C2207981BMz(C2207971BMy c2207971BMy) {
        this.a = c2207971BMy;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ITabSwitcher
    public final boolean switchToTab(String str, TabRouteConfig tabRouteConfig) {
        return C1BL7.LIZIZ(this, str, tabRouteConfig);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ITabSwitcher
    public final boolean switchToTab(int i, TabRouteConfig tabRouteConfig) {
        return C1BL7.LIZ(this, i, tabRouteConfig);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ITabSwitcher
    public final boolean switchToTab(String tabId, Bundle args) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(args, "args");
        C2207911BMs c2207911BMs = this.a.LIZJ.LIZ;
        c2207911BMs.getClass();
        int size = ((ArrayList) c2207911BMs.LIZJ).size();
        int i = 0;
        while (true) {
            if (i < size) {
                if (Intrinsics.areEqual(((C2207911BMs) ((ArrayList) c2207911BMs.LIZJ).get(i)).LIZ, tabId)) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        return switchToTab(i, args);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ITabSwitcher
    public final boolean switchToTab(int i, Bundle args) {
        String str;
        String str2;
        Object objCreateFailure;
        String str3;
        C2207911BMs c2207911BMs;
        C2207911BMs c2207911BMs2;
        C2207911BMs c2207911BMs3;
        Intrinsics.checkNotNullParameter(args, "args");
        C2207911BMs c2207911BMsLIZIZ = this.a.LIZJ.LIZ.LIZIZ(i);
        String str4 = "";
        if (c2207911BMsLIZIZ == null || (str = c2207911BMsLIZIZ.LIZ) == null) {
            str = "";
        }
        int i2 = 0;
        if (str.length() > 0 && !C1BNC.LIZ(args, str)) {
            C1BN2.LIZIZ.LIZ("CommonTabManager", "TabGatewayManager return false");
            return false;
        }
        C2207971BMy c2207971BMy = this.a;
        if (c2207971BMy.LIZIZ != null) {
            C2207911BMs c2207911BMsLJIIIIZZ = c2207971BMy.LJIIIIZZ(false);
            if (c2207911BMsLJIIIIZZ == null || (str2 = c2207911BMsLJIIIIZZ.LIZ) == null) {
                str2 = "";
            }
            if (i >= 0 && i < ((ArrayList) this.a.LIZJ.LIZ.LIZJ).size()) {
                boolean z = args.getBoolean("smoothScroll");
                this.a.LJII = args;
                LinkedHashMap linkedHashMap = (LinkedHashMap) C1BOT.LIZ(args);
                String str5 = (String) linkedHashMap.get("parentTabId");
                if (TextUtils.isEmpty(str5)) {
                    if (c2207911BMsLJIIIIZZ != null && (c2207911BMs3 = c2207911BMsLJIIIIZZ.LIZIZ) != null) {
                        str5 = c2207911BMs3.LIZ;
                    } else {
                        str5 = null;
                    }
                }
                C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
                if (mPFTabChangeAbility != null) {
                    mPFTabChangeAbility.i71((String) linkedHashMap.get("enterType"), str5);
                }
                C2207911BMs c2207911BMs4 = this.a.LIZJ.LIZ;
                if (args.getBoolean("checkParentShowing", true)) {
                    C2207911BMs c2207911BMs5 = c2207911BMs4.LIZIZ;
                    if (c2207911BMs5 != null) {
                        c2207911BMs = c2207911BMs5.LIZLLL;
                    } else {
                        c2207911BMs = null;
                    }
                    if (!Intrinsics.areEqual(c2207911BMs4, c2207911BMs) && (c2207911BMs2 = this.a.LIZJ.LIZ.LIZIZ) != null) {
                        c2207911BMs2.LJI(args, c2207911BMs4.LIZ);
                    }
                }
                InterfaceC2207861BMn interfaceC2207861BMn = this.a.LIZIZ;
                if (interfaceC2207861BMn == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                    interfaceC2207861BMn = null;
                }
                interfaceC2207861BMn.setCurrentItem(i, z);
                C2207911BMs c2207911BMsLIZIZ2 = this.a.LIZJ.LIZ.LIZIZ(i);
                if (c2207911BMsLIZIZ2 != null && (str3 = c2207911BMsLIZIZ2.LIZ) != null) {
                    str4 = str3;
                }
                String string = args.getString("enterType");
                try {
                    if (!Intrinsics.areEqual(str2, str4)) {
                        i2 = 1;
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("currentTabId", str2);
                    jSONObject.put("targetTabId", str4);
                    jSONObject.put("switchType", string);
                    ApmAgent.monitorStatusAndEvent("monitor_home_tab_switch", i2, jSONObject, null, null);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.uti.hom31", "rtabsw", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Result.m1869exceptionOrNullimpl(objCreateFailure);
                return true;
            }
            return false;
        }
        return false;
    }
}
