package X;

import Y.AConsumerS105S0100000_18;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS894S0100000_10;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tgx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C757600Tgx {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(SimpleDraweeView simpleDraweeView, Context context) {
        GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilderNewInstance = GenericDraweeHierarchyBuilder.newInstance(context.getResources());
        RoundingParams roundingParams = new RoundingParams();
        roundingParams.setCornersRadius(UIUtils.dip2Px(context, 8.0f));
        genericDraweeHierarchyBuilderNewInstance.setRoundingParams(roundingParams);
        simpleDraweeView.setHierarchy(genericDraweeHierarchyBuilderNewInstance.build());
    }

    @JvmStatic
    public static final void LJ(C0TIB callback, final Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (bitmap != null) {
            Intrinsics.checkNotNull(Single.create(new SingleOnSubscribe() { // from class: X.0GYE
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<Uri> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    File file = new File(C2268221DjV.LIZ().LIZ().getFileProvider().LJ(null), "video_publish_page_cover.jpg");
                    File parentFile = file.getParentFile();
                    if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                        emitter.onError(new IllegalStateException());
                        return;
                    }
                    if (C540660L2f.LJII(60, Bitmap.CompressFormat.JPEG, bitmap, file)) {
                        emitter.onSuccess(Uri.fromFile(file));
                    } else {
                        emitter.onError(new IllegalStateException());
                    }
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS894S0100000_10(callback, (Function1<? super File, Unit>) 27), 35), new AConsumerS105S0100000_18((Function1) new ALambdaS888S0100000_4((Function1) callback, 700), 35)));
        } else {
            callback.invoke(null);
        }
    }

    @JvmStatic
    public static final void LIZLLL(Context context, SimpleDraweeView coverView, DmtTextView dmtTextView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(coverView, "coverView");
        if (dmtTextView != null) {
            ViewGroup.LayoutParams layoutParams = dmtTextView.getLayoutParams();
            layoutParams.height = (int) UIUtils.dip2Px(context, 28.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, layoutParams);
            dmtTextView.setBackgroundResource(R.drawable.__res_0x7f0817e2);
            dmtTextView.setGravity(17);
            dmtTextView.setPadding(0, 0, 0, 0);
            dmtTextView.setText(R.string.__res_0x7f111381);
            dmtTextView.setTextSize(12.0f);
            dmtTextView.setCompoundDrawablePadding(0);
            dmtTextView.setCompoundDrawables(null, null, null, null);
            C759160TjT.LJ(dmtTextView);
        }
        LIZ(coverView, context);
    }

    public static void LIZIZ(Context context, DmtTextView dmtTextView, String str, int i, int i2) throws Resources.NotFoundException {
        ViewGroup.LayoutParams layoutParams = dmtTextView.getLayoutParams();
        layoutParams.height = -1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, layoutParams);
        int iDip2Px = (int) UIUtils.dip2Px(context, i2);
        dmtTextView.setPadding(iDip2Px, 0, iDip2Px, 0);
        Drawable drawable = context.getResources().getDrawable(i);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        dmtTextView.setCompoundDrawables(drawable, null, null, null);
        if (str != null && str.length() > 0) {
            dmtTextView.setCompoundDrawablePadding((int) UIUtils.dip2Px(context, 4.0f));
            dmtTextView.setFontType("medium");
            dmtTextView.setTextSize(15.0f);
            dmtTextView.setText(str);
        } else {
            dmtTextView.setText((CharSequence) null);
        }
        dmtTextView.setBackgroundResource(R.drawable.__res_0x7f080cca);
    }

    @JvmStatic
    public static final void LIZJ(Context context, ViewGroup container, DmtTextView hashTag, DmtTextView mentionFriend, DmtTextView dmtTextView) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(hashTag, "hashTag");
        Intrinsics.checkNotNullParameter(mentionFriend, "mentionFriend");
        ViewGroup.LayoutParams layoutParams = container.getLayoutParams();
        layoutParams.height = (int) UIUtils.dip2Px(context, 36.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(container, layoutParams);
        LIZIZ(context, hashTag, context.getString(R.string.__res_0x7f113898), R.drawable.__res_0x7f0827ea, 12);
        LIZIZ(context, mentionFriend, context.getString(R.string.__res_0x7f118c9a), R.drawable.__res_0x7f08261e, 12);
        if (dmtTextView != null) {
            CharSequence text = dmtTextView.getText();
            if (text == null || (string = text.toString()) == null) {
                string = null;
            }
            LIZIZ(context, dmtTextView, string, R.drawable.__res_0x7f08064e, 11);
        }
    }
}
