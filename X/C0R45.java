package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.flowcontrol.AwemeRecordFlowControlComponent;
import com.ss.android.ugc.aweme.shortvideo.flowcontrol.shootmode.RecordFlowControlShootMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R45, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R45 {
    public final InterfaceC690800QwV LIZ;
    public C0R4D LIZIZ;
    public final RecordFlowControlShootMode LIZJ;
    public boolean LIZLLL;
    public final Function6<? super Boolean, ? super String, ? super Float, ? super Boolean, ? super Boolean, ? super Integer, Unit> LJ;

    public C0R45() {
        this(null, null, null, null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0R45)) {
            return false;
        }
        C0R45 c0r45 = (C0R45) obj;
        return Intrinsics.areEqual(this.LIZ, c0r45.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0r45.LIZIZ) && this.LIZJ == c0r45.LIZJ && this.LIZLLL == c0r45.LIZLLL && Intrinsics.areEqual(this.LJ, c0r45.LJ);
    }

    public final int hashCode() {
        InterfaceC690800QwV interfaceC690800QwV = this.LIZ;
        int iHashCode = (interfaceC690800QwV == null ? 0 : interfaceC690800QwV.hashCode()) * 31;
        C0R4D c0r4d = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c0r4d == null ? 0 : c0r4d.hashCode())) * 31;
        RecordFlowControlShootMode recordFlowControlShootMode = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (recordFlowControlShootMode == null ? 0 : recordFlowControlShootMode.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        Function6<? super Boolean, ? super String, ? super Float, ? super Boolean, ? super Boolean, ? super Integer, Unit> function6 = this.LJ;
        return iHashCode3 + (function6 != null ? function6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraFlowContext(awemeRecordFlowControlApi=");
        sb.append(this.LIZ);
        sb.append(", currentState=");
        sb.append(this.LIZIZ);
        sb.append(", currentMode=");
        sb.append(this.LIZJ);
        sb.append(", temporarilyWorking=");
        sb.append(this.LIZLLL);
        sb.append(", shootScreenByPhotoModule=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0R45(AwemeRecordFlowControlComponent awemeRecordFlowControlComponent, C0R4D c0r4d, RecordFlowControlShootMode recordFlowControlShootMode, Function6 function6, int i) {
        awemeRecordFlowControlComponent = (i & 1) != 0 ? null : awemeRecordFlowControlComponent;
        c0r4d = (i & 2) != 0 ? null : c0r4d;
        recordFlowControlShootMode = (i & 4) != 0 ? null : recordFlowControlShootMode;
        function6 = (i & 16) != 0 ? null : function6;
        this.LIZ = awemeRecordFlowControlComponent;
        this.LIZIZ = c0r4d;
        this.LIZJ = recordFlowControlShootMode;
        this.LIZLLL = false;
        this.LJ = function6;
    }
}
