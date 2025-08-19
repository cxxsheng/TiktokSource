package X;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.android.ec.live.api.commerce.ECRect;
import com.bytedance.android.ec.live.api.commerce.IECExternalWidget;
import com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams;
import com.bytedance.android.ec.model.live.model.IBTMInfo;
import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;
import com.bytedance.android.ec.model.playback.ExplainPlaybackRequest;
import com.bytedance.android.livesdk.livecommerce.livereplay.module.ECScrollProductCardUIModule;
import com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel.ECReplayScrollProductCardViewModel;
import com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel.ECScrollProductCardViewModel;
import com.bytedance.android.livesdk.livecommerce.room.utils.ECLiveEventHelper;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import dagger.internal.Preconditions;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0OGx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C620920OGx implements C0OH3 {
    public static String LIZ = "";
    public static boolean LIZIZ = true;

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0OGt] */
    @Override // com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayService
    public final IECExternalWidget getECProductWidget(final Context context, final ILiveRoomInfo roomInfo, final String replayId, final long j, final IBTMInfo btmInfo, final IECLiveReplayParams params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        Intrinsics.checkNotNullParameter(replayId, "replayId");
        Intrinsics.checkNotNullParameter(btmInfo, "btmInfo");
        Intrinsics.checkNotNullParameter(params, "params");
        final JSONObject jSONObject = new JSONObject();
        final ?? r2 = new InterfaceC620940OGz(roomInfo, btmInfo, jSONObject, params, replayId, j) { // from class: X.0OGt
            public final ILiveRoomInfo LIZ;
            public final IBTMInfo LIZIZ;
            public final JSONObject LIZJ;
            public final int LIZLLL;
            public final String LJ;
            public final IECLiveReplayParams LJFF;
            public final String LJI;
            public final long LJII;
            public final QUIManager LJIIIIZZ;
            public InterfaceC620900OGv LJIIIZ;

            @Override // X.InterfaceC620940OGz
            public final View getView() {
                this.LJIIIIZZ.bind(ECScrollProductCardUIModule.class, null);
                return this.LJIIIIZZ.rootView();
            }

            @Override // X.InterfaceC620940OGz
            public final void release() throws JSONException {
                this.LJIIIIZZ.unbind(ECScrollProductCardUIModule.class);
                InterfaceC620900OGv interfaceC620900OGv = this.LJIIIZ;
                if (interfaceC620900OGv != null && ((Boolean) interfaceC620900OGv.getLiveSettingValue("ec_live_release_event_helper_jump_dispatcher", Boolean.TRUE)).booleanValue()) {
                    ECLiveEventHelper eCLiveEventHelper = ECLiveEventHelper.LIZ;
                    ECLiveEventHelper.LIZJ = null;
                }
            }

            /* JADX WARN: Type inference failed for: r3v0, types: [X.0OGs] */
            @Override // X.InterfaceC620940OGz
            public final void init(Context context2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                this.LJIIIIZZ.init(new ECScrollProductCardUIModule(this.LJFF.getEnterFrom(), new ViewModelProvider.Factory(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII) { // from class: X.0OGs
                    public final ILiveRoomInfo a;
                    public final IBTMInfo b;
                    public final JSONObject c;
                    public final int d;
                    public final String e;
                    public final IECLiveReplayParams f;
                    public final String g;
                    public final long h;
                    public InterfaceC620900OGv i;

                    @Override // androidx.lifecycle.ViewModelProvider.Factory
                    public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                        return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
                    }

                    @Override // androidx.lifecycle.ViewModelProvider.Factory
                    public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                        return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
                    }

                    @Override // androidx.lifecycle.ViewModelProvider.Factory
                    public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException {
                        Integer pageSize;
                        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                        int iIntValue = 10;
                        if (Intrinsics.areEqual(modelClass, ECScrollProductCardViewModel.class)) {
                            InterfaceC620900OGv interfaceC620900OGv = this.i;
                            if (interfaceC620900OGv != null) {
                                iIntValue = ((Number) interfaceC620900OGv.getLiveSettingValue("ecom_live_replay_product_page_size", 10)).intValue();
                            }
                            return new ECScrollProductCardViewModel(this.a, this.b, this.c, iIntValue, this.d, this.e, this.f, this.g, this.h);
                        }
                        if (Intrinsics.areEqual(modelClass, ECReplayScrollProductCardViewModel.class)) {
                            ExplainPlaybackRequest commentaryV2QuestParams = this.f.getCommentaryV2QuestParams();
                            if (commentaryV2QuestParams != null && (pageSize = commentaryV2QuestParams.getPageSize()) != null) {
                                iIntValue = pageSize.intValue();
                            }
                            return new ECReplayScrollProductCardViewModel(this.a, this.b, this.c, iIntValue, this.d, this.e, this.f, this.g, this.h);
                        }
                        T tNewInstance = modelClass.newInstance();
                        Intrinsics.checkNotNullExpressionValue(tNewInstance, "newInstance(...)");
                        return tNewInstance;
                    }

                    {
                        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
                        Intrinsics.checkNotNullParameter(btmInfo, "btmInfo");
                        Intrinsics.checkNotNullParameter(entranceInfo, "entranceInfo");
                        Intrinsics.checkNotNullParameter(ecomSceneId, "ecomSceneId");
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(replayId, "replayId");
                        this.a = roomInfo;
                        this.b = btmInfo;
                        this.c = entranceInfo;
                        this.d = i;
                        this.e = ecomSceneId;
                        this.f = params;
                        this.g = replayId;
                        this.h = j;
                        C2400341Ir7.LIZ().LIZ().LIZ.LJI.getClass();
                        C620910OGw c620910OGw = C0OH5.LIZIZ;
                        Preconditions.checkNotNullFromProvides(c620910OGw);
                        this.i = c620910OGw;
                    }
                }), context2);
            }

            {
                Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
                Intrinsics.checkNotNullParameter(btmInfo, "btmInfo");
                Intrinsics.checkNotNullParameter(jSONObject, "entranceInfo");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(replayId, "replayId");
                this.LIZ = roomInfo;
                this.LIZIZ = btmInfo;
                this.LIZJ = jSONObject;
                this.LIZLLL = 4;
                this.LJ = "1079";
                this.LJFF = params;
                this.LJI = replayId;
                this.LJII = j;
                this.LJIIIIZZ = new QUIManager();
                C2400341Ir7.LIZ().LIZ().LIZ.LJI.getClass();
                C620910OGw c620910OGw = C0OH5.LIZIZ;
                Preconditions.checkNotNullFromProvides(c620910OGw);
                this.LJIIIZ = c620910OGw;
            }
        };
        LIZ = C0E5M.LIZ.create("ec_perf_duration_b736122");
        return new IECExternalWidget() { // from class: X.0OGy
            @Override // com.bytedance.android.ec.live.api.commerce.IECExternalWidget
            public final void onHide() {
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IECExternalWidget
            public final void onShow() {
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IECExternalWidget
            public final void onViewAttached(ECRect viewContainerLayoutParam) {
                Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IECExternalWidget
            public final void onViewDetached() {
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IECExternalWidget
            public final void onViewWillAttach(ECRect viewContainerLayoutParam) {
                Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IECExternalWidget
            public final void onViewWillDetach() {
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IECExternalWidget
            public final View getView() {
                return r2.getView();
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IECExternalWidget
            public final void onUnload() {
                r2.release();
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IECExternalWidget
            public final void onLoad() {
                C620920OGx.LIZIZ = true;
                InterfaceC338530D8u interfaceC338530D8u = C0E5M.LIZ.get(C620920OGx.LIZ);
                if (interfaceC338530D8u != null) {
                    interfaceC338530D8u.LIZ("initial");
                }
                r2.init(context);
                View view = r2.getView();
                view.setPadding(0, 0, 0, UtilityKotlinExtentionsKt.LIZJ(12));
                view.getLayoutParams().height += UtilityKotlinExtentionsKt.LIZJ(12);
            }

            @Override // com.bytedance.android.ec.live.api.commerce.IECExternalWidget
            public final boolean onTriggerAnimation(long j2) {
                return IECExternalWidget.DefaultImpls.onTriggerAnimation(this, j2);
            }
        };
    }
}
