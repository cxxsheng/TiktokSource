package com.bytedance.android.livesdk.gift.platform.core.scope.service;

import X.C07VH;
import X.C1486800ogV;
import X.C1645770sou;
import X.C1646450sq0;
import X.C1649330sue;
import X.C1649650svA;
import X.InterfaceC1486810ogW;
import Y.ACListenerS108S0300000_32;
import Y.ACListenerS62S1200000_32;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.gift.model.BizGoods;
import com.bytedance.android.livesdk.gift.model.GiftConfirmInfo;
import com.bytedance.android.livesdk.gift.model.GoodsBizItem;
import com.bytedance.android.livesdk.gift.model.GoodsStruct;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftConfirmService;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashSet;
import java.util.Set;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class GiftConfirmService implements C07VH {
    public final Context a;
    public Dialog b;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ConfirmResult {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ConfirmResult[] $VALUES;
        public static final ConfirmResult CANCEL;
        public static final ConfirmResult CONFIRM;

        public static EnumEntries<ConfirmResult> getEntries() {
            return $ENTRIES;
        }

        public static ConfirmResult[] values() {
            return (ConfirmResult[]) $VALUES.clone();
        }

        static {
            ConfirmResult confirmResult = new ConfirmResult("CONFIRM", 0);
            CONFIRM = confirmResult;
            ConfirmResult confirmResult2 = new ConfirmResult("CANCEL", 1);
            CANCEL = confirmResult2;
            ConfirmResult[] confirmResultArr = {confirmResult, confirmResult2};
            $VALUES = confirmResultArr;
            $ENTRIES = EnumEntriesKt.enumEntries(confirmResultArr);
        }

        public static ConfirmResult valueOf(String str) {
            return (ConfirmResult) Enum.valueOf(ConfirmResult.class, str);
        }

        public ConfirmResult(String str, int i) {
        }
    }

    public GiftConfirmService(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
    }

    public static String LIZIZ(IGift iGift) {
        Long lValueOf;
        BizGoods bizGoods;
        GoodsStruct goodsStruct;
        String currentUserId = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId();
        if (iGift.getBizType() == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(iGift.getId());
            sb.append(currentUserId);
            return StringBuilderCache.release(sb);
        }
        if (iGift.getBizType() == 1) {
            StringBuilder sb2 = StringBuilderCache.get();
            GoodsBizItem goodsBizItem = iGift.getGoodsBizItem();
            if (goodsBizItem != null && (bizGoods = goodsBizItem.getBizGoods()) != null && (goodsStruct = bizGoods.b) != null) {
                lValueOf = Long.valueOf(goodsStruct.getGoodsType());
            } else {
                lValueOf = null;
            }
            sb2.append(lValueOf);
            sb2.append(currentUserId);
            return StringBuilderCache.release(sb2);
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Observable<ConfirmResult> LIZ(final IGift iGift, final C1645770sou giftPanelLogService, final long j, final String giftName, final String uniqueKey) {
        Intrinsics.checkNotNullParameter(giftPanelLogService, "giftPanelLogService");
        Intrinsics.checkNotNullParameter(giftName, "giftName");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        if (iGift != null && iGift.getId() != 0) {
            HashSet hashSet = (HashSet) C1649330sue.LJZI.getValue(null, C1649330sue.LIZ[96]);
            if (iGift.getGiftConfirmInfo() != null) {
                final GiftConfirmInfo giftConfirmInfo = iGift.getGiftConfirmInfo();
                Intrinsics.checkNotNull(giftConfirmInfo);
                String strLIZIZ = LIZIZ(iGift);
                if (giftConfirmInfo.getConfirmType() == 1 && ((Set) C1649650svA.LIZIZ.getValue(null, C1649650svA.LIZ[0])).contains(strLIZIZ)) {
                    Observable<ConfirmResult> observableJust = Observable.just(ConfirmResult.CONFIRM);
                    Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                    return observableJust;
                }
                if (giftConfirmInfo.getConfirmType() == 0) {
                    Observable<ConfirmResult> observableJust2 = Observable.just(ConfirmResult.CONFIRM);
                    Intrinsics.checkNotNullExpressionValue(observableJust2, "just(...)");
                    return observableJust2;
                }
                Observable<ConfirmResult> observableObserveOn = Observable.create(new ObservableOnSubscribe() { // from class: X.0sv8
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(final ObservableEmitter<GiftConfirmService.ConfirmResult> emitter) {
                        Intrinsics.checkNotNullParameter(emitter, "emitter");
                        LiveDialog.Builder builder = new LiveDialog.Builder(this.LIZ.a, 0);
                        builder.LIZ.LIZ = 4;
                        builder.LIZJ(1, giftConfirmInfo.d, new ACListenerS108S0300000_32(giftPanelLogService, iGift, emitter, 0));
                        String str = giftConfirmInfo.e;
                        final C1645770sou c1645770sou = giftPanelLogService;
                        final IGift iGift2 = iGift;
                        final GiftConfirmService giftConfirmService = this.LIZ;
                        builder.LIZJ(0, str, new DialogInterface.OnClickListener() { // from class: X.0sv9
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i) {
                                c1645770sou.LJJJJIZL(2, iGift2.getBizType(), iGift2.getId(), "confirm");
                                GiftConfirmService giftConfirmService2 = giftConfirmService;
                                IGift iGift3 = iGift2;
                                giftConfirmService2.getClass();
                                Preference preference = C1649650svA.LIZIZ;
                                KProperty<?>[] kPropertyArr = C1649650svA.LIZ;
                                Set set = (Set) preference.getValue(null, kPropertyArr[0]);
                                String strLIZIZ2 = GiftConfirmService.LIZIZ(iGift3);
                                if (!set.contains(strLIZIZ2)) {
                                    set.add(strLIZIZ2);
                                    preference.setValue(null, kPropertyArr[0], set);
                                }
                                dialogInterface.dismiss();
                                emitter.onNext(GiftConfirmService.ConfirmResult.CONFIRM);
                            }
                        });
                        GiftConfirmInfo giftConfirmInfo2 = giftConfirmInfo;
                        String str2 = giftConfirmInfo2.b;
                        C297850BfA c297850BfA = builder.LIZ;
                        c297850BfA.LIZJ = str2;
                        c297850BfA.LIZLLL = giftConfirmInfo2.c;
                        c297850BfA.LJIIJJI = false;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(builder.LIZ());
                        giftPanelLogService.LJJJJIZL(1, iGift.getBizType(), iGift.getId(), "");
                    }
                }).subscribeOn(AndroidSchedulers.mainThread()).observeOn(Schedulers.computation());
                Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
                return observableObserveOn;
            }
            if (C1646450sq0.LJIIJ().LIZ() && j > C1646450sq0.LJIIJ().LIZIZ() && !hashSet.contains(uniqueKey)) {
                final HashSet hashSet2 = new HashSet();
                hashSet2.addAll(hashSet);
                Dialog dialog = this.b;
                if (dialog != null && dialog.isShowing()) {
                    Observable<ConfirmResult> observableJust3 = Observable.just(ConfirmResult.CANCEL);
                    Intrinsics.checkNotNullExpressionValue(observableJust3, "just(...)");
                    return observableJust3;
                }
                Observable<ConfirmResult> observableObserveOn2 = Observable.create(new ObservableOnSubscribe() { // from class: X.0sv7
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(final ObservableEmitter<GiftConfirmService.ConfirmResult> emitter) {
                        Intrinsics.checkNotNullParameter(emitter, "emitter");
                        C1649570sv2 c1649570sv2Uv = ((InterfaceC1644390smg) C658270Pl8.LIZ(InterfaceC1644390smg.class)).Uv(6, this.LIZ.a);
                        C2140208Jx c2140208Jx = new C2140208Jx(this.LIZ.a);
                        c2140208Jx.setTitle(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a961, String.valueOf(j), giftName));
                        c2140208Jx.setSubTitle(C1621630sBy.LJJIII(R.string.__res_0x7f11a960));
                        GiftConfirmService giftConfirmService = this.LIZ;
                        c1649570sv2Uv.LIZLLL(c2140208Jx);
                        c1649570sv2Uv.LIZ(0, R.string.__res_0x7f11a95f, new ACListenerS62S1200000_32(emitter, hashSet2, uniqueKey, 1));
                        c1649570sv2Uv.LIZ(1, R.string.__res_0x7f11a95e, new DialogInterface.OnClickListener() { // from class: X.0svB
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i) {
                                dialogInterface.dismiss();
                                emitter.onNext(GiftConfirmService.ConfirmResult.CANCEL);
                            }
                        });
                        c1649570sv2Uv.LJI(new DialogInterface.OnDismissListener() { // from class: X.0svC
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                            }
                        });
                        giftConfirmService.b = c1649570sv2Uv.LJIIIZ();
                    }
                }).subscribeOn(AndroidSchedulers.mainThread()).observeOn(Schedulers.computation());
                Intrinsics.checkNotNullExpressionValue(observableObserveOn2, "observeOn(...)");
                return observableObserveOn2;
            }
            Observable<ConfirmResult> observableJust4 = Observable.just(ConfirmResult.CONFIRM);
            Intrinsics.checkNotNullExpressionValue(observableJust4, "just(...)");
            return observableJust4;
        }
        Observable<ConfirmResult> observableJust5 = Observable.just(ConfirmResult.CONFIRM);
        Intrinsics.checkNotNullExpressionValue(observableJust5, "just(...)");
        return observableJust5;
    }
}
