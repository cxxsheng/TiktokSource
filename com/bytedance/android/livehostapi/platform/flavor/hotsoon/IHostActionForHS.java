package com.bytedance.android.livehostapi.platform.flavor.hotsoon;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.base.IService;
import java.util.Map;

/* loaded from: classes.dex */
public interface IHostActionForHS extends IService {
    int concatVideo(String[] strArr, String str);

    boolean getMuteStatus();

    void handleFeedKickOut(long j);

    boolean handleSchema(Context context, String str, Bundle bundle);

    void initLynxEnv();

    boolean openExternalUrl(Context context, String str, Uri uri);

    void openFeedBack(String str, Context context);

    void openLiveBrowser(String str, Bundle bundle, Context context);

    void openLiveLynx(String str, Bundle bundle, Context context);

    void openUserProfilePage(long j, Map<String, String> map);

    void showLocationPermissionDialog(Activity activity, FragmentManager fragmentManager);

    void startLive(Context context, long j, Bundle bundle);

    void switchToLiveTab(int i, String str);
}
