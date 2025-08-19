package X;

import android.text.TextUtils;
import androidx.collection.RenamedLruCache;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.cocreate.panel.data.CoCreateProfileSceneDataManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19gP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21643819gP extends ViewModel {
    public final C23648098h<C21644019gR> a = new RenamedLruCache<String, HashMap<String, T>>() { // from class: X.098h
        @Override // androidx.collection.RenamedLruCache
        public final void entryRemoved(boolean z, String key, Object obj, Object obj2) {
            HashMap oldValue = (HashMap) obj;
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(oldValue, "oldValue");
            Iterator it = oldValue.entrySet().iterator();
            while (it.hasNext()) {
                Object value = ((Map.Entry) it.next()).getValue();
                if (value instanceof InterfaceC23649098i) {
                    ((InterfaceC23649098i) value).unBind();
                }
            }
        }
    };
    public final C23648098h<CoCreateProfileSceneDataManager> b = new RenamedLruCache<String, HashMap<String, T>>() { // from class: X.098h
        @Override // androidx.collection.RenamedLruCache
        public final void entryRemoved(boolean z, String key, Object obj, Object obj2) {
            HashMap oldValue = (HashMap) obj;
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(oldValue, "oldValue");
            Iterator it = oldValue.entrySet().iterator();
            while (it.hasNext()) {
                Object value = ((Map.Entry) it.next()).getValue();
                if (value instanceof InterfaceC23649098i) {
                    ((InterfaceC23649098i) value).unBind();
                }
            }
        }
    };
    public final C21644319gU c = new RenamedLruCache<String, C21643919gQ>() { // from class: X.19gU
        @Override // androidx.collection.RenamedLruCache
        public final void entryRemoved(boolean z, String key, C21643919gQ c21643919gQ, C21643919gQ c21643919gQ2) {
            C21643919gQ oldValue = c21643919gQ;
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(oldValue, "oldValue");
            oldValue.unBind();
        }
    };
    public final TransmitHandler d;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        evictAll();
        evictAll();
        evictAll();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.098h, X.098h<X.19gR>] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.098h, X.098h<com.ss.android.ugc.aweme.feed.cocreate.panel.data.CoCreateProfileSceneDataManager>] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.19gU] */
    public C21643819gP() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CoCreatePanelDataVM_<init>_handler");
        this.d = transmitHandler;
    }

    public final CoCreateProfileSceneDataManager Yk1(FragmentActivity activity, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!activity.isFinishing() && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            C23648098h<CoCreateProfileSceneDataManager> c23648098h = this.b;
            Intrinsics.checkNotNull(str);
            HashMap map = c23648098h.get(str);
            if (map == null) {
                map = new HashMap();
                put(str, map);
            }
            CoCreateProfileSceneDataManager coCreateProfileSceneDataManager = (CoCreateProfileSceneDataManager) map.get(str2);
            if (coCreateProfileSceneDataManager == null) {
                coCreateProfileSceneDataManager = new CoCreateProfileSceneDataManager(activity);
                coCreateProfileSceneDataManager.g = str2;
                if (str3 == null) {
                    str3 = "";
                }
                coCreateProfileSceneDataManager.h = str3;
                Intrinsics.checkNotNull(str2);
                map.put(str2, coCreateProfileSceneDataManager);
            }
            return coCreateProfileSceneDataManager;
        }
        return null;
    }

    public final C21644019gR Zk1(FragmentActivity activity, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!activity.isFinishing() && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            C23648098h<C21644019gR> c23648098h = this.a;
            Intrinsics.checkNotNull(str);
            HashMap map = c23648098h.get(str);
            if (map == null) {
                map = new HashMap();
                put(str, map);
            }
            C21644019gR c21644019gR = (C21644019gR) map.get(str2);
            if (c21644019gR == null) {
                c21644019gR = new C21644019gR(activity);
                c21644019gR.d = Intrinsics.areEqual(str2, AccountProxyService.get().userService().getCurUserId());
                c21644019gR.e = str2;
                if (str3 == null) {
                    str3 = "";
                }
                c21644019gR.f = str3;
                Intrinsics.checkNotNull(str2);
                map.put(str2, c21644019gR);
            }
            return c21644019gR;
        }
        return null;
    }
}
