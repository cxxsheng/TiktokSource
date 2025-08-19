package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;

/* renamed from: X.0IFg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C467610IFg extends AbstractC467790IFy {
    public String LJFF;

    public C467610IFg(C0IG9 c0ig9) {
        super(c0ig9);
        this.LJFF = "";
    }

    public final void LJI(Activity activity, Bundle bundle, InterfaceC467770IFw interfaceC467770IFw) {
        String string;
        String str;
        CharSequence applicationLabel;
        C0IFT.LJFF("openSDK_LOG.QQShare", "doShareToQQ() -- start");
        StringBuffer stringBuffer = new StringBuffer("mqqapi://share/to_fri?src_type=app&version=1&file_type=news");
        String string2 = bundle.getString("imageUrl");
        String string3 = bundle.getString(MiPushMessage.KEY_TITLE);
        String string4 = bundle.getString("summary");
        String string5 = bundle.getString("targetUrl");
        String string6 = bundle.getString("audio_url");
        int i = bundle.getInt("req_type", 1);
        String string7 = bundle.getString("share_to_qq_ark_info");
        String string8 = bundle.getString("mini_program_appid");
        String string9 = bundle.getString("mini_program_path");
        String string10 = bundle.getString("mini_program_type");
        int i2 = bundle.getInt("cflag", 0);
        String string11 = bundle.getString("share_qq_ext_str");
        if (activity == null || (applicationLabel = activity.getPackageManager().getApplicationLabel(activity.getApplicationInfo())) == null || (string = applicationLabel.toString()) == null) {
            string = bundle.getString("appName");
        }
        String string12 = bundle.getString("imageLocalUrl");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("imageLocalUrlArray");
        C0IG9 c0ig9 = this.LIZ;
        String str2 = c0ig9.LIZ;
        String strLJI = c0ig9.LJI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doShareToQQ -- openid: ");
        sb.append(strLJI);
        sb.append(",appName=");
        sb.append(string);
        C0IFT.LJFF("openSDK_LOG.QQShare", StringBuilderCache.release(sb));
        if (stringArrayList != null && stringArrayList.size() >= 2) {
            String str3 = stringArrayList.get(0);
            if (str3 == null) {
                str3 = "";
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("&file_data=");
            sb2.append(Base64.encodeToString(C467600IFf.LJJIII(str3), 2));
            stringBuffer.append(StringBuilderCache.release(sb2));
            String str4 = stringArrayList.get(1);
            if (i == 7 && !TextUtils.isEmpty(str4) && C467730IFs.LJIIIIZZ(activity, "8.3.3") < 0) {
                C0IFT.LIZJ("openSDK_LOG.QQShare", "doShareToQQ() share to mini program set file uri empty");
                str4 = null;
            }
            Uri uriLIZ = C467600IFf.LIZ(activity, str2, str4);
            if (uriLIZ != null) {
                stringBuffer.append("&file_uri=");
                stringBuffer.append(Base64.encodeToString(C467600IFf.LJJIII(uriLIZ.toString()), 2));
            }
        } else if (!TextUtils.isEmpty(string12)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("&file_data=");
            sb3.append(Base64.encodeToString(C467600IFf.LJJIII(string12), 2));
            stringBuffer.append(StringBuilderCache.release(sb3));
        }
        if (!TextUtils.isEmpty(string2)) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("&image_url=");
            sb4.append(Base64.encodeToString(C467600IFf.LJJIII(string2), 2));
            stringBuffer.append(StringBuilderCache.release(sb4));
        }
        if (!TextUtils.isEmpty(string3)) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("&title=");
            sb5.append(Base64.encodeToString(C467600IFf.LJJIII(string3), 2));
            stringBuffer.append(StringBuilderCache.release(sb5));
        }
        if (!TextUtils.isEmpty(string4)) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("&description=");
            sb6.append(Base64.encodeToString(C467600IFf.LJJIII(string4), 2));
            stringBuffer.append(StringBuilderCache.release(sb6));
        }
        if (!TextUtils.isEmpty(str2)) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("&share_id=");
            sb7.append(str2);
            stringBuffer.append(StringBuilderCache.release(sb7));
        }
        if (!TextUtils.isEmpty(string5)) {
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("&url=");
            sb8.append(Base64.encodeToString(C467600IFf.LJJIII(string5), 2));
            stringBuffer.append(StringBuilderCache.release(sb8));
        }
        if (!TextUtils.isEmpty(string)) {
            if (string.length() > 20) {
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append(string.substring(0, 20));
                sb9.append("...");
                string = StringBuilderCache.release(sb9);
            }
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("&app_name=");
            sb10.append(Base64.encodeToString(C467600IFf.LJJIII(string), 2));
            stringBuffer.append(StringBuilderCache.release(sb10));
        }
        if (!TextUtils.isEmpty(strLJI)) {
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append("&open_id=");
            sb11.append(Base64.encodeToString(C467600IFf.LJJIII(strLJI), 2));
            stringBuffer.append(StringBuilderCache.release(sb11));
        }
        if (!TextUtils.isEmpty(string6)) {
            StringBuilder sb12 = StringBuilderCache.get();
            sb12.append("&audioUrl=");
            sb12.append(Base64.encodeToString(C467600IFf.LJJIII(string6), 2));
            stringBuffer.append(StringBuilderCache.release(sb12));
        }
        StringBuilder sb13 = StringBuilderCache.get();
        sb13.append("&req_type=");
        sb13.append(Base64.encodeToString(C467600IFf.LJJIII(String.valueOf(i)), 2));
        stringBuffer.append(StringBuilderCache.release(sb13));
        if (!TextUtils.isEmpty(string8)) {
            StringBuilder sb14 = StringBuilderCache.get();
            sb14.append("&mini_program_appid=");
            sb14.append(Base64.encodeToString(C467600IFf.LJJIII(String.valueOf(string8)), 2));
            stringBuffer.append(StringBuilderCache.release(sb14));
        }
        if (!TextUtils.isEmpty(string9)) {
            StringBuilder sb15 = StringBuilderCache.get();
            sb15.append("&mini_program_path=");
            sb15.append(Base64.encodeToString(C467600IFf.LJJIII(String.valueOf(string9)), 2));
            stringBuffer.append(StringBuilderCache.release(sb15));
        }
        if (!TextUtils.isEmpty(string10)) {
            StringBuilder sb16 = StringBuilderCache.get();
            sb16.append("&mini_program_type=");
            sb16.append(Base64.encodeToString(C467600IFf.LJJIII(String.valueOf(string10)), 2));
            stringBuffer.append(StringBuilderCache.release(sb16));
        }
        if (!TextUtils.isEmpty(string7)) {
            StringBuilder sb17 = StringBuilderCache.get();
            sb17.append("&share_to_qq_ark_info=");
            sb17.append(Base64.encodeToString(C467600IFf.LJJIII(string7), 2));
            stringBuffer.append(StringBuilderCache.release(sb17));
        }
        if (!TextUtils.isEmpty(string11)) {
            StringBuilder sb18 = StringBuilderCache.get();
            sb18.append("&share_qq_ext_str=");
            sb18.append(Base64.encodeToString(C467600IFf.LJJIII(string11), 2));
            stringBuffer.append(StringBuilderCache.release(sb18));
        }
        StringBuilder sb19 = StringBuilderCache.get();
        sb19.append("&cflag=");
        sb19.append(Base64.encodeToString(C467600IFf.LJJIII(String.valueOf(i2)), 2));
        stringBuffer.append(StringBuilderCache.release(sb19));
        StringBuilder sb20 = StringBuilderCache.get();
        sb20.append("&third_sd=");
        sb20.append(Base64.encodeToString(C467600IFf.LJJIII(String.valueOf(false)), 2));
        stringBuffer.append(StringBuilderCache.release(sb20));
        StringBuilder sb21 = StringBuilderCache.get();
        sb21.append("doShareToQQ -- url: ");
        sb21.append(stringBuffer.toString());
        C0IFT.LJII("openSDK_LOG.QQShare", StringBuilderCache.release(sb21));
        Context context = C0IFY.LIZ;
        if (context == null) {
            context = null;
        }
        C0IG3.LIZ(context, this.LIZ, "shareToNativeQQ");
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(stringBuffer.toString()));
        if (i2 == 1) {
            str = "11";
        } else {
            str = "10";
        }
        C0IG9 c0ig92 = this.LIZ;
        intent.putExtra(C459670Hta.LIZLLL, C467600IFf.LIZJ(c0ig92.LIZJ, str, "3", "ANDROIDQQ.SHARETOQQ.XX", c0ig92.LIZ, this.LJFF, "", "", "0", ProfileManager.VERSION, "0"));
        intent.putExtra("pkg_name", activity.getPackageName());
        if (C467600IFf.LJIJJLI(activity, "4.6.0")) {
            C0IFT.LJFF("openSDK_LOG.QQShare", "doShareToQQ, qqver below 4.6.");
            C467720IFr.LIZ().LIZLLL(11103, interfaceC467770IFw);
            AbstractC467790IFy.LIZJ(11103, activity, intent);
        } else {
            C0IFT.LJFF("openSDK_LOG.QQShare", "doShareToQQ, qqver greater than 4.6.");
            if (C467720IFr.LIZ().LJ("shareToQQ", interfaceC467770IFw) != null) {
                C0IFT.LJFF("openSDK_LOG.QQShare", "doShareToQQ, last listener is not null, cancel it.");
            }
            AbstractC467790IFy.LIZLLL(10103, activity, intent, true);
        }
        C0IFT.LJFF("openSDK_LOG.QQShare", "doShareToQQ() --end");
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x0501  */
    /* JADX WARN: Type inference failed for: r5v7, types: [X.0IFh] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(final android.app.Activity r27, final android.os.Bundle r28, final X.InterfaceC467770IFw r29) {
        /*
            Method dump skipped, instructions count: 1358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C467610IFg.LJII(android.app.Activity, android.os.Bundle, X.0IFw):void");
    }
}
