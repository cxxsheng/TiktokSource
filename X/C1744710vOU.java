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
import com.ss.android.ugc.aweme.im.service.model.ImageUploadLogParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0vOU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1744710vOU extends C1744820vOf implements InterfaceC558330LoK {
    public static int k;
    public CallbackRunnable _d_p;
    public String h;
    public final boolean i = true;
    public final C2320651Fls j = new C2320651Fls(0);

    public void LJIJJLI(long j) {
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public C1744710vOU() {
        int i = k + 1;
        k = i;
        this.a = String.valueOf(i);
    }

    @Override // X.RunnableC1744890vOm, java.lang.Runnable
    public final void run() {
        int iOptInt;
        C2320651Fls c2320651Fls = this.j;
        if (c2320651Fls == null) {
            C558610Lom c558610Lom = new C558610Lom(3);
            c558610Lom.LIZ(-17L);
            C558620Lon c558620Lon = c558610Lom.LIZ;
            c558620Lon.LIZLLL = "PhotoUploadItem checkState";
            LIZJ(c558620Lon);
            return;
        }
        c2320651Fls.LIZ = this;
        if (!C1900090zR6.LIZIZ(this.h)) {
            C558610Lom c558610Lom2 = new C558610Lom(3);
            c558610Lom2.LIZ(-9L);
            String str = this.h;
            C558620Lon c558620Lon2 = c558610Lom2.LIZ;
            c558620Lon2.LIZJ = str;
            c558620Lon2.LIZLLL = "PhotoUploadItem checkState";
            LIZJ(c558620Lon2);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            C2320651Fls c2320651Fls2 = this.j;
            String str2 = this.h;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(Constants.LIZ);
            sb.append("upload/image/");
            String strLIZIZ = c2320651Fls2.LIZIZ(this, str2, StringBuilderCache.release(sb), null);
            if (!TextUtils.isEmpty(strLIZIZ) && strLIZIZ.equals("retry_upload")) {
                IMLog.i("upload retry");
                return;
            }
            if (TextUtils.isEmpty(strLIZIZ)) {
                IMLog.i("upload response null");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(strLIZIZ);
                if (jSONObject.has("status_code")) {
                    iOptInt = jSONObject.optInt("status_code");
                    if (iOptInt == 0) {
                        UrlModel urlModel = (UrlModel) GsonUtil.LJ(UrlModel.class, JSONObjectProtectorUtils.getString(jSONObject, "data"));
                        if (urlModel != null && urlModel.getUrlList() != null && !urlModel.getUrlList().isEmpty()) {
                            LJIJJLI(System.currentTimeMillis() - jCurrentTimeMillis);
                            LJJ(urlModel, this.h);
                            return;
                        }
                        C558610Lom c558610Lom3 = new C558610Lom(3);
                        c558610Lom3.LIZ(-13L);
                        C558620Lon c558620Lon3 = c558610Lom3.LIZ;
                        c558620Lon3.LIZLLL = "PhotoUploadItem";
                        LIZJ(c558620Lon3);
                        return;
                    }
                } else {
                    iOptInt = -1;
                }
                C558610Lom c558610Lom4 = new C558610Lom(3);
                c558610Lom4.LIZ(iOptInt);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                C558620Lon c558620Lon4 = c558610Lom4.LIZ;
                c558620Lon4.LIZJ = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                c558620Lon4.LIZLLL = "PhotoUploadItem";
                LIZJ(c558620Lon4);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.sender.pho.pho13", "ru", "java/lang/Exception", ProfileManager.VERSION);
                C558610Lom c558610Lom5 = new C558610Lom(3);
                c558610Lom5.LIZ(-1L);
                c558610Lom5.LIZIZ(e);
                C558620Lon c558620Lon5 = c558610Lom5.LIZ;
                c558620Lon5.LIZLLL = "PhotoUploadItem";
                LIZJ(c558620Lon5);
                C559630LqQ.LIZJ(e);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.mediaselectpage.sender.pho.pho13", "ru", "java/lang/Exception", ProfileManager.VERSION);
            C558610Lom c558610Lom6 = new C558610Lom(3);
            c558610Lom6.LIZ(-1L);
            c558610Lom6.LIZIZ(e2);
            C558620Lon c558620Lon6 = c558610Lom6.LIZ;
            c558620Lon6.LIZLLL = "PhotoUploadItem";
            LIZJ(c558620Lon6);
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

    public final void LJIL(InterfaceC558370LoO interfaceC558370LoO) {
        this.f = interfaceC558370LoO;
        C2320651Fls c2320651Fls = this.j;
        if (c2320651Fls != null) {
            c2320651Fls.LIZ = this;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C1744710vOU) && this.h != null) {
            return this.a.equals(((RunnableC1744890vOm) obj).a);
        }
        return false;
    }

    public void LIZJ(C558620Lon c558620Lon) {
        LJIILIIL();
        if (this.i) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("upload_method", LJIILJJIL());
            c1849320y7D.LJIJJLI(System.currentTimeMillis() - this.e, "upload_duration");
            c1849320y7D.LJI(Boolean.valueOf(this.d), "is_auto_retry");
            c1849320y7D.LJJIFFI("upload_type", "tt_uploader");
            c1849320y7D.LJI(Double.valueOf(C1900090zR6.LJIIJJI(this.h)), "origin_size");
            c1849320y7D.LJJIFFI("log_extra", this.h);
            if (c558620Lon != null) {
                c1849320y7D.LJI(c558620Lon.LIZ, "error_stage");
                c1849320y7D.LJI(c558620Lon.LIZIZ, "error_code");
                c1849320y7D.LJJIFFI("error_msg", c558620Lon.LIZJ);
                c1849320y7D.LJJIFFI("error_source", c558620Lon.LIZLLL);
            }
            C1724830usQ.LIZIZ("pic", false, c1849320y7D);
        }
    }

    public void LJJ(UrlModel urlModel, String str) {
        LJIILL(urlModel, str, true);
    }

    public void LJIILL(UrlModel urlModel, String str, boolean z) {
        Map<String, String> mobParams;
        InterfaceC558370LoO interfaceC558370LoO = this.f;
        if (interfaceC558370LoO != null && (interfaceC558370LoO instanceof InterfaceC558330LoK)) {
            ((InterfaceC558330LoK) interfaceC558370LoO).LJIILL(urlModel, str, z);
        }
        LJIILIIL();
        if (this.i) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("url", GsonUtil.LJIIJJI(urlModel));
            c1849320y7D.LJIJJLI(System.currentTimeMillis() - this.e, "upload_duration");
            c1849320y7D.LJJIFFI("upload_method", LJIILJJIL());
            c1849320y7D.LJI(Double.valueOf(C1900090zR6.LJIIJJI(str)), "upload_size");
            c1849320y7D.LJI(Boolean.valueOf(this.d), "is_auto_retry");
            c1849320y7D.LJI(Double.valueOf(C1900090zR6.LJIIJJI(str)), "origin_size");
            if (z) {
                c1849320y7D.LJJIFFI("upload_type", "rx_uploader");
            } else {
                c1849320y7D.LJJIFFI("upload_type", "res_uploader");
            }
            try {
                ImageUploadLogParams imageUploadLogParams = this.g;
                if (imageUploadLogParams != null && (mobParams = imageUploadLogParams.getMobParams()) != null) {
                    for (Map.Entry<String, String> entry : mobParams.entrySet()) {
                        c1849320y7D.LJJIFFI(entry.getKey(), entry.getValue());
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.sender.pho.pho13", "ocom10", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJ(e);
            }
            C1724830usQ.LIZIZ("pic", true, c1849320y7D);
        }
    }
}
