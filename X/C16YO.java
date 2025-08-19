package X;

import com.ss.android.ugc.aweme.extension.group.GroupPublishExtension;
import com.ss.android.ugc.aweme.services.publish.ExtensionState;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.services.publish.IGroupPublishExtension;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16YO, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16YO<T> implements IGroupPublishExtension.SubExtensionCallback {
    public final Class<T> LIZ;
    public final IAVPublishExtension<T> LIZIZ;
    public final GroupPublishExtension LIZJ;
    public ExtensionState LIZLLL;
    public boolean LJ;
    public final /* synthetic */ GroupPublishExtension LJFF;

    @Override // com.ss.android.ugc.aweme.services.publish.IGroupPublishExtension.SubExtensionCallback
    public final void onClick(IAVPublishExtension<?> extension) {
        Intrinsics.checkNotNullParameter(extension, "extension");
        GroupPublishExtension groupPublishExtension = this.LJFF;
        C16YQ c16yq = groupPublishExtension.g;
        ArrayList<C16YO<?>> extensions = groupPublishExtension.b;
        c16yq.getClass();
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        CreativeMonitorExperiment.LJII("common_task_binding_button_click", new ALambdaS515S0200000_42(c16yq, (C16YQ) extensions, (List<? extends C16YO<?>>) 46));
    }

    public C16YO(GroupPublishExtension groupPublishExtension, Class<T> clazz, IAVPublishExtension<T> extension, GroupPublishExtension groupExtension) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(extension, "extension");
        Intrinsics.checkNotNullParameter(groupExtension, "groupExtension");
        this.LJFF = groupPublishExtension;
        this.LIZ = clazz;
        this.LIZIZ = extension;
        this.LIZJ = groupExtension;
        if (extension instanceof IGroupPublishExtension.SubExtension) {
            ((IGroupPublishExtension.SubExtension) extension).setCallback(this);
        }
        ExtensionState empty = ExtensionState.Companion.getEmpty();
        this.LIZLLL = empty.copy(clazz, empty.isAvailable, false, empty.isEnable);
    }
}
