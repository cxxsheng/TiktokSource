package X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.net.Uri;
import android.util.Property;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.live.RoomViewStats;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tag.DuxTagNew;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.widget.DuxCircleImageView;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.pad_api.experiment.PadCinemaExperiment;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoCollectRepository;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.viewholder.PadChannelLimitedTimeFreeVH;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.viewholder.PadChannelNewYearShowVH;
import com.ss.android.ugc.aweme.pad_impl.channel.common.card.viewholder.data.ChannelViewHolderType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.config.PadChannelCardDataType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.config.PadChannelCardTagType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.PadChannelSectionType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.SectionInteractType;
import com.ss.android.ugc.aweme.pad_impl.channel.utils.PadChannelToolUtils;
import com.ss.android.ugc.aweme.pad_impl.channel.widget.RadiusConstraintLayout;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.SeriesContentStruct;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.10Ax, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19245610Ax {
    public static int LIZ;

    static {
        UnitUtils.dp2px(65.0d);
        UnitUtils.dp2px(67.0d);
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        ScreenUtils.getScreenHeight(appContextManager.getApplicationContext());
        LIZ = ScreenUtils.getScreenWidth(appContextManager.getApplicationContext());
    }

    public static String LIZLLL(long j) {
        if (j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            return String.valueOf(j);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(j / 10000);
        sb.append('.');
        sb.append((j / 1000) % 10);
        sb.append('w');
        return StringBuilderCache.release(sb);
    }

    public static String LJII(List list) {
        String strRelease;
        String strRelease2 = "";
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease2);
                if (i != list.size() - 1) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(((SeriesContentStruct) list.get(i)).name);
                    sb2.append(" / ");
                    strRelease = StringBuilderCache.release(sb2);
                } else {
                    strRelease = ((SeriesContentStruct) list.get(i)).name;
                }
                sb.append(strRelease);
                strRelease2 = StringBuilderCache.release(sb);
            }
        }
        return strRelease2;
    }

    public static String LJI(Long l) {
        String strValueOf;
        if (l != null) {
            long jLongValue = l.longValue();
            if (jLongValue > 100000000) {
                StringBuilder sb = StringBuilderCache.get();
                String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(jLongValue / 1.0E8f)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                sb.append(str);
                sb.append((char) 20159);
                strValueOf = StringBuilderCache.release(sb);
            } else if (jLongValue > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                StringBuilder sb2 = StringBuilderCache.get();
                String str2 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(jLongValue / 10000.0f)}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                sb2.append(str2);
                sb2.append('w');
                strValueOf = StringBuilderCache.release(sb2);
            } else if (jLongValue > 1000) {
                StringBuilder sb3 = StringBuilderCache.get();
                String str3 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(jLongValue / 1000.0f)}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                sb3.append(str3);
                sb3.append('k');
                strValueOf = StringBuilderCache.release(sb3);
            } else {
                strValueOf = String.valueOf(jLongValue);
            }
            if (strValueOf != null) {
                return strValueOf;
            }
        }
        return "0.0w";
    }

    public static UrlModel LIZJ(int i, C10CG longAlbumInfo) {
        Intrinsics.checkNotNullParameter(longAlbumInfo, "longAlbumInfo");
        ArrayList<C300710Bjm> arrayListLJ = longAlbumInfo.LJ();
        if (arrayListLJ != null) {
            Iterator<C300710Bjm> it = arrayListLJ.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                C300710Bjm next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                C300710Bjm c300710Bjm = next;
                if (i == 0) {
                    if (c300710Bjm.LIZIZ() == 1) {
                        return c300710Bjm.LIZ();
                    }
                } else if (c300710Bjm.LIZIZ() == 2) {
                    return c300710Bjm.LIZ();
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("long album :no cover list passed, cardType = ");
        sb.append(i);
        C109X.LIZIZ("PadChannelCardController", StringBuilderCache.release(sb));
        return longAlbumInfo.LIZLLL();
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01dd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02d5 A[PHI: r0
      0x02d5: PHI (r0v71 java.lang.String) = (r0v21 java.lang.String), (r0v59 java.lang.String), (r0v62 java.lang.String), (r0v76 java.lang.String) binds: [B:109:0x01db, B:94:0x01a5, B:73:0x0160, B:15:0x0057] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0162 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(X.C19244810Ap r16, int r17) {
        /*
            Method dump skipped, instructions count: 760
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19245610Ax.LIZ(X.10Ap, int):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0035 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0142  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJFF(X.C10CG r17, int r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 701
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19245610Ax.LJFF(X.10CG, int, java.lang.String):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x01f0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:315:0x04e8 A[PHI: r2
      0x04e8: PHI (r2v34 java.lang.String) = 
      (r2v1 java.lang.String)
      (r2v2 java.lang.String)
      (r2v5 java.lang.String)
      (r2v6 java.lang.String)
      (r2v8 java.lang.String)
      (r2v9 java.lang.String)
      (r2v11 java.lang.String)
      (r2v18 java.lang.String)
      (r2v19 java.lang.String)
      (r2v20 java.lang.String)
      (r2v21 java.lang.String)
      (r2v25 java.lang.String)
      (r2v29 java.lang.String)
      (r2v31 java.lang.String)
      (r2v36 java.lang.String)
      (r2v36 java.lang.String)
      (r2v40 java.lang.String)
      (r2v41 java.lang.String)
      (r2v43 java.lang.String)
     binds: [B:313:0x04e5, B:308:0x04d8, B:293:0x04a0, B:284:0x0480, B:279:0x046e, B:270:0x044e, B:267:0x0447, B:239:0x03bc, B:236:0x03b5, B:233:0x03ae, B:230:0x03a7, B:187:0x031c, B:164:0x02cc, B:161:0x02c7, B:82:0x0158, B:84:0x0160, B:120:0x01ee, B:74:0x0143, B:137:0x025b] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJ(X.C19244810Ap r16, int r17, com.ss.android.ugc.aweme.pad_impl.channel.common.section.PadChannelSectionType r18) {
        /*
            Method dump skipped, instructions count: 1258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19245610Ax.LJ(X.10Ap, int, com.ss.android.ugc.aweme.pad_impl.channel.common.section.PadChannelSectionType):java.lang.String");
    }

    public static AbstractC19245310Au LIZIZ(C10CJ pageKey, C10CJ fromPageKey, final ViewGroup parent, int i, final Function0 function0, C09H8 c09h8) {
        AbstractC19245310Au padChannelLimitedTimeFreeVH;
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        Intrinsics.checkNotNullParameter(fromPageKey, "fromPageKey");
        Intrinsics.checkNotNullParameter(parent, "parent");
        List<C10CJ> list = C10CH.LIZ;
        String str = pageKey.LIZ;
        if (str != null && StringsKt__StringsJVMKt.startsWith$default(str, "skylight", false, 2, null)) {
            if (i == ChannelViewHolderType.TYPE_SKYLIGHT_GAME_HOLDER.getValue()) {
                padChannelLimitedTimeFreeVH = new AbstractC19245310Au(parent, function0) { // from class: X.108z
                    public final Function0<C10BG> j;
                    public DuxTextView k;
                    public DuxTextView l;

                    /* renamed from: m, reason: collision with root package name */
                    public DuxTextView f3863m;
                    public DuxImageView n;
                    public volatile boolean o;

                    @Override // X.AbstractC19245310Au
                    public final Function0<C10BG> h2() {
                        return this.j;
                    }

                    @Override // X.AbstractC19245310Au
                    public final void l2(C192426109t holderData) {
                        Intrinsics.checkNotNullParameter(holderData, "holderData");
                        if (!this.o) {
                            View view = this.itemView;
                            this.k = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.su_);
                            this.l = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.svb);
                            this.f3863m = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c4_);
                            this.n = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c4__res_0x7f0a186d);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.su6);
                            this.o = true;
                        }
                        super.l2(holderData);
                        DuxTextView duxTextView = this.k;
                        if (duxTextView != null) {
                            int i2 = C19245610Ax.LIZ;
                            duxTextView.setText(C19245610Ax.LJ(holderData.LIZ, 0, holderData.LIZLLL));
                        }
                        DuxTextView duxTextView2 = this.l;
                        if (duxTextView2 != null) {
                            int i3 = C19245610Ax.LIZ;
                            duxTextView2.setText(C19245610Ax.LJ(holderData.LIZ, 1, holderData.LIZLLL));
                        }
                        DuxTextView duxTextView3 = this.f3863m;
                        if (duxTextView3 != null) {
                            int i4 = C19245610Ax.LIZ;
                            String strLJ = C19245610Ax.LJ(holderData.LIZ, 4, holderData.LIZLLL);
                            if (strLJ.length() > 0) {
                                duxTextView3.setText(strLJ);
                                duxTextView3.setVisibility(0);
                                DuxImageView duxImageView = this.n;
                                if (duxImageView != null) {
                                    duxImageView.setVisibility(0);
                                    return;
                                }
                                return;
                            }
                            duxTextView3.setVisibility(8);
                            DuxImageView duxImageView2 = this.n;
                            if (duxImageView2 == null) {
                                return;
                            }
                            duxImageView2.setVisibility(8);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(R.layout.__res_0x7f0d2065, parent, function0);
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        this.j = function0;
                    }

                    @Override // X.AbstractC19245310Au
                    public final void m2(C19244810Ap data, C19245410Av c19245410Av, SectionInteractType interactType) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        Intrinsics.checkNotNullParameter(interactType, "interactType");
                        super.m2(data, c19245410Av, interactType);
                    }
                };
            } else if (i == ChannelViewHolderType.TYPE_SKYLIGHT_LIVE_HOLDER.getValue()) {
                padChannelLimitedTimeFreeVH = new AbstractC19245310Au(parent, function0) { // from class: X.10LX
                    public final Function0<C10BG> j;
                    public DuxTextView k;
                    public DuxTextView l;

                    /* renamed from: m, reason: collision with root package name */
                    public DuxTextView f3903m;
                    public RadiusConstraintLayout n;
                    public DuxCircleImageView o;
                    public final int p;
                    public final int[] q;
                    public volatile boolean r;

                    @Override // X.AbstractC19245310Au
                    public final Function0<C10BG> h2() {
                        return this.j;
                    }

                    @Override // X.AbstractC19245310Au
                    public final void l2(C192426109t holderData) {
                        DuxCircleImageView duxCircleImageView;
                        boolean z;
                        Intrinsics.checkNotNullParameter(holderData, "holderData");
                        if (!this.r) {
                            View view = this.itemView;
                            this.k = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.su_);
                            this.l = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.svb);
                            this.f3903m = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c4_);
                            this.n = (RadiusConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.su6);
                            this.o = (DuxCircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sst);
                            this.r = true;
                        }
                        super.l2(holderData);
                        DuxTextView duxTextView = this.k;
                        if (duxTextView != null) {
                            int i2 = C19245610Ax.LIZ;
                            duxTextView.setText(C19245610Ax.LJ(holderData.LIZ, 0, holderData.LIZLLL));
                        }
                        DuxTextView duxTextView2 = this.l;
                        if (duxTextView2 != null) {
                            int i3 = C19245610Ax.LIZ;
                            duxTextView2.setText(C19245610Ax.LJ(holderData.LIZ, 1, holderData.LIZLLL));
                        }
                        DuxTextView duxTextView3 = this.f3903m;
                        if (duxTextView3 != null) {
                            int i4 = C19245610Ax.LIZ;
                            String strLJ = C19245610Ax.LJ(holderData.LIZ, 4, holderData.LIZLLL);
                            if (strLJ.length() > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                duxTextView3.setText(strLJ);
                                duxTextView3.setVisibility(0);
                                int i5 = this.p;
                                int[] iArr = this.q;
                                int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                GradientDrawable gradientDrawable = new GradientDrawable();
                                gradientDrawable.setShape(0);
                                gradientDrawable.setGradientType(0);
                                gradientDrawable.setOrientation(GradientDrawable.Orientation.TL_BR);
                                gradientDrawable.setColors(iArr);
                                float f = iRoundToInt;
                                gradientDrawable.setCornerRadius(f);
                                ShapeDrawable shapeDrawable = new ShapeDrawable();
                                float[] fArr = {f, f, f, f, f, f, f, f};
                                shapeDrawable.setShape(new RoundRectShape(fArr, new RectF(f, f, duxTextView3.getWidth() - f, duxTextView3.getHeight() - f), fArr));
                                shapeDrawable.getPaint().setColor(i5);
                                shapeDrawable.getPaint().setStyle(Paint.Style.FILL);
                                shapeDrawable.getPaint().setAntiAlias(true);
                                LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable, gradientDrawable});
                                layerDrawable.setLayerInset(1, iRoundToInt, iRoundToInt, iRoundToInt, iRoundToInt);
                                duxTextView3.setBackground(layerDrawable);
                            } else {
                                duxTextView3.setVisibility(8);
                            }
                        }
                        RadiusConstraintLayout radiusConstraintLayout = this.n;
                        if (radiusConstraintLayout != null && (duxCircleImageView = this.o) != null) {
                            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(radiusConstraintLayout, PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, 1.0f, 0.95f, 1.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, 1.0f, 0.95f, 1.0f));
                            objectAnimatorOfPropertyValuesHolder.setDuration(1300L);
                            objectAnimatorOfPropertyValuesHolder.setRepeatCount(-1);
                            ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(duxCircleImageView, PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, 1.0f, 1.2f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, 1.0f, 1.2f));
                            objectAnimatorOfPropertyValuesHolder2.setDuration(1300L);
                            objectAnimatorOfPropertyValuesHolder2.setRepeatCount(-1);
                            ObjectAnimator objectAnimatorOfPropertyValuesHolder3 = ObjectAnimator.ofPropertyValuesHolder(duxCircleImageView, PropertyValuesHolder.ofFloat((Property<?, Float>) View.ALPHA, 0.8f, 0.0f));
                            objectAnimatorOfPropertyValuesHolder3.setDuration(1300L);
                            objectAnimatorOfPropertyValuesHolder3.setRepeatCount(-1);
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.playTogether(objectAnimatorOfPropertyValuesHolder, objectAnimatorOfPropertyValuesHolder3, objectAnimatorOfPropertyValuesHolder2);
                            animatorSet.start();
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(R.layout.__res_0x7f0d2067, parent, function0);
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        this.j = function0;
                        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "PadGameSLLiveVH_<init>_handler");
                        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0F0F0F");
                        this.q = new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF1764"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ED3495")};
                    }

                    @Override // X.AbstractC19245310Au
                    public final void m2(C19244810Ap data, C19245410Av c19245410Av, SectionInteractType interactType) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        Intrinsics.checkNotNullParameter(interactType, "interactType");
                        super.m2(data, c19245410Av, interactType);
                    }
                };
            } else {
                padChannelLimitedTimeFreeVH = new AbstractC19245310Au(parent, function0) { // from class: X.10Az
                    public final Function0<C10BG> j;

                    @Override // X.AbstractC19245310Au
                    public final Function0<C10BG> h2() {
                        return this.j;
                    }

                    @Override // X.AbstractC19245310Au
                    public final void l2(C192426109t holderData) {
                        Intrinsics.checkNotNullParameter(holderData, "holderData");
                        C109X.LIZ("NoMatchVH", "暂不支持的卡片,请更新应用");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(R.layout.__res_0x7f0d2052, parent, function0);
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        this.j = function0;
                        ChannelViewHolderType.TYPE_NO_MATCH.getValue();
                    }
                };
            }
        } else if (C10CH.LIZIZ(pageKey, fromPageKey)) {
            if (i == ChannelViewHolderType.TYPE_NORMAL_HOLDER.getValue()) {
                padChannelLimitedTimeFreeVH = new C109F(parent, function0) { // from class: X.109P

                    /* renamed from: m, reason: collision with root package name */
                    public final Function0<C10BG> f3872m;

                    @Override // X.AbstractC19245310Au
                    public final Function0<C10BG> h2() {
                        return this.f3872m;
                    }

                    @Override // X.C109F
                    public final float o2() {
                        return 0.5625f;
                    }

                    @Override // X.C109F
                    public final C109M p2(BreakPointClass windowSizeClass) {
                        Intrinsics.checkNotNullParameter(windowSizeClass, "windowSizeClass");
                        return C192408109b.LIZ(windowSizeClass);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(R.layout.__res_0x7f0d205d, parent, function0);
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        this.f3872m = function0;
                    }
                };
            } else if (i == ChannelViewHolderType.TYPE_BANNER_HOLDER.getValue()) {
                padChannelLimitedTimeFreeVH = new AbstractC19245310Au(parent, function0) { // from class: X.1097
                    public final Function0<C10BG> j;

                    @Override // X.AbstractC19245310Au
                    public final Function0<C10BG> h2() {
                        return this.j;
                    }

                    @Override // X.AbstractC19245310Au
                    public final void l2(C192426109t holderData) {
                        Intrinsics.checkNotNullParameter(holderData, "holderData");
                        super.l2(holderData);
                        View view = this.itemView;
                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sve);
                        if (textView != null) {
                            int i2 = C19245610Ax.LIZ;
                            textView.setText(C19245610Ax.LIZ(holderData.LIZ, 0));
                        }
                        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.svb);
                        if (textView2 != null) {
                            int i3 = C19245610Ax.LIZ;
                            String strLIZ = C19245610Ax.LIZ(holderData.LIZ, 1);
                            if (!StringUtilsKt.isNonNullOrEmpty(strLIZ)) {
                                strLIZ = "";
                            }
                            textView2.setText(strLIZ);
                        }
                        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.su9);
                        if (textView3 != null) {
                            int i4 = C19245610Ax.LIZ;
                            textView3.setText(C19245610Ax.LIZ(holderData.LIZ, 2));
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(R.layout.__res_0x7f0d2056, parent, function0);
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        this.j = function0;
                    }
                };
            } else {
                ChannelViewHolderType channelViewHolderType = ChannelViewHolderType.TYPE_VAJRA_HOLDER;
                if (i == channelViewHolderType.getValue()) {
                    channelViewHolderType.getValue();
                    padChannelLimitedTimeFreeVH = new AbstractC19245310Au(parent, function0) { // from class: X.1096
                        public final Function0<C10BG> j;

                        @Override // X.AbstractC19245310Au
                        public final Function0<C10BG> h2() {
                            return this.j;
                        }

                        @Override // X.AbstractC19245310Au
                        public final void l2(C192426109t holderData) {
                            C0CYO c0cyo;
                            String strLIZJ;
                            Intrinsics.checkNotNullParameter(holderData, "holderData");
                            super.l2(holderData);
                            View view = this.itemView;
                            Object objLIZJ = holderData.LIZ.LIZJ();
                            if (objLIZJ instanceof C0CYO) {
                                c0cyo = (C0CYO) objLIZJ;
                            } else {
                                c0cyo = null;
                            }
                            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.suy);
                            if (textView != null) {
                                if (c0cyo == null || (strLIZJ = c0cyo.LIZJ()) == null) {
                                    strLIZJ = "";
                                }
                                textView.setText(strLIZJ);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(R.layout.__res_0x7f0d2069, parent, function0);
                            Intrinsics.checkNotNullParameter(parent, "parent");
                            this.j = function0;
                        }

                        @Override // X.AbstractC19245310Au
                        public final void m2(C19244810Ap data, C19245410Av c19245410Av, SectionInteractType interactType) {
                            int i2;
                            ConstraintLayout.LayoutParams layoutParams;
                            Intrinsics.checkNotNullParameter(data, "data");
                            Intrinsics.checkNotNullParameter(interactType, "interactType");
                            View view = this.itemView;
                            DuxWindowAdaptManager.INSTANCE.getClass();
                            BreakPointClass breakPointClassLJIIIZ = DuxWindowAdaptManager.LJIIIZ();
                            C109A c109aLIZ = C815590VsI.LIZ(breakPointClassLJIIIZ);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.su5);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                                int i3 = c109aLIZ.LIZJ;
                                layoutParams2.width = i3;
                                layoutParams2.height = i3;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams2);
                            }
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.su4);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                                if (C0UNP.LIZ[interactType.ordinal()] == 1) {
                                    int i4 = C19245610Ax.LIZ;
                                    layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
                                } else {
                                    int i5 = DuxWindowAdaptManager.LJI(null).LIZJ - (breakPointClassLJIIIZ.LIZIZ.LIZJ * 2);
                                    C815570VsG c815570VsG = c109aLIZ.LJ;
                                    if (c815570VsG != null) {
                                        i2 = c815570VsG.LIZJ;
                                    } else {
                                        i2 = 0;
                                    }
                                    int i6 = (i5 - (i2 * 2)) / C815590VsI.LIZ;
                                    int i7 = C19245610Ax.LIZ;
                                    layoutParams = new ConstraintLayout.LayoutParams(i6, -2);
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams);
                            }
                        }
                    };
                } else if (i == ChannelViewHolderType.TYPE_LIVE_COMPANY_HOLDER.getValue()) {
                    padChannelLimitedTimeFreeVH = new AbstractC19245310Au(parent, function0) { // from class: X.109I
                        public static final int s = UnitUtils.dp2px(16.0d);
                        public final Function0<C10BG> j;
                        public final Lazy k;
                        public final Lazy l;

                        /* renamed from: m, reason: collision with root package name */
                        public final DmtTextView f3869m;
                        public final DmtTextView n;
                        public final SmartAvatarImageView o;
                        public final DmtTextView p;
                        public final Lazy q;
                        public final Lazy r;

                        @Override // X.AbstractC19245310Au
                        public final Function0<C10BG> h2() {
                            return this.j;
                        }

                        @Override // X.AbstractC19245310Au
                        public final void l2(C192426109t holderData) {
                            Room room;
                            String displayMiddle;
                            RoomViewStats viewStats;
                            Intrinsics.checkNotNullParameter(holderData, "holderData");
                            super.l2(holderData);
                            Object objLIZJ = holderData.LIZ.LIZJ();
                            String title = null;
                            if (objLIZJ instanceof Room) {
                                room = (Room) objLIZJ;
                            } else {
                                room = null;
                            }
                            DmtTextView dmtTextView = this.f3869m;
                            if (dmtTextView != null) {
                                if (room != null && (viewStats = room.getViewStats()) != null) {
                                    displayMiddle = viewStats.getDisplayMiddle();
                                } else {
                                    displayMiddle = null;
                                }
                                String strValueOf = String.valueOf(displayMiddle);
                                if (!StringsKt__StringsKt.contains$default((CharSequence) strValueOf, (CharSequence) "看过", false, 2, (Object) null)) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(strValueOf);
                                    sb.append("人观看中");
                                    strValueOf = StringBuilderCache.release(sb);
                                }
                                dmtTextView.setText(strValueOf);
                            }
                            DmtTextView dmtTextView2 = this.n;
                            if (dmtTextView2 != null) {
                                if (room != null) {
                                    title = room.getTitle();
                                }
                                dmtTextView2.setText(title);
                                DuxWindowAdaptManager.INSTANCE.getClass();
                                dmtTextView2.setTextSize(C192407109a.LIZ(DuxWindowAdaptManager.LJIIIZ()).LIZ);
                            }
                            ((View) this.q.getValue()).setVisibility(0);
                            ((View) this.r.getValue()).setVisibility(0);
                            Pair pairLIZJ = PadChannelToolUtils.LIZJ(holderData.LIZ);
                            if (pairLIZJ != null) {
                                SmartAvatarImageView smartAvatarImageView = this.o;
                                if (smartAvatarImageView != null) {
                                    smartAvatarImageView.setVisibility(0);
                                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(pairLIZJ.getFirst());
                                    lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.RGB_565);
                                    CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                                    builderNewBuilder.cornersRadius(s);
                                    lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
                                    lightenImageRequestBuilderLoad.intoImageView(smartAvatarImageView);
                                    lightenImageRequestBuilderLoad.display();
                                }
                                DmtTextView dmtTextView3 = this.p;
                                if (dmtTextView3 != null) {
                                    String str2 = (String) pairLIZJ.getSecond();
                                    if (str2 == null) {
                                        str2 = "";
                                    }
                                    dmtTextView3.setText(str2);
                                    CharSequence text = dmtTextView3.getText();
                                    Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                                    if (text.length() > 0) {
                                        dmtTextView3.setVisibility(0);
                                    }
                                }
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(R.layout.__res_0x7f0d204d, parent, function0);
                            Intrinsics.checkNotNullParameter(parent, "parent");
                            this.j = function0;
                            this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 479));
                            this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 480));
                            this.f3869m = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.sve);
                            this.n = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.svb);
                            this.o = (SmartAvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.su7);
                            this.p = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.su9);
                            this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 481));
                            this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 478));
                        }

                        @Override // X.AbstractC19245310Au
                        public final void m2(C19244810Ap data, C19245410Av c19245410Av, SectionInteractType interactType) {
                            Intrinsics.checkNotNullParameter(data, "data");
                            Intrinsics.checkNotNullParameter(interactType, "interactType");
                            DuxWindowAdaptManager.INSTANCE.getClass();
                            BreakPointClass breakPointClassLJIIIZ = DuxWindowAdaptManager.LJIIIZ();
                            C1758760vl9 c1758760vl9LIZ = C192407109a.LIZ(breakPointClassLJIIIZ);
                            float fLJFF = DuxWindowAdaptManager.LJFF(null);
                            int i2 = c1758760vl9LIZ.LIZIZ;
                            int i3 = (((int) fLJFF) * i2) + ((i2 - 1) * breakPointClassLJIIIZ.LIZIZ.LIZIZ);
                            int i4 = (int) (i3 * 1.5f);
                            View view = (View) this.k.getValue();
                            if (view != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ConstraintLayout.LayoutParams(i3, i4));
                            }
                            View view2 = (View) this.l.getValue();
                            if (view2 != null) {
                                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                                layoutParams.width = i3;
                                layoutParams.height = -2;
                            }
                        }
                    };
                } else if (i == ChannelViewHolderType.TYPE_HISTORY.getValue()) {
                    padChannelLimitedTimeFreeVH = new AbstractC19245310Au(parent, function0) { // from class: X.109Y
                        public final Function0<C10BG> j;

                        @Override // X.AbstractC19245310Au
                        public final Function0<C10BG> h2() {
                            return this.j;
                        }

                        public final void o2(int i2) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.sv3), new ConstraintLayout.LayoutParams(i2, i2));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.sv4), new ConstraintLayout.LayoutParams(i2, -2));
                        }

                        @Override // X.AbstractC19245310Au
                        public final void l2(C192426109t holderData) {
                            Intrinsics.checkNotNullParameter(holderData, "holderData");
                            super.l2(holderData);
                            View view = this.itemView;
                            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sv5);
                            if (textView != null) {
                                int i2 = C19245610Ax.LIZ;
                                textView.setText(C19245610Ax.LJ(holderData.LIZ, 0, holderData.LIZLLL));
                            }
                            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sv6);
                            if (textView2 != null) {
                                int i3 = C19245610Ax.LIZ;
                                String strLJ = C19245610Ax.LJ(holderData.LIZ, 3, holderData.LIZLLL);
                                if (StringUtilsKt.isNonNullOrEmpty(strLJ)) {
                                    textView2.setText(strLJ);
                                } else {
                                    textView2.setVisibility(4);
                                }
                            }
                            DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sv1);
                            if (dmtTextView != null) {
                                int i4 = C19245610Ax.LIZ;
                                dmtTextView.setText(C19245610Ax.LJ(holderData.LIZ, 4, holderData.LIZLLL));
                                CharSequence text = dmtTextView.getText();
                                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                                if (text.length() > 0) {
                                    dmtTextView.setVisibility(0);
                                }
                            }
                            DuxTagNew duxTagNew = (DuxTagNew) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.swe);
                            if (duxTagNew != null) {
                                C10CE c10ce = C10CE.LIZ;
                                C19244810Ap c19244810Ap = holderData.LIZ;
                                c10ce.getClass();
                                C10CE.LIZIZ(duxTagNew, (PadChannelCardTagType) C10CE.LJFF(c19244810Ap).getFirst());
                            }
                            DuxTagNew duxTagNew2 = (DuxTagNew) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.swd);
                            if (duxTagNew2 != null) {
                                Object objLIZJ = holderData.LIZ.LIZJ();
                                if (objLIZJ instanceof C831120WcF) {
                                    C10CE c10ce2 = C10CE.LIZ;
                                    int iLJFF = ((C831120WcF) objLIZJ).LJFF();
                                    c10ce2.getClass();
                                    C10CE.LIZ(duxTagNew2, iLJFF);
                                } else if (objLIZJ instanceof C1315710kEY) {
                                    C10CE.LIZ.getClass();
                                    C10CE.LIZ(duxTagNew2, 3);
                                }
                            }
                            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.swc);
                            if (imageView != null) {
                                imageView.setVisibility(8);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(R.layout.__res_0x7f0d205d, parent, function0);
                            Intrinsics.checkNotNullParameter(parent, "parent");
                            this.j = function0;
                        }

                        @Override // X.AbstractC19245310Au
                        public final void m2(C19244810Ap data, C19245410Av c19245410Av, SectionInteractType interactType) {
                            C032A c032a;
                            Intrinsics.checkNotNullParameter(data, "data");
                            Intrinsics.checkNotNullParameter(interactType, "interactType");
                            super.m2(data, c19245410Av, interactType);
                            DuxWindowAdaptManager.INSTANCE.getClass();
                            BreakPointClass windowSize = DuxWindowAdaptManager.LJIIIZ();
                            Intrinsics.checkNotNullParameter(windowSize, "windowSize");
                            if (!Intrinsics.areEqual(windowSize, BreakPointClass.LIZJ) && !Intrinsics.areEqual(windowSize, BreakPointClass.LIZLLL) && !Intrinsics.areEqual(windowSize, BreakPointClass.LJ)) {
                                if (!Intrinsics.areEqual(windowSize, BreakPointClass.LJFF) && !Intrinsics.areEqual(windowSize, BreakPointClass.LJI) && !Intrinsics.areEqual(windowSize, BreakPointClass.LJII) && !Intrinsics.areEqual(windowSize, BreakPointClass.LJIIIIZZ) && !Intrinsics.areEqual(windowSize, BreakPointClass.LJIIIZ)) {
                                    if (Intrinsics.areEqual(windowSize, BreakPointClass.LJIIJ)) {
                                        c032a = new C032A(17, 13, 5);
                                    } else if (Intrinsics.areEqual(windowSize, BreakPointClass.LJIIJJI)) {
                                        c032a = new C032A(17, 12, 4);
                                    } else {
                                        c032a = new C032A(15, 12, 6);
                                    }
                                } else {
                                    c032a = new C032A(15, 12, 4);
                                }
                            } else {
                                c032a = new C032A(15, 12, 6);
                            }
                            float fLJFF = DuxWindowAdaptManager.LJFF(null);
                            int i2 = c032a.LIZJ;
                            int i3 = (((int) fLJFF) * i2) + ((i2 - 1) * windowSize.LIZIZ.LIZIZ);
                            int i4 = (int) (i3 * 0.5625f);
                            Object objLIZJ = data.LIZJ();
                            if (objLIZJ instanceof C831120WcF) {
                                int iLJFF = ((C831120WcF) objLIZJ).LJFF();
                                if (iLJFF != 1) {
                                    if (iLJFF == 2) {
                                        o2(i4);
                                        return;
                                    }
                                    return;
                                } else {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.sv3), new ConstraintLayout.LayoutParams(i3, i4));
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.sv4), new ConstraintLayout.LayoutParams(i3, -2));
                                    return;
                                }
                            }
                            if (!(objLIZJ instanceof C1315710kEY)) {
                                return;
                            }
                            o2(i4);
                        }
                    };
                } else if (i == ChannelViewHolderType.TYPE_NEW_YEAR_SHOW_HOLDER.getValue()) {
                    padChannelLimitedTimeFreeVH = new PadChannelNewYearShowVH(parent, function0);
                } else if (i == ChannelViewHolderType.TYPE_GRID_THREE_COLUMN_HOLDER.getValue()) {
                    padChannelLimitedTimeFreeVH = new C109F(parent, function0) { // from class: X.109P

                        /* renamed from: m, reason: collision with root package name */
                        public final Function0<C10BG> f3872m;

                        @Override // X.AbstractC19245310Au
                        public final Function0<C10BG> h2() {
                            return this.f3872m;
                        }

                        @Override // X.C109F
                        public final float o2() {
                            return 0.5625f;
                        }

                        @Override // X.C109F
                        public final C109M p2(BreakPointClass windowSizeClass) {
                            Intrinsics.checkNotNullParameter(windowSizeClass, "windowSizeClass");
                            return C192408109b.LIZ(windowSizeClass);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(R.layout.__res_0x7f0d205d, parent, function0);
                            Intrinsics.checkNotNullParameter(parent, "parent");
                            this.f3872m = function0;
                        }
                    };
                } else if (i == ChannelViewHolderType.TYPE_CHILDREN_THREE_TO_FOUR_HOLDER.getValue()) {
                    padChannelLimitedTimeFreeVH = new C109F(parent, function0) { // from class: X.109K

                        /* renamed from: m, reason: collision with root package name */
                        public final Function0<C10BG> f3870m;

                        @Override // X.C109F
                        public final float o2() {
                            return 1.3333334f;
                        }

                        @Override // X.AbstractC19245310Au
                        public final Function0<C10BG> h2() {
                            return this.f3870m;
                        }

                        @Override // X.C109F
                        public final C109M p2(BreakPointClass windowSizeClass) {
                            Intrinsics.checkNotNullParameter(windowSizeClass, "windowSizeClass");
                            return C109Z.LIZIZ(windowSizeClass);
                        }

                        @Override // X.C109F, X.AbstractC19245310Au
                        public final void l2(C192426109t holderData) {
                            Intrinsics.checkNotNullParameter(holderData, "holderData");
                            super.l2(holderData);
                            DmtTextView dmtTextView = this.l;
                            if (dmtTextView != null) {
                                dmtTextView.setMaxLines(2);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(R.layout.__res_0x7f0d205d, parent, function0);
                            Intrinsics.checkNotNullParameter(parent, "parent");
                            this.f3870m = function0;
                        }
                    };
                } else if (i == ChannelViewHolderType.TYPE_GRID_FOUR_COLUMN_HOLDER.getValue()) {
                    padChannelLimitedTimeFreeVH = new C109F(parent, function0) { // from class: X.109N

                        /* renamed from: m, reason: collision with root package name */
                        public final Function0<C10BG> f3871m;

                        @Override // X.AbstractC19245310Au
                        public final Function0<C10BG> h2() {
                            return this.f3871m;
                        }

                        @Override // X.C109F
                        public final float o2() {
                            return 1.0f;
                        }

                        @Override // X.C109F
                        public final C109M p2(BreakPointClass windowSizeClass) {
                            Intrinsics.checkNotNullParameter(windowSizeClass, "windowSizeClass");
                            return C109Z.LIZ(windowSizeClass);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(R.layout.__res_0x7f0d205d, parent, function0);
                            Intrinsics.checkNotNullParameter(parent, "parent");
                            this.f3871m = function0;
                        }
                    };
                } else if (i == ChannelViewHolderType.TYPE_GRID_MINI_GAME_HOLDER.getValue()) {
                    padChannelLimitedTimeFreeVH = new AbstractC19245310Au(parent, function0) { // from class: X.1093
                        public final Function0<C10BG> j;

                        @Override // X.AbstractC19245310Au
                        public final Function0<C10BG> h2() {
                            return this.j;
                        }

                        @Override // X.AbstractC19245310Au
                        public final void l2(C192426109t holderData) {
                            Intrinsics.checkNotNullParameter(holderData, "holderData");
                            super.l2(holderData);
                            View view = this.itemView;
                            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sv5);
                            if (textView != null) {
                                int i2 = C19245610Ax.LIZ;
                                textView.setText(C19245610Ax.LJ(holderData.LIZ, 0, holderData.LIZLLL));
                            }
                            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sv6);
                            if (textView2 != null) {
                                int i3 = C19245610Ax.LIZ;
                                String strLJ = C19245610Ax.LJ(holderData.LIZ, 1, holderData.LIZLLL);
                                if (StringUtilsKt.isNonNullOrEmpty(strLJ)) {
                                    textView2.setText(strLJ);
                                } else {
                                    textView2.setVisibility(4);
                                }
                            }
                            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sv0);
                            if (textView3 != null) {
                                int i4 = C19245610Ax.LIZ;
                                textView3.setText(C19245610Ax.LJ(holderData.LIZ, 9, holderData.LIZLLL));
                                CharSequence text = textView3.getText();
                                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                                if (text.length() > 0) {
                                    textView3.setVisibility(0);
                                }
                            }
                            TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sv2);
                            if (textView4 != null) {
                                int i5 = C19245610Ax.LIZ;
                                textView4.setText(C19245610Ax.LJ(holderData.LIZ, 10, holderData.LIZLLL));
                                CharSequence text2 = textView4.getText();
                                Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
                                if (text2.length() > 0) {
                                    textView4.setVisibility(0);
                                }
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(R.layout.__res_0x7f0d205f, parent, function0);
                            Intrinsics.checkNotNullParameter(parent, "parent");
                            this.j = function0;
                        }

                        @Override // X.AbstractC19245310Au
                        public final void m2(C19244810Ap data, C19245410Av c19245410Av, SectionInteractType interactType) {
                            Intrinsics.checkNotNullParameter(data, "data");
                            Intrinsics.checkNotNullParameter(interactType, "interactType");
                            DuxWindowAdaptManager.INSTANCE.getClass();
                            BreakPointClass breakPointClassLJIIIZ = DuxWindowAdaptManager.LJIIIZ();
                            C1758740vl7 c1758740vl7LIZ = C192409109c.LIZ(breakPointClassLJIIIZ);
                            float fLJFF = DuxWindowAdaptManager.LJFF(null);
                            int i2 = c1758740vl7LIZ.LIZIZ;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.sv4), new ConstraintLayout.LayoutParams((((int) fLJFF) * i2) + ((i2 - 1) * breakPointClassLJIIIZ.LIZIZ.LIZIZ), -2));
                        }
                    };
                } else if (i == ChannelViewHolderType.TYPE_GRID_NORMAL_HOLDER.getValue()) {
                    padChannelLimitedTimeFreeVH = new AbstractC19245310Au(parent, function0) { // from class: X.109H
                        public final Function0<C10BG> j;
                        public final Lazy k;
                        public DmtTextView l;

                        /* renamed from: m, reason: collision with root package name */
                        public DmtTextView f3867m;
                        public SmartAvatarImageView n;
                        public DmtTextView o;
                        public ConstraintLayout p;
                        public DmtTextView q;
                        public AppCompatImageView r;
                        public DuxTagNew s;

                        /* renamed from: t, reason: collision with root package name */
                        public DuxTagNew f3868t;
                        public DuxImageView u;
                        public ConstraintLayout v;
                        public ConstraintLayout w;
                        public volatile boolean x;

                        @Override // X.AbstractC19245310Au
                        public final Function0<C10BG> h2() {
                            return this.j;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // X.AbstractC19245310Au
                        public final void l2(C192426109t holderData) {
                            int iIntValue;
                            Integer numLJFF;
                            Intrinsics.checkNotNullParameter(holderData, "holderData");
                            if (!this.x) {
                                View view = this.itemView;
                                this.l = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sv5);
                                this.f3867m = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sv6);
                                this.n = (SmartAvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sv7);
                                this.o = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sv1);
                                this.p = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.svx);
                                this.q = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.svz);
                                this.r = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.svy);
                                this.s = (DuxTagNew) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.swe);
                                this.u = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.swc);
                                this.v = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sv3);
                                this.w = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sv4);
                                this.f3868t = (DuxTagNew) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.swd);
                                this.x = true;
                            }
                            super.l2(holderData);
                            DmtTextView dmtTextView = this.l;
                            if (dmtTextView != null) {
                                int i2 = C19245610Ax.LIZ;
                                dmtTextView.setText(C19245610Ax.LJ(holderData.LIZ, 0, holderData.LIZLLL));
                                C109V c109vLIZLLL = holderData.LIZ.LIZLLL();
                                if (c109vLIZLLL != null && (numLJFF = c109vLIZLLL.LJFF()) != null) {
                                    iIntValue = numLJFF.intValue();
                                } else {
                                    iIntValue = 1;
                                }
                                dmtTextView.setMaxLines(iIntValue);
                                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), i2().LIZ));
                            }
                            Object objLIZJ = holderData.LIZ.LIZJ();
                            DmtTextView dmtTextView2 = this.f3867m;
                            if (dmtTextView2 != null) {
                                PadChannelSectionType padChannelSectionType = holderData.LIZLLL;
                                if (padChannelSectionType == PadChannelSectionType.HISTORY) {
                                    int i3 = C19245610Ax.LIZ;
                                    String strLJ = C19245610Ax.LJ(holderData.LIZ, 3, padChannelSectionType);
                                    if (StringUtilsKt.isNonNullOrEmpty(strLJ)) {
                                        dmtTextView2.setText(strLJ);
                                    } else {
                                        ViewExtensionsKt.makeGone(dmtTextView2);
                                    }
                                } else {
                                    int i4 = C19245610Ax.LIZ;
                                    String strLJ2 = C19245610Ax.LJ(holderData.LIZ, 1, padChannelSectionType);
                                    if (StringUtilsKt.isNonNullOrEmpty(strLJ2)) {
                                        dmtTextView2.setText(strLJ2);
                                    } else {
                                        ViewExtensionsKt.makeGone(dmtTextView2);
                                    }
                                }
                                dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), i2().LIZIZ));
                            }
                            SmartAvatarImageView smartAvatarImageView = this.n;
                            if (smartAvatarImageView != null) {
                                Pair pairLIZJ = PadChannelToolUtils.LIZJ(holderData.LIZ);
                                if (pairLIZJ == null) {
                                    ViewExtensionsKt.makeGone(smartAvatarImageView);
                                } else {
                                    ViewExtensionsKt.LJIIIIZZ(smartAvatarImageView);
                                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(pairLIZJ.getFirst());
                                    lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.RGB_565);
                                    CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                                    builderNewBuilder.cornersRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                    lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
                                    lightenImageRequestBuilderLoad.intoImageView(smartAvatarImageView);
                                    lightenImageRequestBuilderLoad.display();
                                }
                            }
                            DmtTextView dmtTextView3 = this.o;
                            if (dmtTextView3 != null) {
                                int i5 = C19245610Ax.LIZ;
                                dmtTextView3.setText(C19245610Ax.LJ(holderData.LIZ, 4, holderData.LIZLLL));
                                CharSequence text = dmtTextView3.getText();
                                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                                if (text.length() > 0) {
                                    ViewExtensionsKt.LJIIIIZZ(dmtTextView3);
                                } else {
                                    ViewExtensionsKt.makeGone(dmtTextView3);
                                }
                            }
                            ConstraintLayout constraintLayout = this.p;
                            if (constraintLayout != null) {
                                int i6 = C19245610Ax.LIZ;
                                String strLJ3 = C19245610Ax.LJ(holderData.LIZ, 5, holderData.LIZLLL);
                                if (strLJ3.length() > 0) {
                                    ViewExtensionsKt.LJIIIIZZ(constraintLayout);
                                    DmtTextView dmtTextView4 = this.q;
                                    if (dmtTextView4 != null) {
                                        dmtTextView4.setText(strLJ3);
                                    }
                                    AppCompatImageView appCompatImageView = this.r;
                                    if (appCompatImageView != null) {
                                        if (holderData.LIZ.LJII() == PadChannelCardDataType.AWEME.getValue()) {
                                            appCompatImageView.setImageResource(R.drawable.__res_0x7f082d00);
                                        } else {
                                            appCompatImageView.setImageResource(R.drawable.__res_0x7f082e2e);
                                        }
                                    }
                                } else {
                                    ViewExtensionsKt.makeGone(constraintLayout);
                                }
                            }
                            DuxTagNew duxTagNew = this.f3868t;
                            if (duxTagNew != null && holderData.LIZLLL == PadChannelSectionType.HISTORY) {
                                if (objLIZJ instanceof C831120WcF) {
                                    C10CE c10ce = C10CE.LIZ;
                                    int iLJFF = ((C831120WcF) objLIZJ).LJFF();
                                    c10ce.getClass();
                                    C10CE.LIZ(duxTagNew, iLJFF);
                                } else if (objLIZJ instanceof C1315710kEY) {
                                    C10CE.LIZ.getClass();
                                    C10CE.LIZ(duxTagNew, 3);
                                }
                            }
                            DuxTagNew duxTagNew2 = this.s;
                            if (duxTagNew2 != null) {
                                C10CE c10ce2 = C10CE.LIZ;
                                C19244810Ap c19244810Ap = holderData.LIZ;
                                c10ce2.getClass();
                                C10CE.LIZIZ(duxTagNew2, (PadChannelCardTagType) C10CE.LJFF(c19244810Ap).getFirst());
                            }
                            DuxImageView duxImageView = this.u;
                            if (duxImageView != null) {
                                if (!PadChannelToolUtils.LJFF(holderData.LIZ)) {
                                    ViewExtensionsKt.makeGone(duxImageView);
                                    return;
                                }
                                ViewExtensionsKt.expandTouchArea(duxImageView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                C19244810Ap c19244810Ap2 = (C19244810Ap) this.a;
                                C192424109r c192424109r = this.g;
                                PadVideoCollectRepository padVideoCollectRepository = (PadVideoCollectRepository) this.k.getValue();
                                C192424109r c192424109r2 = this.g;
                                PadChannelToolUtils.LJI(duxImageView, holderData, c19244810Ap2, c192424109r, padVideoCollectRepository, C10CL.LIZ(c192424109r2.LJ, c192424109r2.LJFF), duxImageView);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(R.layout.__res_0x7f0d205d, parent, function0);
                            Intrinsics.checkNotNullParameter(parent, "parent");
                            this.j = function0;
                            this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 470));
                        }

                        @Override // X.AbstractC19245310Au
                        public final void m2(C19244810Ap data, C19245410Av c19245410Av, SectionInteractType interactType) {
                            int iIntValue;
                            int iIntValue2;
                            float fFloatValue;
                            int i2;
                            ConstraintLayout.LayoutParams layoutParams;
                            Intrinsics.checkNotNullParameter(data, "data");
                            Intrinsics.checkNotNullParameter(interactType, "interactType");
                            DuxWindowAdaptManager.INSTANCE.getClass();
                            BreakPointClass breakPointClassLJIIIZ = DuxWindowAdaptManager.LJIIIZ();
                            float fLJFF = DuxWindowAdaptManager.LJFF(null);
                            C109V c109vLIZLLL = data.LIZLLL();
                            if (c109vLIZLLL != null) {
                                Integer numLIZ = c109vLIZLLL.LIZ();
                                if (numLIZ != null) {
                                    iIntValue = numLIZ.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                float f = iIntValue * fLJFF;
                                Integer numLIZ2 = c109vLIZLLL.LIZ();
                                if (numLIZ2 != null) {
                                    iIntValue2 = numLIZ2.intValue();
                                } else {
                                    iIntValue2 = 1;
                                }
                                float f2 = f + ((iIntValue2 - 1) * breakPointClassLJIIIZ.LIZIZ.LIZIZ);
                                Float fLIZJ = c109vLIZLLL.LIZJ();
                                if (fLIZJ != null) {
                                    fFloatValue = fLIZJ.floatValue();
                                } else {
                                    fFloatValue = 0.0f;
                                }
                                float f3 = fFloatValue * f2;
                                if (f2 > 0.0f && f3 > 0.0f) {
                                    ConstraintLayout constraintLayout = this.v;
                                    if (constraintLayout != null) {
                                        if ((!(data.LIZJ() instanceof C831120WcF) || ((C831120WcF) data.LIZJ()).LJFF() != 2) && !(data.LIZJ() instanceof C1315710kEY)) {
                                            layoutParams = new ConstraintLayout.LayoutParams((int) f2, (int) f3);
                                        } else {
                                            int i3 = (int) f3;
                                            layoutParams = new ConstraintLayout.LayoutParams(i3, i3);
                                        }
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, layoutParams);
                                    }
                                    ConstraintLayout constraintLayout2 = this.w;
                                    if (constraintLayout2 != null) {
                                        if ((!(data.LIZJ() instanceof C831120WcF) || ((C831120WcF) data.LIZJ()).LJFF() != 2) && !(data.LIZJ() instanceof C1315710kEY)) {
                                            i2 = (int) f2;
                                        } else {
                                            i2 = (int) f3;
                                        }
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout2, new ConstraintLayout.LayoutParams(i2, -2));
                                    }
                                }
                                Float fLIZLLL = c109vLIZLLL.LIZLLL();
                                if (fLIZLLL != null) {
                                    float fFloatValue2 = fLIZLLL.floatValue();
                                    DmtTextView dmtTextView = this.l;
                                    if (dmtTextView != null) {
                                        dmtTextView.setTextSize(fFloatValue2);
                                    }
                                }
                                Float fLJ = c109vLIZLLL.LJ();
                                if (fLJ != null) {
                                    float fFloatValue3 = fLJ.floatValue();
                                    DmtTextView dmtTextView2 = this.f3867m;
                                    if (dmtTextView2 != null) {
                                        dmtTextView2.setTextSize(fFloatValue3);
                                    }
                                }
                            }
                        }
                    };
                } else if (i == ChannelViewHolderType.TYPE_SIMPLE_FIXED_SIZE_HOLDER.getValue()) {
                    padChannelLimitedTimeFreeVH = new AbstractC19245310Au(parent, function0) { // from class: X.10Br
                        public final Function0<C10BG> j;
                        public final Pair<Integer, Integer> k;
                        public DuxTextView l;

                        /* renamed from: m, reason: collision with root package name */
                        public DuxTextView f3883m;
                        public DuxTextView n;
                        public DuxTextView o;
                        public RadiusConstraintLayout p;
                        public volatile boolean q;

                        @Override // X.AbstractC19245310Au
                        public final Function0<C10BG> h2() {
                            return this.j;
                        }

                        @Override // X.AbstractC19245310Au
                        public final void l2(C192426109t holderData) {
                            C19247710Bs c19247710BsLIZIZ;
                            C19247710Bs c19247710BsLIZJ;
                            Intrinsics.checkNotNullParameter(holderData, "holderData");
                            if (!this.q) {
                                View view = this.itemView;
                                this.l = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.su_);
                                this.f3883m = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0y__res_0x7f0aaf74);
                                this.n = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._00l_res_0x7f0aafa9);
                                this.o = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b_f);
                                this.p = (RadiusConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.su6);
                                this.q = true;
                            }
                            super.l2(holderData);
                            DuxTextView duxTextView = this.l;
                            if (duxTextView != null) {
                                int i2 = C19245610Ax.LIZ;
                                duxTextView.setText(C19245610Ax.LJ(holderData.LIZ, 0, holderData.LIZLLL));
                            }
                            C19247810Bt c19247810BtLJI = holderData.LIZ.LJI();
                            DuxTextView duxTextView2 = this.f3883m;
                            C19247710Bs c19247710BsLIZ = null;
                            if (c19247810BtLJI != null) {
                                c19247710BsLIZIZ = c19247810BtLJI.LIZIZ();
                            } else {
                                c19247710BsLIZIZ = null;
                            }
                            o2(duxTextView2, c19247710BsLIZIZ);
                            DuxTextView duxTextView3 = this.n;
                            if (c19247810BtLJI != null) {
                                c19247710BsLIZJ = c19247810BtLJI.LIZJ();
                            } else {
                                c19247710BsLIZJ = null;
                            }
                            o2(duxTextView3, c19247710BsLIZJ);
                            DuxTextView duxTextView4 = this.o;
                            if (c19247810BtLJI != null) {
                                c19247710BsLIZ = c19247810BtLJI.LIZ();
                            }
                            o2(duxTextView4, c19247710BsLIZ);
                            Pair<Integer, Integer> pair = this.k;
                            if (pair != null) {
                                RadiusConstraintLayout radiusConstraintLayout = this.p;
                                if (radiusConstraintLayout != null) {
                                    ViewGroup.LayoutParams layoutParams = radiusConstraintLayout.getLayoutParams();
                                    layoutParams.width = pair.getFirst().intValue();
                                    layoutParams.height = pair.getSecond().intValue();
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(radiusConstraintLayout, layoutParams);
                                }
                                DuxTextView duxTextView5 = this.l;
                                if (duxTextView5 != null) {
                                    ViewGroup.LayoutParams layoutParams2 = duxTextView5.getLayoutParams();
                                    layoutParams2.width = pair.getFirst().intValue();
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView5, layoutParams2);
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.itemView, new ConstraintLayout.LayoutParams(-2, -2));
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(R.layout.__res_0x7f0d20f2, parent, function0);
                            Intrinsics.checkNotNullParameter(parent, "parent");
                            this.j = function0;
                            this.k = null;
                        }

                        public static void o2(DuxTextView duxTextView, C19247710Bs c19247710Bs) {
                            if (duxTextView != null) {
                                if (c19247710Bs != null) {
                                    if (LoaderUtil.INSTANCE.isNotNullOrEmpty(c19247710Bs.LIZIZ())) {
                                        duxTextView.setText(c19247710Bs.LIZIZ());
                                        ViewExtensionsKt.LJIIIIZZ(duxTextView);
                                    }
                                    String strLIZJ = c19247710Bs.LIZJ();
                                    if (strLIZJ != null) {
                                        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZJ));
                                    }
                                    String strLIZ = c19247710Bs.LIZ();
                                    if (strLIZ != null) {
                                        GradientDrawable gradientDrawable = new GradientDrawable();
                                        gradientDrawable.setShape(0);
                                        gradientDrawable.setCornerRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                        gradientDrawable.setColor(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZ)));
                                        duxTextView.setBackground(gradientDrawable);
                                        return;
                                    }
                                    return;
                                }
                                ViewExtensionsKt.makeGone(duxTextView);
                            }
                        }

                        @Override // X.AbstractC19245310Au
                        public final void m2(C19244810Ap data, C19245410Av c19245410Av, SectionInteractType interactType) {
                            Intrinsics.checkNotNullParameter(data, "data");
                            Intrinsics.checkNotNullParameter(interactType, "interactType");
                            super.m2(data, c19245410Av, interactType);
                        }
                    };
                } else {
                    padChannelLimitedTimeFreeVH = new AbstractC19245310Au(parent, function0) { // from class: X.10Az
                        public final Function0<C10BG> j;

                        @Override // X.AbstractC19245310Au
                        public final Function0<C10BG> h2() {
                            return this.j;
                        }

                        @Override // X.AbstractC19245310Au
                        public final void l2(C192426109t holderData) {
                            Intrinsics.checkNotNullParameter(holderData, "holderData");
                            C109X.LIZ("NoMatchVH", "暂不支持的卡片,请更新应用");
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(R.layout.__res_0x7f0d2052, parent, function0);
                            Intrinsics.checkNotNullParameter(parent, "parent");
                            this.j = function0;
                            ChannelViewHolderType.TYPE_NO_MATCH.getValue();
                        }
                    };
                }
            }
        } else if (i == ChannelViewHolderType.TYPE_NORMAL_HOLDER.getValue()) {
            padChannelLimitedTimeFreeVH = new AbstractC19245310Au(parent, function0) { // from class: X.1091
                public final Function0<C10BG> j;
                public final Lazy k;
                public final Lazy l;

                /* renamed from: m, reason: collision with root package name */
                public final DuxImageView f3864m;
                public final DmtTextView n;
                public final DmtTextView o;
                public final DmtTextView p;
                public final DmtTextView q;
                public final ConstraintLayout r;
                public final Lazy s;

                @Override // X.AbstractC19245310Au
                public final Function0<C10BG> h2() {
                    return this.j;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC19245310Au
                public final void l2(C192426109t holderData) {
                    Intrinsics.checkNotNullParameter(holderData, "holderData");
                    super.l2(holderData);
                    DmtTextView dmtTextView = this.n;
                    if (dmtTextView != null) {
                        int i2 = C19245610Ax.LIZ;
                        dmtTextView.setText(C19245610Ax.LJ(holderData.LIZ, 0, holderData.LIZLLL));
                        DuxWindowAdaptManager.INSTANCE.getClass();
                        dmtTextView.setTextSize(C192407109a.LIZ(DuxWindowAdaptManager.LJIIIZ()).LIZ);
                        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), i2().LIZ));
                    }
                    DmtTextView dmtTextView2 = this.p;
                    if (dmtTextView2 != null) {
                        C10CE c10ce = C10CE.LIZ;
                        C19244810Ap c19244810Ap = holderData.LIZ;
                        c10ce.getClass();
                        Triple tripleLJI = C10CE.LJI(C10CE.LJFF(c19244810Ap));
                        if (tripleLJI != null) {
                            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor((String) tripleLJI.getFirst()));
                            dmtTextView2.setBackgroundResource(((Number) tripleLJI.getSecond()).intValue());
                            dmtTextView2.setText((CharSequence) tripleLJI.getThird());
                            dmtTextView2.setVisibility(0);
                        } else {
                            dmtTextView2.setVisibility(8);
                        }
                    }
                    DmtTextView dmtTextView3 = this.o;
                    if (dmtTextView3 != null) {
                        PadChannelSectionType padChannelSectionType = holderData.LIZLLL;
                        if (padChannelSectionType == PadChannelSectionType.HISTORY) {
                            int i3 = C19245610Ax.LIZ;
                            dmtTextView3.setText(C19245610Ax.LJ(holderData.LIZ, 3, padChannelSectionType));
                        } else {
                            int i4 = C19245610Ax.LIZ;
                            String strLJ = C19245610Ax.LJ(holderData.LIZ, 1, padChannelSectionType);
                            if (StringUtilsKt.isNonNullOrEmpty(strLJ)) {
                                dmtTextView3.setText(strLJ);
                                dmtTextView3.setVisibility(0);
                            } else {
                                dmtTextView3.setVisibility(4);
                            }
                        }
                        dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView3.getContext(), i2().LIZIZ));
                    }
                    DmtTextView dmtTextView4 = this.q;
                    if (dmtTextView4 != null) {
                        int i5 = C19245610Ax.LIZ;
                        dmtTextView4.setText(C19245610Ax.LJ(holderData.LIZ, 4, holderData.LIZLLL));
                        CharSequence text = dmtTextView4.getText();
                        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                        if (text.length() > 0) {
                            dmtTextView4.setVisibility(0);
                        }
                    }
                    ConstraintLayout constraintLayout = this.r;
                    if (constraintLayout != null) {
                        if (!PadChannelToolUtils.LJFF(holderData.LIZ)) {
                            constraintLayout.setVisibility(8);
                            return;
                        }
                        DuxImageView duxImageView = this.f3864m;
                        C19244810Ap c19244810Ap2 = (C19244810Ap) this.a;
                        C192424109r c192424109r = this.g;
                        PadVideoCollectRepository padVideoCollectRepository = (PadVideoCollectRepository) this.s.getValue();
                        C192424109r c192424109r2 = this.g;
                        PadChannelToolUtils.LJI(duxImageView, holderData, c19244810Ap2, c192424109r, padVideoCollectRepository, C10CL.LIZ(c192424109r2.LJ, c192424109r2.LJFF), constraintLayout);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(R.layout.__res_0x7f0d2050, parent, function0);
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    this.j = function0;
                    this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 485));
                    this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 486));
                    this.f3864m = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.suz);
                    this.n = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.sve);
                    this.o = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.svb);
                    this.p = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.svc);
                    this.q = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.su9);
                    this.r = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.svf);
                    this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 487));
                }

                @Override // X.AbstractC19245310Au
                public final void m2(C19244810Ap data, C19245410Av c19245410Av, SectionInteractType interactType) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    Intrinsics.checkNotNullParameter(interactType, "interactType");
                    DuxWindowAdaptManager.INSTANCE.getClass();
                    BreakPointClass breakPointClassLJIIIZ = DuxWindowAdaptManager.LJIIIZ();
                    C1758760vl9 c1758760vl9LIZ = C192407109a.LIZ(breakPointClassLJIIIZ);
                    float fLJFF = DuxWindowAdaptManager.LJFF(null);
                    int i2 = c1758760vl9LIZ.LIZIZ;
                    int i3 = (((int) fLJFF) * i2) + ((i2 - 1) * breakPointClassLJIIIZ.LIZIZ.LIZIZ);
                    int i4 = (int) (i3 * 1.5f);
                    View view = (View) this.l.getValue();
                    if (view != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ConstraintLayout.LayoutParams(i3, i4));
                    }
                    View view2 = (View) this.k.getValue();
                    if (view2 != null) {
                        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                        layoutParams.width = i3;
                        layoutParams.height = -2;
                    }
                }
            };
        } else if (i == ChannelViewHolderType.TYPE_BANNER_HOLDER.getValue()) {
            padChannelLimitedTimeFreeVH = new AbstractC19245310Au(parent, function0) { // from class: X.1097
                public final Function0<C10BG> j;

                @Override // X.AbstractC19245310Au
                public final Function0<C10BG> h2() {
                    return this.j;
                }

                @Override // X.AbstractC19245310Au
                public final void l2(C192426109t holderData) {
                    Intrinsics.checkNotNullParameter(holderData, "holderData");
                    super.l2(holderData);
                    View view = this.itemView;
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sve);
                    if (textView != null) {
                        int i2 = C19245610Ax.LIZ;
                        textView.setText(C19245610Ax.LIZ(holderData.LIZ, 0));
                    }
                    TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.svb);
                    if (textView2 != null) {
                        int i3 = C19245610Ax.LIZ;
                        String strLIZ = C19245610Ax.LIZ(holderData.LIZ, 1);
                        if (!StringUtilsKt.isNonNullOrEmpty(strLIZ)) {
                            strLIZ = "";
                        }
                        textView2.setText(strLIZ);
                    }
                    TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.su9);
                    if (textView3 != null) {
                        int i4 = C19245610Ax.LIZ;
                        textView3.setText(C19245610Ax.LIZ(holderData.LIZ, 2));
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(R.layout.__res_0x7f0d2056, parent, function0);
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    this.j = function0;
                }
            };
        } else if (i == ChannelViewHolderType.TYPE_VAJRA_HOLDER.getValue()) {
            padChannelLimitedTimeFreeVH = new AbstractC19245310Au(parent, function0) { // from class: X.1095
                public final Function0<C10BG> j;
                public final int k;
                public final DmtTextView l;

                /* renamed from: m, reason: collision with root package name */
                public final SmartImageView f3865m;
                public final Lazy n;

                @Override // X.AbstractC19245310Au
                public final Function0<C10BG> h2() {
                    return this.j;
                }

                @Override // X.AbstractC19245310Au
                public final void l2(final C192426109t holderData) {
                    C0CYO c0cyo;
                    String strLIZJ;
                    String strLIZIZ;
                    Intrinsics.checkNotNullParameter(holderData, "holderData");
                    super.l2(holderData);
                    Object objLIZJ = holderData.LIZ.LIZJ();
                    if (objLIZJ instanceof C0CYO) {
                        c0cyo = (C0CYO) objLIZJ;
                    } else {
                        c0cyo = null;
                    }
                    final DmtTextView dmtTextView = this.l;
                    if (dmtTextView != null) {
                        final String str2 = "";
                        if (c0cyo == null || (strLIZJ = c0cyo.LIZJ()) == null) {
                            strLIZJ = "";
                        }
                        dmtTextView.setText(strLIZJ);
                        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), i2().LIZ));
                        if (Intrinsics.areEqual(dmtTextView.getText(), dmtTextView.getResources().getString(R.string.__res_0x7f1165e2))) {
                            if (c0cyo != null && (strLIZIZ = c0cyo.LIZIZ()) != null) {
                                str2 = strLIZIZ;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new View.OnClickListener() { // from class: X.108o
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    ViewEventTracker.onViewClick(view);
                                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                        LIZ(this, view);
                                    } else {
                                        OperateMonitor.onClick(view, ViewOnClickListenerC192395108o.class.getName());
                                        LIZ(this, view);
                                    }
                                }

                                public static void LIZ(ViewOnClickListenerC192395108o viewOnClickListenerC192395108o, View view) {
                                    String strLIZJ2;
                                    C0CYO c0cyo2;
                                    viewOnClickListenerC192395108o.getClass();
                                    String string = Uri.parse("//pad_cinema_novel").buildUpon().appendQueryParameter("novel_schema", str2).build().toString();
                                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                    C192426109t c192426109t = holderData;
                                    String str3 = c192426109t.LJ.LIZ;
                                    String str4 = c192426109t.LJFF;
                                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(dmtTextView.getContext(), string);
                                    Intrinsics.checkNotNullExpressionValue(smartRouteBuildRoute, "buildRoute(...)");
                                    String simpleName = null;
                                    C0IIG.LIZIZ(str3, str4, string, smartRouteBuildRoute, null);
                                    Object objLIZJ2 = holderData.LIZ.LIZJ();
                                    if (!(objLIZJ2 instanceof C0CYO) || (c0cyo2 = (C0CYO) objLIZJ2) == null || (strLIZJ2 = c0cyo2.LIZJ()) == null) {
                                        strLIZJ2 = "";
                                    }
                                    C192402108v.LJI(strLIZJ2);
                                    try {
                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                            String strLIZ = v2.LIZ();
                                            StringBuilder sb = new StringBuilder();
                                            sb.append(System.currentTimeMillis());
                                            sb.append(",2,");
                                            sb.append(viewOnClickListenerC192395108o.toString());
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
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.cin.vie.PadChannelVajraVH$setData$1$1", "com_ss_android_ugc_aweme_pad_impl_channel_cinema_viewholder_PadChannelVajraVH$setData$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                            });
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(R.layout.__res_0x7f0d2058, parent, function0);
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    this.j = function0;
                    UnitUtils.dp2px(68.0d);
                    this.k = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    this.l = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.suy);
                    this.f3865m = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.su5);
                    this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 541));
                }

                @Override // X.AbstractC19245310Au
                public final void m2(C19244810Ap data, C19245410Av c19245410Av, SectionInteractType interactType) {
                    int i2;
                    ConstraintLayout.LayoutParams layoutParams;
                    C815570VsG c815570VsG;
                    Intrinsics.checkNotNullParameter(data, "data");
                    Intrinsics.checkNotNullParameter(interactType, "interactType");
                    DuxWindowAdaptManager.INSTANCE.getClass();
                    BreakPointClass breakPointClassLJIIIZ = DuxWindowAdaptManager.LJIIIZ();
                    C109A c109aLJ = C192407109a.LJ(breakPointClassLJIIIZ);
                    SmartImageView smartImageView = this.f3865m;
                    if (smartImageView != null) {
                        ViewGroup.LayoutParams layoutParams2 = smartImageView.getLayoutParams();
                        int i3 = c109aLJ.LIZJ;
                        layoutParams2.width = i3;
                        layoutParams2.height = i3;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams2);
                    }
                    DmtTextView dmtTextView = this.l;
                    if (dmtTextView != null) {
                        dmtTextView.setTextSize(c109aLJ.LJFF);
                        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), i2().LIZ));
                    }
                    View view = (View) this.n.getValue();
                    if (view != null) {
                        if (C0UNQ.LIZ[interactType.ordinal()] == 1) {
                            int i4 = C19245610Ax.LIZ;
                            layoutParams = new ConstraintLayout.LayoutParams(this.k, -2);
                        } else {
                            int i5 = DuxWindowAdaptManager.LJI(null).LIZJ - (breakPointClassLJIIIZ.LIZIZ.LIZJ * 2);
                            C109A c109a = C192407109a.LIZIZ;
                            if (c109a != null && (c815570VsG = c109a.LJ) != null) {
                                i2 = c815570VsG.LIZJ;
                            } else {
                                i2 = 0;
                            }
                            int i6 = (i5 - (i2 * 2)) / C192407109a.LIZ;
                            int i7 = C19245610Ax.LIZ;
                            layoutParams = new ConstraintLayout.LayoutParams(i6, -2);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                    }
                }
            };
        } else if (i == ChannelViewHolderType.TYPE_LIVE_COMPANY_HOLDER.getValue()) {
            padChannelLimitedTimeFreeVH = new AbstractC19245310Au(parent, function0) { // from class: X.109I
                public static final int s = UnitUtils.dp2px(16.0d);
                public final Function0<C10BG> j;
                public final Lazy k;
                public final Lazy l;

                /* renamed from: m, reason: collision with root package name */
                public final DmtTextView f3869m;
                public final DmtTextView n;
                public final SmartAvatarImageView o;
                public final DmtTextView p;
                public final Lazy q;
                public final Lazy r;

                @Override // X.AbstractC19245310Au
                public final Function0<C10BG> h2() {
                    return this.j;
                }

                @Override // X.AbstractC19245310Au
                public final void l2(C192426109t holderData) {
                    Room room;
                    String displayMiddle;
                    RoomViewStats viewStats;
                    Intrinsics.checkNotNullParameter(holderData, "holderData");
                    super.l2(holderData);
                    Object objLIZJ = holderData.LIZ.LIZJ();
                    String title = null;
                    if (objLIZJ instanceof Room) {
                        room = (Room) objLIZJ;
                    } else {
                        room = null;
                    }
                    DmtTextView dmtTextView = this.f3869m;
                    if (dmtTextView != null) {
                        if (room != null && (viewStats = room.getViewStats()) != null) {
                            displayMiddle = viewStats.getDisplayMiddle();
                        } else {
                            displayMiddle = null;
                        }
                        String strValueOf = String.valueOf(displayMiddle);
                        if (!StringsKt__StringsKt.contains$default((CharSequence) strValueOf, (CharSequence) "看过", false, 2, (Object) null)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(strValueOf);
                            sb.append("人观看中");
                            strValueOf = StringBuilderCache.release(sb);
                        }
                        dmtTextView.setText(strValueOf);
                    }
                    DmtTextView dmtTextView2 = this.n;
                    if (dmtTextView2 != null) {
                        if (room != null) {
                            title = room.getTitle();
                        }
                        dmtTextView2.setText(title);
                        DuxWindowAdaptManager.INSTANCE.getClass();
                        dmtTextView2.setTextSize(C192407109a.LIZ(DuxWindowAdaptManager.LJIIIZ()).LIZ);
                    }
                    ((View) this.q.getValue()).setVisibility(0);
                    ((View) this.r.getValue()).setVisibility(0);
                    Pair pairLIZJ = PadChannelToolUtils.LIZJ(holderData.LIZ);
                    if (pairLIZJ != null) {
                        SmartAvatarImageView smartAvatarImageView = this.o;
                        if (smartAvatarImageView != null) {
                            smartAvatarImageView.setVisibility(0);
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(pairLIZJ.getFirst());
                            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.RGB_565);
                            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                            builderNewBuilder.cornersRadius(s);
                            lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
                            lightenImageRequestBuilderLoad.intoImageView(smartAvatarImageView);
                            lightenImageRequestBuilderLoad.display();
                        }
                        DmtTextView dmtTextView3 = this.p;
                        if (dmtTextView3 != null) {
                            String str2 = (String) pairLIZJ.getSecond();
                            if (str2 == null) {
                                str2 = "";
                            }
                            dmtTextView3.setText(str2);
                            CharSequence text = dmtTextView3.getText();
                            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                            if (text.length() > 0) {
                                dmtTextView3.setVisibility(0);
                            }
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(R.layout.__res_0x7f0d204d, parent, function0);
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    this.j = function0;
                    this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 479));
                    this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 480));
                    this.f3869m = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.sve);
                    this.n = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.svb);
                    this.o = (SmartAvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.su7);
                    this.p = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.su9);
                    this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 481));
                    this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 478));
                }

                @Override // X.AbstractC19245310Au
                public final void m2(C19244810Ap data, C19245410Av c19245410Av, SectionInteractType interactType) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    Intrinsics.checkNotNullParameter(interactType, "interactType");
                    DuxWindowAdaptManager.INSTANCE.getClass();
                    BreakPointClass breakPointClassLJIIIZ = DuxWindowAdaptManager.LJIIIZ();
                    C1758760vl9 c1758760vl9LIZ = C192407109a.LIZ(breakPointClassLJIIIZ);
                    float fLJFF = DuxWindowAdaptManager.LJFF(null);
                    int i2 = c1758760vl9LIZ.LIZIZ;
                    int i3 = (((int) fLJFF) * i2) + ((i2 - 1) * breakPointClassLJIIIZ.LIZIZ.LIZIZ);
                    int i4 = (int) (i3 * 1.5f);
                    View view = (View) this.k.getValue();
                    if (view != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ConstraintLayout.LayoutParams(i3, i4));
                    }
                    View view2 = (View) this.l.getValue();
                    if (view2 != null) {
                        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                        layoutParams.width = i3;
                        layoutParams.height = -2;
                    }
                }
            };
        } else if (i == ChannelViewHolderType.TYPE_HISTORY.getValue()) {
            padChannelLimitedTimeFreeVH = new AbstractC19245310Au(parent, function0) { // from class: X.109D
                public final Function0<C10BG> j;
                public final Lazy k;
                public final Lazy l;

                /* renamed from: m, reason: collision with root package name */
                public final Lazy f3866m;
                public final Lazy n;
                public final DmtTextView o;
                public final DmtTextView p;
                public final Lazy q;

                @Override // X.AbstractC19245310Au
                public final Function0<C10BG> h2() {
                    return this.j;
                }

                @Override // X.AbstractC19245310Au
                public final void l2(C192426109t holderData) {
                    Intrinsics.checkNotNullParameter(holderData, "holderData");
                    super.l2(holderData);
                    DmtTextView dmtTextView = this.o;
                    if (dmtTextView != null) {
                        int i2 = C19245610Ax.LIZ;
                        dmtTextView.setText(C19245610Ax.LJ(holderData.LIZ, 0, holderData.LIZLLL));
                        DuxWindowAdaptManager.INSTANCE.getClass();
                        dmtTextView.setTextSize(C192407109a.LIZIZ(DuxWindowAdaptManager.LJIIIZ()).LIZ);
                        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), i2().LIZ));
                    }
                    DmtTextView dmtTextView2 = this.p;
                    if (dmtTextView2 != null) {
                        PadChannelSectionType padChannelSectionType = holderData.LIZLLL;
                        if (padChannelSectionType == PadChannelSectionType.HISTORY) {
                            int i3 = C19245610Ax.LIZ;
                            dmtTextView2.setText(C19245610Ax.LJ(holderData.LIZ, 3, padChannelSectionType));
                        } else {
                            int i4 = C19245610Ax.LIZ;
                            String strLJ = C19245610Ax.LJ(holderData.LIZ, 1, padChannelSectionType);
                            if (StringUtilsKt.isNonNullOrEmpty(strLJ)) {
                                dmtTextView2.setText(strLJ);
                            } else {
                                dmtTextView2.setVisibility(4);
                            }
                        }
                        dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), i2().LIZIZ));
                    }
                    DmtTextView dmtTextView3 = (DmtTextView) this.q.getValue();
                    if (dmtTextView3 != null) {
                        int i5 = C19245610Ax.LIZ;
                        dmtTextView3.setText(C19245610Ax.LJ(holderData.LIZ, 4, holderData.LIZLLL));
                        CharSequence text = dmtTextView3.getText();
                        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                        if (text.length() > 0) {
                            dmtTextView3.setVisibility(0);
                        }
                    }
                    View view = (View) this.l.getValue();
                    if (view != null) {
                        C552300Leb.LIZLLL(view, UnitUtils.dp2px(50.0d));
                    }
                    View view2 = (View) this.k.getValue();
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(R.layout.__res_0x7f0d2050, parent, function0);
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    this.j = function0;
                    this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 473));
                    this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 471));
                    this.f3866m = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 474));
                    this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 472));
                    this.o = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.sve);
                    this.p = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.svb);
                    this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 475));
                }

                @Override // X.AbstractC19245310Au
                public final void m2(C19244810Ap data, C19245410Av c19245410Av, SectionInteractType interactType) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    Intrinsics.checkNotNullParameter(interactType, "interactType");
                    DuxWindowAdaptManager.INSTANCE.getClass();
                    BreakPointClass breakPointClassLJIIIZ = DuxWindowAdaptManager.LJIIIZ();
                    C1758760vl9 c1758760vl9LIZIZ = C192407109a.LIZIZ(breakPointClassLJIIIZ);
                    float fLJFF = DuxWindowAdaptManager.LJFF(null);
                    int i2 = c1758760vl9LIZIZ.LIZIZ;
                    int i3 = (((int) fLJFF) * i2) + ((i2 - 1) * breakPointClassLJIIIZ.LIZIZ.LIZIZ);
                    int i4 = (int) (i3 * 0.5625f);
                    View view = (View) this.f3866m.getValue();
                    if (view != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ConstraintLayout.LayoutParams(i3, i4));
                    }
                    View view2 = (View) this.n.getValue();
                    if (view2 != null) {
                        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                        layoutParams.width = i3;
                        layoutParams.height = -2;
                    }
                }
            };
        } else if (i == ChannelViewHolderType.TYPE_NEW_YEAR_SHOW_HOLDER.getValue()) {
            padChannelLimitedTimeFreeVH = new PadChannelNewYearShowVH(parent, function0);
        } else if (i == ChannelViewHolderType.TYPE_LIMITED_TIME_FREE_HOLDER.getValue()) {
            padChannelLimitedTimeFreeVH = new PadChannelLimitedTimeFreeVH(parent, function0);
        } else if (i == ChannelViewHolderType.TYPE_GRID_THREE_COLUMN_HOLDER.getValue()) {
            padChannelLimitedTimeFreeVH = new C109F(parent, function0) { // from class: X.109P

                /* renamed from: m, reason: collision with root package name */
                public final Function0<C10BG> f3872m;

                @Override // X.AbstractC19245310Au
                public final Function0<C10BG> h2() {
                    return this.f3872m;
                }

                @Override // X.C109F
                public final float o2() {
                    return 0.5625f;
                }

                @Override // X.C109F
                public final C109M p2(BreakPointClass windowSizeClass) {
                    Intrinsics.checkNotNullParameter(windowSizeClass, "windowSizeClass");
                    return C192408109b.LIZ(windowSizeClass);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(R.layout.__res_0x7f0d205d, parent, function0);
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    this.f3872m = function0;
                }
            };
        } else if (i == ChannelViewHolderType.TYPE_GRID_FOUR_COLUMN_HOLDER.getValue()) {
            padChannelLimitedTimeFreeVH = new C109F(parent, function0) { // from class: X.109N

                /* renamed from: m, reason: collision with root package name */
                public final Function0<C10BG> f3871m;

                @Override // X.AbstractC19245310Au
                public final Function0<C10BG> h2() {
                    return this.f3871m;
                }

                @Override // X.C109F
                public final float o2() {
                    return 1.0f;
                }

                @Override // X.C109F
                public final C109M p2(BreakPointClass windowSizeClass) {
                    Intrinsics.checkNotNullParameter(windowSizeClass, "windowSizeClass");
                    return C109Z.LIZ(windowSizeClass);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(R.layout.__res_0x7f0d205d, parent, function0);
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    this.f3871m = function0;
                }
            };
        } else if (i == ChannelViewHolderType.TYPE_GRID_MINI_GAME_HOLDER.getValue()) {
            padChannelLimitedTimeFreeVH = new AbstractC19245310Au(parent, function0) { // from class: X.1093
                public final Function0<C10BG> j;

                @Override // X.AbstractC19245310Au
                public final Function0<C10BG> h2() {
                    return this.j;
                }

                @Override // X.AbstractC19245310Au
                public final void l2(C192426109t holderData) {
                    Intrinsics.checkNotNullParameter(holderData, "holderData");
                    super.l2(holderData);
                    View view = this.itemView;
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sv5);
                    if (textView != null) {
                        int i2 = C19245610Ax.LIZ;
                        textView.setText(C19245610Ax.LJ(holderData.LIZ, 0, holderData.LIZLLL));
                    }
                    TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sv6);
                    if (textView2 != null) {
                        int i3 = C19245610Ax.LIZ;
                        String strLJ = C19245610Ax.LJ(holderData.LIZ, 1, holderData.LIZLLL);
                        if (StringUtilsKt.isNonNullOrEmpty(strLJ)) {
                            textView2.setText(strLJ);
                        } else {
                            textView2.setVisibility(4);
                        }
                    }
                    TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sv0);
                    if (textView3 != null) {
                        int i4 = C19245610Ax.LIZ;
                        textView3.setText(C19245610Ax.LJ(holderData.LIZ, 9, holderData.LIZLLL));
                        CharSequence text = textView3.getText();
                        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                        if (text.length() > 0) {
                            textView3.setVisibility(0);
                        }
                    }
                    TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sv2);
                    if (textView4 != null) {
                        int i5 = C19245610Ax.LIZ;
                        textView4.setText(C19245610Ax.LJ(holderData.LIZ, 10, holderData.LIZLLL));
                        CharSequence text2 = textView4.getText();
                        Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
                        if (text2.length() > 0) {
                            textView4.setVisibility(0);
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(R.layout.__res_0x7f0d205f, parent, function0);
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    this.j = function0;
                }

                @Override // X.AbstractC19245310Au
                public final void m2(C19244810Ap data, C19245410Av c19245410Av, SectionInteractType interactType) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    Intrinsics.checkNotNullParameter(interactType, "interactType");
                    DuxWindowAdaptManager.INSTANCE.getClass();
                    BreakPointClass breakPointClassLJIIIZ = DuxWindowAdaptManager.LJIIIZ();
                    C1758740vl7 c1758740vl7LIZ = C192409109c.LIZ(breakPointClassLJIIIZ);
                    float fLJFF = DuxWindowAdaptManager.LJFF(null);
                    int i2 = c1758740vl7LIZ.LIZIZ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.sv4), new ConstraintLayout.LayoutParams((((int) fLJFF) * i2) + ((i2 - 1) * breakPointClassLJIIIZ.LIZIZ.LIZIZ), -2));
                }
            };
        } else if (i == ChannelViewHolderType.TYPE_GRID_NORMAL_HOLDER.getValue()) {
            padChannelLimitedTimeFreeVH = new AbstractC19245310Au(parent, function0) { // from class: X.109H
                public final Function0<C10BG> j;
                public final Lazy k;
                public DmtTextView l;

                /* renamed from: m, reason: collision with root package name */
                public DmtTextView f3867m;
                public SmartAvatarImageView n;
                public DmtTextView o;
                public ConstraintLayout p;
                public DmtTextView q;
                public AppCompatImageView r;
                public DuxTagNew s;

                /* renamed from: t, reason: collision with root package name */
                public DuxTagNew f3868t;
                public DuxImageView u;
                public ConstraintLayout v;
                public ConstraintLayout w;
                public volatile boolean x;

                @Override // X.AbstractC19245310Au
                public final Function0<C10BG> h2() {
                    return this.j;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC19245310Au
                public final void l2(C192426109t holderData) {
                    int iIntValue;
                    Integer numLJFF;
                    Intrinsics.checkNotNullParameter(holderData, "holderData");
                    if (!this.x) {
                        View view = this.itemView;
                        this.l = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sv5);
                        this.f3867m = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sv6);
                        this.n = (SmartAvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sv7);
                        this.o = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sv1);
                        this.p = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.svx);
                        this.q = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.svz);
                        this.r = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.svy);
                        this.s = (DuxTagNew) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.swe);
                        this.u = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.swc);
                        this.v = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sv3);
                        this.w = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sv4);
                        this.f3868t = (DuxTagNew) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.swd);
                        this.x = true;
                    }
                    super.l2(holderData);
                    DmtTextView dmtTextView = this.l;
                    if (dmtTextView != null) {
                        int i2 = C19245610Ax.LIZ;
                        dmtTextView.setText(C19245610Ax.LJ(holderData.LIZ, 0, holderData.LIZLLL));
                        C109V c109vLIZLLL = holderData.LIZ.LIZLLL();
                        if (c109vLIZLLL != null && (numLJFF = c109vLIZLLL.LJFF()) != null) {
                            iIntValue = numLJFF.intValue();
                        } else {
                            iIntValue = 1;
                        }
                        dmtTextView.setMaxLines(iIntValue);
                        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), i2().LIZ));
                    }
                    Object objLIZJ = holderData.LIZ.LIZJ();
                    DmtTextView dmtTextView2 = this.f3867m;
                    if (dmtTextView2 != null) {
                        PadChannelSectionType padChannelSectionType = holderData.LIZLLL;
                        if (padChannelSectionType == PadChannelSectionType.HISTORY) {
                            int i3 = C19245610Ax.LIZ;
                            String strLJ = C19245610Ax.LJ(holderData.LIZ, 3, padChannelSectionType);
                            if (StringUtilsKt.isNonNullOrEmpty(strLJ)) {
                                dmtTextView2.setText(strLJ);
                            } else {
                                ViewExtensionsKt.makeGone(dmtTextView2);
                            }
                        } else {
                            int i4 = C19245610Ax.LIZ;
                            String strLJ2 = C19245610Ax.LJ(holderData.LIZ, 1, padChannelSectionType);
                            if (StringUtilsKt.isNonNullOrEmpty(strLJ2)) {
                                dmtTextView2.setText(strLJ2);
                            } else {
                                ViewExtensionsKt.makeGone(dmtTextView2);
                            }
                        }
                        dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), i2().LIZIZ));
                    }
                    SmartAvatarImageView smartAvatarImageView = this.n;
                    if (smartAvatarImageView != null) {
                        Pair pairLIZJ = PadChannelToolUtils.LIZJ(holderData.LIZ);
                        if (pairLIZJ == null) {
                            ViewExtensionsKt.makeGone(smartAvatarImageView);
                        } else {
                            ViewExtensionsKt.LJIIIIZZ(smartAvatarImageView);
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(pairLIZJ.getFirst());
                            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.RGB_565);
                            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                            builderNewBuilder.cornersRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
                            lightenImageRequestBuilderLoad.intoImageView(smartAvatarImageView);
                            lightenImageRequestBuilderLoad.display();
                        }
                    }
                    DmtTextView dmtTextView3 = this.o;
                    if (dmtTextView3 != null) {
                        int i5 = C19245610Ax.LIZ;
                        dmtTextView3.setText(C19245610Ax.LJ(holderData.LIZ, 4, holderData.LIZLLL));
                        CharSequence text = dmtTextView3.getText();
                        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                        if (text.length() > 0) {
                            ViewExtensionsKt.LJIIIIZZ(dmtTextView3);
                        } else {
                            ViewExtensionsKt.makeGone(dmtTextView3);
                        }
                    }
                    ConstraintLayout constraintLayout = this.p;
                    if (constraintLayout != null) {
                        int i6 = C19245610Ax.LIZ;
                        String strLJ3 = C19245610Ax.LJ(holderData.LIZ, 5, holderData.LIZLLL);
                        if (strLJ3.length() > 0) {
                            ViewExtensionsKt.LJIIIIZZ(constraintLayout);
                            DmtTextView dmtTextView4 = this.q;
                            if (dmtTextView4 != null) {
                                dmtTextView4.setText(strLJ3);
                            }
                            AppCompatImageView appCompatImageView = this.r;
                            if (appCompatImageView != null) {
                                if (holderData.LIZ.LJII() == PadChannelCardDataType.AWEME.getValue()) {
                                    appCompatImageView.setImageResource(R.drawable.__res_0x7f082d00);
                                } else {
                                    appCompatImageView.setImageResource(R.drawable.__res_0x7f082e2e);
                                }
                            }
                        } else {
                            ViewExtensionsKt.makeGone(constraintLayout);
                        }
                    }
                    DuxTagNew duxTagNew = this.f3868t;
                    if (duxTagNew != null && holderData.LIZLLL == PadChannelSectionType.HISTORY) {
                        if (objLIZJ instanceof C831120WcF) {
                            C10CE c10ce = C10CE.LIZ;
                            int iLJFF = ((C831120WcF) objLIZJ).LJFF();
                            c10ce.getClass();
                            C10CE.LIZ(duxTagNew, iLJFF);
                        } else if (objLIZJ instanceof C1315710kEY) {
                            C10CE.LIZ.getClass();
                            C10CE.LIZ(duxTagNew, 3);
                        }
                    }
                    DuxTagNew duxTagNew2 = this.s;
                    if (duxTagNew2 != null) {
                        C10CE c10ce2 = C10CE.LIZ;
                        C19244810Ap c19244810Ap = holderData.LIZ;
                        c10ce2.getClass();
                        C10CE.LIZIZ(duxTagNew2, (PadChannelCardTagType) C10CE.LJFF(c19244810Ap).getFirst());
                    }
                    DuxImageView duxImageView = this.u;
                    if (duxImageView != null) {
                        if (!PadChannelToolUtils.LJFF(holderData.LIZ)) {
                            ViewExtensionsKt.makeGone(duxImageView);
                            return;
                        }
                        ViewExtensionsKt.expandTouchArea(duxImageView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        C19244810Ap c19244810Ap2 = (C19244810Ap) this.a;
                        C192424109r c192424109r = this.g;
                        PadVideoCollectRepository padVideoCollectRepository = (PadVideoCollectRepository) this.k.getValue();
                        C192424109r c192424109r2 = this.g;
                        PadChannelToolUtils.LJI(duxImageView, holderData, c19244810Ap2, c192424109r, padVideoCollectRepository, C10CL.LIZ(c192424109r2.LJ, c192424109r2.LJFF), duxImageView);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(R.layout.__res_0x7f0d205d, parent, function0);
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    this.j = function0;
                    this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 470));
                }

                @Override // X.AbstractC19245310Au
                public final void m2(C19244810Ap data, C19245410Av c19245410Av, SectionInteractType interactType) {
                    int iIntValue;
                    int iIntValue2;
                    float fFloatValue;
                    int i2;
                    ConstraintLayout.LayoutParams layoutParams;
                    Intrinsics.checkNotNullParameter(data, "data");
                    Intrinsics.checkNotNullParameter(interactType, "interactType");
                    DuxWindowAdaptManager.INSTANCE.getClass();
                    BreakPointClass breakPointClassLJIIIZ = DuxWindowAdaptManager.LJIIIZ();
                    float fLJFF = DuxWindowAdaptManager.LJFF(null);
                    C109V c109vLIZLLL = data.LIZLLL();
                    if (c109vLIZLLL != null) {
                        Integer numLIZ = c109vLIZLLL.LIZ();
                        if (numLIZ != null) {
                            iIntValue = numLIZ.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        float f = iIntValue * fLJFF;
                        Integer numLIZ2 = c109vLIZLLL.LIZ();
                        if (numLIZ2 != null) {
                            iIntValue2 = numLIZ2.intValue();
                        } else {
                            iIntValue2 = 1;
                        }
                        float f2 = f + ((iIntValue2 - 1) * breakPointClassLJIIIZ.LIZIZ.LIZIZ);
                        Float fLIZJ = c109vLIZLLL.LIZJ();
                        if (fLIZJ != null) {
                            fFloatValue = fLIZJ.floatValue();
                        } else {
                            fFloatValue = 0.0f;
                        }
                        float f3 = fFloatValue * f2;
                        if (f2 > 0.0f && f3 > 0.0f) {
                            ConstraintLayout constraintLayout = this.v;
                            if (constraintLayout != null) {
                                if ((!(data.LIZJ() instanceof C831120WcF) || ((C831120WcF) data.LIZJ()).LJFF() != 2) && !(data.LIZJ() instanceof C1315710kEY)) {
                                    layoutParams = new ConstraintLayout.LayoutParams((int) f2, (int) f3);
                                } else {
                                    int i3 = (int) f3;
                                    layoutParams = new ConstraintLayout.LayoutParams(i3, i3);
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, layoutParams);
                            }
                            ConstraintLayout constraintLayout2 = this.w;
                            if (constraintLayout2 != null) {
                                if ((!(data.LIZJ() instanceof C831120WcF) || ((C831120WcF) data.LIZJ()).LJFF() != 2) && !(data.LIZJ() instanceof C1315710kEY)) {
                                    i2 = (int) f2;
                                } else {
                                    i2 = (int) f3;
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout2, new ConstraintLayout.LayoutParams(i2, -2));
                            }
                        }
                        Float fLIZLLL = c109vLIZLLL.LIZLLL();
                        if (fLIZLLL != null) {
                            float fFloatValue2 = fLIZLLL.floatValue();
                            DmtTextView dmtTextView = this.l;
                            if (dmtTextView != null) {
                                dmtTextView.setTextSize(fFloatValue2);
                            }
                        }
                        Float fLJ = c109vLIZLLL.LJ();
                        if (fLJ != null) {
                            float fFloatValue3 = fLJ.floatValue();
                            DmtTextView dmtTextView2 = this.f3867m;
                            if (dmtTextView2 != null) {
                                dmtTextView2.setTextSize(fFloatValue3);
                            }
                        }
                    }
                }
            };
        } else if (i == ChannelViewHolderType.TYPE_SIMPLE_FIXED_SIZE_HOLDER.getValue()) {
            padChannelLimitedTimeFreeVH = new AbstractC19245310Au(parent, function0) { // from class: X.10Br
                public final Function0<C10BG> j;
                public final Pair<Integer, Integer> k;
                public DuxTextView l;

                /* renamed from: m, reason: collision with root package name */
                public DuxTextView f3883m;
                public DuxTextView n;
                public DuxTextView o;
                public RadiusConstraintLayout p;
                public volatile boolean q;

                @Override // X.AbstractC19245310Au
                public final Function0<C10BG> h2() {
                    return this.j;
                }

                @Override // X.AbstractC19245310Au
                public final void l2(C192426109t holderData) {
                    C19247710Bs c19247710BsLIZIZ;
                    C19247710Bs c19247710BsLIZJ;
                    Intrinsics.checkNotNullParameter(holderData, "holderData");
                    if (!this.q) {
                        View view = this.itemView;
                        this.l = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.su_);
                        this.f3883m = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0y__res_0x7f0aaf74);
                        this.n = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._00l_res_0x7f0aafa9);
                        this.o = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b_f);
                        this.p = (RadiusConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.su6);
                        this.q = true;
                    }
                    super.l2(holderData);
                    DuxTextView duxTextView = this.l;
                    if (duxTextView != null) {
                        int i2 = C19245610Ax.LIZ;
                        duxTextView.setText(C19245610Ax.LJ(holderData.LIZ, 0, holderData.LIZLLL));
                    }
                    C19247810Bt c19247810BtLJI = holderData.LIZ.LJI();
                    DuxTextView duxTextView2 = this.f3883m;
                    C19247710Bs c19247710BsLIZ = null;
                    if (c19247810BtLJI != null) {
                        c19247710BsLIZIZ = c19247810BtLJI.LIZIZ();
                    } else {
                        c19247710BsLIZIZ = null;
                    }
                    o2(duxTextView2, c19247710BsLIZIZ);
                    DuxTextView duxTextView3 = this.n;
                    if (c19247810BtLJI != null) {
                        c19247710BsLIZJ = c19247810BtLJI.LIZJ();
                    } else {
                        c19247710BsLIZJ = null;
                    }
                    o2(duxTextView3, c19247710BsLIZJ);
                    DuxTextView duxTextView4 = this.o;
                    if (c19247810BtLJI != null) {
                        c19247710BsLIZ = c19247810BtLJI.LIZ();
                    }
                    o2(duxTextView4, c19247710BsLIZ);
                    Pair<Integer, Integer> pair = this.k;
                    if (pair != null) {
                        RadiusConstraintLayout radiusConstraintLayout = this.p;
                        if (radiusConstraintLayout != null) {
                            ViewGroup.LayoutParams layoutParams = radiusConstraintLayout.getLayoutParams();
                            layoutParams.width = pair.getFirst().intValue();
                            layoutParams.height = pair.getSecond().intValue();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(radiusConstraintLayout, layoutParams);
                        }
                        DuxTextView duxTextView5 = this.l;
                        if (duxTextView5 != null) {
                            ViewGroup.LayoutParams layoutParams2 = duxTextView5.getLayoutParams();
                            layoutParams2.width = pair.getFirst().intValue();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView5, layoutParams2);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.itemView, new ConstraintLayout.LayoutParams(-2, -2));
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(R.layout.__res_0x7f0d20f2, parent, function0);
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    this.j = function0;
                    this.k = null;
                }

                public static void o2(DuxTextView duxTextView, C19247710Bs c19247710Bs) {
                    if (duxTextView != null) {
                        if (c19247710Bs != null) {
                            if (LoaderUtil.INSTANCE.isNotNullOrEmpty(c19247710Bs.LIZIZ())) {
                                duxTextView.setText(c19247710Bs.LIZIZ());
                                ViewExtensionsKt.LJIIIIZZ(duxTextView);
                            }
                            String strLIZJ = c19247710Bs.LIZJ();
                            if (strLIZJ != null) {
                                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZJ));
                            }
                            String strLIZ = c19247710Bs.LIZ();
                            if (strLIZ != null) {
                                GradientDrawable gradientDrawable = new GradientDrawable();
                                gradientDrawable.setShape(0);
                                gradientDrawable.setCornerRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                gradientDrawable.setColor(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZ)));
                                duxTextView.setBackground(gradientDrawable);
                                return;
                            }
                            return;
                        }
                        ViewExtensionsKt.makeGone(duxTextView);
                    }
                }

                @Override // X.AbstractC19245310Au
                public final void m2(C19244810Ap data, C19245410Av c19245410Av, SectionInteractType interactType) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    Intrinsics.checkNotNullParameter(interactType, "interactType");
                    super.m2(data, c19245410Av, interactType);
                }
            };
        } else {
            padChannelLimitedTimeFreeVH = new AbstractC19245310Au(parent, function0) { // from class: X.10Az
                public final Function0<C10BG> j;

                @Override // X.AbstractC19245310Au
                public final Function0<C10BG> h2() {
                    return this.j;
                }

                @Override // X.AbstractC19245310Au
                public final void l2(C192426109t holderData) {
                    Intrinsics.checkNotNullParameter(holderData, "holderData");
                    C109X.LIZ("NoMatchVH", "暂不支持的卡片,请更新应用");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(R.layout.__res_0x7f0d2052, parent, function0);
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    this.j = function0;
                    ChannelViewHolderType.TYPE_NO_MATCH.getValue();
                }
            };
        }
        if (PadCinemaExperiment.LIZ()) {
            padChannelLimitedTimeFreeVH.h = c09h8;
        }
        return padChannelLimitedTimeFreeVH;
    }
}
