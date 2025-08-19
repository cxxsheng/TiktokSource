package X;

import Y.AConsumerS106S0100000_19;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.livesdk.livecommerce.model.FilterNullArrayList;
import com.bytedance.android.livesdk.livecommerce.network.response.ECRedPacketResponse;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Random;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0OXZ, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OXZ implements InterfaceC623690ORo {
    public static final /* synthetic */ int h = 0;
    public final InterfaceC623690ORo a;
    public final String b;
    public final String c;
    public final String d;
    public final JSONObject e;
    public final RunnableC625220OXl f;
    public final C980250bVU g;

    @Override // X.InterfaceC623690ORo
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        return this.a.add(disposable);
    }

    @Override // X.InterfaceC623690ORo
    public final void clearDisposable() {
        this.a.clearDisposable();
    }

    @Override // X.InterfaceC623690ORo
    public final void remove(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.remove(disposable);
    }

    public final void LIZJ() {
        RunnableC625220OXl runnableC625220OXl = this.f;
        if (runnableC625220OXl != null) {
            QmiHandler.removeCallbacks2(UtilityKotlinExtentionsKt.LIZIZ, runnableC625220OXl);
        }
        clearDisposable();
        ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.redpacket.load", this.g);
    }

    public final void LIZIZ(boolean z) {
        if (z) {
            LIZLLL(true);
        }
        ECLiveHybridUtil.registerJsEventSubscriber("ecom.redpacket.load", this.g);
    }

    public final void LIZ(ECRedPacketResponse eCRedPacketResponse) {
        Long expireDuration;
        if (eCRedPacketResponse != null && (expireDuration = eCRedPacketResponse.getExpireDuration()) != null) {
            long jLongValue = expireDuration.longValue();
            RunnableC625220OXl runnableC625220OXl = this.f;
            long j = jLongValue * 1000;
            if (runnableC625220OXl != null) {
                TransmitHandler transmitHandler = UtilityKotlinExtentionsKt.LIZIZ;
                QmiHandler.removeCallbacks2(transmitHandler, runnableC625220OXl);
                transmitHandler.postDelayed(runnableC625220OXl, j);
                return;
            }
            return;
        }
        LIZLLL(false);
    }

    public final void LIZLLL(boolean z) {
        long j;
        float fNextFloat = new Random().nextFloat();
        if (z) {
            j = (long) ((4 + (fNextFloat * 2)) * 1000);
        } else {
            j = 1000 * (((long) (fNextFloat * 420)) + 180);
        }
        RunnableC625220OXl runnableC625220OXl = this.f;
        if (runnableC625220OXl != null) {
            TransmitHandler transmitHandler = UtilityKotlinExtentionsKt.LIZIZ;
            QmiHandler.removeCallbacks2(transmitHandler, runnableC625220OXl);
            transmitHandler.postDelayed(runnableC625220OXl, j);
        }
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0OXl] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0bVU] */
    public C0OXZ(C2346411GmK ecContext) {
        C624810OVw c624810OVw = new C624810OVw();
        Intrinsics.checkNotNullParameter(ecContext, "ecContext");
        this.a = c624810OVw;
        this.b = ecContext.pl1().getValue();
        this.c = ecContext.Zk1().getValue();
        this.d = ecContext.al1().getValue();
        this.e = C470860IRt.LIZ(ecContext.il1().getValue());
        this.f = new Runnable() { // from class: X.0OXl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strOptString;
                String strOptString2;
                C0OXZ c0oxz = this.a;
                JSONObject jSONObject = c0oxz.e;
                final String str = null;
                if (jSONObject != null) {
                    strOptString = jSONObject.optString("ad_adv_id");
                } else {
                    strOptString = null;
                }
                String str2 = c0oxz.b;
                JSONObject jSONObject2 = c0oxz.e;
                if (jSONObject2 != null) {
                    strOptString2 = jSONObject2.optString("ad_room_id");
                } else {
                    strOptString2 = null;
                }
                if (Intrinsics.areEqual(str2, strOptString2)) {
                    str = strOptString;
                }
                final String str3 = c0oxz.b;
                final String str4 = c0oxz.c;
                final String str5 = c0oxz.d;
                String str6 = C0OY9.LIZ;
                Disposable disposableSubscribe = C0OY9.LIZIZ(C0OYD.LJJJI, new InterfaceC19884712kM<ECRedPacketResponse>() { // from class: X.0OXm
                    public final /* synthetic */ String LJ = ProfileManager.VERSION;

                    @Override // X.InterfaceC19884712kM
                    public final C21386718g2<ECRedPacketResponse> execute() {
                        FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
                        filterNullArrayList.add(C19884912kO.LIZ("room_id", str3));
                        filterNullArrayList.add(C19884912kO.LIZ("author_id", str4));
                        filterNullArrayList.add(C19884912kO.LIZ("sec_author_id", str5));
                        String str7 = str;
                        String str8 = "";
                        if (str7 == null) {
                            str7 = "";
                        }
                        filterNullArrayList.add(C19884912kO.LIZ("adv_id", str7));
                        String str9 = this.LJ;
                        if (str9 != null) {
                            str8 = str9;
                        }
                        filterNullArrayList.add(C19884912kO.LIZ("redpack_type", str8));
                        return C0OY9.LIZJ((ECApiData) GsonProtectorUtils.fromJson(C19871112iA.LIZ, C0OY9.LIZLLL(C0OYD.LJJJI, filterNullArrayList), ECRedPacketResponse.class), C19884412kJ.LIZ(filterNullArrayList), null);
                    }
                }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(c0oxz, 51), 21), new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(c0oxz, 52), 21));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                C623660ORl.LIZ(disposableSubscribe, c0oxz);
            }
        };
        this.g = new IECJsEventSubscriber() { // from class: X.0bVU
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                RunnableC625220OXl runnableC625220OXl = this.LIZ.f;
                long jOptInt = params.optInt("delay_seconds", 0) * 1000;
                if (runnableC625220OXl != null) {
                    TransmitHandler transmitHandler = UtilityKotlinExtentionsKt.LIZIZ;
                    QmiHandler.removeCallbacks2(transmitHandler, runnableC625220OXl);
                    transmitHandler.postDelayed(runnableC625220OXl, jOptInt);
                }
            }
        };
    }
}
