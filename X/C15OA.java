package X;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.share.DefaultShareMultiAppResServiceImp;
import com.ss.android.ugc.aweme.share.config.QrCodeDynamicModel;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.view.ShareRoundedImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.15OA, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15OA {
    public static final List<InterfaceC1094520eTn> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1094520eTn[]{new InterfaceC1094520eTn() { // from class: X.15k2
        @Override // X.InterfaceC1094520eTn
        public final int LIZIZ() {
            return 40;
        }

        @Override // X.InterfaceC1094520eTn
        public final void LJ(int i, ShareQrcodeConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
        }

        @Override // X.InterfaceC1094520eTn
        public final ViewGroup LIZ(ShareQrcodeConfig config) {
            String string;
            Drawable drawable;
            Integer num;
            Integer numValueOf;
            String string2;
            Intrinsics.checkNotNullParameter(config, "config");
            Activity context = config.getContext();
            QrCodeDynamicModel dymModel = config.getDymModel();
            QrShowInfo qrShowInfo = config.getQrShowInfo();
            Object obj = null;
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d334e, (ViewGroup) null);
            Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) viewInflate;
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ll8)).setImageBitmap((Bitmap) ((LinkedHashMap) dymModel.LIZ).get(Integer.valueOf(R.id.ll8)));
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.k92)).setImageBitmap((Bitmap) ((LinkedHashMap) dymModel.LIZ).get(Integer.valueOf(R.id.k92)));
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._1qa_res_0x7f0ab453)).setText(qrShowInfo.f);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._16k_res_0x7f0ab6df);
            if (textView != null) {
                textView.setText(qrShowInfo.g);
            }
            try {
                Bundle bundle = qrShowInfo.i;
                if (bundle != null && (string2 = bundle.getString("episode_stage")) != null) {
                    numValueOf = Integer.valueOf(Integer.parseInt(string2));
                } else {
                    numValueOf = null;
                }
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2l7_res_0x7f0ab9f6);
                if (numValueOf != null && numValueOf.intValue() == 2) {
                    if (textView2 != null) {
                        textView2.setText(R.string.__res_0x7f118193);
                    }
                    if (textView2 != null) {
                        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061902));
                    }
                } else {
                    if (textView2 != null) {
                        textView2.setText(R.string.__res_0x7f118188);
                    }
                    if (textView2 != null) {
                        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f06014b));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.qr.v.liv282", "gsav", "java/lang/Exception", ProfileManager.VERSION);
            }
            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2_d_res_0x7f0abdf1);
            Bundle bundle2 = qrShowInfo.i;
            if (bundle2 != null) {
                string = bundle2.getString("room_member_count");
            } else {
                string = null;
            }
            if (!TextUtils.isEmpty(string)) {
                textView3.setText(string);
                textView3.setVisibility(0);
            }
            TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2_d_res_0x7f0abdf1);
            if (textView4 != null) {
                Object obj2 = ((LinkedHashMap) config.LJII).get("pre_live_drawable");
                if (obj2 instanceof Drawable) {
                    drawable = (Drawable) obj2;
                } else {
                    drawable = null;
                }
                if (drawable != null) {
                    textView4.setCompoundDrawables(drawable, null, null, null);
                }
                Object obj3 = ((LinkedHashMap) config.LJII).get("pre_live_tips");
                if (obj3 instanceof Integer) {
                    num = (Integer) obj3;
                } else {
                    num = null;
                }
                if (num != null) {
                    textView4.setText(num.intValue());
                    textView4.setCompoundDrawablePadding((int) UIUtils.dip2Px(UGFileUtilsKt.getContext(), 4.0f));
                    textView4.setVisibility(0);
                    textView4.setGravity(16);
                    textView4.setIncludeFontPadding(false);
                }
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2ib_res_0x7f0ab95b);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                Object obj4 = ((LinkedHashMap) config.LJII).get("is_chat_channel_share");
                if (obj4 instanceof Boolean) {
                    obj = obj4;
                }
                if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
                    ViewGroup.LayoutParams layoutParams = textView3.getLayoutParams();
                    layoutParams.width = -2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView3, layoutParams);
                    if (textView != null) {
                        textView.setVisibility(8);
                    }
                    textView3.setVisibility(8);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                }
            }
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.logo);
            if (imageView != null) {
                imageView.setImageResource(DefaultShareMultiAppResServiceImp.LIZ().getQrcodeDrawableRes());
            }
            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(750, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            viewGroup.layout(0, 0, viewGroup.getMeasuredWidth(), viewGroup.getMeasuredHeight());
            return viewGroup;
        }

        @Override // X.InterfaceC1094520eTn
        public final ViewGroup LIZLLL(ShareQrcodeConfig config) {
            ViewGroup viewGroup;
            String string;
            Drawable drawable;
            Integer num;
            Integer numValueOf;
            String string2;
            Intrinsics.checkNotNullParameter(config, "config");
            Activity context = config.getContext();
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d334d, new FrameLayout(context));
            Object obj = null;
            if (viewInflate instanceof ViewGroup) {
                viewGroup = (ViewGroup) viewInflate;
            } else {
                viewGroup = null;
            }
            if (viewGroup == null) {
                return null;
            }
            QrShowInfo qrShowInfo = config.getQrShowInfo();
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._1qa_res_0x7f0ab453)).setText(qrShowInfo.f);
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.k92)).setScaleType(ImageView.ScaleType.CENTER_CROP);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2_i_res_0x7f0abdf6);
            if (textView != null) {
                textView.setText(qrShowInfo.g);
            }
            try {
                Bundle bundle = qrShowInfo.i;
                if (bundle != null && (string2 = bundle.getString("episode_stage")) != null) {
                    numValueOf = Integer.valueOf(Integer.parseInt(string2));
                } else {
                    numValueOf = null;
                }
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2l7_res_0x7f0ab9f6);
                if (numValueOf != null && numValueOf.intValue() == 2) {
                    if (textView2 != null) {
                        textView2.setText(R.string.__res_0x7f118193);
                    }
                    if (textView2 != null) {
                        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061902));
                    }
                } else {
                    if (textView2 != null) {
                        textView2.setText(R.string.__res_0x7f118188);
                    }
                    if (textView2 != null) {
                        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f06014b));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.qr.v.liv282", "gsv", "java/lang/Exception", ProfileManager.VERSION);
            }
            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2_d_res_0x7f0abdf1);
            Bundle bundle2 = qrShowInfo.i;
            if (bundle2 != null) {
                string = bundle2.getString("room_member_count");
            } else {
                string = null;
            }
            if (!TextUtils.isEmpty(string)) {
                textView3.setText(string);
                textView3.setVisibility(0);
            }
            ViewGroup.LayoutParams layoutParams = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.k92).getLayoutParams();
            Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                ((ConstraintLayout.LayoutParams) layoutParams).dimensionRatio = "h,1:1";
            }
            TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2_d_res_0x7f0abdf1);
            if (textView4 != null) {
                Object obj2 = ((LinkedHashMap) config.LJII).get("pre_live_drawable");
                if (obj2 instanceof Drawable) {
                    drawable = (Drawable) obj2;
                } else {
                    drawable = null;
                }
                if (drawable != null) {
                    textView4.setCompoundDrawables(drawable, null, null, null);
                }
                Object obj3 = ((LinkedHashMap) config.LJII).get("pre_live_tips");
                if (obj3 instanceof Integer) {
                    num = (Integer) obj3;
                } else {
                    num = null;
                }
                if (num != null) {
                    textView4.setText(num.intValue());
                    textView4.setCompoundDrawablePadding((int) UIUtils.dip2Px(UGFileUtilsKt.getContext(), 4.0f));
                    textView4.setVisibility(0);
                    textView4.setGravity(16);
                    textView4.setIncludeFontPadding(false);
                }
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2ib_res_0x7f0ab95b);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                Object obj4 = ((LinkedHashMap) config.LJII).get("is_chat_channel_share");
                if (obj4 instanceof Boolean) {
                    obj = obj4;
                }
                if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
                    ViewGroup.LayoutParams layoutParams2 = textView3.getLayoutParams();
                    layoutParams2.width = -2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView3, layoutParams2);
                    if (textView != null) {
                        textView.setVisibility(8);
                    }
                    textView3.setVisibility(8);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                }
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.x56);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.cjk);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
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
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            DmtStatusView dmtStatusView;
            Intrinsics.checkNotNullParameter(config, "config");
            config.getQrShowInfo().setQrDataLoadFinish(z);
            ViewGroup viewGroupLIZ = config.getDymModel().LIZ();
            if (viewGroupLIZ != null && (dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ, R.id.uje)) != null) {
                dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext()));
                dmtStatusView.setVisibility(8);
            }
            if (z) {
                ViewGroup viewGroupLIZ2 = config.getDymModel().LIZ();
                if (viewGroupLIZ2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ2, R.id.u_n)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                }
            } else {
                ViewGroup viewGroupLIZ3 = config.getDymModel().LIZ();
                if (viewGroupLIZ3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ3, R.id.u_4)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                }
            }
            config.getQrShowInfo().setQrDataLoadFinish(z);
        }
    }, new InterfaceC1094520eTn() { // from class: X.15O9
        @Override // X.InterfaceC1094520eTn
        public final int LIZIZ() {
            return 130;
        }

        @Override // X.InterfaceC1094520eTn
        public final void LJ(int i, ShareQrcodeConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
        }

        @Override // X.InterfaceC1094520eTn
        public final ViewGroup LIZLLL(ShareQrcodeConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
            return LJFF(config);
        }

        @Override // X.InterfaceC1094520eTn
        public final ViewGroup LIZ(ShareQrcodeConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
            ViewGroup viewGroupLJFF = LJFF(config);
            if (viewGroupLJFF != null) {
                QrCodeDynamicModel dymModel = config.getDymModel();
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLJFF, R.id.alt)).setImageBitmap((Bitmap) ((LinkedHashMap) dymModel.LIZ).get(Integer.valueOf(R.id.alt)));
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLJFF, R.id.ll8)).setImageBitmap((Bitmap) ((LinkedHashMap) dymModel.LIZ).get(Integer.valueOf(R.id.ll8)));
                viewGroupLJFF.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                viewGroupLJFF.layout(0, 0, viewGroupLJFF.getMeasuredWidth(), viewGroupLJFF.getMeasuredHeight());
                return viewGroupLJFF;
            }
            return null;
        }

        public static ViewGroup LJFF(ShareQrcodeConfig shareQrcodeConfig) {
            ViewGroup viewGroup;
            ArrayList arrayList;
            Pair pairLLII;
            Bitmap bitmap;
            String string;
            List listSplit$default;
            String string2;
            String string3;
            Activity context = shareQrcodeConfig.getContext();
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3346, new FrameLayout(context));
            if (!(viewInflate instanceof ViewGroup) || (viewGroup = (ViewGroup) viewInflate) == null) {
                return null;
            }
            QrShowInfo qrShowInfo = shareQrcodeConfig.getQrShowInfo();
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.amx);
            if (textView != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('@');
                Bundle bundle = qrShowInfo.i;
                if (bundle != null) {
                    string3 = bundle.getString("announce_anchor_name");
                } else {
                    string3 = null;
                }
                sb.append(string3);
                textView.setText(StringBuilderCache.release(sb));
            }
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.az4);
            if (textView2 != null) {
                Bundle bundle2 = qrShowInfo.i;
                if (bundle2 != null) {
                    string2 = bundle2.getString("announce_content");
                } else {
                    string2 = null;
                }
                textView2.setText(string2);
            }
            Bundle bundle3 = qrShowInfo.i;
            if (bundle3 != null && (string = bundle3.getString("announce_time")) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{"｜"}, false, 0, 6, (Object) null)) != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    arrayList.add(StringsKt__StringsKt.trim((CharSequence) it.next()).toString());
                }
            } else {
                arrayList = new ArrayList();
            }
            if (arrayList.size() >= 2) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._0i5_res_0x7f0aacd5);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                }
                TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.az5);
                if (textView3 != null) {
                    textView3.setText((CharSequence) arrayList.get(0));
                }
                TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.a0f);
                if (textView4 != null) {
                    textView4.setText((CharSequence) arrayList.get(1));
                }
            }
            ShareRoundedImageView shareRoundedImageView = (ShareRoundedImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.alt);
            if (shareRoundedImageView != null) {
                shareRoundedImageView.setRadius(UnitUtils.dp2px(24.0d));
            }
            ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL != null && (pairLLII = iLiveOuterServiceLLLLLLIL.LLII()) != null && (bitmap = (Bitmap) pairLLII.getFirst()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.az__res_0x7f0a0ab3).setBackground(new BitmapDrawable(viewGroup.getResources(), bitmap));
            }
            return viewGroup;
        }

        @Override // X.InterfaceC1094520eTn
        public final void LIZJ(boolean z, ShareQrcodeConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
            config.getQrShowInfo().setQrDataLoadFinish(z);
        }
    }});
}
