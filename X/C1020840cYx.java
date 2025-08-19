package X;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.experiment.FeedNetRecoverObserverOpt;
import com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedNetRecoverManager;
import com.ss.android.ugc.aweme.feed.settings.FeedNetRecoverOptSettings;
import com.ss.android.ugc.aweme.service.TabChangeServiceImpl;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cYx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1020840cYx implements InterfaceC2209471BSs, Observer<Integer> {
    public AbstractC21647719h2 a;
    public InterfaceC1020910cZ4 b;
    public volatile boolean c = true;
    public final /* synthetic */ FeedNetRecoverManager d;

    /* JADX WARN: Removed duplicated region for block: B:27:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r9 = this;
            boolean r7 = r9.c
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.experiment.FeedReverseNetRecoverPageJudgeExp.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r6 = 0
            if (r0 != 0) goto Ldf
            X.19h2 r1 = r9.a
            if (r1 == 0) goto Ldf
            X.0cZ4 r0 = r9.b
            if (r0 == 0) goto Ldf
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.String r0 = "page_feed"
            boolean r4 = r1.isCurrentPager(r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.experiment.FeedNetRecoverObserverOpt.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            r0 = 2
            r5 = 1
            if (r1 != r0) goto Lc5
            X.19h2 r0 = r9.a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            androidx.fragment.app.Fragment r0 = r0.Rl1()
            boolean r8 = r0 instanceof X.C20234413zf
        L3d:
            X.0cZ4 r0 = r9.b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r1 = r0.sc()
            java.lang.String r0 = "HOME"
            boolean r3 = android.text.TextUtils.equals(r0, r1)
            com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedNetRecoverManager r2 = r9.d
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "isCurrentPage : "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = ", isRec: "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = ", isMain: "
            r1.append(r0)
            r1.append(r3)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.getClass()
            if (r4 == 0) goto Ldf
            if (r8 == 0) goto Ldf
            if (r3 == 0) goto Ldf
        L76:
            r9.c = r5
            com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedNetRecoverManager r2 = r9.d
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "updateState, oldFeedShow: "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = ", currentFeedShow: "
            r1.append(r0)
            boolean r0 = r9.c
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.getClass()
            if (r7 != 0) goto Lc4
            boolean r0 = r9.c
            if (r0 == 0) goto Lc4
            com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedNetRecoverManager r2 = r9.d
            r2.getClass()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "On recommend feed show with pending:"
            r1.append(r0)
            boolean r0 = r2.l
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            boolean r0 = r2.l
            if (r0 == 0) goto Lc4
            r2.l = r6
            r3 = 0
            com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedNetRecoverManager$onNetRecover$1 r5 = new com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedNetRecoverManager$onNetRecover$1
            r5.<init>(r2, r3)
            r6 = 3
            r4 = r3
            r7 = r3
            kotlinx.coroutines.BuildersKt.launch$default(r2, r3, r4, r5, r6, r7)
        Lc4:
            return
        Lc5:
            X.19h2 r1 = r9.a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            X.19h2 r0 = r9.a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.al1()
            int r0 = r1.il1(r0)
            if (r0 != 0) goto Ldc
            r8 = 1
            goto L3d
        Ldc:
            r8 = 0
            goto L3d
        Ldf:
            r5 = 0
            goto L76
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1020840cYx.LIZ():void");
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        LIZ();
    }

    public C1020840cYx(final FeedNetRecoverManager feedNetRecoverManager) {
        FragmentActivity activity;
        C1BN0 mPFTabChangeAbility;
        this.d = feedNetRecoverManager;
        boolean z = true;
        Lazy lazy = FeedNetRecoverObserverOpt.LIZ;
        if (((Number) lazy.getValue()).intValue() == 2 && (mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(feedNetRecoverManager.b.getActivity())) != null) {
            mPFTabChangeAbility.yV(new InterfaceC1234520i7b() { // from class: X.0cYy
                @Override // X.InterfaceC1234520i7b
                public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                    Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                    feedNetRecoverManager.getClass();
                    this.LIZ();
                }
            }, "homepage_hot_container");
        }
        if (((Number) lazy.getValue()).intValue() != 1 && ((Number) lazy.getValue()).intValue() != 2) {
            z = false;
        }
        C1BQH c1bqh = null;
        if (z) {
            activity = feedNetRecoverManager.b.getActivity();
        } else {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (!(currentActivity instanceof FragmentActivity)) {
                return;
            } else {
                activity = (FragmentActivity) currentActivity;
            }
        }
        if (activity != null) {
            AbstractC21647719h2.w.getClass();
            AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity);
            if (abstractC21647719h2LIZ != null) {
                abstractC21647719h2LIZ.Cl1(activity, this);
                abstractC21647719h2LIZ.ul1(activity, this);
            } else {
                abstractC21647719h2LIZ = null;
            }
            this.a = abstractC21647719h2LIZ;
            C1BQH c1bqhLIZ = TabChangeServiceImpl.LIZJ().LIZ(activity);
            if (c1bqhLIZ != null) {
                c1bqhLIZ.x7(this);
                c1bqh = c1bqhLIZ;
            }
            this.b = c1bqh;
            if (((Boolean) FeedNetRecoverOptSettings.LIZJ.getValue()).booleanValue()) {
                C978530bSi c978530bSi = C978530bSi.LIZ;
                ALambdaS854S0100000_23 aLambdaS854S0100000_23 = new ALambdaS854S0100000_23(this, 380);
                c978530bSi.getClass();
                C978530bSi.LIZJ(aLambdaS854S0100000_23);
                return;
            }
            LIZ();
        }
    }

    @Override // X.InterfaceC2209471BSs
    public final void LJJLJLI(String str, String str2, boolean z, boolean z2, Bundle bundle) {
        LIZ();
    }
}
