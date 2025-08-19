package X;

import Y.ACallableS3S1100000_7;
import Y.AConsumerS95S0100000_7;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.anchorv3.AnchorV3TrackerHelper$postEvent$2;
import com.bytedance.android.ec.core.anchorv3.AnchorV3TrackerHelper$postEvent$3;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.Callable;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0D4L, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D4L {
    public static final C0D4L LIZ = new C0D4L();

    public static void LIZLLL(String str) {
        C0D4O c0d4o = new C0D4O();
        c0d4o.a = str;
        c0d4o.post(null, null);
    }

    public static String LIZ(String str) {
        if (TextUtils.equals(str, "search_result_card")) {
            return ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getSearchId("ecommerce");
        }
        return null;
    }

    public static void LIZJ(final Context context) {
        C335740CzB.LIZ.getClass();
        if (!C335740CzB.LIZ()) {
            C334250Cwm c334250Cwm = new C334250Cwm();
            c334250Cwm.a = "half_screen";
            c334250Cwm.b = null;
            C335420Cyf.LIZJ(c334250Cwm, context, null);
            return;
        }
        Single.fromCallable(new Callable() { // from class: X.0Cwo
            public final /* synthetic */ int a = 2;
            public final /* synthetic */ String c = "half_screen";
            public final /* synthetic */ String d = null;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                C334250Cwm c334250Cwm2 = new C334250Cwm();
                c334250Cwm2.a = this.c;
                c334250Cwm2.b = this.d;
                int i = this.a;
                if (i != 0) {
                    if (i == 2) {
                        C335420Cyf.LIZ(c334250Cwm2, context);
                    }
                } else {
                    C335420Cyf.LIZIZ(c334250Cwm2, context);
                }
                c334250Cwm2.buildLogParams();
                InterfaceC330220CqH.LIZ.getClass();
                c334250Cwm2.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
                return c334250Cwm2;
            }
        }).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$2(), 4), new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$3(), 4));
    }

    public static void LIZIZ(String str, Throwable th) {
        C335740CzB.LIZ.getClass();
        if (!C335740CzB.LIZ()) {
            C0D4P c0d4p = new C0D4P();
            c0d4p.a = th.getMessage();
            c0d4p.b = str;
            c0d4p.post(null, null);
            return;
        }
        Single.fromCallable(new ACallableS3S1100000_7(str, th, 2)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$2(), 4), new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$3(), 4));
    }

    public static void LJFF(final Context context, final String str) {
        C335740CzB.LIZ.getClass();
        if (!C335740CzB.LIZ()) {
            C0D2C c0d2c = new C0D2C();
            if (str != null && StringUtilsKt.takeIfNotEmpty(str) != null) {
                InterfaceC330220CqH.LIZ.getClass();
                c0d2c.appendParam("btm_id", str, C330200CqF.LIZIZ);
            }
            C335420Cyf.LIZJ(c0d2c, context, null);
            return;
        }
        Single.fromCallable(new Callable() { // from class: X.0D2B
            public final /* synthetic */ int a = 2;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                C0D2C c0d2c2 = new C0D2C();
                String str2 = str;
                if (str2 != null && StringUtilsKt.takeIfNotEmpty(str2) != null) {
                    String str3 = str;
                    InterfaceC330220CqH.LIZ.getClass();
                    c0d2c2.appendParam("btm_id", str3, C330200CqF.LIZIZ);
                }
                int i = this.a;
                if (i != 0) {
                    if (i == 2) {
                        C335420Cyf.LIZ(c0d2c2, context);
                    }
                } else {
                    C335420Cyf.LIZIZ(c0d2c2, context);
                }
                c0d2c2.buildLogParams();
                InterfaceC330220CqH.LIZ.getClass();
                c0d2c2.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
                return c0d2c2;
            }
        }).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$2(), 4), new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$3(), 4));
    }

    public static void LJ(final int i, final String str, final String str2, final Throwable th) {
        String message;
        C335740CzB.LIZ.getClass();
        if (!C335740CzB.LIZ()) {
            C0D4N c0d4n = new C0D4N();
            c0d4n.a = i;
            c0d4n.b = str2;
            if (th != null) {
                message = th.getMessage();
            } else {
                message = null;
            }
            c0d4n.c = message;
            c0d4n.d = str;
            c0d4n.post(null, null);
            return;
        }
        Single.fromCallable(new Callable() { // from class: X.0D4M
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String message2;
                C0D4N c0d4n2 = new C0D4N();
                c0d4n2.a = i;
                c0d4n2.b = str2;
                Throwable th2 = th;
                if (th2 != null) {
                    message2 = th2.getMessage();
                } else {
                    message2 = null;
                }
                c0d4n2.c = message2;
                c0d4n2.d = str;
                c0d4n2.buildLogParams();
                InterfaceC330220CqH.LIZ.getClass();
                c0d4n2.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
                return c0d4n2;
            }
        }).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$2(), 4), new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$3(), 4));
    }
}
