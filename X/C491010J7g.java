package X;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.minigame.merge.miniapp.service.suffixmeta.SuffixMetaEntity;
import com.minigame.merge.miniapp.service.suffixmeta.SuffixMetaServiceInterface;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.ss.android.ugc.aweme.R;
import org.json.JSONObject;

/* renamed from: X.0J7g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C491010J7g {
    public static SpannableStringBuilder LIZ(final BdpAppContext bdpAppContext) throws Resources.NotFoundException {
        final Activity currentActivity = bdpAppContext.getCurrentActivity();
        if (currentActivity == null) {
            return null;
        }
        Resources resources = currentActivity.getResources();
        SuffixMetaEntity suffixMetaEntity = ((SuffixMetaServiceInterface) bdpAppContext.getService(SuffixMetaServiceInterface.class)).get();
        final IAppInfo appInfo = bdpAppContext.getAppInfo();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (suffixMetaEntity.j) {
            spannableStringBuilder.append((CharSequence) resources.getString(R.string.__res_0x7f115b8b));
            String str = String.format(resources.getString(R.string.__res_0x7f115b8c), appInfo.getAppName());
            spannableStringBuilder.append((CharSequence) str);
            spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.0J7f
                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint textPaint) {
                    super.updateDrawState(textPaint);
                    textPaint.setColor(ResUtils.getColor(currentActivity, R.color.__res_0x7f0612fd));
                    textPaint.setUnderlineText(true);
                }

                @Override // android.text.style.ClickableSpan
                public final void onClick(View view) {
                    StringBuilder sb = StringBuilderCache.get();
                    C483410Iqm.LIZ().getClass();
                    sb.append("https://minigame.zijieapi.com/feedback/report/privacy?appid=");
                    sb.append(appInfo.getAppId());
                    String strRelease = StringBuilderCache.release(sb);
                    Intent intentLIZ = C0JED.LIZ(currentActivity, bdpAppContext);
                    intentLIZ.putExtra("key_direct_url", strRelease);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity, intentLIZ);
                }
            }, spannableStringBuilder.length() - str.length(), spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) resources.getString(R.string.__res_0x7f115b8d));
        } else {
            spannableStringBuilder.append((CharSequence) resources.getString(R.string.__res_0x7f115b8a));
        }
        String string = resources.getString(R.string.__res_0x7f115a97);
        spannableStringBuilder.append((CharSequence) string);
        spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.0J7e
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint textPaint) {
                super.updateDrawState(textPaint);
                textPaint.setColor(ResUtils.getColor(currentActivity, R.color.__res_0x7f0612fd));
                textPaint.setUnderlineText(true);
            }

            @Override // android.text.style.ClickableSpan
            public final void onClick(View view) {
                Intent intentLIZ = C0JED.LIZ(currentActivity, bdpAppContext);
                C483410Iqm.LIZ().getClass();
                JSONObject jSONObjectLIZJ = C472780IZd.LIZJ(GameSettings.FEEDBACK_PAGE_LINK.toString());
                String strOptString = "https://minigame.zijieapi.com/feedback/report/feedback?category_id=302&type=6008&backForbidden=1";
                if (jSONObjectLIZJ != null) {
                    C483410Iqm.LIZ().getClass();
                    strOptString = jSONObjectLIZJ.optString("report_page", "https://minigame.zijieapi.com/feedback/report/feedback?category_id=302&type=6008&backForbidden=1");
                }
                intentLIZ.putExtra("key_direct_url", strOptString);
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity, intentLIZ);
            }
        }, spannableStringBuilder.length() - string.length(), spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }
}
