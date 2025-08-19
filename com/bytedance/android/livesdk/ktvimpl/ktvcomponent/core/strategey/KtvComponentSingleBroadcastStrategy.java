package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.core.strategey;

import X.C04YE;
import X.C0C3F;
import X.C0CJY;
import X.C0CP7;
import X.C0CP9;
import X.C0PWZ;
import X.C1295704vQ;
import X.C12M5;
import X.C1456850nuC;
import X.C1637570sbg;
import X.C1GK3;
import X.C1GK9;
import X.C1GKM;
import X.C1I65;
import X.C1I66;
import X.C269790Ab0;
import X.C270080AbT;
import X.C270240Abj;
import X.C270440Ac3;
import X.C270540AcD;
import X.C270580AcH;
import X.C271180AdF;
import X.C309490Bxw;
import X.C648360POl;
import X.C945080aal;
import X.InterfaceC270220Abh;
import X.InterfaceC270600AcJ;
import X.InterfaceC315710CJa;
import Y.ACListenerS534S0100000_5;
import Y.AConsumerS93S0100000_5;
import android.content.Context;
import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.multilink.ktv.SongUniqueInfo;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.KtvComponentOrderSongDataContext;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.api.KtvComponentApi;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.core.strategey.KtvComponentSingleBroadcastStrategy;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS22S0200100_5;
import kotlin.jvm.internal.ALambdaS34S0100100_5;
import kotlin.jvm.internal.ALambdaS7S0300100_5;
import kotlin.jvm.internal.ALambdaS836S0100000_5;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes51.dex */
public final class KtvComponentSingleBroadcastStrategy implements InterfaceC270220Abh {
    public final C0PWZ a;
    public final CompositeDisposable b;
    public boolean c;
    public boolean d;
    public final Lazy e;
    public final Lazy f;

    @Override // X.InterfaceC270250Abk
    public final int nr() {
        return C270580AcH.LIZ();
    }

    @Override // X.InterfaceC270220Abh
    public final void release() {
        this.b.dispose();
    }

