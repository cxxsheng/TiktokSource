package com.bytedance.android.livehostapi.business.depend.dislike;

import X.C1794806tj;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import io.reactivex.disposables.Disposable;

/* loaded from: classes34.dex */
public interface ILiveRecommendToFriendsService {
    boolean canShowItem(Room room);

    Disposable cancelRecommendRoom(long j, boolean z, ILiveRecommendToFriendsCallback iLiveRecommendToFriendsCallback);

    Disposable getRoomRecommendStatus(long j, ILiveRecommendToFriendsCallback iLiveRecommendToFriendsCallback);

    boolean isFirstRecommend();

    boolean isRoomRecommended(long j);

    void postRecommendEvent(long j, boolean z);

    Disposable recommendRoom(long j, boolean z, ILiveRecommendToFriendsCallback iLiveRecommendToFriendsCallback);

    void removeRoomRecommended(long j);

    void setIsFirstRecommend();

    void setRoomRecommended(long j);

    DialogFragment showPromptDialog(FragmentManager fragmentManager, C1794806tj c1794806tj, ILiveRecommendToFriendsDialogListener iLiveRecommendToFriendsDialogListener);
}
