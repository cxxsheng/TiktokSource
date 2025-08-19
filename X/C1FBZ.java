package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.homepage.bubble.popview.HomePageTabBubblePopViewTask;
import com.ss.android.ugc.aweme.homepage.tab.mob.HomepageGuideComponentMobHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FBZ, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FBZ implements InterfaceC1005100c9Z {
    public final /* synthetic */ C1FBX LIZ;
    public final /* synthetic */ HomePageTabBubblePopViewTask LIZIZ;
    public final /* synthetic */ C856600XcF LIZJ;

    @Override // X.InterfaceC1005100c9Z
    public final void LIZ() {
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomePageTabBubblePopViewTask BubbleListener onClick.\ttabId:");
        sb.append(this.LIZ.LIZ.LIZ);
        sb.append("\tcomponentId:");
        sb.append(this.LIZ.LIZ.LIZIZ);
        sb.append("\tbizId:");
        sb.append(this.LIZ.LIZ.LJFF);
        c1buj.LIZLLL("Bubble", StringBuilderCache.release(sb));
        C1BXY homeTabPzAbility = EzHomePage.INSTANCE.getHomeTabPzAbility();
        if (homeTabPzAbility != null) {
            C1FBX c1fbx = this.LIZ;
            AbstractC1022410cbU abstractC1022410cbU = c1fbx.LIZ;
            String str = abstractC1022410cbU.LIZ;
            homeTabPzAbility.Tg0(abstractC1022410cbU.LJ, c1fbx.LIZJ, str);
        }
        InterfaceC1005100c9Z interfaceC1005100c9Z = this.LIZ.LIZIZ;
        if (interfaceC1005100c9Z != null) {
            interfaceC1005100c9Z.LIZ();
        }
    }

    @Override // X.InterfaceC1005100c9Z
    public final void onShow() {
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomePageTabBubblePopViewTask BubbleListener onShow.\ttabId:");
        sb.append(this.LIZ.LIZ.LIZ);
        sb.append("\tcomponentId:");
        sb.append(this.LIZ.LIZ.LIZIZ);
        sb.append("\tbizId:");
        sb.append(this.LIZ.LIZ.LJFF);
        c1buj.LIZLLL("Bubble", StringBuilderCache.release(sb));
        C1BXY homeTabPzAbility = EzHomePage.INSTANCE.getHomeTabPzAbility();
        if (homeTabPzAbility != null) {
            C1FBX c1fbx = this.LIZ;
            AbstractC1022410cbU abstractC1022410cbU = c1fbx.LIZ;
            String str = abstractC1022410cbU.LIZ;
            homeTabPzAbility.An0(abstractC1022410cbU.LJ, c1fbx.LIZJ, str);
        }
        InterfaceC1005100c9Z interfaceC1005100c9Z = this.LIZ.LIZIZ;
        if (interfaceC1005100c9Z != null) {
            interfaceC1005100c9Z.onShow();
        }
        InterfaceC2306861FBh interfaceC2306861FBh = HomepageGuideComponentMobHelper.LIZ;
        AbstractC1022410cbU abstractC1022410cbU2 = this.LIZ.LIZ;
        String str2 = abstractC1022410cbU2.LIZ;
        String str3 = abstractC1022410cbU2.LJFF;
        String strLIZ = HomepageGuideComponentMobHelper.LIZ(abstractC1022410cbU2);
        AbstractC1022410cbU abstractC1022410cbU3 = this.LIZ.LIZ;
        HomepageGuideComponentMobHelper.LIZJ(str2, str3, strLIZ, abstractC1022410cbU3.LIZIZ, abstractC1022410cbU3.LJIIL, abstractC1022410cbU3.LJIILJJIL, abstractC1022410cbU3.LJIILIIL);
    }

    @Override // X.InterfaceC1005100c9Z
    public final void onDismiss() {
        long jElapsedRealtime;
        String str;
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomePageTabBubblePopViewTask BubbleListener onDismiss.\ttabId:");
        sb.append(this.LIZ.LIZ.LIZ);
        sb.append("\tcomponentId:");
        sb.append(this.LIZ.LIZ.LIZIZ);
        sb.append("\tbizId:");
        sb.append(this.LIZ.LIZ.LJFF);
        c1buj.LIZLLL("Bubble", StringBuilderCache.release(sb));
        C1BXY homeTabPzAbility = EzHomePage.INSTANCE.getHomeTabPzAbility();
        if (homeTabPzAbility != null) {
            C1FBX c1fbx = this.LIZ;
            AbstractC1022410cbU abstractC1022410cbU = c1fbx.LIZ;
            homeTabPzAbility.A80(abstractC1022410cbU.LJ, c1fbx.LIZJ, abstractC1022410cbU.LIZ);
        }
        InterfaceC1005100c9Z interfaceC1005100c9Z = this.LIZ.LIZIZ;
        if (interfaceC1005100c9Z != null) {
            interfaceC1005100c9Z.onDismiss();
        }
        InterfaceC2306861FBh interfaceC2306861FBh = HomepageGuideComponentMobHelper.LIZ;
        AbstractC1022410cbU abstractC1022410cbU2 = this.LIZ.LIZ;
        String str2 = abstractC1022410cbU2.LIZ;
        String str3 = abstractC1022410cbU2.LJFF;
        String strLIZ = HomepageGuideComponentMobHelper.LIZ(abstractC1022410cbU2);
        C1FBX c1fbx2 = this.LIZ;
        String str4 = c1fbx2.LIZ.LIZIZ;
        InterfaceC1790950wb4 interfaceC1790950wb4 = c1fbx2.LIZJ;
        long jElapsedRealtime2 = 0;
        if (interfaceC1790950wb4 != null) {
            jElapsedRealtime = SystemClock.elapsedRealtime() - interfaceC1790950wb4.getShowTime();
        } else {
            jElapsedRealtime = 0;
        }
        if (jElapsedRealtime >= c1fbx2.LIZ.LIZJ * 1000) {
            str = "dismiss";
        } else {
            InterfaceC1790950wb4 interfaceC1790950wb42 = c1fbx2.LIZJ;
            if (interfaceC1790950wb42 != null && interfaceC1790950wb42.LJFF()) {
                str = "click";
            } else {
                str = "else";
            }
        }
        InterfaceC1790950wb4 interfaceC1790950wb43 = this.LIZ.LIZJ;
        if (interfaceC1790950wb43 != null) {
            jElapsedRealtime2 = SystemClock.elapsedRealtime() - interfaceC1790950wb43.getShowTime();
        }
        HomepageGuideComponentMobHelper.LIZIZ(jElapsedRealtime2, str2, str3, strLIZ, str4, str);
        this.LIZIZ.a = null;
        this.LIZJ.LIZIZ();
    }

    @Override // X.InterfaceC1005100c9Z
    public final void onFail(String failMessage) {
        Intrinsics.checkNotNullParameter(failMessage, "failMessage");
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomePageTabBubblePopViewTask BubbleListener onFail:");
        sb.append(failMessage);
        sb.append(". \ttabId:");
        sb.append(this.LIZ.LIZ.LIZ);
        sb.append("\tcomponentId:");
        sb.append(this.LIZ.LIZ.LIZIZ);
        sb.append("\tbizId:");
        sb.append(this.LIZ.LIZ.LJFF);
        c1buj.LIZLLL("Bubble", StringBuilderCache.release(sb));
        InterfaceC1005100c9Z interfaceC1005100c9Z = this.LIZ.LIZIZ;
        if (interfaceC1005100c9Z != null) {
            interfaceC1005100c9Z.onFail(failMessage);
        }
        HomePageTabBubblePopViewTask homePageTabBubblePopViewTask = this.LIZIZ;
        homePageTabBubblePopViewTask.c = failMessage;
        homePageTabBubblePopViewTask.a = null;
        this.LIZJ.LIZJ();
    }

    public C1FBZ(C1FBX c1fbx, HomePageTabBubblePopViewTask homePageTabBubblePopViewTask, C856600XcF c856600XcF) {
        this.LIZ = c1fbx;
        this.LIZIZ = homePageTabBubblePopViewTask;
        this.LIZJ = c856600XcF;
    }
}
