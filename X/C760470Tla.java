package X;

import com.ss.android.ugc.aweme.tools.infini.core.project.InfiniPack;
import com.ss.android.ugc.aweme.tools.infini.core.project.InfiniProject;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tla, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C760470Tla {
    public static final long LIZ(InfiniProject infiniProject) {
        Intrinsics.checkNotNullParameter(infiniProject, "<this>");
        Iterator it = ((ArrayList) infiniProject.LIZJ).iterator();
        int duration = 0;
        while (it.hasNext()) {
            InfiniPack infiniPack = (InfiniPack) it.next();
            Intrinsics.checkNotNullParameter(infiniPack, "<this>");
            duration += infiniPack.getEditor().LJIIJ().getDuration();
        }
        return duration;
    }
}
