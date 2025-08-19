package X;

import Y.AConsumerS117S0100000_30;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.broadcast.api.model.ShareListResponse;
import com.bytedance.android.live.broadcast.api.share.ShareListApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostShare;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS81S1000000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mvE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1419050mvE {
    public static final C1419050mvE LIZ = new C1419050mvE();
    public static final PluginProperty<String> LIZIZ = new PluginProperty<>("share_fans_list", "");
    public static final PluginProperty<String> LIZJ = new PluginProperty<>("share_fans_list_uid", "");
    public static Map<String, Map<String, Object>> LIZLLL;
    public static boolean LJ;

    public static void LIZ() {
        Map<String, Map<String, Object>> map = LIZLLL;
        if (map != null) {
            ((LinkedHashMap) map).clear();
        }
        InterfaceC953270any interfaceC953270anyShare = ((IMiddlewareRoomService) ServiceManager.LJIIJ(IMiddlewareRoomService.class)).share();
        if (interfaceC953270anyShare != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(1);
            arrayList.add(2);
            IHostShare iHostShare = ((C1419060mvF) interfaceC953270anyShare).LIZ;
            if (iHostShare != null) {
                iHostShare.removeExternalDataSource(arrayList);
            }
        }
        LJ = false;
    }

    public static void LIZIZ(ShareListResponse shareListResponse) {
        IHostShare iHostShare;
        ArrayList arrayList = new ArrayList();
        Map<String, Map<String, Object>> map = LIZLLL;
        if (map != null) {
            ((LinkedHashMap) map).clear();
        } else {
            LIZLLL = new LinkedHashMap();
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        List<C263120ACt> list = shareListResponse.b;
        long j = 0;
        if (list != null) {
            for (C263120ACt c263120ACt : list) {
                if (c263120ACt.b > j && c263120ACt.c.length() > 0) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("live_score", Float.valueOf(c263120ACt.g));
                    linkedHashMap.put("live_relation_type", Integer.valueOf(c263120ACt.d));
                    int i = c263120ACt.d;
                    if (i == 1) {
                        linkedHashMap.put("live_text", c263120ACt.e);
                        int i2 = c263120ACt.f;
                        if (i2 > 0) {
                            linkedHashMap.put("live_fans_label_type", Integer.valueOf(i2));
                        }
                        arrayList2.add(new C1415470mpS(c263120ACt.b, 0L, c263120ACt.c, linkedHashMap));
                    } else if (i == 2) {
                        arrayList3.add(new C1415470mpS(c263120ACt.b, 0L, c263120ACt.c, linkedHashMap));
                    }
                    Map<String, Map<String, Object>> map2 = LIZLLL;
                    if (map2 != null) {
                        map2.put(String.valueOf(c263120ACt.b), linkedHashMap);
                    }
                }
                j = 0;
            }
        }
        if ((!arrayList3.isEmpty()) || (!arrayList2.isEmpty())) {
            arrayList.add(new C1419090mvI(1, arrayList3, arrayList2));
        }
        List<C2533209pX> list2 = shareListResponse.c;
        if (list2 != null) {
            ArrayList arrayList4 = new ArrayList();
            for (C2533209pX c2533209pX : list2) {
                if (c2533209pX.b > 0) {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("live_score", Float.valueOf(c2533209pX.d));
                    Map<String, Map<String, Object>> map3 = LIZLLL;
                    if (map3 != null) {
                        map3.put(String.valueOf(c2533209pX.b), linkedHashMap2);
                    }
                    arrayList4.add(new C1415470mpS(0L, c2533209pX.b, "", linkedHashMap2));
                }
            }
            if (!arrayList4.isEmpty()) {
                arrayList.add(new C1419090mvI(2, arrayList4, null));
            }
        }
        InterfaceC953270any interfaceC953270anyShare = ((IMiddlewareRoomService) ServiceManager.LJIIJ(IMiddlewareRoomService.class)).share();
        if (interfaceC953270anyShare != null && (iHostShare = ((C1419060mvF) interfaceC953270anyShare).LIZ) != null) {
            iHostShare.addExternalDataSource(arrayList);
        }
    }

    public static void LIZJ(LifecycleOwner lifecycleOwner, String anchorId) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        if (LJ) {
            return;
        }
        if (Intrinsics.areEqual(LIZJ.LIZ(), anchorId)) {
            ((InterfaceC918970Zue) Observable.create(new ObservableOnSubscribe() { // from class: X.025P
                /* JADX WARN: Multi-variable type inference failed */
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<ShareListResponse> it) {
                    Object objCreateFailure;
                    Intrinsics.checkNotNullParameter(it, "it");
                    try {
                        objCreateFailure = (ShareListResponse) GsonHelper.get().fromJson(C1419050mvE.LIZIZ.LIZ(), ShareListResponse.class);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.l.bro.api.sha.AnchorShareListHelper$fetchShareList$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (!Result.m1872isFailureimpl(objCreateFailure) && objCreateFailure != null) {
                        it.onNext(objCreateFailure);
                        it.onComplete();
                    } else {
                        it.onComplete();
                    }
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(lifecycleOwner))).LIZ(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(13), 22));
        }
        ((InterfaceC918970Zue) ((ShareListApi) LiveClient.get().getService(ShareListApi.class)).getAnchorShareList().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(lifecycleOwner))).LIZJ(new AConsumerS117S0100000_30((Function1) new ALambdaS81S1000000_30(anchorId, 0), 22), new AConsumerS117S0100000_30((Function1) AFLambdaS357S0000000_5.get$arr$(2), 22));
    }
}
