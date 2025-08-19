package X;

import android.content.Context;
import android.text.TextUtils;
import com.bd.im.model.group.join.GroupInviteCardInfo;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.groupinvatie.GroupInviteContianerHolper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupinvite.GroupInviteAvatarCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupinvite.GroupInviteDescCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupinvite.GroupInviteTitleCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharesimplebase.ShareAvatarCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharesimplebase.ShareAvatarState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharesimplebase.ShareDescBaseCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharesimplebase.ShareDescState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharesimplebase.ShareTitleBaseCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharesimplebase.ShareTitleState;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImGroupNewMangeSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImSupportLongPressShareGroupInviteCardSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupInviteContent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MWf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C573940MWf extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MXR<? extends BaseContent>> f1781O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MXR<? extends BaseContent>> LJIJ() {
        return this.f1781O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MdZ
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                GroupInviteAvatarCellLogic groupInviteAvatarCellLogic = new GroupInviteAvatarCellLogic(this.LIZJ.f1781O);
                groupInviteAvatarCellLogic.setClass(ShareAvatarState.class, ShareAvatarCellUI.class);
                ((ArrayList) this.LIZ).add(groupInviteAvatarCellLogic);
                GroupInviteTitleCellLogic groupInviteTitleCellLogic = new GroupInviteTitleCellLogic(this.LIZJ.f1781O);
                groupInviteTitleCellLogic.setClass(ShareTitleState.class, ShareTitleBaseCellUI.class);
                ((ArrayList) this.LIZ).add(groupInviteTitleCellLogic);
                GroupInviteDescCellLogic groupInviteDescCellLogic = new GroupInviteDescCellLogic(this.LIZJ.f1781O);
                groupInviteDescCellLogic.setClass(ShareDescState.class, ShareDescBaseCellUI.class);
                ((ArrayList) this.LIZ).add(groupInviteDescCellLogic);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705730uNc LJIIJJI() {
        return new C1715820udt().LIZJ(new AbstractC1705730uNc() { // from class: X.0uNx
            @Override // X.AbstractC1705730uNc
            public final void LIZ() {
                AbstractC1710600uVT<GroupInviteContianerHolper> abstractC1710600uVT = new AbstractC1710600uVT<GroupInviteContianerHolper>() { // from class: X.0uNy
                };
                abstractC1710600uVT.LIZ(GroupInviteContianerHolper.class);
                ((ArrayList) this.LIZ).add(abstractC1710600uVT);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C573940MWf(InjectionAware injectionAware, C0MXR<? extends BaseContent> data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1781O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(message, baseContent, this, contextLJIILLIIL, zLJJJJJL) { // from class: X.0Mdb
            public final /* synthetic */ BaseContent LJIIIZ;
            public final /* synthetic */ C573940MWf LJIIJ;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                String fromUserId;
                String uid;
                String groupCreateType;
                int[] iArr;
                if (!ImSupportLongPressShareGroupInviteCardSetting.LIZ()) {
                    return false;
                }
                BaseContent baseContent2 = this.LJIIIZ;
                if (!(baseContent2 instanceof GroupInviteContent)) {
                    return false;
                }
                GroupInviteCardInfo groupInviteCardInfo = ((GroupInviteContent) baseContent2).getGroupInviteCardInfo();
                String groupCreateType2 = null;
                if (groupInviteCardInfo != null) {
                    fromUserId = groupInviteCardInfo.getFromUserId();
                } else {
                    fromUserId = null;
                }
                User userLIZIZ = C0FQE.LIZIZ();
                if (userLIZIZ != null) {
                    uid = userLIZIZ.getUid();
                } else {
                    uid = null;
                }
                if (!TextUtils.equals(fromUserId, uid)) {
                    return false;
                }
                GroupInviteCardInfo groupInviteCardInfo2 = ((GroupInviteContent) this.LJIIIZ).getGroupInviteCardInfo();
                if (groupInviteCardInfo2 != null) {
                    groupCreateType = groupInviteCardInfo2.getGroupCreateType();
                } else {
                    groupCreateType = null;
                }
                if (TextUtils.isEmpty(groupCreateType)) {
                    return false;
                }
                C573940MWf c573940MWf = this.LJIIJ;
                GroupInviteCardInfo groupInviteCardInfo3 = ((GroupInviteContent) this.LJIIIZ).getGroupInviteCardInfo();
                if (groupInviteCardInfo3 != null) {
                    groupCreateType2 = groupInviteCardInfo3.getGroupCreateType();
                }
                c573940MWf.getClass();
                if (groupCreateType2 == null || (iArr = (int[]) ImGroupNewMangeSetting.LIZIZ.getValue()) == null || !ArraysKt___ArraysKt.contains(iArr, Integer.parseInt(groupCreateType2))) {
                    return false;
                }
                return true;
            }

            {
                this.LJIIIZ = baseContent;
                this.LJIIJ = this;
            }
        };
    }
}
