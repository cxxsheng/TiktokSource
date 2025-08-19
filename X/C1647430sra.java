package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.ChangeReceiverSource;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverRepoService;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ChangeCurrentReceiverMode;
import com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftPanelScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.scope.ScopeManager;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0sra, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1647430sra implements C07VH, InterfaceC1647360srT {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final GiftReceiverRepoService a;
    public final GiftScope b;
    public final InterfaceC1642330sjM c;
    public final C1647370srU d;
    public final C1647440srb e;
    public final C1647420srZ f;
    public final BehaviorSubject<Integer> g;
    public ChangeCurrentReceiverMode h;

    @Override // X.C07VH
    public final void onStart() {
        GiftReceiverRepoService giftReceiverRepoService = this.a;
        giftReceiverRepoService.getClass();
        ((ArrayList) giftReceiverRepoService.n).add(this);
    }

    @Override // X.C07VH
    public final void onStop() {
        GiftReceiverRepoService giftReceiverRepoService = this.a;
        giftReceiverRepoService.getClass();
        ((ArrayList) giftReceiverRepoService.n).remove(this);
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C1647430sra.class, "currentMode", "getCurrentMode()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        i = new KProperty[]{mutablePropertyReference1Impl};
    }

    public final int LIZIZ() {
        return getValue(this, i[0]).intValue();
    }

    @Override // X.InterfaceC1647360srT
    public final void LIZ() {
        LIZLLL();
        int iLIZIZ = LIZIZ();
        setValue(this, i[0], Integer.valueOf(LIZJ()));
        if (iLIZIZ != LIZIZ()) {
            this.g.onNext(Integer.valueOf(LIZIZ()));
        }
    }

    public final int LIZJ() {
        int i2 = 2;
        if (!this.a.LIZLLL(2)) {
            i2 = 0;
        }
        if (this.a.LIZLLL(4)) {
            i2 += 4;
        }
        if (this.a.LIZLLL(8)) {
            i2 += 8;
        }
        if (this.a.LIZLLL(1024)) {
            i2 += 1024;
        }
        if (i2 == 0) {
            ReceiverType receiverTypeLIZ = this.e.LIZ();
            if (receiverTypeLIZ == null) {
                receiverTypeLIZ = ReceiverType.Anchor;
            }
            if (receiverTypeLIZ == ReceiverType.Audience) {
                return 1024;
            }
            return i2;
        }
        return i2;
    }

    public final boolean LJFF() {
        int iLIZJ = LIZJ();
        if (!C1647150sr8.LIZ(iLIZJ, 2) && !C1647150sr8.LIZ(iLIZJ, 4) && !C1647150sr8.LIZ(iLIZJ, 1024) && !C1647150sr8.LIZ(iLIZJ, 8)) {
            return false;
        }
        return true;
    }

    public final void LIZLLL() {
        ChangeCurrentReceiverMode changeCurrentReceiverMode;
        long createTs;
        C1642720sjz c1642720sjzLIZLLL = C1641900sif.LIZLLL();
        if (c1642720sjzLIZLLL != null) {
            ChangeCurrentReceiverMode changeCurrentReceiverMode2 = new ChangeCurrentReceiverMode(LJFF());
            C21201417rF.LIZ.getClass();
            if (C21201417rF.LIZLLL().getChangeReceiverModeOpt() && (changeCurrentReceiverMode = this.h) != null && changeCurrentReceiverMode.getShouldShowGuestListPanel() == changeCurrentReceiverMode2.getShouldShowGuestListPanel()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                ChangeCurrentReceiverMode changeCurrentReceiverMode3 = this.h;
                if (changeCurrentReceiverMode3 != null) {
                    createTs = changeCurrentReceiverMode3.getCreateTs();
                } else {
                    createTs = 0;
                }
                if (jCurrentTimeMillis - createTs < 1000) {
                    return;
                }
            }
            this.h = changeCurrentReceiverMode2;
            c1642720sjzLIZLLL.LIZ(changeCurrentReceiverMode2);
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0srZ] */
    public C1647430sra(GiftReceiverRepoService receiverRepoService, GiftScope scope, InterfaceC1642330sjM roomDataService, C1647370srU allMicService, C1647440srb receiverService) {
        Intrinsics.checkNotNullParameter(receiverRepoService, "receiverRepoService");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(allMicService, "allMicService");
        Intrinsics.checkNotNullParameter(receiverService, "receiverService");
        this.a = receiverRepoService;
        this.b = scope;
        this.c = roomDataService;
        this.d = allMicService;
        this.e = receiverService;
        final int i2 = 0;
        this.f = new ObservableProperty<Integer>(i2) { // from class: X.0srZ
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                Object objLJFF;
                Intrinsics.checkNotNullParameter(property, "property");
                int iIntValue = num2.intValue();
                if (num.intValue() != iIntValue) {
                    if (iIntValue == 0) {
                        C17ZK.j4.getClass();
                        GiftPanelScope giftPanelScopeLIZ = C17ZJ.LIZ();
                        if (giftPanelScopeLIZ != null) {
                            ScopeManager.LIZ.getClass();
                            objLJFF = ScopeManager.LJFF(giftPanelScopeLIZ, C1649250suW.class);
                        } else {
                            objLJFF = null;
                        }
                        C1649250suW c1649250suW = (C1649250suW) objLJFF;
                        if (c1649250suW != null) {
                            IBaseUser owner = this.c.k6().getOwner();
                            if (owner == null) {
                                owner = (IBaseUser) C21248617yr.LIZLLL(IBaseUser.class);
                            }
                            c1649250suW.LIZIZ(owner, ChangeReceiverSource.Other);
                        }
                    } else if (iIntValue == 2) {
                        return;
                    }
                    this.d.LIZLLL();
                }
            }
        };
        BehaviorSubject<Integer> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(0);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.g = behaviorSubjectCreateDefault;
    }
}
