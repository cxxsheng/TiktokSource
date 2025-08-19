package X;

import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Evb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301201Evb {
    public final boolean LIZ;
    public final C2301191Eva LIZIZ;
    public final List<SlipEffect> LIZJ;
    public final UIEvent<Integer> LIZLLL;
    public final UIEvent<Integer> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2301201Evb)) {
            return false;
        }
        C2301201Evb c2301201Evb = (C2301201Evb) obj;
        return this.LIZ == c2301201Evb.LIZ && Intrinsics.areEqual(this.LIZIZ, c2301201Evb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2301201Evb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2301201Evb.LIZLLL) && Intrinsics.areEqual(this.LJ, c2301201Evb.LJ);
    }

    public final int hashCode() {
        int iHashCode = (((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        UIEvent<Integer> uIEvent = this.LIZLLL;
        int iHashCode2 = (iHashCode + (uIEvent == null ? 0 : uIEvent.hashCode())) * 31;
        UIEvent<Integer> uIEvent2 = this.LJ;
        return iHashCode2 + (uIEvent2 != null ? uIEvent2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SelectNativeTextTemplateUIState(showState=");
        sb.append(this.LIZ);
        sb.append(", panelUIConfig=");
        sb.append(this.LIZIZ);
        sb.append(", templateData=");
        sb.append(this.LIZJ);
        sb.append(", landingIndex=");
        sb.append(this.LIZLLL);
        sb.append(", updateDataEvent=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2301201Evb(boolean z, C2301191Eva panelUIConfig, List<? extends SlipEffect> templateData, UIEvent<Integer> uIEvent, UIEvent<Integer> uIEvent2) {
        Intrinsics.checkNotNullParameter(panelUIConfig, "panelUIConfig");
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        this.LIZ = z;
        this.LIZIZ = panelUIConfig;
        this.LIZJ = templateData;
        this.LIZLLL = uIEvent;
        this.LJ = uIEvent2;
    }

    public static C2301201Evb LIZ(C2301201Evb c2301201Evb, boolean z, List list, UIEvent uIEvent, UIEvent uIEvent2, int i) {
        C2301191Eva panelUIConfig;
        UIEvent uIEvent3 = uIEvent2;
        UIEvent uIEvent4 = uIEvent;
        List templateData = list;
        boolean z2 = z;
        if ((i & 1) != 0) {
            z2 = c2301201Evb.LIZ;
        }
        if ((i & 2) != 0) {
            panelUIConfig = c2301201Evb.LIZIZ;
        } else {
            panelUIConfig = null;
        }
        if ((i & 4) != 0) {
            templateData = c2301201Evb.LIZJ;
        }
        if ((i & 8) != 0) {
            uIEvent4 = c2301201Evb.LIZLLL;
        }
        if ((i & 16) != 0) {
            uIEvent3 = c2301201Evb.LJ;
        }
        c2301201Evb.getClass();
        Intrinsics.checkNotNullParameter(panelUIConfig, "panelUIConfig");
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        return new C2301201Evb(z2, panelUIConfig, templateData, uIEvent4, uIEvent3);
    }
}