    public KtvComponentSingleBroadcastStrategy(C0PWZ ktvUIStrategy) {
        Intrinsics.checkNotNullParameter(ktvUIStrategy, "ktvUIStrategy");
        this.a = ktvUIStrategy;
        this.b = new CompositeDisposable();
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS836S0100000_5(this, 10));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS836S0100000_5(this, 11));
    }

    @Override // X.InterfaceC270250Abk
    public final void pb(C04YE<Boolean> c04ye) {
        long id = C309490Bxw.LIZJ().getId();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Observable<C12M5<Object>> observableCancelAddSongPrepareApply = ((KtvComponentApi) LiveClient.get().getService(KtvComponentApi.class)).cancelAddSongPrepareApply(id);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableCancelAddSongPrepareApply.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS22S0200100_5((C04YE) c04ye, (C04YE<Boolean>) this, (KtvComponentSingleBroadcastStrategy) jCurrentTimeMillis, 10L), 37), new AConsumerS93S0100000_5((Function1) new ALambdaS22S0200100_5(this, (KtvComponentSingleBroadcastStrategy) c04ye, (C04YE<Boolean>) jCurrentTimeMillis, 11L), 37)), this.b);
    }

    @Override // X.InterfaceC270250Abk
    public final void W01(Long l, C270240Abj c270240Abj) {
        C270440Ac3.LIZ(c270240Abj);
    }

    @Override // X.InterfaceC270220Abh
    public final void Dk1(final IBaseUser user, final C270080AbT consumer) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        final long id = C309490Bxw.LIZJ().getId();
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(this.a.getContext());
        if (fragmentActivityLIZIZ != null) {
            C1456850nuC c1456850nuC = new C1456850nuC(fragmentActivityLIZIZ, 2);
            c1456850nuC.LJI(R.string.__res_0x7f119dc3);
            c1456850nuC.LIZIZ(R.string.__res_0x7f119dc2);
            c1456850nuC.LJ(R.string.__res_0x7f119414, new DialogInterface.OnClickListener(this) { // from class: com.bytedance.android.livesdk.ktvimpl.ktvcomponent.core.strategey.KtvComponentSingleBroadcastStrategy$permit$1$dialog$1
                public final /* synthetic */ KtvComponentSingleBroadcastStrategy c;

                {
                    this.c = this;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    Observable<C12M5<Object>> observableAddSongPrepareApplyPermit;
                    Disposable disposableSubscribe;
                    dialogInterface.dismiss();
                    C271180AdF.LIZ("accept");
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    KtvComponentApi ktvComponentApi = (KtvComponentApi) LiveClient.get().getService(KtvComponentApi.class);
                    if (ktvComponentApi != null && (observableAddSongPrepareApplyPermit = ktvComponentApi.addSongPrepareApplyPermit(id, KtExtFunsKt.parseLong(user.getIdString()), user.getIdString())) != null) {
                        C1637570sbg c1637570sbg = RxUtil.LIZ;
                        Observable<R> observableCompose = observableAddSongPrepareApplyPermit.compose(new C945080aal());
                        if (observableCompose != 0 && (disposableSubscribe = observableCompose.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS7S0300100_5(this.c, (KtvComponentSingleBroadcastStrategy) user, (IBaseUser) consumer, (C04YE<Boolean>) jCurrentTimeMillis, 4L), 37), new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(this.c, jCurrentTimeMillis, 80), 37))) != null) {
                            RxUtilKt.LIZIZ(disposableSubscribe, this.c.b);
                        }
                    }
                }
            });
            c1456850nuC.LIZJ(R.string.__res_0x7f11921e, new ACListenerS534S0100000_5(consumer, 2));
            c1456850nuC.LJIIIZ();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C271180AdF.LJIIIZ(linkedHashMap);
            C271180AdF.LJIIL(linkedHashMap);
            C271180AdF.LJIIJJI(linkedHashMap);
            C271180AdF.LJIIJ(linkedHashMap);
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_ksong_popup_show", linkedHashMap, IRoom.class);
        }
    }

    @Override // X.InterfaceC270250Abk
    public final void rQ0(Context context, IRoom room, C270540AcD listener) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(listener, "listener");
        listener.onSuccess();
    }

    @Override // X.InterfaceC270250Abk
    public final void Hk(final KtvMusic ktvMusic, String str, LinkApplyType applyType, InterfaceC270600AcJ interfaceC270600AcJ) {
        String str2;
        C0C3F videoTalkService;
        Disposable disposableLl1;
        Intrinsics.checkNotNullParameter(applyType, "applyType");
        boolean z = false;
        if (!this.d) {
            this.d = true;
            int i = C648360POl.g;
            C648360POl c648360POlLIZ = C269790Ab0.LIZ();
            if (c648360POlLIZ != null && (disposableLl1 = c648360POlLIZ.ll1(null, false, new AConsumerS93S0100000_5(this, 38))) != null) {
                RxUtilKt.LIZIZ(disposableLl1, this.b);
            }
        }
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        int i2 = C648360POl.g;
        C648360POl c648360POlLIZ2 = C269790Ab0.LIZ();
        if (c648360POlLIZ2 != null) {
            Iterator it = ((ArrayList) c648360POlLIZ2.bl1()).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((SongUniqueInfo) next).getUserId(), currentUserIdStr)) {
                    if (next != null) {
                        z = true;
                    }
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvComponentSingleBroadcastStrategy: ktvApply, isInSelfSeeSelectedMusicList=");
        sb.append(z);
        sb.append(" ;; isApplying = ");
        sb.append(this.c);
        ALogger.w("KtvComponent_MergeMode", StringBuilderCache.release(sb));
        if (!z && !this.c) {
            if (applyType == LinkApplyType.KTV_MULTI_CHORUS) {
                str2 = "live_chorus";
            } else {
                str2 = "live_song";
            }
            C271180AdF.LJIIIIZZ(str2);
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null && (videoTalkService = iInteractService.getVideoTalkService()) != null) {
                if (str == null) {
                    str = "推荐";
                }
                videoTalkService.LJIIJ(applyType, str);
            }
            Context context = this.a.getContext();
            if (context != null) {
                OperateType operateType = OperateType.PRE_APPLY;
                ArrayList arrayList = new ArrayList();
                arrayList.add(C0CP9.LIZ(operateType, 2));
                arrayList.add(new C1GK9(context, operateType, 2));
                arrayList.add(new C1I66(context, operateType, 2));
                arrayList.add(new C1GKM(context));
                arrayList.add(new C1GK3(context, operateType, 2));
                arrayList.add(new C1I65(context, operateType, 2));
                arrayList.add(new C0CP7(context, operateType));
                C0CJY.LIZ(arrayList).LIZIZ(new InterfaceC315710CJa<LinkCheckResult>() { // from class: X.0Ab5
                    @Override // X.InterfaceC315710CJa
                    public final void LIZ(BaseCheckException exception) throws JSONException {
                        Intrinsics.checkNotNullParameter(exception, "exception");
                        ALogger.w("KtvComponent_MergeMode", "KtvComponentSingleBroadcastStrategy: doPermissionCheck, failed");
                        KtvMusic ktvMusic2 = ktvMusic;
                        if (ktvMusic2 != null) {
                            KtvComponentOrderSongDataContext.f.getClass();
                            InterfaceC655010Pfs interfaceC655010PfsLIZ = KtvComponentOrderSongDataContext.Companion.LIZ();
                            if (interfaceC655010PfsLIZ != null) {
                                interfaceC655010PfsLIZ.yY0(new MusicPanel(ktvMusic2, 0, null, false, null, null, null, 536870910), false, null);
                            }
                        }
                        InteractLinkFullLinkMonitor.LJ(OperateType.PRE_APPLY.ordinal(), 2, exception);
                    }

                    @Override // X.InterfaceC315710CJa
                    public final void onResult(LinkCheckResult linkCheckResult) throws JSONException {
                        ALogger.w("KtvComponent_MergeMode", "KtvComponentSingleBroadcastStrategy: doPermissionCheck, success");
                        KtvComponentSingleBroadcastStrategy ktvComponentSingleBroadcastStrategy = this.LIZ;
                        KtvMusic ktvMusic2 = ktvMusic;
                        ktvComponentSingleBroadcastStrategy.getClass();
                        long id = C309490Bxw.LIZJ().getId();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        Observable<C12M5<Object>> observableAddSongPrepareApply = ((KtvComponentApi) LiveClient.get().getService(KtvComponentApi.class)).addSongPrepareApply(id, 0);
                        C1637570sbg c1637570sbg = RxUtil.LIZ;
                        RxUtilKt.LIZIZ(observableAddSongPrepareApply.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(ktvComponentSingleBroadcastStrategy, jCurrentTimeMillis, 79), 37), new AConsumerS93S0100000_5((Function1) new ALambdaS22S0200100_5(ktvComponentSingleBroadcastStrategy, jCurrentTimeMillis, ktvMusic2, 9), 37)), ktvComponentSingleBroadcastStrategy.b);
                        InteractLinkFullLinkMonitor.LJFF(OperateType.PRE_APPLY.ordinal(), 2);
                    }
                });
            }
        }
    }
}
