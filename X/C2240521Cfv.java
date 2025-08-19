package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.service.PrivacyServiceImpl;
import com.ss.android.ugc.aweme.setting.services.ISettingService;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cfv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2240521Cfv {
    public InterfaceC2240611Cg4 LIZ;
    public final List<InterfaceC2240611Cg4> LIZIZ;

    public static String LIZ(BaseNotice baseNotice) {
        if (baseNotice.disableInfo != null) {
            return "mute_strategy_for_general_mute";
        }
        if (C2240661Cg9.LJFF(baseNotice)) {
            return "mute_strategy_follow";
        }
        if (C2240661Cg9.LJIIJ(baseNotice)) {
            return "mute_strategy_for_aweme_notice";
        }
        if (C2240661Cg9.LJI(baseNotice)) {
            return "mute_strategy_for_type_notice";
        }
        if (C2240661Cg9.LJIIJJI(baseNotice)) {
            return "mute_strategy_for_follow_flavor_folder_notice";
        }
        if (C2240661Cg9.LJIIIZ(baseNotice)) {
            return "mute_strategy_for_digg_notice";
        }
        if (!C2240661Cg9.LJIILIIL(baseNotice)) {
            if (C2240661Cg9.LJIILL(baseNotice) && C2240661Cg9.LJIILJJIL()) {
                return "mute_strategy_for_visitor_notice";
            }
            return "mute_strategy_only_delete";
        }
        return "mute_strategy_for_visitor_notice";
    }

    public C2240521Cfv(final FragmentActivity context, final C2241321ChD adapter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(new C2240431Cfm(context, adapter), new C2240491Cfs(context, adapter), new C2240481Cfr(context, adapter), new C2240481Cfr(context, adapter) { // from class: X.1Cfu
            public boolean LJIIIIZZ;

            @Override // X.C2240481Cfr, X.AbstractC2240451Cfo, X.InterfaceC2240611Cg4
            public final String LIZJ() {
                return "mute_strategy_for_digg_notice";
            }

            @Override // X.C2240481Cfr, X.AbstractC2240451Cfo
            public final int LJIIIIZZ() {
                if (this.LJIIIIZZ) {
                    return 1;
                }
                return 4;
            }

            @Override // X.C2240481Cfr, X.AbstractC2240451Cfo
            public final void LJFF(Boolean bool) throws Throwable {
                boolean zBooleanValue;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = true;
                }
                this.LJIIIIZZ = zBooleanValue;
                LJIIL(true);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, adapter);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(adapter, "adapter");
                this.LJIIIIZZ = true;
            }

            @Override // X.C2240481Cfr, X.InterfaceC2240611Cg4
            public final void LIZIZ(BaseNotice baseNotice, List list, boolean z) {
                Integer numValueOf;
                String awemeId = null;
                if (this.LJIIIIZZ) {
                    super.LIZIZ(baseNotice, null, z);
                    return;
                }
                if (baseNotice != null) {
                    numValueOf = Integer.valueOf(baseNotice.getType());
                    awemeId = baseNotice.getAwemeId();
                } else {
                    numValueOf = null;
                }
                for (BaseNotice baseNotice2 : this.LIZIZ.getData()) {
                    int type = baseNotice2.getType();
                    if (numValueOf != null && numValueOf.intValue() == type && awemeId != null && Intrinsics.areEqual(awemeId, baseNotice2.getAwemeId())) {
                        baseNotice2.setItemDisable(z);
                    }
                }
                for (BaseNotice baseNotice3 : this.LIZIZ.LIZLLL()) {
                    int type2 = baseNotice3.getType();
                    if (numValueOf != null && numValueOf.intValue() == type2 && awemeId != null && Intrinsics.areEqual(awemeId, baseNotice3.getAwemeId())) {
                        baseNotice3.setItemDisable(z);
                    }
                }
                this.LIZIZ.notifyDataSetChanged();
            }
        }, new C2240481Cfr(context, adapter) { // from class: X.1Cft
            @Override // X.C2240481Cfr, X.AbstractC2240451Cfo, X.InterfaceC2240611Cg4
            public final String LIZJ() {
                return "mute_strategy_for_follow_flavor_folder_notice";
            }

            @Override // X.C2240481Cfr, X.AbstractC2240451Cfo
            public final int LJIIIIZZ() {
                return 6;
            }

            @Override // X.C2240481Cfr, X.AbstractC2240451Cfo
            public final boolean LJIIJ() {
                BaseNotice baseNotice;
                if (!C2240661Cg9.LJII(this.LIZLLL) || (baseNotice = this.LIZLLL) == null || baseNotice.getType() != 516) {
                    return true;
                }
                return false;
            }

            @Override // X.C2240481Cfr
            public final void LJIIL(boolean z) throws Throwable {
                Integer numValueOf;
                C2122008Cx c2122008Cx = new C2122008Cx(C2240661Cg9.LIZJ(this.LIZLLL), Boolean.valueOf(z));
                BaseNotice baseNotice = this.LIZLLL;
                if (baseNotice != null) {
                    numValueOf = Integer.valueOf(baseNotice.getType());
                } else {
                    numValueOf = null;
                }
                Observable<C20461814vF> observableDispatchAction = C158T.b.dispatchAction(6, GsonUtil.toJson(c2122008Cx), GsonUtil.toJson(new C07Y2(numValueOf, Boolean.valueOf(z))));
                Intrinsics.checkNotNull(observableDispatchAction);
                LJIIJJI(observableDispatchAction);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, adapter);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(adapter, "adapter");
            }

            @Override // X.C2240481Cfr, X.InterfaceC2240611Cg4
            public final void LIZIZ(BaseNotice baseNotice, List list, boolean z) {
                if (baseNotice != null && baseNotice.getType() == 516) {
                    String strLIZJ = C2240661Cg9.LIZJ(baseNotice);
                    for (BaseNotice baseNotice2 : this.LIZIZ.getData()) {
                        if (strLIZJ != null && Intrinsics.areEqual(strLIZJ, C2240661Cg9.LIZJ(baseNotice2))) {
                            baseNotice2.setItemDisable(z);
                        }
                    }
                    for (BaseNotice baseNotice3 : this.LIZIZ.LIZLLL()) {
                        if (strLIZJ != null && Intrinsics.areEqual(strLIZJ, C2240661Cg9.LIZJ(baseNotice3))) {
                            baseNotice3.setItemDisable(z);
                        }
                    }
                    this.LIZIZ.notifyDataSetChanged();
                }
            }
        }, new C2240491Cfs(context, adapter) { // from class: X.1166
            @Override // X.C2240491Cfs, X.AbstractC2240451Cfo, X.InterfaceC2240611Cg4
            public final String LIZJ() {
                return "mute_strategy_for_visitor_notice";
            }

            @Override // X.C2240491Cfs
            public final void LJIIL(final boolean z) throws Throwable {
                Observable<BaseResponse> observableLIZ;
                BaseNotice baseNotice = this.LIZLLL;
                if (baseNotice != null && baseNotice.getType() > 0) {
                    if (!NetworkUtils.isNetworkAvailable(this.LIZ)) {
                        DmtToast.makeNegativeToast(this.LIZ, R.string.network_unavailable).show();
                        return;
                    }
                    final ISettingService iSettingServiceLIZ = SettingServiceImpl.LIZ();
                    AnonymousClass1149 anonymousClass1149LJIILLIIL = PrivacyServiceImpl.LJJII().LJIILLIIL();
                    AnonymousClass1167 anonymousClass1167LJJIFFI = PrivacyServiceImpl.LJJII().LJJIFFI();
                    if (C2240661Cg9.LJIILL(this.LIZLLL)) {
                        observableLIZ = anonymousClass1149LJIILLIIL.LIZIZ(!z);
                    } else {
                        observableLIZ = anonymousClass1167LJJIFFI.LIZ(!z);
                    }
                    Single.fromObservable(observableLIZ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<BaseResponse>() { // from class: X.1Cfx
                        @Override // io.reactivex.SingleObserver
                        public final void onError(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            this.a.LJII.LIZ(e);
                        }

                        @Override // io.reactivex.SingleObserver
                        public final void onSubscribe(Disposable d) {
                            Intrinsics.checkNotNullParameter(d, "d");
                            this.a.LIZIZ.addDisposable(d);
                        }

                        @Override // io.reactivex.SingleObserver
                        public final void onSuccess(BaseResponse response) {
                            Intrinsics.checkNotNullParameter(response, "response");
                            this.a.LJII.success(z);
                            if (C2240661Cg9.LJIILL(this.a.LIZLLL)) {
                                iSettingServiceLIZ.mobPushEvent("view_history_push", !z, "message");
                            } else {
                                if (!C2240661Cg9.LJIILIIL(this.a.LIZLLL)) {
                                    return;
                                }
                                iSettingServiceLIZ.mobPushEvent("profile_visitor_push", !z, "message");
                            }
                        }
                    });
                    return;
                }
                Context context2 = this.LIZ;
                DmtToast.makeNegativeToast(context2, context2.getResources().getString(R.string.__res_0x7f110af3)).show();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, adapter);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(adapter, "adapter");
            }
        }, new AbstractC2240451Cfo(context, adapter) { // from class: X.1Cg0
            public final C2240601Cg3 LJII;

            @Override // X.InterfaceC2240611Cg4
            public final void LIZIZ(BaseNotice baseNotice, List list, boolean z) {
            }

            @Override // X.AbstractC2240451Cfo, X.InterfaceC2240611Cg4
            public final String LIZJ() {
                return "mute_strategy_only_delete";
            }

            @Override // X.AbstractC2240451Cfo
            public final void LJFF(Boolean bool) {
            }

            @Override // X.AbstractC2240451Cfo
            public final void LJI() {
            }

            @Override // X.AbstractC2240451Cfo
            public final int LJIIIIZZ() {
                return -1;
            }

            @Override // X.AbstractC2240451Cfo
            public final boolean LJIIJ() {
                return false;
            }

            @Override // X.AbstractC2240451Cfo
            public final InterfaceC2240471Cfq LJIIIZ() {
                return this.LJII;
            }

            @Override // X.AbstractC2240451Cfo
            public final CharSequence[] LJII() {
                return (CharSequence[]) CollectionsKt__CollectionsKt.mutableListOf(LJ()).toArray(new CharSequence[0]);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Type inference failed for: r0v2, types: [X.1Cg3] */
            {
                super(context, adapter);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(adapter, "adapter");
                this.LJII = new InterfaceC2240471Cfq() { // from class: X.1Cg3
                    @Override // X.InterfaceC2240471Cfq
                    public final void LIZ(Throwable th) {
                    }

                    @Override // X.InterfaceC2240471Cfq
                    public final void success(boolean z) {
                    }
                };
            }
        }, new C194724110d(context, adapter));
    }
}
