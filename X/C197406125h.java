package X;

import android.content.SharedPreferences;
import android.net.Uri;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.common.utils.Sp;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.helper.performance.PerConfigProvider;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.125h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197406125h extends AbstractC197420125v implements C12BW {
    public static final C129L o;
    public static final boolean p;
    public static final boolean q;
    public static final ArrayList<String> r;
    public final /* synthetic */ C0X5B c;
    public ViewGroup d;
    public ViewGroup e;
    public HybridCard f;
    public HybridCard g;
    public String h;
    public float i;
    public float j;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public long f4000m;
    public boolean n;

    @Override // X.C12BW
    public final void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.c.autoDispose(disposable);
    }

    @Override // X.AbstractC197420125v
    public final void LJFF() {
        HybridCard hybridCard = this.f;
        if (hybridCard != null) {
            hybridCard.release();
        }
        HybridCard hybridCard2 = this.g;
        if (hybridCard2 != null) {
            hybridCard2.release();
        }
    }

    public static String LJIIJJI() {
        StringBuilder sb = new StringBuilder("");
        Iterator<String> it = r.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            String next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String str = next;
            if (sb.length() > 0) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb.append(str);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "let(...)");
        return string;
    }

    @Override // X.AbstractC197420125v
    public final void LJIIIZ() {
        HybridCard hybridCard;
        if (p && (hybridCard = this.g) != null) {
            ViewGroup viewGroup = this.e;
            if (viewGroup == null) {
                C197347123a.LIZLLL("CloudGameDebugPanelHelper", "detachLynxView, parentView == null");
            } else {
                try {
                    if (viewGroup.indexOfChild(hybridCard) != -1) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, hybridCard);
                    } else {
                        C197347123a.LIZLLL("CloudGameDebugPanelHelper", "detachLynxView fail, lynx view is not in the parent View");
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.g.cl.h.clo27", "det4lyv", "java/lang/Throwable", ProfileManager.VERSION);
                    C197347123a.LIZIZ("CloudGameDebugPanelHelper", "detachLynxView error", th);
                }
            }
            hybridCard.release();
            this.g = null;
        }
    }

    public final void LJIIL() {
        HybridCard hybridCardLJIIJJI;
        if (!p) {
            return;
        }
        if (!r.isEmpty()) {
            if (this.f == null && (hybridCardLJIIJJI = this.a.LJIILJJIL.LJIIJJI(LJIIJ(o.LIZ()), null)) != null) {
                this.f = hybridCardLJIIJJI;
                ViewGroup viewGroup = this.d;
                if (viewGroup != null) {
                    viewGroup.addView(hybridCardLJIIJJI, new FrameLayout.LayoutParams(-1, -1));
                }
                hybridCardLJIIJJI.load(null, null);
            }
            HybridCard hybridCard = this.f;
            if (hybridCard != null) {
                hybridCard.setVisibility(0);
                return;
            }
            return;
        }
        HybridCard hybridCard2 = this.f;
        if (hybridCard2 == null) {
            return;
        }
        hybridCard2.setVisibility(8);
    }

    static {
        boolean z;
        Object objNewInstance;
        C129L value = new SettingKey<C129L>() { // from class: X.129M
            {
                new C129L();
                new C129L();
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        C129L c129l = value;
        o = c129l;
        if (!c129l.LIZLLL() && !c129l.LIZJ()) {
            z = false;
        } else {
            z = true;
        }
        p = z;
        q = c129l.LIZLLL();
        ArrayList<String> arrayList = new ArrayList<>();
        SharedPreferences sharedPreferencesLIZIZ = Sp.LIZIZ();
        if (String.class == String.class) {
            objNewInstance = C1791230wbW.LIZLLL(sharedPreferencesLIZIZ, "key_debug_panel_show_list");
        } else {
            Object obj = null;
            if (String.class == Boolean.class) {
                Boolean boolValueOf = Boolean.valueOf(C1791230wbW.LJFF(sharedPreferencesLIZIZ, "key_debug_panel_show_list", false));
                if (boolValueOf instanceof String) {
                    obj = boolValueOf;
                }
                objNewInstance = (String) obj;
            } else if (String.class == Float.class) {
                Float fValueOf = Float.valueOf(C1791230wbW.LIZ(sharedPreferencesLIZIZ, "key_debug_panel_show_list"));
                if (fValueOf instanceof String) {
                    obj = fValueOf;
                }
                objNewInstance = (String) obj;
            } else if (String.class == Long.class) {
                Long lValueOf = Long.valueOf(C1791230wbW.LIZJ(sharedPreferencesLIZIZ, "key_debug_panel_show_list"));
                if (lValueOf instanceof String) {
                    obj = lValueOf;
                }
                objNewInstance = (String) obj;
            } else if (String.class == Integer.class) {
                Integer numValueOf = Integer.valueOf(C1791230wbW.LIZIZ(sharedPreferencesLIZIZ, "key_debug_panel_show_list"));
                if (numValueOf instanceof String) {
                    obj = numValueOf;
                }
                objNewInstance = (String) obj;
            } else if (Set.class.isAssignableFrom(String.class)) {
                Set<String> setLJ = C1791230wbW.LJ(sharedPreferencesLIZIZ, "key_debug_panel_show_list", new HashSet());
                if (setLJ instanceof String) {
                    obj = setLJ;
                }
                objNewInstance = (String) obj;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("return type no support ");
                sb.append(Reflection.getOrCreateKotlinClass(String.class));
                C1EWE.LIZIZ(6, "Sp", StringBuilderCache.release(sb));
                objNewInstance = String.class.newInstance();
            }
        }
        String str = (String) objNewInstance;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("init, showFuncStr = ");
        sb2.append(str);
        C197347123a.LIZLLL("CloudGameDebugPanelHelper", StringBuilderCache.release(sb2));
        if (str != null && str.length() > 0) {
            arrayList.addAll(StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
        }
        r = arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C197406125h(AnonymousClass1258 middleWire) {
        super(middleWire);
        Intrinsics.checkNotNullParameter(middleWire, "middleWire");
        this.c = new C0X5B();
    }

    public static String LJIIJ(String str) {
        String str2;
        if (str == null) {
            return "";
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        if (q) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        String string = builderBuildUpon.appendQueryParameter("is_internal", str2).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void LJIILIIL(boolean z) {
        HybridCard hybridCardLJIIJJI;
        if (!p) {
            return;
        }
        if (z) {
            if (this.g == null && (hybridCardLJIIJJI = this.a.LJIILJJIL.LJIIJJI(LJIIJ(o.LIZIZ()), null)) != null) {
                this.g = hybridCardLJIIJJI;
                ViewGroup viewGroup = this.e;
                if (viewGroup != null) {
                    viewGroup.addView(hybridCardLJIIJJI, new FrameLayout.LayoutParams(-1, -1));
                }
                hybridCardLJIIJJI.load(null, null);
            }
            HybridCard hybridCard = this.g;
            if (hybridCard != null) {
                hybridCard.setVisibility(0);
                return;
            }
            return;
        }
        HybridCard hybridCard2 = this.g;
        if (hybridCard2 == null) {
            return;
        }
        hybridCard2.setVisibility(8);
    }

    @Override // X.AbstractC197420125v
    public void onPerformanceEvent(C197415125q c197415125q) {
        Long lValueOf;
        Object obj;
        String strLJIIIZ;
        Integer numValueOf;
        C19758012Bz c19758012BzLJJJJLI;
        PerConfigProvider perConfigProvider;
        IXPlayApiForLive iXPlayApiForLiveLJFF;
        C124W c124wLIZJ;
        C124W c124wLIZJ2;
        super.onPerformanceEvent(c197415125q);
        if (!p || c197415125q == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ua", HostProxy.getHostService().getUserService().user().getCurrentUserId());
            jSONObject.put("did", HostProxy.getHostService().getHostContext().getDeviceId());
            jSONObject.put("ad_channel", this.h);
            InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
            Unit unit = null;
            if (interfaceC197421125w != null && (c124wLIZJ2 = C197349123c.LIZJ(interfaceC197421125w)) != null) {
                lValueOf = Long.valueOf(c124wLIZJ2.f.LIZJ);
            } else {
                lValueOf = null;
            }
            jSONObject.put("playTime", lValueOf);
            JSONObject jSONObject2 = new JSONObject();
            InterfaceC197421125w interfaceC197421125w2 = this.a.LIZ;
            if (interfaceC197421125w2 == null || (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w2)) == null || (obj = ((ConcurrentHashMap) c124wLIZJ.LJJJJZI()).get("enter_from")) == null) {
                obj = null;
            }
            jSONObject2.put("enterFrom", obj);
            InterfaceC197421125w interfaceC197421125w3 = this.a.LIZ;
            if (interfaceC197421125w3 != null && (iXPlayApiForLiveLJFF = interfaceC197421125w3.LJFF()) != null) {
                strLJIIIZ = iXPlayApiForLiveLJFF.LJIIIZ();
            } else {
                strLJIIIZ = null;
            }
            jSONObject2.put("supplierSdkType", strLJIIIZ);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("live_gmcp_performance_optimization_config", C1753206n1.LIZ(this.a.LJIIZILJ.LJIIJ()));
            int iLJIIL = this.a.LJIIZILJ.LJIIL();
            InterfaceC197421125w interfaceC197421125w4 = this.a.LIZ;
            if (interfaceC197421125w4 != null && (c19758012BzLJJJJLI = interfaceC197421125w4.LJJJJLI()) != null && (perConfigProvider = (PerConfigProvider) c19758012BzLJJJJLI.LIZIZ(Reflection.getOrCreateKotlinClass(PerConfigProvider.class))) != null) {
                numValueOf = Integer.valueOf(perConfigProvider.LJJJLIIL());
            } else {
                numValueOf = null;
            }
            JsonObject asJsonObject = new Gson().toJsonTree(c197415125q).getAsJsonObject();
            if (numValueOf != null) {
                asJsonObject.addProperty("targetBitrate", Integer.valueOf(numValueOf.intValue()));
            }
            asJsonObject.addProperty("targetFPS", Integer.valueOf(iLJIIL));
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("performance", asJsonObject.toString());
            jSONObject4.put("device", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            jSONObject4.put("container", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            jSONObject4.put("experience", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
            HybridCard hybridCard = this.g;
            if (hybridCard != null) {
                hybridCard.sendJsEvent("sendDebugEvent", jSONObject4);
            }
            HybridCard hybridCard2 = this.f;
            if (hybridCard2 != null) {
                hybridCard2.sendJsEvent("sendDebugEvent", jSONObject4);
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.h.clo27", "opere", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
