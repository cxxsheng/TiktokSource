package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.071J, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C071J {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final long LJII;
    public final long LJIIIIZZ;
    public final String LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;
    public final String LJIILIIL;
    public final Episode LJIILJJIL;

    public C071J(Bundle args) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        Intrinsics.checkNotNullParameter(args, "args");
        this.LIZ = args.getString("live.intent.extra.ENTER_TYPE", "click");
        this.LIZIZ = args.getString("live.intent.extra.ENTER_LIVE_SOURCE", "");
        if (args.getString("enter_from_merge_recommend", null) != null) {
            string = args.getString("enter_from_merge_recommend", "");
        } else {
            Bundle bundle = args.getBundle("live.intent.extra.ENTER_LIVE_EXTRA");
            if (bundle == null || (string = bundle.getString("enter_from_merge_recommend", "")) == null) {
                string = "";
            }
        }
        String string6 = args.getString("enter_from_merge", "");
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        this.LIZJ = string6;
        if (TextUtils.isEmpty(args.getString("enter_from_ad_type"))) {
            Bundle bundle2 = args.getBundle("live.intent.extra.ENTER_LIVE_EXTRA");
            if (bundle2 != null) {
                string2 = bundle2.getString("enter_from_ad_type");
            } else {
                string2 = null;
            }
        } else {
            string2 = args.getString("enter_from_ad_type");
        }
        this.LIZLLL = string2;
        String string7 = args.getString("enter_method", "");
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        this.LJ = string7;
        args.getString("live.intent.extra.SOURCE_EXTRA");
        args.getLong("enter_from_user_id", 0L);
        String string8 = args.getString("live.intent.extra.REQUEST_ID", null);
        this.LJFF = string8;
        String string9 = args.getString("live.intent.extra.LOG_PB", null);
        this.LJI = string9;
        long j = args.getLong("live.intent.extra.USER_FROM", 0L);
        this.LJII = args.getLong("live.intent.extra.VS_START_PLAY_POSITION", -1L);
        this.LJIIIIZZ = args.getLong("live.intent.extra.VS_START_HIGHLIGHT_POSITION", -1L);
        args.getString("live.intent.extra.VS_START_PLAY_DESCRIPTION", "");
        String string10 = args.getString("live.intent.extra.EXTRA_VS_SCHEMA_PRE_REQUEST_STATUS", "");
        this.LJIIIZ = string10 == null ? "" : string10;
        this.LJIIJ = args.getBoolean("live.intent.extra.VS_START_FROM_MODEL_MATCH", false);
        Bundle bundle3 = args.getBundle("live.intent.extra.ENTER_LIVE_EXTRA");
        this.LJIIL = args.getBoolean("from_notification", false);
        String string11 = "default";
        if (args.getString("live.intent.extra.EXTRA_VS_ENTER_TYPE", null) != null) {
            string11 = args.getString("live.intent.extra.EXTRA_VS_ENTER_TYPE", "default");
            Intrinsics.checkNotNull(string11);
        } else {
            Bundle bundle4 = args.getBundle("live.intent.extra.ENTER_LIVE_EXTRA");
            if (bundle4 != null && (string3 = bundle4.getString("live.intent.extra.EXTRA_VS_ENTER_TYPE", "default")) != null) {
                string11 = string3;
            }
        }
        this.LJIILIIL = string11;
        if (TextUtils.isEmpty(string8)) {
            if (bundle3 != null) {
                string5 = bundle3.getString("live.intent.extra.REQUEST_ID");
                if (string5 == null) {
                    string5 = bundle3.getString("request_id", "");
                }
            } else {
                string5 = null;
            }
            this.LJFF = string5;
        }
        if (TextUtils.isEmpty(string9)) {
            if (bundle3 != null) {
                string4 = bundle3.getString("live.intent.extra.LOG_PB");
                if (string4 == null) {
                    string4 = bundle3.getString("log_pb", "");
                }
            } else {
                string4 = null;
            }
            this.LJI = string4;
        }
        if (j == 0 && bundle3 != null) {
            bundle3.getLong("live.intent.extra.USER_FROM", 0L);
        }
        if (string == null && bundle3 != null) {
            bundle3.getString("enter_from_merge_recommend", "");
        }
        if (args.getString("live.intent.extra.VIDEO_MODEL") != null && args.getLong("live.intent.extra.ITEM_ID", 0L) > 0 && args.getInt("live.intent.extra.ITEM_TYPE", -1) != -1) {
            if (TextUtils.isEmpty(args.getString("live.intent.extra.EXTRA_VS_ENTER_TYPE", ""))) {
                Bundle bundle5 = args.getBundle("live.intent.extra.ENTER_LIVE_EXTRA");
                if (TextUtils.isEmpty(bundle5 != null ? bundle5.getString("live.intent.extra.EXTRA_VS_ENTER_TYPE", "") : null)) {
                    this.LJIILIIL = "episode_data";
                }
            }
            this.LJIIJJI = true;
        }
        try {
            this.LJIILJJIL = (Episode) GsonProtectorUtils.fromJson(AnonymousClass0701.LJIILIIL().gson(), args.getString("live.intent.extra.VS_EPISODE"), Episode.class);
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vs_.ses.vi.rep81", "<i", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
        }
    }
}
