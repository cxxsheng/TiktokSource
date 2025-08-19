package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.sync.v4.presistence.DBServiceImplV4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Zp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20329014Zp implements InterfaceC20329114Zq {
    public final Context LIZ;

    public final void LIZJ() {
        ((InterfaceC20327914Ze) C0HKM.LIZ(InterfaceC20327914Ze.class)).reset();
        C20328114Zg.LIZJ(this.LIZ).LIZLLL(false);
    }

    public final void LIZ() {
        if (!C20328114Zg.LIZJ(this.LIZ).LIZ()) {
            C20332614aP.LIZJ("no flag or header is null, tryS y open sync and compensator");
            C20328114Zg.LIZJ(this.LIZ).LIZLLL(true);
            ((InterfaceC20327914Ze) C0HKM.LIZ(InterfaceC20327914Ze.class)).LJJLIIIJLLLLLLLZ();
        }
    }

    public final void LIZIZ() {
        try {
            InterfaceC20327914Ze interfaceC20327914Ze = (InterfaceC20327914Ze) C0HKM.LIZ(InterfaceC20327914Ze.class);
            if (interfaceC20327914Ze != null) {
                interfaceC20327914Ze.reset();
            }
            InterfaceC20333014aT dBServiceImplV4 = (InterfaceC20333014aT) C0HKM.LIZ(InterfaceC20333014aT.class);
            if (dBServiceImplV4 == null) {
                dBServiceImplV4 = new DBServiceImplV4(this.LIZ);
            }
            dBServiceImplV4.LJLI();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sy.v4.pro3.HttpMsgProcessorV4", "clearDatabase", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public C20329014Zp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    public final String LIZLLL(SsResponse<?> ssResponse) {
        List<Header> listHeaders;
        Object objBody;
        boolean z;
        if (ssResponse == null) {
            listHeaders = null;
        } else {
            try {
                listHeaders = ssResponse.headers();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sy.v4.pro3.HttpMsgProcessorV4", "pr", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
        if (listHeaders == null) {
            listHeaders = new ArrayList<>();
        }
        if (ssResponse == null) {
            objBody = null;
        } else {
            objBody = ssResponse.body();
        }
        String strValueOf = String.valueOf(objBody);
        Iterator<Header> it = listHeaders.iterator();
        while (true) {
            if (it.hasNext()) {
                Header next = it.next();
                String name = next.getName();
                Intrinsics.checkNotNullExpressionValue(name, "header.name");
                String lowerCase = name.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
                if (Intrinsics.areEqual(lowerCase, "x-bytesync-flag")) {
                    String value = next.getValue();
                    if (Intrinsics.areEqual(value, "1001")) {
                        LIZJ();
                    } else {
                        if (Intrinsics.areEqual(value, "1002")) {
                            LIZJ();
                            LIZIZ();
                        }
                        z = true;
                    }
                    strValueOf = null;
                    z = true;
                }
            } else {
                z = false;
                break;
            }
        }
        if (!z) {
            LIZ();
        }
        return strValueOf;
    }

    public final String LJ(String str, Map map) {
        if (map != null) {
            try {
                for (Map.Entry entry : map.entrySet()) {
                    String str2 = (String) entry.getKey();
                    if (str2 != null) {
                        String lowerCase = str2.toLowerCase();
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
                        if (Intrinsics.areEqual(lowerCase, "x-bytesync-flag")) {
                            String str3 = (String) entry.getValue();
                            if (Intrinsics.areEqual(str3, "1001")) {
                                LIZJ();
                                return null;
                            }
                            if (Intrinsics.areEqual(str3, "1002")) {
                                LIZJ();
                                LIZIZ();
                                return null;
                            }
                            return str;
                        }
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sy.v4.pro3.HttpMsgProcessorV4", "pr", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
        LIZ();
        return str;
    }
}
