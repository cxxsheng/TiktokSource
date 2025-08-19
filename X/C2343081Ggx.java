package X;

import X.AnonymousClass0528;
import X.C0XNL;
import X.C1511300pK1;
import X.C2340471Gck;
import X.C2340481Gcl;
import X.C2341301Ge5;
import X.C2341321Ge7;
import X.C2343081Ggx;
import X.C2343141Gh3;
import X.C2343331GhM;
import X.InterfaceC2238831CdC;
import Y.ACListenerS59S0200000_48;
import Y.ACListenerS84S0100000_48;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ReplacementSpan;
import android.text.style.StyleSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.biz.utils.ToastUtils;
import com.bytedance.locallife.host.model.UrlModel;
import com.bytedance.locallife.live.goodsshelves.bean.DisplayControl;
import com.bytedance.locallife.live.model.CardAtmosphere;
import com.bytedance.locallife.live.model.GroupPurchaseCardNearStoreInfo;
import com.bytedance.locallife.live.tracker.LiveGoodShelvesShowAndClickTrackerKt;
import com.bytedance.locallife.live.tracker.LiveLocalLifeCardTracker;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.locallife.live.view.LiveLifeAtmosphereAnimView;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import t.TimonTransmit;

/* renamed from: X.1Ggx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2343081Ggx extends C2342951Ggk {
    public final View A;
    public final SmartImageView B;
    public final DmtTextView C;
    public final SmartImageView D;
    public final TextView E;
    public final DmtTextView F;
    public final LinearLayout G;
    public final DmtTextView H;
    public final View I;

    /* renamed from: J, reason: collision with root package name */
    public final DmtTextView f4912J;
    public final DmtTextView K;
    public final LiveLifeAtmosphereAnimView L;
    public final RelativeLayout M;
    public final SmartImageView N;

    /* renamed from: O, reason: collision with root package name */
    public final DmtTextView f4913O;
    public boolean P;
    public long Q;
    public long R;
    public final RunnableC2343591Ghm S;

    /* renamed from: m, reason: collision with root package name */
    public final Activity f4914m;
    public final C2343331GhM n;
    public final IRoomState o;
    public final InterfaceC2238211CcC p;
    public final LinearLayout q;
    public final View r;
    public final SmartImageView s;

    /* renamed from: t, reason: collision with root package name */
    public final SmartImageView f4915t;
    public final SimpleDraweeView u;
    public final LinearLayout v;
    public final View w;
    public final DmtTextView x;
    public final DmtTextView y;
    public final FrameLayout z;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.C2342951Ggk
    public final C2343331GhM LJI() {
        return this.n;
    }

    @Override // X.C2342951Ggk
    public final LinearLayout LJII() {
        return this.q;
    }

    @Override // X.C2342951Ggk
    public final long LJIIIZ() {
        return this.R;
    }

    @Override // X.C2342951Ggk
    public final long LJIIJJI() {
        return this.Q;
    }

    @Override // X.C2342951Ggk
    public final void release() {
        super.release();
        TimonTransmit.android_view_View_removeCallbacks(this.x, this.S);
    }

    public final void LJJIIJ() {
        long jLJIIIIZZ = LJIIIIZZ();
        long j = this.Q;
        long j2 = this.R;
        if (jLJIIIIZZ <= j2 && j <= jLJIIIIZZ) {
            this.x.setText(C952270amM.LIZ(j2 - jLJIIIIZZ));
            TimonTransmit.android_view_View_removeCallbacks(this.x, this.S);
            TimonTransmit.android_view_View_postDelayed(this.x, this.S, 1000L);
        } else {
            TimonTransmit.android_view_View_removeCallbacks(this.x, this.S);
            LIZ(LJIIJ(), 1);
        }
    }

    @Override // X.C2342951Ggk
    public final void LJFF() throws JSONException {
        String str;
        LiveLocalLifeCardTracker liveLocalLifeCardTrackerGl1;
        FragmentActivity fragmentActivity;
        C2343141Gh3 c2343141Gh3LIZ;
        if (this.h) {
            return;
        }
        C2343331GhM c2343331GhM = this.n;
        C2341301Ge5 c2341301Ge5 = null;
        if (c2343331GhM != null) {
            str = c2343331GhM.LJI;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "update")) {
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.a);
            if (liveLocalLifeViewModelLIZ != null && liveLocalLifeViewModelLIZ.l) {
                HashMap map = new HashMap();
                map.put("module_name", "life_info_card");
                InterfaceC2238831CdC interfaceC2238831CdC = this.d;
                if (interfaceC2238831CdC != null) {
                    interfaceC2238831CdC.sendLogger("livesdk_preview_guide_show", map);
                }
            }
            if (LiveLifeSaaSUtil.LJIIIIZZ()) {
                Lazy lazy = ToastUtils.LIZ;
                ToastUtils.LIZ(LiveLifeSaaSUtil.LIZ(), "saas讲解卡展示", 0);
            }
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(this.a);
            if (liveLocalLifeViewModelLIZ2 != null && (liveLocalLifeCardTrackerGl1 = liveLocalLifeViewModelLIZ2.gl1()) != null) {
                IRoomState iRoomState = this.o;
                Activity activity = this.f4914m;
                if (activity instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) activity;
                } else {
                    fragmentActivity = null;
                }
                C2341321Ge7 c2341321Ge7LJIIJ = LJIIJ();
                if (c2341321Ge7LJIIJ != null) {
                    c2343141Gh3LIZ = c2341321Ge7LJIIJ.LIZ();
                } else {
                    c2343141Gh3LIZ = null;
                }
                Map<String, String> mapLJJII = LJJII();
                LinearLayout linearLayout = this.q;
                C2343331GhM c2343331GhM2 = this.n;
                if (c2343331GhM2 != null) {
                    c2341301Ge5 = c2343331GhM2.LIZJ;
                }
                liveLocalLifeCardTrackerGl1.LJIIIIZZ(iRoomState, fragmentActivity, c2343141Gh3LIZ, mapLJJII, linearLayout, c2341301Ge5);
                return;
            }
            return;
        }
        LiveGoodShelvesShowAndClickTrackerKt.sendCardShowErrorLog("206");
    }

    public final Map<String, String> LJJII() {
        String poiTotalText;
        Layout layout;
        int ellipsisStart;
        C2343141Gh3 c2343141Gh3LIZ;
        GroupPurchaseCardNearStoreInfo groupPurchaseCardNearStoreInfoLJJIFFI;
        C2341321Ge7 c2341321Ge7LJIIJ = LJIIJ();
        if (c2341321Ge7LJIIJ != null && (c2343141Gh3LIZ = c2341321Ge7LJIIJ.LIZ()) != null && (groupPurchaseCardNearStoreInfoLJJIFFI = c2343141Gh3LIZ.LJJIFFI()) != null) {
            poiTotalText = groupPurchaseCardNearStoreInfoLJJIFFI.getPoiTotalText();
        } else {
            poiTotalText = null;
        }
        if (TextUtils.isEmpty(poiTotalText) || (layout = this.f4912J.getLayout()) == null) {
            return null;
        }
        if (layout.getEllipsisStart(0) == 0) {
            ellipsisStart = this.f4912J.getText().length();
        } else {
            ellipsisStart = layout.getEllipsisStart(0);
        }
        StringBuilder sb = new StringBuilder(this.f4912J.getText().subSequence(0, ellipsisStart).toString());
        if (sb.length() < this.f4912J.getText().length()) {
            sb.append("…");
        }
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("poi_name_show", sb.toString()), TuplesKt.to("poi_name_show_length", String.valueOf(sb.length())), TuplesKt.to("poi_name_length", String.valueOf(this.f4912J.getText().length())));
    }

    public final void LJJIFFI(String str) {
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(this.u.getController());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0ysH
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str2, Object obj, Animatable animatable) {
                Integer numValueOf;
                ImageInfo imageInfo = (ImageInfo) obj;
                SimpleDraweeView simpleDraweeView = this.LIZ.u;
                Integer numValueOf2 = null;
                if (imageInfo != null) {
                    numValueOf = Integer.valueOf(imageInfo.getWidth());
                    numValueOf2 = Integer.valueOf(imageInfo.getHeight());
                } else {
                    numValueOf = null;
                }
                ViewGroup.LayoutParams layoutParams = simpleDraweeView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                if (numValueOf2 != null) {
                    numValueOf2.intValue();
                    if (numValueOf != null) {
                        numValueOf.intValue();
                        layoutParams.width = (int) C2321321Fmx.LIZIZ(((numValueOf.intValue() / 3) / (numValueOf2.intValue() / 3)) * 14.0f);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, layoutParams);
                    }
                }
            }
        });
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
        pipelineDraweeControllerBuilder.setUri(str);
        this.u.setController(pipelineDraweeControllerBuilder.build());
        this.u.setVisibility(0);
        this.v.setVisibility(8);
    }

    public final void LJJI(CardAtmosphere cardAtmosphere, Boolean bool) {
        int iIntValue;
        C2343141Gh3 c2343141Gh3LIZ;
        LiveLocalLifeCardTracker liveLocalLifeCardTrackerGl1;
        Integer atmosphereType;
        Integer num;
        C2343141Gh3 c2343141Gh3LIZ2;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            this.L.setVisibility(8);
            C2341321Ge7 c2341321Ge7LJIIJ = LJIIJ();
            if (c2341321Ge7LJIIJ != null && (c2343141Gh3LIZ2 = c2341321Ge7LJIIJ.LIZ()) != null) {
                c2343141Gh3LIZ2.LJJIZ(null);
                return;
            }
            return;
        }
        if (cardAtmosphere == null || (this.L.getVisibility() == 8 && (atmosphereType = cardAtmosphere.getAtmosphereType()) != null && atmosphereType.intValue() == 2 && (num = cardAtmosphere.getNum()) != null && num.intValue() == 0)) {
            this.L.setVisibility(8);
            return;
        }
        if (!this.P) {
            this.P = true;
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.a);
            if (liveLocalLifeViewModelLIZ != null && (liveLocalLifeCardTrackerGl1 = liveLocalLifeViewModelLIZ.gl1()) != null) {
                liveLocalLifeCardTrackerGl1.LIZIZ("live_life_promotion_bar_show", cardAtmosphere);
            }
        }
        C2341321Ge7 c2341321Ge7LJIIJ2 = LJIIJ();
        if (c2341321Ge7LJIIJ2 != null && (c2343141Gh3LIZ = c2341321Ge7LJIIJ2.LIZ()) != null) {
            c2343141Gh3LIZ.LJJIZ(cardAtmosphere);
        }
        LiveLifeAtmosphereAnimView liveLifeAtmosphereAnimView = this.L;
        liveLifeAtmosphereAnimView.setVisibility(0);
        Integer atmosphereType2 = cardAtmosphere.getAtmosphereType();
        if (atmosphereType2 != null) {
            iIntValue = atmosphereType2.intValue();
        } else {
            iIntValue = 0;
        }
        liveLifeAtmosphereAnimView.changeAnimType(iIntValue);
        Integer num2 = cardAtmosphere.getNum();
        if (num2 != null) {
            liveLifeAtmosphereAnimView.setNum(num2.intValue(), false);
        }
        String text = cardAtmosphere.getText();
        if (text != null) {
            liveLifeAtmosphereAnimView.setText(text);
        }
        UrlModel icon = cardAtmosphere.getIcon();
        if (icon != null) {
            liveLifeAtmosphereAnimView.setIcon(icon.getUri(), icon.getUrlList());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(liveLifeAtmosphereAnimView, new ACListenerS59S0200000_48(this, cardAtmosphere, 0));
    }

    public final SpannableString LJJIII(int i, String str) {
        Integer numValueOf;
        int iIndexOf$default;
        C2343141Gh3 c2343141Gh3LIZ;
        final int i2 = 0;
        this.C.setTextSize(0, TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        SpannableString spannableString = new SpannableString(str);
        int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) str, (char) 165, 0, false, 6, (Object) null);
        final int i3 = -1;
        if (iIndexOf$default2 > 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan(C2321321Fmx.LIZJ(9)), 0, iIndexOf$default2, 33);
            final float fApplyDimension = TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            final int iLIZJ = C2321321Fmx.LIZJ(1);
            ReplacementSpan replacementSpan = new ReplacementSpan(fApplyDimension, iLIZJ, i3) { // from class: X.048c
                public final int a = -1;
                public final float b;
                public final int c;
                public final int d;

                {
                    this.b = fApplyDimension;
                    this.c = iLIZJ;
                    this.d = i3;
                }

                @Override // android.text.style.ReplacementSpan
                public final int getSize(Paint paint, CharSequence charSequence, int i4, int i5, Paint.FontMetricsInt fontMetricsInt) {
                    CharSequence charSequenceSubSequence;
                    Intrinsics.checkNotNullParameter(paint, "paint");
                    if (charSequence != null) {
                        charSequenceSubSequence = charSequence.subSequence(i4, i5);
                    } else {
                        charSequenceSubSequence = null;
                    }
                    return (int) (this.c + paint.measureText(String.valueOf(charSequenceSubSequence)));
                }

                @Override // android.text.style.ReplacementSpan
                public final void draw(Canvas canvas, CharSequence text, int i4, int i5, float f, int i6, int i7, int i8, Paint paint) {
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    Intrinsics.checkNotNullParameter(text, "text");
                    Intrinsics.checkNotNullParameter(paint, "paint");
                    paint.setColor(this.a);
                    paint.setTextSize(this.b);
                    canvas.drawText(text, i4, i5, f + this.c, i7 - this.d, paint);
                }
            };
            int i4 = iIndexOf$default2 + 1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, replacementSpan, iIndexOf$default2, i4, 33);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), iIndexOf$default2, i4, 33);
        } else if (iIndexOf$default2 == 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan(C2321321Fmx.LIZJ(10)), iIndexOf$default2, 1, 33);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), iIndexOf$default2, 1, 33);
        }
        C2341321Ge7 c2341321Ge7LJIIJ = LJIIJ();
        if (c2341321Ge7LJIIJ != null && (c2343141Gh3LIZ = c2341321Ge7LJIIJ.LIZ()) != null) {
            numValueOf = Integer.valueOf(c2343141Gh3LIZ.LJJIIJZLJL());
        } else {
            numValueOf = null;
        }
        if (StringsKt__StringsKt.indexOf$default((CharSequence) str, (char) 36215, 0, false, 6, (Object) null) != -1) {
            iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, (char) 36215, 0, false, 6, (Object) null);
        } else {
            C2340481Gcl c2340481Gcl = C2340481Gcl.LIZ;
            if (numValueOf != null && numValueOf.intValue() == 15) {
                iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, '/', 0, false, 6, (Object) null);
            } else {
                iIndexOf$default = 0;
            }
        }
        Integer numValueOf2 = Integer.valueOf(iIndexOf$default);
        if (numValueOf2.intValue() > 0) {
            numValueOf2.intValue();
            final float fApplyDimension2 = TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            final int iLIZJ2 = C2321321Fmx.LIZJ(1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ReplacementSpan(fApplyDimension2, iLIZJ2, i2) { // from class: X.048c
                public final int a = -1;
                public final float b;
                public final int c;
                public final int d;

                {
                    this.b = fApplyDimension2;
                    this.c = iLIZJ2;
                    this.d = i2;
                }

                @Override // android.text.style.ReplacementSpan
                public final int getSize(Paint paint, CharSequence charSequence, int i42, int i5, Paint.FontMetricsInt fontMetricsInt) {
                    CharSequence charSequenceSubSequence;
                    Intrinsics.checkNotNullParameter(paint, "paint");
                    if (charSequence != null) {
                        charSequenceSubSequence = charSequence.subSequence(i42, i5);
                    } else {
                        charSequenceSubSequence = null;
                    }
                    return (int) (this.c + paint.measureText(String.valueOf(charSequenceSubSequence)));
                }

                @Override // android.text.style.ReplacementSpan
                public final void draw(Canvas canvas, CharSequence text, int i42, int i5, float f, int i6, int i7, int i8, Paint paint) {
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    Intrinsics.checkNotNullParameter(text, "text");
                    Intrinsics.checkNotNullParameter(paint, "paint");
                    paint.setColor(this.a);
                    paint.setTextSize(this.b);
                    canvas.drawText(text, i42, i5, f + this.c, i7 - this.d, paint);
                }
            }, iIndexOf$default, str.length(), 33);
        }
        return spannableString;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x04c6 A[PHI: r7
      0x04c6: PHI (r7v12 java.lang.StringBuilder) = (r7v10 java.lang.StringBuilder), (r7v17 java.lang.StringBuilder), (r7v18 java.lang.StringBuilder) binds: [B:285:0x04c3, B:119:0x01cd, B:117:0x01c3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:326:0x05a2  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x05a8  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x06c5  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0756  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x078e  */
    @Override // X.C2342951Ggk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C2341321Ge7 r24, int r25) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1937
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2343081Ggx.LIZ(X.1Ge7, int):void");
    }

    public final SpannableString LJJIIJZLJL(String str, int i, SpannableString spannableString, double d) {
        String strSubstring = str;
        if (Layout.getDesiredWidth(spannableString, this.C.getPaint()) <= TypedValue.applyDimension(1, (float) d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) {
            return spannableString;
        }
        if (i == 11) {
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strSubstring, (char) 165, 0, false, 6, (Object) null);
            if (iIndexOf$default > 0) {
                strSubstring = strSubstring.substring(iIndexOf$default, strSubstring.length());
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            }
            return LJJIII(14, strSubstring);
        }
        return LJJIIJZLJL(strSubstring, 11, LJJIII(11, strSubstring), d);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v55, types: [X.1Ghm] */
    public C2343081Ggx(String uniqueKey, Activity activity, C2343331GhM c2343331GhM, IRoomState iRoomState, InterfaceC2238211CcC closeListener, InterfaceC2238831CdC interfaceC2238831CdC) {
        C2341321Ge7 c2341321Ge7LJIIJ;
        super(uniqueKey, activity, c2343331GhM, iRoomState, closeListener, interfaceC2238831CdC);
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(closeListener, "closeListener");
        this.f4914m = activity;
        this.n = c2343331GhM;
        this.o = iRoomState;
        this.p = closeListener;
        View viewInflate = View.inflate(activity, R.layout.__res_0x7f0d2d4a, null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) viewInflate;
        this.q = linearLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.c36);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "container.findViewById(R.id.card_area)");
        this.r = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.b3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "container.findViewById(R.id.iv_cover)");
        this.s = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.l6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "container.findViewById(R.id.iv_activity)");
        this.f4915t = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.m6x);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "container.findViewById(R.id.iv_image_tag)");
        this.u = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.p_0_res_0x7f0a6c58);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "container.findViewById(R.id.ly_top)");
        this.v = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.znp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "container.findViewById(R.id.view_point)");
        this.w = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id._3gy_res_0x7f0abf6e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "container.findViewById(R.id.tv_top_text)");
        this.x = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "container.findViewById(R.id.tv_title)");
        this.y = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.n_b_res_0x7f0a5fa7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "container.findViewById(R…bottom_button_click_area)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        this.z = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.n_a_res_0x7f0a5fa6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "container.findViewById(R.id.layout_bottom_button)");
        this.A = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.mod);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "container.findViewById(R.id.iv_btn_bg)");
        this.B = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.yg5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "container.findViewById(R.id.tv_price)");
        this.C = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id._2av_res_0x7f0ab82c), "container.findViewById(R.id.tv_frequency)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.npu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "container.findViewById(R.id.iv_tip)");
        this.D = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id._29__res_0x7f0abdc4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "container.findViewById(R.id.tv_sell_out)");
        this.E = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id._2t__res_0x7f0abb3d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "container.findViewById(R.id.tv_orgin_price)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        this.F = dmtTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.rz7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, "container.findViewById(R.id.near_store_layout)");
        this.G = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.f9p);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17, "container.findViewById(R.id.distance_text)");
        this.H = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.t_t_res_0x7f0a852c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18, "container.findViewById(R.id.split_line)");
        this.I = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.t_x);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19, "container.findViewById(R.id.poi_total_text)");
        this.f4912J = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.ekl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20, "container.findViewById(R…common_coupon_brand_text)");
        this.K = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id._4l__res_0x7f0ac698);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21, "container.findViewById(R.id.view_anim)");
        this.L = (LiveLifeAtmosphereAnimView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.d2s);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22, "container.findViewById(R.id.coin_block)");
        this.M = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.d3u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23, "container.findViewById(R.id.coin_icon)");
        this.N = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.d4o);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24, "container.findViewById(R.id.coin_tips)");
        this.f4913O = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24;
        this.S = new Runnable() { // from class: X.1Ghm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJJIIJ();
            }
        };
        C2341321Ge7 c2341321Ge7LJIIJ2 = LJIIJ();
        if (c2341321Ge7LJIIJ2 != null && c2341321Ge7LJIIJ2.LIZ() != null && (c2341321Ge7LJIIJ = LJIIJ()) != null && c2341321Ge7LJIIJ.LIZIZ() != null) {
            super.LJIIL();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.m4o);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25, new ACListenerS84S0100000_48(this, 1));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS84S0100000_48(this, 2));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new View.OnClickListener() { // from class: com.bytedance.locallife.live.card.LiveLocalLifeCard$initView$3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws JSONException {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, LiveLocalLifeCard$initView$3.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(LiveLocalLifeCard$initView$3 liveLocalLifeCard$initView$3, View view) throws JSONException {
                    DisplayControl displayControlLJIIL;
                    Integer numValueOf;
                    C2343141Gh3 c2343141Gh3LIZ;
                    String clickBuyTips;
                    String strLIZIZ;
                    C2343141Gh3 c2343141Gh3LIZ2;
                    DisplayControl displayControlLJIIL2;
                    C2343141Gh3 c2343141Gh3LIZ3;
                    DisplayControl displayControlLJIIL3;
                    C2343141Gh3 c2343141Gh3LIZ4;
                    DisplayControl displayControlLJIIL4;
                    C2343141Gh3 c2343141Gh3LIZ5;
                    LiveLocalLifeCardTracker liveLocalLifeCardTrackerGl1;
                    FragmentActivity fragmentActivity;
                    C2343141Gh3 c2343141Gh3LIZ6;
                    C2341301Ge5 c2341301Ge5;
                    liveLocalLifeCard$initView$3.getClass();
                    String simpleName = null;
                    if (!AnonymousClass0528.LIZ(view)) {
                        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(liveLocalLifeCard$initView$3.a.a);
                        if (liveLocalLifeViewModelLIZ != null && liveLocalLifeViewModelLIZ.l) {
                            HashMap map = new HashMap();
                            map.put("module_name", "life_info_card");
                            InterfaceC2238831CdC interfaceC2238831CdC2 = liveLocalLifeCard$initView$3.a.d;
                            if (interfaceC2238831CdC2 != null) {
                                interfaceC2238831CdC2.sendLogger("livesdk_preview_guide_click", map);
                            }
                        }
                        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(liveLocalLifeCard$initView$3.a.a);
                        if (liveLocalLifeViewModelLIZ2 != null && (liveLocalLifeCardTrackerGl1 = liveLocalLifeViewModelLIZ2.gl1()) != null) {
                            C2343081Ggx c2343081Ggx = liveLocalLifeCard$initView$3.a;
                            Activity activity2 = c2343081Ggx.f4914m;
                            if (activity2 instanceof FragmentActivity) {
                                fragmentActivity = (FragmentActivity) activity2;
                            } else {
                                fragmentActivity = null;
                            }
                            C2341321Ge7 c2341321Ge7LJIIJ3 = c2343081Ggx.LJIIJ();
                            if (c2341321Ge7LJIIJ3 != null) {
                                c2343141Gh3LIZ6 = c2341321Ge7LJIIJ3.LIZ();
                            } else {
                                c2343141Gh3LIZ6 = null;
                            }
                            C2343081Ggx c2343081Ggx2 = liveLocalLifeCard$initView$3.a;
                            IRoomState iRoomState2 = c2343081Ggx2.o;
                            boolean zLJIILIIL = c2343081Ggx2.LJIILIIL();
                            Map<String, String> mapLJJII = liveLocalLifeCard$initView$3.a.LJJII();
                            boolean zLJIILLIIL = liveLocalLifeCard$initView$3.a.LJIILLIIL();
                            C2343081Ggx c2343081Ggx3 = liveLocalLifeCard$initView$3.a;
                            LinearLayout linearLayout2 = c2343081Ggx3.q;
                            C2343331GhM c2343331GhM2 = c2343081Ggx3.n;
                            if (c2343331GhM2 != null) {
                                c2341301Ge5 = c2343331GhM2.LIZJ;
                            } else {
                                c2341301Ge5 = null;
                            }
                            liveLocalLifeCardTrackerGl1.LIZLLL("button", fragmentActivity, c2343141Gh3LIZ6, iRoomState2, zLJIILIIL, mapLJJII, zLJIILLIIL, linearLayout2, c2341301Ge5);
                        }
                        C2341321Ge7 c2341321Ge7LJIIJ4 = liveLocalLifeCard$initView$3.a.LJIIJ();
                        if (c2341321Ge7LJIIJ4 != null && (c2343141Gh3LIZ5 = c2341321Ge7LJIIJ4.LIZ()) != null) {
                            displayControlLJIIL = c2343141Gh3LIZ5.LJIIL();
                        } else {
                            displayControlLJIIL = null;
                        }
                        if (displayControlLJIIL != null) {
                            C2341321Ge7 c2341321Ge7LJIIJ5 = liveLocalLifeCard$initView$3.a.LJIIJ();
                            if (c2341321Ge7LJIIJ5 != null && (c2343141Gh3LIZ4 = c2341321Ge7LJIIJ5.LIZ()) != null && (displayControlLJIIL4 = c2343141Gh3LIZ4.LJIIL()) != null && Intrinsics.areEqual(displayControlLJIIL4.isSupportBuy(), Boolean.TRUE)) {
                                C2343081Ggx c2343081Ggx4 = liveLocalLifeCard$initView$3.a;
                                C2340481Gcl.LIZ(c2343081Ggx4.f4914m, new ALambdaS879S0100000_48(c2343081Ggx4, 22), null);
                            } else {
                                C2341321Ge7 c2341321Ge7LJIIJ6 = liveLocalLifeCard$initView$3.a.LJIIJ();
                                if (c2341321Ge7LJIIJ6 != null && (c2343141Gh3LIZ3 = c2341321Ge7LJIIJ6.LIZ()) != null && (displayControlLJIIL3 = c2343141Gh3LIZ3.LJIIL()) != null) {
                                    clickBuyTips = displayControlLJIIL3.getClickBuyTips();
                                } else {
                                    clickBuyTips = null;
                                }
                                if (!TextUtils.isEmpty(clickBuyTips)) {
                                    C2341321Ge7 c2341321Ge7LJIIJ7 = liveLocalLifeCard$initView$3.a.LJIIJ();
                                    if (c2341321Ge7LJIIJ7 == null || (c2343141Gh3LIZ2 = c2341321Ge7LJIIJ7.LIZ()) == null || (displayControlLJIIL2 = c2343141Gh3LIZ2.LJIIL()) == null || (strLIZIZ = displayControlLJIIL2.getClickBuyTips()) == null) {
                                        strLIZIZ = "";
                                    }
                                } else {
                                    strLIZIZ = C2340471Gck.LIZIZ(R.string.__res_0x7f115271);
                                }
                                Lazy lazy = ToastUtils.LIZ;
                                ToastUtils.LIZ(liveLocalLifeCard$initView$3.a.f4914m, strLIZIZ, 0);
                            }
                        } else {
                            C2341321Ge7 c2341321Ge7LJIIJ8 = liveLocalLifeCard$initView$3.a.LJIIJ();
                            if (c2341321Ge7LJIIJ8 != null && (c2343141Gh3LIZ = c2341321Ge7LJIIJ8.LIZ()) != null) {
                                numValueOf = Integer.valueOf(c2343141Gh3LIZ.LJJIIJZLJL());
                            } else {
                                numValueOf = null;
                            }
                            if (C2340481Gcl.LJI(numValueOf)) {
                                C2343081Ggx c2343081Ggx5 = liveLocalLifeCard$initView$3.a;
                                C2340481Gcl.LIZ(c2343081Ggx5.f4914m, new ALambdaS879S0100000_48(c2343081Ggx5, 23), null);
                            } else if (!liveLocalLifeCard$initView$3.a.LJIIZILJ()) {
                                Lazy lazy2 = ToastUtils.LIZ;
                                ToastUtils.LIZ(liveLocalLifeCard$initView$3.a.f4914m, C2340471Gck.LIZIZ(R.string.__res_0x7f115271), 0);
                            } else if (liveLocalLifeCard$initView$3.a.LJIILLIIL()) {
                                Lazy lazy3 = ToastUtils.LIZ;
                                ToastUtils.LIZ(liveLocalLifeCard$initView$3.a.f4914m, C2340471Gck.LIZIZ(R.string.__res_0x7f115272), 0);
                            } else {
                                C2343081Ggx c2343081Ggx6 = liveLocalLifeCard$initView$3.a;
                                C2340481Gcl.LIZ(c2343081Ggx6.f4914m, new ALambdaS879S0100000_48(c2343081Ggx6, 24), null);
                            }
                        }
                        HostServiceUtilsKt.LJJLIIIJ().LIZ("live_life_card_click_button");
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(liveLocalLifeCard$initView$3.toString());
                            sb.append(',');
                            if (view != null) {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.l.car.LiveLocalLifeCard$initView$3", "com_bytedance_locallife_live_card_LiveLocalLifeCard$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            dmtTextView.getPaint().setFlags(16);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById26 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.top_layout);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById26 != null) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadius(C2321321Fmx.LIZIZ(4));
                gradientDrawable.setColors(CollectionsKt___CollectionsKt.toIntArray(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57000000")), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"))})));
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById26.setBackground(gradientDrawable);
            }
            LIZ(LJIIJ(), 1);
            return;
        }
        closeListener.LIZ();
    }
}
