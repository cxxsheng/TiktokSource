package com.amap.api.mapcore2d;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.amap.api.mapcore2d.cr;
import com.amap.api.maps2d.MapsInitializer;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class g extends TransmitThread {
    public CallbackRunnable _d_p;
    public Context a;
    public y b;

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            StackCarrier.replay((IContextGetter) this);
            com_amap_api_mapcore2d_g_fork_by_async_run();
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }

    public void com_amap_api_mapcore2d_g_fork_by_async_run() {
        cr.a.c cVar;
        try {
            if (!MapsInitializer.getNetworkEnable()) {
                return;
            }
            cw.a().a(this.a);
            da daVarA = cm.a();
            cr.a aVarA = cr.a(this.a, daVarA, "002;11K;001;145", null);
            if (cr.a != 1) {
                Message messageObtainMessage = this.b.getMainHandler().obtainMessage();
                messageObtainMessage.what = 2;
                String str = aVarA.a;
                if (str != null) {
                    messageObtainMessage.obj = str;
                }
                this.b.getMainHandler().sendMessage(messageObtainMessage);
            } else {
                if (aVarA != null) {
                }
                q.p = daVarA;
                Cdo.a(this.a, daVarA);
                interrupt();
            }
            if (aVarA.x != null) {
                cm.a().a(aVarA.x.a);
            }
            if (!db.b(this.a) && (cVar = aVarA.A) != null) {
                new cz(this.a, "2dmap", cVar.a, cVar.b).a();
            }
            JSONObject jSONObject = aVarA.f5187t;
            if (jSONObject != null) {
                int i = q.q;
                if (jSONObject.has("t")) {
                    i = JSONObjectProtectorUtils.getInt(jSONObject, "t");
                }
                bg.a().b("period_day", i);
                if (jSONObject.has("able")) {
                    boolean zA = cr.a(JSONObjectProtectorUtils.getString(jSONObject, "able"), false);
                    bg.a();
                    bg.b("UpdateDataActiveEnable", zA);
                    MapsInitializer.setUpdateDataActiveEnable(zA);
                }
                if (jSONObject.has("oi")) {
                    q.a(cr.a(JSONObjectProtectorUtils.getString(jSONObject, "oi"), false));
                }
            }
            cr.a.d dVar = aVarA.y;
            if (dVar != null) {
                String str2 = dVar.b;
                String str3 = dVar.a;
                String str4 = dVar.c;
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                    new dz(this.a, new ea(str3, str2, str4, aVarA.a()), cm.a()).a();
                } else {
                    new dz(this.a, null, cm.a()).a();
                }
            }
            q.p = daVarA;
            Cdo.a(this.a, daVarA);
            interrupt();
        } catch (Throwable th) {
            interrupt();
            Cdo.c(th, "AMapDelegateImpGLSurfaceView", "mVerfy");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public g(Context context, y yVar) {
        this.a = context;
        this.b = yVar;
    }
}
