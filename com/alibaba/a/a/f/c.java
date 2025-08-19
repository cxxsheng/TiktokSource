package com.alibaba.a.a.f;

import com.GlobalProxyLancet;
import com.alibaba.a.a.a.d;
import com.alibaba.a.a.a.f;
import com.alibaba.a.a.a.h;
import com.alibaba.a.a.g.l;
import com.alibaba.a.b.d.i;
import com.coremedia.iso.boxes.MetaBox;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class c {
    public static void a(h hVar) {
        if (hVar == null) {
            return;
        }
        com.alibaba.a.b.a.a(hVar.a, String.valueOf(hVar.b), hVar.c, hVar.d, hVar.e, hVar.f);
        com.alibaba.a.a.c.a.a().a((com.alibaba.a.a.c.a) hVar);
    }

    public static void a(l lVar, d dVar) {
        Integer numC = lVar.c();
        if (numC != null) {
            f fVarB = f.b(numC.intValue());
            h hVar = (h) com.alibaba.a.a.c.a.a().a(h.class, new Object[0]);
            hVar.b = 6699;
            if (lVar.b() != null) {
                hVar.f.putAll(lVar.b());
            }
            HashMap map = new HashMap();
            map.put(MetaBox.TYPE, com.alibaba.a.a.f.a());
            map.put("_event_id", numC);
            com.alibaba.a.a.c.d dVar2 = (com.alibaba.a.a.c.d) com.alibaba.a.a.c.a.a().a(com.alibaba.a.a.c.d.class, new Object[0]);
            dVar2.put(dVar.c());
            com.alibaba.a.a.c.a.a().a((com.alibaba.a.a.c.a) dVar);
            map.put("data", dVar2);
            hVar.f.put(fVarB.d(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map)));
            hVar.f.put(com.alibaba.a.b.e.a.EVENTID.toString(), String.valueOf(6699));
            b(hVar);
            com.alibaba.a.a.c.a.a().a((com.alibaba.a.a.c.a) dVar2);
        }
    }

    public static void a(Map<l, List<d>> map) {
        Integer numC;
        for (Map.Entry<l, List<d>> entry : map.entrySet()) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            l key = entry.getKey();
            List<d> value = entry.getValue();
            if (value.size() != 0 && (numC = key.c()) != null) {
                f fVarB = f.b(numC.intValue());
                int i = 0;
                h hVar = (h) com.alibaba.a.a.c.a.a().a(h.class, new Object[0]);
                hVar.b = numC.intValue();
                if (key.b() != null) {
                    hVar.f.putAll(key.b());
                }
                HashMap map2 = new HashMap();
                map2.put(MetaBox.TYPE, com.alibaba.a.a.f.a());
                com.alibaba.a.a.c.d dVar = (com.alibaba.a.a.c.d) com.alibaba.a.a.c.a.a().a(com.alibaba.a.a.c.d.class, new Object[0]);
                for (d dVar2 : value) {
                    dVar.put(dVar2.c());
                    if (i == 0) {
                        sb.append(dVar2.e);
                    } else {
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        sb.append(dVar2.e);
                        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                    sb2.append(dVar2.f);
                    i++;
                    com.alibaba.a.a.c.a.a().a((com.alibaba.a.a.c.a) dVar2);
                }
                map2.put("data", dVar);
                hVar.f.put(fVarB.d(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map2)));
                String string = sb.toString();
                String string2 = sb2.toString();
                hVar.f.put(com.alibaba.a.b.e.a.ARG1.toString(), string);
                hVar.f.put(com.alibaba.a.b.e.a.ARG2.toString(), string2);
                hVar.c = string;
                hVar.d = string2;
                b(hVar);
                com.alibaba.a.a.c.a.a().a((com.alibaba.a.a.c.a) dVar);
            }
            com.alibaba.a.a.c.a.a().a((com.alibaba.a.a.c.a) key);
        }
    }

    public static void b(h hVar) {
        i.a("UTUtil", "upload without flowback. args:", hVar.f);
        com.alibaba.a.a.e.a.a().a(hVar.f);
        com.alibaba.a.a.c.a.a().a((com.alibaba.a.a.c.a) hVar);
    }
}
