package X;

import com.ss.android.ugc.aweme.poi.anchor.task.publish.GroupExtensionStateModel;
import com.ss.android.ugc.aweme.services.publish.ExtensionState;
import com.ss.android.ugc.aweme.services.publish.GroupPublishModel;
import com.ss.android.ugc.aweme.shortvideo.model.StarAtlasPublishModel;
import java.util.BitSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Yd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20834816Yd {
    public ExtensionState LIZ;
    public final BitSet LIZIZ;
    public boolean LIZJ;
    public final /* synthetic */ GroupExtensionStateModel LIZLLL;

    public C20834816Yd(GroupExtensionStateModel groupExtensionStateModel) {
        this.LIZLLL = groupExtensionStateModel;
        ExtensionState extensionState = GroupExtensionStateModel.g;
        this.LIZ = extensionState.copy(StarAtlasPublishModel.class, extensionState.isAvailable, extensionState.isSelected, extensionState.isEnable);
        this.LIZIZ = new BitSet();
    }

    public final void LIZ(int i, boolean z) {
        boolean z2;
        ExtensionState state;
        this.LIZIZ.set(i, z);
        if (this.LIZIZ.cardinality() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 == this.LIZJ) {
            return;
        }
        if (z2) {
            ExtensionState extensionState = this.LIZ;
            state = extensionState.copy(extensionState.identity, true, true, extensionState.isEnable);
        } else {
            ExtensionState extensionState2 = this.LIZ;
            state = extensionState2.copy(extensionState2.identity, extensionState2.isAvailable, false, extensionState2.isEnable);
        }
        Intrinsics.checkNotNullParameter(state, "state");
        if (!Intrinsics.areEqual(this.LIZ, state)) {
            GroupPublishModel.OnExtensionStateChangedListener onExtensionStateChangedListener = this.LIZLLL.e;
            if (onExtensionStateChangedListener != null) {
                onExtensionStateChangedListener.onStateChanged(state);
            }
            this.LIZ = state;
        }
        this.LIZJ = z2;
    }
}
