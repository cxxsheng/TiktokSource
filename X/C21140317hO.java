package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.serialize.Json;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.17hO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21140317hO {
    public final Uri LIZ;
    public final C21140417hP LIZIZ;
    public final Map<String, Object> LIZJ;

    public final Uri LIZ() {
        C21139217hD c21139217hD;
        C21139217hD c21139217hD2;
        C1641610siC c1641610siC = new C1641610siC(this.LIZ);
        Uri uri = this.LIZ;
        Map<String, Object> lynxCreateParams = this.LIZJ;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(lynxCreateParams, "lynxCreateParams");
        String queryParameter = uri.getQueryParameter("aio_params");
        if (queryParameter == null) {
            queryParameter = "{}";
        }
        InterfaceC21140117hM initialModel = (InterfaceC21140117hM) GsonProtectorUtils.fromJson(Json.getGson(), queryParameter, TypesJVMKt.getJavaType(Reflection.typeOf(InterfaceC21140117hM.class)));
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C19516111Gy c19516111Gy = new C19516111Gy(string, lynxCreateParams);
        Intrinsics.checkNotNullParameter(initialModel, "initialModel");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, InterfaceC21140217hN> entry : initialModel.getConstants().entrySet()) {
            String key = entry.getKey();
            InterfaceC21140217hN propertyInfo = entry.getValue();
            try {
                C19516011Gx c19516011Gx = c19516111Gy.LIZIZ;
                c19516011Gx.getClass();
                Intrinsics.checkNotNullParameter(propertyInfo, "propertyInfo");
                c21139217hD2 = new C21139217hD(c19516011Gx.LIZ.get(propertyInfo.getValueFrom()), null);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.rev1.pla.con.im.ini7.aio1", "buildInitialProps$live_kmp_platform_impl_release", "java/lang/Throwable", ProfileManager.VERSION);
                c21139217hD2 = new C21139217hD(null, th);
            }
            linkedHashMap.put(key, c21139217hD2);
        }
        for (Map.Entry<String, InterfaceC21139417hF> entry2 : initialModel.getRpcs().entrySet()) {
            String key2 = entry2.getKey();
            try {
                c21139217hD = new C21139217hD(c19516111Gy.LIZJ.LIZ(entry2.getValue(), linkedHashMap), null);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.l.rev1.pla.con.im.ini7.aio1", "buildInitialProps$live_kmp_platform_impl_release", "java/lang/Throwable", ProfileManager.VERSION);
                c21139217hD = new C21139217hD(null, th2);
            }
            linkedHashMap.put(key2, c21139217hD);
        }
        Boolean boolValueOf = null;
        C21140417hP c21140417hP = this.LIZIZ;
        c1641610siC.LIZIZ.remove("aio_params");
        LIZIZ(c1641610siC, c21140417hP.LIZ, "width");
        LIZIZ(c1641610siC, c21140417hP.LIZIZ, "height");
        LIZIZ(c1641610siC, c21140417hP.LIZJ, "gravity");
        LIZIZ(c1641610siC, c21140417hP.LIZLLL, "radius_top_left");
        LIZIZ(c1641610siC, c21140417hP.LJ, "radius_top_right");
        LIZIZ(c1641610siC, c21140417hP.LJFF, "radius_bottom_right");
        LIZIZ(c1641610siC, c21140417hP.LJI, "radius_bottom_left");
        LIZIZ(c1641610siC, c21140417hP.LJII, "pull_down_close");
        LIZIZ(c1641610siC, c21140417hP.LJIIIIZZ, "pull_down_height");
        LIZIZ(c1641610siC, c21140417hP.LJIIIZ, "pull_down_indicator_not_show");
        LIZIZ(c1641610siC, c21140417hP.LJIIJ, "pull_down_indicator_color");
        LIZIZ(c1641610siC, c21140417hP.LJIIJJI, "show_back");
        LIZIZ(c1641610siC, c21140417hP.LJIIL, "show_close");
        if (c21140417hP.LJIILIIL != null) {
            boolValueOf = Boolean.valueOf(!r0.booleanValue());
        }
        LIZIZ(c1641610siC, boolValueOf, "mask_click_disable");
        LIZIZ(c1641610siC, c21140417hP.LJIILJJIL, "enable_share");
        LIZIZ(c1641610siC, c21140417hP.LJIILL, "height_percent");
        LIZIZ(c1641610siC, c21140417hP.LJIILLIIL, "width_percent");
        LIZIZ(c1641610siC, c21140417hP.LJIIZILJ, "rate_height");
        return c1641610siC.LIZJ();
    }

    public C21140317hO(Uri initialUri, C21140417hP model, Map<String, ? extends Object> initialParams) {
        Intrinsics.checkNotNullParameter(initialUri, "initialUri");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(initialParams, "initialParams");
        this.LIZ = initialUri;
        this.LIZIZ = model;
        this.LIZJ = initialParams;
    }

    public static void LIZIZ(C1641610siC c1641610siC, Object obj, String str) {
        String string;
        if (obj == null) {
            return;
        }
        if (obj instanceof Boolean) {
            if (((Boolean) obj).booleanValue()) {
                string = ProfileManager.VERSION;
            } else {
                string = "0";
            }
        } else {
            string = obj.toString();
        }
        c1641610siC.LIZIZ(str, string);
    }
}
