package Y;

import X.AbstractC20719615vj;
import X.C1835810xlQ;
import X.C18B4;
import X.C1900360zRX;
import X.C20525315Dc;
import X.C20719515vi;
import X.C21629419e5;
import X.C502410JgK;
import X.C520050KKy;
import X.InterfaceC20599315cK;
import X.InterfaceC20610315e6;
import X.InterfaceC20645315jk;
import X.InterfaceC20694015rb;
import X.InterfaceC20848416bP;
import android.content.Context;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.port.internal.MainActivityCallback;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.tc21.ShareTC21ServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class AObjectS203S0200000_42 implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final Object invoke$0(AObjectS203S0200000_42 aObjectS203S0200000_42, Object obj) {
        return ((ECBaseDialogFragment) aObjectS203S0200000_42.l0).lambda$callDispatcher$0((InterfaceC20599315cK) aObjectS203S0200000_42.l1, (IAdapterService) obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$1(AObjectS203S0200000_42 aObjectS203S0200000_42, Object obj) {
        final int i;
        final String str;
        final C1900360zRX c1900360zRX = (C1900360zRX) aObjectS203S0200000_42.l0;
        final InterfaceC20694015rb interfaceC20694015rb = (InterfaceC20694015rb) aObjectS203S0200000_42.l1;
        AbstractC20719615vj abstractC20719615vj = (AbstractC20719615vj) obj;
        if (abstractC20719615vj instanceof C20719515vi) {
            C20719515vi c20719515vi = (C20719515vi) abstractC20719615vj;
            i = c20719515vi.LIZIZ;
            str = c20719515vi.LIZLLL;
        } else {
            i = 0;
            str = "";
        }
        Task.callInBackground(new Callable() { // from class: X.15ra
            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = i;
                String str2 = str;
                C1900360zRX c1900360zRX2 = c1900360zRX;
                InterfaceC20694015rb interfaceC20694015rb2 = interfaceC20694015rb;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("decodeFancyQrCode onResult() called with: type = [");
                sb.append(i2);
                sb.append("], result = [");
                sb.append(str2);
                sb.append("]");
                CrashlyticsWrapper.log(4, "CommandObserver", StringBuilderCache.release(sb));
                if (i2 == 121) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("PicHidden, hidden code: ");
                    sb2.append(str2);
                    CrashlyticsWrapper.log(4, "CommandObserver", StringBuilderCache.release(sb2));
                    if (interfaceC20694015rb2 != null) {
                        interfaceC20694015rb2.LIZ(3, str2);
                        return null;
                    }
                    return null;
                }
                String str3 = "";
                if (i2 == 0) {
                    try {
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bac.ex.hid2", "gallref7", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    if (SettingsManager.getInstance().getIntValue("hidden_picture_reflow", 1) == 1) {
                        CrashlyticsWrapper.log(4, "CommandObserver", "PicHidden, switch open");
                        String strLIZLLL = ShareTC21ServiceImpl.LJFF().LIZLLL(UGFileUtilsKt.getExternalBitmap(c1900360zRX2.LIZIZ));
                        if (strLIZLLL == null) {
                            C20648415kF.LIZIZ(4, new JSONObject());
                        } else {
                            str3 = strLIZLLL;
                            i2 = 3;
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("PicHidden, hidden code: ");
                        sb3.append(str3);
                        CrashlyticsWrapper.log(4, "CommandObserver", StringBuilderCache.release(sb3));
                    } else {
                        C20648415kF.LIZIZ(2, new JSONObject());
                        CrashlyticsWrapper.log(4, "CommandObserver", "PicHidden, switch close");
                    }
                    if (interfaceC20694015rb2 != null) {
                        interfaceC20694015rb2.LIZ(i2, str3);
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("PicHidden, code: ");
                    sb4.append(str3);
                    CrashlyticsWrapper.log(4, "CommandObserver", StringBuilderCache.release(sb4));
                    return null;
                }
                if (str2 != null && ShareTC21ServiceImpl.LJFF().LIZ(str2)) {
                    if (interfaceC20694015rb2 == null) {
                        return null;
                    }
                    interfaceC20694015rb2.LIZ(i2, str2);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("TC21 Picture, result:");
                    sb5.append(str2);
                    sb5.append(", type: ");
                    sb5.append(i2);
                    CrashlyticsWrapper.log(4, "CommandObserver", StringBuilderCache.release(sb5));
                    return null;
                }
                String strLIZIZ = C20716515vE.LIZIZ(C20716515vE.LJIIIZ(str2));
                if (!TextUtils.isEmpty(strLIZIZ)) {
                    str3 = strLIZIZ;
                }
                if (interfaceC20694015rb2 == null) {
                    return null;
                }
                interfaceC20694015rb2.LIZ(i2, str3);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("Normal Picture, code:");
                sb6.append(str3);
                sb6.append(", type: ");
                sb6.append(i2);
                CrashlyticsWrapper.log(4, "CommandObserver", StringBuilderCache.release(sb6));
                return null;
            }
        });
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(final AObjectS203S0200000_42 aObjectS203S0200000_42, Object obj) {
        String str = (String) obj;
        if (str != null) {
            InterfaceC20848416bP interfaceC20848416bP = (InterfaceC20848416bP) aObjectS203S0200000_42.l0;
            if (interfaceC20848416bP != null) {
                interfaceC20848416bP.LIZ(((IAVPublishService) aObjectS203S0200000_42.l1).getPublishModel(str).getCreationId());
            }
            ((IAVPublishService) aObjectS203S0200000_42.l1).addPublishCallback(new PublishCallback() { // from class: com.ss.android.ugc.aweme.live.livehostimpl.LiveHostBusiness$15$1
                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public String getTag() {
                    return null;
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onNoClickProgress(int i, PublishModel publishModel) {
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onStageUpdate(String str2, State state, PublishModel publishModel, Object obj2) {
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onStageUpdateV2(String str2, float f) {
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onProgress(int i, PublishModel publishModel) {
                    InterfaceC20848416bP interfaceC20848416bP2 = (InterfaceC20848416bP) this.this$1.l0;
                    if (interfaceC20848416bP2 != null) {
                        interfaceC20848416bP2.LIZLLL(i);
                    }
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onFinish(EndResult endResult, PublishModel publishModel) {
                    InterfaceC20848416bP interfaceC20848416bP2 = (InterfaceC20848416bP) this.this$1.l0;
                    if (interfaceC20848416bP2 != null) {
                        if (endResult instanceof C502410JgK) {
                            interfaceC20848416bP2.LIZIZ();
                            CreateBaseAwemeResponse createBaseAwemeResponse = ((C502410JgK) endResult).LIZ;
                            if (createBaseAwemeResponse instanceof CreateAwemeResponse) {
                                EventBusWrapper.postSticky(new C21629419e5(15, ((CreateAwemeResponse) createBaseAwemeResponse).aweme));
                                return;
                            }
                            return;
                        }
                        if (!(endResult instanceof C520050KKy)) {
                            return;
                        }
                        interfaceC20848416bP2.LIZJ();
                    }
                }
            }, str);
            return null;
        }
        return null;
    }

    public static final Object invoke$5(AObjectS203S0200000_42 aObjectS203S0200000_42, Object obj) {
        Context context = (Context) aObjectS203S0200000_42.l0;
        C20525315Dc c20525315Dc = (C20525315Dc) aObjectS203S0200000_42.l1;
        CallScope callScope = (CallScope) obj;
        callScope.on(4, new ARunnableS378S0100000_42(context, 29));
        return callScope.onDefault(new ARunnableS378S0100000_42(c20525315Dc, 30));
    }

    public static final Object invoke$6(AObjectS203S0200000_42 aObjectS203S0200000_42, Object obj) {
        MainActivityCallback mainActivityCallback = (MainActivityCallback) aObjectS203S0200000_42.l0;
        PublishModel publishModel = (PublishModel) aObjectS203S0200000_42.l1;
        CallScope callScope = (CallScope) obj;
        mainActivityCallback.getClass();
        callScope.on(4, new ARunnableS173S0200000_42(mainActivityCallback, publishModel, 2));
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }

    public static final Object invoke$3(AObjectS203S0200000_42 aObjectS203S0200000_42, Object obj) throws JSONException {
        C18B4 c18b4 = (C18B4) aObjectS203S0200000_42.l0;
        InterfaceC20645315jk interfaceC20645315jk = (InterfaceC20645315jk) aObjectS203S0200000_42.l1;
        C1835810xlQ c1835810xlQ = (C1835810xlQ) obj;
        c18b4.getClass();
        JSONObject jSONObjectLJIIIIZZ = C18B4.LJIIIIZZ(c1835810xlQ);
        try {
            if (c1835810xlQ.LIZ == 0 && c1835810xlQ.LIZIZ == 0 && c1835810xlQ.LIZLLL == 0) {
                jSONObjectLJIIIIZZ.put("result", true);
                interfaceC20645315jk.onSuccess(jSONObjectLJIIIIZZ);
            } else {
                jSONObjectLJIIIIZZ.put("result", false);
                interfaceC20645315jk.onFailure(jSONObjectLJIIIIZZ);
            }
            return null;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.liv15", "lam30grmem1lifofan1", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static final Object invoke$4(AObjectS203S0200000_42 aObjectS203S0200000_42, Object obj) {
        List list = (List) aObjectS203S0200000_42.l0;
        InterfaceC20610315e6 interfaceC20610315e6 = (InterfaceC20610315e6) aObjectS203S0200000_42.l1;
        Single list2 = Observable.fromIterable(list).map(new AFunctionS240S0000000_42(3)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).toList();
        AConsumerS287S0200000_42 aConsumerS287S0200000_42 = new AConsumerS287S0200000_42(interfaceC20610315e6, (List) obj, 6);
        Objects.requireNonNull(interfaceC20610315e6);
        list2.subscribe(aConsumerS287S0200000_42, new AConsumerS129S0100000_42(interfaceC20610315e6, 73));
        return null;
    }

    public AObjectS203S0200000_42(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
