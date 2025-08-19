package com.bytedance.android.livesdk.gift.platform.core.utils.recorder;

import X.C1638910sdq;
import X.C1639120seB;
import X.C1640380sgD;
import X.C1640400sgF;
import X.C1646440spz;
import X.InterfaceC1639040se3;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public abstract class BaseRecorder implements InterfaceC1639040se3 {
    public final String LIZ;
    public final boolean LIZIZ;
    public final Map<String, C1639120seB> LIZJ;
    public boolean LIZLLL;
    public final int LJ;

    @Override // X.InterfaceC1639040se3
    public void LJ() {
        try {
            if (this.LIZIZ) {
                C1638910sdq.LIZJ(this.LIZ, "flushAll size:" + this.LIZJ.size());
            }
            Iterator it = ((LinkedHashMap) this.LIZJ).entrySet().iterator();
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (LJIIIZ((C1639120seB) entry.getValue(), jCurrentTimeMillis)) {
                    LJIIIIZZ(entry.getKey(), (C1639120seB) entry.getValue());
                    i++;
                } else if (this.LIZIZ) {
                    C1638910sdq.LIZ(this.LIZ, "not report because startConsume is " + ((C1639120seB) entry.getValue()).LIZJ + " && beginIgnoreReport is " + ((C1639120seB) entry.getValue()).LIZIZ + ": " + ((String) entry.getKey()) + ' ' + entry.getValue());
                }
                it.remove();
                if (i >= this.LJ) {
                    C1638910sdq.LIZJ(this.LIZ, "too many report item,ignore.remain size:" + this.LIZJ.size());
                    break;
                }
            }
            if (i > 0) {
                C1638910sdq.LIZJ(this.LIZ, "report " + i + " records");
            }
            this.LIZLLL = false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.co.ut.rec1.bas209", "flual", "java/lang/Exception", ProfileManager.VERSION);
            C1638910sdq.LIZIZ(this.LIZ, "flushall err:" + e.getMessage());
        }
    }

    public final void LJII(Object msgId) {
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        this.LIZJ.remove(msgId.toString());
    }

    public BaseRecorder(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActionRecorder-");
        sb.append(name);
        this.LIZ = StringBuilderCache.release(sb);
        ReadOnlyProperty readOnlyProperty = C1646440spz.LJJ;
        KProperty<?>[] kPropertyArr = C1646440spz.LIZ;
        this.LIZIZ = ((Boolean) readOnlyProperty.getValue(null, kPropertyArr[22])).booleanValue();
        this.LIZJ = new LinkedHashMap();
        this.LJ = ((Number) C1646440spz.LJIL.getValue(null, kPropertyArr[21])).intValue();
    }

    @Override // X.InterfaceC1639040se3
    public final void LIZIZ(String stage) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        LJFF("GiftTrayMessageManager", stage);
        if (!this.LIZLLL) {
            Map<String, C1639120seB> map = this.LIZJ;
            "GiftTrayMessageManager".toString();
            LJIIIIZZ("GiftTrayMessageManager", (C1639120seB) ((LinkedHashMap) map).get("GiftTrayMessageManager"));
            if (this.LIZIZ) {
                String str = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("flushOnce:");
                Map<String, C1639120seB> map2 = this.LIZJ;
                "GiftTrayMessageManager".toString();
                sb.append(((LinkedHashMap) map2).get("GiftTrayMessageManager"));
                C1638910sdq.LIZ(str, StringBuilderCache.release(sb));
            }
            this.LIZLLL = true;
        }
        LJII("GiftTrayMessageManager");
    }

    @Override // X.InterfaceC1639040se3
    public final void LJFF(Object msgId, String stage) {
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        Intrinsics.checkNotNullParameter(stage, "stage");
        LIZJ(msgId, stage, AFLambdaS390S0000000_32.get$arr$(198));
    }

    public boolean LJIIIZ(C1639120seB record, long j) {
        Intrinsics.checkNotNullParameter(record, "record");
        if (!record.LIZIZ && record.LIZJ != 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1639040se3
    public final void LIZ(Object msgId, String stage) {
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        Intrinsics.checkNotNullParameter(stage, "stage");
        LJFF(msgId, stage);
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("flushLog:");
        sb.append(((LinkedHashMap) this.LIZJ).get(msgId.toString()));
        C1638910sdq.LIZ(str, StringBuilderCache.release(sb));
        LJII(msgId);
    }

    @Override // X.InterfaceC1639040se3
    public final void LJI(Object msgId, String otherInfo) {
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        Intrinsics.checkNotNullParameter(otherInfo, "otherInfo");
        if (this.LIZIZ) {
            String str = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("flushSilent:");
            sb.append(otherInfo);
            sb.append(',');
            sb.append(((LinkedHashMap) this.LIZJ).get(msgId.toString()));
            C1638910sdq.LIZ(str, StringBuilderCache.release(sb));
        }
        LJII(msgId);
    }

    public final void LJIIIIZZ(Object msgId, C1639120seB c1639120seB) {
        String string;
        String str;
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        if (this.LIZIZ) {
            String str2 = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("report ");
            sb.append(c1639120seB);
            C1638910sdq.LIZJ(str2, StringBuilderCache.release(sb));
        }
        String string2 = msgId.toString();
        if (c1639120seB == null || (string = c1639120seB.toString()) == null) {
            string = "";
        }
        C1640400sgF c1640400sgF = null;
        if (c1639120seB != null) {
            str = c1639120seB.LJ;
            c1640400sgF = c1639120seB.LJII;
        } else {
            str = null;
        }
        C1640380sgD.LIZ(string2, string, str, c1640400sgF);
    }

    @Override // X.InterfaceC1639040se3
    public final void LIZLLL(Object msgId, String stage, C1640400sgF c1640400sgF) {
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        Intrinsics.checkNotNullParameter(stage, "stage");
        LIZJ(msgId, stage, new ALambdaS916S0100000_32(c1640400sgF, 428));
        LJIIIIZZ(msgId, (C1639120seB) ((LinkedHashMap) this.LIZJ).get(msgId.toString()));
        LJII(msgId);
    }

    @Override // X.InterfaceC1639040se3
    public final void LIZJ(Object msgId, String stage, Function1<? super C1639120seB, Unit> record) {
        boolean z;
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(record, "record");
        C1639120seB c1639120seB = new C1639120seB();
        record.invoke(c1639120seB);
        String string = msgId.toString();
        if (this.LIZJ.containsKey(string)) {
            C1639120seB c1639120seB2 = (C1639120seB) ((LinkedHashMap) this.LIZJ).get(string);
            if (c1639120seB2 != null) {
                if (c1639120seB2.LIZJ == 0) {
                    c1639120seB2.LIZJ = c1639120seB.LIZJ;
                }
                if (stage.length() > 0) {
                    ((ArrayList) c1639120seB2.LJI).add(stage);
                }
                if (c1639120seB.LIZ.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    String str = c1639120seB.LIZ;
                    Intrinsics.checkNotNullParameter(str, "<set-?>");
                    c1639120seB2.LIZ = str;
                }
                if (!c1639120seB2.LIZIZ) {
                    c1639120seB2.LIZIZ = c1639120seB.LIZIZ;
                }
                if (c1639120seB.LIZLLL.length() > 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(c1639120seB2.LIZLLL);
                    sb.append(';');
                    sb.append(c1639120seB.LIZLLL);
                    String strRelease = StringBuilderCache.release(sb);
                    Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
                    c1639120seB2.LIZLLL = strRelease;
                }
                C1640400sgF c1640400sgF = c1639120seB.LJII;
                if (c1640400sgF != null) {
                    c1639120seB2.LJII = c1640400sgF;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(c1639120seB2.LIZLLL);
                    sb2.append(c1639120seB2.LJII);
                    String strRelease2 = StringBuilderCache.release(sb2);
                    Intrinsics.checkNotNullParameter(strRelease2, "<set-?>");
                    c1639120seB2.LIZLLL = strRelease2;
                }
                if (this.LIZIZ) {
                    String str2 = this.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("stage ");
                    sb3.append(string);
                    sb3.append(' ');
                    sb3.append(c1639120seB2);
                    C1638910sdq.LIZ(str2, StringBuilderCache.release(sb3));
                    return;
                }
                return;
            }
            return;
        }
        Map<String, C1639120seB> map = this.LIZJ;
        ((ArrayList) c1639120seB.LJI).add(stage);
        if (this.LIZIZ) {
            String str3 = this.LIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("stage ");
            sb4.append(string);
            sb4.append(' ');
            sb4.append(c1639120seB);
            C1638910sdq.LIZ(str3, StringBuilderCache.release(sb4));
        }
        map.put(string, c1639120seB);
    }
}
