package X;

import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommand;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommandArgs;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.CommandHandleState;
import java.util.Iterator;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hM5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1205060hM5 {
    public final Set<AiStreamCommand> LIZ;
    public final Pair<AiStreamCommand, CommandHandleState> LIZIZ;

    public final boolean LIZ(String str) {
        Object next;
        if (str == null) {
            return false;
        }
        Iterator<T> it = this.LIZ.iterator();
        while (true) {
            String id = null;
            if (!it.hasNext()) {
                return false;
            }
            next = it.next();
            AiStreamCommand aiStreamCommand = (AiStreamCommand) next;
            AiStreamCommandArgs args = aiStreamCommand.getArgs();
            if (args != null) {
                id = args.getId();
            }
            if (Intrinsics.areEqual(id, str) && (Intrinsics.areEqual(aiStreamCommand.getCmd(), "NewCard") || Intrinsics.areEqual(aiStreamCommand.getCmd(), "Replace"))) {
                break;
            }
        }
        if (next == null) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1205060hM5(Set<AiStreamCommand> doing, Pair<AiStreamCommand, ? extends CommandHandleState> lastChanged) {
        Intrinsics.checkNotNullParameter(doing, "doing");
        Intrinsics.checkNotNullParameter(lastChanged, "lastChanged");
        this.LIZ = doing;
        this.LIZIZ = lastChanged;
    }
}
