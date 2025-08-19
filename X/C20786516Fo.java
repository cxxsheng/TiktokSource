package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.initializer.bridge.EventType;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.SifAdSdkServiceImpl;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.main.MainActivity;
import com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.sticker.data.GrootDetailInfoStruct;
import com.ss.android.ugc.aweme.sticker.data.GrootModelResultStruct;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16Fo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public class C20786516Fo implements InterfaceC765180TtB {
    public Class<? extends FragmentActivity> LIZ = MainActivity.class;

    public final int LIZ() {
        return AppContextManager.INSTANCE.getAppId();
    }

    public final String LIZIZ() {
        return AppContextManager.INSTANCE.getBussinessVersionName();
    }

    public final String LIZJ() {
        return AppContextManager.INSTANCE.getChannel();
    }

    public final Class<? extends FragmentActivity> LJ() {
        Class<? extends FragmentActivity> cls = this.LIZ;
        if (cls == null) {
            return MainActivity.class;
        }
        return cls;
    }

    public final int LJFF() {
        return (int) AppContextManager.INSTANCE.getUpdateVersionCode();
    }

    public final Class<? extends FragmentActivity> LIZLLL() {
        return LiveOuterService.LLLLLLIL().getLivePlayActivityClass();
    }

    public final boolean LJII() {
        for (Activity activity : ActivityStack.getActivityStack()) {
            if (activity.getClass().equals(LJ())) {
                return true;
            }
        }
        return false;
    }

    public final void LJIIIIZZ(Activity activity, String str) {
        C2249061Cth.LIZLLL();
        C2249061Cth c2249061Cth = C2249061Cth.LJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://aweme/detail/");
        sb.append(str);
        C1B0H c1b0h = new C1B0H(StringBuilderCache.release(sb));
        c1b0h.LIZIZ("query_aweme_mode", "from_local");
        c1b0h.LIZIZ("com.ss.android.ugc.aweme.intent.extra.EVENT_TYPE", "upload");
        c2249061Cth.LJI(activity, c1b0h.LIZJ());
    }

    public final void LJIIIZ(FragmentActivity activity, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (str != null) {
            C20801216Lf.LIZ(AppContextManager.INSTANCE.getApplicationContext(), InterfaceC20787316Fw.class);
            if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "153070", false, 2, (Object) null)) {
                StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "153071", false, 2, (Object) null);
            }
        }
    }

    public final void LJI(String str, String str2, String str3, GrootModelResultStruct<GrootDetailInfoStruct> grootModelResultStruct, boolean z, CreateBaseAwemeResponse createBaseAwemeResponse) throws JSONException {
        List<GrootDetailInfoStruct> aiLabGrootInfos;
        if ("publish_success".equals(str2) && (createBaseAwemeResponse instanceof CreateAwemeResponse)) {
            EventBusWrapper.postSticky(new C21629419e5(15, ((CreateAwemeResponse) createBaseAwemeResponse).aweme));
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        if (grootModelResultStruct != null && (aiLabGrootInfos = grootModelResultStruct.getAiLabGrootInfos()) != null && !aiLabGrootInfos.isEmpty()) {
            aiLabGrootInfos.remove(aiLabGrootInfos.size() - 1);
        }
        try {
            jSONObject.put("code", 1);
            jSONObject.put("data", jSONObject2);
            jSONObject2.put("reactId", str);
            jSONObject2.put("eventName", str2);
            jSONObject2.put("data", jSONObject3);
            jSONObject3.put("cover_image_uri", str3);
            jSONObject3.put("groot_model_result", GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), grootModelResultStruct));
            jSONObject3.put("shoot_enter_from", "groot_page");
            jSONObject3.put("has_identification_hashtag", z);
            EventBusWrapper.post(new C1225040hsJ(jSONObject));
            Rifle.getInstance().dispatchEvent(EventType.BROADCAST, new C1543970qAi(jSONObject, true));
            SifAdSdkServiceImpl.LJIIJJI().LJIIIIZZ(com.bytedance.android.ad.bridges.event.EventType.BROADCAST, new C1513180pN3(jSONObject3));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ini2.avs8", "gro5h5cal1", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
