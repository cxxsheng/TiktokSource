package X;

import com.ss.android.ugc.aweme.feed.core.event.DetailPageState;
import com.ss.android.ugc.aweme.feed.core.event.EntryName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19gB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21642419gB {
    public final EntryName LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final DetailPageState LIZLLL;
    public final String LJ;

    public C21642419gB(EntryName entryName, String str, String componentId, DetailPageState detailPageState, String groupId) {
        Intrinsics.checkNotNullParameter(entryName, "entryName");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        this.LIZ = entryName;
        this.LIZIZ = str;
        this.LIZJ = componentId;
        this.LIZLLL = detailPageState;
        this.LJ = groupId;
    }
}
