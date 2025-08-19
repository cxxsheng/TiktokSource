package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.SubscribeInfo;
import com.bytedance.android.live.profile.NewProfileInfoViewModel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aod, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C953680aod implements InterfaceC953490aoK<C951210ake> {
    public final Fragment LIZ;
    public final InterfaceC953690aoe LIZIZ;

    public C953680aod(Fragment fragment, NewProfileInfoViewModel mNewProfileInfoViewModel) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(mNewProfileInfoViewModel, "mNewProfileInfoViewModel");
        this.LIZ = fragment;
        this.LIZIZ = mNewProfileInfoViewModel;
    }

    @Override // X.InterfaceC953490aoK
    public final void LIZ(View view, NewProfileUser user, C951210ake c951210ake) {
        String ownerUserIdString;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        FragmentActivity activity;
        C951210ake data = c951210ake;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.LIZJ) {
            int i = data.LIZ;
            if (i != 0) {
                boolean z = true;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 4) {
                            if (i != 5) {
                                if (i == 8 && (activity = this.LIZ.getActivity()) != null) {
                                    this.LIZIZ.ai(activity);
                                    return;
                                }
                                return;
                            }
                            Fragment fragment = this.LIZ;
                            InterfaceC953690aoe interfaceC953690aoe = this.LIZIZ;
                            Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                            interfaceC953690aoe.tS0((DialogFragment) fragment);
                            return;
                        }
                        FragmentActivity activity2 = this.LIZ.getActivity();
                        if (activity2 == null) {
                            return;
                        }
                        this.LIZIZ.Xa(activity2, true);
                        return;
                    }
                    Context context = this.LIZ.getContext();
                    if (context == null) {
                        return;
                    }
                    this.LIZIZ.yU0(context, user.giftExhibitionInfo);
                    return;
                }
                InterfaceC1591810rPs interfaceC1591810rPsLIZ = C0BZY.LIZ();
                if (interfaceC1591810rPsLIZ != null && (room = interfaceC1591810rPsLIZ.getRoom()) != null && (value = room.getValue()) != null) {
                    ownerUserIdString = value.getOwnerUserIdString();
                } else {
                    ownerUserIdString = null;
                }
                boolean zAreEqual = Intrinsics.areEqual(ownerUserIdString, user.baseProfileInfo.getIdStr());
                FragmentActivity activity3 = this.LIZ.getActivity();
                if (activity3 == null) {
                    return;
                }
                InterfaceC953690aoe interfaceC953690aoe2 = this.LIZIZ;
                SubscribeInfo subscribeInfo = user.subscribeInfo;
                if (subscribeInfo == null || !subscribeInfo.isMember || zAreEqual) {
                    z = false;
                }
                interfaceC953690aoe2.Le(activity3, z);
                return;
            }
            Context context2 = this.LIZ.getContext();
            if (context2 == null) {
                return;
            }
            this.LIZIZ.YH0(context2, user.grade.getSchema());
        }
    }
}
