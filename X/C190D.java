package X;

import Y.ACListenerS18S0200000_4;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.190D, reason: invalid class name */
/* loaded from: classes40.dex */
public abstract class C190D implements InterfaceC877700YOn {
    public final C21505818zF LIZ;
    public View LIZIZ;
    public final Context LIZJ;

    public String LIZ(int i) {
        return i == R.id.cup ? "maskButton" : (i == R.id.idc || i == R.id.idd) ? "replayArea" : "";
    }

    public abstract String LIZIZ();

    @Override // X.InterfaceC877700YOn
    public View realView() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        View view = this.LIZIZ;
        if (view != null) {
            return view;
        }
        if (this.LIZJ == null) {
            return null;
        }
        FrameLayout frameLayout = new FrameLayout(this.LIZJ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZJ), R.layout.__res_0x7f0d23b0, frameLayout, false);
        this.LIZIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null && (viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.i1u)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
        }
        View view2 = this.LIZIZ;
        if (view2 != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.i1t)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        View view3 = this.LIZIZ;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS18S0200000_4(view3, this, 358));
        }
        return this.LIZIZ;
    }

    public C190D(C21505818zF mannorContextHolder) {
        Intrinsics.checkNotNullParameter(mannorContextHolder, "mannorContextHolder");
        this.LIZ = mannorContextHolder;
        this.LIZJ = mannorContextHolder.LIZ;
    }

    public final void LIZJ(View view) {
        if (view == null) {
            return;
        }
        C21493618xH c21493618xH = new C21493618xH();
        c21493618xH.LIZ(this.LIZ.LJIILL.LIZIZ);
        JSONObject jSONObjectPut = new JSONObject().put("click_position", LIZ(view.getId()));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject().put(\"click_…etClickPosition(view.id))");
        c21493618xH.LIZLLL("1256", jSONObjectPut, new C21494318xO());
    }

    @Override // X.InterfaceC877700YOn
    public final void sendEvent(String eventName, Object obj) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (obj instanceof JSONObject) {
            jSONObject = (JSONObject) obj;
        } else {
            jSONObject = null;
        }
        onHostEvent(eventName, jSONObject, this.LIZIZ);
    }

    public static void LIZLLL(C190D c190d, View view, String str) {
        JSONObject jSONObject = new JSONObject();
        c190d.getClass();
        C21503518ys c21503518ys = C21503518ys.LIZ;
        C21505818zF c21505818zF = c190d.LIZ;
        String strLIZIZ = c190d.LIZIZ();
        c21503518ys.getClass();
        C21503518ys.LIZJ(c21505818zF, view, strLIZIZ, str, "click", jSONObject);
    }

    public void onHostEvent(String eventName, JSONObject jSONObject, View view) {
        int iOptInt;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        String data;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (Intrinsics.areEqual(eventName, "mannor.onMaskShow")) {
            int iOptInt2 = 0;
            if (jSONObject == null) {
                iOptInt = 0;
            } else {
                iOptInt = jSONObject.optInt("startColor");
                iOptInt2 = jSONObject.optInt("endColor");
            }
            View view2 = this.LIZIZ;
            Drawable background = null;
            if (view2 == null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.cup);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    background = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getBackground();
                }
            }
            C10789043s.LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, background, iOptInt, iOptInt2, 300L);
            View view3 = this.LIZIZ;
            JSONObject jSONObject2 = new JSONObject();
            try {
                ComponentData componentData = (ComponentData) ((LinkedHashMap) this.LIZ.LJI).get(LIZIZ());
                if (componentData != null && (data = componentData.getData()) != null) {
                    JSONObject jSONObject3 = new JSONObject(data);
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("background_type", jSONObject3.optString("native_card_type", "0"));
                    jSONObject2.put("ad_extra_data", jSONObject4);
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.man1.com3.mas.BaseMaskComponentView", "onMaskShow", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            C21503518ys c21503518ys = C21503518ys.LIZ;
            C21505818zF c21505818zF = this.LIZ;
            String strLIZIZ = LIZIZ();
            c21503518ys.getClass();
            C21503518ys.LIZJ(c21505818zF, view3, strLIZIZ, "default", "show", jSONObject2);
        }
    }
}
