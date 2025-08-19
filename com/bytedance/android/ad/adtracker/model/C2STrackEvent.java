package com.bytedance.android.ad.adtracker.model;

import X.AbstractC2335681GOd;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class C2STrackEvent extends AbstractC2335681GOd {
    public int LJIIIZ;
    public final String LJIIJ;
    public final Map<String, String> LJIIJJI;
    public final Map<String, String> LJIIL;
    public boolean LJIILIIL;
    public long LJIILJJIL;

    @Override // X.AbstractC2335681GOd
    public final String LIZ() {
        return this.LJIIJ;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        public List<String> LIZLLL;
        public String LJ;
        public JSONObject LJFF;
        public String LJI;
        public Map<String, String> LJII;
        public long LIZ = -1;
        public boolean LIZIZ = true;
        public long LIZJ = -1;
        public final long LJIIIIZZ = -1;

        public C2STrackEvent build() {
            C2STrackEvent c2STrackEvent = new C2STrackEvent(this.LIZ, this.LIZLLL, this.LJI, this.LIZIZ, this.LIZJ, this.LJ, this.LJFF, this.LJII);
            c2STrackEvent.LJIILJJIL = this.LJIIIIZZ;
            c2STrackEvent.LJIILIIL = false;
            return c2STrackEvent;
        }

        public Builder adExtJson(JSONObject jSONObject) {
            this.LJFF = jSONObject;
            return this;
        }

        public Builder adId(long j) {
            this.LIZ = j;
            return this;
        }

        public Builder logExtra(String str) {
            this.LJ = str;
            return this;
        }

        public Builder standard(boolean z) {
            this.LIZIZ = z;
            return this;
        }

        public Builder trackLabel(String str) {
            this.LJI = str;
            return this;
        }

        public Builder urls(List<String> list) {
            this.LIZLLL = list;
            return this;
        }

        public final void LIZ(Map map) {
            if (map != null && map.size() != 0) {
                if (this.LJII == null) {
                    this.LJII = map;
                    return;
                }
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    String str2 = (String) entry.getValue();
                    if (!TextUtils.isEmpty(str)) {
                        if (this.LJII == null) {
                            this.LJII = new HashMap();
                        }
                        if (TextUtils.isEmpty(str2)) {
                            this.LJII.remove(str);
                        } else {
                            this.LJII.put(str, str2);
                        }
                    }
                }
            }
        }
    }

    public final String toString() {
        int size;
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("C2STrackEvent{adid:");
        sb.append(this.LIZJ);
        sb.append(",non_std_adid:");
        sb.append(this.LJ);
        sb.append(",usize:");
        List<String> list = this.LJFF;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        sb.append(size);
        sb.append(",key:");
        if (TextUtils.isEmpty(this.LIZIZ)) {
            str = "empty";
        } else {
            str = this.LIZIZ;
        }
        sb.append(str);
        sb.append(",label:");
        sb.append(this.LJIIJ);
        sb.append(",create_time:");
        sb.append(this.LJIIIIZZ);
        sb.append(",retry_when_network_available:");
        sb.append(this.LJIILIIL);
        sb.append(",expire_seconds:");
        sb.append(this.LJIILJJIL);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public C2STrackEvent(long j, List list, String str, boolean z, long j2, String str2, JSONObject jSONObject, Map map) {
        this(UUID.randomUUID().toString(), "c2s", j, list, str, z, j2, str2, jSONObject, 0, map, null);
    }

    public C2STrackEvent(String str, String str2, long j, List<String> list, String str3, boolean z, long j2, String str4, JSONObject jSONObject, int i, Map<String, String> map, Map<String, String> map2) {
        super(str, str2, j, list, z, j2, str4, jSONObject);
        this.LJIIJ = "";
        this.LJIILJJIL = -1L;
        this.LJIIJ = str3;
        this.LJIIIZ = i;
        this.LJIIJJI = map;
        this.LJIIL = map2;
    }
}
