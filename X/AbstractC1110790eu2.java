package X;

import android.os.Bundle;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.api.desktopguide.IDesktopAppService;
import com.bytedance.android.ug.legacy.api.desktopguide.SceneStrategyData;
import com.bytedance.android.ug.legacy.desktopguide.requestmethod.DesktopAppServiceImpl;
import com.ss.android.agilelogger.ALog;
import java.util.ArrayList;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0eu2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1110790eu2 extends AbstractC1110330etI {
    public final ArrayList<String> LJ;
    public final ArrayList<String> LJFF;
    public Bundle LJI;

    public final void LIZLLL(AbstractC1110410etQ<?> installStrategy) {
        Intrinsics.checkNotNullParameter(installStrategy, "installStrategy");
        this.LIZLLL.put(installStrategy.LIZ, installStrategy);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1110790eu2(String sceneName) {
        super(sceneName);
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        this.LJ = new ArrayList<>();
        this.LJFF = new ArrayList<>();
    }

    public final void LIZJ(AbstractC1110360etL<?> guideStrategy) {
        Intrinsics.checkNotNullParameter(guideStrategy, "guideStrategy");
        this.LIZJ.put(guideStrategy.LIZ, guideStrategy);
        this.LJ.add(guideStrategy.LIZ);
    }

    @Override // X.AbstractC1110330etI
    public final Object LIZIZ(DesktopRequestData desktopRequestData, Continuation<? super SceneStrategyData> continuation) {
        IDesktopAppService iDesktopAppServiceLJIIZILJ = DesktopAppServiceImpl.LJIIZILJ();
        if (!this.LJ.contains(desktopRequestData.LIZJ) && !StringsKt__StringsKt.isBlank(desktopRequestData.LIZJ)) {
            if (this.LJFF.contains(desktopRequestData.LIZJ)) {
                return iDesktopAppServiceLJIIZILJ.LJFF().LIZ(desktopRequestData, continuation);
            }
            ALog.e(this.LIZIZ, "requestSceneStrategyConfig: please use addGuideStrategyWithInfoMethod or addGuideStrategyWithFeedCardMethod to add GuideStrategy!");
            return new SceneStrategyData();
        }
        return iDesktopAppServiceLJIIZILJ.LJIILJJIL().LIZIZ(desktopRequestData, continuation);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public X.C1110980euL LJ(com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData r7, com.ss.android.ugc.aweme.homepage.channelguide.ChannelGuidePosition r8) {
        /*
            r6 = this;
            java.lang.String r0 = "sceneDesktopRequestData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.ss.android.ugc.aweme.homepage.api.IHomeTabService r1 = com.ss.android.ugc.aweme.homepage.tab.HomeTabServiceImpl.LIZ()
            java.lang.String r0 = r7.getEnterFrom()
            java.lang.String r1 = r1.LJIJJLI(r0)
            int r0 = r1.hashCode()
            switch(r0) {
                case -1385390180: goto L68;
                case -1188378498: goto L5c;
                case 910467728: goto L53;
                case 910948814: goto L4a;
                default: goto L18;
            }
        L18:
            com.ss.android.ugc.aweme.homepage.channelguide.ChannelGuidePosition r5 = com.ss.android.ugc.aweme.homepage.channelguide.ChannelGuidePosition.OTHERS
        L1a:
            X.0euL r4 = new X.0euL
            com.ss.android.ugc.aweme.homepage.channelguide.ChannelGuideType r3 = com.ss.android.ugc.aweme.homepage.channelguide.ChannelGuideType.DESKTOP_GUIDE
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r7.LIZ
            r2.append(r0)
            r1 = 95
            r2.append(r1)
            java.lang.String r0 = r7.getEnterFrom()
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = r7.LIZJ
            r2.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            if (r8 != 0) goto L42
            r8 = r5
        L42:
            java.lang.String r0 = r7.getEnterFrom()
            r4.<init>(r3, r1, r8, r0)
            return r4
        L4a:
            java.lang.String r0 = "homepage_xtab"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L65
            goto L18
        L53:
            java.lang.String r0 = "homepage_home"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L65
            goto L18
        L5c:
            java.lang.String r0 = "homepage_hot_container"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L65
            goto L18
        L65:
            com.ss.android.ugc.aweme.homepage.channelguide.ChannelGuidePosition r5 = com.ss.android.ugc.aweme.homepage.channelguide.ChannelGuidePosition.TOP_BAR
            goto L1a
        L68:
            java.lang.String r0 = "homepage_bottom"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L18
            com.ss.android.ugc.aweme.homepage.channelguide.ChannelGuidePosition r5 = com.ss.android.ugc.aweme.homepage.channelguide.ChannelGuidePosition.BOTTOM_BAR
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1110790eu2.LJ(com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData, com.ss.android.ugc.aweme.homepage.channelguide.ChannelGuidePosition):X.0euL");
    }
}
