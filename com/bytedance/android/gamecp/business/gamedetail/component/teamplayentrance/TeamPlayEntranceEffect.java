package com.bytedance.android.gamecp.business.gamedetail.component.teamplayentrance;

import X.C0X5B;
import X.C12BW;
import X.C12CK;
import X.C1631580sS1;
import X.C19604111gC;
import X.C19612611hZ;
import X.C19613911hm;
import X.C19619511ig;
import X.C19634211l3;
import X.C19635911lK;
import X.C19637711lc;
import X.InterfaceC19618211iT;
import Y.AConsumerS126S0100000_39;
import Y.AConsumerS191S0000000_39;
import Y.AFunctionS471S0100000_39;
import android.content.Context;
import com.bytedance.android.gamecp.business.gamedetail.base.AudienceGamePromoteDetailApi;
import com.bytedance.android.gamecp.business.gamedetail.base.ComponentCriteria;
import com.bytedance.android.gamecp.business.patch.GameApkMd5Manager;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.ies.sve_core.Store;
import com.bytedance.ies.sve_core.WidgetEffect;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes35.dex */
public final class TeamPlayEntranceEffect extends WidgetEffect implements C12BW {
    public final /* synthetic */ C0X5B d;
    public final Context e;
    public Disposable f;

    @Override // X.C12BW
    public final void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.d.autoDispose(disposable);
    }

    @Override // com.bytedance.ies.sve_core.WidgetEffect
    public final void LIZJ() {
        this.d.LIZ();
    }

    @Override // X.InterfaceC19675411rh
    public final void LIZ(InterfaceC19618211iT action) {
        boolean z;
        int iIntValue;
        boolean z2;
        String str;
        String str2;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof C19635911lK) {
            if (HostProxy.getHostService().getUserService().isLogin()) {
                HostProxy.getHostService().getHostAction().smartRouterJump(this.e, ((C19635911lK) action).LIZ);
                return;
            }
            Disposable disposableSubscribe = HostProxy.getHostService().getUserService().user().LIZIZ(this.e, new C19604111gC(new C19612611hZ())).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39(this, action, 91), 54), new AConsumerS126S0100000_39((Function1) AFLambdaS378S0000000_20.get$arr$(10), 54));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            autoDispose(disposableSubscribe);
            return;
        }
        if (!(action instanceof C19637711lc)) {
            return;
        }
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
            C0X5B c0x5b = this.d;
            c0x5b.getClass();
            c0x5b.a.remove(disposable);
        }
        Disposable disposable2 = this.f;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        C19619511ig c19619511ig = (C19619511ig) useConstant(C19634211l3.LIZIZ);
        String str3 = c19619511ig.LJJJJLI;
        if (str3.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        Long longOrNull = null;
        if (z && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str3)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        if (c19619511ig.LJIIJJI.length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            str = c19619511ig.LJIIJJI;
        } else {
            String str4 = c19619511ig.LIZLLL;
            if (str4 == null || str4.length() <= 0) {
                str = "";
            } else {
                str = c19619511ig.LIZLLL;
            }
        }
        Lazy lazy = GameApkMd5Manager.LIZ;
        Pair pairLIZLLL = GameApkMd5Manager.LIZLLL(c19619511ig.LIZ, "TeamPlayEntranceEffect.handleRefresh");
        if (pairLIZLLL == null || (str2 = (String) pairLIZLLL.getFirst()) == null) {
            str2 = "";
        }
        c19619511ig.LJJLL = str2;
        AudienceGamePromoteDetailApi audienceGamePromoteDetailApi = (AudienceGamePromoteDetailApi) C12CK.LIZ().LIZIZ(AudienceGamePromoteDetailApi.class);
        String str5 = c19619511ig.LIZ;
        String str6 = c19619511ig.LJ;
        String str7 = c19619511ig.LJIIL;
        if (str7 != null) {
            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str7);
        }
        String str8 = c19619511ig.LIZIZ;
        String str9 = c19619511ig.LJJJJJL;
        String str10 = c19619511ig.LJJJJL;
        String str11 = c19619511ig.LJIJJ;
        int i = c19619511ig.LJIJJLI;
        String str12 = c19619511ig.LJIL;
        Integer num = c19619511ig.LJJII;
        String str13 = c19619511ig.LJJIIZ;
        String str14 = c19619511ig.LJJJ;
        ComponentCriteria componentCriteria = new ComponentCriteria();
        componentCriteria.id = "team_play_entrance";
        componentCriteria.size = 1;
        Observable<R> map = audienceGamePromoteDetailApi.fetchGamePromoteDetail(str5, "live", str, str6, longOrNull, str8, str9, Integer.valueOf(iIntValue), str10, null, null, str11, Integer.valueOf(i), str12, num, componentCriteria, str13, str14, null, null, str2).map(new AFunctionS471S0100000_39((Function1) AFLambdaS377S0000000_19.get$arr$(31), 7));
        AConsumerS191S0000000_39 aConsumerS191S0000000_39 = C19613911hm.LIZ;
        Disposable disposableSubscribe2 = map.compose(new C1631580sS1()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 232), 54), new AConsumerS126S0100000_39((Function1) AFLambdaS369S0000000_15.get$arr$(0), 54));
        this.f = disposableSubscribe2;
        if (disposableSubscribe2 == null) {
            return;
        }
        autoDispose(disposableSubscribe2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeamPlayEntranceEffect(Context context, Store store) {
        super(store);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(store, "store");
        this.d = new C0X5B();
        this.e = context;
    }
}
