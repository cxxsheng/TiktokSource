package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.creationkit.jni.NPApplyTarget;
import com.bytedance.creationkit.jni.NPFollowShootParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ytB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1879060ytB {
    public final CreationData LIZ;
    public final GenericTemplate LIZIZ;
    public final NPApplyTarget LIZJ;
    public final String LIZLLL;
    public final EditEffectPanelPerfMonitor LJ;
    public final Function1<String, Unit> LJFF;
    public final Function0<LifecycleOwner> LJI;
    public final C1879090ytE LJII;
    public final ArrayList<NPFollowShootParam> LJIIIIZZ;

    public C1879060ytB() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1879060ytB)) {
            return false;
        }
        C1879060ytB c1879060ytB = (C1879060ytB) obj;
        return Intrinsics.areEqual(this.LIZ, c1879060ytB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1879060ytB.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1879060ytB.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1879060ytB.LIZLLL) && Intrinsics.areEqual(this.LJ, c1879060ytB.LJ) && Intrinsics.areEqual(this.LJFF, c1879060ytB.LJFF) && Intrinsics.areEqual(this.LJI, c1879060ytB.LJI) && Intrinsics.areEqual(this.LJII, c1879060ytB.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1879060ytB.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        EditEffectPanelPerfMonitor editEffectPanelPerfMonitor = this.LJ;
        int iHashCode2 = (iHashCode + (editEffectPanelPerfMonitor == null ? 0 : editEffectPanelPerfMonitor.hashCode())) * 31;
        Function1<String, Unit> function1 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function0<LifecycleOwner> function0 = this.LJI;
        int iHashCode4 = (((iHashCode3 + (function0 == null ? 0 : function0.hashCode())) * 31) + this.LJII.hashCode()) * 31;
        ArrayList<NPFollowShootParam> arrayList = this.LJIIIIZZ;
        return iHashCode4 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ApplyGenericTemplateActionParams(creationData=");
        sb.append(this.LIZ);
        sb.append(", genericTemplate=");
        sb.append(this.LIZIZ);
        sb.append(", toTarget=");
        sb.append(this.LIZJ);
        sb.append(", preprocessPath=");
        sb.append(this.LIZLLL);
        sb.append(", monitor=");
        sb.append(this.LJ);
        sb.append(", toast=");
        sb.append(this.LJFF);
        sb.append(", lifecycleOwner=");
        sb.append(this.LJI);
        sb.append(", config=");
        sb.append(this.LJII);
        sb.append(", followShootEditParam=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1879060ytB(CreationData creationData, GenericTemplate genericTemplate, NPApplyTarget toTarget, String preprocessPath, EditEffectPanelPerfMonitor editEffectPanelPerfMonitor, Function1 function1, Function0 function0, ArrayList arrayList, int i) {
        C1879090ytE config;
        if ((i & 128) != 0) {
            config = new C1879090ytE(0);
        } else {
            config = null;
        }
        arrayList = (i & 256) != 0 ? null : arrayList;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(genericTemplate, "genericTemplate");
        Intrinsics.checkNotNullParameter(toTarget, "toTarget");
        Intrinsics.checkNotNullParameter(preprocessPath, "preprocessPath");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = creationData;
        this.LIZIZ = genericTemplate;
        this.LIZJ = toTarget;
        this.LIZLLL = preprocessPath;
        this.LJ = editEffectPanelPerfMonitor;
        this.LJFF = function1;
        this.LJI = function0;
        this.LJII = config;
        this.LJIIIIZZ = arrayList;
    }
}
