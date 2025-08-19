package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.api.IFansClubData;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.profile.NewProfileInfoViewModel;
import com.bytedance.android.live.profile.usecase.NewProfileTrackUseCase;
import com.bytedance.android.live.profit.fansclub.FansClubEntranceParams;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$FANSCLUB_VIP_SPLIT_TAB_ENABLE;
import com.bytedance.android.livesdk.message.model.IFansclubMessage;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0atb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C956760atb implements OnMessageListener {
    public final InterfaceC956700atV a;
    public boolean b;
    public final MutableLiveData<Boolean> c;
    public String d;
    public final IMessageManager e;

    public C956760atb(NewProfileInfoViewModel dataProvider) {
        IMessageManager iMessageManager;
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        this.a = dataProvider;
        this.c = new MutableLiveData<>();
        this.d = "0";
        DataCenter dataCenter = dataProvider.c;
        if (dataCenter != null) {
            iMessageManager = (IMessageManager) dataCenter.get("data_message_manager");
        } else {
            iMessageManager = null;
        }
        this.e = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener("WebcastFansclubMessage", this);
        }
    }

    public final void LIZ(boolean z) {
        String str;
        FansClubEntranceParams.Page page;
        InterfaceC957220auL interfaceC957220auLSD;
        NewProfileTrackUseCase newProfileTrackUseCasePh = this.a.ph();
        boolean z2 = this.b;
        newProfileTrackUseCasePh.getClass();
        if (z2) {
            str = "fans";
        } else {
            str = "not_fans";
        }
        newProfileTrackUseCasePh.LJJ("livesdk_profile_card_fans_club_join", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("entrance_type", str)));
        if (LiveConfigSettingKeysCollection$FANSCLUB_VIP_SPLIT_TAB_ENABLE.INSTANCE.getValue().booleanValue()) {
            page = FansClubEntranceParams.Page.FansClub;
        } else {
            page = FansClubEntranceParams.Page.Default;
        }
        InterfaceC1614080rzn interfaceC1614080rznLIZJ = C1635900sYz.LIZJ();
        if (interfaceC1614080rznLIZJ != null && (interfaceC957220auLSD = interfaceC1614080rznLIZJ.SD(new FansClubEntranceParams(page, false, "personal_profile_fansclub_entrance", "mini_card", (FansClubEntranceParams.Entrance) null, z, (String) null, 178))) != null) {
            interfaceC957220auLSD.show();
        }
    }

    public final void LIZIZ(IBaseUser selfUser) {
        String anchorId;
        IFansClubData data;
        IFansClubData data2;
        Intrinsics.checkNotNullParameter(selfUser, "selfUser");
        this.d = selfUser.getIdString();
        C0AR6 fansClub = selfUser.getFansClub();
        if (fansClub != null && (data2 = fansClub.getData()) != null) {
            anchorId = data2.getAnchorId();
        } else {
            anchorId = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(anchorId, this.a.getRoom().getOwnerUserIdStr());
        C0AR6 fansClub2 = selfUser.getFansClub();
        if (fansClub2 != null && (data = fansClub2.getData()) != null) {
            data.getUserFansClubStatus();
        }
        if (zAreEqual != this.b) {
            this.b = zAreEqual;
            if (this.a.vV()) {
                this.c.postValue(Boolean.valueOf(this.b));
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        IFansclubMessage iFansclubMessage;
        IBaseUser user;
        String idString = null;
        if ((iMessage instanceof IBaseLiveMessage) && iMessage != null && Intrinsics.areEqual(iMessage.getMessageMethod(), "WebcastFansclubMessage")) {
            if (iMessage instanceof IFansclubMessage) {
                iFansclubMessage = (IFansclubMessage) iMessage;
                if (iFansclubMessage != null && (user = iFansclubMessage.getUser()) != null) {
                    idString = user.getIdString();
                }
            } else {
                iFansclubMessage = null;
            }
            if (Intrinsics.areEqual(idString, this.d) && iFansclubMessage != null && iFansclubMessage.getAction() == 2) {
                this.b = true;
                this.c.postValue(Boolean.TRUE);
            }
        }
    }
}
