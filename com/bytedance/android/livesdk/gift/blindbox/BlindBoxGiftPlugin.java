package com.bytedance.android.livesdk.gift.blindbox;

import X.AbstractC1642130sj2;
import X.C0AYD;
import X.C1641230sha;
import X.C1641250shc;
import X.C1642080six;
import X.C1642230sjC;
import X.C1644440sml;
import X.C1644670sn8;
import X.C1645690som;
import X.C1645720sop;
import X.C21223317um;
import X.InterfaceC1616790s4A;
import Y.AConsumerS119S0100000_32;
import android.animation.ObjectAnimator;
import android.content.Context;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftBuffInfo;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.model.IGiftResultData;
import com.bytedance.android.livesdk.gift.model.ISendGiftResult;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.ALambdaS969S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class BlindBoxGiftPlugin extends AbstractC1642130sj2 {
    public final PublishSubject<Boolean> e;
    public Long f;
    public final CompositeDisposable g;
    public List<Long> h;
    public C1641250shc i;
    public boolean j;

    @Override // X.AbstractC1642130sj2, X.InterfaceC1648860stt
    public final boolean LJII(AbsPanel<?> absPanel, int i, int i2, IBaseUser toUser, boolean z, List<? extends IBaseUser> list, C1644440sml showInfo, C1645690som c1645690som, C1645690som c1645690som2, IGiftBuffInfo iGiftBuffInfo, DIYGiftCardInfo dIYGiftCardInfo, String str, int i3, String str2, C1645720sop c1645720sop) {
        Intrinsics.checkNotNullParameter(toUser, "toUser");
        Intrinsics.checkNotNullParameter(showInfo, "showInfo");
        return false;
    }

    @Override // X.AbstractC1642130sj2, X.InterfaceC1648860stt
    public final void LJIILJJIL() {
        this.i = null;
        this.g.clear();
        super.LJIILJJIL();
    }

    @Override // X.AbstractC1642130sj2, X.InterfaceC1642450sjY
    public final void onDestroy() {
        super.onDestroy();
        this.i = null;
        this.g.clear();
    }

    @Override // X.AbstractC1642130sj2, X.InterfaceC1642450sjY
    public final C1642230sjC<Pair<Boolean, Boolean>> LJIIJJI() {
        return new C1642230sjC<>(RxUtilKt.LIZLLL(this.e), new ALambdaS969S0100000_32(this, 15));
    }

    public final C1641250shc LJJ() {
        Context context = getContext();
        if (this.i == null && context != null) {
            this.i = new C1641250shc(context, this.c);
        }
        return this.i;
    }

    @Override // X.AbstractC1642130sj2, X.InterfaceC1648860stt
    public final void LJIJ() {
        Disposable disposableSubscribe = Observable.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 275), 180));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.g.add(disposableSubscribe);
    }

    @Override // X.AbstractC1642130sj2, X.InterfaceC1642450sjY
    public final void LJIIZILJ(IGiftPage page) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(page, "page");
        if (page.getPageType() == 1) {
            List<IGift> gifts = page.getGifts();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = gifts.iterator();
            while (it.hasNext()) {
                IGift iGiftLIZ = C1642080six.LIZ((IGift) it.next());
                if (iGiftLIZ != null && (lValueOf = Long.valueOf(iGiftLIZ.getId())) != null) {
                    arrayList.add(lValueOf);
                }
            }
            this.h = arrayList;
        }
    }

    @Override // X.AbstractC1642130sj2, X.InterfaceC1648860stt
    public final void LJIILL(AbsPanel absPanel) {
        C1641250shc c1641250shcLJJ;
        if (this.j) {
            this.j = false;
            if (C1642080six.LIZIZ(absPanel) != null && (c1641250shcLJJ = LJJ()) != null) {
                float[] fArr = {0.0f, 20.0f, -20.0f, 12.0f, -8.0f, 3.0f, 0.0f};
                ObjectAnimator objectAnimator = c1641250shcLJJ.LJIIIZ;
                if (objectAnimator != null) {
                    objectAnimator.cancel();
                }
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c1641250shcLJJ.LJIIIIZZ, "rotation", Arrays.copyOf(fArr, 7));
                objectAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
                objectAnimatorOfFloat.setDuration(840L);
                objectAnimatorOfFloat.start();
                c1641250shcLJJ.LJIIIZ = objectAnimatorOfFloat;
            }
        }
        super.LJIILL(absPanel);
    }

    @Override // X.AbstractC1642130sj2, X.InterfaceC1648860stt
    public final void LJIIJ(ISendGiftResult result) {
        C0AYD c0ayd;
        String strJoinToString$default;
        GiftContext giftContextLIZIZ;
        InterfaceC1616790s4A interfaceC1616790s4A;
        Sequence sequenceAsSequence;
        Sequence sequenceMapNotNull;
        Intrinsics.checkNotNullParameter(result, "result");
        List<IGiftResultData> gifts = result.getGifts();
        if (gifts != null && (sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence(gifts)) != null && (sequenceMapNotNull = SequencesKt___SequencesKt.mapNotNull(sequenceAsSequence, AFLambdaS390S0000000_32.get$arr$(BuildConfig.VERSION_CODE))) != null) {
            c0ayd = (C0AYD) SequencesKt___SequencesKt.firstOrNull(sequenceMapNotNull);
        } else {
            c0ayd = null;
        }
        IGift iGiftLJIIIIZZ = GiftManagerKt.LJIIIIZZ(result.getGiftId(), null);
        if ((iGiftLJIIIIZZ instanceof IGift) && iGiftLJIIIIZZ != null && C1642080six.LIZ(iGiftLJIIIIZZ) != null) {
            if (c0ayd != null && (giftContextLIZIZ = C1644670sn8.LIZIZ()) != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) giftContextLIZIZ.g.LIZ(giftContextLIZIZ, GiftContext.p2[5])) != null) {
                interfaceC1616790s4A.LIZ(TuplesKt.to(Long.valueOf(result.getGiftId()), c0ayd));
            }
            JSONObject jSONObject = new JSONObject();
            C1641230sha.LJFF(jSONObject, "gift_id", String.valueOf(result.getGiftId()));
            List<IGiftResultData> gifts2 = result.getGifts();
            if (gifts2 == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(gifts2, null, null, null, 0, null, AFLambdaS390S0000000_32.get$arr$(122), 31, null)) == null) {
                strJoinToString$default = "";
            }
            C1641230sha.LJFF(jSONObject, "gift_banner", strJoinToString$default);
            C1641230sha.LJ("ttlive_blind_box_gift_send_success", 0, jSONObject);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ttlive_blind_box_gift_send_success");
            sb.append(' ');
            sb.append(jSONObject);
            C21223317um.LIZ("ttlive_blind_box", StringBuilderCache.release(sb));
        }
        long giftId = result.getGiftId();
        Long l = this.f;
        if (l != null && giftId == l.longValue() && c0ayd != null) {
            if (c0ayd.f) {
                this.j = true;
            }
            C1641250shc c1641250shcLJJ = LJJ();
            if (c1641250shcLJJ != null) {
                c1641250shcLJJ.LJI(c0ayd);
                c1641250shcLJJ.LJIIJ = Long.valueOf(result.getGiftId());
            }
        }
        super.LJIIJ(result);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlindBoxGiftPlugin(Context context, DataCenter dataCenter) {
        super(context, dataCenter);
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(context, "context");
        PublishSubject<Boolean> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.e = publishSubjectCreate;
        this.g = new CompositeDisposable();
        this.h = CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.AbstractC1642130sj2, X.InterfaceC1648860stt
    public final boolean LJIIIIZZ(AbsPanel<?> absPanel, SelectedStatus selectedStatus, Integer num) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(selectedStatus, "selectedStatus");
        IGift iGiftLIZIZ = C1642080six.LIZIZ(absPanel);
        if (iGiftLIZIZ != null) {
            lValueOf = Long.valueOf(iGiftLIZIZ.getId());
        } else {
            lValueOf = null;
        }
        this.f = lValueOf;
        if (iGiftLIZIZ != null) {
            C0AYD giftBanner = iGiftLIZIZ.getGiftBanner();
            C1641250shc c1641250shcLJJ = LJJ();
            if (c1641250shcLJJ != null) {
                c1641250shcLJJ.LJI(giftBanner);
                c1641250shcLJJ.LJIIJ = this.f;
            }
            this.e.onNext(Boolean.TRUE);
            JSONObject jSONObject = new JSONObject();
            C1641230sha.LJFF(jSONObject, "gift_ids", String.valueOf(iGiftLIZIZ.getId()));
            C1641230sha.LJ("ttlive_blind_box_gift_select", 0, jSONObject);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ttlive_blind_box_gift_select");
            sb.append(' ');
            sb.append(jSONObject);
            C21223317um.LIZ("ttlive_blind_box", StringBuilderCache.release(sb));
        } else {
            this.e.onNext(Boolean.FALSE);
        }
        this.j = false;
        return false;
    }

    @Override // X.AbstractC1642130sj2, X.InterfaceC1648860stt
    public final boolean LJIIIZ(AbsPanel<?> absPanel, int i, int i2, IBaseUser toUser, boolean z, List<? extends IBaseUser> list, boolean z2, C1644440sml showInfo, C1645690som c1645690som, C1645690som c1645690som2, IGiftBuffInfo iGiftBuffInfo, DIYGiftCardInfo dIYGiftCardInfo, String str, String str2, C1645720sop c1645720sop) {
        Intrinsics.checkNotNullParameter(toUser, "toUser");
        Intrinsics.checkNotNullParameter(showInfo, "showInfo");
        IGift iGiftLIZIZ = C1642080six.LIZIZ(absPanel);
        if (iGiftLIZIZ != null) {
            C1641230sha.LIZLLL(iGiftLIZIZ);
            return false;
        }
        return false;
    }
}
