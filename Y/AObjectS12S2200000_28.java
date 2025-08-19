package Y;

import X.C1146530fpg;
import X.C1345010kzo;
import X.C1345970l1M;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.detail.api.DetailApi;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.mvtheme.cutsame.CutSameParams;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes22.dex */
public class AObjectS12S2200000_28 implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$1(AObjectS12S2200000_28 aObjectS12S2200000_28, Object obj) {
        final C1345010kzo c1345010kzo = (C1345010kzo) aObjectS12S2200000_28.l2;
        String str = aObjectS12S2200000_28.s0;
        final Bundle bundle = (Bundle) aObjectS12S2200000_28.l3;
        final String str2 = aObjectS12S2200000_28.s1;
        c1345010kzo.getClass();
        ((IExternalService) obj).asyncService(str, new IExternalService.ServiceLoadCallback() { // from class: X.0kyE
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService asyncAVService, long j) {
                RecordConfig recordConfig = c1345010kzo.LJFF;
                if (recordConfig != null && recordConfig.getPublishNoLanding() != null) {
                    bundle.putBoolean("extra_publish_no_landing", c1345010kzo.LJFF.getPublishNoLanding().booleanValue());
                    if (!TextUtils.isEmpty(c1345010kzo.LJFF.getPublishNoLandingSchema())) {
                        bundle.putString("extra_publish_no_landing_schema", c1345010kzo.LJFF.getPublishNoLandingSchema());
                    }
                }
                asyncAVService.uiService().recordService().startCutSame((Activity) c1345010kzo.LIZIZ, new CutSameParams(str2, "national_task_detail", 1001, new ArrayList(), false, bundle), new InterfaceC434190Gta() { // from class: X.08EP
                    @Override // X.InterfaceC434190Gta
                    public final void onProgress(int i) {
                    }

                    @Override // X.InterfaceC434190Gta
                    public final void onSuccess(String str3) {
                    }

                    @Override // X.InterfaceC434190Gta
                    public final void onError(int i, String str3) {
                        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                        eventJsonBuilderNewBuilder.addValuePair("error_code", Integer.valueOf(i));
                        eventJsonBuilderNewBuilder.addValuePair("error_msg", str3);
                        TerminalMonitor.monitorCommonLog("national_task_detail_nav_to_cutsame", eventJsonBuilderNewBuilder.build());
                    }
                });
            }
        });
        return null;
    }

    public static final Object invoke$0(AObjectS12S2200000_28 aObjectS12S2200000_28, Object obj) {
        final C1345970l1M c1345970l1M = (C1345970l1M) aObjectS12S2200000_28.l2;
        final String str = aObjectS12S2200000_28.s0;
        Activity activity = (Activity) aObjectS12S2200000_28.l3;
        final String str2 = aObjectS12S2200000_28.s1;
        c1345970l1M.getClass();
        if (!C1146530fpg.LIZIZ(str)) {
            c1345970l1M.LJ = activity;
            IExternalService orDefault = IExternalService.Companion.getOrDefault();
            if (orDefault.publishService().checkIsAlreadyPublished(activity)) {
                c1345970l1M.LJIIJ = str2;
                if (!AccountProxyService.userService().isLogin() && orDefault.configService().avsettingsConfig().needLoginBeforeRecord()) {
                    c1345970l1M.LJIIIIZZ(new ARunnableS49S1100000_28(c1345970l1M, str2, 0));
                } else {
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    c1345970l1M.LJJIFFI.put(Long.valueOf(jCurrentTimeMillis), Boolean.FALSE);
                    c1345970l1M.LJIIJ(jCurrentTimeMillis);
                    Observable.create(new ObservableOnSubscribe() { // from class: X.0ksh
                        @Override // io.reactivex.ObservableOnSubscribe
                        public final void subscribe(ObservableEmitter observableEmitter) {
                            observableEmitter.onNext(DetailApi.LIZIZ(str, str2));
                            observableEmitter.onComplete();
                        }
                    }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.0l0L
                        @Override // io.reactivex.functions.Consumer
                        public final void accept(Object obj2) {
                            C1345970l1M c1345970l1M2 = c1345970l1M;
                            long j = jCurrentTimeMillis;
                            String str3 = str2;
                            Aweme aweme = (Aweme) obj2;
                            if (c1345970l1M2.LJ != null && aweme != null) {
                                if (PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
                                    DmtToast.makeNeutralToast(c1345970l1M2.LJ.getApplicationContext(), R.string.__res_0x7f110abc).show();
                                    c1345970l1M2.LIZ("aweme private");
                                } else if (aweme.getStatus() != null && aweme.getStatus().isDelete()) {
                                    DmtToast.makeNeutralToast(c1345970l1M2.LJ.getApplicationContext(), R.string.__res_0x7f110abb).show();
                                    c1345970l1M2.LIZ("aweme delete");
                                } else if (c1345970l1M2.LJJIFFI.containsKey(Long.valueOf(j)) && c1345970l1M2.LJJIFFI.get(Long.valueOf(j)).booleanValue()) {
                                    c1345970l1M2.LIZ("cancel status");
                                } else {
                                    c1345970l1M2.LIZIZ(aweme, c1345970l1M2.LJ, str3, c1345970l1M2.LJIIL, c1345970l1M2.LJIILJJIL, null, null);
                                }
                            }
                        }
                    }, new AConsumerS5S0100100_28(c1345970l1M, jCurrentTimeMillis, 1));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public AObjectS12S2200000_28(Object obj, String str, Object obj2, String str2, int i) {
        this.$t = i;
        this.l2 = obj;
        this.s0 = str;
        this.l3 = obj2;
        this.s1 = str2;
    }
}
