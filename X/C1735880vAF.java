package X;

import X.C1735880vAF;
import X.C1GSL;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.business.crossplatform.jsruntime.IMJsRuntimeManagerKt;
import com.aweme.im.platform.host.business.crossplatform.jsruntime.IMJsRuntimeSettings;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0vAF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1735880vAF {
    public static C1GSN LIZ;

    @JvmStatic
    public static final void LIZIZ(String str, JSONObject jSONObject, boolean z) {
        boolean z2;
        Event event;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        List<String> listLJFF;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        JSONObject jSONObjectLIZ = jSONObject;
        if (IMJsRuntimeSettings.LIZ().LIZIZ() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            IMLog2.LJIIJ(IMModuleTag.HUNTER, "IMJsRuntime settings is not enable", null);
            return;
        }
        if (LIZ == null) {
            IMLog2.LJIIJ(IMModuleTag.HUNTER, "IMJsRuntime runtime is null", null);
            return;
        }
        if (z) {
            jSONObjectLIZ = C1730160v11.LIZ(null, null, null, jSONObjectLIZ, null, null);
        }
        try {
            listLJFF = IMJsRuntimeSettings.LIZ().LJFF();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.aw.i.pla.hos.bu.cro1.jsr2.IMJsRuntimeManager", "sene", "java/lang/Exception", ProfileManager.VERSION);
            IMModuleTag iMModuleTag = IMModuleTag.HUNTER;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMJsRuntime sendJSEvent error: ");
            sb.append(e.getMessage());
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        }
        if (listLJFF != null && listLJFF.contains(str)) {
            C1GSN c1gsn = LIZ;
            if (c1gsn != null) {
                c1gsn.LIZIZ(str, jSONObjectLIZ);
            }
            IMModuleTag iMModuleTag2 = IMModuleTag.HUNTER;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("IMJsRuntime-send event: ");
            sb2.append(str);
            sb2.append(", param: ");
            if (jSONObjectLIZ == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = null;
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ);
            }
            sb2.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            List<String> listLIZ = IMJsRuntimeSettings.LIZ().LIZ();
            if (listLIZ != null && listLIZ.contains(str)) {
                if (jSONObjectLIZ == null) {
                    event = new Event(str, System.currentTimeMillis(), null);
                } else {
                    event = new Event(str, System.currentTimeMillis(), new DefaultXReadableMapImpl(jSONObjectLIZ));
                }
                event.setBroadcast(true);
                EventCenter.enqueueEvent(event);
                IMModuleTag iMModuleTag3 = IMModuleTag.HUNTER;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("IMJsRuntime-send broad cast: ");
                sb3.append(event);
                sb3.append(", param: ");
                if (jSONObjectLIZ != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ);
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                }
                sb3.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                return;
            }
            IMLog2.LJIIJ(IMModuleTag.HUNTER, str + " not in broadCastEventList", null);
            return;
        }
        IMModuleTag iMModuleTag4 = IMModuleTag.HUNTER;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(str);
        sb4.append(" not in subscribeEventList");
        IMLog2.LJIIJ(iMModuleTag4, StringBuilderCache.release(sb4), null);
    }

    public static void LIZ(final String str, final String enterEvent, final boolean z, final Function0 function0, int i) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            function0 = null;
        }
        Intrinsics.checkNotNullParameter(enterEvent, "enterEvent");
        IMJsRuntimeManagerKt.LIZ(new Function0<Unit>() { // from class: com.aweme.im.platform.host.business.crossplatform.jsruntime.IMJsRuntimeManager$registerOnEvent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                String strLJ;
                if (IMJsRuntimeSettings.LIZ().LIZIZ() == 1 && (strLJ = IMJsRuntimeSettings.LIZ().LJ()) != null) {
                    IMModuleTag iMModuleTag = IMModuleTag.HUNTER;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("IMJsRuntime register: conv: ");
                    sb.append(str);
                    sb.append(", schema: ");
                    sb.append(strLJ);
                    sb.append(", by: ");
                    sb.append(enterEvent);
                    JSONObject jSONObjectInvoke = null;
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    if (C1735880vAF.LIZ == null) {
                        C1735880vAF.LIZ = C1GSL.LIZ(strLJ, null, null, null);
                    }
                    Function0<JSONObject> function02 = function0;
                    if (function02 != null) {
                        jSONObjectInvoke = function02.invoke();
                    }
                    C1735880vAF.LIZIZ(enterEvent, jSONObjectInvoke, z);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
