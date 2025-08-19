package com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.betadownload;

import X.C19604111gC;
import X.C19612611hZ;
import X.C19619511ig;
import X.C19634211l3;
import Y.AConsumerS126S0100000_39;
import Y.AOSubscribeS0S0201100_39;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.gamecp.business.gamedetail.component.orderbutton.AudienceOrderEffect;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sve_core.Store;
import com.bytedance.ies.sve_core.WidgetEffect;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public abstract class NewBetaDownloadCommonEffect extends WidgetEffect {
    public final CompositeDisposable d;
    public boolean e;

    @Override // com.bytedance.ies.sve_core.WidgetEffect
    public final void LIZJ() {
        if (!this.d.isDisposed()) {
            this.d.dispose();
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
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.com3.con31.betadownload.NewBetaDownloadCommonEffect", "gcomp", "java/lang/Throwable", ProfileManager.VERSION);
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
    public NewBetaDownloadCommonEffect(Store store) {
        super(store);
        Intrinsics.checkNotNullParameter(store, "store");
        this.d = new CompositeDisposable();
    }

    public final void LJ(Context context, Function0<Unit> loginSuccess) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(loginSuccess, "loginSuccess");
        if (!HostProxy.getHostService().getUserService().isLogin()) {
            this.d.add(HostProxy.getHostService().getUserService().user().LIZIZ(context, new C19604111gC(new C19612611hZ())).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(loginSuccess, (Function0<Unit>) 102), 34), new AConsumerS126S0100000_39((Function1) AFLambdaS378S0000000_20.get$arr$(6), 34)));
        } else {
            loginSuccess.invoke();
        }
    }

    public final Observable<Pair<Boolean, String>> LJI(Context ctx, int i, long j) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Observable<Pair<Boolean, String>> observableCreate = Observable.create(new AOSubscribeS0S0201100_39(i, this, ctx, j, 0));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }
}
