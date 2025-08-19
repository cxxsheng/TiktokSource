package X;

import android.view.ViewGroup;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.random.RandomKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0QFt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C671580QFt {
    public static final Random LJII = RandomKt.Random(System.currentTimeMillis());
    public final boolean LIZ;
    public final C0QGH LIZIZ;
    public final C0QG0 LIZJ;
    public final DataCenter LIZLLL;
    public final ViewGroup LJ;
    public boolean LJFF;
    public final List<C666790Pys> LJI;

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZJ() {
        if (!this.LIZ) {
            Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
            if (num != null && num.intValue() == 2) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void LIZIZ() {
        C0QGH c0qgh = this.LIZIZ;
        if (c0qgh != null) {
            c0qgh.LJII(false, null, new InterfaceC907490Zc8() { // from class: X.0QFx
                @Override // X.InterfaceC907490Zc8
                public final void onResult(int i) {
                    this.LIZ.LIZIZ.LJFF(true);
                }
            }, true, "", false);
        }
        C0QGH c0qgh2 = this.LIZIZ;
        if (c0qgh2 != null) {
            c0qgh2.LJII(false, null, new InterfaceC907490Zc8() { // from class: X.0QFy
                @Override // X.InterfaceC907490Zc8
                public final void onResult(int i) {
                    this.LIZ.LIZIZ.LJFF(false);
                }
            }, false, "", false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        if (r5 != null) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C20993716yq LIZ() {
        /*
            r7 = this;
            boolean r0 = r7.LIZ
            r6 = 0
            if (r0 == 0) goto L21
            X.0C8L r0 = X.InterfaceC304490Bps.O3
            r0.getClass()
            X.0Bps r0 = X.C0C8L.LIZ()
            if (r0 == 0) goto L20
            X.0CBI r0 = r0.getAnchorRtcManager()
            if (r0 == 0) goto L20
            X.0CL3 r0 = r0.LJJJJIZL()
            if (r0 == 0) goto L20
            com.ss.avframework.livestreamv2.core.LiveCore r5 = r0.LIZIZ
            if (r5 != 0) goto Lbe
        L20:
            return r6
        L21:
            X.0C7v r0 = X.InterfaceC309940Byf.o2
            r0.getClass()
            X.0Byf r0 = X.C312800C7v.LIZ()
            if (r0 == 0) goto Ld0
            X.0Ovs r0 = r0.getLiveStream()
            if (r0 == 0) goto Ld0
            com.ss.avframework.livestreamv2.core.LiveCore r0 = r0.getLiveCore()
        L36:
            java.lang.String r4 = "[MultiLinkEffect]MultiLinkEffectManager"
            if (r0 == 0) goto L3f
            java.lang.String r0 = "acquireLiveCoreInstance not null"
            com.bytedance.android.live.core.log.ALogger.i(r4, r0)
        L3f:
            X.0Byf r0 = X.C312800C7v.LIZ()
            if (r0 == 0) goto Lce
            X.0Ovs r0 = r0.getLiveStream()
            if (r0 == 0) goto Lce
            com.ss.avframework.livestreamv2.core.LiveCore r5 = r0.getLiveCore()
        L4f:
            X.0C8M r0 = X.C0C3Q.Q3
            r0.getClass()
            X.0C3Q r0 = X.C0C8M.LIZ()
            if (r0 == 0) goto Lcc
            X.0CBI r0 = r0.LLZ()
            if (r0 == 0) goto Lcc
            X.0CL3 r0 = r0.LJJJJIZL()
            if (r0 == 0) goto Lcc
            com.ss.avframework.livestreamv2.core.LiveCore r3 = r0.LIZIZ
        L68:
            X.0C3Q r0 = X.C0C8M.LIZ()
            if (r0 == 0) goto Lca
            X.0CBI r1 = r0.LLZ()
        L72:
            boolean r0 = r1 instanceof X.C316200CKx
            if (r0 == 0) goto Lc8
            X.0CKx r1 = (X.C316200CKx) r1
            if (r1 == 0) goto Lc8
            X.0Ovs r0 = r1.LIZIZ()
            if (r0 == 0) goto Lc8
            com.ss.avframework.livestreamv2.core.LiveCore r2 = r0.getLiveCore()
        L84:
            X.0C3Q r0 = X.C0C8M.LIZ()
            if (r0 == 0) goto Lc6
            X.0CBI r0 = r0.LLZ()
        L8e:
            boolean r0 = r0 instanceof com.bytedance.android.live.liveinteract.plantform.core.RtcManager
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "acquireLiveCoreInstance "
            r1.append(r0)
            r1.append(r5)
            r0 = 32
            r1.append(r0)
            r1.append(r3)
            r1.append(r0)
            r1.append(r2)
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.i(r4, r0)
            if (r5 != 0) goto Lbe
            if (r3 != 0) goto Lc4
            if (r2 == 0) goto L20
            r5 = r2
        Lbe:
            X.16yq r0 = new X.16yq
            r0.<init>(r5)
            return r0
        Lc4:
            r5 = r3
            goto Lbe
        Lc6:
            r0 = r6
            goto L8e
        Lc8:
            r2 = r6
            goto L84
        Lca:
            r1 = r6
            goto L72
        Lcc:
            r3 = r6
            goto L68
        Lce:
            r5 = r6
            goto L4f
        Ld0:
            r0 = r6
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C671580QFt.LIZ():X.16yq");
    }

    public final void LIZLLL(final Function1 cb, boolean z) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        final long jNextLong = LJII.nextLong();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEffectEnable.session:");
        sb.append(jNextLong);
        sb.append(". enable:");
        sb.append(z);
        ALogger.i("[MultiLinkEffect]MultiLinkEffectManager", StringBuilderCache.release(sb));
        if (this.LIZIZ == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setEffectEnable.session:");
            sb2.append(jNextLong);
            sb2.append(". failed, effect interface is null.");
            ALogger.e("[MultiLinkEffect]MultiLinkEffectManager", StringBuilderCache.release(sb2), new Throwable());
            cb.invoke(Boolean.FALSE);
            return;
        }
        final boolean zLIZJ = LIZJ();
        if (zLIZJ) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("setEffectEnable.session:");
            sb3.append(jNextLong);
            sb3.append(". Use LiveCore.");
            ALogger.i("[MultiLinkEffect]MultiLinkEffectManager", StringBuilderCache.release(sb3));
            C20993716yq c20993716yqLIZ = LIZ();
            if (c20993716yqLIZ == null) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("setEffectEnable.session:");
                sb4.append(jNextLong);
                sb4.append(". failed, LiveCore instance is null.");
                ALogger.e("[MultiLinkEffect]MultiLinkEffectManager", StringBuilderCache.release(sb4), new Throwable());
                cb.invoke(Boolean.FALSE);
                return;
            }
            this.LIZIZ.LJ(c20993716yqLIZ);
        }
        if (z) {
            this.LIZIZ.LJII(true, new InterfaceC671950QHe() { // from class: X.0QG1
                @Override // X.InterfaceC671950QHe
                public final void onMessageReceived(int i, long j, long j2, String str) throws JSONException {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("setEffectEnable.session:");
                    sb5.append(jNextLong);
                    sb5.append(". Enable onMessageReceived:");
                    sb5.append(i);
                    sb5.append(',');
                    sb5.append(j);
                    sb5.append(',');
                    sb5.append(j2);
                    sb5.append(',');
                    sb5.append(str);
                    ALogger.i("[MultiLinkEffect]MultiLinkEffectManager", StringBuilderCache.release(sb5));
                    if (i == 57) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("eventName", "live_gift_effect_message");
                        jSONObject.put("msgID", i);
                        jSONObject.put("arg1", j);
                        jSONObject.put("arg2", j2);
                        jSONObject.put("arg3", str);
                        ((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).sendEventToAllJsBridges("H5_webcastNotification", jSONObject);
                    }
                }
            }, new InterfaceC907490Zc8() { // from class: X.0QFu
                /* JADX WARN: Removed duplicated region for block: B:38:0x00c9  */
                /* JADX WARN: Removed duplicated region for block: B:51:0x0130  */
                @Override // X.InterfaceC907490Zc8
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onResult(int r10) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 506
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C671590QFu.onResult(int):void");
                }
            }, zLIZJ, "", false);
        } else {
            this.LIZIZ.LJII(false, null, new InterfaceC907490Zc8() { // from class: X.0QFv
                @Override // X.InterfaceC907490Zc8
                public final void onResult(int i) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("setEffectEnable.session:");
                    sb5.append(jNextLong);
                    sb5.append(". Disable onResult:");
                    sb5.append(i);
                    ALogger.i("[MultiLinkEffect]MultiLinkEffectManager", StringBuilderCache.release(sb5));
                    cb.invoke(Boolean.TRUE);
                }
            }, zLIZJ, "", false);
        }
    }

    public C671580QFt(boolean z, C0QGH c0qgh, C0QG0 c0qg0, DataCenter dataCenter, ViewGroup mLinkRootView) {
        Intrinsics.checkNotNullParameter(mLinkRootView, "mLinkRootView");
        this.LIZ = z;
        this.LIZIZ = c0qgh;
        this.LIZJ = c0qg0;
        this.LIZLLL = dataCenter;
        this.LJ = mLinkRootView;
        this.LJI = new ArrayList();
    }
}
