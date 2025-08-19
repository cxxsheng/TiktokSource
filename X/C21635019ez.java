package X;

import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tetris.abs.AbsComponentsManager;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19ez, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21635019ez extends AbsComponentsManager<State> {
    public final List<BaseComponentGroup<? extends ViewModel>> LJIIIIZZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21635019ez(List<BaseComponentGroup<? extends ViewModel>> groups) {
        super(groups);
        Intrinsics.checkNotNullParameter(groups, "groups");
        this.LJIIIIZZ = groups;
    }

    public final C0O4J LJII(String componentName) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        C0O4J c0o4j = (C0O4J) ((LinkedHashMap) this.LIZJ).get(componentName);
        if (c0o4j == null) {
            return null;
        }
        return c0o4j;
    }

    public final void LJI(State state, Bundle bundle, C039G c039g) {
        Intrinsics.checkNotNullParameter(state, "state");
        LIZ(state, bundle, c039g);
    }
}
