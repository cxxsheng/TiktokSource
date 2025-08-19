package com.bytedance.android.livesdk.gift.effect.model;

import X.C1634870sXK;
import X.C1637970scK;
import X.InterfaceC1642830skA;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.model.ExtraEffectInfo;
import com.bytedance.android.livesdk.gift.model.GiftTrayInfo;
import com.bytedance.android.livesdk.gift.model.IAnchorGiftData;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.SendTogetherInfo;
import com.bytedance.android.livesdk.gift.model.SeriesPlayGiftData;
import com.bytedance.android.livesdk.message.model.ITextEffect;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes27.dex */
public class EffectMessage implements InterfaceC1642830skA {
    public SendTogetherInfo E;
    public ExtraEffectInfo F;
    public int G;
    public int Q;
    public long a;
    public long b;
    public int c;
    public String d;
    public int f;
    public boolean g;
    public IBaseUser h;
    public IBaseUser i;
    public String j;
    public ITextEffect k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public long f6453m;
    public GiftTrayInfo p;
    public C1634870sXK q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public IAnchorGiftData f6454t;
    public int u;
    public int v;
    public boolean w;
    public long x;
    public String y;
    public ICommonMessageData z;
    public Map<Long, C1637970scK> e = new LinkedHashMap();
    public String n = "";
    public boolean o = false;
    public List<String> A = new ArrayList();
    public final Map<Integer, Long> B = new HashMap();
    public IGift C = null;
    public int D = 0;
    public boolean H = false;
    public int I = -1;

    /* renamed from: J, reason: collision with root package name */
    public int f6451J = 0;
    public boolean K = false;
    public int L = 0;
    public List<Long> M = new ArrayList();
    public String N = "";

    /* renamed from: O, reason: collision with root package name */
    public boolean f6452O = false;
    public List<SeriesPlayGiftData> P = null;

    public static class PlayableAsset {
        public String lynxSchema;
        public String passThroughData;
        public int resourceType;

        public String getLynxSchema() {
            return this.lynxSchema;
        }

        public String getPassThroughData() {
            return this.passThroughData;
        }

        public int getResourceType() {
            return this.resourceType;
        }

        public void setLynxSchema(String str) {
            this.lynxSchema = str;
        }

        public void setPassThroughData(String str) {
            this.passThroughData = str;
        }

        public void setResourceType(int i) {
            this.resourceType = i;
        }
    }

    @Override // X.InterfaceC1642830skA
    public final boolean LIZ() {
        return this.o;
    }

    public final int LIZIZ() {
        return this.u;
    }

    public final long LIZJ() {
        return this.x;
    }

    public final SendTogetherInfo LIZLLL() {
        return this.E;
    }

    @Override // X.InterfaceC1642830skA
    public final String LJFF() {
        return this.d;
    }

    @Override // X.InterfaceC1642830skA
    public final String getDescription() {
        return this.j;
    }

    @Override // X.InterfaceC1642830skA
    public final long getEffectId() {
        return this.b;
    }

    @Override // X.InterfaceC1642830skA
    public final IBaseUser getFromUser() {
        return this.i;
    }

    @Override // X.InterfaceC1642830skA
    public final long getGiftId() {
        return this.l;
    }

    @Override // X.InterfaceC1642830skA
    public final String getInteractGiftInfo() {
        return this.r;
    }

    @Override // X.InterfaceC1642830skA
    public final String getLogId() {
        return this.n;
    }

    @Override // X.InterfaceC1642830skA
    public final long getMsgId() {
        return this.a;
    }

    @Override // X.InterfaceC1642830skA
    public final int getPriority() {
        return this.c;
    }

    @Override // X.InterfaceC1642830skA
    public final long getRepeatCount() {
        return this.f6453m;
    }

    @Override // X.InterfaceC1642830skA
    public final IBaseUser getToUser() {
        return this.h;
    }

    @Override // X.InterfaceC1642830skA
    public final String getTraceId() {
        return this.y;
    }

    @Override // X.InterfaceC1642830skA
    public final boolean isLocal() {
        return this.w;
    }

    public final void LJ(int i, long j) {
        ((HashMap) this.B).put(Integer.valueOf(i), Long.valueOf(j));
    }
}
