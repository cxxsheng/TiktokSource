package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.share.DefaultShareMultiAppResServiceImp;
import com.ss.android.ugc.aweme.share.config.QrCodeDynamicModel;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.15k6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20647515k6 implements InterfaceC1094520eTn {
    public static final C20647515k6 LIZ = new C20647515k6();

    @Override // X.InterfaceC1094520eTn
    public final int LIZIZ() {
        return 40;
    }

    @Override // X.InterfaceC1094520eTn
    public final ViewGroup LIZLLL(ShareQrcodeConfig config) throws NumberFormatException {
        ViewGroup viewGroup;
        float f;
        String strValueOf;
        Intrinsics.checkNotNullParameter(config, "config");
        Activity context = config.getContext();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d33b8, new FrameLayout(context));
        if (viewInflate instanceof ViewGroup) {
            viewGroup = (ViewGroup) viewInflate;
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            return null;
        }
        QrShowInfo qrShowInfo = config.getQrShowInfo();
        Bundle bundle = qrShowInfo.i;
        if (bundle != null) {
            try {
                String string = bundle.getString("ALBUM_SCORE");
                if (string == null) {
                    string = "0.0";
                }
                f = Float.parseFloat(string);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.qr.v.lon18", "gsv", "java/lang/Exception", ProfileManager.VERSION);
                f = 0.0f;
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._1km_res_0x7f0ab36b);
            String str = "";
            if (f < 8.0f) {
                strValueOf = "";
            } else {
                strValueOf = String.valueOf(f);
            }
            textView.setText(strValueOf);
            String string2 = bundle.getString("KEY_LABEL");
            if (string2 == null) {
                string2 = "";
            }
            String string3 = bundle.getString("KEY_TAG");
            if (string3 == null) {
                string3 = "";
            }
            String string4 = bundle.getString("KEY_TYPE");
            if (string4 == null) {
                string4 = "";
            }
            String string5 = bundle.getString("KEY_REWARD");
            if (string5 != null) {
                str = string5;
            }
            LJFF((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.vyx), context, 10, string2, string4, string3, str, "");
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2qm_res_0x7f0abaaa)).setText(qrShowInfo.f);
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.k92)).setScaleType(ImageView.ScaleType.FIT_XY);
        DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.uje);
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext()));
            dmtStatusView.setVisibility(0);
            dmtStatusView.showLoading();
        }
        return viewGroup;
    }

    @Override // X.InterfaceC1094520eTn
    public final ViewGroup LIZ(ShareQrcodeConfig config) throws NumberFormatException {
        float f;
        String strValueOf;
        Intrinsics.checkNotNullParameter(config, "config");
        Activity context = config.getContext();
        QrCodeDynamicModel dymModel = config.getDymModel();
        QrShowInfo qrShowInfo = config.getQrShowInfo();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d33b9, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ll8);
        if (imageView != null) {
            imageView.setImageBitmap((Bitmap) ((LinkedHashMap) dymModel.LIZ).get(Integer.valueOf(R.id.ll8)));
        }
        Bundle bundle = qrShowInfo.i;
        if (bundle != null) {
            try {
                String string = bundle.getString("ALBUM_SCORE");
                if (string == null) {
                    string = "0.0";
                }
                f = Float.parseFloat(string);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.qr.v.lon18", "gsav", "java/lang/Exception", ProfileManager.VERSION);
                f = 0.0f;
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._1km_res_0x7f0ab36b);
            String str = "";
            if (f < 8.0f) {
                strValueOf = "";
            } else {
                strValueOf = String.valueOf(f);
            }
            textView.setText(strValueOf);
            String string2 = bundle.getString("KEY_LABEL");
            if (string2 == null) {
                string2 = "";
            }
            String string3 = bundle.getString("KEY_TAG");
            if (string3 == null) {
                string3 = "";
            }
            String string4 = bundle.getString("KEY_TYPE");
            if (string4 == null) {
                string4 = "";
            }
            String string5 = bundle.getString("KEY_REWARD");
            if (string5 == null) {
                string5 = "";
            }
            String string6 = bundle.getString("KEY_SUBTITLE");
            if (string6 != null) {
                str = string6;
            }
            LJFF((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.vyx), context, 10, string2, string4, string3, string5, str);
        }
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.u_5_res_0x7f0a8ba8);
        if (imageView2 != null) {
            imageView2.setImageResource(DefaultShareMultiAppResServiceImp.LIZ().getShareCardLogoDes());
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2_7_res_0x7f0abde7);
        if (textView2 != null) {
            textView2.setText(DefaultShareMultiAppResServiceImp.LIZ().getShareSaveDesRes(context));
        }
        ImageView imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.k92);
        if (imageView3 != null) {
            imageView3.setImageBitmap((Bitmap) ((LinkedHashMap) dymModel.LIZ).get(Integer.valueOf(R.id.k92)));
            C20647315k4.LJI(400, imageView3);
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2qm_res_0x7f0abaaa)).setText(qrShowInfo.f);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.qhd);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            Bitmap bitmap = (Bitmap) ((LinkedHashMap) dymModel.LIZ).get(Integer.valueOf(R.id.k92));
            if (bitmap != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(C20647315k4.LIZIZ(bitmap));
            }
        }
        viewGroup.measure(View.MeasureSpec.makeMeasureSpec((int) UIUtils.dip2Px(context, 375.0f), 1073741824), View.MeasureSpec.makeMeasureSpec((int) UIUtils.dip2Px(context, 677.0f), 1073741824));
        viewGroup.layout(0, 0, viewGroup.getMeasuredWidth(), viewGroup.getMeasuredHeight());
        return viewGroup;
    }

    @Override // X.InterfaceC1094520eTn
    public final void LIZJ(boolean z, ShareQrcodeConfig config) {
        DmtStatusView dmtStatusView;
        Intrinsics.checkNotNullParameter(config, "config");
        config.getQrShowInfo().setQrDataLoadFinish(z);
        ViewGroup viewGroupLIZ = config.getDymModel().LIZ();
        if (viewGroupLIZ != null && (dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ, R.id.uje)) != null) {
            dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext()));
            dmtStatusView.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1094520eTn
    public final void LJ(int i, ShareQrcodeConfig config) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(config, "config");
        if (i == R.id.k92) {
            ViewGroup viewGroupLIZ = config.getDymModel().LIZ();
            if (viewGroupLIZ != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ, R.id.k92);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            C20647315k4.LJFF(ReportExperiment.MASK_REPORT, 318, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
    }

    public static void LJFF(TextView textView, Context context, final int i, String label, String str, String str2, String str3, String extraDesc) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        int i3;
        ImageSpan imageSpan;
        String reward = str3;
        String type = str;
        String tag = str2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(reward, "reward");
        Intrinsics.checkNotNullParameter(extraDesc, "extraDesc");
        int i4 = 0;
        if (label.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        String strRelease = "";
        if (!z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(label);
            strRelease = StringBuilderCache.release(sb);
        }
        if (reward.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            if (strRelease.length() != 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(" | ");
                sb3.append(reward);
                reward = StringBuilderCache.release(sb3);
            }
            sb2.append(reward);
            strRelease = StringBuilderCache.release(sb2);
        }
        if (type.length() != 0) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease);
            if (strRelease.length() != 0) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(" | ");
                sb5.append(type);
                type = StringBuilderCache.release(sb5);
            }
            sb4.append(type);
            strRelease = StringBuilderCache.release(sb4);
        }
        if (tag.length() != 0) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(strRelease);
            if (strRelease.length() != 0) {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(" | ");
                sb7.append(tag);
                tag = StringBuilderCache.release(sb7);
            }
            sb6.append(tag);
            strRelease = StringBuilderCache.release(sb6);
        }
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append(strRelease);
        sb8.append(extraDesc);
        String strRelease2 = StringBuilderCache.release(sb8);
        SpannableString spannableString = new SpannableString(strRelease2);
        if (label.length() == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        ImageSpan imageSpan2 = null;
        if (!z3) {
            if (!StringsKt__StringsKt.contains$default((CharSequence) label, (CharSequence) "会员", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) label, (CharSequence) "付费", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) label, (CharSequence) "限免", false, 2, (Object) null)) {
                z4 = false;
                i2 = R.drawable.__res_0x7f085a00;
            } else {
                z4 = true;
                i2 = R.drawable.__res_0x7f085a01;
            }
            final Drawable drawable = ContextCompat.getDrawable(context, i2);
            Resources resources = context.getResources();
            if (z4) {
                i3 = R.color.__res_0x7f0618ed;
            } else {
                i3 = R.color.ConstTextInverse;
            }
            final int color = ResourcesCompat.getColor(resources, i3, null);
            if (drawable != null) {
                float f = i;
                Paint paint = new Paint();
                paint.setColor(ResourcesCompat.getColor(context.getResources(), R.color.ConstTextInverse, null));
                paint.setAntiAlias(true);
                paint.setTextAlign(Paint.Align.LEFT);
                paint.setTextSize(C085A.LIZ(f));
                drawable.setBounds(0, 0, (int) (paint.measureText(label) + C085A.LIZ(6.0f)), (int) C085A.LIZ(f + 4.0f));
                final float fLIZIZ = C085A.LIZIZ(3);
                C085A.LIZIZ(2);
                imageSpan = new ImageSpan(fLIZIZ, i, color, drawable) { // from class: X.08bS
                    public final float a;
                    public final int b;
                    public final int c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(drawable);
                        Intrinsics.checkNotNullParameter(drawable, "drawable");
                        this.a = fLIZIZ;
                        this.b = i;
                        this.c = color;
                    }

                    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                    public final void draw(Canvas canvas, CharSequence charSequence, int i5, int i6, float f2, int i7, int i8, int i9, Paint paint2) {
                        Intrinsics.checkNotNullParameter(canvas, "canvas");
                        Intrinsics.checkNotNullParameter(paint2, "paint");
                        Drawable drawable2 = getDrawable();
                        int i10 = ((i9 - i7) / 2) - (drawable2.getBounds().bottom / 2);
                        canvas.save();
                        canvas.translate(f2, i10);
                        drawable2.draw(canvas);
                        if (charSequence != null) {
                            Paint paint3 = new Paint();
                            paint3.setColor(this.c);
                            paint3.setAntiAlias(true);
                            paint3.setTextAlign(Paint.Align.LEFT);
                            paint3.setTextSize(UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), this.b));
                            canvas.drawText(charSequence.subSequence(i5, i6).toString(), this.a, drawable2.getBounds().bottom - paint2.getFontMetricsInt().descent, paint3);
                        }
                        canvas.restore();
                    }
                };
            } else {
                imageSpan = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, imageSpan, 0, label.length(), 17);
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) strRelease2, (CharSequence) "|", false, 2, (Object) null)) {
            Drawable drawable2 = ContextCompat.getDrawable(context, R.drawable.__res_0x7f085a02);
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, 4, 28);
                imageSpan2 = new ImageSpan(drawable2, 1);
            }
            int i5 = 0;
            while (i4 < strRelease2.length()) {
                int i6 = i5 + 1;
                if (strRelease2.charAt(i4) == '|') {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, imageSpan2, i5, i6, 17);
                }
                i4++;
                i5 = i6;
            }
        }
        if (textView != null) {
            textView.setText(spannableString);
        }
    }
}
