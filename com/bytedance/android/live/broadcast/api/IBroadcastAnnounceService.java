package com.bytedance.android.live.broadcast.api;

import X.AnonymousClass1896;
import X.C0B46;
import X.C1461150o18;
import X.C212773188i;
import X.C212778188n;
import X.C212780188p;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceChooseConfig;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceSettingConfig;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;

@ServiceLookup("com.bytedance.android.live.broadcast.BroadcastAnnounceService")
/* loaded from: classes39.dex */
public interface IBroadcastAnnounceService extends IService {
    boolean enableAnnounceGroupOpt();

    void fetchAnnouncement();

    Observable<Boolean> getAnnouncementObserver();

    void openAnnouncementChooseDialogOpt(OpenAnnounceChooseConfig openAnnounceChooseConfig);

    void openAnnouncementCreateDialogOpt(OpenAnnounceSettingConfig openAnnounceSettingConfig);

    void openAnnouncementCreateSuccessDialog(AnonymousClass1896 anonymousClass1896);

    void openAnnouncementDateChooseDialog(C212778188n c212778188n);

    void openAnnouncementMoreSettingDialog(C212780188p c212780188p);

    void openAnnouncementRepeatWeekChooseDialog(C212773188i c212773188i);

    void openAnnouncementSequenceTipDialog(C0B46 c0b46);

    void openAnnouncementUpdateDialogOpt(OpenAnnounceSettingConfig openAnnounceSettingConfig);

    Disposable openSharePanel(C1461150o18 c1461150o18);
}
