package Y;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.edit.smartmovie.SmartMovieTTnetImpl;
import com.ss.android.ugc.aweme.tools.imagetemplate.davinci.DAVTTNetClientImpl;
import com.ss.ugc.android.davinciresource.jni.HTTP_TYPE;
import com.ss.ugc.android.davinciresource.jni.HttpClientCallbackAction;
import com.ss.ugc.android.davinciresource.jni.HttpClientCallbackDelegate;
import com.ss.ugc.android.davinciresource.jni.MapStringString;
import com.ss.ugc.android.davinciresource.jni.MsgExtParam;
import com.ss.ugc.android.davinciresource.jni.SWIGTYPE_p_void;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes47.dex */
public class ACallableS0S2700100_50 implements Callable {
    public final int $t;
    public long j9;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;
    public Object l8;
    public String s0;
    public String s1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS0S2700100_50 aCallableS0S2700100_50) {
        byte[] bytes;
        try {
            ((DAVTTNetClientImpl) aCallableS0S2700100_50.l2).LIZ(aCallableS0S2700100_50.s0, (HTTP_TYPE) aCallableS0S2700100_50.l3, aCallableS0S2700100_50.j9, (MapStringString) aCallableS0S2700100_50.l4, (MapStringString) aCallableS0S2700100_50.l5, aCallableS0S2700100_50.s1, (byte[]) aCallableS0S2700100_50.l6, (SWIGTYPE_p_void) aCallableS0S2700100_50.l7, (HttpClientCallbackDelegate) aCallableS0S2700100_50.l8);
            return Unit.INSTANCE;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ima1.dav.DAVTTNetClientImpl$requestNet$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            MsgExtParam msgExtParam = new MsgExtParam();
            HTTP_TYPE http_type = (HTTP_TYPE) aCallableS0S2700100_50.l3;
            if (http_type == null) {
                http_type = HTTP_TYPE.HTTP_GET;
            }
            msgExtParam.setEHttpType(http_type);
            msgExtParam.setUiReqId(aCallableS0S2700100_50.j9);
            msgExtParam.setErrorCode(-1);
            String message = e.getMessage();
            if (message != null) {
                bytes = message.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            } else {
                bytes = "Network Failed".getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            }
            HttpClientCallbackDelegate httpClientCallbackDelegate = (HttpClientCallbackDelegate) aCallableS0S2700100_50.l8;
            if (httpClientCallbackDelegate != null) {
                httpClientCallbackDelegate.onCallback((SWIGTYPE_p_void) aCallableS0S2700100_50.l7, HttpClientCallbackAction.FAIL, bytes, bytes.length, msgExtParam);
                return Unit.INSTANCE;
            }
            return null;
        }
    }

    public static final Object call$0(ACallableS0S2700100_50 aCallableS0S2700100_50) {
        String str = "";
        try {
            SmartMovieTTnetImpl smartMovieTTnetImpl = (SmartMovieTTnetImpl) aCallableS0S2700100_50.l2;
            String str2 = aCallableS0S2700100_50.s0;
            if (str2 == null) {
                str2 = "";
            }
            smartMovieTTnetImpl.LIZ(str2, (HTTP_TYPE) aCallableS0S2700100_50.l3, aCallableS0S2700100_50.j9, (MapStringString) aCallableS0S2700100_50.l4, (MapStringString) aCallableS0S2700100_50.l5, aCallableS0S2700100_50.s1, (byte[]) aCallableS0S2700100_50.l6, (SWIGTYPE_p_void) aCallableS0S2700100_50.l7, (HttpClientCallbackDelegate) aCallableS0S2700100_50.l8);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.sma43.SmartMovieTTnetImpl$requestNet$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            MsgExtParam msgExtParam = new MsgExtParam();
            msgExtParam.setErrorCode(-1);
            HTTP_TYPE http_type = (HTTP_TYPE) aCallableS0S2700100_50.l3;
            if (http_type == null) {
                http_type = HTTP_TYPE.HTTP_GET;
            }
            msgExtParam.setEHttpType(http_type);
            msgExtParam.setUiReqId(aCallableS0S2700100_50.j9);
            String message = e.getMessage();
            if (message != null && message.length() == 0) {
                str = "Network Failed";
            } else {
                String message2 = e.getMessage();
                if (message2 != null) {
                    str = message2;
                }
            }
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            HttpClientCallbackDelegate httpClientCallbackDelegate = (HttpClientCallbackDelegate) aCallableS0S2700100_50.l8;
            if (httpClientCallbackDelegate != null) {
                httpClientCallbackDelegate.onCallback((SWIGTYPE_p_void) aCallableS0S2700100_50.l7, HttpClientCallbackAction.FAIL, bytes, bytes.length, msgExtParam);
            }
        }
        return Unit.INSTANCE;
    }

    public ACallableS0S2700100_50(Object obj, String str, Object obj2, Object obj3, Object obj4, String str2, long j, Object obj5, Object obj6, Object obj7, int i) {
        this.$t = i;
        this.l2 = obj;
        this.s0 = str;
        this.l3 = obj2;
        this.l4 = obj3;
        this.l5 = obj4;
        this.s1 = str2;
        this.j9 = j;
        this.l6 = obj5;
        this.l7 = obj6;
        this.l8 = obj7;
    }
}
