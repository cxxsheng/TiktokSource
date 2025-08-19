package X;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.experiment.UgJingxuanShareQrcodeNewStyle;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.share.DefaultShareMultiAppResServiceImp;
import com.ss.android.ugc.aweme.share.config.QrCodeDynamicModel;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0eTr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1094560eTr {
    public static final List<InterfaceC1094520eTn> LIZ;

    static {
        List<InterfaceC1094520eTn> listListOf;
        Lazy lazy = UgJingxuanShareQrcodeNewStyle.LIZ;
        if (((Boolean) UgJingxuanShareQrcodeNewStyle.LIZ.getValue()).booleanValue()) {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(new InterfaceC1094520eTn() { // from class: X.0eTq
                @Override // X.InterfaceC1094520eTn
                public final int LIZIZ() {
                    return 40;
                }

                public static Bitmap LJFF(Bitmap bitmap) {
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                    Paint paint = new Paint();
                    paint.setAntiAlias(true);
                    canvas.drawCircle(bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f, RangesKt___RangesKt.coerceAtMost(bitmap.getWidth(), bitmap.getHeight()) / 2.0f, paint);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                    return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                }

                @Override // X.InterfaceC1094520eTn
                public final ViewGroup LIZ(ShareQrcodeConfig config) {
                    Object obj;
                    Aweme aweme;
                    Long lValueOf;
                    AwemeStatistics statistics;
                    long commentCount;
                    AwemeStatistics statistics2;
                    long diggCount;
                    AwemeStatistics statistics3;
                    AwemeStatistics statistics4;
                    String str;
                    Bitmap bitmapLJFF;
                    Intrinsics.checkNotNullParameter(config, "config");
                    Activity context = config.getContext();
                    QrCodeDynamicModel dymModel = config.getDymModel();
                    QrShowInfo qrShowInfo = config.getQrShowInfo();
                    String string = null;
                    View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3396, (ViewGroup) null);
                    Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
                    ViewGroup viewGroup = (ViewGroup) viewInflate;
                    ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ll8);
                    if (imageView != null) {
                        imageView.setImageBitmap((Bitmap) ((LinkedHashMap) dymModel.LIZ).get(Integer.valueOf(R.id.ll8)));
                    }
                    try {
                        AvatarImageView avatarImageView = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.avatar);
                        if (avatarImageView != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("用户头像 ");
                            sb.append(qrShowInfo.h);
                            CrashlyticsWrapper.log("JingxuanQrcodeView", StringBuilderCache.release(sb));
                            Bitmap bitmap = (Bitmap) ((LinkedHashMap) dymModel.LIZ).get(Integer.valueOf(R.id.avatar));
                            if (bitmap != null) {
                                bitmapLJFF = LJFF(bitmap);
                            } else {
                                bitmapLJFF = null;
                            }
                            avatarImageView.setImageBitmap(bitmapLJFF);
                            avatarImageView.setClipToOutline(true);
                            avatarImageView.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
                        }
                        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.k92);
                        if (imageView2 != null) {
                            imageView2.setImageBitmap((Bitmap) ((LinkedHashMap) dymModel.LIZ).get(Integer.valueOf(R.id.k92)));
                            int i = config.getDymModel().LJ.getInt("size_pre", 0);
                            ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                            if (i != -1) {
                                if (i != 0 && i == 1) {
                                    str = "H,4:3";
                                } else {
                                    str = "H,1:1";
                                }
                            } else {
                                str = "H,3:4";
                            }
                            layoutParams2.dimensionRatio = str;
                            imageView2.requestLayout();
                        }
                        Bundle bundle = config.getQrShowInfo().i;
                        if (bundle != null) {
                            obj = bundle.get("aweme");
                        } else {
                            obj = null;
                        }
                        if (obj instanceof Aweme) {
                            aweme = (Aweme) obj;
                        } else {
                            aweme = null;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("aweme?.statistics?.diggCount ");
                        if (aweme == null || (statistics4 = aweme.getStatistics()) == null) {
                            lValueOf = null;
                        } else {
                            lValueOf = Long.valueOf(statistics4.getDiggCount());
                        }
                        sb2.append(lValueOf);
                        CrashlyticsWrapper.log("JingxuanQrcodeView", StringBuilderCache.release(sb2));
                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.or_);
                        long shareCount = 0;
                        if (textView != null) {
                            if (aweme != null && (statistics3 = aweme.getStatistics()) != null) {
                                diggCount = statistics3.getDiggCount();
                            } else {
                                diggCount = 0;
                            }
                            String strLIZIZ = C1HGI.LIZIZ(diggCount);
                            strLIZIZ.toString();
                            textView.setText(strLIZIZ);
                        }
                        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ebf);
                        if (textView2 != null) {
                            if (aweme != null && (statistics2 = aweme.getStatistics()) != null) {
                                commentCount = statistics2.getCommentCount();
                            } else {
                                commentCount = 0;
                            }
                            String strLIZIZ2 = C1HGI.LIZIZ(commentCount);
                            strLIZIZ2.toString();
                            textView2.setText(strLIZIZ2);
                        }
                        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.x4p);
                        if (textView3 != null) {
                            if (aweme != null && (statistics = aweme.getStatistics()) != null) {
                                shareCount = statistics.getShareCount();
                            }
                            String strLIZIZ3 = C1HGI.LIZIZ(shareCount);
                            strLIZIZ3.toString();
                            textView3.setText(strLIZIZ3);
                        }
                        Bundle bundle2 = config.getQrShowInfo().i;
                        if (bundle2 != null) {
                            string = bundle2.getString("avatar_name");
                        }
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.bfk)).setText(string);
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.des)).setText(qrShowInfo.g);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.qr.v.JingxuanQrcodeView", "gsav", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.logException(e);
                    }
                    viewGroup.measure(View.MeasureSpec.makeMeasureSpec((int) UIUtils.dip2Px(context, 375.0f), 1073741824), View.MeasureSpec.makeMeasureSpec((int) UIUtils.dip2Px(context, 678.0f), 1073741824));
                    viewGroup.layout(0, 0, viewGroup.getMeasuredWidth(), viewGroup.getMeasuredHeight());
                    return viewGroup;
                }

                @Override // X.InterfaceC1094520eTn
                public final ViewGroup LIZLLL(ShareQrcodeConfig config) {
                    ViewGroup viewGroup;
                    Object obj;
                    Aweme aweme;
                    Long lValueOf;
                    AwemeStatistics statistics;
                    long commentCount;
                    AwemeStatistics statistics2;
                    long diggCount;
                    AwemeStatistics statistics3;
                    AwemeStatistics statistics4;
                    Intrinsics.checkNotNullParameter(config, "config");
                    Activity context = config.getContext();
                    QrCodeDynamicModel dymModel = config.getDymModel();
                    QrShowInfo qrShowInfo = config.getQrShowInfo();
                    View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1eae, new FrameLayout(context));
                    String string = null;
                    if (viewInflate instanceof ViewGroup) {
                        viewGroup = (ViewGroup) viewInflate;
                    } else {
                        viewGroup = null;
                    }
                    if (viewGroup == null) {
                        return null;
                    }
                    try {
                        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.k92);
                        if (imageView != null) {
                            imageView.setImageBitmap((Bitmap) ((LinkedHashMap) dymModel.LIZ).get(Integer.valueOf(R.id.k92)));
                        }
                        Bundle bundle = config.getQrShowInfo().i;
                        if (bundle != null) {
                            obj = bundle.get("aweme");
                        } else {
                            obj = null;
                        }
                        if (obj instanceof Aweme) {
                            aweme = (Aweme) obj;
                        } else {
                            aweme = null;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("aweme?.statistics?.diggCount ");
                        if (aweme == null || (statistics4 = aweme.getStatistics()) == null) {
                            lValueOf = null;
                        } else {
                            lValueOf = Long.valueOf(statistics4.getDiggCount());
                        }
                        sb.append(lValueOf);
                        CrashlyticsWrapper.log("JingxuanQrcodeView", StringBuilderCache.release(sb));
                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.or_);
                        long shareCount = 0;
                        if (textView != null) {
                            if (aweme != null && (statistics3 = aweme.getStatistics()) != null) {
                                diggCount = statistics3.getDiggCount();
                            } else {
                                diggCount = 0;
                            }
                            String strLIZIZ = C1HGI.LIZIZ(diggCount);
                            strLIZIZ.toString();
                            textView.setText(strLIZIZ);
                        }
                        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ebf);
                        if (textView2 != null) {
                            if (aweme != null && (statistics2 = aweme.getStatistics()) != null) {
                                commentCount = statistics2.getCommentCount();
                            } else {
                                commentCount = 0;
                            }
                            String strLIZIZ2 = C1HGI.LIZIZ(commentCount);
                            strLIZIZ2.toString();
                            textView2.setText(strLIZIZ2);
                        }
                        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.x4p);
                        if (textView3 != null) {
                            if (aweme != null && (statistics = aweme.getStatistics()) != null) {
                                shareCount = statistics.getShareCount();
                            }
                            String strLIZIZ3 = C1HGI.LIZIZ(shareCount);
                            strLIZIZ3.toString();
                            textView3.setText(strLIZIZ3);
                        }
                        Bundle bundle2 = config.getQrShowInfo().i;
                        if (bundle2 != null) {
                            string = bundle2.getString("avatar_name");
                        }
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.bfk)).setText(string);
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.des)).setText(qrShowInfo.g);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.qr.v.JingxuanQrcodeView", "gsv", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.logException(e);
                    }
                    DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.uje);
                    if (dmtStatusView != null) {
                        dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext()));
                        dmtStatusView.setVisibility(0);
                        dmtStatusView.showLoading();
                    }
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
                    Intrinsics.checkNotNullParameter(config, "config");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                    if (i == R.id.k92) {
                        if (((Bitmap) ((LinkedHashMap) config.getDymModel().LIZ).get(Integer.valueOf(i))) == null) {
                            return;
                        }
                        float width = r0.getWidth() / r0.getHeight();
                        ViewGroup viewGroupLIZ = config.getDymModel().LIZ();
                        if (viewGroupLIZ != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ, R.id.k92);
                        }
                        if (width <= 0.75f) {
                            config.getDymModel().LJ.putInt("size_pre", -1);
                            C20647315k4.LJFF(ReportExperiment.MASK_REPORT, 318, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                            return;
                        } else if (width >= 1.3333334f) {
                            config.getDymModel().LJ.putInt("size_pre", 1);
                            C20647315k4.LJFF(ReportExperiment.MASK_REPORT, 180, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                            return;
                        } else {
                            config.getDymModel().LJ.putInt("size_pre", 0);
                            C20647315k4.LJFF(ReportExperiment.MASK_REPORT, ReportExperiment.MASK_REPORT, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                            return;
                        }
                    }
                    if (i == R.id.avatar) {
                        ViewGroup viewGroupLIZ2 = config.getDymModel().LIZ();
                        if (viewGroupLIZ2 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ2, R.id.avatar);
                        }
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.ui.AvatarImageView");
                        DraweeView draweeView = (DraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        Bitmap bitmap = (Bitmap) ((LinkedHashMap) config.getDymModel().LIZ).get(Integer.valueOf(i));
                        if (bitmap == null) {
                            return;
                        }
                        draweeView.setImageBitmap(LJFF(bitmap));
                    }
                }
            });
        } else {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(new InterfaceC1094520eTn() { // from class: X.15k1
                @Override // X.InterfaceC1094520eTn
                public final int LIZIZ() {
                    return 40;
                }

                @Override // X.InterfaceC1094520eTn
                public final ViewGroup LIZLLL(ShareQrcodeConfig config) {
                    ViewGroup viewGroup;
                    Intrinsics.checkNotNullParameter(config, "config");
                    Activity context = config.getContext();
                    View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d33e9, new FrameLayout(context));
                    if (!(viewInflate instanceof ViewGroup) || (viewGroup = (ViewGroup) viewInflate) == null) {
                        return null;
                    }
                    QrShowInfo qrShowInfo = config.getQrShowInfo();
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._1qa_res_0x7f0ab453)).setText(qrShowInfo.f);
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2_i_res_0x7f0abdf6)).setText(qrShowInfo.g);
                    ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.k92)).setScaleType(ImageView.ScaleType.CENTER_CROP);
                    DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.uje);
                    if (dmtStatusView != null) {
                        dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext()));
                        dmtStatusView.setVisibility(0);
                        dmtStatusView.showLoading();
                    }
                    return viewGroup;
                }

                @Override // X.InterfaceC1094520eTn
                public final ViewGroup LIZ(ShareQrcodeConfig config) {
                    Intrinsics.checkNotNullParameter(config, "config");
                    Activity context = config.getContext();
                    QrCodeDynamicModel dymModel = config.getDymModel();
                    QrShowInfo qrShowInfo = config.getQrShowInfo();
                    View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d33cd, (ViewGroup) null);
                    Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
                    ViewGroup viewGroup = (ViewGroup) viewInflate;
                    ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ll8);
                    if (imageView != null) {
                        imageView.setImageBitmap((Bitmap) ((LinkedHashMap) dymModel.LIZ).get(Integer.valueOf(R.id.ll8)));
                    }
                    ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.k92);
                    if (imageView2 != null) {
                        imageView2.setImageBitmap((Bitmap) ((LinkedHashMap) dymModel.LIZ).get(Integer.valueOf(R.id.k92)));
                        int i = config.getDymModel().LJ.getInt("size_pre", 0);
                        if (i != -1) {
                            if (i != 0) {
                                if (i == 1) {
                                    C20647315k4.LJI(225, imageView2);
                                }
                            } else {
                                C20647315k4.LJI(300, imageView2);
                            }
                        } else {
                            C20647315k4.LJI(400, imageView2);
                        }
                    }
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._1qa_res_0x7f0ab453)).setText(qrShowInfo.f);
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2_i_res_0x7f0abdf6)).setText(qrShowInfo.g);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.qhd);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        Bitmap bitmap = (Bitmap) ((LinkedHashMap) dymModel.LIZ).get(Integer.valueOf(R.id.k92));
                        if (bitmap != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(C20647315k4.LIZIZ(bitmap));
                        }
                    }
                    ImageView imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.u_5_res_0x7f0a8ba8);
                    if (imageView3 != null) {
                        imageView3.setImageResource(DefaultShareMultiAppResServiceImp.LIZ().getShareCardLogoDes());
                    }
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2_7_res_0x7f0abde7);
                    if (textView != null) {
                        textView.setText(DefaultShareMultiAppResServiceImp.LIZ().getShareSaveDesRes(context));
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
                        if (((Bitmap) ((LinkedHashMap) config.getDymModel().LIZ).get(Integer.valueOf(i))) == null) {
                            return;
                        }
                        float width = r0.getWidth() / r0.getHeight();
                        ViewGroup viewGroupLIZ = config.getDymModel().LIZ();
                        if (viewGroupLIZ != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ, R.id.k92);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                        }
                        if (width <= 0.75f) {
                            config.getDymModel().LJ.putInt("size_pre", -1);
                            C20647315k4.LJFF(ReportExperiment.MASK_REPORT, 318, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                        } else if (width >= 1.3333334f) {
                            config.getDymModel().LJ.putInt("size_pre", 1);
                            C20647315k4.LJFF(290, 217, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                        } else {
                            config.getDymModel().LJ.putInt("size_pre", 0);
                            C20647315k4.LJFF(290, 290, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                        }
                    }
                }
            });
        }
        LIZ = listListOf;
    }
}
