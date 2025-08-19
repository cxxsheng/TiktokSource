package com.bytedance.android.livesdk.dispatch.instance.impl;

import X.AbstractC1816306xC;
import X.C1510005ot;
import X.C1637570sbg;
import X.C2359291HGy;
import X.C274770Aj2;
import X.C274780Aj3;
import X.C945080aal;
import Y.AConsumerS130S0100000_43;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.announcement.AnnouncementApi;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.schema.interfaces.IBaseCallbackSchemaHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.ALambdaS124S1200000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class SubscribeAnchorInstance {
    public final CompositeDisposable LIZ = new CompositeDisposable();

    public final void LIZ(C1510005ot entry, IBaseCallbackSchemaHandler.SchemaCallback<String> schemaCallback, String fullSchema) {
        Object objCreateFailure;
        String str;
        AbstractC1816306xC abstractC1816306xC;
        Map<String, String> map;
        AbstractC1816306xC abstractC1816306xC2;
        Map<String, String> map2;
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(fullSchema, "fullSchema");
        String str2 = null;
        try {
            String str3 = entry.LIZ.get("appointment_id");
            if (str3 != null) {
                objCreateFailure = Long.valueOf(Long.parseLong(str3));
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.dis6.ins3.im.sub7", "sub1ancpl", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Long l = (Long) objCreateFailure;
        if (l == null) {
            if (schemaCallback != null) {
                schemaCallback.onFailure(new Exception("id is error."));
                return;
            }
            return;
        }
        String str4 = entry.LIZ.get("send_event");
        AnnouncementApi announcementApi = (AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class);
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if ((filter instanceof C274770Aj2) && (abstractC1816306xC2 = (AbstractC1816306xC) filter) != null && (map2 = abstractC1816306xC2.LIZ) != null) {
            str = map2.get("enter_from_merge");
        } else {
            str = null;
        }
        ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if ((filter2 instanceof C274770Aj2) && (abstractC1816306xC = (AbstractC1816306xC) filter2) != null && (map = abstractC1816306xC.LIZ) != null) {
            str2 = map.get("enter_method");
        }
        Observable observableSubscribeAnnouncementOpt$default = AnnouncementApi.CC.subscribeAnnouncementOpt$default(announcementApi, l, str, str2, null, 8, null);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableSubscribeAnnouncementOpt$default.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS124S1200000_43((IBaseCallbackSchemaHandler.SchemaCallback) schemaCallback, (IBaseCallbackSchemaHandler.SchemaCallback<String>) str4, (String) this, (SubscribeAnchorInstance) 0), 157), new AConsumerS130S0100000_43((Function1) AFLambdaS402S0000000_43.get$arr$(94), 157)), this.LIZ);
    }

    public final void LIZIZ(C1510005ot entry, IBaseCallbackSchemaHandler.SchemaCallback<String> schemaCallback, String fullSchema) {
        Object objCreateFailure;
        String str;
        AbstractC1816306xC abstractC1816306xC;
        Map<String, String> map;
        AbstractC1816306xC abstractC1816306xC2;
        Map<String, String> map2;
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(fullSchema, "fullSchema");
        String str2 = null;
        try {
            String str3 = entry.LIZ.get("appointment_id");
            if (str3 != null) {
                objCreateFailure = Long.valueOf(Long.parseLong(str3));
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.dis6.ins3.im.sub7", "unsub1ancpl", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Long l = (Long) objCreateFailure;
        if (l == null) {
            if (schemaCallback != null) {
                schemaCallback.onFailure(new Exception("id is error."));
                return;
            }
            return;
        }
        String str4 = entry.LIZ.get("send_event");
        AnnouncementApi announcementApi = (AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class);
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if ((filter instanceof C274770Aj2) && (abstractC1816306xC2 = (AbstractC1816306xC) filter) != null && (map2 = abstractC1816306xC2.LIZ) != null) {
            str = map2.get("enter_from_merge");
        } else {
            str = null;
        }
        ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if ((filter2 instanceof C274770Aj2) && (abstractC1816306xC = (AbstractC1816306xC) filter2) != null && (map = abstractC1816306xC.LIZ) != null) {
            str2 = map.get("enter_method");
        }
        Observable observableUnSubscribeAnnouncementOpt$default = AnnouncementApi.CC.unSubscribeAnnouncementOpt$default(announcementApi, l, str, str2, null, 8, null);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableUnSubscribeAnnouncementOpt$default.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS124S1200000_43((IBaseCallbackSchemaHandler.SchemaCallback) schemaCallback, (IBaseCallbackSchemaHandler.SchemaCallback<String>) str4, (String) this, (SubscribeAnchorInstance) 1), 157), new AConsumerS130S0100000_43((Function1) AFLambdaS402S0000000_43.get$arr$(95), 157)), this.LIZ);
    }
}
