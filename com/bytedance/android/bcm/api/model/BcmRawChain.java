package com.bytedance.android.bcm.api.model;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class BcmRawChain implements BcmChainModel {
    public List<Item> LIZ = new ArrayList();

    /* loaded from: classes47.dex */
    public static class Item {
        public String LIZ;
        public String LIZIZ;
        public String LIZJ;
        public String LIZLLL;
        public Content LJ;

        public static final class Content {
            public BcmParams LIZ;
            public BcmParams LIZIZ;

            public final BcmParams getPage() {
                return this.LIZ;
            }

            public final BcmParams getUnit() {
                return this.LIZIZ;
            }
        }

        public final String getBtm() {
            return this.LIZIZ;
        }

        public final String getBtmShowId() {
            return this.LIZJ;
        }

        public final Content getContent() {
            return this.LJ;
        }

        public final String getPageId() {
            return this.LIZ;
        }

        public JSONObject LIZ() {
            JSONObject jSONObject;
            BcmParams unit;
            BcmParams page;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("page_id", this.LIZ);
                jSONObject2.put("btm", this.LIZIZ);
                jSONObject2.put("btm_show_id", this.LIZJ);
                JSONObject jSONObject3 = new JSONObject();
                try {
                    Content content = this.LJ;
                    JSONObject jSONObject4 = null;
                    if (content != null && (page = content.getPage()) != null) {
                        jSONObject = page.toJSONObject();
                    } else {
                        jSONObject = null;
                    }
                    jSONObject3.put("page", jSONObject);
                    Content content2 = this.LJ;
                    if (content2 != null && (unit = content2.getUnit()) != null) {
                        jSONObject4 = unit.toJSONObject();
                    }
                    jSONObject3.put("unit", jSONObject4);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.bc.api.mo.BcmRawChain$Item", "tjson", "java/lang/Throwable", ProfileManager.VERSION);
                }
                jSONObject2.put(MiPushMessage.KEY_CONTENT, jSONObject3);
                jSONObject2.put("jump_with_token", this.LIZLLL);
                return jSONObject2;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.bc.api.mo.BcmRawChain$Item", "tjson", "java/lang/Throwable", ProfileManager.VERSION);
                return jSONObject2;
            }
        }

        public final void setBtm(String str) {
            this.LIZIZ = str;
        }
    }

    public final List<Item> getList() {
        return this.LIZ;
    }

    public JSONObject toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            try {
                Iterator<T> it = this.LIZ.iterator();
                while (it.hasNext()) {
                    jSONArray.put(((Item) it.next()).LIZ());
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.bc.api.mo.BcmRawChain", "tjson", "java/lang/Throwable", ProfileManager.VERSION);
            }
            jSONObject.put("chain", jSONArray);
            jSONObject.put("bcm_chain_id", UUID.randomUUID().toString());
            return jSONObject;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.bc.api.mo.BcmRawChain", "tjson", "java/lang/Throwable", ProfileManager.VERSION);
            return jSONObject;
        }
    }
}
