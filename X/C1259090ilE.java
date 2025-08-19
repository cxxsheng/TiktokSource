package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.ProtectorType;
import com.bytedance.mt.protector.SelfDataManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0ilE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1259090ilE {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;
    public static volatile boolean LIZJ;
    public static volatile int LIZLLL;
    public static InterfaceC1259130ilI LJ = new InterfaceC1259130ilI() { // from class: X.0ill
        @Override // X.InterfaceC1259130ilI
        public final void LIZ() {
        }

        @Override // X.InterfaceC1259130ilI
        public final void LIZIZ() {
        }

        @Override // X.InterfaceC1259130ilI
        public final void LIZJ() {
        }

        @Override // X.InterfaceC1259130ilI
        public final void LIZLLL() {
        }

        @Override // X.InterfaceC1259130ilI
        public final void LJ(Throwable th) {
            if (th != null) {
                Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("protector_throwable_repo", 1);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                th.printStackTrace(new PrintStream(byteArrayOutputStream));
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeString("protector_throwable_key", byteArrayOutputStream.toString());
            }
        }
    };

    public static boolean LIZIZ() {
        if (!LIZJ) {
            return false;
        }
        if (LIZLLL == 0) {
            LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("safe_protector_config_repo", 1).getBoolean("safe_protector_enable_key", LIZ);
            LIZLLL = 1;
            if (!LIZIZ) {
                String string = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("safe_protector_config_repo", 1).getString("safe_protector_config_key", "[]");
                String.format("loadConfImmediately lastConfig %s", string);
                LJ.LIZJ();
                LIZLLL(GsonProtectorUtils.parse(new JsonParser(), string).getAsJsonArray());
            }
            String.format("IMMEDIATELY_INIT lastEnable: %b", Boolean.valueOf(LIZ));
            LJ.LIZJ();
        }
        return LIZ;
    }

    public static JsonObject LIZJ() {
        SelfDataManager selfDataManager = SelfDataManager.LJ;
        JsonObject jsonObject = new JsonObject();
        JsonArray jsonArray = new JsonArray();
        selfDataManager.LIZ.get();
        synchronized (selfDataManager.LIZIZ) {
            Iterator<SelfDataManager.SelfDataItem> it = selfDataManager.LIZIZ.iterator();
            while (it.hasNext()) {
                jsonArray.add(it.next().toJsonObject(selfDataManager.LIZJ));
            }
            selfDataManager.LIZIZ.size();
        }
        jsonObject.add("initTimeStamp", new JsonPrimitive((Number) Long.valueOf(selfDataManager.LIZLLL)));
        jsonObject.add("reportTimeStamp", new JsonPrimitive((Number) Long.valueOf(System.currentTimeMillis())));
        jsonObject.add("data", jsonArray);
        String strC = O.C("toJsonObject", jsonObject.toString());
        InterfaceC1259130ilI interfaceC1259130ilI = LJ;
        String.format("%s %s", "BusinessTokenManager", strC);
        interfaceC1259130ilI.LIZLLL();
        return jsonObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0136  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(com.google.gson.JsonArray r13) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1259090ilE.LIZLLL(com.google.gson.JsonArray):void");
    }

    public static C1259140ilJ LIZ(ProtectorType protectorType, Throwable th) {
        C1259140ilJ c1259140ilJ;
        String strTrim;
        C1259120ilH c1259120ilH = C1259120ilH.LIZIZ;
        c1259120ilH.getClass();
        if (protectorType != null && ((ArrayList) c1259120ilH.LIZ).size() != 0) {
            Iterator it = ((ArrayList) c1259120ilH.LIZ).iterator();
            while (it.hasNext()) {
                C1259100ilF c1259100ilF = (C1259100ilF) it.next();
                c1259100ilF.getClass();
                if (protectorType.getName().equals(c1259100ilF.LIZIZ)) {
                    StackTraceElement[] stackTrace = th.getStackTrace();
                    int i = 0;
                    int i2 = -1;
                    while (i2 < stackTrace.length && i < c1259100ilF.LIZ.length) {
                        if (i2 == -1) {
                            strTrim = th.toString().trim();
                        } else {
                            strTrim = stackTrace[i2].toString().trim();
                        }
                        i2++;
                        if (strTrim.contains(c1259100ilF.LIZ[i].trim())) {
                            i++;
                        }
                    }
                    if (i == c1259100ilF.LIZ.length && c1259100ilF.LIZLLL != null) {
                        if ("string".equals(c1259100ilF.LIZJ)) {
                            c1259140ilJ = new C1259140ilJ(c1259100ilF.LIZLLL.getAsString());
                        } else if ("int".equals(c1259100ilF.LIZJ)) {
                            c1259140ilJ = new C1259140ilJ(Integer.valueOf(c1259100ilF.LIZLLL.getAsInt()));
                        } else if ("long".equals(c1259100ilF.LIZJ)) {
                            c1259140ilJ = new C1259140ilJ(Long.valueOf(c1259100ilF.LIZLLL.getAsLong()));
                        } else if ("float".equals(c1259100ilF.LIZJ)) {
                            c1259140ilJ = new C1259140ilJ(Float.valueOf(c1259100ilF.LIZLLL.getAsFloat()));
                        } else if ("double".equals(c1259100ilF.LIZJ)) {
                            c1259140ilJ = new C1259140ilJ(Double.valueOf(c1259100ilF.LIZLLL.getAsDouble()));
                        } else if ("boolean".equals(c1259100ilF.LIZJ)) {
                            c1259140ilJ = new C1259140ilJ(Boolean.valueOf(c1259100ilF.LIZLLL.getAsBoolean()));
                        } else if ("jsonElement".equals(c1259100ilF.LIZJ)) {
                            c1259140ilJ = new C1259140ilJ(c1259100ilF.LIZLLL);
                        } else if ("null".equals(c1259100ilF.LIZJ)) {
                            c1259140ilJ = new C1259140ilJ(null);
                        }
                        InterfaceC1259130ilI interfaceC1259130ilI = LJ;
                        if (interfaceC1259130ilI != null) {
                            interfaceC1259130ilI.LJ(th);
                        }
                        return c1259140ilJ;
                    }
                }
            }
        }
        return null;
    }
}
