package com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.utils;

import X.AnonymousClass0701;
import X.C07JV;
import X.C0AKA;
import X.C0WW3;
import X.C1637570sbg;
import X.C21244117y8;
import X.C21248617yr;
import X.C268590AXu;
import X.C835040WiZ;
import X.C945080aal;
import X.InterfaceC1163104a2;
import X.InterfaceC1702406ep;
import X.InterfaceC1774330wAG;
import Y.AConsumerS119S0100000_32;
import Y.AFunctionS464S0100000_32;
import Y.AOSubscribeS35S1000000_15;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.data.TemplatePhotoJumpDetail;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class LikeEggHelper {
    public static final TokenCert LIZ = TokenCert.Companion.with("bpea-likeegg_request_permission");
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;
    public static final String LJ;
    public static IImageModel LJFF;
    public static String LJI;
    public static final CompositeDisposable LJII;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("p1-webcast-dycdn.byteimg.com");
        sb.append("/obj/webcast/ttlive_like_egg_prepare_state.webp");
        LIZIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append("p1-webcast-dycdn.byteimg.com");
        sb2.append("/obj/webcast/ttlive_like_egg_state_prepare_to_active.webp");
        LIZJ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("https://");
        sb3.append("p1-webcast-dycdn.byteimg.com");
        sb3.append("/obj/webcast/ttlive_like_egg_active_state.webp");
        LIZLLL = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("https://");
        sb4.append("p1-webcast-dycdn.byteimg.com");
        sb4.append("/obj/webcast/ttlive_like_egg_easter_egg.webp");
        LJ = StringBuilderCache.release(sb4);
        LJFF = (IImageModel) ((FlexModel) C21248617yr.LIZLLL(IImageModel.class));
        LJI = "";
        LJII = new CompositeDisposable();
    }

    public static int LIZ(DataCenter dataCenter) {
        InterfaceC1702406ep<InterfaceC1163104a2> interfaceC1702406epLJJIZ;
        InterfaceC1163104a2 value;
        Rect rectLIZJ;
        C07JV c07jvLJIJI;
        InterfaceC1702406ep<InterfaceC1163104a2> interfaceC1702406epLJJIZ2;
        InterfaceC1163104a2 value2;
        Rect rectLIZ;
        boolean z;
        int i;
        int iLJIIIZ;
        C07JV c07jvLJIJI2 = AnonymousClass0701.LJIJI(dataCenter, null);
        if (c07jvLJIJI2 != null && (interfaceC1702406epLJJIZ = c07jvLJIJI2.LJJIZ()) != null && (value = interfaceC1702406epLJJIZ.getValue()) != null && (rectLIZJ = value.LIZJ()) != null && (c07jvLJIJI = AnonymousClass0701.LJIJI(dataCenter, null)) != null && (interfaceC1702406epLJJIZ2 = c07jvLJIJI.LJJIZ()) != null && (value2 = interfaceC1702406epLJJIZ2.getValue()) != null && (rectLIZ = value2.LIZ()) != null) {
            if (rectLIZJ.height() < rectLIZJ.width()) {
                z = true;
            } else {
                z = false;
            }
            boolean zLIZJ = PadConfigUtils.LIZJ();
            boolean zLJIIL = OrientationUtils.LJIIL();
            if (!zLIZJ) {
                if (z) {
                    i = rectLIZ.bottom;
                    iLJIIIZ = rectLIZJ.bottom;
                    return i - iLJIIIZ;
                }
                return (int) UtilityKotlinExtentionsKt.LJIIIZ(480);
            }
            if (!zLJIIL && z) {
                i = rectLIZ.bottom - rectLIZJ.bottom;
                iLJIIIZ = (int) UtilityKotlinExtentionsKt.LJIIIZ(38);
                return i - iLJIIIZ;
            }
            return (int) UtilityKotlinExtentionsKt.LJIIIZ(480);
        }
        float fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(480);
        return (int) fLJIIIZ;
    }

    public static void LIZJ(final Function0 successAction, final Function0 failAction) {
        List<String> listListOf;
        Intrinsics.checkNotNullParameter(successAction, "successAction");
        Intrinsics.checkNotNullParameter(failAction, "failAction");
        ActivityUtil.LIZ.getClass();
        Activity activityLIZLLL = ActivityUtil.LIZLLL();
        if (Build.VERSION.SDK_INT >= 33) {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf("android.permission.READ_MEDIA_IMAGES");
        } else {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"});
        }
        SettingKey<Boolean> settingKey = C0WW3.LIZ;
        new C21244117y8(activityLIZLLL).LIZ(new InterfaceC1774330wAG() { // from class: X.0rqH
            @Override // X.InterfaceC1774330wAG
            public final void LIZ(String... permissions) {
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                failAction.invoke();
            }

            @Override // X.InterfaceC1774330wAG
            public final void LIZJ(String... permissions) {
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                successAction.invoke();
            }
        }, LIZ, listListOf);
    }

    public static void LIZIZ(String roomId, C268590AXu msg) {
        TemplatePhotoJumpDetail templatePhotoJumpDetail;
        List<TemplatePhotoJumpDetail.TemplateInfo> validTemplates;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (LJI.length() == 0 || !Intrinsics.areEqual(LJI, roomId)) {
            LJI = roomId;
            AnonymousClass0701.LJIIJ().getQrCodeInfo(5, LJI, AFLambdaS380S0000000_22.get$arr$(119));
        }
        for (String str : CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{LJ, LIZIZ, LIZJ, LIZLLL})) {
            IImageModel iImageModel = (IImageModel) ((FlexModel) C21248617yr.LIZLLL(IImageModel.class));
            iImageModel.setUri(str);
            iImageModel.setUrls(CollectionsKt__CollectionsJVMKt.listOf(str));
            LiveImageUtils.LJJII(iImageModel);
        }
        C0AKA c0aka = msg.g;
        if (c0aka != null && (templatePhotoJumpDetail = c0aka.c) != null && (validTemplates = templatePhotoJumpDetail.getValidTemplates()) != null) {
            for (TemplatePhotoJumpDetail.TemplateInfo templateInfo : validTemplates) {
                String str2 = templateInfo.templateId;
                if (str2 != null && str2.length() != 0) {
                    AnonymousClass0701.LJIIJ().preloadTemplateResource(templateInfo.templateId);
                }
                IImageModel iImageModel2 = templateInfo.templatePhoto;
                if (iImageModel2 != null && iImageModel2.isValid()) {
                    LiveImageUtils.LJJII(templateInfo.templatePhoto);
                }
            }
        }
    }

    public static void LJ(Context context, IImageModel imageModel, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageModel, "imageModel");
        Observable<Bitmap> observableLJIIJ = LiveImageUtils.LJIIJ(imageModel);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Observable map = observableLJIIJ.compose(new C945080aal()).map(new AFunctionS464S0100000_32((Function1) AFLambdaS369S0000000_15.get$arr$(139), 41));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        LIZLLL(context, map, dataCenter);
    }

    public static void LJFF(Context context, DataCenter dataCenter, String localPath) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        Observable observableCreate = Observable.create(new AOSubscribeS35S1000000_15(localPath, 1));
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Observable observableCompose = observableCreate.compose(new C945080aal());
        Intrinsics.checkNotNullExpressionValue(observableCompose, "compose(...)");
        LIZLLL(context, observableCompose, dataCenter);
    }

    public static void LIZLLL(Context context, Observable observable, DataCenter dataCenter) {
        boolean z;
        String string;
        IRoom iRoomRoom;
        if (LJI.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(dataCenter, null);
            if (c07jvLJIJI == null || (iRoomRoom = c07jvLJIJI.room()) == null || (string = Long.valueOf(iRoomRoom.getId()).toString()) == null) {
                string = "";
            }
            LJI = string;
        }
        Observable observableOnErrorReturn = Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.utils.LikeEggHelper$saveImage$qrCode$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<IImageModel> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                if (LikeEggHelper.LJFF.isValid()) {
                    emitter.onNext(LikeEggHelper.LJFF);
                    emitter.onComplete();
                } else {
                    AnonymousClass0701.LJIIJ().getQrCodeInfo(5, LikeEggHelper.LJI, new ALambdaS906S0100000_22(emitter, (ObservableEmitter<IImageModel>) 239));
                }
            }
        }).subscribeOn(AndroidSchedulers.mainThread()).observeOn(Schedulers.io()).flatMap(new AFunctionS464S0100000_32((Function1) AFLambdaS355S0000000_3.get$arr$(498), 41)).map(new AFunctionS464S0100000_32((Function1) AFLambdaS369S0000000_15.get$arr$(137), 41)).onErrorReturn(new AFunctionS464S0100000_32((Function1) AFLambdaS380S0000000_22.get$arr$(120), 41));
        Intrinsics.checkNotNullExpressionValue(observableOnErrorReturn, "onErrorReturn(...)");
        Observable observableZip = Observable.zip(observable, observableOnErrorReturn, new BiFunction() { // from class: X.0rqG
            @Override // io.reactivex.functions.BiFunction
            public final Object apply(Object obj, Object obj2) {
                AbstractC1443570nYm image = (AbstractC1443570nYm) obj;
                AbstractC1443570nYm qrCode = (AbstractC1443570nYm) obj2;
                Intrinsics.checkNotNullParameter(image, "image");
                Intrinsics.checkNotNullParameter(qrCode, "qrCode");
                return new C835040WiZ((Bitmap) C1579790r6U.LIZIZ(image), (Bitmap) C1579790r6U.LIZIZ(qrCode));
            }
        });
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableZip.compose(new C945080aal()).onErrorReturnItem(new C835040WiZ(null, null)).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(context, 884), 386)), LJII);
    }
}
