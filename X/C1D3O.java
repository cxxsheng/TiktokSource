package X;

import Y.AObjectS183S0100000_48;
import Y.AObserverS274S0100000_48;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.familiar.dot.processor.FTDHandlerManager;
import com.ss.android.ugc.aweme.familiar.friends_story.exp.StoryExpManager;
import com.ss.android.ugc.aweme.familiar.notice.FTDSimpleUser;
import com.ss.android.ugc.aweme.familiar.notice.IFTDRegistry;
import com.ss.android.ugc.aweme.familiar.repetition.FamiliarRepetitionService;
import com.ss.android.ugc.aweme.message.model.SimpleUser;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D3O, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D3O {
    public final FTDHandlerManager LIZ;
    public final AObjectS183S0100000_48 LIZIZ;
    public final AObjectS183S0100000_48 LIZJ;
    public final AObjectS183S0100000_48 LIZLLL;
    public final AObjectS183S0100000_48 LJ;
    public final AObserverS274S0100000_48 LJFF;
    public final C1D3P LJI;
    public final C1D3R LJII;
    public InterfaceC19305910Yc LJIIIIZZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0jEN, X.1D3R] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.1D3P, com.ss.android.ugc.aweme.account.service.IAccountService$ILoginOrLogoutListener] */
    public C1D3O(FTDHandlerManager processor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        this.LIZ = processor;
        AObjectS183S0100000_48 aObjectS183S0100000_48 = new AObjectS183S0100000_48(this, 20);
        this.LIZIZ = aObjectS183S0100000_48;
        AObjectS183S0100000_48 aObjectS183S0100000_482 = new AObjectS183S0100000_48(this, 21);
        this.LIZJ = aObjectS183S0100000_482;
        AObjectS183S0100000_48 aObjectS183S0100000_483 = new AObjectS183S0100000_48(this, 19);
        this.LIZLLL = aObjectS183S0100000_483;
        AObjectS183S0100000_48 aObjectS183S0100000_484 = new AObjectS183S0100000_48(this, 22);
        this.LJ = aObjectS183S0100000_484;
        AObserverS274S0100000_48 aObserverS274S0100000_48 = new AObserverS274S0100000_48(this, 1);
        this.LJFF = aObserverS274S0100000_48;
        ?? r2 = new IAccountService.ILoginOrLogoutListener() { // from class: X.1D3P
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "FamiliarTabDotHelper";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                Pair<IFTDRegistry, C1D4L> pair;
                IFTDRegistry first;
                C1D3O c1d3o = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onAccountResult, success=");
                sb.append(z);
                sb.append(", type=");
                sb.append(i);
                String strRelease = StringBuilderCache.release(sb);
                c1d3o.getClass();
                C1D4H.LIZLLL(c1d3o, strRelease);
                if (!z) {
                    return;
                }
                C1D3O c1d3o2 = this.a;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("account result: type ");
                sb2.append(i);
                String strRelease2 = StringBuilderCache.release(sb2);
                c1d3o2.getClass();
                C1D4H.LIZLLL(c1d3o2, strRelease2);
                if (i != 1 && i != 2 && i != 3) {
                    return;
                }
                C1D3O c1d3o3 = this.a;
                c1d3o3.getClass();
                C1D4H.LIZLLL(c1d3o3, "notifyAccountChange");
                FTDHandlerManager fTDHandlerManager = c1d3o3.LIZ;
                if (fTDHandlerManager == null) {
                    return;
                }
                C1D4H.LIZLLL(fTDHandlerManager, "notifyAccountChange");
                C1D42 c1d42 = fTDHandlerManager.LJFF;
                if (c1d42 != null && (pair = c1d42.LIZ) != null && (first = pair.getFirst()) != null) {
                    first.LIZIZ();
                }
                fTDHandlerManager.LJIIIIZZ("account_switch");
                fTDHandlerManager.LJII("account_switch");
            }
        };
        this.LJI = r2;
        ?? r1 = new InterfaceC1277160jEN() { // from class: X.1D3R
            @Override // X.InterfaceC1277160jEN
            public final void onAppEnterBackGround() {
            }

            @Override // X.InterfaceC1277160jEN
            public final void onMainActivityResumed() {
            }

            @Override // X.InterfaceC1277160jEN
            public final void onAppEnterForeground() {
                C1D3O c1d3o = this.a;
                c1d3o.getClass();
                C1D4H.LIZLLL(c1d3o, "notifyAppEnterForeground");
                FTDHandlerManager fTDHandlerManager = c1d3o.LIZ;
                if (fTDHandlerManager != null) {
                    C1D46 c1d46LJFF = fTDHandlerManager.LJFF();
                    if (c1d46LJFF.LJIIIZ.LIZLLL) {
                        c1d46LJFF.LJIIIZ("enter_foreground", null);
                    }
                }
            }
        };
        this.LJII = r1;
        FamiliarRepetitionService.LIZ.LIZ(aObserverS274S0100000_48);
        AccountService.LIZLLL().addLoginOrLogoutListener(r2);
        BusinessComponentServiceUtils.getAppStateReporter().LIZJ(r1);
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJJIII(aObjectS183S0100000_48);
        iUserService.LJFF(C08CP.LIZ(AFLambdaS367S0000000_13.get$arr$(64)), aObjectS183S0100000_482);
        iUserService.LJJIJLIJ(aObjectS183S0100000_484);
        iUserService.LIZJ(aObjectS183S0100000_483);
        if (StoryExpManager.LIZ()) {
            this.LJIIIIZZ = C1DCZ.LIZIZ.LIZIZ().LIZ().LIZ(new C103Q(null, "familiar_dot"), new ALambdaS932S0100000_48(this, 96));
        }
    }

    public final void LIZ(String str) {
        boolean z;
        Pair<IFTDRegistry, C1D4L> pair;
        IFTDRegistry first;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyRelationChangeByUid uid= ");
        sb.append(str);
        C1D4H.LIZLLL(this, StringBuilderCache.release(sb));
        FTDHandlerManager fTDHandlerManager = this.LIZ;
        if (fTDHandlerManager != null) {
            int i = 0;
            if (str != null && str.length() != 0) {
                C1D42 c1d42 = fTDHandlerManager.LJFF;
                if (c1d42 != null && (pair = c1d42.LIZ) != null && (first = pair.getFirst()) != null) {
                    first.LIZ(str);
                }
                C1D47 c1d47LJ = fTDHandlerManager.LJ();
                if (c1d47LJ.LJIIIZ.LIZIZ && c1d47LJ.LIZLLL.length() > 0 && Intrinsics.areEqual(c1d47LJ.LIZLLL, str)) {
                    c1d47LJ.LIZIZ.LJIIJJI(c1d47LJ);
                    C1D48.LIZLLL(c1d47LJ, "relation_change");
                }
                C1D46 c1d46LJFF = fTDHandlerManager.LJFF();
                if (c1d46LJFF.LJIIIZ.LIZIZ) {
                    if (str != null && str.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        C1D4H.LIZLLL(c1d46LJFF, "empty uid return");
                    } else {
                        List<FTDSimpleUser> list = c1d46LJFF.LJIIL;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator<T> it = list.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                if (Intrinsics.areEqual(((SimpleUser) it.next()).getUid(), str)) {
                                    if (str != null && str.length() != 0) {
                                        Iterator<FTDSimpleUser> it2 = c1d46LJFF.LJIIL.iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                if (Intrinsics.areEqual(it2.next().getUid(), str)) {
                                                    break;
                                                } else {
                                                    i++;
                                                }
                                            } else {
                                                i = -1;
                                                break;
                                            }
                                        }
                                        int i2 = c1d46LJFF.LJIILIIL;
                                        if (i <= i2) {
                                            c1d46LJFF.LJIILIIL = i2 - 1;
                                        }
                                        List<FTDSimpleUser> list2 = c1d46LJFF.LJIIL;
                                        ArrayList arrayList = new ArrayList();
                                        for (Object obj : list2) {
                                            if (!Intrinsics.areEqual(((SimpleUser) obj).getUid(), str)) {
                                                arrayList.add(obj);
                                            }
                                        }
                                        c1d46LJFF.LJIIL = arrayList;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("uid=");
                                        sb2.append(str);
                                        c1d46LJFF.LJII("removeAvatarFromListByUid", StringBuilderCache.release(sb2));
                                    } else {
                                        C1D4H.LIZLLL(c1d46LJFF, "empty uid return");
                                    }
                                }
                            }
                        }
                    }
                    String str2 = c1d46LJFF.LIZLLL;
                    if (StringExtKt.isNotNullOrEmpty(str2) && Intrinsics.areEqual(str2, str)) {
                        C1D48.LIZLLL(c1d46LJFF, "relation_change");
                        c1d46LJFF.LJIIIZ("relation_change", null);
                        StringBuilder sb3 = new StringBuilder("list = ");
                        List<FTDSimpleUser> list3 = c1d46LJFF.LJIIL;
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                        Iterator<T> it3 = list3.iterator();
                        while (it3.hasNext()) {
                            arrayList2.add(((SimpleUser) it3.next()).getUid());
                        }
                        sb3.append(arrayList2);
                        sb3.append(" curIndex = ");
                        sb3.append(c1d46LJFF.LJIILIIL);
                        sb3.append(" type = relation_change");
                        c1d46LJFF.LJII("hideAndShowNextAvatarWithUid", sb3.toString());
                    }
                }
            }
        }
    }
}
