package com.bytedance.android.live.liveinteract.plantform.dynamicframe.handler;

import X.AbstractC312010C4u;
import X.C0C3W;
import X.C0CMX;
import X.C0Q39;
import X.C0Q4G;
import X.C308860Bwv;
import X.C319810CYu;
import X.C667940Q1t;
import X.C667970Q1w;
import X.C668030Q2c;
import X.C668340Q3h;
import X.InterfaceC314510CEk;
import X.InterfaceC668180Q2r;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.TrackerUpdateType;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class BasicDynamicHandler extends AbstractC312010C4u {
    public final ViewGroup LIZLLL;
    public final InterfaceC314510CEk LJ;
    public final LinkedHashMap<String, C667970Q1w> LJFF;
    public final LinkedHashMap<String, InterfaceC668180Q2r> LJI;
    public final JsonObject LJII;
    public IUserAttr LJIIIIZZ;

    @Override // X.AbstractC312010C4u
    public final void LIZJ() {
        Observable<? extends IBaseUser> observableObserveCurrentUser;
        Observable<? extends IBaseUser> observableObserveOn;
        Disposable disposableSubscribe;
        IMiddlewareUserCenter iMiddlewareUserCenterUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user();
        if (iMiddlewareUserCenterUser != null && (observableObserveCurrentUser = iMiddlewareUserCenterUser.observeCurrentUser()) != null && (observableObserveOn = observableObserveCurrentUser.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 258), 107))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.LIZJ);
        }
    }

    @Override // X.AbstractC312010C4u
    public final void LIZLLL() {
        super.LIZLLL();
        for (C667970Q1w c667970Q1w : this.LJFF.values()) {
            Intrinsics.checkNotNullExpressionValue(c667970Q1w, "next(...)");
            c667970Q1w.LJIIIZ("root_widget_destory");
        }
        this.LJFF.clear();
    }

    public final void LJI(C668030Q2c updateStatus, C0C3W updateCallback) {
        TrackerUpdateType trackerUpdateType;
        TrackerUpdateType trackerUpdateType2;
        long asLong;
        String asString;
        String asString2;
        String asString3;
        Intrinsics.checkNotNullParameter(updateStatus, "updateStatus");
        Intrinsics.checkNotNullParameter(updateCallback, "updateCallback");
        JsonObject jsonObject = updateStatus.LIZLLL;
        if (jsonObject == null) {
            return;
        }
        LIZ().isLiveTypeAudio();
        String str = updateStatus.LIZJ;
        String str2 = "";
        switch (C0Q4G.LIZ[updateStatus.LIZIZ.ordinal()]) {
            case 1:
                JsonElement jsonElement = jsonObject.get("biz_id");
                if (jsonElement != null) {
                    asString2 = jsonElement.getAsString();
                } else {
                    asString2 = null;
                }
                JsonElement jsonElement2 = jsonObject.get("source");
                if (jsonElement2 != null) {
                    asString3 = jsonElement2.getAsString();
                } else {
                    asString3 = null;
                }
                if (asString2 != null && asString2.length() != 0) {
                    boolean z = C668340Q3h.LIZ;
                    if (!C668340Q3h.LJII(asString2, updateStatus.LIZIZ)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("updateStatus type=");
                        sb.append(updateStatus.LIZIZ);
                        sb.append(" fromBizId=");
                        sb.append(asString2);
                        sb.append(" not support dynamic return");
                        ALogger.e("MultiLinkDynamicWidget", StringBuilderCache.release(sb));
                        LJFF(updateCallback, "");
                        return;
                    }
                    if (this.LJFF.get(asString2) == null && this.LIZ != null) {
                        C667970Q1w c667970Q1w = new C667970Q1w(this.LIZ, this.LIZLLL, asString2, LIZ(), LIZIZ(), asString3, this.LIZIZ);
                        this.LJFF.put(asString2, c667970Q1w);
                        c667970Q1w.LJIIIIZZ();
                        break;
                    } else {
                        LJ(updateCallback, null);
                        return;
                    }
                } else {
                    ALogger.e("MultiLinkDynamicWidget", "Load Biz but bizId is empty");
                    LJFF(updateCallback, "");
                    return;
                }
                break;
            case 2:
                JsonElement jsonElement3 = jsonObject.get("biz_id");
                if (jsonElement3 != null && (asString = jsonElement3.getAsString()) != null && asString.length() != 0) {
                    boolean z2 = C668340Q3h.LIZ;
                    if (!C668340Q3h.LJII(asString, updateStatus.LIZIZ)) {
                        LJFF(updateCallback, "");
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("removeBizController, bidId: ");
                    sb2.append(asString);
                    ALogger.i("MultiLinkDynamicWidget", StringBuilderCache.release(sb2));
                    C667970Q1w c667970Q1wRemove = this.LJFF.remove(asString);
                    if (c667970Q1wRemove != null) {
                        c667970Q1wRemove.LJIIIZ("jsb");
                        break;
                    }
                } else {
                    ALogger.e("MultiLinkDynamicWidget", "Unload Biz but bizId is empty");
                    LJFF(updateCallback, "");
                    return;
                }
                break;
            case 3:
            case 4:
                C667970Q1w c667970Q1w2 = this.LJFF.get(str);
                if (c667970Q1w2 != null) {
                    c667970Q1w2.LJIIJJI(updateStatus);
                    break;
                }
                break;
            case 5:
                C667970Q1w c667970Q1w3 = this.LJFF.get(str);
                if (c667970Q1w3 != null) {
                    c667970Q1w3.LIZJ(updateStatus);
                }
                InterfaceC668180Q2r interfaceC668180Q2r = this.LJI.get(str);
                if (interfaceC668180Q2r != null) {
                    interfaceC668180Q2r.LIZ(updateStatus.LIZLLL);
                    break;
                }
                break;
            case 6:
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("common_set_data bizid: ");
                sb3.append(str);
                sb3.append(", cacheBizData=");
                sb3.append(updateStatus.LIZLLL);
                ALogger.i("MultiLinkDynamicWidget", StringBuilderCache.release(sb3));
                JsonObject jsonObject2 = updateStatus.LIZLLL;
                if (jsonObject2 != null) {
                    String asString4 = jsonObject2.get("key").getAsString();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(str);
                    sb4.append('_');
                    sb4.append(asString4);
                    this.LJII.add(StringBuilderCache.release(sb4), jsonObject2.get("data"));
                    break;
                }
                break;
            case 7:
                C667970Q1w c667970Q1w4 = this.LJFF.get(str);
                if (c667970Q1w4 != null) {
                    c667970Q1w4.LJIIL(jsonObject);
                    break;
                }
                break;
            case 8:
                if (this.LJFF.get(str) != null) {
                    C667970Q1w.LJIILIIL(jsonObject);
                    break;
                }
                break;
            case 9:
                String asString5 = jsonObject.get("info").getAsString();
                if (asString5 != null) {
                    str2 = asString5;
                }
                JsonElement jsonElement4 = jsonObject.get("time");
                if (jsonElement4 != null) {
                    asLong = jsonElement4.getAsLong();
                } else {
                    asLong = 0;
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(str2);
                sb5.append("; jsb use time:");
                sb5.append(System.currentTimeMillis() - asLong);
                ALogger.i("MultiLinkDynamicWidget-Time", StringBuilderCache.release(sb5));
                break;
            case 10:
                C0CMX.LIZ(this.LIZ, (C0Q39) updateCallback);
                return;
            case 11:
                C319810CYu c319810CYuLJ = C667940Q1t.LJ(jsonObject);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("UPDATE_TRACKER trackerExtraObject=");
                sb6.append(c319810CYuLJ);
                ALogger.i("MultiLinkDynamicWidget", StringBuilderCache.release(sb6));
                if (c319810CYuLJ != null) {
                    trackerUpdateType = c319810CYuLJ.LIZ;
                } else {
                    trackerUpdateType = null;
                }
                if (trackerUpdateType == TrackerUpdateType.ADD) {
                    C308860Bwv.a.LIZ(c319810CYuLJ.LIZIZ);
                    break;
                } else {
                    if (c319810CYuLJ != null) {
                        trackerUpdateType2 = c319810CYuLJ.LIZ;
                    } else {
                        trackerUpdateType2 = null;
                    }
                    if (trackerUpdateType2 == TrackerUpdateType.REMOVE) {
                        C308860Bwv c308860Bwv = C308860Bwv.a;
                        List<String> list = c319810CYuLJ.LIZJ;
                        c308860Bwv.getClass();
                        if (list != null) {
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                C308860Bwv.c.remove(it.next());
                            }
                            break;
                        }
                    }
                }
                break;
        }
        LJ(updateCallback, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicDynamicHandler(Context context, DataCenter dataCenter, ViewGroup mLinkRootView, InterfaceC314510CEk service) {
        super(context, dataCenter);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(mLinkRootView, "mLinkRootView");
        Intrinsics.checkNotNullParameter(service, "service");
        this.LIZLLL = mLinkRootView;
        this.LJ = service;
        this.LJFF = new LinkedHashMap<>();
        this.LJI = new LinkedHashMap<>();
        this.LJII = new JsonObject();
    }
}
