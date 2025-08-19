package X;

import android.widget.ImageView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.AnchorLocationPoiInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0odR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1484900odR {
    public static boolean LIZIZ(C265080AKh c265080AKh) {
        AnchorLocationPoiInfo anchorLocationPoiInfo;
        if (c265080AKh == null || (anchorLocationPoiInfo = c265080AKh.p) == null || !anchorLocationPoiInfo.getEnabled() || anchorLocationPoiInfo.getPoiId() <= 0) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static void LIZLLL(long j) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("action_type", "click");
        linkedHashMap.put("duration", String.valueOf(j / 1000));
        MiddlewareLiveLogger.inst().sendLog("livesdk_room_detail_audience_show_duration", linkedHashMap, IRoom.class, C274780Aj3.class);
    }

    public static void LJ(C265080AKh c265080AKh, ImageView imageView) {
        if (Intrinsics.areEqual(c265080AKh.f1345m, Boolean.TRUE)) {
            imageView.setImageResource(R.drawable.__res_0x7f087132);
        } else {
            if (!Intrinsics.areEqual(c265080AKh.f1345m, Boolean.FALSE)) {
                return;
            }
            imageView.setImageResource(R.drawable.__res_0x7f087133);
        }
    }

    public static void LIZJ(String str, String str2, List list, boolean z, boolean z2) {
        Object obj;
        String str3;
        String str4;
        String second;
        Pair<Integer, String> livePushOpenType;
        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("enter_method", "room_introduction");
        pairArr[1] = TuplesKt.to("appointment_id", str2);
        String str5 = "0";
        if (z2) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[2] = TuplesKt.to("is_able_click", obj);
        if (z2) {
            str3 = "booking";
        } else {
            str3 = "cancel";
        }
        pairArr[3] = TuplesKt.to("booking_status", str3);
        if (list != null && !list.isEmpty()) {
            str4 = "multiple";
        } else {
            str4 = "single";
        }
        pairArr[4] = TuplesKt.to("announce_type", str4);
        IMiddlewareHostBusiness iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.getService(IMiddlewareHostBusiness.class);
        if (iMiddlewareHostBusiness == null || (livePushOpenType = iMiddlewareHostBusiness.getLivePushOpenType()) == null || (second = livePushOpenType.getSecond()) == null) {
            second = "";
        }
        pairArr[5] = TuplesKt.to("push_open_type", second);
        if (z) {
            str5 = ProfileManager.VERSION;
        }
        pairArr[6] = TuplesKt.to("is_anchor", str5);
        middlewareLiveLoggerInst.sendLog(str, MapsKt__MapsKt.mutableMapOf(pairArr), C274780Aj3.class, IRoom.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v2, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r37v0, types: [android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r37v1, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r37v2, types: [android.view.View] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(final com.bytedance.android.live.base.model.message.IRoomIntroMessage r32, android.view.View r33, com.facebook.drawee.view.SimpleDraweeView r34, android.view.ViewGroup r35, android.widget.TextView r36, android.widget.TextView r37, X.C1588990rLK r38, final boolean r39, X.InterfaceC1588880rL9 r40, android.view.ViewGroup r41, com.bytedance.android.live.core.widget.HSImageView r42, android.widget.TextView r43, final com.bytedance.ies.sdk.widgets.DataCenter r44) {
        /*
            Method dump skipped, instructions count: 1248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1484900odR.LIZ(com.bytedance.android.live.base.model.message.IRoomIntroMessage, android.view.View, com.facebook.drawee.view.SimpleDraweeView, android.view.ViewGroup, android.widget.TextView, android.widget.TextView, X.0rLK, boolean, X.0rL9, android.view.ViewGroup, com.bytedance.android.live.core.widget.HSImageView, android.widget.TextView, com.bytedance.ies.sdk.widgets.DataCenter):void");
    }
}
