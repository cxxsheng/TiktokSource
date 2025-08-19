package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.adinnovation.model.InnovationData;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0qjn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1565720qjn implements InterfaceC1561360qcl {
    public static C1565720qjn LJII;
    public boolean LIZ;
    public String LIZIZ;
    public InterfaceC1565740qjp LIZJ;
    public InterfaceC279890ArI LIZLLL;
    public InnovationData LJ;
    public final HashMap<String, InterfaceC1561360qcl> LJFF = new HashMap<>();
    public final Map<String, InterfaceC1561360qcl> LJI = new ConcurrentHashMap();

    @Override // X.InterfaceC1561360qcl
    public final void load() {
        String str;
        if (this.LIZ) {
            str = "49077650b1c008ddd3556a1afa08abd1";
        } else {
            str = "2e00ab79b254b2f09ca94ea913ac333c";
        }
        if (this.LIZJ != null) {
            Iterator it = ((ConcurrentHashMap) this.LJI).entrySet().iterator();
            while (it.hasNext()) {
                this.LIZJ.LIZ(str, (String) ((Map.Entry) it.next()).getKey(), this.LIZIZ);
                it.remove();
            }
        }
    }

    @Override // X.InterfaceC1561360qcl
    public final void LIZIZ(String str) {
        InterfaceC1561360qcl interfaceC1561360qcl;
        if (this.LJFF.containsKey(str) && (interfaceC1561360qcl = this.LJFF.get(str)) != null) {
            interfaceC1561360qcl.LIZIZ(str);
        }
    }

    @Override // X.InterfaceC1561360qcl
    public final void LIZLLL(String str) {
        InterfaceC1561360qcl interfaceC1561360qcl;
        if (this.LJFF.containsKey(str) && (interfaceC1561360qcl = this.LJFF.get(str)) != null) {
            interfaceC1561360qcl.LIZLLL(str);
        }
    }

    @Override // X.InterfaceC1561360qcl
    public final void LJ(String str) {
        InterfaceC1561360qcl interfaceC1561360qcl;
        if (this.LJFF.containsKey(str) && (interfaceC1561360qcl = this.LJFF.get(str)) != null) {
            interfaceC1561360qcl.LJ(str);
        }
    }

    @Override // X.InterfaceC1561360qcl
    public final void LIZ(String str, String str2) {
        InterfaceC1561360qcl interfaceC1561360qcl;
        if (this.LJFF.containsKey(str) && (interfaceC1561360qcl = this.LJFF.get(str)) != null) {
            interfaceC1561360qcl.LIZ(str, str2);
        }
    }

    @Override // X.InterfaceC1561360qcl
    public final void LIZJ(String str, String str2) {
        InterfaceC1561360qcl interfaceC1561360qcl;
        if (this.LJFF.containsKey(str) && (interfaceC1561360qcl = this.LJFF.get(str)) != null) {
            interfaceC1561360qcl.LIZJ(str, str2);
        }
    }

    public final C1565720qjn LJI(Context context, String str, boolean z, InterfaceC1565740qjp interfaceC1565740qjp, InterfaceC279890ArI interfaceC279890ArI) {
        List<String> channelNames;
        if (context != null && !TextUtils.isEmpty(str)) {
            this.LIZ = z;
            this.LIZJ = interfaceC1565740qjp;
            this.LIZLLL = interfaceC279890ArI;
            try {
                this.LJ = (InnovationData) new Gson().fromJson(str, InnovationData.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.adinnovation.do.InvDownloadManager", "ind", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            InnovationData innovationData = this.LJ;
            if (innovationData != null && innovationData.getResourceData() != null && (channelNames = this.LJ.getResourceData().getChannelNames()) != null && channelNames.size() > 0) {
                for (String str2 : channelNames) {
                    final InnovationData innovationData2 = this.LJ;
                    final InterfaceC279890ArI interfaceC279890ArI2 = this.LIZLLL;
                    InterfaceC1561360qcl interfaceC1561360qcl = new InterfaceC1561360qcl(innovationData2, interfaceC279890ArI2) { // from class: X.0qjq
                        public final InterfaceC279890ArI LIZ;
                        public final String LIZIZ;
                        public final String LIZJ;
                        public long LIZLLL;

                        @Override // X.InterfaceC1561360qcl
                        public final void load() {
                        }

                        public final Map LJFF() {
                            HashMap map = new HashMap();
                            map.put("resource_type", 1);
                            map.put("lynx_url", this.LIZIZ);
                            map.put("sdk_version", "7.2.4");
                            map.put("session_id", this.LIZJ);
                            return map;
                        }

                        @Override // X.InterfaceC1561360qcl
                        public final void LIZIZ(String str3) {
                            if (str3 != null && this.LIZ != null) {
                                this.LIZLLL = System.currentTimeMillis();
                                Map<String, Object> mapLJFF = LJFF();
                                ((HashMap) mapLJFF).put("channel", str3);
                                this.LIZ.LIZ("innovation_ad_resource_download_start", "draw_ad", "innovation_ad", mapLJFF);
                            }
                        }

                        @Override // X.InterfaceC1561360qcl
                        public final void LIZLLL(String str3) {
                            if (str3 != null && this.LIZ != null) {
                                Map<String, Object> mapLJFF = LJFF();
                                HashMap map = (HashMap) mapLJFF;
                                map.put("channel", str3);
                                map.put("success", Boolean.TRUE);
                                this.LIZ.LIZ("innovation_ad_resource_activate_finish", "draw_ad", "innovation_ad", mapLJFF);
                            }
                        }

                        @Override // X.InterfaceC1561360qcl
                        public final void LJ(String str3) {
                            if (str3 != null && this.LIZ != null) {
                                long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZLLL;
                                if (jCurrentTimeMillis < 0) {
                                    jCurrentTimeMillis = 0;
                                }
                                Map<String, Object> mapLJFF = LJFF();
                                HashMap map = (HashMap) mapLJFF;
                                map.put("channel", str3);
                                map.put("duration", Long.valueOf(jCurrentTimeMillis));
                                map.put("success", Boolean.TRUE);
                                this.LIZ.LIZ("innovation_ad_resource_download_finish", "draw_ad", "innovation_ad", mapLJFF);
                            }
                        }

                        {
                            this.LIZ = interfaceC279890ArI2;
                            if (innovationData2 != null && innovationData2.getComponentData() != null) {
                                this.LIZIZ = innovationData2.getComponentData().getUrl();
                            }
                            this.LIZJ = UUID.randomUUID().toString();
                        }

                        @Override // X.InterfaceC1561360qcl
                        public final void LIZ(String str3, String str4) {
                            if (str3 != null && this.LIZ != null) {
                                Map<String, Object> mapLJFF = LJFF();
                                HashMap map = (HashMap) mapLJFF;
                                map.put("channel", str3);
                                map.put("success", Boolean.FALSE);
                                map.put("error_code", -1);
                                map.put("error_msg", str4);
                                this.LIZ.LIZ("innovation_ad_resource_activate_finish", "draw_ad", "innovation_ad", mapLJFF);
                            }
                        }

                        @Override // X.InterfaceC1561360qcl
                        public final void LIZJ(String str3, String str4) {
                            if (str3 != null && this.LIZ != null) {
                                Map<String, Object> mapLJFF = LJFF();
                                HashMap map = (HashMap) mapLJFF;
                                map.put("channel", str3);
                                map.put("success", Boolean.FALSE);
                                map.put("error_code", -1);
                                map.put("error_msg", str4);
                                this.LIZ.LIZ("innovation_ad_resource_download_finish", "draw_ad", "innovation_ad", mapLJFF);
                            }
                        }
                    };
                    this.LJFF.put(str2, interfaceC1561360qcl);
                    ((ConcurrentHashMap) this.LJI).put(str2, interfaceC1561360qcl);
                }
            }
            return this;
        }
        return null;
    }

    public final InterfaceC1561360qcl LJFF(Context context, String str, boolean z, InterfaceC1565740qjp interfaceC1565740qjp, C1565730qjo c1565730qjo, String str2) {
        this.LIZIZ = str2;
        return LJI(context, str, z, interfaceC1565740qjp, c1565730qjo);
    }
}
