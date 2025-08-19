package com.benchmark.collection;

import X.AbstractC2267861Div;
import X.C1784050wPw;
import X.C2267761Dil;
import X.C2267801Dip;
import X.C2267911Dj0;
import X.C2267961Dj5;
import X.C2268001Dj9;
import X.C2268111DjK;
import X.CallableC2267811Diq;
import X.InterfaceC2268151DjO;
import Y.ACallableS397S0100000_10;
import com.benchmark.collection.ByteBenchV2;
import com.benchmark.tools.DefaultSharedpreference;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class ByteBenchV2 extends AbstractC2267861Div {
    public C2267801Dip LIZIZ;
    public long LIZJ;
    public volatile STATUS LIZLLL = STATUS.INVALID;
    public final C2267961Dj5 LJ = new C2267961Dj5(this);

    public enum STATUS {
        INVALID,
        INIT,
        LOADING,
        LOAD,
        START,
        RUN,
        STOPPING,
        STOP,
        QUITTING
    }

    public final void LIZIZ() {
        C2267801Dip c2267801Dip = this.LIZIZ;
        c2267801Dip.getClass();
        if (C2267911Dj0.LIZJ.LIZIZ.LJ) {
            try {
                if (c2267801Dip.LJI) {
                    C1784050wPw.LIZ("ByteBenchServiceManager");
                    c2267801Dip.LIZIZ.unbindService(c2267801Dip.LIZJ);
                    c2267801Dip.LIZ = null;
                    c2267801Dip.LJI = false;
                    c2267801Dip.LIZJ = null;
                    return;
                }
                return;
            } catch (Throwable th) {
                C2267761Dil.LIZ(th);
                return;
            }
        }
        c2267801Dip.LJFF.release();
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [X.1Diu] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.1Dis] */
    public final void LIZ(final String str) {
        if (str != null) {
            DefaultSharedpreference.getInstance().setString(C2268001Dj9.LJIJI.LIZ, "benchmark", str);
        } else {
            str = DefaultSharedpreference.getInstance().getString(C2268001Dj9.LJIJI.LIZ, "benchmark");
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("status_code", -1);
            if (iOptInt != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadByteBenchProcess failed: ");
                sb.append(iOptInt);
                sb.append("  ");
                sb.append(jSONObject.optString("message"));
                StringBuilderCache.release(sb);
                C1784050wPw.LIZIZ("BytebenchV2");
                this.LIZ.LIZ(103, -iOptInt, "loadBytebench with invalid status_code");
                return;
            }
            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(JSONObjectProtectorUtils.getJSONObject(jSONObject, "data"), "resource_list");
            if (jSONArray == null) {
                C2268111DjK.LIZ(new CallableC2267811Diq(this, str), C2268111DjK.LJ);
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(JSONArrayProtectorUtils.getString(jSONArray, i));
            }
            final ?? r4 = new Runnable() { // from class: X.1Dis
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ByteBenchV2 byteBenchV2 = this.b;
                    String str2 = str;
                    byteBenchV2.getClass();
                    C2268111DjK.LIZ(new CallableC2267811Diq(byteBenchV2, str2), C2268111DjK.LJ);
                }
            };
            final ?? r3 = new Runnable() { // from class: X.1Diu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZ.LIZ(103, -1, "check resource failed");
                }
            };
            C1784050wPw.LIZ("BytebenchV2");
            C2268111DjK.LIZ(new ACallableS397S0100000_10(arrayList, 4), C2268111DjK.LJ).LIZIZ(new InterfaceC2268151DjO<Boolean, Void>() { // from class: X.1Diy
                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC2268151DjO
                public final void LIZ(C2268111DjK c2268111DjK) {
                    TResult tresult;
                    if (c2268111DjK.LIZJ()) {
                        synchronized (c2268111DjK.LIZJ) {
                            tresult = c2268111DjK.LIZ;
                        }
                        boolean zBooleanValue = ((Boolean) tresult).booleanValue();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("checkTestResource result ");
                        sb2.append(zBooleanValue);
                        StringBuilderCache.release(sb2);
                        C1784050wPw.LIZ("BytebenchV2");
                        if (zBooleanValue) {
                            Runnable runnable = r4;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                        Runnable runnable2 = r3;
                        if (runnable2 == null) {
                            return;
                        }
                        runnable2.run();
                    }
                }
            }, C2268111DjK.LJFF);
        } catch (Exception e) {
            this.LIZ.LIZ(103, -1, e.getMessage());
            C2267761Dil.LIZ(e);
        }
    }
}
