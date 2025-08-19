package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.lynx.webview.glue.TTWebViewPlugin;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;

/* renamed from: X.1GaJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2338961GaJ extends TTWebViewPlugin implements InterfaceC1683130tnA, InterfaceC2339011GaO {
    public final int LIZIZ;
    public final Context LIZJ;
    public final ViewGroup LIZLLL;
    public final C2338921GaF LJ;
    public AbstractC2339021GaP LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public boolean LJIIL;
    public View LJIILIIL;

    @Override // com.bytedance.lynx.webview.glue.TTWebViewPlugin
    public final Object get(String str) {
        return null;
    }

    @Override // X.InterfaceC1683130tnA
    public final Context getContext() {
        return this.LIZJ;
    }

    public final void LIZLLL() {
        C2338921GaF c2338921GaF = this.LJ;
        c2338921GaF.getClass();
        int i = this.LIZIZ;
        if (((HashMap) c2338921GaF.LIZ).get(Integer.valueOf(i)) == this) {
            ((HashMap) c2338921GaF.LIZ).remove(Integer.valueOf(i));
            c2338921GaF.LIZIZ.LIZIZ.delete(i);
        }
        C2338921GaF c2338921GaF2 = this.LJ;
        Runnable runnable = new Runnable() { // from class: X.1GaM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view;
                C2338961GaJ c2338961GaJ = this.a;
                if (c2338961GaJ.LJIIL && (view = c2338961GaJ.LJIILIIL) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c2338961GaJ.LIZLLL, view);
                    C2338961GaJ c2338961GaJ2 = this.a;
                    c2338961GaJ2.LJIILIIL = null;
                    c2338961GaJ2.LJIIL = false;
                }
                AbstractC2339021GaP abstractC2339021GaP = this.a.LJFF;
                if (abstractC2339021GaP != null) {
                    abstractC2339021GaP.LIZ();
                    this.a.LJFF = null;
                }
            }
        };
        c2338921GaF2.getClass();
        C2338921GaF.LIZ(runnable);
    }

    @Override // X.InterfaceC1683130tnA
    public final void LIZJ(Runnable runnable) {
        if (this.LJ != null) {
            C2338921GaF.LIZ(runnable);
        }
    }

    @Override // X.InterfaceC1683130tnA
    public final void LIZ(String str, JSONObject jSONObject) {
        C2338921GaF c2338921GaF = this.LJ;
        int i = this.LIZIZ;
        C2338941GaH c2338941GaH = c2338921GaF.LIZIZ;
        c2338941GaH.getClass();
        C2338941GaH.LJ.post(new RunnableC2338931GaG(c2338941GaH, String.format(Locale.US, "byted_mixrender_web.invoke(%d,'%s','%s',%d)", Integer.valueOf(i), str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).replace("\\", "\\\\"), -1)));
    }

    public C2338961GaJ(Object obj, C2338921GaF c2338921GaF) throws NumberFormatException {
        super(obj);
        int i = Integer.parseInt((String) query("viewID"));
        this.LIZIZ = i;
        this.LIZJ = (Context) query("context");
        this.LIZLLL = (ViewGroup) query("container");
        this.LJ = c2338921GaF;
        c2338921GaF.getClass();
        C2338961GaJ c2338961GaJ = (C2338961GaJ) ((HashMap) c2338921GaF.LIZ).get(Integer.valueOf(i));
        if (c2338961GaJ != null) {
            c2338961GaJ.LIZLLL();
        }
        ((HashMap) c2338921GaF.LIZ).put(Integer.valueOf(i), this);
        C2338941GaH c2338941GaH = c2338921GaF.LIZIZ;
        c2338941GaH.LIZIZ.put(i, this);
        List<C2339001GaN> list = c2338941GaH.LIZJ.get(i);
        if (list != null) {
            for (C2339001GaN c2339001GaN : list) {
                c2338941GaH.LIZ(i, c2339001GaN.LIZJ, c2339001GaN.LIZ, c2339001GaN.LIZIZ);
            }
            c2338941GaH.LIZJ.delete(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0048  */
    @Override // com.bytedance.lynx.webview.glue.TTWebViewPlugin
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean execute(java.lang.String r7, android.os.Bundle r8) {
        /*
            r6 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            r5 = 0
            if (r0 == 0) goto L8
            return r5
        L8:
            r7.getClass()
            int r1 = r7.hashCode()
            r0 = -1431461666(0xffffffffaaada0de, float:-3.0842597E-13)
            r4 = 2
            r2 = 1
            if (r1 == r0) goto L3e
            r0 = -955936522(0xffffffffc70590f6, float:-34192.96)
            if (r1 == r0) goto L34
            r0 = 1557372922(0x5cd39ffa, float:4.76536929E17)
            if (r1 != r0) goto L48
            java.lang.String r0 = "destroy"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L48
            r3 = 2
        L29:
            java.lang.String r1 = "y"
            java.lang.String r0 = "x"
            if (r3 == 0) goto L6a
            if (r3 == r2) goto L4e
            if (r3 == r4) goto L4a
            return r5
        L34:
            java.lang.String r0 = "updateScroll"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L48
            r3 = 1
            goto L29
        L3e:
            java.lang.String r0 = "updateBounds"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L48
            r3 = 0
            goto L29
        L48:
            r3 = -1
            goto L29
        L4a:
            r6.LIZLLL()
            return r2
        L4e:
            if (r8 == 0) goto L69
            int r0 = r8.getInt(r0)
            r6.LJIIJ = r0
            int r0 = r8.getInt(r1)
            r6.LJIIJJI = r0
            X.1GaF r1 = r6.LJ
            X.1GaL r0 = new X.1GaL
            r0.<init>(r6)
            r1.getClass()
            X.C2338921GaF.LIZ(r0)
        L69:
            return r2
        L6a:
            if (r8 == 0) goto L95
            int r0 = r8.getInt(r0)
            r6.LJI = r0
            int r0 = r8.getInt(r1)
            r6.LJII = r0
            java.lang.String r0 = "width"
            int r0 = r8.getInt(r0)
            r6.LJIIIIZZ = r0
            java.lang.String r0 = "height"
            int r0 = r8.getInt(r0)
            r6.LJIIIZ = r0
            X.1GaF r1 = r6.LJ
            X.1GaL r0 = new X.1GaL
            r0.<init>(r6)
            r1.getClass()
            X.C2338921GaF.LIZ(r0)
        L95:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2338961GaJ.execute(java.lang.String, android.os.Bundle):boolean");
    }

    @Override // X.InterfaceC2339011GaO
    public final void LIZIZ(final String str, final JSONObject jSONObject, final InterfaceC1683140tnB interfaceC1683140tnB) {
        C2338921GaF c2338921GaF = this.LJ;
        Runnable runnable = new Runnable() { // from class: X.1GaK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AbstractC2339021GaP abstractC2339021GaPLIZ;
                if ("initialize".equals(str)) {
                    C2338961GaJ c2338961GaJ = this.d;
                    JSONObject jSONObject2 = jSONObject;
                    InterfaceC1683140tnB interfaceC1683140tnB2 = interfaceC1683140tnB;
                    c2338961GaJ.getClass();
                    if (jSONObject2 != null) {
                        String strOptString = jSONObject2.optString("type");
                        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("properties");
                        if ("image".equalsIgnoreCase(strOptString)) {
                            abstractC2339021GaPLIZ = C1810820x77.LIZ("com.bytedance.lynx.webview.mixrender.image.ImagePluginCreator", c2338961GaJ, jSONObjectOptJSONObject);
                        } else if ("live_player".equalsIgnoreCase(strOptString)) {
                            abstractC2339021GaPLIZ = C1810820x77.LIZ("com.bytedance.lynx.webview.mixrender.live.LivePluginCreator", c2338961GaJ, jSONObjectOptJSONObject);
                        } else if ("video_player".equalsIgnoreCase(strOptString)) {
                            abstractC2339021GaPLIZ = C1810820x77.LIZ("com.bytedance.lynx.webview.mixrender.video.VideoPluginCreator", c2338961GaJ, jSONObjectOptJSONObject);
                        } else {
                            abstractC2339021GaPLIZ = null;
                        }
                        c2338961GaJ.LJFF = abstractC2339021GaPLIZ;
                        if (abstractC2339021GaPLIZ != null && abstractC2339021GaPLIZ.LIZJ() != null) {
                            c2338961GaJ.LJIILIIL = c2338961GaJ.LJFF.LIZJ();
                            C2338921GaF c2338921GaF2 = c2338961GaJ.LJ;
                            RunnableC2338981GaL runnableC2338981GaL = new RunnableC2338981GaL(c2338961GaJ);
                            c2338921GaF2.getClass();
                            C2338921GaF.LIZ(runnableC2338981GaL);
                        }
                    }
                    if (interfaceC1683140tnB2 != null) {
                        if (c2338961GaJ.LJFF != null) {
                            interfaceC1683140tnB2.LIZ(C1810810x76.LIZJ);
                            return;
                        } else {
                            interfaceC1683140tnB2.LIZ(C1810810x76.LJFF);
                            return;
                        }
                    }
                    return;
                }
                if ("destroy".equals(str)) {
                    this.d.LIZLLL();
                    InterfaceC1683140tnB interfaceC1683140tnB3 = interfaceC1683140tnB;
                    if (interfaceC1683140tnB3 == null) {
                        return;
                    }
                    interfaceC1683140tnB3.LIZ(C1810810x76.LIZJ);
                    return;
                }
                AbstractC2339021GaP abstractC2339021GaP = this.d.LJFF;
                if (abstractC2339021GaP != null) {
                    abstractC2339021GaP.LIZIZ(str, jSONObject, interfaceC1683140tnB);
                    return;
                }
                InterfaceC1683140tnB interfaceC1683140tnB4 = interfaceC1683140tnB;
                if (interfaceC1683140tnB4 == null) {
                    return;
                }
                interfaceC1683140tnB4.LIZ(C1810810x76.LJ);
            }
        };
        c2338921GaF.getClass();
        C2338921GaF.LIZ(runnable);
    }
}
