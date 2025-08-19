package X;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O8P, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O8P {
    public static final HashMap<String, InterfaceC618350O7a> LIZ;

    static {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "ECMarketComponentManager_<clinit>_handler");
        LIZ = new HashMap<>();
        EventCenter.registerJsEventSubscriber("ecom.marketing.close_event", new JsEventSubscriber() { // from class: X.0O7b
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String string;
                InterfaceC618350O7a interfaceC618350O7a;
                ViewGroup viewGroup;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                ViewParent parent = null;
                if (params != null) {
                    string = params.getString("component_id");
                } else {
                    string = null;
                }
                HashMap<String, InterfaceC618350O7a> map = C0O8P.LIZ;
                if (string != null && string.length() != 0 && (interfaceC618350O7a = C0O8P.LIZ.get(string)) != null) {
                    View hybridView = interfaceC618350O7a.getHybridView();
                    if (hybridView != null) {
                        parent = hybridView.getParent();
                    }
                    if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, hybridView);
                    }
                    interfaceC618350O7a.release();
                }
            }
        });
    }

    public static FragmentActivity LIZIZ(Context context) {
        ContextWrapper contextWrapper;
        FragmentActivity fragmentActivity;
        if (!(context instanceof ContextWrapper) || (contextWrapper = (ContextWrapper) context) == null) {
            return null;
        }
        C0O8V c0o8v = new C0O8V();
        do {
            int i = c0o8v.LIZ;
            if (i <= 0) {
                break;
            }
            c0o8v.LIZ = i - 1;
            if ((contextWrapper instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) contextWrapper) != null) {
                return fragmentActivity;
            }
            Context baseContext = contextWrapper.getBaseContext();
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
            contextWrapper = (ContextWrapper) baseContext;
        } while (contextWrapper != null);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0260 A[PHI: r9
      0x0260: PHI (r9v3 java.lang.String) = (r9v1 java.lang.String), (r9v11 java.lang.String), (r9v11 java.lang.String) binds: [B:121:0x025f, B:73:0x018f, B:75:0x0195] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.widget.FrameLayout r26, final java.lang.String r27, java.lang.String r28, java.lang.String r29, java.util.Map r30, java.util.Map r31, final kotlin.jvm.functions.Function3 r32) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 798
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0O8P.LIZ(android.widget.FrameLayout, java.lang.String, java.lang.String, java.lang.String, java.util.Map, java.util.Map, kotlin.jvm.functions.Function3):void");
    }
}
