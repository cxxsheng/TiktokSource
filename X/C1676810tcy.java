package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.plato.core.UnStickyLifecycle;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tcy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1676810tcy {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String businessId, AbstractC1676830td0 component, C967000bA7 params) throws SecurityException {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            Method[] declaredMethods = component.getClass().getDeclaredMethods();
            Intrinsics.checkNotNull(declaredMethods);
            for (Method method : declaredMethods) {
                if (Intrinsics.areEqual(method.getName(), params.LIZ) && !method.isAnnotationPresent(UnStickyLifecycle.class)) {
                    Object[] objArr = params.LIZIZ;
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, component, Arrays.copyOf(objArr, objArr.length));
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ali.tem.com3.ali4", "dispatchLifecycleMethodByReflect$common_feed_release", "java/lang/Exception", ProfileManager.VERSION);
                        return;
                    }
                }
            }
        } catch (SecurityException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.ali.tem.com3.ali4", "dispatchLifecycleMethodByReflect$common_feed_release", "java/lang/SecurityException", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0319 A[ADDED_TO_REGION, Catch: all -> 0x031d, REMOVE, TRY_LEAVE, TryCatch #0 {all -> 0x031d, blocks: (B:9:0x002b, B:13:0x003b, B:15:0x0043, B:150:0x030e, B:16:0x0050, B:18:0x0058, B:19:0x006a, B:21:0x0072, B:22:0x0077, B:24:0x007f, B:27:0x008b, B:28:0x0094, B:29:0x0099, B:31:0x00a1, B:34:0x00ad, B:35:0x00b6, B:36:0x00bb, B:38:0x00c3, B:39:0x00d1, B:41:0x00d9, B:44:0x00e5, B:45:0x00ee, B:46:0x00f3, B:48:0x00fb, B:49:0x0107, B:51:0x010f, B:52:0x011b, B:54:0x0123, B:55:0x0128, B:57:0x0130, B:58:0x0135, B:60:0x013d, B:62:0x0143, B:63:0x0148, B:64:0x014d, B:66:0x0155, B:67:0x015a, B:69:0x0162, B:70:0x0167, B:72:0x016f, B:73:0x0174, B:75:0x017c, B:77:0x0182, B:78:0x0187, B:79:0x018c, B:81:0x0194, B:83:0x019a, B:84:0x019f, B:85:0x01a8, B:87:0x01b0, B:88:0x01bc, B:90:0x01c4, B:91:0x01d0, B:93:0x01d8, B:94:0x01e4, B:96:0x01ec, B:100:0x01fe, B:101:0x020f, B:102:0x0214, B:104:0x021c, B:105:0x0225, B:107:0x022d, B:108:0x023e, B:110:0x0246, B:111:0x024b, B:113:0x0253, B:114:0x0260, B:116:0x0268, B:117:0x0271, B:119:0x0279, B:120:0x027e, B:122:0x0286, B:124:0x028c, B:125:0x0290, B:126:0x0298, B:128:0x02a0, B:129:0x02a4, B:131:0x02ac, B:132:0x02b8, B:134:0x02c0, B:136:0x02c6, B:137:0x02ca, B:138:0x02d2, B:140:0x02da, B:141:0x02e6, B:143:0x02ee, B:145:0x02f4, B:146:0x02f8, B:147:0x02fc, B:149:0x0304, B:151:0x0319), top: B:158:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0319 A[Catch: all -> 0x031d, TRY_LEAVE, TryCatch #0 {all -> 0x031d, blocks: (B:9:0x002b, B:13:0x003b, B:15:0x0043, B:150:0x030e, B:16:0x0050, B:18:0x0058, B:19:0x006a, B:21:0x0072, B:22:0x0077, B:24:0x007f, B:27:0x008b, B:28:0x0094, B:29:0x0099, B:31:0x00a1, B:34:0x00ad, B:35:0x00b6, B:36:0x00bb, B:38:0x00c3, B:39:0x00d1, B:41:0x00d9, B:44:0x00e5, B:45:0x00ee, B:46:0x00f3, B:48:0x00fb, B:49:0x0107, B:51:0x010f, B:52:0x011b, B:54:0x0123, B:55:0x0128, B:57:0x0130, B:58:0x0135, B:60:0x013d, B:62:0x0143, B:63:0x0148, B:64:0x014d, B:66:0x0155, B:67:0x015a, B:69:0x0162, B:70:0x0167, B:72:0x016f, B:73:0x0174, B:75:0x017c, B:77:0x0182, B:78:0x0187, B:79:0x018c, B:81:0x0194, B:83:0x019a, B:84:0x019f, B:85:0x01a8, B:87:0x01b0, B:88:0x01bc, B:90:0x01c4, B:91:0x01d0, B:93:0x01d8, B:94:0x01e4, B:96:0x01ec, B:100:0x01fe, B:101:0x020f, B:102:0x0214, B:104:0x021c, B:105:0x0225, B:107:0x022d, B:108:0x023e, B:110:0x0246, B:111:0x024b, B:113:0x0253, B:114:0x0260, B:116:0x0268, B:117:0x0271, B:119:0x0279, B:120:0x027e, B:122:0x0286, B:124:0x028c, B:125:0x0290, B:126:0x0298, B:128:0x02a0, B:129:0x02a4, B:131:0x02ac, B:132:0x02b8, B:134:0x02c0, B:136:0x02c6, B:137:0x02ca, B:138:0x02d2, B:140:0x02da, B:141:0x02e6, B:143:0x02ee, B:145:0x02f4, B:146:0x02f8, B:147:0x02fc, B:149:0x0304, B:151:0x0319), top: B:158:0x002b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.lang.String r9, X.AbstractC1676830td0 r10, java.util.List r11) throws java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 966
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1676810tcy.LIZ(java.lang.String, X.0td0, java.util.List):void");
    }
}
