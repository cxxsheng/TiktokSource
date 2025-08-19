package X;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.tools.infini.core.project.InfiniPack;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TlY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C760450TlY {
    public final Function5<InfiniPack, PackComposer, Pair<Integer, Integer>, CreationData, InfiniPackData, NLEModel> LIZ;
    public final Function3<InfiniPack, CreationData, InfiniPackData, NLEModel> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C760450TlY) {
            return CheckNpe.checkEqual(((C760450TlY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniPackConfig:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C760450TlY(Function5<? super InfiniPack, ? super PackComposer, ? super Pair<Integer, Integer>, ? super CreationData, ? super InfiniPackData, ? extends NLEModel> restoreFirstTimeFactory, Function3<? super InfiniPack, ? super CreationData, ? super InfiniPackData, ? extends NLEModel> restoreFactory) {
        Intrinsics.checkNotNullParameter(restoreFirstTimeFactory, "restoreFirstTimeFactory");
        Intrinsics.checkNotNullParameter(restoreFactory, "restoreFactory");
        this.LIZ = restoreFirstTimeFactory;
        this.LIZIZ = restoreFactory;
    }
}
