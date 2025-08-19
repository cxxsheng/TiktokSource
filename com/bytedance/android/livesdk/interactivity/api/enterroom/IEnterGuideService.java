package com.bytedance.android.livesdk.interactivity.api.enterroom;

import X.C04R9;
import X.C05DF;
import X.C06RZ;
import X.C1562105xI;
import X.C1792506tM;
import X.InterfaceC1525205rL;
import X.InterfaceC1562205xJ;
import X.InterfaceC1562305xK;
import X.InterfaceC1562405xL;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import io.reactivex.Observable;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes34.dex */
public interface IEnterGuideService extends IService {
    public static final C1562105xI Companion = new Object() { // from class: X.05xI
    };

    Observable<Boolean> checkXTFollowSync(Context context, String str);

    void closeBottomGuide(Fragment fragment);

    InterfaceC1562205xJ createAuthActionRoutine();

    Widget createCouponDialogWidget(Context context);

    Widget createSlideTaskWidget(List<InterfaceC1525205rL> list);

    Widget createUgCouponWidget(C04R9 c04r9);

    void ensureNewAuthGuideManagerInitialized();

    void firstEnterLiveRoom();

    C06RZ getAudienceToolbarMoreLoader(Context context, C1792506tM c1792506tM);

    InterfaceC1562305xK getGotoLiveTabHelper();

    boolean getHasShownSlideUpGuideInSingleContainer();

    C05DF getKeyRoomInfoBizController();

    String getNewAuthReportOneClickLoginStatus();

    InterfaceC1562405xL getRoomBizController();

    long getSlideTaskGuideDuration();

    void initSlideTask(Function1<? super Boolean, Boolean> function1);

    boolean isBottomGuideShowing(Fragment fragment);

    Boolean isCouponNeedShow(Widget widget);

    void prepareEnterRoomGuide(WidgetManager widgetManager, Context context, Lifecycle lifecycle, Room room, boolean z, int i, Widget widget);

    void setHasShownSlideUpGuideInSingleContainer(boolean z);

    void setNewAuthReportOneClickLoginStatus(String str);

    void taskManagerReleaseAction();

    void taskManagerReset();
}
