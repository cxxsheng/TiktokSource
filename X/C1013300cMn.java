package X;

import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.anchor.AnchorType;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.AnchorStyleInfo;
import com.ss.ugc.aweme.NearbyVideoAttribute;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.0cMn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1013300cMn {
    public final LifecycleOwner LIZ;
    public final C999310c0E LIZIZ;
    public final FrameLayout LIZJ;
    public final LinearLayout LIZLLL;
    public final TextView LJ;
    public final View LJFF;
    public final ViewGroup LJI;
    public final ViewGroup LJII;
    public final DmtTextView LJIIIIZZ;
    public final View LJIIIZ;
    public Aweme LJIIJ;
    public Fragment LJIIJJI;
    public int LJIIL;
    public IPoiCreateInstanceService LJIILIIL;
    public InterfaceC21598119Xs LJIILJJIL;
    public IPoiService LJIILL;
    public final String LJIILLIIL;
    public int LJIIZILJ;

    public final void LIZ() {
        this.LIZIZ.V = false;
        this.LJI.setVisibility(8);
        this.LJII.setVisibility(8);
        this.LJIIIZ.setVisibility(8);
        this.LJ.setVisibility(8);
        InterfaceC21598119Xs interfaceC21598119Xs = this.LJIILJJIL;
        if (interfaceC21598119Xs != null) {
            interfaceC21598119Xs.LJ();
        }
        InterfaceC21598119Xs interfaceC21598119Xs2 = this.LJIILJJIL;
        if (interfaceC21598119Xs2 != null) {
            interfaceC21598119Xs2.onDestroyView();
        }
        this.LJIILJJIL = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(int i) {
        boolean z;
        String str;
        String distance;
        String distance2;
        boolean z2;
        int i2;
        String distance3;
        String str2;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3;
        AnchorInfo anchorInfo;
        UrlModel icon;
        String urlKey;
        AnchorInfo anchorInfo2;
        AnchorStyleInfo anchorStyleInfo;
        InterfaceC21598119Xs interfaceC21598119Xs;
        FragmentActivity activity;
        PoiStruct poiStruct;
        NearbyVideoAttribute nearbyVideoAttribute;
        List<NearbyVideoAttribute.NearbyTags> list;
        NearbyVideoAttribute.NearbyTags nearbyTags;
        C999310c0E c999310c0E = this.LIZIZ;
        if (c999310c0E.V && Intrinsics.areEqual(this.LJIIJ, c999310c0E.getCurrentAweme()) && i == 3) {
            z = false;
        } else {
            z = true;
        }
        C999310c0E c999310c0E2 = this.LIZIZ;
        c999310c0E2.V = true;
        this.LJIIJ = c999310c0E2.getCurrentAweme();
        this.LJ.setVisibility(8);
        Aweme aweme = this.LJIIJ;
        if (aweme != null && (nearbyVideoAttribute = aweme.nearbyVideoAttribute) != null && (list = nearbyVideoAttribute.nearbyTags) != null && (nearbyTags = list.get(0)) != null && StringUtilsKt.isNonNullOrEmpty(nearbyTags.a)) {
            this.LJ.setText(nearbyTags.a);
            this.LJ.setVisibility(0);
        }
        if (AnonymousClass1469.LIZ(this.LJIIJ, this.LJIILLIIL)) {
            this.LJII.setVisibility(8);
            this.LJI.setVisibility(8);
            this.LJIIIZ.setVisibility(8);
            return;
        }
        Aweme aweme2 = this.LJIIJ;
        String strReplace = null;
        if (aweme2 != null && (poiStruct = aweme2.getPoiStruct()) != null) {
            str = poiStruct.poiName;
        } else {
            str = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            this.LJI.setVisibility(8);
            IPoiCreateInstanceService iPoiCreateInstanceService = this.LJIILIIL;
            if (iPoiCreateInstanceService != null) {
                if (this.LJII.getChildCount() == 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LJII);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LJII.getContext()), iPoiCreateInstanceService.LJJIJIL(AnchorType.Poi), this.LJII, true);
                }
                JSONObject jSONObjectLIZ = C09EF.LIZ("click", this.LJIIL, this.LJIIJ, this.LJIILLIIL);
                VideoItemParams videoItemParams = new VideoItemParams();
                videoItemParams.nearbySubEnterFrom = this.LJIIZILJ;
                InterfaceC21598119Xs interfaceC21598119Xs2 = this.LJIILJJIL;
                AnchorType anchorType = AnchorType.Poi;
                ViewGroup viewGroup = this.LJII;
                String str3 = this.LJIILLIIL;
                Fragment fragment = this.LJIIJJI;
                if (fragment != null) {
                    activity = fragment.getActivity();
                } else {
                    activity = null;
                }
                C16CL c16clLJIIIIZZ = iPoiCreateInstanceService.LJIIIIZZ(interfaceC21598119Xs2, anchorType, viewGroup, str3, activity, videoItemParams, jSONObjectLIZ);
                if (c16clLJIIIIZZ instanceof C16CL) {
                    c16clLJIIIIZZ.LJI("sky_light");
                    videoItemParams.multiAnchorPanelPageType = "sky_light";
                }
                if (c16clLJIIIIZZ instanceof InterfaceC21598119Xs) {
                    InterfaceC21598119Xs interfaceC21598119Xs3 = (InterfaceC21598119Xs) c16clLJIIIIZZ;
                    interfaceC21598119Xs3.LIZ(QUIModuleBusinessScene.FEED);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJII, R.id.t5__res_0x7f0a8427);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        interfaceC21598119Xs3.LJIIL();
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f0812dc);
                    }
                    this.LJIILJJIL = interfaceC21598119Xs3;
                }
            }
            InterfaceC21598119Xs interfaceC21598119Xs4 = this.LJIILJJIL;
            if (interfaceC21598119Xs4 != null) {
                interfaceC21598119Xs4.LJIILLIIL(null, this.LJIIJ);
            }
            this.LJII.setVisibility(0);
            this.LJIIIZ.setVisibility(8);
            if (z && (interfaceC21598119Xs = this.LJIILJJIL) != null) {
                interfaceC21598119Xs.LIZLLL();
            }
            try {
                Aweme aweme3 = this.LJIIJ;
                String str4 = "";
                if (aweme3 == null || (anchorInfo2 = aweme3.getAnchorInfo()) == null || (anchorStyleInfo = anchorInfo2.styleInfo) == null || (str2 = anchorStyleInfo.extra) == null) {
                    str2 = "";
                }
                C1013310cMo c1013310cMo = (C1013310cMo) C09E0.LIZ().fromJson(new JSONObject(str2).optString("style"), C1013310cMo.class);
                if (c1013310cMo != null) {
                    Aweme aweme4 = this.LJIIJ;
                    if (aweme4 != null && (anchorInfo = aweme4.getAnchorInfo()) != null && (icon = anchorInfo.getIcon()) != null && (urlKey = icon.getUrlKey()) != null) {
                        str4 = urlKey;
                    }
                    String strLJI = c1013310cMo.LJI();
                    if (strLJI != null) {
                        str4 = strLJI;
                    }
                    String strLJIILIIL = c1013310cMo.LJIILIIL();
                    if (strLJIILIIL == null) {
                        strLJIILIIL = "#E6FFFFFF";
                    }
                    String strLJIIJJI = c1013310cMo.LJIIJJI();
                    if (strLJIIJJI == null) {
                        strLJIIJJI = "#E6FFFFFF";
                    }
                    String strLIZIZ = c1013310cMo.LIZIZ();
                    if (strLIZIZ == null) {
                        strLIZIZ = "#80404040";
                    }
                    int iLJFF = c1013310cMo.LJFF();
                    int iLIZLLL = c1013310cMo.LIZLLL();
                    int iLJIILJJIL = c1013310cMo.LJIILJJIL();
                    int iLJIIL = c1013310cMo.LJIIL();
                    int iLJ = c1013310cMo.LJ();
                    int iLIZJ = c1013310cMo.LIZJ();
                    int iLJII = c1013310cMo.LJII();
                    int iLJIIIIZZ = c1013310cMo.LJIIIIZZ();
                    int iLJIIIZ = c1013310cMo.LJIIIZ();
                    int iLJIIJ = c1013310cMo.LJIIJ();
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJII, R.id.t5__res_0x7f0a8427);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                        Lazy lazy = UtilsKt.LIZ;
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(UnitUtils.dp2px(iLJIIIIZZ), 0, UnitUtils.dp2px(iLJIIJ), 0);
                        try {
                            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZIZ);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.sky.nea12", "chatnestyv2", "java/lang/Exception", ProfileManager.VERSION);
                            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80404040");
                        }
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setCornerRadius(C085A.LIZ(iLIZLLL));
                        gradientDrawable.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3);
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackground(gradientDrawable);
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJII, R.id.t59);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                        Lazy lazy2 = UtilsKt.LIZ;
                        C1044620dBJ.LJJJLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, UnitUtils.dp2px(iLJFF));
                    }
                    RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJII, R.id.m9u);
                    if (remoteImageView != null) {
                        ViewGroup.LayoutParams layoutParams = remoteImageView.getLayoutParams();
                        if (layoutParams != null) {
                            Lazy lazy3 = UtilsKt.LIZ;
                            double d = iLJII;
                            layoutParams.height = UnitUtils.dp2px(d);
                            layoutParams.width = UnitUtils.dp2px(d);
                        }
                        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                            Lazy lazy4 = UtilsKt.LIZ;
                            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = UnitUtils.dp2px(iLJIIIZ);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView, layoutParams);
                        FrescoHelper.bindImage(remoteImageView, str4);
                    }
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJII, R.id.t_m_res_0x7f0a8525);
                    TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJII, R.id.pzr);
                    if (textView != null) {
                        try {
                            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLJIIJJI);
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bi.fu.sky.nea12", "chatnestyv2", "java/lang/Exception", ProfileManager.VERSION);
                            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FFFFFF");
                        }
                        textView.setTextSize(iLJIIL);
                        textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                        if (iLIZJ == 1) {
                            textView.setTypeface(Typeface.defaultFromStyle(1));
                        } else {
                            textView.setTypeface(Typeface.defaultFromStyle(0));
                        }
                    }
                    int i3 = 2;
                    int i4 = 1;
                    Iterator it = CollectionsKt__CollectionsKt.arrayListOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJII, R.id.f_9_res_0x7f0a2ce0), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJII, R.id.f_b_res_0x7f0a2ce6)).iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        ImageView imageView = (ImageView) it.next();
                        if (iLJ != i4) {
                            if (iLJ == i3 && imageView != null) {
                                Lazy lazy5 = UtilsKt.LIZ;
                                C1044620dBJ.LJJJLL(imageView, UnitUtils.dp2px(10));
                                C1044620dBJ.LJJJZ(imageView, UnitUtils.dp2px(i4));
                                ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                                    double d2 = 6;
                                    marginLayoutParams.leftMargin = UnitUtils.dp2px(d2);
                                    marginLayoutParams.rightMargin = UnitUtils.dp2px(d2);
                                }
                                imageView.setImageResource(R.color.__res_0x7f060097);
                            }
                        } else if (imageView != null) {
                            Lazy lazy6 = UtilsKt.LIZ;
                            double d3 = 3;
                            C1044620dBJ.LJJJLL(imageView, UnitUtils.dp2px(d3));
                            C1044620dBJ.LJJJZ(imageView, UnitUtils.dp2px(d3));
                            ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
                            if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3;
                                double d4 = 4;
                                marginLayoutParams2.leftMargin = UnitUtils.dp2px(d4);
                                marginLayoutParams2.rightMargin = UnitUtils.dp2px(d4);
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams3);
                            GradientDrawable gradientDrawable2 = new GradientDrawable();
                            gradientDrawable2.setShape(1);
                            gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LJII.getResources(), R.color.__res_0x7f060095));
                            gradientDrawable2.setUseLevel(false);
                            imageView.setImageDrawable(gradientDrawable2);
                        }
                        i3 = 2;
                        i4 = 1;
                    }
                    if (textView2 != null) {
                        try {
                            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLJIILIIL);
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.bi.fu.sky.nea12", "chatnestyv2", "java/lang/Exception", ProfileManager.VERSION);
                            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FFFFFF");
                        }
                        textView2.setTextSize(iLJIILJJIL);
                        textView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
                        if (iLIZJ == i4) {
                            textView2.setTypeface(Typeface.defaultFromStyle(i4));
                        } else {
                            textView2.setTypeface(Typeface.defaultFromStyle(0));
                        }
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJII, R.id.t_m_res_0x7f0a8525));
                    arrayList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJII, R.id.pzr));
                    arrayList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJII, R.id._3p9_res_0x7f0ac0eb));
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        TextView textView3 = (TextView) it2.next();
                        if (textView3 != null) {
                            textView3.setPadding(textView3.getPaddingLeft(), textView3.getPaddingTop(), textView3.getPaddingRight(), UnitUtils.sp2px(0.5d));
                        }
                    }
                    return;
                }
                return;
            } catch (Exception e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.bi.fu.sky.nea12", "chatnestyv2", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                Aweme aweme5 = this.LJIIJ;
                if (aweme5 != null) {
                    strReplace = aweme5.getAid();
                }
                sb.append(strReplace);
                sb.append("数据解析异常 - ");
                sb.append(e4);
                CrashlyticsWrapper.log(3, "anchorNewStyleV2", StringBuilderCache.release(sb));
                return;
            }
        }
        Aweme aweme6 = this.LJIIJ;
        if (aweme6 != null) {
            distance = aweme6.getDistance();
        } else {
            distance = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(distance)) {
            this.LJII.setVisibility(8);
            DmtTextView dmtTextView = this.LJIIIIZZ;
            Aweme aweme7 = this.LJIIJ;
            if (aweme7 != null) {
                distance2 = aweme7.getDistance();
            } else {
                distance2 = null;
            }
            dmtTextView.setText(distance2);
            DmtTextView dmtTextView2 = this.LJIIIIZZ;
            Aweme aweme8 = this.LJIIJ;
            if (aweme8 != null && (distance3 = aweme8.getDistance()) != null) {
                strReplace = StringsKt__StringsJVMKt.replace(distance3, "km", "公里", true);
            }
            dmtTextView2.setContentDescription(strReplace);
            Aweme aweme9 = this.LJIIJ;
            if (aweme9 != null && aweme9.getDistanceType() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!SimpleLocationHelper.Companion.isLocationEnabled() && z2) {
                this.LJI.setVisibility(8);
                i2 = 0;
            } else {
                i2 = 0;
                this.LJI.setVisibility(0);
            }
            this.LJIIIZ.setVisibility(i2);
            if (z) {
                final Aweme aweme10 = this.LJIIJ;
                Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0cMp
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String distance4;
                        int awemeType;
                        Aweme aweme11 = aweme10;
                        String distance5 = null;
                        if (aweme11 != null && (distance4 = aweme11.getDistance()) != null && distance4.length() != 0) {
                            Aweme aweme12 = aweme10;
                            if (aweme12 != null) {
                                distance5 = aweme12.getDistance();
                            }
                            int i5 = !C0XWY.LIZ(distance5) ? 1 : 0;
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_fresh");
                            eventMapBuilderNewBuilder.appendParam("dual", 0);
                            Aweme aweme13 = aweme10;
                            if (aweme13 != null) {
                                awemeType = aweme13.getAwemeType();
                            } else {
                                awemeType = -1;
                            }
                            eventMapBuilderNewBuilder.appendParam("aweme_type", awemeType);
                            eventMapBuilderNewBuilder.appendParam("label_type", 2);
                            eventMapBuilderNewBuilder.appendParam("is_district", i5);
                            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                            Intrinsics.checkNotNull(mapBuilder);
                            C1002310c54.LIZJ("nearby_feed_distance_show", mapBuilder);
                        }
                    }
                });
                return;
            }
            return;
        }
        this.LJII.setVisibility(8);
        this.LJI.setVisibility(8);
        this.LJIIIZ.setVisibility(8);
    }

    public C1013300cMn(View rootView, LifecycleOwner lifecycleOwner, C999310c0E mSkylightViewModel) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(mSkylightViewModel, "mSkylightViewModel");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = mSkylightViewModel;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.r0u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZJ = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.r0h);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LIZLLL = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.r0i);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._00y_res_0x7f0aafb6);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.r0s);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJI = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.r0x);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.LJII = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.r0y);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.LJIIIIZZ = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.r01);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.LJIIIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.LJIILLIIL = "homepage_fresh";
    }
}
