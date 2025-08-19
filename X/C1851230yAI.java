package X;

import Y.AObjectS89S0200000_36;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendUserResponse;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yAI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1851230yAI extends C1851100yA5 {
    public boolean LIZIZ;
    public final AObjectS89S0200000_36 LIZJ;
    public final C1851240yAJ LIZLLL;

    @Override // X.C1851100yA5
    public final void LIZ() {
        super.LIZ();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getAwemeUser().LIZIZ(this.LIZJ);
        platformAbility.getAwemeUser().LJIIJ(this.LIZLLL);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0yAJ] */
    public C1851230yAI(final InterfaceC1851070yA2 iListHandler) {
        super(iListHandler);
        Intrinsics.checkNotNullParameter(iListHandler, "iListHandler");
        this.LIZJ = new AObjectS89S0200000_36(this, iListHandler, 2);
        this.LIZLLL = new InterfaceC1851300yAP() { // from class: X.0yAJ
            @Override // X.InterfaceC1851300yAP
            public final void LIZ(C1851260yAL model) {
                List<RecommendFriendsInfo> friends;
                IMUser iMUserLJIIJ;
                Intrinsics.checkNotNullParameter(model, "model");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("zyh ttt 拉黑用户监听");
                sb.append(model.LIZ);
                sb.append(':');
                sb.append(model.LIZJ);
                IMLog.LIZ(StringBuilderCache.release(sb));
                if (model.LIZJ != 1) {
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("zyh ttt2 拉黑用户监听");
                sb2.append(model.LIZ);
                sb2.append(':');
                sb2.append(model.LIZJ);
                IMLog.LIZ(StringBuilderCache.release(sb2));
                this.LIZ.LIZIZ = true;
                RecommendUserResponse response = iListHandler.getResponse();
                if (response != null && (friends = response.getFriends()) != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : friends) {
                        if (Intrinsics.areEqual(((RecommendFriendsInfo) obj).LJIIL(), model.LIZIZ)) {
                            arrayList.add(obj);
                        }
                    }
                    RecommendFriendsInfo recommendFriendsInfo = (RecommendFriendsInfo) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
                    if (recommendFriendsInfo != null && (iMUserLJIIJ = recommendFriendsInfo.LJIIJ("UserStatusChangeController-userBlockStatusChangedListener")) != null) {
                        iMUserLJIIJ.setBlocked(true);
                    }
                }
            }
        };
    }
}
