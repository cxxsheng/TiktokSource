package X;

import android.content.IntentSender;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hvg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C460970Hvg {
    public static final C460970Hvg LIZ = new C460970Hvg();
    public static Field LIZIZ;
    public static Class<?> LIZJ;
    public static Field LIZLLL;
    public static Field LJ;
    public static Field LJFF;
    public static boolean LJI;

    public final synchronized boolean LIZ() {
        if (LJI) {
            return true;
        }
        try {
            Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.widget.RemoteViews").getDeclaredField("mActions");
            Intrinsics.checkNotNullExpressionValue(declaredField, "remoteViewsClass.getDeclaredField(\"mActions\")");
            LIZIZ = declaredField;
            declaredField.setAccessible(true);
            Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.widget.RemoteViews$SetOnClickResponse");
            Intrinsics.checkNotNullExpressionValue(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "forName(\"android.widget.…ews\\$SetOnClickResponse\")");
            LIZJ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
            Field fieldLJI = C02ZK.LJI(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "mResponse");
            Intrinsics.checkNotNullExpressionValue(fieldLJI, "getField(onClickResponseAction,\"mResponse\")");
            LIZLLL = fieldLJI;
            fieldLJI.setAccessible(true);
            Field fieldLJI2 = C02ZK.LJI(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.widget.RemoteViews$RemoteResponse"), "mPendingIntent");
            Intrinsics.checkNotNullExpressionValue(fieldLJI2, "getField(remoteResponseClass,\"mPendingIntent\")");
            LJFF = fieldLJI2;
            fieldLJI2.setAccessible(true);
            Field fieldLJI3 = C02ZK.LJI(IntentSender.class, "mTarget");
            Intrinsics.checkNotNullExpressionValue(fieldLJI3, "getField(IntentSender::class.java,\"mTarget\")");
            LJ = fieldLJI3;
            fieldLJI3.setAccessible(true);
            LJI = true;
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.us.eng1.w.ut.RemoteViewReflectUtils", "in", "java/lang/Throwable", ProfileManager.VERSION);
            C463080Hz5.LIZJ("RemoteViewUtils", "error when init reflect ", th);
            return false;
        }
    }
}
