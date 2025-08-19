package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.livehostapi.business.depend.locallife.ILiveLocalLifeService;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.locallife.core.service.LifeServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.host.ILifeBulletService;
import com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesDialogFragment;
import com.bytedance.locallife.live.model.LiveLocalLifeRoomInfo;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GcX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2340341GcX {
    public static final /* synthetic */ int LIZJ = 0;
    public final Context LIZ;
    public final String LIZIZ;

    public final void LIZ(String str) {
        ILiveLocalLifeService iLiveLocalLifeService;
        String anchorShelfSchema;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (iLiveLocalLifeService = (ILiveLocalLifeService) liveService.liveLocalLifeService(ILiveLocalLifeService.class)) != null && (anchorShelfSchema = iLiveLocalLifeService.getAnchorShelfSchema()) != null) {
            Uri.Builder builderBuildUpon = Uri.parse(anchorShelfSchema).buildUpon();
            if (C2340471Gck.LIZJ(str)) {
                builderBuildUpon.appendQueryParameter("enter_from", str);
            }
            ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
            ILifeBulletService iLifeBulletService = (ILifeBulletService) LifeServiceManager.LIZ(ILifeBulletService.class);
            Context context = this.LIZ;
            String string = builderBuildUpon.toString();
            Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
            iLifeBulletService.open(context, string, null, null);
        }
    }

    public final void LIZIZ(C1618750s7K c1618750s7K) {
        Activity activity;
        String requestId;
        String roomId;
        Pair[] pairArr = new Pair[2];
        String strLIZ = c1618750s7K.LIZ();
        String str = "";
        if (strLIZ == null) {
            strLIZ = "";
        }
        pairArr[0] = TuplesKt.to("url", strLIZ);
        pairArr[1] = TuplesKt.to("activity", String.valueOf(this.LIZ instanceof FragmentActivity));
        C2322351Foc.LIZ("life_icon_open_detail", MapsKt__MapsKt.mutableMapOf(pairArr));
        String strLIZ2 = c1618750s7K.LIZ();
        if (strLIZ2 == null) {
            return;
        }
        Context context = this.LIZ;
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfoIl1 = null;
        if ((context instanceof FragmentActivity) && (activity = (Activity) context) != null) {
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.LIZIZ);
            if (liveLocalLifeViewModelLIZ != null) {
                liveLocalLifeRoomInfoIl1 = liveLocalLifeViewModelLIZ.il1();
            }
            Pair[] pairArr2 = new Pair[2];
            if (liveLocalLifeRoomInfoIl1 == null || (requestId = liveLocalLifeRoomInfoIl1.getRequestId()) == null) {
                requestId = "";
            }
            pairArr2[0] = TuplesKt.to("life_req_id", requestId);
            if (liveLocalLifeRoomInfoIl1 != null && (roomId = liveLocalLifeRoomInfoIl1.getRoomId()) != null) {
                str = roomId;
            }
            pairArr2[1] = TuplesKt.to("life_room_id", str);
            String strLIZIZ = C1015650cQa.LIZIZ(activity, "c565869.d0", MapsKt__MapsKt.mutableMapOf(pairArr2));
            ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
            InterfaceC1511230pJu interfaceC1511230pJu = (InterfaceC1511230pJu) LifeServiceManager.LIZ(InterfaceC1511230pJu.class);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Uri uri = Uri.parse(strLIZ2);
            if (liveLocalLifeRoomInfoIl1 != null) {
                linkedHashMap.put("room_id", liveLocalLifeRoomInfoIl1.getRoomId());
                linkedHashMap.put("anchor_id", liveLocalLifeRoomInfoIl1.getAnchorId());
                linkedHashMap.put("enter_method", liveLocalLifeRoomInfoIl1.getEnterMethod());
                linkedHashMap.put("enter_from_merge", liveLocalLifeRoomInfoIl1.getEnterFromMerge());
                linkedHashMap.put("action_type", liveLocalLifeRoomInfoIl1.getActionType());
                if (C2340471Gck.LIZJ(liveLocalLifeRoomInfoIl1.getRequestId())) {
                    linkedHashMap.put("request_id", liveLocalLifeRoomInfoIl1.getRequestId());
                }
                if (C2340471Gck.LIZJ(liveLocalLifeRoomInfoIl1.getCid())) {
                    linkedHashMap.put("creative_id", liveLocalLifeRoomInfoIl1.getCid());
                }
                if (C2340471Gck.LIZJ(liveLocalLifeRoomInfoIl1.isOtherChannel())) {
                    linkedHashMap.put("is_other_channel", liveLocalLifeRoomInfoIl1.isOtherChannel());
                }
                if (C2340471Gck.LIZJ(liveLocalLifeRoomInfoIl1.getLogExtra())) {
                    linkedHashMap.put("log_extra", liveLocalLifeRoomInfoIl1.getLogExtra());
                }
                if (C2340471Gck.LIZJ(liveLocalLifeRoomInfoIl1.getVideoId())) {
                    linkedHashMap.put("video_id", liveLocalLifeRoomInfoIl1.getVideoId());
                }
            }
            Intrinsics.checkNotNullExpressionValue(uri, "uri");
            linkedHashMap.putAll(C5795027q.LIZIZ(uri));
            try {
                Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    builderClearQuery.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                }
                if (strLIZIZ != null) {
                    builderClearQuery.appendQueryParameter("source_btm_token", strLIZIZ);
                }
                String string = builderClearQuery.build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "{\n            uri.buildU…ld().toString()\n        }");
                strLIZ2 = string;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.l.an.liv308", "appartur", "java/lang/Exception", ProfileManager.VERSION);
            }
            InterfaceC1618660s7B liveGoodsDetailDialogFragment = interfaceC1511230pJu.getLiveGoodsDetailDialogFragment(strLIZ2, true, this.LIZIZ);
            if (liveGoodsDetailDialogFragment != null) {
                liveGoodsDetailDialogFragment.show(activity, "live_goods_detail_dialog_fragment");
            }
        }
    }

    public C2340341GcX(Context context, String uniqueKey) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.LIZ = context;
        this.LIZIZ = uniqueKey;
    }

    public final void LIZJ(String str, String str2, String str3) {
        String str4;
        Pair[] pairArr = new Pair[1];
        if (str == null) {
            str4 = "";
        } else {
            str4 = str;
        }
        pairArr[0] = TuplesKt.to("url", str4);
        C2322351Foc.LIZ("life_icon_open_mp", MapsKt__MapsKt.mutableMapOf(pairArr));
        String str5 = this.LIZIZ;
        Context context = this.LIZ;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        C2343051Ggu.LIZ((Activity) context, str5, str, str2, str3);
    }

    public final void LIZLLL(C952480amh anchorView, boolean z, String str, String str2, String str3) {
        String str4;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.LIZIZ);
        if (liveLocalLifeViewModelLIZ != null) {
            LiveLocalLifeRoomInfo liveLocalLifeRoomInfoIl1 = liveLocalLifeViewModelLIZ.il1();
            C2340501Gcn c2340501Gcn = GoodsShelvesDialogFragment.Companion;
            Bundle bundle = new Bundle();
            bundle.putLong("room_id", Long.parseLong(liveLocalLifeRoomInfoIl1.getRoomId()));
            bundle.putLong("anchor_id", Long.parseLong(liveLocalLifeRoomInfoIl1.getAnchorId()));
            bundle.putString("enter_from_merge", liveLocalLifeRoomInfoIl1.getEnterFromMerge());
            bundle.putString("action_type", liveLocalLifeRoomInfoIl1.getActionType());
            bundle.putString("request_id", liveLocalLifeRoomInfoIl1.getRequestId());
            bundle.putString("is_other_channel", liveLocalLifeRoomInfoIl1.isOtherChannel());
            bundle.putString("enter_method", liveLocalLifeRoomInfoIl1.getEnterMethod());
            bundle.putString("log_extra", liveLocalLifeRoomInfoIl1.getLogExtra());
            bundle.putString("video_id", liveLocalLifeRoomInfoIl1.getVideoId());
            bundle.putBoolean("auto_open_shelf", z);
            bundle.putString("shelf_from_position", str);
            bundle.putString("anchor_product_id", str2);
            bundle.putLong("icon_click_time", SystemClock.elapsedRealtime());
            if (z) {
                str4 = "c565869.d0";
            } else {
                str4 = "c9398.d208721";
            }
            bundle.putString("source_btm_token", C1015650cQa.LIZJ(anchorView, str4, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("life_req_id", liveLocalLifeRoomInfoIl1.getRequestId()), TuplesKt.to("life_room_id", liveLocalLifeRoomInfoIl1.getRoomId()))));
            String str5 = this.LIZIZ;
            c2340501Gcn.getClass();
            GoodsShelvesDialogFragment goodsShelvesDialogFragmentLIZ = C2340501Gcn.LIZ(bundle, str5);
            if (C2340471Gck.LIZJ(str3)) {
                C1GSS c1gss = new C1GSS();
                c1gss.LIZJ = str3;
                c1gss.LIZLLL = str;
                c1gss.LIZIZ = 2;
                goodsShelvesDialogFragmentLIZ.setCouponMigrationInfo(c1gss);
            }
            Activity activityLIZ = C1295704vQ.LIZ(this.LIZ);
            if ((activityLIZ instanceof AppCompatActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                goodsShelvesDialogFragmentLIZ.show(supportFragmentManager, "live_goods_shelves_dialog_fragment");
            }
        }
    }
}
