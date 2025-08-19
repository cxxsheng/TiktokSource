package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bd.im.model.group.join.GroupInviteCardInfo;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImGroupNewMangeSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImSupportLongPressShareGroupInviteCardSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupInviteContent;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mda, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C577150Mda extends C570420MIr<C573380MUb> {
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean v3() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00d2  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAttachedToWindow() {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C577150Mda.onAttachedToWindow():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C577150Mda(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // X.C570420MIr, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        super.i4(msg);
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZIZ(MessageCellStyleHelper.LIZ(this.g2).LJIIJ);
        }
    }

    public final String o4(Integer num) {
        if (num != null) {
            if (num.intValue() == 0) {
                return "Normal";
            }
            if (num.intValue() == 1) {
                return "ActiveFans";
            }
            if (num.intValue() == 2) {
                return "Commerce";
            }
            if (num.intValue() == 3) {
                return "InterestGroup";
            }
            if (num.intValue() == 4) {
                return "ImMenu";
            }
            if (num.intValue() == 5) {
                return "InviteWebcastVip";
            }
            if (num.intValue() == 6) {
                return "OpenAPI";
            }
            if (num.intValue() == 7) {
                return "DynamicDomain";
            }
            if (num.intValue() == 8) {
                return "InviteJoinGroupGuideCard";
            }
            return "";
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(message, baseContent, this, context, z) { // from class: X.0Mdc
            public final /* synthetic */ BaseContent LJIIIZ;
            public final /* synthetic */ C577150Mda LJIIJ;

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
                C577150Mda c577150Mda = this.LJIIJ;
                GroupInviteCardInfo groupInviteCardInfo3 = ((GroupInviteContent) this.LJIIIZ).getGroupInviteCardInfo();
                if (groupInviteCardInfo3 != null) {
                    groupCreateType2 = groupInviteCardInfo3.getGroupCreateType();
                }
                c577150Mda.getClass();
                if (groupCreateType2 == null || (iArr = (int[]) ImGroupNewMangeSetting.LIZIZ.getValue()) == null || !ArraysKt___ArraysKt.contains(iArr, Integer.parseInt(groupCreateType2))) {
                    return false;
                }
                return true;
            }

            {
                this.LJIIIZ = baseContent;
                this.LJIIJ = this;
                Intrinsics.checkNotNull(context);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01d4  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx r10, int r11, java.util.List r12) {
        /*
            Method dump skipped, instructions count: 563
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C577150Mda.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
    }
}
