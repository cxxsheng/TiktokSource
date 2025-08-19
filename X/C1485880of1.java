package X;

import X.C1489650ol6;
import Y.AActionS591S0100000_30;
import Y.AConsumerS117S0100000_30;
import Y.AFunctionS463S0100000_30;
import android.net.Uri;
import bytedance.io.BdFile;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.jsbridge.methods.upload.UploadMediaResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.bduploader.BDImageInfo;
import com.ss.bduploader.BDImageUploader;
import com.ss.bduploader.BDImageUploaderListener;
import com.ss.bduploader.BDVideoInfo;
import com.ss.bduploader.BDVideoUploader;
import com.ss.bduploader.BDVideoUploaderListener;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS23S1201000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0of1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1485880of1 extends AbstractC1412640mkt<C1485890of2, UploadMediaResultModel> {
    public final CompositeDisposable a = new CompositeDisposable();

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onDestroy() {
        super.onDestroy();
        this.a.dispose();
    }

    /* JADX WARN: Type inference failed for: r12v5, types: [X.0of5] */
    /* JADX WARN: Type inference failed for: r15v0, types: [X.0of4] */
    /* JADX WARN: Type inference failed for: r17v0, types: [X.0of5] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) throws Throwable {
        final String str;
        String strLIZ;
        String strLIZIZ;
        String strLIZLLL;
        C1485890of2 params = (C1485890of2) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        if (Intrinsics.areEqual(params.LIZJ(), "image") && Intrinsics.areEqual(params.LJFF(), Boolean.TRUE)) {
            C1485900of3 c1485900of3LIZ = params.LIZ();
            final ?? r12 = new Object() { // from class: X.0of5
                public static final /* synthetic */ int LIZ = 0;
            };
            final Boolean boolLIZLLL = params.LIZLLL();
            final List<String> listLIZIZ = params.LIZIZ();
            final CallContext callContext = getCallContext();
            Intrinsics.checkNotNullExpressionValue(callContext, "getCallContext(...)");
            if (c1485900of3LIZ != null) {
                final String strLIZ2 = c1485900of3LIZ.LIZ();
                final String strLIZIZ2 = c1485900of3LIZ.LIZIZ();
                final String strLIZLLL2 = c1485900of3LIZ.LIZLLL();
                final String strLIZJ = c1485900of3LIZ.LIZJ();
                if (listLIZIZ != null && strLIZ2 != null && strLIZIZ2 != null && strLIZLLL2 != null && strLIZJ != null) {
                    final BDImageUploader bDImageUploader = new BDImageUploader();
                    Single singleSubscribeOn = Observable.create(new ObservableOnSubscribe() { // from class: X.18om
                        @Override // io.reactivex.ObservableOnSubscribe
                        public final void subscribe(final ObservableEmitter<Pair<Integer, C1489650ol6>> it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            bDImageUploader.setFilePath(listLIZIZ.size(), (String[]) listLIZIZ.toArray(new String[0]));
                            bDImageUploader.setTopAccessKey(strLIZ2);
                            bDImageUploader.setTopSecretKey(strLIZIZ2);
                            bDImageUploader.setTopSessionToken(strLIZLLL2);
                            bDImageUploader.setSpaceName(strLIZJ);
                            BDImageUploader bDImageUploader2 = bDImageUploader;
                            C21441218op c21441218op = new SSettingKey<C21441118oo>() { // from class: X.18op
                                {
                                    new C21441118oo();
                                    new C21441118oo();
                                }
                            };
                            bDImageUploader2.setUploadDomain(c21441218op.getValue().LIZ());
                            bDImageUploader.setSliceSize(c21441218op.getValue().LIZIZ());
                            bDImageUploader.setMaxConcurrentFileNum(listLIZIZ.size());
                            TreeMap<String, Object> treeMap = new TreeMap<>();
                            treeMap.put("policy-set", "check,thumb,medium,large");
                            bDImageUploader.setPolicyParams(treeMap);
                            bDImageUploader.setObjectType("image");
                            if (Intrinsics.areEqual(boolLIZLLL, Boolean.TRUE)) {
                                bDImageUploader.setConfig(new TreeMap<>(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("copies", "both"))));
                                bDImageUploader.setProcessActionType(1);
                            }
                            final BDImageUploader bDImageUploader3 = bDImageUploader;
                            C1485920of5 c1485920of5 = r12;
                            final int size = listLIZIZ.size();
                            final CallContext callContext2 = callContext;
                            c1485920of5.getClass();
                            bDImageUploader3.setListener(new BDImageUploaderListener() { // from class: X.18ok
                                public final Map<Integer, Long> LIZ = new LinkedHashMap();

                                @Override // com.ss.bduploader.BDImageUploaderListener
                                public final void onLog(int i, int i2, String str2) {
                                }

                                @Override // com.ss.bduploader.BDImageUploaderListener
                                public final int imageUploadCheckNetState(int i, int i2) {
                                    return DownloadUtils.isNetworkConnected(C1621630sBy.LJI()) ? 1 : 0;
                                }

                                @Override // com.ss.bduploader.BDImageUploaderListener
                                public final void onNotify(int i, long j, BDImageInfo bDImageInfo) throws JSONException {
                                    Long lValueOf;
                                    if (i != 0) {
                                        if (i != 1) {
                                            String str2 = null;
                                            if (i != 2) {
                                                if (i != 6) {
                                                    if (i == 7) {
                                                        bDImageUploader3.close();
                                                        ObservableEmitter<Pair<Integer, C1489650ol6>> observableEmitter = it;
                                                        StringBuilder sb = StringBuilderCache.get();
                                                        sb.append("single upload fail ");
                                                        if (bDImageInfo != null) {
                                                            str2 = bDImageInfo.mErrorMsg;
                                                        }
                                                        sb.append(str2);
                                                        observableEmitter.onError(new Throwable(StringBuilderCache.release(sb)));
                                                        return;
                                                    }
                                                    return;
                                                }
                                                if (bDImageInfo == null) {
                                                    it.onError(new Throwable("Complete with empty result"));
                                                    return;
                                                } else {
                                                    it.onNext(TuplesKt.to(Integer.valueOf(bDImageInfo.mFileIndex), new Object(bDImageInfo.mImageTosKey, bDImageInfo.mEncryptionMeta) { // from class: X.0ol6

                                                        @SerializedName("originUri")
                                                        public final String LIZ;

                                                        @SerializedName("encryptionMeta")
                                                        public final String LIZIZ;

                                                        public final boolean equals(Object obj2) {
                                                            if (this == obj2) {
                                                                return true;
                                                            }
                                                            if (!(obj2 instanceof C1489650ol6)) {
                                                                return false;
                                                            }
                                                            C1489650ol6 c1489650ol6 = (C1489650ol6) obj2;
                                                            return Intrinsics.areEqual(this.LIZ, c1489650ol6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1489650ol6.LIZIZ);
                                                        }

                                                        public final int hashCode() {
                                                            String str3 = this.LIZ;
                                                            int iHashCode = (str3 == null ? 0 : str3.hashCode()) * 31;
                                                            String str4 = this.LIZIZ;
                                                            return iHashCode + (str4 != null ? str4.hashCode() : 0);
                                                        }

                                                        public final String toString() {
                                                            StringBuilder sb2 = StringBuilderCache.get();
                                                            sb2.append("ImageUploadResponseV2(uri=");
                                                            sb2.append(this.LIZ);
                                                            sb2.append(", encryptionMeta=");
                                                            sb2.append(this.LIZIZ);
                                                            sb2.append(')');
                                                            return StringBuilderCache.release(sb2);
                                                        }

                                                        {
                                                            this.LIZ = str;
                                                            this.LIZIZ = str;
                                                        }
                                                    }));
                                                    return;
                                                }
                                            }
                                            bDImageUploader3.close();
                                            ObservableEmitter<Pair<Integer, C1489650ol6>> observableEmitter2 = it;
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("BDUpload failed,");
                                            if (bDImageInfo != null) {
                                                lValueOf = Long.valueOf(bDImageInfo.mErrorCode);
                                            } else {
                                                lValueOf = null;
                                            }
                                            sb2.append(lValueOf);
                                            sb2.append(", ");
                                            if (bDImageInfo != null) {
                                                str2 = bDImageInfo.mErrorMsg;
                                            }
                                            sb2.append(str2);
                                            observableEmitter2.onError(new Throwable(StringBuilderCache.release(sb2)));
                                            return;
                                        }
                                        if (bDImageInfo == null) {
                                            return;
                                        }
                                        this.LIZ.put(Integer.valueOf(bDImageInfo.mFileIndex), Long.valueOf(bDImageInfo.mProgress));
                                        CallContext callContext3 = callContext2;
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put("progress", (int) ((CollectionsKt___CollectionsKt.sumOfLong(((LinkedHashMap) this.LIZ).values()) / (size * 100)) * 100));
                                        callContext3.sendJsEvent("subscribe.upload.progress", jSONObject);
                                        return;
                                    }
                                    bDImageUploader3.close();
                                    it.onComplete();
                                }
                            });
                            bDImageUploader.start();
                        }
                    }).doOnDispose(new AActionS591S0100000_30(bDImageUploader, 26)).toList().map(new AFunctionS463S0100000_30(new Function1<List<Pair<? extends Integer, ? extends C1489650ol6>>, List<? extends C1489650ol6>>() { // from class: com.bytedance.android.livesdk.jsbridge.methods.upload.UploadHelperV2$uploadImages$observable$3
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ List<? extends C1489650ol6> invoke(List<Pair<? extends Integer, ? extends C1489650ol6>> list) {
                            List<Pair<? extends Integer, ? extends C1489650ol6>> it = list;
                            Intrinsics.checkNotNullParameter(it, "it");
                            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(it, new Comparator() { // from class: X.02BA
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // java.util.Comparator
                                public final int compare(T t2, T t3) {
                                    return ComparisonsKt__ComparisonsKt.compareValues((Integer) ((Pair) t2).getFirst(), (Integer) ((Pair) t3).getFirst());
                                }
                            });
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
                            Iterator it2 = listSortedWith.iterator();
                            while (it2.hasNext()) {
                                arrayList.add(((Pair) it2.next()).getSecond());
                            }
                            return arrayList;
                        }
                    }, 47)).subscribeOn(Schedulers.io());
                    Intrinsics.checkNotNullExpressionValue(singleSubscribeOn, "subscribeOn(...)");
                    RxUtilKt.LIZIZ(RxUtilKt.LJFF(singleSubscribeOn).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS936S0100000_52(this, 72), 529), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1151), 529)), this.a);
                    return;
                }
                throw new Throwable("some params is empty");
            }
            throw new Throwable("imageAuthInfo null");
        }
        final String strLIZJ2 = null;
        if (Intrinsics.areEqual(params.LIZJ(), UGCMonitor.TYPE_VIDEO) && Intrinsics.areEqual(params.LJFF(), Boolean.TRUE)) {
            C1485900of3 c1485900of3LIZ2 = params.LIZ();
            final ?? r17 = new Object() { // from class: X.0of5
                public static final /* synthetic */ int LIZ = 0;
            };
            final Boolean boolLIZLLL2 = params.LIZLLL();
            List<String> listLIZIZ2 = params.LIZIZ();
            if (listLIZIZ2 != null) {
                strLIZJ2 = listLIZIZ2.get(0);
            }
            final CallContext callContext2 = getCallContext();
            Intrinsics.checkNotNullExpressionValue(callContext2, "getCallContext(...)");
            if (c1485900of3LIZ2 != null) {
                final String strLIZ3 = c1485900of3LIZ2.LIZ();
                final String strLIZIZ3 = c1485900of3LIZ2.LIZIZ();
                final String strLIZLLL3 = c1485900of3LIZ2.LIZLLL();
                final String strLIZJ3 = c1485900of3LIZ2.LIZJ();
                if (strLIZJ2 != null && strLIZ3 != null && strLIZIZ3 != null && strLIZLLL3 != null && strLIZJ3 != null) {
                    final BDVideoUploader bDVideoUploader = new BDVideoUploader();
                    Single singleDoOnDispose = Single.create(new SingleOnSubscribe() { // from class: X.18oQ
                        @Override // io.reactivex.SingleOnSubscribe
                        public final void subscribe(final SingleEmitter<C1489660ol7> it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            String strLIZLLL4 = C1480860oWv.LIZLLL(C1621630sBy.LJI(), Uri.parse(strLIZJ2));
                            long length = new BdFile(strLIZLLL4).length();
                            BDVideoUploader bDVideoUploader2 = bDVideoUploader;
                            Uri uri = Uri.parse(strLIZLLL4);
                            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                            bDVideoUploader2.setMediaDataReader(new C530690Kkq(uri, length));
                            bDVideoUploader.setTopAccessKey(strLIZ3);
                            bDVideoUploader.setTopSecretKey(strLIZIZ3);
                            bDVideoUploader.setTopSessionToken(strLIZLLL3);
                            bDVideoUploader.setSpaceName(strLIZJ3);
                            BDVideoUploader bDVideoUploader3 = bDVideoUploader;
                            C21438618oP c21438618oP = C21438618oP.LIZ;
                            bDVideoUploader3.setUploadDomain(c21438618oP.getValue().LIZ());
                            bDVideoUploader.setSliceSize(c21438618oP.getValue().LIZIZ());
                            if (Intrinsics.areEqual(boolLIZLLL2, Boolean.TRUE)) {
                                bDVideoUploader.setConfig(new TreeMap<>(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("copies", "both"))));
                                bDVideoUploader.setProcessActionType(1);
                            }
                            final BDVideoUploader bDVideoUploader4 = bDVideoUploader;
                            C1485920of5 c1485920of5 = r17;
                            final CallContext callContext3 = callContext2;
                            c1485920of5.getClass();
                            bDVideoUploader4.setListener(new BDVideoUploaderListener() { // from class: X.18oT
                                @Override // com.ss.bduploader.BDVideoUploaderListener
                                public final String getStringFromExtern(int i) {
                                    return null;
                                }

                                @Override // com.ss.bduploader.BDVideoUploaderListener
                                public final void onLog(int i, int i2, String str2) {
                                }

                                @Override // com.ss.bduploader.BDVideoUploaderListener
                                public final int videoUploadCheckNetState(int i, int i2) {
                                    return i;
                                }

                                @Override // com.ss.bduploader.BDVideoUploaderListener
                                public final void onUploadVideoStage(int i, long j) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("stage: ");
                                    sb.append(i);
                                    sb.append(", timestamp: ");
                                    sb.append(j);
                                    ALogger.d("UploadHelperV2", StringBuilderCache.release(sb));
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // com.ss.bduploader.BDVideoUploaderListener
                                public final void onNotify(int i, long j, BDVideoInfo bDVideoInfo) throws JSONException {
                                    Long lValueOf;
                                    if (i != 0) {
                                        Long lValueOf2 = null;
                                        String str2 = null;
                                        if (i != 1) {
                                            if (i == 2) {
                                                bDVideoUploader4.close();
                                                SingleEmitter<C1489660ol7> singleEmitter = it;
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("BDUpload failed,");
                                                if (bDVideoInfo != null) {
                                                    lValueOf = Long.valueOf(bDVideoInfo.mErrorCode);
                                                } else {
                                                    lValueOf = null;
                                                }
                                                sb.append(lValueOf);
                                                sb.append(", ");
                                                if (bDVideoInfo != null) {
                                                    str2 = bDVideoInfo.mErrorMsg;
                                                }
                                                sb.append(str2);
                                                singleEmitter.onError(new Throwable(StringBuilderCache.release(sb)));
                                                return;
                                            }
                                            return;
                                        }
                                        CallContext callContext4 = callContext3;
                                        JSONObject jSONObject = new JSONObject();
                                        if (bDVideoInfo != null) {
                                            lValueOf2 = Long.valueOf(bDVideoInfo.mProgress);
                                        }
                                        jSONObject.put("progress", lValueOf2);
                                        callContext4.sendJsEvent("subscribe.upload.progress", jSONObject);
                                        return;
                                    }
                                    if (bDVideoInfo == null) {
                                        bDVideoUploader4.close();
                                        it.onError(new Throwable("Complete with empty result"));
                                    } else {
                                        it.onSuccess(new Object(bDVideoInfo.mVideoId, bDVideoInfo.mVideoMediaInfo, bDVideoInfo.mEncryptionMeta) { // from class: X.0ol7

                                            @SerializedName("originVid")
                                            public final String LIZ;

                                            @SerializedName("videoInfo")
                                            public final String LIZIZ;

                                            @SerializedName("encryptionMeta")
                                            public final String LIZJ;

                                            public final boolean equals(Object obj2) {
                                                if (this == obj2) {
                                                    return true;
                                                }
                                                if (!(obj2 instanceof C1489660ol7)) {
                                                    return false;
                                                }
                                                C1489660ol7 c1489660ol7 = (C1489660ol7) obj2;
                                                return Intrinsics.areEqual(this.LIZ, c1489660ol7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1489660ol7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1489660ol7.LIZJ);
                                            }

                                            public final int hashCode() {
                                                String str3 = this.LIZ;
                                                int iHashCode = (str3 == null ? 0 : str3.hashCode()) * 31;
                                                String str4 = this.LIZIZ;
                                                int iHashCode2 = (iHashCode + (str4 == null ? 0 : str4.hashCode())) * 31;
                                                String str5 = this.LIZJ;
                                                return iHashCode2 + (str5 != null ? str5.hashCode() : 0);
                                            }

                                            public final String toString() {
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("VideoUploadResponseV2(videoId=");
                                                sb2.append(this.LIZ);
                                                sb2.append(", videoInfo=");
                                                sb2.append(this.LIZIZ);
                                                sb2.append(", encryptionMeta=");
                                                sb2.append(this.LIZJ);
                                                sb2.append(')');
                                                return StringBuilderCache.release(sb2);
                                            }

                                            {
                                                this.LIZ = str;
                                                this.LIZIZ = str;
                                                this.LIZJ = str;
                                            }
                                        });
                                        bDVideoUploader4.close();
                                    }
                                }
                            });
                            bDVideoUploader.start();
                        }
                    }).doOnDispose(new AActionS591S0100000_30(bDVideoUploader, 27));
                    Intrinsics.checkNotNullExpressionValue(singleDoOnDispose, "doOnDispose(...)");
                    RxUtilKt.LIZIZ(RxUtilKt.LJFF(singleDoOnDispose).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS936S0100000_52(this, 73), 529), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1152), 529)), this.a);
                    return;
                }
                throw new Throwable("some params is empty");
            }
            throw new Throwable("imageAuthInfo null");
        }
        if (Intrinsics.areEqual(params.LIZJ(), UGCMonitor.TYPE_VIDEO)) {
            List<String> listLIZIZ3 = params.LIZIZ();
            if (listLIZIZ3 != null) {
                str = (String) CollectionsKt___CollectionsKt.first((List) listLIZIZ3);
            } else {
                str = null;
            }
            C1485900of3 c1485900of3LIZ3 = params.LIZ();
            if (c1485900of3LIZ3 != null) {
                strLIZ = c1485900of3LIZ3.LIZ();
            } else {
                strLIZ = null;
            }
            C1485900of3 c1485900of3LIZ4 = params.LIZ();
            if (c1485900of3LIZ4 != null) {
                strLIZIZ = c1485900of3LIZ4.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            C1485900of3 c1485900of3LIZ5 = params.LIZ();
            if (c1485900of3LIZ5 != null) {
                strLIZLLL = c1485900of3LIZ5.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            C1485900of3 c1485900of3LIZ6 = params.LIZ();
            if (c1485900of3LIZ6 != null) {
                strLIZJ2 = c1485900of3LIZ6.LIZJ();
            }
            String strLJI = params.LJI();
            if (str != null && strLIZ != null && strLIZIZ != null && strLIZLLL != null && strLIZJ2 != null) {
                final ?? r15 = new Object() { // from class: X.0of4
                };
                final C21438418oN c21438418oN = new C21438418oN(strLIZ, strLIZIZ, strLIZLLL, strLIZJ2, strLJI);
                final CallContext callContext3 = getCallContext();
                Intrinsics.checkNotNullExpressionValue(callContext3, "getCallContext(...)");
                final BDVideoUploader bDVideoUploader2 = new BDVideoUploader();
                Observable observableSubscribeOn = Observable.create(new ObservableOnSubscribe() { // from class: X.18oO
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(final ObservableEmitter<C18HL> it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        String strLIZLLL4 = C1480860oWv.LIZLLL(C1621630sBy.LJI(), Uri.parse(str));
                        long length = new BdFile(strLIZLLL4).length();
                        bDVideoUploader2.setTopAccessKey(c21438418oN.LIZ);
                        bDVideoUploader2.setTopSecretKey(c21438418oN.LIZIZ);
                        bDVideoUploader2.setTopSessionToken(c21438418oN.LIZJ);
                        bDVideoUploader2.setSpaceName(c21438418oN.LIZLLL);
                        BDVideoUploader bDVideoUploader3 = bDVideoUploader2;
                        C21438618oP c21438618oP = C21438618oP.LIZ;
                        bDVideoUploader3.setUploadDomain(c21438618oP.getValue().LIZ());
                        bDVideoUploader2.setSliceSize(c21438618oP.getValue().LIZIZ());
                        bDVideoUploader2.setUserReference(c21438418oN.LJ);
                        BDVideoUploader bDVideoUploader4 = bDVideoUploader2;
                        Uri uri = Uri.parse(strLIZLLL4);
                        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                        bDVideoUploader4.setMediaDataReader(new C530690Kkq(uri, length));
                        final BDVideoUploader bDVideoUploader5 = bDVideoUploader2;
                        C1485910of4 c1485910of4 = r15;
                        final CallContext callContext4 = callContext3;
                        c1485910of4.getClass();
                        bDVideoUploader5.setListener(new BDVideoUploaderListener() { // from class: X.18oS
                            @Override // com.ss.bduploader.BDVideoUploaderListener
                            public final String getStringFromExtern(int i) {
                                return null;
                            }

                            @Override // com.ss.bduploader.BDVideoUploaderListener
                            public final void onLog(int i, int i2, String str2) {
                            }

                            @Override // com.ss.bduploader.BDVideoUploaderListener
                            public final int videoUploadCheckNetState(int i, int i2) {
                                return i;
                            }

                            @Override // com.ss.bduploader.BDVideoUploaderListener
                            public final void onUploadVideoStage(int i, long j) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("stage: ");
                                sb.append(i);
                                sb.append(", timestamp: ");
                                sb.append(j);
                                ALogger.d("UploadHelper", StringBuilderCache.release(sb));
                            }

                            @Override // com.ss.bduploader.BDVideoUploaderListener
                            public final void onNotify(int i, long j, BDVideoInfo bDVideoInfo) throws JSONException {
                                Long lValueOf;
                                if (i != 0) {
                                    Long lValueOf2 = null;
                                    String str2 = null;
                                    if (i != 1) {
                                        if (i == 2) {
                                            bDVideoUploader5.close();
                                            ObservableEmitter<C18HL> observableEmitter = it;
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("BDUpload failed,");
                                            if (bDVideoInfo != null) {
                                                lValueOf = Long.valueOf(bDVideoInfo.mErrorCode);
                                            } else {
                                                lValueOf = null;
                                            }
                                            sb.append(lValueOf);
                                            sb.append(", ");
                                            if (bDVideoInfo != null) {
                                                str2 = bDVideoInfo.mErrorMsg;
                                            }
                                            sb.append(str2);
                                            observableEmitter.onError(new Throwable(StringBuilderCache.release(sb)));
                                            return;
                                        }
                                        return;
                                    }
                                    CallContext callContext5 = callContext4;
                                    JSONObject jSONObject = new JSONObject();
                                    if (bDVideoInfo != null) {
                                        lValueOf2 = Long.valueOf(bDVideoInfo.mProgress);
                                    }
                                    jSONObject.put("progress", lValueOf2);
                                    callContext5.sendJsEvent("subscribe.upload.progress", jSONObject);
                                    return;
                                }
                                if (bDVideoInfo == null) {
                                    bDVideoUploader5.close();
                                    it.onError(new Throwable("Complete with empty result"));
                                    return;
                                }
                                String str3 = bDVideoInfo.mVideoId;
                                String str4 = bDVideoInfo.mCoverUri;
                                String str5 = bDVideoInfo.mVideoMediaInfo;
                                Intrinsics.checkNotNull(str3);
                                it.onNext(new C18HL(str3, str4, str5));
                                bDVideoUploader5.close();
                            }
                        });
                        bDVideoUploader2.start();
                    }
                }).doOnDispose(new AActionS591S0100000_30(bDVideoUploader2, 25)).subscribeOn(Schedulers.io());
                Intrinsics.checkNotNull(observableSubscribeOn);
                RxUtilKt.LIZIZ(RxUtilKt.LJ(observableSubscribeOn).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS936S0100000_52(this, 74), 529), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1153), 529)), this.a);
                return;
            }
            finishWithFailure(new Throwable("some params is empty"));
            return;
        }
        if (Intrinsics.areEqual(params.LIZJ(), "image")) {
            String strLJ = params.LJ();
            final List<String> listLIZIZ4 = params.LIZIZ();
            if (strLJ != null && listLIZIZ4 != null) {
                CallContext callContext4 = getCallContext();
                Intrinsics.checkNotNullExpressionValue(callContext4, "getCallContext(...)");
                Single map = Observable.fromIterable(listLIZIZ4).observeOn(Schedulers.io()).flatMap(new AFunctionS463S0100000_30((Function1) new ALambdaS23S1201000_30(strLJ, new AtomicInteger(0), callContext4, listLIZIZ4.size(), 2), 46), 3).toList().map(new AFunctionS463S0100000_30((Function1) new Function1<List<Pair<? extends String, ? extends ImageModel>>, List<? extends ImageModel>>() { // from class: com.bytedance.android.livesdk.jsbridge.methods.upload.UploadHelper$uploadImages$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ List<? extends ImageModel> invoke(List<Pair<? extends String, ? extends ImageModel>> list) {
                        List<Pair<? extends String, ? extends ImageModel>> pairs = list;
                        Intrinsics.checkNotNullParameter(pairs, "pairs");
                        final List<String> list2 = listLIZIZ4;
                        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(pairs, new Comparator() { // from class: X.02B7
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t2, T t3) {
                                return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(list2.indexOf(((Pair) t2).getFirst())), Integer.valueOf(list2.indexOf(((Pair) t3).getFirst())));
                            }
                        });
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
                        Iterator it = listSortedWith.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((Pair) it.next()).getSecond());
                        }
                        return arrayList;
                    }
                }, 46));
                Intrinsics.checkNotNullExpressionValue(map, "map(...)");
                RxUtilKt.LIZIZ(RxUtilKt.LJFF(map).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS936S0100000_52(this, 75), 529), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1154), 529)), this.a);
                return;
            }
            finishWithFailure(new Throwable("some params is empty"));
            return;
        }
        finishWithFailure(new Throwable("unknown type"));
    }
}
