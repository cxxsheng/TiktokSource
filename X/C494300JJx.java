package X;

import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.TypedValue;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0JJx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C494300JJx {
    /* JADX WARN: Type inference failed for: r4v2, types: [T, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    public static boolean LIZ(final DuxTextView gameMsgTextView, C488370Iym message) throws InterruptedException {
        Html.ImageGetter imageGetter;
        Spanned spannedFromHtml;
        final ?? SubSequence;
        Intrinsics.checkNotNullParameter(gameMsgTextView, "gameMsgTextView");
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.LIZIZ() != null && !TextUtils.isEmpty(message.LIZIZ())) {
            String str = message.LIZIZ();
            Intrinsics.checkNotNullParameter(str, "str");
            Object tag = gameMsgTextView.getTag(R.layout.__res_0x7f0d2544);
            if (tag instanceof C1792550wde) {
                imageGetter = (C1792550wde) tag;
            } else {
                imageGetter = new Html.ImageGetter(gameMsgTextView) { // from class: X.0wde
                    public final TextView LIZ;
                    public final int LIZIZ;
                    public final int LIZJ;
                    public final ColorDrawable LIZLLL;

                    {
                        int iDip2Px;
                        int iDip2Px2;
                        this.LIZ = gameMsgTextView;
                        if (gameMsgTextView != null) {
                            iDip2Px = (int) UIUtils.dip2Px(gameMsgTextView.getContext(), 14.0f);
                        } else {
                            iDip2Px = 0;
                        }
                        this.LIZIZ = iDip2Px;
                        if (gameMsgTextView != null) {
                            iDip2Px2 = (int) UIUtils.dip2Px(gameMsgTextView.getContext(), 10.0f);
                        } else {
                            iDip2Px2 = 0;
                        }
                        this.LIZJ = iDip2Px2;
                        ColorDrawable colorDrawable = new ColorDrawable(0);
                        colorDrawable.setBounds(0, 0, 0, 0);
                        this.LIZLLL = colorDrawable;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:21:0x00a3  */
                    /* JADX WARN: Removed duplicated region for block: B:23:0x00a6  */
                    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.String] */
                    /* JADX WARN: Type inference failed for: r6v8, types: [android.graphics.drawable.Drawable] */
                    @Override // android.text.Html.ImageGetter
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final android.graphics.drawable.Drawable getDrawable(java.lang.String r16) {
                        /*
                            Method dump skipped, instructions count: 493
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1792550wde.getDrawable(java.lang.String):android.graphics.drawable.Drawable");
                    }
                };
                gameMsgTextView.setTag(R.layout.__res_0x7f0d2544, imageGetter);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                spannedFromHtml = Html.fromHtml(str, 63, imageGetter, null);
            } else {
                spannedFromHtml = Html.fromHtml(str, imageGetter, null);
            }
            if (spannedFromHtml == null) {
                SubSequence = "";
            } else {
                int length = spannedFromHtml.length();
                do {
                    length--;
                    if (length < 0) {
                        break;
                    }
                } while (Character.isWhitespace(spannedFromHtml.charAt(length)));
                SubSequence = spannedFromHtml.subSequence(0, length + 1);
            }
            if (StringsKt__StringsKt.trim((CharSequence) SubSequence).length() > 0) {
                gameMsgTextView.setVisibility(0);
                gameMsgTextView.setEllipsize(TextUtils.TruncateAt.END);
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = SubSequence;
                if (message.LIZ() != null && !TextUtils.isEmpty(message.LIZ())) {
                    final CountDownLatch countDownLatch = new CountDownLatch(1);
                    ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).getBitmap(message.LIZ(), new BdpImageService.GetBitmapListener() { // from class: X.0JJy
                        /* JADX WARN: Type inference failed for: r3v1, types: [T, android.text.SpannableStringBuilder, java.lang.Object] */
                        @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService.GetBitmapListener
                        public final void consume(String url, Bitmap bitmap) {
                            Intrinsics.checkNotNullParameter(url, "url");
                            if (bitmap == null) {
                                countDownLatch.countDown();
                                return;
                            }
                            C2188908b6 c2188908b6 = new C2188908b6(gameMsgTextView.getContext(), bitmap);
                            c2188908b6.a = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            ?? spannable = new SpannableStringBuilder().append("*", c2188908b6, 33).append(SubSequence);
                            BdpLogger.d("CastFloatTextMessageView", "load badge image success");
                            Ref.ObjectRef<CharSequence> objectRef2 = objectRef;
                            Intrinsics.checkNotNullExpressionValue(spannable, "spannable");
                            objectRef2.element = spannable;
                            countDownLatch.countDown();
                        }
                    });
                    try {
                        countDownLatch.await(3L, TimeUnit.SECONDS);
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.liv7.v.CastFloatTextMessageView$Companion", "renderMessageView", "java/lang/InterruptedException", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("makeUploadParam err: ");
                        sb.append(e);
                        BdpLogger.d("CastFloatTextMessageView", StringBuilderCache.release(sb));
                    }
                }
                gameMsgTextView.setText((CharSequence) objectRef.element);
                return true;
            }
            gameMsgTextView.setVisibility(8);
        }
        return false;
    }
}
