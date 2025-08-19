package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.gift.IGiftServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.live.gift.IPlayerLoopListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0sKH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1626780sKH {
    public FrameLayout LIZ;
    public InterfaceC1605650rmC LIZIZ;
    public Function1<? super List<String>, Unit> LIZJ;
    public final C1626800sKJ LIZLLL = new C1626800sKJ(this);
    public final C1626820sKL LJ = new IPlayerLoopListener() { // from class: X.0sKL
        @Override // com.bytedance.android.livesdkapi.depend.live.gift.IPlayerLoopListener
        public final boolean needContinueLoop() {
            InterfaceC1626810sKK interfaceC1626810sKK = this.LIZ.LJFF;
            if (interfaceC1626810sKK != null) {
                return interfaceC1626810sKK.needContinueLoop();
            }
            return true;
        }
    };
    public InterfaceC1626810sKK LJFF;

    public final void LIZLLL() {
        InterfaceC1605650rmC interfaceC1605650rmC = this.LIZIZ;
        if (interfaceC1605650rmC != null) {
            C2354331Gz6 c2354331Gz6 = (C2354331Gz6) interfaceC1605650rmC;
            C2354571GzU c2354571GzU = c2354331Gz6.LIZLLL;
            if (c2354571GzU != null) {
                c2354571GzU.stop();
            }
            InterfaceC1606650rno interfaceC1606650rno = c2354331Gz6.LIZJ;
            if (interfaceC1606650rno != null) {
                interfaceC1606650rno.onStop();
            }
        }
    }

    public final void LIZ() {
        InterfaceC1605650rmC interfaceC1605650rmC = this.LIZIZ;
        if (interfaceC1605650rmC != null) {
            ((C2354331Gz6) interfaceC1605650rmC).LIZJ = null;
        }
        FrameLayout frameLayout = this.LIZ;
        if (frameLayout != null && interfaceC1605650rmC != null) {
            ((C2354331Gz6) interfaceC1605650rmC).LIZIZ(frameLayout);
        }
        InterfaceC1605650rmC interfaceC1605650rmC2 = this.LIZIZ;
        if (interfaceC1605650rmC2 != null) {
            ((C2354331Gz6) interfaceC1605650rmC2).LIZLLL();
        }
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public static void LIZIZ(JSONObject jSONObject, String key, Object value) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            jSONObject.put(key, value);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.cer7.vie1.cer8", "safpu", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(Context context, FrameLayout videoContainer, final String filePath, final boolean z, List<C1GEZ> list, final boolean z2, final long j, final String source) {
        C2354571GzU c2354571GzU;
        InterfaceC1605650rmC interfaceC1605650rmC;
        View viewLIZJ;
        ViewParent parent;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoContainer, "videoContainer");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = videoContainer;
        View viewLIZJ2 = null;
        if (this.LIZIZ == null && (context instanceof FragmentActivity)) {
            C2354331Gz6 c2354331Gz6LIZJ = ((IGiftServiceExternal) ServiceManager.LJIIJ(IGiftServiceExternal.class)).giftPlayControllerManager().LIZJ((LifecycleOwner) context);
            this.LIZIZ = c2354331Gz6LIZJ;
            if (c2354331Gz6LIZJ != null) {
                C1626800sKJ listener = this.LIZLLL;
                Intrinsics.checkNotNullParameter(listener, "listener");
                c2354331Gz6LIZJ.LIZJ = listener;
            }
            InterfaceC1605650rmC interfaceC1605650rmC2 = this.LIZIZ;
            if (interfaceC1605650rmC2 != null) {
                C1626820sKL listener2 = this.LJ;
                Intrinsics.checkNotNullParameter(listener2, "listener");
                ((C2354331Gz6) interfaceC1605650rmC2).LJ = listener2;
            }
            InterfaceC1605650rmC interfaceC1605650rmC3 = this.LIZIZ;
            if (interfaceC1605650rmC3 != null && (viewLIZJ = ((C2354331Gz6) interfaceC1605650rmC3).LIZJ()) != null && (parent = viewLIZJ.getParent()) != null) {
                ViewGroup viewGroup = (ViewGroup) parent;
                InterfaceC1605650rmC interfaceC1605650rmC4 = this.LIZIZ;
                if (interfaceC1605650rmC4 != null) {
                    viewLIZJ2 = ((C2354331Gz6) interfaceC1605650rmC4).LIZJ();
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewLIZJ2);
            }
            InterfaceC1605650rmC interfaceC1605650rmC5 = this.LIZIZ;
            if (interfaceC1605650rmC5 != null) {
                ((C2354331Gz6) interfaceC1605650rmC5).LJFF = new InterfaceC2354451GzI() { // from class: X.0sKI
                    @Override // X.InterfaceC2354451GzI
                    public final void LIZ(int i, int i2, String str, String str2, boolean z3) throws JSONException {
                        if (!z3) {
                            JSONObject jSONObject = new JSONObject();
                            C1626780sKH c1626780sKH = this.LIZ;
                            long j2 = j;
                            String str3 = source;
                            Long lValueOf = Long.valueOf(j2);
                            c1626780sKH.getClass();
                            C1626780sKH.LIZIZ(jSONObject, "asset_id", lValueOf);
                            C1626780sKH.LIZIZ(jSONObject, "source", str3);
                            C1626780sKH.LIZIZ(jSONObject, "error_code", Integer.valueOf(i));
                            Intrinsics.checkNotNull(str2);
                            C1626780sKH.LIZIZ(jSONObject, "error_msg", str2);
                            Intrinsics.checkNotNull(str);
                            C1626780sKH.LIZIZ(jSONObject, "player_type", str);
                            LiveTracingMonitor.LIZJ("ttlive_activity_effect_show_error", LiveTracingMonitor.EventModule.LIVE_GIFT, LiveTracingMonitor.EventType.BUSSINESS_API_CALL, jSONObject);
                        }
                    }
                };
            }
            FrameLayout frameLayout = this.LIZ;
            if (frameLayout != null && (interfaceC1605650rmC = this.LIZIZ) != null) {
                ((C2354331Gz6) interfaceC1605650rmC).LIZ(frameLayout);
            }
        }
        InterfaceC1605650rmC interfaceC1605650rmC6 = this.LIZIZ;
        if (interfaceC1605650rmC6 != null) {
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((C2354331Gz6) interfaceC1605650rmC6).LJ((C1GEZ) it.next());
                }
            }
            final Function1<? super List<String>, Unit> function1 = this.LIZJ;
            if (function1 != null && (c2354571GzU = ((C2354331Gz6) interfaceC1605650rmC6).LIZLLL) != null) {
                c2354571GzU.LJIJ(new InterfaceC21409018jd(function1) { // from class: X.0sKM
                    public final /* synthetic */ Function1 LIZ;

                    {
                        Intrinsics.checkNotNullParameter(function1, "function");
                        this.LIZ = function1;
                    }

                    @Override // X.InterfaceC21409018jd
                    public final /* synthetic */ void LIZ(List list2) {
                        this.LIZ.invoke(list2);
                    }
                });
            }
            View viewLIZJ3 = ((C2354331Gz6) interfaceC1605650rmC6).LIZJ();
            if (viewLIZJ3 != null && Boolean.valueOf(TimonTransmit.android_view_View_postDelayed(viewLIZJ3, new Runnable() { // from class: X.0sKE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1605650rmC interfaceC1605650rmC7 = this.a.LIZIZ;
                    if (interfaceC1605650rmC7 != null) {
                        C2354271Gz0.LIZ(interfaceC1605650rmC7, filePath, z, false, z2, null, 20);
                    }
                }
            }, 1000L)) != null) {
                return;
            }
        }
        this.LIZLLL.onEnd();
    }
}
