package X;

import Y.ACallableS6S1100000_12;
import android.os.Message;
import bolts.Task;
import com.bytedance.common.utility.collection.WeakHandler;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.UpdateAvatarExtraParam;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.UserPresenter;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.io.File;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kz7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class HandlerC539540Kz7 extends TransmitHandler {
    public static final Map<String, Boolean> u = new LinkedHashMap();
    public final WeakHandler r;
    public UpdateAvatarExtraParam s;

    /* renamed from: t, reason: collision with root package name */
    public final UserPresenter f1641t;

    public HandlerC539540Kz7(WeakHandler weakHandler) {
        Intrinsics.checkNotNullParameter(weakHandler, "weakHandler");
        this.r = weakHandler;
        this.f1641t = new UserPresenter() { // from class: X.0Kz6
            @Override // com.ss.android.ugc.aweme.profile.presenter.UserPresenter
            public final void handleException(Exception exc, int i) {
                super.handleException(exc, i);
                C539520Kz5.LIZJ();
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v3, types: [java.util.Map] */
            @Override // com.ss.android.ugc.aweme.profile.presenter.UserPresenter
            public final void handleUserInfoUpdateResult(int i, User user, String toast, boolean z, int i2) {
                boolean zBooleanValue;
                LinkedHashMap onceExtraMob;
                Intrinsics.checkNotNullParameter(toast, "toast");
                if (i2 == 4) {
                    String str = "";
                    if (i != 0 && i != 1) {
                        C539520Kz5.LIZJ();
                    } else {
                        UpdateAvatarExtraParam updateAvatarExtraParam = this.a.s;
                        if (updateAvatarExtraParam == null) {
                            onceExtraMob = MapsKt__MapsKt.emptyMap();
                        } else {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            String enterFrom = updateAvatarExtraParam.getEnterFrom();
                            if (enterFrom != null && enterFrom.length() != 0) {
                                String enterFrom2 = updateAvatarExtraParam.getEnterFrom();
                                if (enterFrom2 == null) {
                                    enterFrom2 = "";
                                }
                                linkedHashMap.put("enter_from", enterFrom2);
                            }
                            String enterMethod = updateAvatarExtraParam.getEnterMethod();
                            if (enterMethod != null && enterMethod.length() != 0) {
                                String enterMethod2 = updateAvatarExtraParam.getEnterMethod();
                                if (enterMethod2 == null) {
                                    enterMethod2 = "";
                                }
                                linkedHashMap.put("enter_method", enterMethod2);
                            }
                            Boolean bool = (Boolean) ((LinkedHashMap) HandlerC539540Kz7.u).get(AccountProxyService.userService().getCurUserId());
                            if (bool != null) {
                                zBooleanValue = bool.booleanValue();
                            } else {
                                zBooleanValue = false;
                            }
                            linkedHashMap.putAll(C539720KzP.LIZ(zBooleanValue, updateAvatarExtraParam.isChooseFromCamera()));
                            onceExtraMob = linkedHashMap;
                        }
                        Intrinsics.checkNotNullParameter(onceExtraMob, "onceExtraMob");
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) C539520Kz5.LIZLLL);
                        C539520Kz5.LIZ(eventMapBuilderNewBuilder);
                        C0L4L.LIZ(eventMapBuilderNewBuilder);
                        eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) onceExtraMob);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("save_profile_photo", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.AsyncPublishStoryPresenter", "com.ss.android.ugc.aweme.profile.ui.AsyncPublishStoryPresenter", "onUserUpdateSuccess", "(Ljava/util/Map;)V", "0");
                        if (C539520Kz5.LIZJ) {
                            C539520Kz5.LIZJ = false;
                            String str2 = C539520Kz5.LIZ;
                            File file = C539520Kz5.LIZIZ;
                            C539520Kz5.LIZIZ();
                            if (str2 != null && file != null) {
                                Task.callInBackground(new ACallableS6S1100000_12(file, str2, 6));
                            }
                        }
                    }
                    Map<String, Boolean> map = HandlerC539540Kz7.u;
                    String curUserId = AccountProxyService.userService().getCurUserId();
                    if (curUserId != null) {
                        str = curUserId;
                    }
                    map.remove(str);
                }
            }
        };
    }

    @Override // android.os.Handler
    public final void handleMessage(Message msg) {
        try {
            StackCarrier.replay(msg);
            Intrinsics.checkNotNullParameter(msg, "msg");
            super.handleMessage(msg);
            this.r.handleMessage(msg);
            this.f1641t.handleMsg(msg);
        } finally {
            StackCarrier.restore();
        }
    }
}
