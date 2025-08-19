package X;

import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.alliance.settings.AllianceLocalSetting;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HXK, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HXK extends AbstractC447610Ha8 {
    public static volatile C0HXK b;
    public C0HY5 a;

    @Override // X.AbstractC447610Ha8
    public final C447650HaC LIZIZ(Object obj, Method method, Object[] objArr) {
        return new C447650HaC();
    }

    @Override // X.AbstractC447610Ha8
    public final void LIZ(Method method, Object[] objArr, Object obj) {
        Intent intent;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[afterMethodInvoke]method:");
        sb.append(method.getName());
        C0HTH.LIZ("AllianceHookerForActivityDepthsMonitor", StringBuilderCache.release(sb));
        C0HY5 c0hy5 = this.a;
        if (c0hy5 != null && c0hy5.a && TextUtils.equals("startActivity", method.getName())) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[afterMethodInvoke]find startActivity,invokeResult:");
            sb2.append(obj);
            C0HTH.LIZ("AllianceHookerForActivityDepthsMonitor", StringBuilderCache.release(sb2));
            if (obj != null) {
                Object obj2 = objArr[3];
                if (obj2 instanceof Intent) {
                    intent = (Intent) obj2;
                } else {
                    Object obj3 = objArr[2];
                    if (!(obj3 instanceof Intent)) {
                        return;
                    } else {
                        intent = (Intent) obj3;
                    }
                }
                if (intent != null) {
                    final String str = intent.getPackage();
                    if (!TextUtils.equals(str, C0HAY.LIZ.getPackageName())) {
                        final int iIntValue = ((Integer) obj).intValue();
                        final JSONObject jSONObjectLIZ = C0HGJ.LIZ(intent);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("[afterMethodInvoke]find startActivity return value,targetPkg:");
                        sb3.append(str);
                        sb3.append(" targetActivity:");
                        sb3.append(jSONObjectLIZ);
                        sb3.append(" startActivityResult:");
                        sb3.append(iIntValue);
                        C0HTH.LIZ("AllianceHookerForActivityDepthsMonitor", StringBuilderCache.release(sb3));
                        C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HXI
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws JSONException {
                                String str2;
                                if (iIntValue == this.d.a.e) {
                                    AllianceLocalSetting allianceLocalSettingLIZJ = ((C0HWM) C443700HLh.LIZ.LJIIJJI()).LIZJ(C0HAY.LIZ);
                                    C0HXY c0hxyLLFFF = allianceLocalSettingLIZJ.LLFFF();
                                    JSONObject jSONObjectLJJ = c0hxyLLFFF.LJJ();
                                    c0hxyLLFFF.c = 1;
                                    Map<String, Integer> map = c0hxyLLFFF.d;
                                    if (TextUtils.isEmpty(str)) {
                                        str2 = "null";
                                    } else {
                                        str2 = str;
                                    }
                                    ((HashMap) map).put(str2, 1);
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("[afterMethodInvoke]update activityJumpDialogStatus from ");
                                    sb4.append(jSONObjectLJJ);
                                    sb4.append(" to ");
                                    sb4.append(c0hxyLLFFF.LJJ());
                                    C0HTH.LIZ("AllianceHookerForActivityDepthsMonitor", StringBuilderCache.release(sb4));
                                    allianceLocalSettingLIZJ.LLI(c0hxyLLFFF);
                                }
                                PushServiceManager.get().getPushExternalService().getPushSdkMonitorService().onActivityStartReturnValue(str, jSONObjectLIZ, iIntValue);
                            }
                        });
                    }
                }
            }
        }
    }
}
