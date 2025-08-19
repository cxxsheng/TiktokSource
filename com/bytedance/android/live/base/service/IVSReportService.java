package com.bytedance.android.live.base.service;

import X.C074P;
import X.InterfaceC1712306gQ;
import android.content.Context;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;

@ServiceLookup("com.bytedance.android.livesdk.chatroom.vs.report.VSReportServiceImpl")
/* loaded from: classes34.dex */
public interface IVSReportService extends IService {
    public static final C074P Companion = new Object() { // from class: X.074P
    };

    void logReport(boolean z, String str, String str2, String str3, String str4, ViewModel viewModel, String str5);

    boolean loginCheck(Context context, boolean z);

    boolean report(InterfaceC1712306gQ interfaceC1712306gQ, Context context, String str, boolean z, UserProfileEvent userProfileEvent, User user, boolean z2, ViewModel viewModel);
}
