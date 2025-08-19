package X;

import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vIm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1741170vIm implements InterfaceC1740140vH7 {
    @Override // X.InterfaceC1740140vH7
    public final void LIZ(int i, Resources resources, List<? extends Emoji> list) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // X.InterfaceC1740140vH7
    public final void LJ(List<String> requestTags, List<String> successTags) {
        Intrinsics.checkNotNullParameter(requestTags, "requestTags");
        Intrinsics.checkNotNullParameter(successTags, "successTags");
    }

    @Override // X.InterfaceC1740140vH7
    public final void LJFF(HashMap<String, LinkedHashMap<Resources, List<Emoji>>> list) {
        Intrinsics.checkNotNullParameter(list, "list");
    }
}
