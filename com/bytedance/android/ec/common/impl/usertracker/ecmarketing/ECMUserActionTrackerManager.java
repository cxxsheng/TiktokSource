package com.bytedance.android.ec.common.impl.usertracker.ecmarketing;

import X.C11HU;
import X.C19549111Tq;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerMarketingService;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerService;
import com.bytedance.android.ec.common.api.usertracker.PostActionType;
import com.bytedance.android.ec.common.api.usertracker.UserTrackerContext;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class ECMUserActionTrackerManager implements IECUserTrackerService, IECUserTrackerMarketingService {
    public static final ECMUserActionTrackerManager LIZ = new ECMUserActionTrackerManager();
    public static final ConcurrentHashMap<String, Map<String, C11HU>> LIZIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Map<String, Map<String, C11HU>>> LIZJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, C11HU> LIZLLL = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<C19549111Tq, C19549111Tq> LJ = new ConcurrentHashMap<>();
    public static Disposable LJFF;

    @Override // com.bytedance.android.ec.common.api.usertracker.IECUserTrackerService
    public final void enterPage(UserTrackerContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.ec.common.api.usertracker.IECUserTrackerMarketingService
    public final void init() {
    }

    @Override // com.bytedance.android.ec.common.api.usertracker.IECUserTrackerService
    public final IECUserTrackerMarketingService getMarketingService() {
        return new IECUserTrackerMarketingService() { // from class: X.11Tr
            @Override // com.bytedance.android.ec.common.api.usertracker.IECUserTrackerMarketingService
            public final void init() {
            }

            @Override // com.bytedance.android.ec.common.api.usertracker.IECUserTrackerMarketingService
            public final void postAction(String action, PostActionType type, String pageId) {
                Intrinsics.checkNotNullParameter(action, "action");
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(pageId, "pageId");
            }
        };
    }

    @Override // com.bytedance.android.ec.common.api.usertracker.IECUserTrackerService
    public final void leavePage(UserTrackerContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZLLL.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0121  */
    @Override // com.bytedance.android.ec.common.api.usertracker.IECUserTrackerMarketingService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void postAction(final java.lang.String r14, com.bytedance.android.ec.common.api.usertracker.PostActionType r15, final java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.common.impl.usertracker.ecmarketing.ECMUserActionTrackerManager.postAction(java.lang.String, com.bytedance.android.ec.common.api.usertracker.PostActionType, java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b9, code lost:
    
        r0 = r4.getRuleId();
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00bd, code lost:
    
        if (r0 != null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00bf, code lost:
    
        r0 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c1, code lost:
    
        r18.add(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c8, code lost:
    
        if (r4.getProbability() <= r3) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ca, code lost:
    
        r3 = r4.getProbability();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(X.C11HU r13, java.util.List r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.util.List r18) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.common.impl.usertracker.ecmarketing.ECMUserActionTrackerManager.LIZ(X.11HU, java.util.List, java.lang.String, java.lang.String, java.lang.String, java.util.List):void");
    }
}
