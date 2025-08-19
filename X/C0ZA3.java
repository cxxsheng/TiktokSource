package X;

import Y.AObjectS159S0100000_21;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.partshow.widget.ScrollState;
import com.ss.android.ugc.aweme.partshow.widget.SearchPartShowLayout;
import com.ss.android.ugc.aweme.partshow.widget.SearchPartShowScrollHelper;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ZA3, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZA3 extends BaseModule implements C0Z4L {
    public C0Z4H<C898510Z6o> d;
    public SearchPartShowLayout e;
    public boolean f = true;
    public final AObjectS159S0100000_21 g = new AObjectS159S0100000_21(this, 374);

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object next;
        C1178010geS searchPartShowGestureHandleManager;
        SearchPartShowScrollHelper searchPartShowScrollHelper;
        MutableLiveData<ScrollState> mutableLiveData;
        Object next2;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        if (C1170560gSR.LIZIZ(moduleContext.LIZJ)) {
            Object obj = null;
            if (this.d == null) {
                Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next2 = it.next();
                        if (next2 == null || (next2 instanceof C0Z4H)) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                if (!(next2 instanceof C0Z4H)) {
                    next2 = null;
                }
                this.d = (C0Z4H) next2;
            }
            C0Z4H<C898510Z6o> c0z4h = this.d;
            if (c0z4h != null) {
                c0z4h.LJLJJL(this);
            }
            this.e = (SearchPartShowLayout) moduleContext.LIZJ.findViewById(R.id.xdp);
            Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (next instanceof C0Z4H) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof C0Z4H) {
                obj = next;
            }
            C0Z4H c0z4h2 = (C0Z4H) obj;
            if (c0z4h2 != null) {
                c0z4h2.LJJIIZI(moduleContext.LIZIZ, new AObjectS159S0100000_21(moduleContext, 373));
            }
            SearchPartShowLayout searchPartShowLayout = this.e;
            if (searchPartShowLayout != null && (searchPartShowGestureHandleManager = searchPartShowLayout.getSearchPartShowGestureHandleManager()) != null && (searchPartShowScrollHelper = searchPartShowGestureHandleManager.LIZLLL) != null && (mutableLiveData = searchPartShowScrollHelper.LIZJ) != null) {
                mutableLiveData.observe(moduleContext.LIZJ, this.g);
            }
        }
    }

    @Override // X.C0Z4L
    public final void LLLLLZL(RequestType requestType, ResponseType responseType, Map<String, Object> params) throws JSONException {
        FragmentActivity fragmentActivity;
        FragmentActivity fragmentActivity2;
        boolean zAreEqual;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        C1178010geS searchPartShowGestureHandleManager;
        MutableLiveData<Boolean> mutableLiveData;
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        Intrinsics.checkNotNullParameter(params, "params");
        C0ZHL c0zhlB0 = B0();
        String str = null;
        if (c0zhlB0 != null) {
            fragmentActivity = c0zhlB0.LIZJ;
        } else {
            fragmentActivity = null;
        }
        if (C1170560gSR.LIZIZ(fragmentActivity)) {
            RequestType requestType2 = RequestType.REFRESH;
            String str2 = ProfileManager.VERSION;
            if (requestType == requestType2) {
                C0ZHL c0zhlB02 = B0();
                if (c0zhlB02 != null) {
                    fragmentActivity2 = c0zhlB02.LIZJ;
                } else {
                    fragmentActivity2 = null;
                }
                C1163530gH6 c1163530gH6LIZ = C880720Ya3.LIZ(fragmentActivity2);
                if (c1163530gH6LIZ != null && (function0 = c1163530gH6LIZ.d) != null) {
                    function0.invoke();
                }
                SearchPartShowLayout searchPartShowLayout = this.e;
                if (searchPartShowLayout != null && (searchPartShowGestureHandleManager = searchPartShowLayout.getSearchPartShowGestureHandleManager()) != null && (mutableLiveData = searchPartShowGestureHandleManager.LIZJ) != null) {
                    zAreEqual = Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE);
                } else {
                    zAreEqual = false;
                }
                this.f = zAreEqual;
                Object obj = params.get("client_engine_extra");
                if (obj instanceof String) {
                    str = (String) obj;
                }
                boolean z = this.f;
                try {
                    if (str != null) {
                        JSONObject jSONObject = new JSONObject(str);
                        jSONObject.put("half_screen_enable", !z);
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    } else {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("half_screen_enable", !z);
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                    }
                    Intrinsics.checkNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.par11.h.sea310", "ahalscrenapar", "java/lang/Exception", ProfileManager.VERSION);
                    if (str == null) {
                        str = "";
                    }
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = str;
                }
                params.put("client_engine_extra", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                return;
            }
            if (this.f) {
                str2 = "0";
            }
            params.put("half_screen_loadmore", str2);
        }
    }
}
