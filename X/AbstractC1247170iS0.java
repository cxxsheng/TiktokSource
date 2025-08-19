package X;

import android.media.AudioRecord;
import android.os.Message;
import androidx.collection.RenamedArrayMap;
import com.bytedance.helios.api.consumer.AnchorExtra;
import com.bytedance.helios.api.consumer.ClosureExtra;
import com.bytedance.helios.api.consumer.PrivacyEventLegacy;
import com.bytedance.helios.sdk.HeliosEnvImpl;
import com.bytedance.helios.sdk.anchor.FloatingViewMonitor;
import com.bytedance.helios.sdk.detector.ApiConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iS0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1247170iS0 extends AbstractC1246530iQy implements InterfaceC1247450iSS {
    public static final String[] LIZLLL = {"FORE_START_FORE_END", "FORE_START_BACK_END", "BACK_START_FORE_END", "BACK_START_BACK_END"};
    public final CopyOnWriteArrayList<PrivacyEventLegacy> LIZIZ = new CopyOnWriteArrayList<>();
    public InterfaceC1247420iSP LIZJ;

    public abstract List<Integer> LJIIIZ(int i);

    public abstract String LJIIJ();

    @Override // X.InterfaceC1247450iSS
    public final List<PrivacyEventLegacy> LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1247450iSS
    public final void LIZ() {
        this.LIZIZ.clear();
        InterfaceC1247420iSP interfaceC1247420iSP = this.LIZJ;
        if (interfaceC1247420iSP != null) {
            interfaceC1247420iSP.LIZJ();
        }
    }

    public AbstractC1247170iS0() {
        String strLJIIJ = LJIIJ();
        synchronized (C1247360iSJ.LIZJ) {
            RenamedArrayMap<String, InterfaceC1247450iSS> renamedArrayMap = new RenamedArrayMap<>(C1247360iSJ.LIZ);
            renamedArrayMap.put(strLJIIJ, this);
            C1247360iSJ.LIZ = renamedArrayMap;
        }
    }

    public long LJIIJJI(PrivacyEventLegacy privacyEventLegacy) {
        int iHashCode;
        Object thisOrClass = privacyEventLegacy.u1.getThisOrClass();
        if (thisOrClass != null) {
            iHashCode = thisOrClass.hashCode();
        } else {
            iHashCode = 0;
        }
        return iHashCode;
    }

    public final void LJII(InterfaceC1247550iSc interfaceC1247550iSc) {
        String resourceId = interfaceC1247550iSc.getResourceId();
        String strLIZ = interfaceC1247550iSc.LIZ();
        int[] iArrLIZIZ = interfaceC1247550iSc.LIZIZ();
        int[] types = interfaceC1247550iSc.getTypes();
        int length = iArrLIZIZ.length;
        for (int i = 0; i < length; i++) {
            int i2 = iArrLIZIZ[i];
            this.LIZ.put(i2, new ApiConfig(resourceId, strLIZ, i2, types[i]));
        }
    }

    public final void LJIILJJIL(PrivacyEventLegacy privacyEventLegacy) {
        Iterator<PrivacyEventLegacy> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            PrivacyEventLegacy next = it.next();
            if (next.y1 == null && next.f7557Y == LJIIJJI(privacyEventLegacy)) {
                next.y1 = new ClosureExtra(privacyEventLegacy.U, 0L);
            }
        }
    }

    public final void LJIIIIZZ(final PrivacyEventLegacy privacyEventLegacy) {
        String str;
        Set<Object> historyFloatingViewEvents;
        List<C471460IUb> allEvents = FloatingViewMonitor.INSTANCE.getAllEvents();
        long jLJIIJJI = LJIIJJI(privacyEventLegacy);
        privacyEventLegacy.f7554J = LJIIJ();
        if (!privacyEventLegacy.Q) {
            str = "FORE_START";
        } else {
            str = "BACK_START";
        }
        privacyEventLegacy.R = str;
        privacyEventLegacy.f7557Y = jLJIIJJI;
        privacyEventLegacy.L0 = 0;
        privacyEventLegacy.V.put("runtimeObjHashCode", Long.valueOf(jLJIIJJI));
        AnchorExtra anchorExtra = new AnchorExtra(0, 0L, new LinkedHashSet(), new LinkedHashSet());
        privacyEventLegacy.x1 = anchorExtra;
        Set<Object> floatingViewEvents = anchorExtra.getFloatingViewEvents();
        if (floatingViewEvents != null) {
            floatingViewEvents.addAll(allEvents);
        }
        AnchorExtra anchorExtra2 = privacyEventLegacy.x1;
        if (anchorExtra2 != null && (historyFloatingViewEvents = anchorExtra2.getHistoryFloatingViewEvents()) != null) {
            historyFloatingViewEvents.addAll(allEvents);
        }
        if (privacyEventLegacy.u1.getThisOrClass() instanceof AudioRecord) {
            Map<String, Object> map = privacyEventLegacy.V;
            Object thisOrClass = privacyEventLegacy.u1.getThisOrClass();
            if (thisOrClass != null) {
                map.put("audioSessionId", Integer.valueOf(((AudioRecord) thisOrClass).getAudioSessionId()));
            } else {
                throw new TypeCastException("null cannot be cast to non-null type android.media.AudioRecord");
            }
        }
        C1247580iSf.LIZIZ.postDelayed(new Runnable(privacyEventLegacy) { // from class: X.0iSC
            public CallbackRunnable _d_p;
            public final PrivacyEventLegacy a;

            @Override // java.lang.Runnable
            public final void run() {
                List<C1249210iVI> jsbEvents;
                AbstractC1248690iUS abstractC1248690iUS = C1247580iSf.LIZLLL;
                if (abstractC1248690iUS != null && (jsbEvents = abstractC1248690iUS.getJsbEvents()) != null && (!jsbEvents.isEmpty())) {
                    PrivacyEventLegacy privacyEventLegacy2 = this.a;
                    privacyEventLegacy2.C1 = "jsb";
                    privacyEventLegacy2.H1 = jsbEvents;
                    return;
                }
                this.a.C1 = "";
            }

            {
                this.a = privacyEventLegacy;
            }
        }, 50L);
    }

    public final void LJIILIIL(ApiConfig apiConfig, PrivacyEventLegacy privacyEventLegacy) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sensitiveApiCalled: ");
        sb.append(apiConfig);
        sb.append('/');
        sb.append(privacyEventLegacy);
        C1247770iSy.LIZIZ("ClosureActionDetector", StringBuilderCache.release(sb));
        int i = apiConfig.LIZIZ;
        String strRelease = "";
        if (i == 0) {
            if (LJIIJJI(privacyEventLegacy) != 0) {
                LJIIIIZZ(privacyEventLegacy);
                Iterator<PrivacyEventLegacy> it = this.LIZIZ.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    PrivacyEventLegacy next = it.next();
                    if (privacyEventLegacy.f7557Y == next.f7557Y) {
                        if (next != null) {
                            this.LIZIZ.remove(next);
                        }
                    }
                }
                this.LIZIZ.add(privacyEventLegacy);
                StringBuilder sb2 = new StringBuilder("monitorTrigger factors=");
                sb2.append(privacyEventLegacy.K);
                sb2.append(" calledTime=");
                sb2.append(privacyEventLegacy.U);
                sb2.append(" runtimeObjHashcode=");
                sb2.append(privacyEventLegacy.f7557Y);
                sb2.append(" eventCurrentPageHashCode=");
                sb2.append(privacyEventLegacy.T);
                if (privacyEventLegacy.u1.getThisOrClass() instanceof AudioRecord) {
                    StringBuilder sb3 = new StringBuilder(" audioSessionId=");
                    Object thisOrClass = privacyEventLegacy.u1.getThisOrClass();
                    if (thisOrClass != null) {
                        sb3.append(((AudioRecord) thisOrClass).getAudioSessionId());
                        strRelease = sb3.toString();
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type android.media.AudioRecord");
                    }
                }
                sb2.append(strRelease);
                C1247770iSy.LJ("Helios-Log-Monitor-Ability-Api-Call", sb2.toString());
                C1247580iSf.LIZIZ(privacyEventLegacy);
                InterfaceC1247420iSP interfaceC1247420iSP = this.LIZJ;
                if (interfaceC1247420iSP != null) {
                    long j = privacyEventLegacy.f7557Y;
                    interfaceC1247420iSP.LIZ(j, new PrivacyEventLegacy(privacyEventLegacy.I, privacyEventLegacy.f7554J, privacyEventLegacy.K, privacyEventLegacy.L, privacyEventLegacy.M, privacyEventLegacy.N, privacyEventLegacy.f7555O, privacyEventLegacy.P, privacyEventLegacy.Q, privacyEventLegacy.R, privacyEventLegacy.S, privacyEventLegacy.T, privacyEventLegacy.U, privacyEventLegacy.V, privacyEventLegacy.W, privacyEventLegacy.f7556X, j, privacyEventLegacy.Z, privacyEventLegacy.H0, privacyEventLegacy.L0, privacyEventLegacy.P0, privacyEventLegacy.V0, privacyEventLegacy.b1, privacyEventLegacy.g1, privacyEventLegacy.p1, privacyEventLegacy.u1, privacyEventLegacy.v1, privacyEventLegacy.x1, privacyEventLegacy.y1, privacyEventLegacy.C1, privacyEventLegacy.H1, privacyEventLegacy.L1, privacyEventLegacy.P1, privacyEventLegacy.T1, privacyEventLegacy.V1, privacyEventLegacy.b2, privacyEventLegacy.g2, privacyEventLegacy.p2, privacyEventLegacy.u2, privacyEventLegacy.v2, privacyEventLegacy.x2));
                    return;
                }
                return;
            }
            return;
        }
        if (i == 1) {
            long jLJIIJJI = LJIIJJI(privacyEventLegacy);
            List<Integer> listLJIIIZ = LJIIIZ(apiConfig.LIZJ);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("monitorTrigger factors=");
            sb4.append(apiConfig.LIZJ);
            sb4.append(" calledTime=");
            sb4.append(privacyEventLegacy.U);
            sb4.append(' ');
            sb4.append("runtimeObjHashcode=");
            sb4.append(jLJIIJJI);
            sb4.append(" eventCurrentPageHashCode=");
            C1247950iTG c1247950iTG = C1247950iTG.LJIILIIL;
            Intrinsics.checkExpressionValueIsNotNull(c1247950iTG, "LifecycleMonitor.get()");
            int i2 = c1247950iTG.LJFF;
            if (i2 == 0) {
                i2 = c1247950iTG.LJIIJ;
            }
            sb4.append(i2);
            if (privacyEventLegacy.u1.getThisOrClass() instanceof AudioRecord) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(" audioSessionId=");
                Object thisOrClass2 = privacyEventLegacy.u1.getThisOrClass();
                if (thisOrClass2 != null) {
                    sb5.append(((AudioRecord) thisOrClass2).getAudioSessionId());
                    strRelease = StringBuilderCache.release(sb5);
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type android.media.AudioRecord");
                }
            }
            sb4.append(strRelease);
            C1247770iSy.LJ("Helios-Log-Monitor-Ability-Api-Call", StringBuilderCache.release(sb4));
            LJIIL(jLJIIJJI, listLJIIIZ, privacyEventLegacy);
            InterfaceC1247420iSP interfaceC1247420iSP2 = this.LIZJ;
            if (interfaceC1247420iSP2 == null) {
                return;
            }
            interfaceC1247420iSP2.LIZIZ(jLJIIJJI);
            return;
        }
        if (i != 2) {
            return;
        }
        HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
        long jLIZJ = heliosEnvImpl.LJIIL.LJIIJJI().LIZJ();
        Map<String, Set<InterfaceC1247570iSe>> map = C1247580iSf.LIZ;
        Message messageObtain = Message.obtain();
        messageObtain.what = 1000;
        messageObtain.obj = privacyEventLegacy;
        C1247580iSf.LIZIZ.sendMessageDelayed(messageObtain, jLIZJ);
    }

    public final void LJIIL(long j, List list, PrivacyEventLegacy privacyEventLegacy) {
        LJIIIIZZ(privacyEventLegacy);
        for (int size = this.LIZIZ.size() - 1; size >= 0; size--) {
            PrivacyEventLegacy privacyEventLegacy2 = this.LIZIZ.get(size);
            if (privacyEventLegacy2.f7557Y == j && list.contains(Integer.valueOf(privacyEventLegacy2.K))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("removeEndApiCallTrace eventId=");
                sb.append(privacyEventLegacy.K);
                sb.append(" eventName=");
                sb.append(privacyEventLegacy2.L);
                sb.append(' ');
                sb.append("calledTime=");
                sb.append(privacyEventLegacy.U);
                sb.append(" eventStartTime=");
                sb.append(privacyEventLegacy2.U);
                C1247770iSy.LJ("Helios-Log-Monitor-Ability-Api-Call", StringBuilderCache.release(sb));
                int i = !privacyEventLegacy2.Q ? 1 : 0;
                C1247950iTG c1247950iTG = C1247950iTG.LJIILIIL;
                Intrinsics.checkExpressionValueIsNotNull(c1247950iTG, "LifecycleMonitor.get()");
                int i2 = ((i ^ 1) << 1) | ((!c1247950iTG.LJ() ? 1 : 0) ^ 1);
                ClosureExtra closureExtra = privacyEventLegacy2.y1;
                if (closureExtra != null) {
                    closureExtra.setRealCloseTime(privacyEventLegacy.U);
                }
                privacyEventLegacy2.R = LIZLLL[i2];
                String str = privacyEventLegacy2.f7555O;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append(privacyEventLegacy.f7555O);
                privacyEventLegacy2.f7555O = StringBuilderCache.release(sb2);
                privacyEventLegacy2.Z = privacyEventLegacy.Z;
                privacyEventLegacy2.L0 = 1;
                AnchorExtra anchorExtra = privacyEventLegacy2.x1;
                if (anchorExtra != null && anchorExtra.getAnchorCheckCount() > 0) {
                    privacyEventLegacy2.P0.add("pair_delay_close");
                    privacyEventLegacy2.P0.remove("pair_not_close");
                    C1247580iSf.LIZIZ(privacyEventLegacy2);
                }
                this.LIZIZ.remove(size);
            }
        }
        C1247580iSf.LIZIZ(privacyEventLegacy);
    }
}
