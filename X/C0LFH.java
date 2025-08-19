package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.openplatform.openentity.permission.DownloadType;
import com.ss.android.ugc.aweme.openplatform.openentity.permission.PrivateStatus;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0LFH, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LFH {
    public C543710LDy LIZ;
    public C543700LDx LIZIZ;
    public C0LFG LIZJ;
    public String LIZLLL;
    public String LJ;
    public int LJFF;
    public int LJI;
    public String LJII;
    public PrivateStatus LJIIIZ;
    public DownloadType LJIIJ;
    public C0LDZ LJIIL;
    public C543140LBt LJIILIIL;
    public Float LJIIIIZZ = Float.valueOf(0.58f);
    public int LJIIJJI = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v9, types: [T, X.0LFG] */
    public static C0LFH LIZ(Bundle bundle) {
        C543710LDy c543710LDy;
        C0LFH c0lfh = new C0LFH();
        C543700LDx c543700LDx = null;
        if (bundle == null) {
            c543710LDy = null;
        } else {
            Gson gson = GsonUtil.getGson();
            String string = bundle.getString("_aweme_open_sdk_params_share_sticker_mention_list");
            if (!TextUtils.isEmpty(string)) {
                c543710LDy = new C543710LDy();
                try {
                    c543710LDy.LIZIZ = (ArrayList) gson.fromJson(string, new TypeToken<List<C543630LDq>>() { // from class: X.0LFN
                    }.getType());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.openentity.StickersObject", "unSerialize", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.e("StickersObject", e);
                }
            } else {
                c543710LDy = null;
            }
            String string2 = bundle.getString("_aweme_open_sdk_params_share_sticker_hashtag_list");
            if (!TextUtils.isEmpty(string2)) {
                if (c543710LDy == null) {
                    c543710LDy = new C543710LDy();
                }
                try {
                    c543710LDy.LIZ = (ArrayList) gson.fromJson(string2, new TypeToken<List<C543650LDs>>() { // from class: X.0LFO
                    }.getType());
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.o.openentity.StickersObject", "unSerialize", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.e("StickersObject", e2);
                }
            }
            String string3 = bundle.getString("_aweme_open_sdk_params_share_sticker_custom_list");
            if (!TextUtils.isEmpty(string3)) {
                if (c543710LDy == null) {
                    c543710LDy = new C543710LDy();
                }
                try {
                    c543710LDy.LIZJ = (ArrayList) gson.fromJson(string3, new TypeToken<List<C543640LDr>>() { // from class: X.0LDz
                    }.getType());
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.o.openentity.StickersObject", "unSerialize", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.e("StickersObject", e3);
                }
            }
            String string4 = bundle.getString("_aweme_open_sdk_params_share_sticker_poi");
            if (!TextUtils.isEmpty(string4)) {
                if (c543710LDy == null) {
                    c543710LDy = new C543710LDy();
                }
                try {
                    c543710LDy.LIZLLL = (C543680LDv) GsonUtil.fromJson(string4, C543680LDv.class);
                } catch (Exception e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.o.openentity.StickersObject", "unSerialize", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            String string5 = bundle.getString("_aweme_open_sdk_params_share_sticker_quick_flash");
            if (!TextUtils.isEmpty(string5)) {
                if (c543710LDy == null) {
                    c543710LDy = new C543710LDy();
                }
                try {
                    c543710LDy.LJ = (C543690LDw) gson.fromJson(string5, C543690LDw.class);
                } catch (Exception e5) {
                    CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.o.openentity.StickersObject", "unSerialize", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        c0lfh.LIZ = c543710LDy;
        if (bundle != null) {
            String string6 = bundle.getString("_aweme_open_sdk_params_share_title");
            String string7 = bundle.getString("_aweme_open_sdk_title_object_short_title");
            if (!TextUtils.isEmpty(string6)) {
                c543700LDx = new C543700LDx();
                c543700LDx.LIZIZ = string6;
                c543700LDx.LIZ = string6;
            }
            if (!TextUtils.isEmpty(string7)) {
                if (c543700LDx == null) {
                    c543700LDx = new C543700LDx();
                }
                c543700LDx.LIZJ = string7;
            }
            Gson gson2 = GsonUtil.getGson();
            String string8 = bundle.getString("_aweme_open_sdk_params_share_title_mention_list");
            if (!TextUtils.isEmpty(string8)) {
                if (c543700LDx == null) {
                    c543700LDx = new C543700LDx();
                }
                try {
                    c543700LDx.LJ = (ArrayList) gson2.fromJson(string8, new TypeToken<List<C543620LDp>>() { // from class: X.0LFP
                    }.getType());
                } catch (Exception e6) {
                    CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.o.openentity.TitleObject", "unSerialize", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.e("TitleObject", e6);
                }
            }
            String string9 = bundle.getString("_aweme_open_sdk_params_share_title_hashtag_list");
            if (!TextUtils.isEmpty(string9)) {
                if (c543700LDx == null) {
                    c543700LDx = new C543700LDx();
                }
                try {
                    c543700LDx.LIZLLL = (ArrayList) gson2.fromJson(string9, new TypeToken<List<C543660LDt>>() { // from class: X.0LFQ
                    }.getType());
                } catch (Exception e7) {
                    CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.o.openentity.TitleObject", "unSerialize", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.e("TitleObject", e7);
                }
            }
        }
        c0lfh.LIZIZ = c543700LDx;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String string10 = bundle.getString("_aweme_open_sdk_params_share_music_id");
        if (string10 != null) {
            ?? c0lfg = new C0LFG();
            c0lfg.LIZ = string10;
            c0lfg.LIZIZ = bundle.getInt("_aweme_open_sdk_params_share_music_start", 0);
            objectRef.element = c0lfg;
        }
        c0lfh.LIZJ = (C0LFG) objectRef.element;
        c0lfh.LIZLLL = bundle.getString("_aweme_open_sdk_params_share_daily_h5_path");
        c0lfh.LJ = bundle.getString("_aweme_open_sdk_params_share_dialy_bg_url");
        c0lfh.LJFF = bundle.getInt("_aweme_open_sdk_params_share_dialy_bg_base_color", 0);
        c0lfh.LJI = bundle.getInt("_aweme_open_sdk_params_share_dialy_bg_complementary_color", 0);
        c0lfh.LJII = bundle.getString("_aweme_open_sdk_params_share_poi_id");
        c0lfh.LJIIIIZZ = Float.valueOf(bundle.getFloat("_aweme_open_sdk_params_daily_scale", 0.58f));
        c0lfh.LJIIIZ = PrivateStatus.getPrivateStatus(bundle.getInt("_aweme_open_sdk_params_share_param_private_status", -1));
        c0lfh.LJIIJ = DownloadType.getDownloadType(bundle.getInt("_aweme_open_sdk_params_share_param_download_type", -1));
        c0lfh.LJIIJJI = bundle.getInt("_aweme_open_sdk_params_share_daily_content_type");
        String string11 = bundle.getString("_aweme_open_sdk_params_share_param_effect_object");
        if (!TextUtils.isEmpty(string11)) {
            try {
                c0lfh.LJIIL = (C0LDZ) GsonUtil.fromJson(string11, C0LDZ.class);
            } catch (Exception e8) {
                CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.o.openentity.ShareParam", "uns", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        String string12 = bundle.getString("_aweme_open_sdk_params_share_param_landing_strategy");
        if (!TextUtils.isEmpty(string12)) {
            try {
                c0lfh.LJIILIIL = (C543140LBt) GsonUtil.fromJson(string12, C543140LBt.class);
                return c0lfh;
            } catch (Exception e9) {
                CatcherTrace.reportThrowable(e9, "c.s.a.u.aw.o.openentity.ShareParam", "uns", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return c0lfh;
    }
}
