package X;

import Y.ACListenerS540S0100000_12;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0MOY, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MOY {
    public static void LIZLLL(RemoteImageView remoteImageView, UrlModel urlModel, C308060Bvd c308060Bvd) {
        LIZIZ(remoteImageView, urlModel, 0, 0, c308060Bvd, true, true, "");
    }

    public static void LJFF(Boolean bool, Context context, Function1<Boolean, Unit> function1) {
        if (bool.booleanValue()) {
            DmtDialog.Builder builder = new DmtDialog.Builder(context);
            builder.setTitle(R.string.__res_0x7f1142fd);
            builder.setPositiveButton(R.string.__res_0x7f11120a, new ACListenerS540S0100000_12(function1, 12));
            builder.setNegativeButton(R.string.__res_0x7f113bee, (DialogInterface.OnClickListener) null);
            builder.create().showDmtDialog();
            return;
        }
        function1.invoke(Boolean.FALSE);
    }

    public static void LJ(SimpleDraweeView simpleDraweeView, UrlModel urlModel, String str) {
        if (simpleDraweeView != null && urlModel != null) {
            if (!CollectionUtils.isEmpty(urlModel.getUrlList())) {
                C555440Ljf c555440Ljf = new C555440Ljf(simpleDraweeView);
                c555440Ljf.LIZ.setUrlModel(urlModel);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cause_");
                sb.append(str);
                c555440Ljf.LIZ(StringBuilderCache.release(sb));
                ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                return;
            }
            if (TextUtils.isEmpty(urlModel.getUri())) {
                return;
            }
            C555440Ljf c555440Ljf2 = new C555440Ljf(simpleDraweeView);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cause_");
            sb2.append(str);
            c555440Ljf2.LIZ(StringBuilderCache.release(sb2));
            c555440Ljf2.LIZ.setConfig(Bitmap.Config.ARGB_8888);
            String uri = urlModel.getUri();
            FrescoLoadParams frescoLoadParams = c555440Ljf2.LIZ;
            frescoLoadParams.LIZLLL = uri;
            ImFrescoHelper.loadFresco(frescoLoadParams);
        }
    }

    public static void LIZ(SimpleDraweeView simpleDraweeView, UrlModel urlModel, int i, int i2) {
        LIZIZ(simpleDraweeView, urlModel, i, i2, null, true, false, "topwindow");
    }

    public static void LIZJ(RemoteImageView remoteImageView, UrlModel urlModel, int i, int i2, boolean z) {
        LIZIZ(remoteImageView, urlModel, i, i2, null, true, false, "");
    }

    public static void LIZIZ(SimpleDraweeView simpleDraweeView, UrlModel urlModel, int i, int i2, C308060Bvd c308060Bvd, boolean z, boolean z2, String str) {
        if ((CollectionUtils.isEmpty(urlModel.getUrlList()) && TextUtils.isEmpty(urlModel.getUri())) || simpleDraweeView == null) {
            return;
        }
        C555440Ljf c555440Ljf = new C555440Ljf(simpleDraweeView);
        c555440Ljf.LIZ("cause_ViewUtil.bindAnimateFresco");
        c555440Ljf.LIZ.setUrlModel(urlModel);
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJFF = i;
        frescoLoadParams.LJI = i2;
        frescoLoadParams.setFrescoDisplayListener(c308060Bvd);
        c555440Ljf.LIZ.setConfig(Bitmap.Config.ARGB_8888);
        FrescoLoadParams frescoLoadParams2 = c555440Ljf.LIZ;
        frescoLoadParams2.LJJIII = z2;
        frescoLoadParams2.setAutoPlayAnimations(z);
        if (!TextUtils.isEmpty(str)) {
            c555440Ljf.LIZ(str);
        }
        if (c308060Bvd == null) {
            Drawable drawable = ContextCompat.getDrawable(simpleDraweeView.getContext(), R.drawable.im_emoji_failed_down);
            FrescoLoadParams frescoLoadParams3 = c555440Ljf.LIZ;
            frescoLoadParams3.LJJIIZ = drawable;
            ScalingUtils.ScaleType scaleType = ScalingUtils.ScaleType.CENTER_CROP;
            frescoLoadParams3.LJJIIZI = scaleType;
            Drawable drawable2 = ContextCompat.getDrawable(simpleDraweeView.getContext(), R.drawable.im_emoji_loading);
            FrescoLoadParams frescoLoadParams4 = c555440Ljf.LIZ;
            frescoLoadParams4.LJJIIJ = drawable2;
            frescoLoadParams4.LJJIIJZLJL = scaleType;
            Drawable drawable3 = ContextCompat.getDrawable(simpleDraweeView.getContext(), R.drawable.im_emoji_failed_down);
            FrescoLoadParams frescoLoadParams5 = c555440Ljf.LIZ;
            frescoLoadParams5.LJJIJ = drawable3;
            frescoLoadParams5.LJJIJIIJI = scaleType;
        }
        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
    }
}
