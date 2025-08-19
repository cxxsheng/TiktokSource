package X;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.preload.ActionMultiThreadMode;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.preload.PreloadScene;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0udS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1715550udS<RESULT> {
    public final Set<String> LIZ = new LinkedHashSet();

    public boolean LIZ(Conversation conversation, RESULT result) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        return true;
    }

    public abstract String LIZIZ();

    public abstract RESULT LIZJ(Conversation conversation, RESULT result, PreloadScene preloadScene);

    public abstract boolean LIZLLL(Conversation conversation, RESULT result, PreloadScene preloadScene);

    public ActionMultiThreadMode LJ(PreloadScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return ActionMultiThreadMode.MULTI;
    }
}
