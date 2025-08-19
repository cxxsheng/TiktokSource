package X;

import com.ss.android.ugc.aweme.privacy.permissions.mate.data.MatePublishPermissionItemGroup;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DBH, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DBH {
    public final List<MatePublishPermissionItemGroup> LIZ;
    public final C1DB4 LIZIZ;
    public String LIZJ;

    public C1DBH(List<MatePublishPermissionItemGroup> itemGroupList, C1DB4 panelContext) {
        Intrinsics.checkNotNullParameter(itemGroupList, "itemGroupList");
        Intrinsics.checkNotNullParameter(panelContext, "panelContext");
        this.LIZ = itemGroupList;
        this.LIZIZ = panelContext;
        this.LIZJ = "谁可以看";
    }
}
