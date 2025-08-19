package X;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberListViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FZg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C396370FZg {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(DmtTextView dmtTextView, IMMember iMMember) {
        String uidS;
        IMUser.Companion companion = IMUser.Companion;
        if (iMMember != null) {
            uidS = iMMember.getUidS();
        } else {
            uidS = null;
        }
        companion.getClass();
        if (!IMUser.Companion.LIZJ(uidS) && iMMember.getImUser() != null) {
            IMUser imUser = iMMember.getImUser();
            Intrinsics.checkNotNull(imUser);
            int iLIZ = C0FEC.LIZ(imUser);
            if (iLIZ != 0) {
                if (iLIZ != 2) {
                    dmtTextView.setVisibility(8);
                    return;
                } else {
                    dmtTextView.setText(dmtTextView.getContext().getString(R.string.__res_0x7f113c7b));
                    return;
                }
            }
            dmtTextView.setText(dmtTextView.getContext().getString(R.string.__res_0x7f113c72));
            return;
        }
        dmtTextView.setVisibility(8);
    }

    public static void LIZ(IMContact imMember, IMContact iMContact, TextView mNameTv, DmtTextView mDetailTv, DmtTextView dmtTextView, ImageView mVerifyIv, AbstractC397190Fb0 abstractC397190Fb0, String str) {
        boolean zSl1;
        String strNl1;
        MutableLiveData<Boolean> mutableLiveData;
        IMUser imUser;
        IMUser imUser2;
        Conversation conversation;
        Intrinsics.checkNotNullParameter(imMember, "imMember");
        Intrinsics.checkNotNullParameter(mNameTv, "mNameTv");
        Intrinsics.checkNotNullParameter(mDetailTv, "mDetailTv");
        Intrinsics.checkNotNullParameter(mVerifyIv, "mVerifyIv");
        if (imMember instanceof IMMember) {
            if (iMContact == null || (iMContact instanceof IMMember)) {
                if (abstractC397190Fb0 != null) {
                    zSl1 = abstractC397190Fb0.sl1();
                    strNl1 = abstractC397190Fb0.nl1();
                } else {
                    zSl1 = false;
                    strNl1 = "";
                }
                IMMember iMMember = (IMMember) imMember;
                C397310FbC.LIZJ(mNameTv, iMMember, strNl1, str);
                C1843530xxs.LIZ(mVerifyIv, iMMember.getImUser());
                if (!zSl1) {
                    if ((abstractC397190Fb0 != null && abstractC397190Fb0.f == 14) || ((abstractC397190Fb0 != null && abstractC397190Fb0.f == 18) || (abstractC397190Fb0 != null && (abstractC397190Fb0.f == 19 || abstractC397190Fb0.f == 15 || abstractC397190Fb0.f == 35)))) {
                        if (dmtTextView != null) {
                            dmtTextView.setVisibility(8);
                        }
                        if (abstractC397190Fb0 != null && !(abstractC397190Fb0 instanceof GroupMemberListViewModel)) {
                            mDetailTv.setVisibility(0);
                            LIZIZ(mDetailTv, iMMember);
                        } else {
                            GroupMemberListViewModel groupMemberListViewModel = (GroupMemberListViewModel) abstractC397190Fb0;
                            if (groupMemberListViewModel != null) {
                                conversation = groupMemberListViewModel.B;
                            } else {
                                conversation = null;
                            }
                            if (ConversationExtKt.LLILZ(conversation)) {
                                mDetailTv.setVisibility(8);
                            } else {
                                mDetailTv.setVisibility(0);
                                LIZIZ(mDetailTv, iMMember);
                            }
                        }
                    } else if (((iMContact == null || !Intrinsics.areEqual(((IMMember) iMContact).getInitialLetter(), iMMember.getInitialLetter())) && ((imUser = iMMember.getImUser()) == null || imUser.getType() != 18)) || ((imUser2 = iMMember.getImUser()) != null && imUser2.getType() == 19)) {
                        if (dmtTextView != null) {
                            dmtTextView.setVisibility(0);
                            dmtTextView.setText(iMMember.getInitialLetter());
                        }
                    } else if (dmtTextView != null) {
                        dmtTextView.setVisibility(8);
                    }
                } else {
                    C397310FbC.LIZIZ(mDetailTv, iMMember, strNl1, str);
                    if (dmtTextView != null) {
                        dmtTextView.setVisibility(8);
                    }
                }
                if (abstractC397190Fb0 != null && (mutableLiveData = abstractC397190Fb0.p) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
                    if (dmtTextView != null) {
                        dmtTextView.setVisibility(8);
                    } else {
                        return;
                    }
                } else if (dmtTextView == null) {
                    return;
                }
                dmtTextView.requestLayout();
            }
        }
    }
}
