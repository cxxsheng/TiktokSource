package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.api.exp.ImPickerGroupAbExp;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.transferowner.TransferOwnerLaunchHelper;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.transferowner.TransferOwnerMembersRepository;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.transferowner.TransferOwnerPickerLauncher;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.transferowner.TransferOwnerViewModel$checkShowTransferOwnerDialog$1;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.util.GroupMemberCommonCellAvatarRender;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS231S0300000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* renamed from: X.0FEU, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FEU extends CommonSettingTextBlock<C395880FXj> implements FragmentManager.OnBackStackChangedListener {
    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI
    public final void LJJIIZI() {
        super.LJJIIZI();
        FragmentManager fragmentManagerLJIILL = LJIILL();
        if (fragmentManagerLJIILL != null) {
            fragmentManagerLJIILL.addOnBackStackChangedListener(this);
        }
    }

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void onDestroy() {
        super.onDestroy();
        FragmentManager fragmentManagerLJIILL = LJIILL();
        if (fragmentManagerLJIILL != null) {
            fragmentManagerLJIILL.removeOnBackStackChangedListener(this);
        }
    }

    @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
    public final void onBackStackChanged() {
        int i;
        C0FEZ.LIZIZ("onBackStackChanged");
        GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
        if (GroupConfigsManager.LLIILZL(this.f3733t)) {
            i = 0;
        } else {
            i = 8;
        }
        LJJIIJ(i);
    }

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void onResume() {
        int i;
        super.onResume();
        GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
        if (GroupConfigsManager.LLIILZL(this.f3733t)) {
            i = 0;
        } else {
            i = 8;
        }
        LJJIIJ(i);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0FEV] */
    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
    public final void LJJIZ() {
        FragmentActivity fragmentActivity;
        final TransferOwnerLaunchHelper transferOwnerLaunchHelper = new TransferOwnerLaunchHelper(this.f3733t);
        Context contextLJJI = LJJI();
        if (contextLJJI instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) contextLJJI;
        } else {
            fragmentActivity = null;
        }
        C0FEZ.LIZIZ("open new page");
        if (fragmentActivity == null) {
            C0FEZ.LIZ("activity is null", null);
        } else if (((Boolean) ImPickerGroupAbExp.LIZ.getValue()).booleanValue()) {
            new TransferOwnerPickerLauncher(transferOwnerLaunchHelper.a).LJIIIIZZ(fragmentActivity);
        } else {
            final ?? r2 = new InterfaceC390670FDi() { // from class: X.0FEV
                @Override // X.InterfaceC390670FDi
                public final void LIZ(Context context, IMContact contact) {
                    Intrinsics.checkNotNullParameter(contact, "contact");
                    Intrinsics.checkNotNullParameter(context, "context");
                    C0FEX c0fex = (C0FEX) transferOwnerLaunchHelper.b.getValue();
                    ALambdaS231S0300000_8 aLambdaS231S0300000_8 = new ALambdaS231S0300000_8(transferOwnerLaunchHelper, context, contact, 22);
                    c0fex.getClass();
                    CoroutineScope coroutineScope = c0fex.LIZIZ;
                    if (coroutineScope == null) {
                        return;
                    }
                    BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TransferOwnerViewModel$checkShowTransferOwnerDialog$1(aLambdaS231S0300000_8, c0fex, contact, null), 3, null);
                }
            };
            final GroupMemberCommonCellAvatarRender groupMemberCommonCellAvatarRender = new GroupMemberCommonCellAvatarRender(new InterfaceC2166408Tz() { // from class: X.0FEW
                @Override // X.InterfaceC2166408Tz
                public final void LIZ(Context context, IMContact contact) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(contact, "contact");
                    C1748700vUv.LIZ.LIZIZ(null, contact.getUidS(), contact.getSecUid());
                }
            });
            C375970Ehs c375970Ehs = new C375970Ehs(new AbstractC390690FDk() { // from class: X.0FDm
            }, new C0FDM(groupMemberCommonCellAvatarRender, r2) { // from class: X.0FDv
                public final C08U0 LIZ;
                public final InterfaceC390670FDi LIZIZ;

                @Override // X.C0FDM
                public final InterfaceC390770FDs LIZ() {
                    return null;
                }

                @Override // X.C0FDM
                public final InterfaceC375700EhR LIZJ() {
                    return null;
                }

                @Override // X.C0FDM
                public final InterfaceC390790FDu LIZLLL() {
                    return null;
                }

                @Override // X.C0FDM
                public final void release() {
                }

                @Override // X.C0FDM
                public final InterfaceC390670FDi LIZIZ() {
                    return this.LIZIZ;
                }

                @Override // X.C0FDM
                public final C08U0 LJ() {
                    return this.LIZ;
                }

                {
                    this.LIZ = groupMemberCommonCellAvatarRender;
                    this.LIZIZ = r2;
                }
            }, null, null, 28);
            C0FEK c0fek = new C0FEK();
            c0fek.LJ = transferOwnerLaunchHelper;
            TransferOwnerMembersRepository transferOwnerMembersRepository = new TransferOwnerMembersRepository(transferOwnerLaunchHelper.a);
            String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f113d90);
            Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
            c0fek.LIZ(CollectionsKt__CollectionsJVMKt.listOf(new C383870Euc("", c375970Ehs, transferOwnerMembersRepository, strLJFF)));
            String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f11421c);
            Intrinsics.checkNotNullExpressionValue(strLJFF2, "getString(...)");
            c0fek.LIZIZ = new C390640FDf(strLJFF2, null, null, 6);
            String strLJFF3 = C817760Vvn.LJFF(R.string.__res_0x7f11469e);
            Intrinsics.checkNotNullExpressionValue(strLJFF3, "getString(...)");
            c0fek.LIZJ = new C375960Ehr(strLJFF3, c375970Ehs, true, 24);
            MutableStateFlow<Boolean> loadingAnim = ((C0FEX) transferOwnerLaunchHelper.b.getValue()).LIZJ;
            Intrinsics.checkNotNullParameter(loadingAnim, "loadingAnim");
            c0fek.LJFF = loadingAnim;
            C0FYY.LIZ(fragmentActivity, new C0FEJ(c0fek), false);
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", "group_management_page");
        C561120Lsp.LIZ(c1849320y7D, this.f3733t);
        C561100Lsn.LIZ(c1849320y7D, "click_transfer_group_owner");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0FEU(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
    }
}
