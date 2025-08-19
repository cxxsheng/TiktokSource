package X;

import com.byted.mgl.merge.service.model.BdpLocator;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.minigame.merge.appbase.location.contextservice.entity.GetLocationEntity;
import com.minigame.merge.miniapp.map.LocationServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wvi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1803750wvi {
    public final LocationServiceImpl.LocateType LIZ;
    public final ExtendDataFetchListener<GetLocationEntity, GetLocationEntity.FailType> LIZIZ;
    public final AtomicBoolean LIZJ;
    public final RunnableC1803770wvk LIZLLL;
    public final C1803740wvh LJ;
    public final /* synthetic */ LocationServiceImpl LJFF;

    public final void LIZ() {
        BdpLocator locator = this.LJFF.getLocator();
        if (locator != null) {
            locator.stopLocate(this.LJ);
        }
        if (this.LIZJ.compareAndSet(false, true)) {
            this.LJFF.notifyGetLocationFailed(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) GetLocationEntity.FailType.LOCATE_FAIL, "", (String) null), this.LIZIZ);
            this.LJFF.getGetLocationTasks().remove(this);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0wvk] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wvh] */
    public C1803750wvi(final LocationServiceImpl locationServiceImpl, LocationServiceImpl.LocateType locateType, ExtendDataFetchListener<GetLocationEntity, GetLocationEntity.FailType> apiCallback) {
        Intrinsics.checkNotNullParameter(locateType, "locateType");
        Intrinsics.checkNotNullParameter(apiCallback, "apiCallback");
        this.LJFF = locationServiceImpl;
        this.LIZ = locateType;
        this.LIZIZ = apiCallback;
        this.LIZJ = new AtomicBoolean(false);
        this.LIZLLL = new Runnable() { // from class: X.0wvk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ();
            }
        };
        this.LJ = new BdpLocator.ILocationListener() { // from class: X.0wvh
            /* JADX WARN: Removed duplicated region for block: B:13:0x0057  */
            /* JADX WARN: Removed duplicated region for block: B:21:0x0084 A[PHI: r4
              0x0084: PHI (r4v3 java.lang.String) = (r4v1 java.lang.String), (r4v4 java.lang.String) binds: [B:30:0x00b0, B:20:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.byted.mgl.merge.service.model.BdpLocator.ILocationListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onLocationChanged(com.byted.mgl.merge.service.model.BdpLocation r7) {
                /*
                    r6 = this;
                    com.minigame.merge.miniapp.map.LocationServiceImpl r0 = r1
                    com.byted.mgl.merge.service.model.BdpLocator r0 = r0.getLocator()
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    r0.stopLocate(r6)
                    com.minigame.merge.miniapp.map.LocationServiceImpl r0 = r1
                    r0.cachedLocation = r7
                    X.0wvi r0 = r2
                    java.util.concurrent.atomic.AtomicBoolean r2 = r0.LIZJ
                    r1 = 0
                    r0 = 1
                    boolean r0 = r2.compareAndSet(r1, r0)
                    if (r0 == 0) goto L4b
                    boolean r0 = com.byted.mgl.merge.service.model.BdpLocation.isSuccess(r7)
                    r5 = 0
                    if (r0 == 0) goto L57
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
                    double r2 = r7.getLatitude()
                    double r0 = r7.getLongitude()
                    boolean r0 = X.C0JRK.LIZ(r2, r0)
                    if (r0 == 0) goto L57
                    r4 = r7
                L35:
                    com.minigame.merge.miniapp.map.LocationServiceImpl r2 = r1
                    X.0wvi r0 = r2
                    com.minigame.merge.miniapp.map.LocationServiceImpl$LocateType r1 = r0.LIZ
                    com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener<com.bytedance.minigame.merge.appbase.location.contextservice.entity.GetLocationEntity, com.bytedance.minigame.merge.appbase.location.contextservice.entity.GetLocationEntity$FailType> r0 = r0.LIZIZ
                    r2.notifyGetLocationSucceed(r4, r1, r0)
                L40:
                    com.minigame.merge.miniapp.map.LocationServiceImpl r0 = r1
                    java.util.concurrent.CopyOnWriteArrayList r1 = r0.getGetLocationTasks()
                    X.0wvi r0 = r2
                    r1.remove(r0)
                L4b:
                    com.minigame.merge.miniapp.map.LocationServiceImpl r0 = r1
                    com.bytedance.bdp.appbase.base.bdptask.BdpHandler r1 = r0.handler
                    X.0wvi r0 = r2
                    X.0wvk r0 = r0.LIZLLL
                    com.bytedance.qmi.handler.base.QmiHandler.removeCallbacks2(r1, r0)
                    return
                L57:
                    com.minigame.merge.miniapp.map.LocationServiceImpl r0 = r1
                    com.byted.mgl.merge.service.model.BdpLocator r0 = r0.getLocator()
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    com.byted.mgl.merge.service.model.BdpLocation r4 = r0.getLastKnwonLocation()
                    boolean r0 = com.byted.mgl.merge.service.model.BdpLocation.isSuccess(r4)
                    if (r0 == 0) goto L7c
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
                    double r2 = r4.getLatitude()
                    double r0 = r4.getLongitude()
                    boolean r0 = X.C0JRK.LIZ(r2, r0)
                    if (r0 == 0) goto L7c
                    goto L35
                L7c:
                    if (r7 == 0) goto Lae
                    java.lang.String r4 = r7.getErrorMsg()
                    if (r4 == 0) goto Lae
                L84:
                    java.lang.String r5 = r7.getErrorCode()
                L88:
                    java.lang.String r0 = "101"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
                    if (r0 != 0) goto Lab
                    java.lang.String r0 = "102"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
                    if (r0 != 0) goto Lab
                    com.bytedance.minigame.merge.appbase.location.contextservice.entity.GetLocationEntity$FailType r3 = com.bytedance.minigame.merge.appbase.location.contextservice.entity.GetLocationEntity.FailType.LOCATE_FAIL
                L9a:
                    com.minigame.merge.miniapp.map.LocationServiceImpl r2 = r1
                    com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult$Companion r1 = com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult.Companion
                    r0 = 0
                    com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult r1 = r1.createCustomizeFail(r3, r4, r0)
                    X.0wvi r0 = r2
                    com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener<com.bytedance.minigame.merge.appbase.location.contextservice.entity.GetLocationEntity, com.bytedance.minigame.merge.appbase.location.contextservice.entity.GetLocationEntity$FailType> r0 = r0.LIZIZ
                    r2.notifyGetLocationFailed(r1, r0)
                    goto L40
                Lab:
                    com.bytedance.minigame.merge.appbase.location.contextservice.entity.GetLocationEntity$FailType r3 = com.bytedance.minigame.merge.appbase.location.contextservice.entity.GetLocationEntity.FailType.PERMISSION_DENIED
                    goto L9a
                Lae:
                    java.lang.String r4 = ""
                    if (r7 == 0) goto L88
                    goto L84
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1803740wvh.onLocationChanged(com.byted.mgl.merge.service.model.BdpLocation):void");
            }
        };
    }
}
