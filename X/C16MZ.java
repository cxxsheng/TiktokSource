package X;

import X.AnonymousClass0243;
import X.C1108880eqx;
import X.InterfaceC1630620sQT;
import Y.AConsumerS129S0100000_42;
import Y.AOSubscribeS200S0300000_42;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.uicomponent.loading.UIProgressDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16MZ, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16MZ extends BaseStatefulMethod<C16MX, Object> {
    public final WeakReference<Context> a;
    public final C20803416Mb b = new C20803416Mb();
    public final CompositeDisposable c = new CompositeDisposable();
    public Disposable d;
    public UIProgressDialog e;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        this.c.clear();
    }

    public C16MZ(Context context) {
        this.a = new WeakReference<>(context);
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [X.16K7] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(C16MX c16mx, CallContext callContext) {
        Observable observableConcat;
        final C16MX params = c16mx;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callContext, "callContext");
        String strLJIIL = params.LJIIL();
        if (Intrinsics.areEqual(strLJIIL, "highlight")) {
            Context context = this.a.get();
            if (context != null) {
                C20803416Mb c20803416Mb = this.b;
                c20803416Mb.getClass();
                String lastPathSegment = Uri.parse(params.LJIILJJIL()).getLastPathSegment();
                if (lastPathSegment == null) {
                    lastPathSegment = "ts";
                }
                final String strLIZJ = C1952607e5.LIZJ(C1621630sBy.LJI(), lastPathSegment);
                if (strLIZJ == null) {
                    observableConcat = Observable.error(new Throwable("localPath is null"));
                    Intrinsics.checkNotNullExpressionValue(observableConcat, "error(...)");
                } else {
                    final String strLJIILIIL = params.LJIILIIL();
                    final String strLJIIJ = params.LJIIJ();
                    final String strLJIIL2 = params.LJIIL();
                    final String strLJFF = params.LJFF();
                    final String strLJI = params.LJI();
                    final long jLJIIIZ = params.LJIIIZ();
                    final long jLIZIZ = params.LIZIZ();
                    final String strLJII = params.LJII();
                    final String strLIZJ2 = params.LIZJ();
                    final int iLJ = params.LJIIIIZZ().LJ();
                    final String strLIZ = params.LJIIIIZZ().LIZ();
                    final String strLIZLLL = params.LJIIIIZZ().LIZLLL();
                    final int iLIZJ = params.LJIIIIZZ().LIZJ();
                    final Room room = new Room();
                    room.setId(Long.parseLong(params.LJFF()));
                    room.setCreateTime(params.LIZ());
                    InterfaceC1485280oe3 interfaceC1485280oe3User = c20803416Mb.LIZJ.user();
                    final User user = new User();
                    user.setIdStr(interfaceC1485280oe3User.getCurrentUser().getIdString());
                    user.setNickName(interfaceC1485280oe3User.getCurrentUser().getNickName());
                    final C16MY c16myLJIIIIZZ = params.LJIIIIZZ();
                    final String strLJ = params.LJ();
                    final C161H c161hLJIIJJI = params.LJIIJJI();
                    ?? r8 = new InterfaceC20522215Bx(strLIZJ, strLJIILIIL, strLJIIJ, strLJIIL2, strLJFF, strLJI, jLJIIIZ, jLIZIZ, strLJII, strLIZJ2, iLJ, strLIZ, strLIZLLL, iLIZJ, room, user, c16myLJIIIIZZ, strLJ, c161hLJIIJJI) { // from class: X.16K7
                        public final String LIZ;
                        public final String LIZIZ;
                        public final String LIZJ;
                        public final String LIZLLL;
                        public final String LJ;
                        public final String LJFF;
                        public final long LJI;
                        public final long LJII;
                        public final String LJIIIIZZ;
                        public final String LJIIIZ;
                        public final int LJIIJ;
                        public final String LJIIJJI;
                        public final String LJIIL;
                        public final int LJIILIIL;
                        public final Room LJIILJJIL;
                        public final User LJIILL;
                        public final C16MY LJIILLIIL;
                        public final String LJIIZILJ;
                        public final C161H LJIJ;

                        public final boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            if (!(obj instanceof C16K7)) {
                                return false;
                            }
                            C16K7 c16k7 = (C16K7) obj;
                            return Intrinsics.areEqual(this.LIZ, c16k7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c16k7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c16k7.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c16k7.LIZLLL) && Intrinsics.areEqual(this.LJ, c16k7.LJ) && Intrinsics.areEqual(this.LJFF, c16k7.LJFF) && this.LJI == c16k7.LJI && this.LJII == c16k7.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c16k7.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c16k7.LJIIIZ) && this.LJIIJ == c16k7.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c16k7.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c16k7.LJIIL) && this.LJIILIIL == c16k7.LJIILIIL && Intrinsics.areEqual(this.LJIILJJIL, c16k7.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c16k7.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c16k7.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c16k7.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c16k7.LJIJ);
                        }

                        public final int hashCode() {
                            String str = this.LIZ;
                            int iHashCode = (((((((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31;
                            long j = this.LJI;
                            int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
                            long j2 = this.LJII;
                            int iHashCode2 = (((((((((((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ.hashCode()) * 31) + this.LJIIJ) * 31) + this.LJIIJJI.hashCode()) * 31) + this.LJIIL.hashCode()) * 31) + this.LJIILIIL) * 31;
                            Room room2 = this.LJIILJJIL;
                            int iHashCode3 = (iHashCode2 + (room2 == null ? 0 : room2.hashCode())) * 31;
                            User user2 = this.LJIILL;
                            return ((((((iHashCode3 + (user2 != null ? user2.hashCode() : 0)) * 31) + this.LJIILLIIL.hashCode()) * 31) + this.LJIIZILJ.hashCode()) * 31) + this.LJIJ.hashCode();
                        }

                        public final String toString() {
                            return "RealDraft(videoPath=" + this.LIZ + ", videoId=" + this.LIZIZ + ", title=" + this.LIZJ + ", type=" + this.LIZLLL + ", roomId=" + this.LJ + ", roomTime=" + this.LJFF + ", startTime=" + this.LJI + ", endTime=" + this.LJII + ", shootWay=" + this.LJIIIIZZ + ", fragmentId=" + this.LJIIIZ + ", anchorBusinessType=" + this.LJIIJ + ", anchorContent=" + this.LJIIJJI + ", anchorTitle=" + this.LJIIL + ", anchorSource=" + this.LJIILIIL + ", room=" + this.LJIILJJIL + ", anchor=" + this.LJIILL + ", shoppingExtras=" + this.LJIILLIIL + ", promotionId=" + this.LJIIZILJ + ", trackExtras=" + this.LJIJ + ')';
                        }

                        @Override // X.InterfaceC20522215Bx
                        public final String LIZ() {
                            return this.LJIIZILJ;
                        }

                        @Override // X.InterfaceC20522215Bx
                        public final C161H LIZIZ() {
                            return this.LJIJ;
                        }

                        @Override // X.InterfaceC20522215Bx
                        public final C16MY LIZJ() {
                            return this.LJIILLIIL;
                        }

                        @Override // X.InterfaceC20522215Bx
                        public final User getAnchor() {
                            return this.LJIILL;
                        }

                        @Override // X.InterfaceC20522215Bx
                        public final long getEndTime() {
                            return this.LJII;
                        }

                        @Override // X.InterfaceC20522215Bx
                        public final Room getRoom() {
                            return this.LJIILJJIL;
                        }

                        @Override // X.InterfaceC20522215Bx
                        public final String getRoomId() {
                            return this.LJ;
                        }

                        @Override // X.InterfaceC20522215Bx
                        public final long getStartTime() {
                            return this.LJI;
                        }

                        @Override // X.InterfaceC20522215Bx
                        public final String getTitle() {
                            return this.LIZJ;
                        }

                        @Override // X.InterfaceC20522215Bx
                        public final String getVideoId() {
                            return this.LIZIZ;
                        }

                        @Override // X.InterfaceC20522215Bx
                        public final String getVideoPath() {
                            return this.LIZ;
                        }

                        {
                            Intrinsics.checkNotNullParameter(strLJIILIIL, "videoId");
                            Intrinsics.checkNotNullParameter(strLJIIJ, "title");
                            Intrinsics.checkNotNullParameter(strLJIIL2, "type");
                            Intrinsics.checkNotNullParameter(strLJFF, "roomId");
                            Intrinsics.checkNotNullParameter(strLJI, "roomTime");
                            Intrinsics.checkNotNullParameter(strLJII, "shootWay");
                            Intrinsics.checkNotNullParameter(strLIZJ2, "fragmentId");
                            Intrinsics.checkNotNullParameter(strLIZ, "anchorContent");
                            Intrinsics.checkNotNullParameter(strLIZLLL, "anchorTitle");
                            Intrinsics.checkNotNullParameter(c16myLJIIIIZZ, "shoppingExtras");
                            Intrinsics.checkNotNullParameter(strLJ, "promotionId");
                            Intrinsics.checkNotNullParameter(c161hLJIIJJI, "trackExtras");
                            this.LIZ = strLIZJ;
                            this.LIZIZ = strLJIILIIL;
                            this.LIZJ = strLJIIJ;
                            this.LIZLLL = strLJIIL2;
                            this.LJ = strLJFF;
                            this.LJFF = strLJI;
                            this.LJI = jLJIIIZ;
                            this.LJII = jLIZIZ;
                            this.LJIIIIZZ = strLJII;
                            this.LJIIIZ = strLIZJ2;
                            this.LJIIJ = iLJ;
                            this.LJIIJJI = strLIZ;
                            this.LJIIL = strLIZLLL;
                            this.LJIILIIL = iLIZJ;
                            this.LJIILJJIL = room;
                            this.LJIILL = user;
                            this.LJIILLIIL = c16myLJIIIIZZ;
                            this.LJIIZILJ = strLJ;
                            this.LJIJ = c161hLJIIJJI;
                        }
                    };
                    final C1108880eqx c1108880eqx = c20803416Mb.LIZ;
                    final String url = params.LJIILJJIL();
                    c1108880eqx.getClass();
                    Intrinsics.checkNotNullParameter(url, "url");
                    Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.android.livesdk.jsbridge.methods.draft.RxDownloadApi$download$1
                        @Override // io.reactivex.ObservableOnSubscribe
                        public final void subscribe(final ObservableEmitter<Integer> emitter) {
                            Intrinsics.checkNotNullParameter(emitter, "emitter");
                            try {
                                C1108880eqx c1108880eqx2 = c1108880eqx;
                                String str = url;
                                String str2 = strLIZJ;
                                Function1<AnonymousClass0243, Unit> function1 = new Function1<AnonymousClass0243, Unit>() { // from class: com.bytedance.android.livesdk.jsbridge.methods.draft.RxDownloadApi$download$1$taskId$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(AnonymousClass0243 anonymousClass0243) {
                                        AnonymousClass0243 createDownTask = anonymousClass0243;
                                        Intrinsics.checkNotNullParameter(createDownTask, "$this$createDownTask");
                                        final ObservableEmitter<Integer> observableEmitter = emitter;
                                        createDownTask.LIZIZ(new Function1<Integer, Unit>() { // from class: com.bytedance.android.livesdk.jsbridge.methods.draft.RxDownloadApi$download$1$taskId$1.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                                                observableEmitter.onNext(Integer.valueOf(num.intValue()));
                                                return Unit.INSTANCE;
                                            }
                                        });
                                        final ObservableEmitter<Integer> observableEmitter2 = emitter;
                                        createDownTask.LIZJ(new Function0<Unit>() { // from class: com.bytedance.android.livesdk.jsbridge.methods.draft.RxDownloadApi$download$1$taskId$1.2
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(0);
                                            }

                                            @Override // kotlin.jvm.functions.Function0
                                            public /* bridge */ /* synthetic */ Unit invoke() {
                                                observableEmitter2.onComplete();
                                                return Unit.INSTANCE;
                                            }
                                        });
                                        final ObservableEmitter<Integer> observableEmitter3 = emitter;
                                        createDownTask.LIZ(new Function1<Throwable, Unit>() { // from class: com.bytedance.android.livesdk.jsbridge.methods.draft.RxDownloadApi$download$1$taskId$1.3
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                                                Throwable th2 = th;
                                                ObservableEmitter<Integer> observableEmitter4 = observableEmitter3;
                                                if (th2 == null) {
                                                    th2 = new Throwable();
                                                }
                                                observableEmitter4.onError(th2);
                                                return Unit.INSTANCE;
                                            }
                                        });
                                        return Unit.INSTANCE;
                                    }
                                };
                                c1108880eqx2.getClass();
                                final int iLIZ = C1108880eqx.LIZ(str, str2, function1);
                                final C1108880eqx c1108880eqx3 = c1108880eqx;
                                emitter.setCancellable(new InterfaceC1630620sQT() { // from class: X.12Nz
                                    @Override // X.InterfaceC1630620sQT
                                    public final void cancel() {
                                        C1108880eqx c1108880eqx4 = c1108880eqx3;
                                        int i = iLIZ;
                                        c1108880eqx4.getClass();
                                        if (Downloader.getInstance(C1621630sBy.LJI()).getStatus(i) != -3) {
                                            Downloader.getInstance(C1621630sBy.LJI()).cancel(i);
                                        }
                                    }
                                });
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.j.met1.dr.RxDownloadApi$download$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                                emitter.onError(e);
                            }
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                    C15CG c15cg = c20803416Mb.LIZIZ;
                    c15cg.getClass();
                    Observable observableCreate2 = Observable.create(new AOSubscribeS200S0300000_42(context, (C16K7) r8, c15cg, 1));
                    Intrinsics.checkNotNullExpressionValue(observableCreate2, "create(...)");
                    C15CG c15cg2 = c20803416Mb.LIZIZ;
                    c15cg2.getClass();
                    Observable observableCreate3 = Observable.create(new AOSubscribeS200S0300000_42(context, (C16K7) r8, c15cg2, 0));
                    Intrinsics.checkNotNullExpressionValue(observableCreate3, "create(...)");
                    observableConcat = Observable.concat(CollectionsKt__CollectionsKt.listOf((Object[]) new Observable[]{observableCreate, observableCreate2, observableCreate3}));
                    Intrinsics.checkNotNullExpressionValue(observableConcat, "concat(...)");
                }
                Disposable disposableSubscribe = observableConcat.subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS904S0100000_20(this, 37), 3), new AConsumerS129S0100000_42((Function1) new ALambdaS515S0200000_42(this, params, 0), 3), new Action() { // from class: X.16Ma
                    @Override // io.reactivex.functions.Action
                    public final void run() {
                        UIProgressDialog uIProgressDialog = this.a.e;
                        if (uIProgressDialog != null) {
                            uIProgressDialog.dismiss();
                        }
                        ToastUtil.centerToast(R.string.__res_0x7f11add1);
                        C16MZ c16mz = this.a;
                        C16MX c16mx2 = params;
                        c16mz.getClass();
                        C11HX c11hx = new C11HX();
                        String anchorId = c16mx2.LJIIJJI().LIZ();
                        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
                        ((HashMap) c11hx.LIZ).put("anchor_id", anchorId);
                        String roomId = c16mx2.LJFF();
                        Intrinsics.checkNotNullParameter(roomId, "roomId");
                        ((HashMap) c11hx.LIZ).put("room_id", roomId);
                        String commodityId = c16mx2.LJIIJJI().LIZIZ();
                        Intrinsics.checkNotNullParameter(commodityId, "commodityId");
                        ((HashMap) c11hx.LIZ).put("commodity_id", commodityId);
                        String commodityType = String.valueOf(c16mx2.LJIIJJI().LIZJ());
                        Intrinsics.checkNotNullParameter(commodityType, "commodityType");
                        ((HashMap) c11hx.LIZ).put("commodity_type", commodityType);
                        String isECom = c16mx2.LJIIJJI().LJI();
                        Intrinsics.checkNotNullParameter(isECom, "isECom");
                        ((HashMap) c11hx.LIZ).put("is_ecom", isECom);
                        String videoId = c16mx2.LJIILIIL();
                        Intrinsics.checkNotNullParameter(videoId, "videoId");
                        ((HashMap) c11hx.LIZ).put("video_id", videoId);
                        String pageName = c16mx2.LJIIJJI().LJ();
                        Intrinsics.checkNotNullParameter(pageName, "pageName");
                        ((HashMap) c11hx.LIZ).put("page_name", pageName);
                        String sourcePage = c16mx2.LJIIJJI().LJFF();
                        Intrinsics.checkNotNullParameter(sourcePage, "sourcePage");
                        ((HashMap) c11hx.LIZ).put("source_page", sourcePage);
                        C20803516Mc c20803516Mc = new C20803516Mc("livesdk_product_video_save_success", c11hx.LIZ);
                        C2359291HGy.LIZLLL().sendLog(c20803516Mc.LIZ, c20803516Mc.LIZIZ, new Object[0]);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                this.c.add(disposableSubscribe);
                this.d = disposableSubscribe;
                return;
            }
            return;
        }
        Intrinsics.areEqual(strLJIIL, "live");
    }
}
