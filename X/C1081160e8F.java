package X;

import android.content.Context;
import android.view.View;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.share.panel.FriendItemHolder;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.SocialFriendItemModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.share.api.abtest.IMSharePanelAddFlow;
import com.ss.android.ugc.aweme.im.share.api.sharelist.IMShareContactType;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.share.viewmodel.SocialIMViewModel;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e8F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1081160e8F implements InterfaceC1081860e9N {
    public final /* synthetic */ FriendItemHolder LIZ;
    public final /* synthetic */ SharePanelModel LIZIZ;
    public final /* synthetic */ View LIZJ;
    public final /* synthetic */ QContext LIZLLL;

    public static void LJFF() {
        Toast toast = DuxToast.lastShownToast.get();
        if (toast != null) {
            toast.cancel();
        }
        DuxToast.showText(UGFileUtilsKt.getContext(), UGFileUtilsKt.getContext().getString(R.string.__res_0x7f1149f6, Integer.valueOf(C382801Tz.LIZ())));
    }

    @Override // X.InterfaceC1081860e9N
    public final boolean LIZJ() {
        SocialIMViewModel socialIMViewModel;
        MutableLiveData<List<IMContact>> mutableLiveData;
        List<IMContact> value;
        IMContact.UserSource userSource;
        IMContact iMContact;
        MutableLiveData<List<IMContact>> mutableLiveData2;
        List<IMContact> value2;
        SharePanelModel sharePanelModel = this.LIZIZ;
        IMContact.UserSource userSource2 = null;
        if (sharePanelModel != null) {
            socialIMViewModel = (SocialIMViewModel) C1065070diI.LIZ(sharePanelModel, SocialIMViewModel.class, null);
        } else {
            socialIMViewModel = null;
        }
        if (socialIMViewModel != null && (mutableLiveData2 = socialIMViewModel.e) != null && (value2 = mutableLiveData2.getValue()) != null && value2.size() >= C382801Tz.LIZ()) {
            LJFF();
            return false;
        }
        if (!IMSharePanelAddFlow.LIZ() && socialIMViewModel != null && (mutableLiveData = socialIMViewModel.e) != null && (value = mutableLiveData.getValue()) != null) {
            SocialFriendItemModel socialFriendItemModel = this.LIZ.s;
            if (socialFriendItemModel != null && (iMContact = socialFriendItemModel.v) != null) {
                userSource = iMContact.getUserSource();
            } else {
                userSource = null;
            }
            IMContact.UserSource userSource3 = IMContact.UserSource.Flow;
            if (userSource == userSource3 && value.size() > 0) {
                DuxToast.showText(UGFileUtilsKt.getContext(), "不支持同时转发给好友和豆包");
                return false;
            }
            IMContact iMContact2 = (IMContact) CollectionsKt___CollectionsKt.firstOrNull((List) value);
            if (iMContact2 != null) {
                userSource2 = iMContact2.getUserSource();
            }
            if (userSource2 == userSource3) {
                DuxToast.showText(UGFileUtilsKt.getContext(), "不支持同时转发给好友和豆包");
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0104  */
    @Override // X.InterfaceC1081860e9N
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            Method dump skipped, instructions count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1081160e8F.LIZ():void");
    }

    @Override // X.InterfaceC1081860e9N
    public final void LIZIZ() {
        Integer numValueOf;
        SocialIMViewModel socialIMViewModel;
        Integer numValueOf2;
        Integer numValueOf3;
        SocialIMViewModel socialIMViewModel2;
        MutableLiveData<Boolean> mutableLiveData;
        IMContact iMContact;
        SharePanelModel sharePanelModel;
        C1086920eHX c1086920eHXLJIIJ;
        IImShareCallback iImShareCallback;
        SocialIMViewModel socialIMViewModel3;
        IMContact iMContact2;
        Integer numValueOf4;
        C1084170eD6 c1084170eD6LJIL;
        ChannelKey channelKey;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("long press to send pos ");
        SocialFriendItemModel socialFriendItemModel = this.LIZ.s;
        if (socialFriendItemModel != null) {
            numValueOf = Integer.valueOf(socialFriendItemModel.l);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        CrashlyticsWrapper.log("FriendItemHolder", StringBuilderCache.release(sb));
        SocialFriendItemModel socialFriendItemModel2 = this.LIZ.s;
        if (socialFriendItemModel2 != null && (c1084170eD6LJIL = socialFriendItemModel2.LJIL()) != null) {
            SocialFriendItemModel socialFriendItemModel3 = this.LIZ.s;
            if (socialFriendItemModel3 != null) {
                channelKey = socialFriendItemModel3.x;
            } else {
                channelKey = null;
            }
            Intrinsics.checkNotNull(channelKey);
            c1084170eD6LJIL.LIZ(channelKey, false);
        }
        LIZLLL(this.LIZ.s);
        SharePanelModel sharePanelModel2 = this.LIZIZ;
        if (sharePanelModel2 != null && (socialIMViewModel3 = (SocialIMViewModel) C1065070diI.LIZ(sharePanelModel2, SocialIMViewModel.class, null)) != null) {
            SocialFriendItemModel socialFriendItemModel4 = this.LIZ.s;
            if (socialFriendItemModel4 != null) {
                iMContact2 = socialFriendItemModel4.v;
            } else {
                iMContact2 = null;
            }
            Intrinsics.checkNotNull(iMContact2);
            SocialFriendItemModel socialFriendItemModel5 = this.LIZ.s;
            if (socialFriendItemModel5 != null) {
                numValueOf4 = Integer.valueOf(socialFriendItemModel5.l);
            } else {
                numValueOf4 = null;
            }
            Intrinsics.checkNotNull(numValueOf4);
            socialIMViewModel3.Yk1(iMContact2, numValueOf4.intValue());
        }
        LJ(true);
        SocialFriendItemModel socialFriendItemModel6 = this.LIZ.s;
        if (socialFriendItemModel6 != null && (iMContact = socialFriendItemModel6.v) != null && (sharePanelModel = this.LIZIZ) != null && (c1086920eHXLJIIJ = sharePanelModel.LJIIJ()) != null && (iImShareCallback = c1086920eHXLJIIJ.LJIIIZ) != null) {
            iImShareCallback.onContactSelect(iMContact);
        }
        SharePanelModel sharePanelModel3 = this.LIZIZ;
        if (sharePanelModel3 != null && (socialIMViewModel2 = (SocialIMViewModel) C1065070diI.LIZ(sharePanelModel3, SocialIMViewModel.class, null)) != null && (mutableLiveData = socialIMViewModel2.a) != null) {
            mutableLiveData.postValue(Boolean.TRUE);
        }
        SharePanelModel sharePanelModel4 = this.LIZIZ;
        if (sharePanelModel4 != null && C1065070diI.LIZ(sharePanelModel4, SocialIMViewModel.class, null) != null) {
            SocialFriendItemModel socialFriendItemModel7 = this.LIZ.s;
            if (socialFriendItemModel7 != null) {
                numValueOf3 = Integer.valueOf(socialFriendItemModel7.l);
            } else {
                numValueOf3 = null;
            }
            Intrinsics.checkNotNull(numValueOf3);
            numValueOf3.intValue();
        }
        SharePanelModel sharePanelModel5 = this.LIZIZ;
        if (sharePanelModel5 != null && (socialIMViewModel = (SocialIMViewModel) C1065070diI.LIZ(sharePanelModel5, SocialIMViewModel.class, null)) != null) {
            SocialFriendItemModel socialFriendItemModel8 = this.LIZ.s;
            if (socialFriendItemModel8 != null) {
                numValueOf2 = Integer.valueOf(socialFriendItemModel8.l);
            } else {
                numValueOf2 = null;
            }
            Intrinsics.checkNotNull(numValueOf2);
            ((ArrayList) socialIMViewModel.o).add(Integer.valueOf(numValueOf2.intValue()));
        }
        SharePanelModel sharePanelModel6 = this.LIZIZ;
        if (sharePanelModel6 != null) {
            C1065070diI.LIZ(sharePanelModel6, C1081060e85.class, null);
        }
    }

    public final void LIZLLL(SocialFriendItemModel socialFriendItemModel) {
        SharePackage sharePackageLJJ;
        IMContact iMContact;
        Context context = this.LIZLLL.context();
        Fragment fragment = null;
        if (socialFriendItemModel != null) {
            fragment = socialFriendItemModel.b;
            sharePackageLJJ = socialFriendItemModel.LJJ();
            iMContact = socialFriendItemModel.v;
        } else {
            sharePackageLJJ = null;
            iMContact = null;
        }
        C1082360eAB.LIZ(context, fragment, sharePackageLJJ, iMContact, this.LIZ.getAdapterPosition(), false);
    }

    public final void LJ(boolean z) {
        C1086920eHX c1086920eHXLJIIJ;
        IImShareCallback iImShareCallback;
        IMContact iMContact;
        FriendItemHolder friendItemHolder;
        SocialFriendItemModel socialFriendItemModel;
        IMContact iMContact2;
        if (z && (socialFriendItemModel = (friendItemHolder = this.LIZ).s) != null && (iMContact2 = socialFriendItemModel.v) != null) {
            iMContact2.putExtra("visible_position", Integer.valueOf(friendItemHolder.getAdapterPosition() + 1));
        }
        SharePanelModel sharePanelModel = this.LIZIZ;
        if (sharePanelModel != null && (c1086920eHXLJIIJ = sharePanelModel.LJIIJ()) != null && (iImShareCallback = c1086920eHXLJIIJ.LJIIIZ) != null) {
            SocialFriendItemModel socialFriendItemModel2 = this.LIZ.s;
            if (socialFriendItemModel2 != null) {
                iMContact = socialFriendItemModel2.v;
            } else {
                iMContact = null;
            }
            iImShareCallback.onPanelHeadClick(z, iMContact, IMShareContactType.CONTACT.getKey());
        }
    }

    public C1081160e8F(FriendItemHolder friendItemHolder, SharePanelModel sharePanelModel, View view, QContext qContext) {
        this.LIZ = friendItemHolder;
        this.LIZIZ = sharePanelModel;
        this.LIZJ = view;
        this.LIZLLL = qContext;
    }
}
