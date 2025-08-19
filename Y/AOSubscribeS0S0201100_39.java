package Y;

import X.C19545011Sb;
import X.C19612511hY;
import X.C19619511ig;
import X.C19634211l3;
import X.InterfaceC19612711ha;
import android.content.Context;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.betasignupbutton.NewBetaApplySignUpEffect;
import com.bytedance.android.gamecp.business.gamedetail.component.orderbutton.AudienceOrderEffect;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class AOSubscribeS0S0201100_39 implements ObservableOnSubscribe {
    public final int $t;
    public int i2;
    public long j3;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Pair<Boolean, String>> observableEmitter) throws JSONException {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void subscribe$0(Y.AOSubscribeS0S0201100_39 r34, final io.reactivex.ObservableEmitter r35) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AOSubscribeS0S0201100_39.subscribe$0(Y.AOSubscribeS0S0201100_39, io.reactivex.ObservableEmitter):void");
    }

    public static final void subscribe$1(AOSubscribeS0S0201100_39 aOSubscribeS0S0201100_39, final ObservableEmitter emitter) throws JSONException {
        Long roomId;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        if (aOSubscribeS0S0201100_39.i2 == 1) {
            emitter.onNext(new Pair(Boolean.TRUE, "has reserved"));
            return;
        }
        C19619511ig c19619511ig = (C19619511ig) ((NewBetaApplySignUpEffect) aOSubscribeS0S0201100_39.l0).useConstant(C19634211l3.LIZIZ);
        AudienceOrderEffect.Companion companion = AudienceOrderEffect.i;
        Context context = (Context) aOSubscribeS0S0201100_39.l1;
        String str = c19619511ig.LIZLLL;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = c19619511ig.LIZ;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = c19619511ig.LJJLIL;
        if (str4 == null) {
            str4 = "";
        }
        JSONObject jSONObject = new JSONObject();
        String strValueOf = String.valueOf(c19619511ig.LJIIJ);
        String str5 = c19619511ig.LJIIL;
        if (str5 == null) {
            str5 = "";
        }
        C19545011Sb c19545011Sb = new C19545011Sb("", str3, str4, jSONObject, strValueOf, str5, c19619511ig.LIZLLL, 0, null, null, 1920);
        C19612511hY c19612511hY = new C19612511hY("game_test", 0, c19619511ig.LIZJ, false);
        JSONObject jSONObject2 = new JSONObject();
        long j = aOSubscribeS0S0201100_39.j3;
        try {
            String str6 = c19619511ig.LIZLLL;
            if (str6 != null) {
                str2 = str6;
            }
            jSONObject2.put("promoter_id", str2);
            int i = c19619511ig.LJIIJ;
            long jLongValue = 0;
            if (i != 0) {
                if (i == 1) {
                    jLongValue = AudienceOrderEffect.Companion.LJIIJJI(c19619511ig.LJIIL);
                }
            } else {
                Long lValueOf = Long.valueOf(AudienceOrderEffect.Companion.LJIIJJI(c19619511ig.LJ));
                if (lValueOf.longValue() == 0 && 0 == 0) {
                    Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
                    if (roomLIZJ != null && (roomId = roomLIZJ.getRoomId()) != null) {
                        jLongValue = roomId.longValue();
                    }
                } else {
                    jLongValue = lValueOf.longValue();
                }
            }
            jSONObject2.put("content_id", jLongValue);
            jSONObject2.put(Scene.SCENE_SERVICE, c19619511ig.LJIIJ);
            jSONObject2.put("sub_scene", "game_test");
            jSONObject2.put("is_rsvp", c19619511ig.LJJIIJ);
            jSONObject2.put("promote_instance_id", c19619511ig.LJJIIZ);
            jSONObject2.put("game_platform", j);
            jSONObject2.put("need_show_success_notice_native", false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.con31.bet2.NewBetaApplySignUpEffect$orderGame$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            GameCPLogger.LIZIZ("NewBetaApplySignUpEffect", "orderGame build param error");
        }
        companion.LJII(context, str, c19545011Sb, c19612511hY, jSONObject2, new InterfaceC19612711ha() { // from class: X.11Ve
            @Override // X.InterfaceC19612711ha
            public final void LIZJ() {
            }

            @Override // X.InterfaceC19612711ha
            public final void onSuccess(JSONObject jSONObject3) {
                emitter.onNext(new Pair<>(Boolean.TRUE, "success"));
            }

            @Override // X.InterfaceC19612711ha
            public final void LIZ(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                GameCPLogger.LIZIZ("NewBetaApplySignUpEffect", String.valueOf(throwable));
                if (C19713611xr.LIZ(throwable) == 4014137) {
                    emitter.onNext(new Pair<>(Boolean.TRUE, "onFail_4014137"));
                } else {
                    emitter.onNext(new Pair<>(Boolean.FALSE, throwable.getMessage()));
                }
            }
        });
    }

    public AOSubscribeS0S0201100_39(int i, Object obj, Object obj2, long j, int i2) {
        this.$t = i2;
        this.i2 = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.j3 = j;
    }
}
