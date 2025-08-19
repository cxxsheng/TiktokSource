package X;

import android.app.PendingIntent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.widget.RemoteViews;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.user.engagement.common.service.SettingsServiceImpl;
import com.bytedance.user.engagement.common.settings.LocalSettings;
import com.bytedance.user.engagement.common.settings.OnlineSettings;
import com.bytedance.user.engagement.service.WidgetService;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Hyu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C462970Hyu {
    public static C462980Hyv LIZ;
    public static int LIZIZ;

    public static WidgetService.IconWidgetAbilityStatus LIZIZ() {
        SettingsServiceImpl settingsServiceImpl = SettingsServiceImpl.LIZ;
        LocalSettings localSettingsLIZ = settingsServiceImpl.LIZ();
        LIZIZ = localSettingsLIZ.LLLIIIIL();
        int iLLLLLZ = localSettingsLIZ.LLLLLZ();
        if (LIZIZ > 0 && iLLLLLZ > 0) {
            OnlineSettings onlineSettingsLIZIZ = settingsServiceImpl.LIZIZ();
            if (!onlineSettingsLIZIZ.LJJJJZ()) {
                return WidgetService.IconWidgetAbilityStatus.NOT_ENABLE;
            }
            Intrinsics.checkNotNull(C463110Hz8.LIZIZ);
            if (LIZ == null) {
                JSONObject jSONObjectLLIIJI = onlineSettingsLIZIZ.LLIIJI();
                if (jSONObjectLLIIJI.length() == 0) {
                    return WidgetService.IconWidgetAbilityStatus.SETTINGS_NOT_READY;
                }
                LIZ = new C462980Hyv(jSONObjectLLIIJI);
            }
            C462980Hyv c462980Hyv = LIZ;
            Intrinsics.checkNotNull(c462980Hyv);
            if (!c462980Hyv.LJIIIIZZ) {
                return WidgetService.IconWidgetAbilityStatus.NOT_SUPPORT;
            }
            return WidgetService.IconWidgetAbilityStatus.SUPPORT;
        }
        return WidgetService.IconWidgetAbilityStatus.ICON_START_INTENT_NOT_INJECT;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RemoteViews LIZ(int i, Bitmap bitmap, String str, C462980Hyv c462980Hyv, PendingIntent pendingIntent, C462990Hyw c462990Hyw, C463000Hyx c463000Hyx) {
        int i2;
        Bitmap bitmap2;
        String str2;
        int i3;
        int i4;
        RemoteViews remoteViews;
        String str3;
        Bitmap bitmapLIZ;
        int i5;
        int i6;
        int i7;
        RemoteViews remoteViews2;
        String str4;
        Bitmap bitmapLIZ2;
        C463000Hyx c463000Hyx2 = c463000Hyx;
        Bitmap bitmapLIZ3 = bitmap;
        String string = str;
        if (Intrinsics.areEqual(SettingsServiceImpl.LIZ.LIZIZ().LJLJLJ(), "V1")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getRemoteViewsByDrawBitmap() called with: config = ");
            sb.append(c462980Hyv);
            sb.append(", iconSizeW = ");
            sb.append(i);
            sb.append(", appName = ");
            sb.append(string);
            sb.append(", iconBitmap = ");
            sb.append(bitmapLIZ3);
            sb.append(", redBadgeBuildConfig = ");
            sb.append(c462990Hyw);
            sb.append(", clickIntent = ");
            sb.append(pendingIntent);
            C463080Hz5.LIZLLL("IconWidgetServiceImpl", StringBuilderCache.release(sb));
            if (c462980Hyv.LJIIJ <= 0) {
                c462980Hyv.LJIIJ = C463010Hyy.LIZ(C463110Hz8.LIZIZ(), 10.0f);
            }
            int i8 = c462980Hyv.LJIIIZ;
            if (i8 <= 0) {
                i8 = i - c462980Hyv.LJIIJ;
            }
            int i9 = c462980Hyv.LJIIJ / 2;
            int i10 = c462980Hyv.LJIIJJI;
            if (i9 > i10) {
                i3 = i9 - i10;
            } else {
                i3 = 0;
            }
            Paint paint = new Paint(1);
            if (c462980Hyv.LJIL) {
                paint.setTypeface(Typeface.DEFAULT_BOLD);
            }
            paint.setTextSize(c462980Hyv.LJIILLIIL);
            int i11 = c462980Hyv.LJIIZILJ;
            if (i11 != 0) {
                C463080Hz5.LIZ("IconWidgetServiceImpl", Intrinsics.stringPlus("update app name text color to ", Integer.valueOf(i11)));
                i4 = c462980Hyv.LJIIZILJ;
            } else {
                i4 = -1;
            }
            paint.setColor(i4);
            float fMeasureText = paint.measureText(string);
            float f = paint.getFontMetrics().descent - paint.getFontMetrics().ascent;
            int i12 = c462980Hyv.LJIIJJI + (i3 * 2) + i8 + c462980Hyv.LJIIL;
            float f2 = i12;
            if (fMeasureText > f2) {
                float f3 = i;
                if (fMeasureText > f3) {
                    string = TextUtils.ellipsize(string, new TextPaint(paint), f3, TextUtils.TruncateAt.END).toString();
                }
                if (paint.measureText(string) >= f2) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getRemoteViewsByDrawBitmap() called with: config = ");
                    sb2.append(c462980Hyv);
                    sb2.append(", iconSizeW = ");
                    sb2.append(i);
                    sb2.append(", appName = ");
                    sb2.append(string);
                    sb2.append(", iconBitmap = ");
                    sb2.append(bitmapLIZ3);
                    sb2.append(", redBadgeBuildConfig = ");
                    sb2.append(c462990Hyw);
                    sb2.append(", clickIntent = ");
                    sb2.append(pendingIntent);
                    C463080Hz5.LIZLLL("IconWidgetServiceImpl", StringBuilderCache.release(sb2));
                    if (c462980Hyv.LJIIJ <= 0) {
                        c462980Hyv.LJIIJ = C463010Hyy.LIZ(C463110Hz8.LIZIZ(), 10.0f);
                    }
                    int i13 = c462980Hyv.LJIIIZ;
                    if (i13 <= 0) {
                        i13 = i - c462980Hyv.LJIIJ;
                    }
                    int i14 = c462980Hyv.LJIIJ / 2;
                    int i15 = c462980Hyv.LJIIJJI;
                    if (i14 > i15) {
                        i5 = i14 - i15;
                    } else {
                        i5 = 0;
                    }
                    Paint paint2 = new Paint(1);
                    if (c462980Hyv.LJIL) {
                        paint2.setTypeface(Typeface.DEFAULT_BOLD);
                    }
                    paint2.setTextSize(c462980Hyv.LJIILLIIL);
                    int i16 = c462980Hyv.LJIIZILJ;
                    if (i16 != 0) {
                        C463080Hz5.LIZ("IconWidgetServiceImpl", Intrinsics.stringPlus("update app name text color to ", Integer.valueOf(i16)));
                        i6 = c462980Hyv.LJIIZILJ;
                    } else {
                        i6 = -1;
                    }
                    paint2.setColor(i6);
                    float fMeasureText2 = paint2.measureText(string);
                    float f4 = paint2.getFontMetrics().descent - paint2.getFontMetrics().ascent;
                    int i17 = c462980Hyv.LJIIJJI + (i5 * 2) + i13 + c462980Hyv.LJIIL;
                    int i18 = c462980Hyv.LJIILIIL + i5 + i13 + c462980Hyv.LJIJ + ((int) f4) + c462980Hyv.LJIILJJIL;
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i17, i18, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                    Matrix matrix = new Matrix();
                    float f5 = i13;
                    float width = f5 / bitmapLIZ3.getWidth();
                    matrix.setScale(width, f5 / bitmapLIZ3.getHeight());
                    float f6 = i5;
                    matrix.postTranslate(c462980Hyv.LJIIJJI + f6, c462980Hyv.LJIILIIL + f6);
                    Paint paint3 = new Paint(1);
                    int i19 = c462980Hyv.LJIILL;
                    if (i19 > 0) {
                        C463080Hz5.LIZ("IconWidgetServiceImpl", Intrinsics.stringPlus("add round corner for icon bitmap,round:", Integer.valueOf(i19)));
                        bitmapLIZ3 = C04A7.LIZ((int) (c462980Hyv.LJIILL / width), bitmapLIZ3);
                        Intrinsics.checkNotNullExpressionValue(bitmapLIZ3, "getRoundedCornerBitmap(i…nRound / scaleX).toInt())");
                    }
                    canvas.drawBitmap(bitmapLIZ3, matrix, paint3);
                    if (c462990Hyw != null) {
                        if (c462990Hyw.LIZ != null) {
                            bitmapLIZ2 = c462990Hyw.LIZ;
                        } else if (c462990Hyw != null && (str4 = c462990Hyw.LIZIZ) != null && str4.length() > 0) {
                            bitmapLIZ2 = C463090Hz6.LIZ(c462990Hyw.LIZIZ);
                        }
                        if (bitmapLIZ2 != null) {
                            canvas.drawBitmap(bitmapLIZ2, (i17 - c462980Hyv.LJIIL) - bitmapLIZ2.getWidth(), c462980Hyv.LJIILIIL, paint3);
                        }
                    }
                    if (fMeasureText2 > 0.0f) {
                        i7 = (int) fMeasureText2;
                    } else {
                        i7 = i17;
                    }
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i7, i18, Bitmap.Config.ARGB_8888);
                    Canvas canvas2 = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
                    canvas2.drawText(string, 0.0f, ((((c462980Hyv.LJIILIIL + i5) + i13) + c462980Hyv.LJIJ) + f4) - paint2.getFontMetrics().descent, paint2);
                    Matrix matrix2 = new Matrix();
                    matrix2.postTranslate((fMeasureText2 - i17) / 2, 0.0f);
                    canvas2.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, matrix2, paint3);
                    if (c462980Hyv.LJIJJ == 4) {
                        remoteViews2 = new RemoteViews(C463110Hz8.LIZIZ().getPackageName(), R.layout.__res_0x7f0d002d);
                    } else {
                        remoteViews2 = new RemoteViews(C463110Hz8.LIZIZ().getPackageName(), R.layout.__res_0x7f0d002e);
                    }
                    remoteViews2.setImageViewBitmap(R.id.n, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
                    remoteViews2.setOnClickPendingIntent(R.id.fc, pendingIntent);
                    return remoteViews2;
                }
                fMeasureText = f2;
            }
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i12, c462980Hyv.LJIILIIL + i3 + i8 + c462980Hyv.LJIJ + ((int) f) + c462980Hyv.LJIILJJIL, Bitmap.Config.ARGB_8888);
            Canvas canvas3 = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3);
            Matrix matrix3 = new Matrix();
            float f7 = i8;
            float width2 = f7 / bitmapLIZ3.getWidth();
            matrix3.setScale(width2, f7 / bitmapLIZ3.getHeight());
            float f8 = i3;
            matrix3.postTranslate(c462980Hyv.LJIIJJI + f8, c462980Hyv.LJIILIIL + f8);
            Paint paint4 = new Paint(1);
            if (c463000Hyx2 == null) {
                c463000Hyx2 = new C463000Hyx(true);
            }
            int i20 = c462980Hyv.LJIILL;
            if (i20 > 0 && c463000Hyx2.LIZ) {
                C463080Hz5.LIZ("IconWidgetServiceImpl", Intrinsics.stringPlus("add round corner for icon bitmap,round:", Integer.valueOf(i20)));
                bitmapLIZ3 = C04A7.LIZ((int) (c462980Hyv.LJIILL / width2), bitmapLIZ3);
                Intrinsics.checkNotNullExpressionValue(bitmapLIZ3, "getRoundedCornerBitmap(i…nRound / scaleX).toInt())");
            }
            canvas3.drawBitmap(bitmapLIZ3, matrix3, paint4);
            if (c462990Hyw != null) {
                if (c462990Hyw.LIZ != null) {
                    bitmapLIZ = c462990Hyw.LIZ;
                } else if (c462990Hyw != null && (str3 = c462990Hyw.LIZIZ) != null && str3.length() > 0) {
                    bitmapLIZ = C463090Hz6.LIZ(c462990Hyw.LIZIZ);
                }
                if (bitmapLIZ != null) {
                    canvas3.drawBitmap(bitmapLIZ, (f2 - c462980Hyv.LJIIL) - bitmapLIZ.getWidth(), c462980Hyv.LJIILIIL, paint4);
                }
            }
            canvas3.drawText(string, (f2 - fMeasureText) / 2, ((((c462980Hyv.LJIILIIL + i3) + i8) + c462980Hyv.LJIJ) + f) - paint.getFontMetrics().descent, paint);
            if (c462980Hyv.LJIJJ == 4) {
                remoteViews = new RemoteViews(C463110Hz8.LIZIZ().getPackageName(), R.layout.__res_0x7f0d002d);
            } else {
                remoteViews = new RemoteViews(C463110Hz8.LIZIZ().getPackageName(), R.layout.__res_0x7f0d002e);
            }
            remoteViews.setImageViewBitmap(R.id.n, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3);
            remoteViews.setOnClickPendingIntent(R.id.fc, pendingIntent);
            return remoteViews;
        }
        if (c462980Hyv.LJIJJ == 2) {
            i2 = R.layout.__res_0x7f0d002c;
        } else {
            i2 = R.layout.__res_0x7f0d002b;
        }
        RemoteViews remoteViews3 = new RemoteViews(C463110Hz8.LIZIZ().getPackageName(), i2);
        int i21 = c462980Hyv.LJIIIZ;
        if (i21 <= 0) {
            i21 = i - c462980Hyv.LJIIJ;
        }
        if (c462990Hyw == null) {
            bitmap2 = null;
        } else {
            Bitmap bitmap3 = c462990Hyw.LIZ;
            if (bitmap3 != null) {
                remoteViews3.setViewVisibility(R.id.k, 0);
                remoteViews3.setImageViewBitmap(R.id.k, bitmap3);
                if (c462980Hyv.LJIJJ == 2) {
                    int i22 = c462980Hyv.LJIJJLI;
                    int i23 = i22 / 2;
                    remoteViews3.setViewPadding(R.id.j, i23, i22, i23, 0);
                    int iLIZ = C463010Hyy.LIZ(C463110Hz8.LIZIZ(), 6.0f);
                    int i24 = iLIZ / 2;
                    remoteViews3.setViewPadding(R.id.n, i24, iLIZ, i24, 0);
                    i21 = (i21 - i22) - iLIZ;
                }
            }
            bitmap2 = c462990Hyw.LIZ;
        }
        if (bitmap2 == null) {
            remoteViews3.setViewVisibility(R.id.k, 8);
        }
        C463080Hz5.LIZ("IconWidgetServiceImpl", "update icon bitmap size to " + i21 + 'x' + i21);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapLIZ3, i21, i21, false);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(iconB…ze, finalIconSize, false)");
        int i25 = c462980Hyv.LJIILL;
        if (i25 > 0) {
            C463080Hz5.LIZ("IconWidgetServiceImpl", Intrinsics.stringPlus("add round corner for icon bitmap,round:", Integer.valueOf(i25)));
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = C04A7.LIZ(c462980Hyv.LJIILL, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "getRoundedCornerBitmap(f…Bitmap, config.iconRound)");
        }
        remoteViews3.setImageViewBitmap(R.id.n, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap);
        int i26 = c462980Hyv.LJIILLIIL;
        if (i26 > 0) {
            C463080Hz5.LIZ("IconWidgetServiceImpl", Intrinsics.stringPlus("update app name text size to ", Float.valueOf(i26)));
            remoteViews3.setTextViewTextSize(R.id.o, 0, c462980Hyv.LJIILLIIL);
        }
        int i27 = c462980Hyv.LJIJI;
        if (i27 > 0) {
            C463080Hz5.LIZ("IconWidgetServiceImpl", Intrinsics.stringPlus("set app name horizontal padding ", Integer.valueOf(i27)));
            int i28 = c462980Hyv.LJIJI;
            remoteViews3.setViewPadding(R.id.jm, i28, 0, i28, 0);
        }
        int i29 = c462980Hyv.LJIIZILJ;
        if (i29 != 0) {
            C463080Hz5.LIZ("IconWidgetServiceImpl", Intrinsics.stringPlus("update app name text color to ", Integer.valueOf(i29)));
            remoteViews3.setTextColor(R.id.o, c462980Hyv.LJIIZILJ);
        }
        if (c462980Hyv.LJIJJ == 1) {
            SpannableString spannableString = new SpannableString(string);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 0, string.length(), 33);
            str2 = spannableString;
        } else {
            str2 = string;
        }
        remoteViews3.setTextViewText(R.id.o, str2);
        int i30 = c462980Hyv.LJIJ;
        if (i30 > 0) {
            C463080Hz5.LIZ("IconWidgetServiceImpl", Intrinsics.stringPlus("set app name text margin top to ", Integer.valueOf(i30)));
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i21, c462980Hyv.LJIJ, Bitmap.Config.ARGB_8888);
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap4.eraseColor(0);
            remoteViews3.setImageViewBitmap(R.id.p, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap4);
            remoteViews3.setViewVisibility(R.id.p, 0);
        } else {
            remoteViews3.setViewVisibility(R.id.p, 8);
        }
        C463080Hz5.LIZ("IconWidgetServiceImpl", "add padding for widget container:" + c462980Hyv.LJIIJJI + '-' + c462980Hyv.LJIILIIL + '-' + c462980Hyv.LJIIL + '-' + c462980Hyv.LJIILJJIL);
        remoteViews3.setViewPadding(R.id.jm, c462980Hyv.LJIIJJI, c462980Hyv.LJIILIIL, c462980Hyv.LJIIL, c462980Hyv.LJIILJJIL);
        remoteViews3.setOnClickPendingIntent(R.id.fc, pendingIntent);
        return remoteViews3;
    }
}
