package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import com.bytedance.jedi.model.repository.Repository;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.collection.CollectionGood;
import com.ss.android.ugc.aweme.commerce.sdk.collection.CollectionGoodApi;
import com.ss.android.ugc.aweme.commerce.sdk.collection.CollectionGoodResponse;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Ks, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20799916Ks extends Repository {
    public final C20799816Kr a = new AbstractFetcher<C14R3, List<? extends CollectionGood>, C14R3, CollectionGoodResponse>() { // from class: X.16Kr
        public final CollectionGoodApi LIZ;

        {
            String str;
            CollectionGoodApi.LIZ.getClass();
            IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
            Object obj = Boolean.FALSE;
            try {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_use_domain_ecombdapi", Boolean.class, obj, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                obj = obj2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.set.hos28", "get40use1eco1api1hos1", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (((Boolean) obj).booleanValue()) {
                str = "https://ecom.ecombdapi.com";
            } else {
                str = "https://aweme.snssdk.com";
            }
            Object objCreate = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.create(str).create(CollectionGoodApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            this.LIZ = (CollectionGoodApi) objCreate;
        }

        @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
        public final Object convertKeyActual(Object req) {
            Intrinsics.checkNotNullParameter(req, "req");
            return req;
        }

        @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
        public final Observable<CollectionGoodResponse> requestActual(C14R3 c14r3) {
            C14R3 req = c14r3;
            Intrinsics.checkNotNullParameter(req, "req");
            Observable<CollectionGoodResponse> observableSubscribeOn = this.LIZ.queryCollectionGoodList(req.LIZ, req.LIZIZ, req.LIZJ, req.LIZLLL).subscribeOn(Schedulers.io());
            Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
            return observableSubscribeOn;
        }

        @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
        public final Object convertValActual(Object req, Object obj) {
            CollectionGoodResponse resp = (CollectionGoodResponse) obj;
            Intrinsics.checkNotNullParameter(req, "req");
            Intrinsics.checkNotNullParameter(resp, "resp");
            return resp.LIZ();
        }
    };
}
