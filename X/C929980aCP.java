package X;

import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.address.AddressResult;
import com.bytedance.android.shopping.api.address.IAddressService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.draft.model.DataTransferHelperKt;
import com.ss.android.ugc.aweme.feed.ecom.store.instant.InstantStoreApi;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0aCP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C929980aCP {
    public static final ConcurrentHashMap<String, C930030aCU> LIZ = new ConcurrentHashMap<>();
    public static Disposable LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(final String str, Object obj, final Long l, final String str2, final String str3) throws JSONException {
        JSONObject jSONObject;
        String strOptString;
        T tOptJSONObject;
        AddressResult address$default;
        IAddressService iAddressService = (IAddressService) ECSdk.INSTANCE.getService(IAddressService.class);
        if (iAddressService != null && (address$default = IAddressService.DefaultImpls.getAddress$default(iAddressService, obj, null, 2, 2, null)) != null) {
            jSONObject = address$default.toJSONObject(true, null, null);
        } else {
            jSONObject = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("session address is ");
        sb.append(jSONObject);
        ALog.i("InstantStoreSchemaCache", StringBuilderCache.release(sb));
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (jSONObject != null) {
            try {
                JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "address_list");
                if (jSONArray != null) {
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                        if (jSONObject2 != null && (strOptString = jSONObject2.optString("biz_code")) != null && strOptString.equals("xiaodian.supermarket_pop")) {
                            JSONObject jSONObject3 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                            if (jSONObject3 != null) {
                                tOptJSONObject = jSONObject3.optJSONObject("address");
                            } else {
                                tOptJSONObject = 0;
                            }
                            objectRef.element = tOptJSONObject;
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.eco.sto.ins4.ins10", "doresc", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("get addressReq error ");
                sb2.append(e);
                ALog.e("InstantStoreSchemaCache", StringBuilderCache.release(sb2));
            }
        }
        ALog.i("InstantStoreSchemaCache", "session addressReq is " + objectRef.element);
        ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.0aCR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str4;
                long jLJFF;
                long jLJFF2;
                long jLongValue;
                Observable<C320120CZz> observableFetchStoreSchema;
                Observable<C320120CZz> observableSubscribeOn;
                Observable<C320120CZz> observableObserveOn;
                JSONObject jSONObjectOptJSONObject;
                ConcurrentHashMap<String, C930030aCU> concurrentHashMap = C929980aCP.LIZ;
                C930030aCU c930030aCU = concurrentHashMap.get(str3);
                if (c930030aCU != null) {
                    c930030aCU.LIZIZ = 3;
                }
                String str5 = str;
                int iOptInt = 0;
                if (((str5 == null || str5.length() == 0) && ((str4 = str2) == null || str4.length() == 0)) || objectRef.element == null) {
                    return;
                }
                C930030aCU c930030aCU2 = concurrentHashMap.get(str3);
                if (c930030aCU2 != null) {
                    c930030aCU2.LIZIZ = 0;
                }
                String strOptString2 = null;
                C930010aCS c930010aCS = new C930010aCS(0, "", "");
                try {
                    Ref.ObjectRef<JSONObject> objectRef2 = objectRef;
                    JSONObject jSONObject4 = objectRef2.element;
                    if (jSONObject4 != null) {
                        iOptInt = jSONObject4.optInt("address_type", 0);
                    }
                    c930010aCS.LIZJ(iOptInt);
                    JSONObject jSONObject5 = objectRef2.element;
                    String strOptString3 = null;
                    if (jSONObject5 != null && (jSONObjectOptJSONObject = jSONObject5.optJSONObject(MiPushMessage.KEY_EXTRA)) != null) {
                        strOptString2 = jSONObjectOptJSONObject.optString("strategy", "");
                    }
                    c930010aCS.LIZIZ(strOptString2);
                    JSONObject jSONObject6 = objectRef2.element;
                    if (jSONObject6 != null) {
                        strOptString3 = jSONObject6.optString("id", "");
                    }
                    c930010aCS.LIZ(strOptString3);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.eco.sto.ins4.InstantStoreSchemaCache$doRequestSchema$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("build addressStruct error  ");
                    sb3.append(e2);
                    ALog.e("InstantStoreSchemaCache", StringBuilderCache.release(sb3));
                }
                String str6 = str2;
                if (str6 != null) {
                    jLJFF = DataTransferHelperKt.LJFF(str6);
                } else {
                    jLJFF = 0;
                }
                String str7 = str;
                if (str7 != null) {
                    jLJFF2 = DataTransferHelperKt.LJFF(str7);
                } else {
                    jLJFF2 = 0;
                }
                long jLJFF3 = DataTransferHelperKt.LJFF(str3);
                Long l2 = l;
                if (l2 != null) {
                    jLongValue = l2.longValue();
                } else {
                    jLongValue = 0;
                }
                C930050aCW c930050aCW = new C930050aCW(jLJFF, jLJFF2, c930010aCS, jLJFF3, jLongValue);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("doRequestSchemaByAddress fetchStoreSchema req = ");
                sb4.append(c930050aCW);
                ALog.i("InstantStoreSchemaCache", StringBuilderCache.release(sb4));
                InstantStoreApi.LIZ.getClass();
                InstantStoreApi instantStoreApi = C930020aCT.LIZIZ;
                if (instantStoreApi != null && (observableFetchStoreSchema = instantStoreApi.fetchStoreSchema(c930050aCW)) != null && (observableSubscribeOn = observableFetchStoreSchema.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                    final String str8 = str3;
                    observableObserveOn.subscribe(new Observer<C320120CZz>() { // from class: X.0aCQ
                        @Override // io.reactivex.Observer
                        public final void onComplete() {
                            Disposable disposable = C929980aCP.LIZIZ;
                            if (disposable != null && !disposable.isDisposed()) {
                                disposable.dispose();
                            }
                        }

                        @Override // io.reactivex.Observer
                        public final void onSubscribe(Disposable d) {
                            Intrinsics.checkNotNullParameter(d, "d");
                            C929980aCP.LIZIZ = d;
                        }

                        @Override // io.reactivex.Observer
                        public final void onError(Throwable e3) {
                            Intrinsics.checkNotNullParameter(e3, "e");
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("doRequestSchemaByAddress onError: ");
                            sb5.append(e3.getMessage());
                            ALog.e("InstantStoreSchemaCache", StringBuilderCache.release(sb5));
                            Disposable disposable = C929980aCP.LIZIZ;
                            if (disposable != null && !disposable.isDisposed()) {
                                disposable.dispose();
                            }
                            ConcurrentHashMap<String, C930030aCU> concurrentHashMap2 = C929980aCP.LIZ;
                            C930030aCU c930030aCU3 = concurrentHashMap2.get(str8);
                            if (c930030aCU3 != null) {
                                c930030aCU3.LIZIZ = 2;
                            }
                            C930030aCU c930030aCU4 = concurrentHashMap2.get(str8);
                            if (c930030aCU4 != null) {
                                c930030aCU4.LJI = 400;
                            }
                            C930030aCU c930030aCU5 = concurrentHashMap2.get(str8);
                            if (c930030aCU5 != null) {
                                c930030aCU5.LJII = e3.getMessage();
                            }
                        }

                        @Override // io.reactivex.Observer
                        public final void onNext(C320120CZz c320120CZz) {
                            String strLIZ;
                            C930030aCU c930030aCU3;
                            C320120CZz t2 = c320120CZz;
                            Intrinsics.checkNotNullParameter(t2, "t");
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("doRequestSchemaByAddress res = ");
                            sb5.append(t2);
                            ALog.i("InstantStoreSchemaCache", StringBuilderCache.release(sb5));
                            if (t2.LIZJ() == 0) {
                                C320130Ca0 c320130Ca0LIZ = t2.LIZ();
                                String strLIZ2 = null;
                                if (c320130Ca0LIZ != null) {
                                    strLIZ = c320130Ca0LIZ.LIZ();
                                } else {
                                    strLIZ = null;
                                }
                                if (StringExtKt.isNotNullOrEmpty(strLIZ)) {
                                    ConcurrentHashMap<String, C930030aCU> concurrentHashMap2 = C929980aCP.LIZ;
                                    C930030aCU c930030aCU4 = concurrentHashMap2.get(str8);
                                    if (c930030aCU4 != null) {
                                        c930030aCU4.LIZIZ = 1;
                                    }
                                    String str9 = str8;
                                    C320130Ca0 c320130Ca0LIZ2 = t2.LIZ();
                                    if (c320130Ca0LIZ2 != null) {
                                        strLIZ2 = c320130Ca0LIZ2.LIZ();
                                    }
                                    if (str9 != null && str9.length() != 0 && strLIZ2 != null && strLIZ2.length() != 0 && str9 != null && (c930030aCU3 = concurrentHashMap2.get(str9)) != null) {
                                        c930030aCU3.LIZ = strLIZ2;
                                        return;
                                    }
                                    return;
                                }
                                ConcurrentHashMap<String, C930030aCU> concurrentHashMap3 = C929980aCP.LIZ;
                                C930030aCU c930030aCU5 = concurrentHashMap3.get(str8);
                                if (c930030aCU5 != null) {
                                    c930030aCU5.LIZIZ = 2;
                                }
                                C930030aCU c930030aCU6 = concurrentHashMap3.get(str8);
                                if (c930030aCU6 != null) {
                                    c930030aCU6.LJI = -2;
                                }
                                C930030aCU c930030aCU7 = concurrentHashMap3.get(str8);
                                if (c930030aCU7 == null) {
                                    return;
                                }
                                c930030aCU7.LJII = "server return storeUrl is empty";
                                return;
                            }
                            ConcurrentHashMap<String, C930030aCU> concurrentHashMap4 = C929980aCP.LIZ;
                            C930030aCU c930030aCU8 = concurrentHashMap4.get(str8);
                            if (c930030aCU8 != null) {
                                c930030aCU8.LIZIZ = 2;
                            }
                            C930030aCU c930030aCU9 = concurrentHashMap4.get(str8);
                            if (c930030aCU9 != null) {
                                c930030aCU9.LJI = t2.LIZJ();
                            }
                            C930030aCU c930030aCU10 = concurrentHashMap4.get(str8);
                            if (c930030aCU10 == null) {
                                return;
                            }
                            c930030aCU10.LJII = t2.LIZIZ();
                        }
                    });
                }
            }
        });
    }
}
