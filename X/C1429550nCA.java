package X;

import Y.AFunctionS12S1400000_30;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.NameValuePair;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.action.ActionMethod;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@ActionMethod("webcast_inroom_fetch")
/* renamed from: X.0nCA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1429550nCA extends AbstractC1429590nCE<JSONObject> {
    public Disposable LIZJ;

    public static void LJFF(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        Room currentRoom = ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom();
        if (currentRoom != null) {
            try {
                jSONObject.put("room_id", String.valueOf(currentRoom.getId()));
                jSONObject.put("anchor_id", currentRoom.getOwnerUserIdString());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.act1.ins3.fet9", "apub1p", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static List<NameValuePair> LJI(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                arrayList.add(new NameValuePair(next, jSONObject.optString(next, "")));
            }
        }
        return arrayList;
    }

    @Override // X.AbstractC1429590nCE
    public final void LIZJ(Map<String, Object> map) throws Throwable {
        String lowerCase;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        HashMap map2 = (HashMap) map;
        String strValueOf = String.valueOf(map2.get("url"));
        Object obj = map2.get("method");
        if (obj != null) {
            lowerCase = obj.toString().toLowerCase();
        } else {
            lowerCase = "post";
        }
        Object obj2 = map2.get("headers");
        JSONObject jSONObject3 = null;
        if (obj2 != null) {
            jSONObject = new JSONObject(obj2.toString());
        } else {
            jSONObject = null;
        }
        Object obj3 = map2.get("params");
        if (obj3 != null) {
            jSONObject2 = new JSONObject(obj3.toString());
        } else {
            jSONObject2 = null;
        }
        Object obj4 = map2.get("data");
        if (obj4 != null) {
            jSONObject3 = new JSONObject(obj4.toString());
        }
        Single.just(lowerCase).subscribeOn(Schedulers.io()).map(new AFunctionS12S1400000_30(this, strValueOf, jSONObject2, jSONObject3, jSONObject, 1)).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<JSONObject>() { // from class: X.0nCC
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable disposable) {
                this.a.LIZJ = disposable;
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable th) {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a781));
                this.a.LIZ(th);
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(JSONObject jSONObject4) {
                JSONObject jSONObject5 = jSONObject4;
                try {
                    JSONObject jSONObject6 = JSONObjectProtectorUtils.getJSONObject(jSONObject5, "data");
                    if (JSONObjectProtectorUtils.getInt(jSONObject5, "status_code") == 0) {
                        C1429650nCK.LIZIZ().LIZ(JSONObjectProtectorUtils.getString(jSONObject6, "schema"), null);
                    } else {
                        ToastUtil.centerToast(JSONObjectProtectorUtils.getString(jSONObject6, "prompts"));
                    }
                    this.a.LIZIZ(jSONObject5);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.act1.ins3.FetchAction$1", "osu", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    this.a.LIZ(e);
                }
            }
        });
    }

    public static String LJ(String str, JSONObject jSONObject) {
        C1440650nU4 c1440650nU4 = new C1440650nU4(str);
        Iterator it = ((ArrayList) LJI(jSONObject)).iterator();
        while (it.hasNext()) {
            NameValuePair nameValuePair = (NameValuePair) it.next();
            c1440650nU4.LIZLLL(nameValuePair.getName(), nameValuePair.getValue());
        }
        return c1440650nU4.LJ();
    }
}
