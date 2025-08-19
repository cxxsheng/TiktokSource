package X;

import Y.ACallableS46S0300000_7;
import Y.AConsumerS95S0100000_7;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.shopping.anchorv3.AnchorV3Starter;
import com.bytedance.android.shopping.anchorv3.guessulike.model.ItemCardProductStruct;
import com.bytedance.android.shopping.anchorv3.guessulike.model.ItemCardRecommendReasonStruct;
import com.bytedance.android.shopping.anchorv3.track.AnchorV3TrackerHelper$postEvent$2;
import com.bytedance.android.shopping.anchorv3.track.AnchorV3TrackerHelper$postEvent$3;
import com.bytedance.common.profilesdk.ProfileManager;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cyd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335400Cyd {
    public static final C335400Cyd LIZ = new C335400Cyd();
    public static final HashMap<String, String> LIZIZ = new HashMap<>();
    public static final HashMap<String, String> LIZJ = new HashMap<>();

    public static HashMap LIZ(Context context) {
        FragmentActivity fragmentActivity;
        if (context == null) {
            return null;
        }
        C332270Cta.LIZ.getClass();
        Activity activityLIZ = C332270Cta.LIZ(context);
        if (!(activityLIZ instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) activityLIZ) == null) {
            return null;
        }
        Object obj = ((C0DGR) ViewModelProviders.of(fragmentActivity).get(C0DGR.class)).a;
        if (!(obj instanceof C321120Cbb)) {
            obj = null;
        }
        C321120Cbb c321120Cbb = (C321120Cbb) obj;
        if (c321120Cbb == null) {
            return null;
        }
        return c321120Cbb.LIZ;
    }

    public static void LIZLLL(final Context context, final String str) {
        C335740CzB.LIZ.getClass();
        if (!C335740CzB.LIZ()) {
            C334250Cwm c334250Cwm = new C334250Cwm();
            c334250Cwm.a = str;
            c334250Cwm.b = "risk_control";
            C335970CzY.LIZLLL(c334250Cwm, context);
            return;
        }
        Single.fromCallable(new Callable() { // from class: X.0Cwn
            public final /* synthetic */ int a = 2;
            public final /* synthetic */ String d = "risk_control";

            @Override // java.util.concurrent.Callable
            public final Object call() {
                C334250Cwm c334250Cwm2 = new C334250Cwm();
                c334250Cwm2.a = str;
                c334250Cwm2.b = this.d;
                int i = this.a;
                if (i != 0) {
                    if (i == 2) {
                        C335970CzY.LIZIZ(c334250Cwm2, context);
                    }
                } else {
                    C335970CzY.LIZJ(c334250Cwm2, context);
                }
                c334250Cwm2.buildLogParams();
                InterfaceC330220CqH.LIZ.getClass();
                c334250Cwm2.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
                return c334250Cwm2;
            }
        }).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$2(), 109), new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$3(), 109));
    }

    public static void LJFF(ItemCardRecommendReasonStruct itemCardRecommendReasonStruct, C332620Cu9 c332620Cu9, Integer num) {
        String productId;
        String rankId;
        ItemCardProductStruct itemCardProductStructLJFF;
        C335740CzB.LIZ.getClass();
        if (!C335740CzB.LIZ()) {
            C334630CxO c334630CxO = new C334630CxO();
            c334630CxO.a = "product_detail_guessyoulike";
            c334630CxO.b = String.valueOf(num);
            if (c332620Cu9 != null && (itemCardProductStructLJFF = c332620Cu9.LJFF()) != null) {
                productId = itemCardProductStructLJFF.getProductId();
            } else {
                productId = null;
            }
            c334630CxO.d = productId;
            if (itemCardRecommendReasonStruct != null) {
                rankId = itemCardRecommendReasonStruct.getRankId();
            } else {
                rankId = null;
            }
            c334630CxO.c = rankId;
            c334630CxO.post(null, null);
            return;
        }
        Single.fromCallable(new ACallableS46S0300000_7(num, c332620Cu9, itemCardRecommendReasonStruct, 2)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$2(), 109), new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$3(), 109));
    }

    public static void LJII(final String str, final ECAdLogExtra eCAdLogExtra, final Context context) {
        String adExtraData;
        C335740CzB.LIZ.getClass();
        if (!C335740CzB.LIZ()) {
            C335670Cz4 c335670Cz4 = new C335670Cz4();
            c335670Cz4.b = str;
            c335670Cz4.c = Boolean.TRUE;
            if (eCAdLogExtra != null) {
                adExtraData = eCAdLogExtra.getAdExtraData();
            } else {
                adExtraData = null;
            }
            if (C337620D5h.LIZJ(adExtraData)) {
                c335670Cz4.a = adExtraData;
            }
            C335970CzY.LIZLLL(c335670Cz4, context);
            return;
        }
        Single.fromCallable(new Callable() { // from class: X.0Cye
            public final /* synthetic */ int a = 2;
            public final /* synthetic */ boolean d = true;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                String adExtraData2;
                C335670Cz4 c335670Cz42 = new C335670Cz4();
                c335670Cz42.b = str;
                c335670Cz42.c = Boolean.valueOf(this.d);
                ECAdLogExtra eCAdLogExtra2 = eCAdLogExtra;
                if (eCAdLogExtra2 != null) {
                    adExtraData2 = eCAdLogExtra2.getAdExtraData();
                } else {
                    adExtraData2 = null;
                }
                if (C337620D5h.LIZJ(adExtraData2)) {
                    c335670Cz42.a = adExtraData2;
                }
                int i = this.a;
                if (i != 0) {
                    if (i == 2) {
                        C335970CzY.LIZIZ(c335670Cz42, context);
                    }
                } else {
                    C335970CzY.LIZJ(c335670Cz42, context);
                }
                c335670Cz42.buildLogParams();
                InterfaceC330220CqH.LIZ.getClass();
                c335670Cz42.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
                return c335670Cz42;
            }
        }).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$2(), 109), new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$3(), 109));
    }

    public static void LIZJ(final Context context, final String result, final String commentModule, final List commentShowList) {
        Intrinsics.checkNotNullParameter(commentShowList, "commentShowList");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(commentModule, "commentModule");
        Intrinsics.checkNotNullParameter(context, "context");
        C335740CzB.LIZ.getClass();
        if (!C335740CzB.LIZ()) {
            C335510Cyo c335510Cyo = new C335510Cyo();
            c335510Cyo.a = commentShowList;
            c335510Cyo.b = result;
            c335510Cyo.c = commentModule;
            C335970CzY.LIZLLL(c335510Cyo, context);
            return;
        }
        Single.fromCallable(new Callable() { // from class: X.0Cyh
            public final /* synthetic */ int a = 2;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                C335510Cyo c335510Cyo2 = new C335510Cyo();
                c335510Cyo2.a = commentShowList;
                c335510Cyo2.b = result;
                c335510Cyo2.c = commentModule;
                int i = this.a;
                if (i != 0) {
                    if (i == 2) {
                        C335970CzY.LIZIZ(c335510Cyo2, context);
                    }
                } else {
                    C335970CzY.LIZJ(c335510Cyo2, context);
                }
                c335510Cyo2.buildLogParams();
                InterfaceC330220CqH.LIZ.getClass();
                c335510Cyo2.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
                return c335510Cyo2;
            }
        }).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$2(), 109), new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$3(), 109));
    }

    public static void LJ(final AnchorV3Starter anchorV3Starter, final String str, final Integer num, final Context context) {
        Intrinsics.checkNotNullParameter(anchorV3Starter, "anchorV3Starter");
        C335740CzB.LIZ.getClass();
        if (!C335740CzB.LIZ()) {
            C335310CyU c335310CyU = new C335310CyU();
            c335310CyU.a = num;
            c335310CyU.b = str;
            c335310CyU.c = anchorV3Starter;
            C335970CzY.LIZLLL(c335310CyU, context);
            return;
        }
        Single.fromCallable(new Callable() { // from class: X.0Cyc
            public final /* synthetic */ int a = 2;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                C335310CyU c335310CyU2 = new C335310CyU();
                c335310CyU2.a = num;
                c335310CyU2.b = str;
                c335310CyU2.c = anchorV3Starter;
                int i = this.a;
                if (i != 0) {
                    if (i == 2) {
                        C335970CzY.LIZIZ(c335310CyU2, context);
                    }
                } else {
                    C335970CzY.LIZJ(c335310CyU2, context);
                }
                c335310CyU2.buildLogParams();
                InterfaceC330220CqH.LIZ.getClass();
                c335310CyU2.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
                return c335310CyU2;
            }
        }).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$2(), 109), new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$3(), 109));
    }

    public static void LJI(final String eventName, final String str, final String str2, final String str3) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C335740CzB.LIZ.getClass();
        if (!C335740CzB.LIZ()) {
            C335520Cyp c335520Cyp = new C335520Cyp(eventName);
            c335520Cyp.a = str;
            c335520Cyp.b = str2;
            c335520Cyp.c = str3;
            c335520Cyp.post(null, null);
            return;
        }
        Single.fromCallable(new Callable() { // from class: X.0Cyk
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C335520Cyp c335520Cyp2 = new C335520Cyp(eventName);
                c335520Cyp2.a = str;
                c335520Cyp2.b = str2;
                c335520Cyp2.c = str3;
                c335520Cyp2.buildLogParams();
                InterfaceC330220CqH.LIZ.getClass();
                c335520Cyp2.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
                return c335520Cyp2;
            }
        }).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$2(), 109), new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$3(), 109));
    }

    public static void LIZIZ(final Context context, final String str, final String str2, final String str3, final String str4) {
        C335740CzB.LIZ.getClass();
        if (!C335740CzB.LIZ()) {
            C335590Cyw c335590Cyw = new C335590Cyw();
            c335590Cyw.d = str;
            c335590Cyw.a = str2;
            c335590Cyw.b = str3;
            c335590Cyw.c = str4;
            C335970CzY.LIZLLL(c335590Cyw, context);
            return;
        }
        Single.fromCallable(new Callable() { // from class: X.0Cyg
            public final /* synthetic */ int a = 2;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                C335590Cyw c335590Cyw2 = new C335590Cyw();
                c335590Cyw2.d = str;
                c335590Cyw2.a = str2;
                c335590Cyw2.b = str3;
                c335590Cyw2.c = str4;
                int i = this.a;
                if (i != 0) {
                    if (i == 2) {
                        C335970CzY.LIZIZ(c335590Cyw2, context);
                    }
                } else {
                    C335970CzY.LIZJ(c335590Cyw2, context);
                }
                c335590Cyw2.buildLogParams();
                InterfaceC330220CqH.LIZ.getClass();
                c335590Cyw2.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
                return c335590Cyw2;
            }
        }).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$2(), 109), new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$3(), 109));
    }
}
