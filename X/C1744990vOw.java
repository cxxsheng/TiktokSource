package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.0vOw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1744990vOw extends C1744820vOf implements InterfaceC1745070vP4 {
    public static int j;
    public CallbackRunnable _d_p;
    public String h;
    public final C2320651Fls i = new C2320651Fls(1);

    public void LJIL(long j2) {
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public C1744990vOw() {
        int i = j + 1;
        j = i;
        this.a = String.valueOf(i);
    }

    @Override // X.RunnableC1744890vOm, java.lang.Runnable
    public void run() {
        int iOptInt;
        if (!LJIJJLI(this.h)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            C2320651Fls c2320651Fls = this.i;
            String str = this.h;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(Constants.LIZ);
            sb.append("upload/file/");
            String strLIZIZ = c2320651Fls.LIZIZ(this, str, StringBuilderCache.release(sb), null);
            if (!TextUtils.isEmpty(strLIZIZ) && strLIZIZ.equals("retry_upload")) {
                IMLog.i("upload retry");
                return;
            }
            if (TextUtils.isEmpty(strLIZIZ)) {
                IMLog.LIZJ("upload response is null");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(strLIZIZ);
                if (jSONObject.has("status_code")) {
                    iOptInt = jSONObject.optInt("status_code");
                    if (iOptInt == 0) {
                        UrlModel urlModel = (UrlModel) GsonUtil.LJ(UrlModel.class, JSONObjectProtectorUtils.getString(jSONObject, "data"));
                        if (urlModel != null && urlModel.getUrlList() != null && !urlModel.getUrlList().isEmpty()) {
                            LJIL(System.currentTimeMillis() - jCurrentTimeMillis);
                            LJ(urlModel, this.h);
                            return;
                        }
                        C558610Lom c558610Lom = new C558610Lom(3);
                        c558610Lom.LIZ(-13L);
                        C558620Lon c558620Lon = c558610Lom.LIZ;
                        c558620Lon.LIZLLL = "FileUploadItem";
                        LIZJ(c558620Lon);
                        return;
                    }
                } else {
                    iOptInt = -1;
                }
                C558610Lom c558610Lom2 = new C558610Lom(3);
                c558610Lom2.LIZ(iOptInt);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                C558620Lon c558620Lon2 = c558610Lom2.LIZ;
                c558620Lon2.LIZJ = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                c558620Lon2.LIZLLL = "FileUploadItem";
                LIZJ(c558620Lon2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.sender.upl.rxu.fil26", "ru", "java/lang/Exception", ProfileManager.VERSION);
                C558610Lom c558610Lom3 = new C558610Lom(3);
                c558610Lom3.LIZ(-1L);
                c558610Lom3.LIZIZ(e);
                C558620Lon c558620Lon3 = c558610Lom3.LIZ;
                c558620Lon3.LIZLLL = "FileUploadItem";
                LIZJ(c558620Lon3);
                C559630LqQ.LIZJ(e);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.mediaselectpage.sender.upl.rxu.fil26", "ru", "java/lang/Exception", ProfileManager.VERSION);
            C558610Lom c558610Lom4 = new C558610Lom(3);
            c558610Lom4.LIZ(-1L);
            c558610Lom4.LIZIZ(e2);
            C558620Lon c558620Lon4 = c558610Lom4.LIZ;
            c558620Lon4.LIZLLL = "FileUploadItem";
            LIZJ(c558620Lon4);
            C559630LqQ.LIZJ(e2);
        }
    }

    @Override // X.InterfaceC558370LoO
    public final void LIZIZ(double d) {
        InterfaceC558370LoO interfaceC558370LoO = this.f;
        if (interfaceC558370LoO != null) {
            interfaceC558370LoO.LIZIZ(d);
        }
    }

    public void LIZJ(C558620Lon c558620Lon) {
        InterfaceC558370LoO interfaceC558370LoO = this.f;
        if (interfaceC558370LoO != null) {
            interfaceC558370LoO.LIZJ(c558620Lon);
        }
        LJIILIIL();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof C1744990vOw) && this.h != null) {
            return this.a.equals(((RunnableC1744890vOm) obj).a);
        }
        return false;
    }

    public final boolean LJIJJLI(String str) {
        C2320651Fls c2320651Fls = this.i;
        if (c2320651Fls == null) {
            C558610Lom c558610Lom = new C558610Lom(3);
            c558610Lom.LIZ(-17L);
            C558620Lon c558620Lon = c558610Lom.LIZ;
            c558620Lon.LIZLLL = "checkState";
            LIZJ(c558620Lon);
            return false;
        }
        c2320651Fls.LIZ = this;
        if (!C1900090zR6.LIZIZ(str)) {
            C558610Lom c558610Lom2 = new C558610Lom(3);
            c558610Lom2.LIZ(-9L);
            C558620Lon c558620Lon2 = c558610Lom2.LIZ;
            c558620Lon2.LIZLLL = "checkState";
            LIZJ(c558620Lon2);
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1745070vP4
    public void LJ(UrlModel urlModel, String str) {
        InterfaceC558370LoO interfaceC558370LoO = this.f;
        if (interfaceC558370LoO != null && (interfaceC558370LoO instanceof InterfaceC1745070vP4)) {
            ((InterfaceC1745070vP4) interfaceC558370LoO).LJ(urlModel, str);
        }
        LJIILIIL();
    }
}
