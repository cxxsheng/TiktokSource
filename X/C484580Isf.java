package X;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.share.constant.ShareErr;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.share.ScreenShotShareManager;
import com.tt.miniapp.signature.SignatureContextService;
import org.json.JSONArray;

/* renamed from: X.0Isf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C484580Isf extends InnerEventHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(BdpAppContext bdpAppContext, final String str, final String str2, final ShareErr shareErr, final String str3) {
        Event.Builder builder = Event.builder("mp_share_err", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: X.0Isg
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public final void lazyParams() {
                kv("channel", str);
                kv("from", str2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(shareErr.getErrorMsg());
                sb.append(str3);
                kv(BgAudioManagerClient.API_CALLBACK_ERRMSG, StringBuilderCache.release(sb));
                kv("errorCode", Integer.valueOf(shareErr.getErrCode()));
                kv("errorType", shareErr.getErrorType());
            }
        });
        builder.flush();
    }

    public static void LIZJ(BdpAppContext bdpAppContext, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final ShareErr shareErr, final String str8, final boolean z, final String str9, final boolean z2, final int i) {
        Event.Builder builder = Event.builder("mp_share_result", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: X.0Ise
            public final /* synthetic */ boolean LJIIJ = false;

            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public final void lazyParams() {
                String str10;
                kv("channel", str);
                kv("from", str2);
                kv("function_from", str3);
                kv("result_type", str4);
                kv("platform", str7);
                kv("share_method", str5);
                kv("content_type", str6);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(shareErr.getErrorMsg());
                sb.append(str8);
                kv(BgAudioManagerClient.API_CALLBACK_ERRMSG, StringBuilderCache.release(sb));
                kv("errorCode", Integer.valueOf(shareErr.getErrCode()));
                kv("errorType", shareErr.getErrorType());
                kv("needAnchor", Boolean.valueOf(z));
                kv("anchorAttach", Boolean.valueOf(this.LJIIJ));
                kv("is_friendlist_shown", String.valueOf(i));
                if (TextUtils.equals(str2, "screenshot")) {
                    ScreenShotShareManager screenShotShareManager = ScreenShotShareManager.INSTANCE;
                    if (!TextUtils.isEmpty(screenShotShareManager.getCurShareId())) {
                        kv("share_id", screenShotShareManager.getCurShareId());
                    }
                }
                kv("publish_mp_id", str9);
                if (z2) {
                    str10 = ProfileManager.VERSION;
                } else {
                    str10 = "0";
                }
                kv("if_publish_same_mp", str10);
            }
        });
        builder.flush();
    }

    public static void LIZIZ(final int i, final int i2, final long j, final BdpAppContext bdpAppContext, final ShareErr shareErr, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9, final String str10, final String str11, final String str12, final String str13, final String str14, final JSONArray jSONArray, final boolean z, final boolean z2, final boolean z3) {
        Event.Builder builder = Event.builder("mp_share_result", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: X.0Isd
            public final /* synthetic */ String LIZLLL = "success";
            public final /* synthetic */ String LJIIIIZZ = "";

            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public final void lazyParams() {
                String str15;
                kv("channel", str);
                kv("from", str2);
                kv("function_from", str3);
                kv("result_type", this.LIZLLL);
                kv("platform", str6);
                kv("share_method", str4);
                kv("content_type", str5);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(shareErr.getErrorMsg());
                sb.append(this.LJIIIIZZ);
                kv(BgAudioManagerClient.API_CALLBACK_ERRMSG, StringBuilderCache.release(sb));
                kv("errorCode", Integer.valueOf(shareErr.getErrCode()));
                kv("errorType", shareErr.getErrorType());
                kv("needAnchor", Boolean.valueOf(z));
                kv("anchorAttach", Boolean.valueOf(z2));
                kv("publish_mp_id", str7);
                if (z3) {
                    str15 = ProfileManager.VERSION;
                } else {
                    str15 = "0";
                }
                kv("if_publish_same_mp", str15);
                kv("share_type", str8);
                kv("is_friendlist_shown", String.valueOf(i2));
                kv("to_user_id", str9);
                kv("share_num", Integer.valueOf(i));
                kv("group_id", str10);
                kv("duration", Long.valueOf(j));
                kv("content_scene", str12);
                kv("content_style", str11);
                JSONArray jSONArray2 = jSONArray;
                if (jSONArray2 != null) {
                    kv("task_result", jSONArray2.toString());
                }
                if (TextUtils.equals(str2, "screenshot")) {
                    ScreenShotShareManager screenShotShareManager = ScreenShotShareManager.INSTANCE;
                    if (!TextUtils.isEmpty(screenShotShareManager.getCurShareId())) {
                        kv("share_id", screenShotShareManager.getCurShareId());
                    }
                }
                kv("has_sig", Boolean.valueOf(!((SignatureContextService) bdpAppContext.getService(SignatureContextService.class)).getSignature().isEmpty()));
                kv("sig_wait_time", Long.valueOf(((SignatureContextService) bdpAppContext.getService(SignatureContextService.class)).getWaitTime()));
                String str16 = str13;
                if (str16 != null && !str16.isEmpty()) {
                    kv("circle_id", str13);
                }
                String str17 = str14;
                if (str17 != null && !str17.isEmpty()) {
                    kv("post_id", str14);
                }
            }
        });
        builder.flush();
    }
}
