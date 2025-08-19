package X;

import O.O;
import android.app.ProgressDialog;
import android.content.ContentUris;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.provider.MediaStore;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.TTLiveFileProvider;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.io.IOException;

/* renamed from: X.0ny8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1459290ny8 extends BaseStatefulMethod<C1459300ny9, C1459280ny7> {
    public Fragment a;
    public final String b;
    public String d;
    public Disposable e;
    public ProgressDialog f;
    public C1459300ny9 g;
    public final String c = "upload_photo";
    public TokenCert h = TokenCert.with("bpea-live_uploadPicture_jsb_upload_photo_v2Method_camera");
    public TokenCert i = TokenCert.with("bpea-uploadPicture_jsb_upload_photo_v2Method_gallery");

    public final String LJIIJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.c);
        sb.append("_");
        sb.append(this.d);
        sb.append("crop");
        return StringBuilderCache.release(sb);
    }

    public final void LJIIL() {
        ProgressDialog progressDialog = this.f;
        if (progressDialog != null && progressDialog.isShowing()) {
            this.f.dismiss();
        }
        finishWithFailure();
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        this.a = null;
        ProgressDialog progressDialog = this.f;
        if (progressDialog != null && progressDialog.isShowing()) {
            this.f.dismiss();
        }
    }

    public final String LJIIIIZZ() {
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.c);
        sb2.append("_");
        sb2.append(this.d);
        sb.append(StringBuilderCache.release(sb2));
        sb.append(".temp");
        return StringBuilderCache.release(sb);
    }

    public final Uri LJIIIZ() throws IOException {
        String strLJIIIIZZ = LJIIIIZZ();
        new StringBuilder();
        File file = new File(O.C(this.b, "/", strLJIIIIZZ));
        if (!file.exists()) {
            try {
                File file2 = new File(this.b);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                file.createNewFile();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.up.upl5", "gcamtem1uri", "java/io/IOException", ProfileManager.VERSION);
                LiveTraceLogger.inst();
                AbstractC212611182c.LJIILJJIL(e.getStackTrace(), 6);
            }
        }
        FragmentActivity activity = this.a.getActivity();
        new StringBuilder();
        return TTLiveFileProvider.getUri(activity, O.C(this.a.getActivity().getPackageName(), ".ttlive_provider"), file);
    }

    public final Uri LJIIJJI() throws IOException {
        String strLJIIJ = LJIIJ();
        if (strLJIIJ == null) {
            strLJIIJ = "";
        }
        new StringBuilder();
        File file = new File(O.C(this.b, "/", strLJIIJ));
        if (!file.exists()) {
            try {
                File file2 = new File(this.b);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                file.createNewFile();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.up.upl5", "guribna", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return Uri.fromFile(file);
    }

    public C1459290ny8(Fragment fragment) {
        this.a = fragment;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath());
        sb.append("/DCIM/Camera");
        this.b = StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(C1459300ny9 c1459300ny9, CallContext callContext) {
        C1459300ny9 c1459300ny92 = c1459300ny9;
        this.g = c1459300ny92;
        this.d = String.valueOf(System.currentTimeMillis());
        FragmentActivity activity = this.a.getActivity();
        int i = c1459300ny92.LJFF;
        if (i == 0) {
            String str = c1459300ny92.LJI;
            if (str != null && !str.isEmpty()) {
                this.h = TokenCert.with(c1459300ny92.LJI);
            }
            C1480860oWv.LJIIIZ(activity, this.a, 40004, this.b, LJIIIIZZ(), this.h, null);
            return;
        }
        if (i != 1) {
            return;
        }
        String str2 = c1459300ny92.LJI;
        if (str2 != null && !str2.isEmpty()) {
            this.i = TokenCert.with(c1459300ny92.LJI);
        }
        C1480860oWv.LJIIJJI(activity, this.a, 40003, this.i, null);
    }

    public final void LJIILIIL(Uri uri, boolean z) {
        if (uri == null) {
            return;
        }
        Intent intent = new Intent("com.android.camera.action.CROP");
        if (!z) {
            try {
                String lastPathSegment = uri.getLastPathSegment();
                if (!StringUtils.isEmpty(lastPathSegment) && lastPathSegment.contains(Constants.COLON_SEPARATOR)) {
                    lastPathSegment = lastPathSegment.split(Constants.COLON_SEPARATOR)[1];
                }
                try {
                    uri = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, Long.parseLong(lastPathSegment));
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.up.upl5", "stcroimac", "java/lang/NumberFormatException", ProfileManager.VERSION);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.bro1.j.up.upl5", "stcroimac", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        intent.addFlags(1);
        intent.addFlags(2);
        intent.setDataAndType(uri, "image/*");
        intent.putExtra("crop", "true");
        intent.putExtra("scale", true);
        intent.putExtra("aspectX", this.g.LIZ);
        intent.putExtra("aspectY", this.g.LIZIZ);
        intent.putExtra("return-data", false);
        intent.putExtra("outputFormat", Bitmap.CompressFormat.JPEG.toString());
        intent.putExtra("noFaceDetection", true);
        intent.putExtra("scaleUpIfNeeded", true);
        Uri uriLJIIJJI = LJIIJJI();
        if (uriLJIIJJI != null) {
            intent.putExtra("output", uriLJIIJJI);
        }
        try {
            Fragment fragment = this.a;
            if (fragment != null) {
                fragment.startActivityForResult(intent, 40002);
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.bro1.j.up.upl5", "stcroimac", "java/lang/Exception", ProfileManager.VERSION);
            UIUtils.displayToast(this.a.getContext(), R.string.__res_0x7f11aa38);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityResult(int r16, int r17, android.content.Intent r18) {
        /*
            Method dump skipped, instructions count: 486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1459290ny8.onActivityResult(int, int, android.content.Intent):void");
    }
}
