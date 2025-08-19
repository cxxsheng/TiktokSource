package X;

import com.bytedance.ies.argus.api.ArgusContainerDelegate;
import com.bytedance.ies.argus.aspect.eventCenter.BaseEventCenter;
import com.bytedance.ies.argus.aspect.eventCenter.GlobalEventCenter;
import kotlin.Lazy;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0pfv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1524880pfv {
    public static final /* synthetic */ int LIZIZ = 0;
    public final C1524450pfE LIZ;

    public final void LIZIZ() {
        C1524450pfE c1524450pfE = this.LIZ;
        String str = c1524450pfE.LIZIZ.LJ;
        if (str != null) {
            Lazy<GlobalEventCenter> lazy = GlobalEventCenter.LIZJ;
            GlobalEventCenter globalEventCenterLIZ = C1524530pfM.LIZ();
            globalEventCenterLIZ.getClass();
            globalEventCenterLIZ.LIZ.remove(str);
        }
        if (c1524450pfE.LIZ == null) {
            BaseEventCenter baseEventCenter = new ArgusContainerDelegate().LIZ.LIZLLL;
            CoroutineScopeKt.cancel$default((CoroutineScope) baseEventCenter.LIZIZ.getValue(), null, 1, null);
            CoroutineScopeKt.cancel$default(baseEventCenter.LIZ(), null, 1, null);
        }
    }

    public C1524880pfv(C1524450pfE c1524450pfE) {
        this.LIZ = c1524450pfE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0060 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.ies.bullet.service.base.ResourceInfo r23, java.lang.String r24) {
        /*
            r22 = this;
            java.lang.String r0 = "enterFrom"
            r5 = r24
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r2 = 1
            if (r23 == 0) goto L8b
            com.bytedance.ies.argus.api.ArgusResourceType r15 = r23.getArgusResourceType()
            java.lang.String r11 = r23.getChannel()
            java.lang.String r12 = r23.getBundle()
            java.lang.String r10 = r23.getCdnSafeUrl()
            android.net.Uri r0 = r23.getSrcUri()
            java.lang.String r9 = r0.toString()
            com.bytedance.ies.bullet.service.base.LoaderName r0 = r23.getLoaderName()
            java.lang.String r13 = r0.toString()
            long r6 = r23.getVersion()
            com.bytedance.ies.bullet.service.base.ResourceFrom r0 = r23.getFrom()
            if (r0 == 0) goto L5d
            int[] r1 = X.C1524940pg1.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            if (r1 == r2) goto L5a
            r0 = 2
            if (r1 != r0) goto L5d
            com.bytedance.ies.argus.api.params.ArgusResourceFrom r16 = com.bytedance.ies.argus.api.params.ArgusResourceFrom.GECKO
        L43:
            java.lang.String r17 = r23.getCacheKey()
            java.lang.String r18 = r23.getFilePath()
            java.lang.String r19 = r23.getAccessKey()
            android.net.Uri r20 = r23.getSrcUri()
            java.lang.String r1 = r23.getFilePath()
            if (r1 == 0) goto L7a
            goto L60
        L5a:
            com.bytedance.ies.argus.api.params.ArgusResourceFrom r16 = com.bytedance.ies.argus.api.params.ArgusResourceFrom.CDN
            goto L43
        L5d:
            r16 = 0
            goto L43
        L60:
            java.io.File r0 = new java.io.File     // Catch: java.lang.Error -> L6e
            r0.<init>(r1)     // Catch: java.lang.Error -> L6e
            long r0 = r0.lastModified()     // Catch: java.lang.Error -> L6e
            java.lang.Long r21 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Error -> L6e
            goto L7c
        L6e:
            r4 = move-exception
            java.lang.String r3 = "c.b.ie.bul.sec10.ArgusLynxDelegateAdapterKt"
            java.lang.String r2 = "getLastModified"
            java.lang.String r1 = "java/lang/Error"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L7a:
            r21 = 0
        L7c:
            X.0pfw r8 = new X.0pfw
            java.lang.String r0 = "toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r0)
            java.lang.Long r14 = java.lang.Long.valueOf(r6)
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            goto L8c
        L8b:
            r8 = 0
        L8c:
            X.0pdz r4 = new X.0pdz
            r4.<init>(r8, r5)
            r0 = r22
            X.0pfE r0 = r0.LIZ
            r0.getClass()
            X.0pbz r3 = r0.LIZIZ
            com.bytedance.ies.argus.bean.ArgusLynxViewAspect r2 = com.bytedance.ies.argus.bean.ArgusLynxViewAspect.ABOUT_TO_LOAD_TEMPLATE
            r3.getClass()
            java.lang.String r0 = "aspect"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int[] r1 = X.C1524460pfF.LIZ
            int r0 = r2.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 != r0) goto Lb9
            r3.LJIIJ = r4
            X.0pfw r0 = r4.LIZIZ
            if (r0 == 0) goto Lba
            java.lang.String r0 = r0.LJIILIIL
        Lb7:
            r3.LJI = r0
        Lb9:
            return
        Lba:
            r0 = 0
            goto Lb7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1524880pfv.LIZ(com.bytedance.ies.bullet.service.base.ResourceInfo, java.lang.String):void");
    }
}
