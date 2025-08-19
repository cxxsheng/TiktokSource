package X;

import Y.AConsumerS131S0100000_44;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.UploadAuthKeyConfigV2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.UploadConfigV2;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Single;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18pD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21443618pD {
    public static UploadAuthKeyConfigV2 LIZ;

    public static boolean LIZIZ(int i, UploadAuthKeyConfigV2 uploadAuthKeyConfigV2) {
        int i2;
        UploadConfigV2 innerImageConfig;
        UploadConfigV2 publicImageConfig;
        UploadConfigV2 publicFileConfig;
        UploadConfigV2 publicImageConfigV2;
        if (i != 2 && i != 6) {
            i2 = 120000;
        } else {
            i2 = 600000;
        }
        UploadConfigV2[] uploadConfigV2Arr = new UploadConfigV2[4];
        Object next = null;
        if (uploadAuthKeyConfigV2 != null) {
            innerImageConfig = uploadAuthKeyConfigV2.getInnerImageConfig();
        } else {
            innerImageConfig = null;
        }
        uploadConfigV2Arr[0] = innerImageConfig;
        if (uploadAuthKeyConfigV2 != null) {
            publicImageConfig = uploadAuthKeyConfigV2.getPublicImageConfig();
        } else {
            publicImageConfig = null;
        }
        uploadConfigV2Arr[1] = publicImageConfig;
        if (uploadAuthKeyConfigV2 != null) {
            publicFileConfig = uploadAuthKeyConfigV2.getPublicFileConfig();
        } else {
            publicFileConfig = null;
        }
        uploadConfigV2Arr[2] = publicFileConfig;
        if (uploadAuthKeyConfigV2 != null) {
            publicImageConfigV2 = uploadAuthKeyConfigV2.getPublicImageConfigV2();
        } else {
            publicImageConfigV2 = null;
        }
        uploadConfigV2Arr[3] = publicImageConfigV2;
        List listListOfNotNull = CollectionsKt__CollectionsKt.listOfNotNull((Object[]) uploadConfigV2Arr);
        if (listListOfNotNull.size() == 4) {
            Iterator it = listListOfNotNull.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    long j = ((UploadConfigV2) next).expireAt;
                    do {
                        Object next2 = it.next();
                        long j2 = ((UploadConfigV2) next2).expireAt;
                        if (j > j2) {
                            next = next2;
                            j = j2;
                        }
                    } while (it.hasNext());
                }
            }
            UploadConfigV2 uploadConfigV2 = (UploadConfigV2) next;
            if (uploadConfigV2 != null) {
                if (System.currentTimeMillis() + C1745330vPU.LIZ().LIZ() + i2 <= uploadConfigV2.expireAt * 1000) {
                    return false;
                }
                return true;
            }
        }
        return true;
    }

    public static Single LIZ(final int i, int i2, final boolean z) {
        Single singleFirstOrError = Observable.concat(Observable.create(new ObservableOnSubscribe() { // from class: X.0K4E
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<UploadAuthKeyConfigV2> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                if (!z) {
                    if (C21443618pD.LIZ != null && !C21443618pD.LIZIZ(i, C21443618pD.LIZ)) {
                        IMLog.i("BDUploadController", "fetch from local: uploadAuthKeyConfig " + C21443618pD.LIZ);
                        UploadAuthKeyConfigV2 uploadAuthKeyConfigV2 = C21443618pD.LIZ;
                        Intrinsics.checkNotNull(uploadAuthKeyConfigV2);
                        emitter.onNext(uploadAuthKeyConfigV2);
                    } else {
                        String string = C1754050vdY.LJ().LIZ.getString("upload_image_auth_key_v2", null);
                        if (!TextUtils.isEmpty(string)) {
                            try {
                                UploadAuthKeyConfigV2 uploadAuthKeyConfigV22 = (UploadAuthKeyConfigV2) GsonUtil.LJ(UploadAuthKeyConfigV2.class, string);
                                if (uploadAuthKeyConfigV22 != null && !C21443618pD.LIZIZ(i, uploadAuthKeyConfigV22)) {
                                    IMLog.i("BDUploadController", "fetch from local: " + string);
                                    C21443618pD.LIZ = uploadAuthKeyConfigV22;
                                    emitter.onNext(uploadAuthKeyConfigV22);
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.sender.upl.ttu.UploaderAuthProvider$getUploadAuthKeyConfig$localObservable$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                                CrashlyticsWrapper.log("BDUploadControllerUploadAuthKeyConfig local Exception authKey = " + string);
                                CrashlyticsWrapper.logException(e);
                            }
                        }
                    }
                }
                emitter.onComplete();
            }
        }).subscribeOn(ImThreadManager.LIZLLL()), ChatRoomApiUtil.LIZ.getUploadAuthKeyConfigV2().retryWhen(new C2244841Cmt(i2)).subscribeOn(ImThreadManager.LIZLLL()).doAfterNext(new AConsumerS131S0100000_44((Function1) AFLambdaS365S0000000_12.get$arr$(366), 53))).firstOrError();
        Intrinsics.checkNotNullExpressionValue(singleFirstOrError, "firstOrError(...)");
        return singleFirstOrError;
    }
}
