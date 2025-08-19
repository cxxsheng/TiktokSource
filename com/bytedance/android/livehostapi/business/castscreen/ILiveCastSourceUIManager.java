package com.bytedance.android.livehostapi.business.castscreen;

import android.content.Context;
import android.view.View;
import com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastPlayInfo;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastPlayState;
import com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceImpl;
import com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend;
import com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public interface ILiveCastSourceUIManager {
    void addGlobalPlayListener(ILiveCastSourceUIPlayerListener iLiveCastSourceUIPlayerListener);

    void appendCastSDKLogCommonParams(String str, JSONObject jSONObject);

    void closeAllCastActivity();

    void closeSearchActivity();

    void exitCasting();

    void forceReplay(ILiveCastSourceUIDepend iLiveCastSourceUIDepend);

    View getCastHalfControlView(Context context, ILiveCastSourceUIDepend iLiveCastSourceUIDepend);

    View getCastLandscapeControlView(Context context, ILiveCastSourceUIDepend iLiveCastSourceUIDepend);

    ILiveCastSourceImpl getCastSourceImpl();

    JSONObject getCastUISettings();

    ILiveCastSourceUIDevice getCastingDevice();

    LiveCastPlayInfo getCastingPlayInfo();

    String getFeedBackSchema(ILiveCastSourceUIDepend iLiveCastSourceUIDepend);

    Object getOptions(int i);

    LiveCastPlayState getPlayState();

    String getScreencastSessionId();

    String getScreencastType();

    boolean getShowControlFeedback(ILiveCastSourceUIDepend iLiveCastSourceUIDepend);

    boolean isCasting();

    boolean isOfficalDevice(ILiveCastSourceUIDevice iLiveCastSourceUIDevice);

    boolean isSearchDialogShowing();

    void liveGoRealTime();

    void logScreenCastEnter(Function1<? super JSONObject, Unit> function1);

    boolean performOpenFeedBack();

    void preSearchDevice();

    void sendBusinessEvent(int i, JSONObject jSONObject);

    void sendCastSDKLog(String str, JSONObject jSONObject);

    void sendToast(ILiveCastSourceUIDevice iLiveCastSourceUIDevice, String str);

    boolean startCastControlActivity(Context context, ILiveCastSourceUIDepend iLiveCastSourceUIDepend);

    void startCastGuideDialog(Context context, ILiveCastSourceUIDepend iLiveCastSourceUIDepend);

    boolean startCastLandscapeSearchActivity(Context context, ILiveCastSourceUIDepend iLiveCastSourceUIDepend);

    boolean startCastSearchActivity(Context context, ILiveCastSourceUIDepend iLiveCastSourceUIDepend);

    void stopSearchDevice();
}
