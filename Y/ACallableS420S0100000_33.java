package Y;

import X.C1665790tLC;
import X.C1676990tdG;
import X.C1682500tm9;
import X.C2247371Cqy;
import X.C776330UQq;
import X.InterfaceC1653220t0v;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.commercialize.ab.AdQuickSlideExpII;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.AdModelServiceImpl;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.aliencard.AlienCardViewHolder;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.feed.greet.IMGreetCardComponent;
import com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.FeedInteractStickerManager;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public class ACallableS420S0100000_33 implements Callable {
    public final int $t;
    public Object l0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS420S0100000_33 aCallableS420S0100000_33) throws JSONException {
        if (!((AlienCardViewHolder) aCallableS420S0100000_33.l0).u4) {
            AlienCardViewHolder alienCardViewHolder = (AlienCardViewHolder) aCallableS420S0100000_33.l0;
            alienCardViewHolder.getClass();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("cellVisibleTime", System.currentTimeMillis());
            alienCardViewHolder.LJLLI("cellVisible", jSONObject);
            alienCardViewHolder.u4 = true;
        }
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS420S0100000_33 aCallableS420S0100000_33) {
        C1682500tm9.LIZ("fetchCardIfNeeded: 请求插入打招呼卡片");
        if (!C2247371Cqy.LIZ.LIZLLL()) {
            C1682500tm9.LIZ("fetchCardIfNeeded: 不满足推荐页打招呼卡片频控");
        }
        ((IMGreetCardComponent) aCallableS420S0100000_33.l0).fetchCard(new C1676990tdG(BusinessIdModel.IM_GREET_CARD.getBusinessId(), "im_greet_card", 1), AFLambdaS391S0000000_33.get$arr$(159));
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS420S0100000_33 aCallableS420S0100000_33) {
        if (AdQuickSlideExpII.LIZ()) {
            int iLIZJ = ((C776330UQq) AdQuickSlideExpII.LIZIZ.getValue()).LIZJ();
            for (int i = 0; i < iLIZJ; i++) {
                if (i < ((List) aCallableS420S0100000_33.l0).size() && ((Aweme) ((List) aCallableS420S0100000_33.l0).get(i)).isAd() && !((Aweme) ((List) aCallableS420S0100000_33.l0).get(i)).isLive()) {
                    AdModelServiceImpl adModelServiceImpl = AdModelServiceImpl.LIZ;
                    AdModelServiceImpl.LIZJ(((Aweme) ((List) aCallableS420S0100000_33.l0).get(i)).getAid(), null);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS420S0100000_33 aCallableS420S0100000_33) {
        String strLIZ;
        String string;
        FeedInteractStickerManager feedInteractStickerManager = (FeedInteractStickerManager) aCallableS420S0100000_33.l0;
        IPlayerManager iPlayerManager = feedInteractStickerManager.LJFF;
        Object objFromJson = null;
        if (iPlayerManager != null) {
            Intrinsics.checkNotNull(iPlayerManager);
            strLIZ = iPlayerManager.LJI(FeedInteractStickerManager.LJIIZILJ);
            if (strLIZ == null) {
                IPlayerManager iPlayerManager2 = feedInteractStickerManager.LJFF;
                Intrinsics.checkNotNull(iPlayerManager2);
                strLIZ = iPlayerManager2.LJI(FeedInteractStickerManager.LJIJ);
            }
            if (strLIZ == null) {
                IPlayerManager iPlayerManager3 = feedInteractStickerManager.LJFF;
                Intrinsics.checkNotNull(iPlayerManager3);
                strLIZ = iPlayerManager3.LJI(FeedInteractStickerManager.LJIJI);
            }
        } else {
            InterfaceC1653220t0v interfaceC1653220t0v = feedInteractStickerManager.LJI;
            if (interfaceC1653220t0v != null) {
                strLIZ = C1665790tLC.LIZ(interfaceC1653220t0v, FeedInteractStickerManager.LJIIZILJ);
                if (strLIZ == null) {
                    strLIZ = C1665790tLC.LIZ(feedInteractStickerManager.LJI, FeedInteractStickerManager.LJIJ);
                }
                if (strLIZ == null) {
                    strLIZ = C1665790tLC.LIZ(feedInteractStickerManager.LJI, FeedInteractStickerManager.LJIJI);
                }
            } else {
                strLIZ = null;
            }
        }
        if (!TextUtils.isEmpty(strLIZ)) {
            try {
                string = JSONObjectProtectorUtils.getString(new JSONObject(JSONObjectProtectorUtils.getString(new JSONObject(strLIZ), FeedInteractStickerManager.LJIJJ)), FeedInteractStickerManager.LJIJJLI);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.st.inf2.int3.con9.fee42", "gplad", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                string = null;
            }
            try {
                objFromJson = GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), string, new TypeToken<ArrayList<InteractStickerStruct>>() { // from class: X.0Ff5
                }.getType());
                return objFromJson;
            } catch (JsonSyntaxException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.st.inf2.int3.con9.fee42", "gplad", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        return objFromJson;
    }

    public ACallableS420S0100000_33(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
