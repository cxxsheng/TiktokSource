package com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.betasignupbutton;

import X.C0X5B;
import X.C12BW;
import X.C19604111gC;
import X.C19612611hZ;
import X.C19619511ig;
import X.C19621711j2;
import X.C19621811j3;
import X.C19634211l3;
import X.InterfaceC19618211iT;
import Y.AConsumerS126S0100000_39;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.gamedetail.component.orderbutton.AudienceOrderEffect;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sve_core.Store;
import com.bytedance.ies.sve_core.WidgetEffect;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class NewBetaApplySignUpEffect extends WidgetEffect implements C12BW {
    public final /* synthetic */ C0X5B d;
    public final CompositeDisposable e;
    public boolean f;
    public boolean g;

    @Override // X.C12BW
    public final void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.d.autoDispose(disposable);
    }

    @Override // com.bytedance.ies.sve_core.WidgetEffect
    public final void LIZJ() {
        if (!this.e.isDisposed()) {
            this.e.dispose();
        }
    }

    public final Map<String, String> LJFF() {
        boolean z;
        boolean z2;
        String str;
        boolean z3;
        String string;
        JSONObject jSONObject;
        String strOptString;
        String str2 = "";
        Long roomId = null;
        C19619511ig c19619511ig = (C19619511ig) this.c.bl1(C19634211l3.LIZIZ, null);
        String str3 = c19619511ig.LJJLIIIJILLIZJL;
        try {
            if (TextUtils.isEmpty(str3) && !TextUtils.isEmpty(c19619511ig.LJI)) {
                String str4 = c19619511ig.LJI;
                if (str4 != null) {
                    jSONObject = new JSONObject(str4);
                } else {
                    jSONObject = null;
                }
                if (jSONObject == null || (strOptString = jSONObject.optString("dygame_track_context")) == null) {
                    strOptString = "";
                }
                String strOptString2 = new JSONObject(strOptString).optString("promote_scene_sub", "");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                str3 = strOptString2;
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.com3.con31.bet2.new40", "gcomp", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i = c19619511ig.LJIIJ;
        long jLongValue = 0;
        boolean z4 = false;
        if (i != 0) {
            if (i == 1) {
                jLongValue = AudienceOrderEffect.Companion.LJIIJJI(c19619511ig.LJIIL);
            }
        } else {
            Long lValueOf = Long.valueOf(AudienceOrderEffect.Companion.LJIIJJI(c19619511ig.LJ));
            if (lValueOf.longValue() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                lValueOf = null;
            }
            if (lValueOf != null) {
                jLongValue = lValueOf.longValue();
            } else {
                Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
                if (roomLIZJ != null) {
                    roomId = roomLIZJ.getRoomId();
                }
                if (roomId != null) {
                    jLongValue = roomId.longValue();
                }
            }
        }
        linkedHashMap.put("content_id", String.valueOf(jLongValue));
        String str5 = c19619511ig.LIZ;
        if (str5 == null) {
            str5 = "";
        }
        linkedHashMap.put("game_id", str5);
        linkedHashMap.put(Scene.SCENE_SERVICE, String.valueOf(c19619511ig.LJIIJ));
        if (c19619511ig.LJIIJJI.length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            str = c19619511ig.LJIIJJI;
        } else {
            String str6 = c19619511ig.LIZLLL;
            if (str6 != null) {
                if (str6.length() > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    z4 = true;
                }
            }
            if (!z4) {
                str = "";
            } else {
                str = c19619511ig.LIZLLL;
            }
        }
        linkedHashMap.put("author_id", str);
        linkedHashMap.put("start_time", String.valueOf(System.currentTimeMillis() / 1000));
        String str7 = c19619511ig.LJ;
        if (str7 == null) {
            str7 = "";
        }
        linkedHashMap.put("room_id", str7);
        String str8 = c19619511ig.LJIIL;
        if (str8 == null) {
            str8 = "";
        }
        linkedHashMap.put("video_id", str8);
        String str9 = c19619511ig.LJJLIL;
        if (str9 == null) {
            str9 = "";
        }
        linkedHashMap.put("game_name", str9);
        String str10 = c19619511ig.LJIIIZ;
        if (str10 == null) {
            str10 = "";
        }
        linkedHashMap.put("start_page", str10);
        String str11 = c19619511ig.LJJIIZ;
        if (str11 == null) {
            str11 = "";
        }
        linkedHashMap.put("promote_instance_id", str11);
        linkedHashMap.put("biz_id", c19619511ig.LJIL);
        linkedHashMap.put("biz_type", String.valueOf(c19619511ig.LJIJJLI));
        Integer num = c19619511ig.LJJII;
        if (num != null && (string = num.toString()) != null) {
            str2 = string;
        }
        linkedHashMap.put("biz_mode", str2);
        linkedHashMap.put("promote_scene_sub", str3);
        return linkedHashMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewBetaApplySignUpEffect(Store store) {
        super(store);
        Intrinsics.checkNotNullParameter(store, "store");
        this.d = new C0X5B();
        this.e = new CompositeDisposable();
    }

    @Override // X.InterfaceC19675411rh
    public final void LIZ(InterfaceC19618211iT action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof C19621711j2) {
            HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("new_game_beta_test_survey_submit").observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39(this, action, 42), 39));
            return;
        }
        if (!(action instanceof C19621811j3)) {
            return;
        }
        C19621811j3 c19621811j3 = (C19621811j3) action;
        if (!c19621811j3.LIZLLL) {
            ToastUtil.LIZ(R.string.__res_0x7f113561);
            return;
        }
        if (c19621811j3.LJ) {
            ToastUtil.LIZIZ(c19621811j3.LJI, 0);
            return;
        }
        try {
            LJ(((C19621811j3) action).LIZ, new ALambdaS870S0100000_39(action, 86));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.con31.bet2.new40", "rec1act", "java/lang/Exception", ProfileManager.VERSION);
            GameCPLogger.LIZIZ("NewBetaApplySignUpEffect", e.toString());
        }
    }

    public final void LJ(Context context, Function0<Unit> function0) {
        if (!HostProxy.getHostService().getUserService().isLogin()) {
            this.e.add(HostProxy.getHostService().getUserService().user().LIZIZ(context, new C19604111gC(new C19612611hZ())).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(function0, (Function0<Unit>) 114), 39), new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(108), 39)));
        } else {
            function0.invoke();
        }
    }
}
