package Y;

import X.C0R80;
import X.C0RHL;
import X.C678150Qc6;
import X.C678160Qc7;
import X.C678170Qc8;
import X.C678590Qco;
import X.C678640Qct;
import X.C695030R7y;
import X.C695040R7z;
import X.C695070R8c;
import X.C695110R8g;
import X.InterfaceC678110Qc2;
import X.InterfaceC688630Qt0;
import X.InterfaceC697230RGk;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.DiffUtil;
import com.bytedance.als.extensions.ObjectContainerExtensionsKt;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Optional;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.ui.fragment.MvImageChooseAdapter;
import com.ss.android.ugc.aweme.ecommerce.im.router.ECommerceIMRecordEditNextAction;
import com.ss.android.ugc.aweme.ecommerce.router.ECommerceRecordEditNextAction;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.story.next.QuickShootRecordNextAction;
import com.ss.android.ugc.aweme.teen.router.TeenRecordEditNextAction;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.dynamic.camera.DynamicNextAction;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public class AOSubscribeS365S0200000_16 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<C678590Qco> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
            case 3:
                subscribe$3(this, observableEmitter);
                break;
            case 4:
                subscribe$4(this, observableEmitter);
                break;
            case 5:
                subscribe$5(this, observableEmitter);
                break;
            case 6:
                subscribe$6(this, observableEmitter);
                break;
            case 7:
                subscribe$7(this, observableEmitter);
                break;
            case 8:
                subscribe$8(this, observableEmitter);
                break;
            case 9:
                subscribe$9(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$1(AOSubscribeS365S0200000_16 aOSubscribeS365S0200000_16, ObservableEmitter observableEmitter) {
        MvImageChooseAdapter mvImageChooseAdapter = (MvImageChooseAdapter) aOSubscribeS365S0200000_16.l0;
        final List list = (List) aOSubscribeS365S0200000_16.l1;
        mvImageChooseAdapter.getClass();
        final List<MyMediaModel> list2 = mvImageChooseAdapter.y;
        observableEmitter.onNext(DiffUtil.calculateDiff(new DiffUtil.Callback(list2, list) { // from class: X.0Qcq
            public final List<MyMediaModel> a;
            public final List<MyMediaModel> b;

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                List<MyMediaModel> list3 = this.b;
                if (list3 != null) {
                    return list3.size();
                }
                return 0;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                List<MyMediaModel> list3 = this.a;
                if (list3 != null) {
                    return list3.size();
                }
                return 0;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final Object getChangePayload(int i, int i2) {
                return new Object() { // from class: X.0Qcr
                };
            }

            {
                this.a = list2;
                this.b = list;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                MyMediaModel myMediaModel;
                List<MyMediaModel> list3 = this.a;
                MyMediaModel myMediaModel2 = null;
                if (list3 != null) {
                    myMediaModel = list3.get(i);
                } else {
                    myMediaModel = null;
                }
                List<MyMediaModel> list4 = this.b;
                if (list4 != null) {
                    myMediaModel2 = list4.get(i2);
                }
                if (myMediaModel == myMediaModel2) {
                    return true;
                }
                return false;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                List<MyMediaModel> list3;
                List<MyMediaModel> list4 = this.a;
                if (list4 == null || list4.size() <= i || (list3 = this.b) == null || list3.size() <= i2) {
                    return false;
                }
                MyMediaModel myMediaModel = this.a.get(i);
                MyMediaModel myMediaModel2 = this.b.get(i2);
                if (myMediaModel == null || myMediaModel2 == null || myMediaModel.getId() != myMediaModel2.getId()) {
                    return false;
                }
                return true;
            }
        }));
    }

    public static final void subscribe$0(AOSubscribeS365S0200000_16 aOSubscribeS365S0200000_16, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C678160Qc7 c678160Qc7LIZ = C678170Qc8.LIZ();
        final C678150Qc6 c678150Qc6 = (C678150Qc6) aOSubscribeS365S0200000_16.l0;
        int i = c678150Qc6.LIZ;
        int i2 = c678150Qc6.LIZIZ;
        int i3 = c678150Qc6.LIZJ;
        C678640Qct c678640Qct = (C678640Qct) aOSubscribeS365S0200000_16.l1;
        c678160Qc7LIZ.LIZ.LIZJ(i, i2, i3, c678640Qct.LIZ, c678640Qct.LIZIZ, new InterfaceC678110Qc2() { // from class: X.0Qcp
            @Override // X.InterfaceC678110Qc2
            public final void LJJZZIII(boolean z, int i4, List<MediaModel> list, AbstractC678180Qc9 mediaRefreshType) {
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(mediaRefreshType, "mediaRefreshType");
                C418110GKw c418110GKw = C418110GKw.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CameraChooseFragment MediaFetcher requestActual emitter: ");
                sb.append(emitter.isDisposed());
                sb.append(" success: ");
                sb.append(z);
                sb.append("  req: ");
                sb.append(c678150Qc6);
                sb.append(" mediaModels: ");
                if (list != null) {
                    numValueOf = Integer.valueOf(list.size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(" loadType: ");
                sb.append(i4);
                C1G59.LIZJ(c418110GKw, StringBuilderCache.release(sb));
                if (emitter.isDisposed()) {
                    return;
                }
                if (list != null) {
                    emitter.onNext(new C678590Qco(c678150Qc6, list));
                } else {
                    emitter.onError(new IllegalStateException("query media failed"));
                }
                emitter.onComplete();
            }
        }, 4);
    }

    public static final void subscribe$2(AOSubscribeS365S0200000_16 aOSubscribeS365S0200000_16, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        if (((C695040R7z) aOSubscribeS365S0200000_16.l0).LIZLLL > 0) {
            ECommerceIMRecordEditNextAction eCommerceIMRecordEditNextAction = (ECommerceIMRecordEditNextAction) aOSubscribeS365S0200000_16.l1;
            ((InterfaceC697230RGk) eCommerceIMRecordEditNextAction.d.getValue(eCommerceIMRecordEditNextAction, ECommerceIMRecordEditNextAction.k[2])).d9();
        }
        emitter.onNext(new Object());
        emitter.onComplete();
    }

    public static final void subscribe$3(AOSubscribeS365S0200000_16 aOSubscribeS365S0200000_16, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        if (((C695040R7z) aOSubscribeS365S0200000_16.l0).LIZLLL > 0) {
            ECommerceRecordEditNextAction eCommerceRecordEditNextAction = (ECommerceRecordEditNextAction) aOSubscribeS365S0200000_16.l1;
            ((InterfaceC697230RGk) eCommerceRecordEditNextAction.d.getValue(eCommerceRecordEditNextAction, ECommerceRecordEditNextAction.l[2])).d9();
        }
        emitter.onNext(new Object());
        emitter.onComplete();
    }

    public static final void subscribe$4(AOSubscribeS365S0200000_16 aOSubscribeS365S0200000_16, ObservableEmitter emitter) {
        InterfaceC697230RGk interfaceC697230RGk;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        if (((C695040R7z) aOSubscribeS365S0200000_16.l0).LIZLLL >= 0 && (interfaceC697230RGk = (InterfaceC697230RGk) ((C695110R8g) aOSubscribeS365S0200000_16.l1).LIZLLL.a.LJIILIIL(null, C0RHL.class)) != null) {
            interfaceC697230RGk.d9();
        }
        emitter.onNext(new Object());
        emitter.onComplete();
    }

    public static final void subscribe$5(AOSubscribeS365S0200000_16 aOSubscribeS365S0200000_16, ObservableEmitter observableEmitter) {
        InterfaceC688630Qt0 interfaceC688630Qt0;
        C695070R8c c695070R8c = (C695070R8c) aOSubscribeS365S0200000_16.l0;
        C695040R7z c695040R7z = (C695040R7z) aOSubscribeS365S0200000_16.l1;
        c695070R8c.getClass();
        if (c695040R7z.LIZLLL >= 0 && (interfaceC688630Qt0 = (InterfaceC688630Qt0) ObjectContainerExtensionsKt.LIZ(c695070R8c.k, InterfaceC688630Qt0.class)) != null) {
            interfaceC688630Qt0.d9();
        }
        observableEmitter.onNext(new Object());
        observableEmitter.onComplete();
    }

    public static final void subscribe$6(AOSubscribeS365S0200000_16 aOSubscribeS365S0200000_16, ObservableEmitter emitter) {
        InterfaceC688630Qt0 interfaceC688630Qt0LJII;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        if (((C695040R7z) aOSubscribeS365S0200000_16.l0).LIZLLL > 0 && (interfaceC688630Qt0LJII = ((QuickShootRecordNextAction) aOSubscribeS365S0200000_16.l1).LJII()) != null) {
            interfaceC688630Qt0LJII.d9();
        }
        emitter.onNext(new Object());
        emitter.onComplete();
    }

    public static final void subscribe$7(AOSubscribeS365S0200000_16 aOSubscribeS365S0200000_16, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        if (((C695030R7y) aOSubscribeS365S0200000_16.l0).LIZLLL > 0) {
            TeenRecordEditNextAction teenRecordEditNextAction = (TeenRecordEditNextAction) aOSubscribeS365S0200000_16.l1;
            InterfaceC697230RGk interfaceC697230RGk = (InterfaceC697230RGk) teenRecordEditNextAction.d.getValue(teenRecordEditNextAction, TeenRecordEditNextAction.k[2]);
            if (interfaceC697230RGk != null) {
                interfaceC697230RGk.d9();
            }
        }
        emitter.onNext(new Object());
        emitter.onComplete();
    }

    public static final void subscribe$9(AOSubscribeS365S0200000_16 aOSubscribeS365S0200000_16, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        if (((C0R80) aOSubscribeS365S0200000_16.l0).LIZLLL > 0) {
            DynamicNextAction dynamicNextAction = (DynamicNextAction) aOSubscribeS365S0200000_16.l1;
            InterfaceC697230RGk interfaceC697230RGk = (InterfaceC697230RGk) dynamicNextAction.d.getValue(dynamicNextAction, DynamicNextAction.j[2]);
            if (interfaceC697230RGk != null) {
                interfaceC697230RGk.d9();
            }
        }
        emitter.onNext(new Object());
        emitter.onComplete();
    }

    public static final void subscribe$8(AOSubscribeS365S0200000_16 aOSubscribeS365S0200000_16, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        if (((ICaptureSessionProtoService) ((DynamicNextAction) aOSubscribeS365S0200000_16.l0).e.getValue()).getMediaController().LJJJJIZL()) {
            ((ICaptureSessionProtoService) ((DynamicNextAction) aOSubscribeS365S0200000_16.l0).e.getValue()).getMediaController().stopRecordVe();
            if (((ICaptureSessionProtoService) ((DynamicNextAction) aOSubscribeS365S0200000_16.l0).e.getValue()).getMediaController().LJJLIIIJLLLLLLLZ() <= 0) {
                AppCompatActivity appCompatActivityLIZJ = ((DynamicNextAction) aOSubscribeS365S0200000_16.l0).LIZJ();
                final DynamicNextAction dynamicNextAction = (DynamicNextAction) aOSubscribeS365S0200000_16.l0;
                final CameraComponentModel cameraComponentModel = (CameraComponentModel) aOSubscribeS365S0200000_16.l1;
                TimonTransmit.android_app_Activity_runOnUiThread(appCompatActivityLIZJ, new Runnable() { // from class: X.0R82
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        dynamicNextAction.LJ().on0(new C0R50("delete last fragment"));
                        emitter.onNext(Optional.fromNullable(dynamicNextAction.LJFF(cameraComponentModel)));
                        emitter.onComplete();
                    }
                });
                return;
            }
        }
        emitter.onNext(Optional.fromNullable(((DynamicNextAction) aOSubscribeS365S0200000_16.l0).LJFF((CameraComponentModel) aOSubscribeS365S0200000_16.l1)));
        emitter.onComplete();
    }

    public AOSubscribeS365S0200000_16(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
