package X;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.AuthorReputation;
import com.bytedance.android.live.base.model.user.EcomInfo;
import com.bytedance.android.live.base.model.user.HeartDiamondInfo;
import com.bytedance.android.live.base.model.user.HonorWallUi;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileText;
import com.bytedance.android.live.base.model.user.ShopHeaderIcon;
import com.bytedance.android.live.base.model.user.ShopHeaderInfo;
import com.bytedance.android.live.base.model.user.WindowHeaderInfo;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ImageLoadListener;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.profile.monitor.DataType;
import com.bytedance.android.live.profile.monitor.ProfileMonitor;
import com.bytedance.android.live.profile.p008enum.TrackArea;
import com.bytedance.android.live.profile.ui.base.ComponentType;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0aog, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C953710aog implements InterfaceC955240ar9 {
    public static final /* synthetic */ int LJIL = 0;
    public final InterfaceC953360ao7 LIZ;
    public final InterfaceC953690aoe LIZIZ;
    public final Fragment LIZJ;
    public final View LIZLLL;
    public TextView LJ;
    public TextView LJFF;
    public TextView LJI;
    public View LJII;
    public LinearLayout LJIIIIZZ;
    public LinearLayout LJIIIZ;
    public ConstraintLayout LJIIJ;
    public ConstraintLayout LJIIJJI;
    public HSImageView LJIIL;
    public final AtomicBoolean LJIILIIL;
    public final AtomicBoolean LJIILJJIL;
    public final AtomicBoolean LJIILL;
    public int LJIILLIIL;
    public int LJIIZILJ;
    public int LJIJ;
    public int LJIJI;
    public final Boolean LJIJJ;
    public final long LJIJJLI;

    @Override // X.InterfaceC955240ar9
    public final boolean LIZIZ() {
        return true;
    }

    @Override // X.InterfaceC955240ar9
    public final void LJ(InterfaceC954800aqR interfaceC954800aqR) {
    }

    @Override // X.InterfaceC955240ar9
    public final void LJII(Object obj) {
    }

    @Override // X.InterfaceC955240ar9
    public final ComponentType getComponentType() {
        return ComponentType.ShopComponent.INSTANCE;
    }

    @Override // X.InterfaceC955240ar9
    public final void LIZJ() {
        ViewGroup viewGroup;
        View view = this.LIZ.LIZLLL().getView();
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.LIZLLL);
        }
        View view2 = this.LIZLLL;
        if (view2 != null) {
            UtilityKotlinExtentionsKt.removeFromParent(view2);
        }
    }

    public final void LJIIJJI() {
        ConstraintLayout constraintLayout;
        if (!Intrinsics.areEqual(this.LJIJJ, Boolean.FALSE) && this.LJFF != null && this.LJI != null && this.LJIILL.get() && this.LJIILJJIL.get() && (constraintLayout = this.LJIIJJI) != null) {
            TimonTransmit.android_view_View_post(constraintLayout, new Runnable() { // from class: X.0aoj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    float width;
                    ConstraintLayout constraintLayout2 = this.a.LJIIJJI;
                    if (constraintLayout2 != null) {
                        width = constraintLayout2.getWidth();
                    } else {
                        width = 0.0f;
                    }
                    float fLJIIIZ = this.a.LJIIIZ(3);
                    if (fLJIIIZ > width) {
                        TextView textView = this.a.LJI;
                        if (textView != null) {
                            textView.setVisibility(8);
                        }
                        View view = this.a.LJII;
                        if (view != null) {
                            view.setVisibility(8);
                        }
                        fLJIIIZ = this.a.LJIIIZ(1);
                    }
                    if (fLJIIIZ > width) {
                        HSImageView hSImageView = this.a.LJIIL;
                        if (hSImageView != null) {
                            hSImageView.setVisibility(8);
                        }
                        TextView textView2 = this.a.LJFF;
                        if (textView2 != null) {
                            textView2.setVisibility(8);
                        }
                    }
                }
            });
        }
    }

    public final void LJIIL() {
        HSImageView hSImageView;
        TextView textView;
        CharSequence text;
        CharSequence text2;
        TextView textView2 = this.LJFF;
        if (((textView2 != null && (text2 = textView2.getText()) != null && text2.length() > 0) || ((hSImageView = this.LJIIL) != null && hSImageView.getVisibility() == 0)) && (textView = this.LJI) != null && (text = textView.getText()) != null && text.length() > 0) {
            View view = this.LJII;
            if (view != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        View view2 = this.LJII;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }

    public final void LJIIJ() {
        C954840aqV c954840aqVLIZIZ;
        NewProfileUser newProfileUserI;
        EcomInfo ecomInfo;
        ShopHeaderInfo shopHeaderInfo;
        final List<ShopHeaderIcon> shopHeaderIconList;
        ConstraintLayout constraintLayout;
        if (!Intrinsics.areEqual(this.LJIJJ, Boolean.FALSE) && this.LJ != null && this.LJIIIZ != null && (c954840aqVLIZIZ = this.LIZ.LIZIZ()) != null && (newProfileUserI = c954840aqVLIZIZ.I()) != null && (ecomInfo = newProfileUserI.getEcomInfo()) != null && (shopHeaderInfo = ecomInfo.getShopHeaderInfo()) != null && (shopHeaderIconList = shopHeaderInfo.getShopHeaderIconList()) != null && this.LJIILL.get() && this.LJIILIIL.get() && (constraintLayout = this.LJIIJ) != null) {
            TimonTransmit.android_view_View_post(constraintLayout, new Runnable() { // from class: X.0aoh
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    float width;
                    ConstraintLayout constraintLayout2 = this.a.LJIIJ;
                    if (constraintLayout2 != null) {
                        width = constraintLayout2.getWidth();
                    } else {
                        width = 0.0f;
                    }
                    TextView textView = this.a.LJ;
                    Intrinsics.checkNotNull(textView);
                    float fLIZ = C953710aog.LIZ(textView);
                    C953710aog c953710aog = this.a;
                    List<ShopHeaderIcon> list = shopHeaderIconList;
                    int size = list.size();
                    c953710aog.getClass();
                    float fLJI = fLIZ + C953710aog.LJI(size, list);
                    int i = this.a.LJIILLIIL;
                    for (int i2 = 0; i2 < i && fLJI > width; i2++) {
                        LinearLayout linearLayout = this.a.LJIIIZ;
                        if (linearLayout != null) {
                            Intrinsics.checkNotNull(linearLayout);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(linearLayout, linearLayout.getChildCount() - 1);
                        }
                        TextView textView2 = this.a.LJ;
                        Intrinsics.checkNotNull(textView2);
                        float fLIZ2 = C953710aog.LIZ(textView2);
                        C953710aog c953710aog2 = this.a;
                        List<ShopHeaderIcon> list2 = shopHeaderIconList;
                        int size2 = (list2.size() - i2) - 1;
                        c953710aog2.getClass();
                        fLJI = fLIZ2 + C953710aog.LJI(size2, list2);
                    }
                }
            });
        }
    }

    public static float LIZ(TextView textView) {
        return textView.getPaint().measureText(textView.getText().toString());
    }

    @Override // X.InterfaceC955240ar9
    public final void LJFF(NewProfileUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        EcomInfo ecomInfo = user.ecomInfo;
        if (ecomInfo != null) {
            this.LIZ.LIZ().pl1(ecomInfo.getEcomType(), "live_personal_button");
        }
        this.LIZ.LIZIZ().bi(TrackArea.BottomOperatingArea, "shop");
    }

    public final float LJIIIZ(int i) {
        boolean zHasXzg;
        NewProfileUser newProfileUserI;
        EcomInfo ecomInfo;
        ShopHeaderInfo shopHeaderInfo;
        HeartDiamondInfo heartDiamondInfo;
        IImageModel heartDiamondIcon;
        NewProfileUser newProfileUserI2;
        EcomInfo ecomInfo2;
        C954840aqV c954840aqVLIZIZ = this.LIZ.LIZIZ();
        if (c954840aqVLIZIZ != null && (newProfileUserI2 = c954840aqVLIZIZ.I()) != null && (ecomInfo2 = newProfileUserI2.getEcomInfo()) != null) {
            zHasXzg = ecomInfo2.hasXzg();
        } else {
            zHasXzg = false;
        }
        TextView textView = this.LJFF;
        Intrinsics.checkNotNull(textView);
        float fLIZ = LIZ(textView);
        if (zHasXzg) {
            C954840aqV c954840aqVLIZIZ2 = this.LIZ.LIZIZ();
            if (c954840aqVLIZIZ2 != null && (newProfileUserI = c954840aqVLIZIZ2.I()) != null && (ecomInfo = newProfileUserI.getEcomInfo()) != null && (shopHeaderInfo = ecomInfo.getShopHeaderInfo()) != null && (heartDiamondInfo = shopHeaderInfo.getHeartDiamondInfo()) != null && (heartDiamondIcon = heartDiamondInfo.getHeartDiamondIcon()) != null) {
                fLIZ = heartDiamondIcon.getWidth();
            } else {
                fLIZ = 0.0f;
            }
        }
        if (i != 1) {
            if (i != 2) {
                return 0.0f;
            }
            TextView textView2 = this.LJI;
            Intrinsics.checkNotNull(textView2);
            return fLIZ + LIZ(textView2);
        }
        return fLIZ;
    }

    public C953710aog(InterfaceC953360ao7 hostBehavior) {
        View viewInflate;
        TextView textView;
        HSImageView hSImageView;
        TextView textView2;
        TextView textView3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        ConstraintLayout constraintLayout;
        View view;
        ViewStub viewStub;
        Intrinsics.checkNotNullParameter(hostBehavior, "hostBehavior");
        this.LIZ = hostBehavior;
        this.LIZIZ = hostBehavior.LIZ();
        this.LIZJ = hostBehavior.LIZLLL();
        this.LJIILIIL = new AtomicBoolean(false);
        this.LJIILJJIL = new AtomicBoolean(false);
        this.LJIILL = new AtomicBoolean(false);
        this.LJIJJ = new SettingKey<Boolean>() { // from class: X.07zs
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        long jUptimeMillis = SystemClock.uptimeMillis();
        Fragment fragmentLIZLLL = hostBehavior.LIZLLL();
        if (fragmentLIZLLL != null && (view = fragmentLIZLLL.getView()) != null && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r8h)) != null) {
            viewInflate = viewStub.inflate();
        } else {
            viewInflate = null;
        }
        this.LIZLLL = viewInflate;
        if (viewInflate != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._27s_res_0x7f0abd60);
        } else {
            textView = null;
        }
        this.LJ = textView;
        if (viewInflate != null) {
            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._5ex_res_0x7f0acbbf);
        } else {
            hSImageView = null;
        }
        this.LJIIL = hSImageView;
        if (viewInflate != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._27q_res_0x7f0abd5e);
        } else {
            textView2 = null;
        }
        this.LJFF = textView2;
        if (viewInflate != null) {
            textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._27r_res_0x7f0abd5f);
        } else {
            textView3 = null;
        }
        this.LJI = textView3;
        if (viewInflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.x7__res_0x7f0a9de0);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.LJII = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewInflate != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ogk);
        } else {
            linearLayout = null;
        }
        this.LJIIIIZZ = linearLayout;
        if (viewInflate != null) {
            linearLayout2 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ogn);
        } else {
            linearLayout2 = null;
        }
        this.LJIIIZ = linearLayout2;
        if (viewInflate != null) {
            constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ogm);
        } else {
            constraintLayout = null;
        }
        this.LJIIJ = constraintLayout;
        this.LJIIJJI = viewInflate != null ? (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ogj) : null;
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("native shop init view cost = ");
        long j = jUptimeMillis2 - jUptimeMillis;
        sb.append(j);
        ALogger.i("TriangleManager", StringBuilderCache.release(sb));
        this.LJIJJLI = j;
    }

    @Override // X.InterfaceC955240ar9
    public final void LJIIIIZZ(NewProfileUser newUser) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        ALogger.i("NewUserProfile_ProfilePre", "ProfileShopComponent update");
        LinearLayout linearLayout = this.LJIIIIZZ;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        }
        LinearLayout linearLayout2 = this.LJIIIZ;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout2);
        }
        TextView textView = this.LJFF;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.LJI;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        HSImageView hSImageView = this.LJIIL;
        if (hSImageView != null) {
            hSImageView.setVisibility(0);
        }
        this.LJIILIIL.set(false);
        this.LJIILJJIL.set(false);
        this.LJIILL.set(false);
        this.LJIILLIIL = 0;
        this.LJIIZILJ = 0;
        this.LJIJ = 0;
        this.LJIJI = 0;
        TextView textView3 = this.LJ;
        if (textView3 != null) {
            textView3.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        }
        View[] viewArr = new View[2];
        View view = this.LIZLLL;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._27q_res_0x7f0abd5e);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        viewArr[0] = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2 = this.LIZLLL;
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._27r_res_0x7f0abd5f);
        }
        viewArr[1] = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        C953670aoc.LJI(C1621630sBy.LJ(R.color.__res_0x7f062289), CollectionsKt__CollectionsKt.listOf((Object[]) viewArr));
        LIZLLL(newUser);
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.0ZSW] */
    /* JADX WARN: Type inference failed for: r0v88, types: [X.0ZSW] */
    @Override // X.InterfaceC955240ar9
    public final void LIZLLL(NewProfileUser user) {
        boolean z;
        boolean z2;
        ProfileText jumpGuideInfo;
        int iImagePiecesCount;
        String shopName;
        AuthorReputation shopReputation;
        String sales;
        String text;
        IImageModel heartDiamondIcon;
        String sales2;
        AuthorReputation shopReputation2;
        HeartDiamondInfo heartDiamondInfo;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        AuthorReputation reputation;
        String recommendCount;
        String text2;
        List<ShopHeaderIcon> shopHeaderIconList;
        IImageModel url;
        View view;
        Context context;
        String windowName;
        ProfileText jumpGuideInfo2;
        int iImagePiecesCount2;
        HSImageView hSImageView;
        Map<Integer, HonorWallUi.HonorWallBg> map;
        HonorWallUi.HonorWallBg honorWallBg;
        IImageModel iImageModel;
        Drawable background;
        GradientDrawable gradientDrawable;
        String str;
        String str2;
        HonorWallUi.HonorWallBg honorWallBg2;
        HonorWallUi.HonorWallBg honorWallBg3;
        Integer numValueOf;
        View view2;
        InterfaceC953360ao7 interfaceC953360ao7;
        ProfileMonitor profileMonitorFe;
        Intrinsics.checkNotNullParameter(user, "user");
        C954840aqV c954840aqVLIZIZ = this.LIZ.LIZIZ();
        if (c954840aqVLIZIZ != null && (profileMonitorFe = c954840aqVLIZIZ.Fe()) != null) {
            profileMonitorFe.LIZLLL(DataType.IsShopDSL, "0");
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        InterfaceC953360ao7 interfaceC953360ao72 = this.LIZ;
        if (interfaceC953360ao72 != null && interfaceC953360ao72.LIZJ() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z && (interfaceC953360ao7 = this.LIZ) != null && interfaceC953360ao7.getTargetType() == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        EcomInfo ecomInfo = user.ecomInfo;
        if (ecomInfo != null) {
            try {
                View view3 = this.LIZLLL;
                if (view3 != null) {
                    background = view3.getBackground();
                } else {
                    background = null;
                }
                if (background instanceof GradientDrawable) {
                    gradientDrawable = (GradientDrawable) background;
                    if (gradientDrawable != null) {
                        gradientDrawable.setShape(0);
                        gradientDrawable.setGradientType(0);
                        gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
                    }
                } else {
                    gradientDrawable = null;
                }
                Map<Integer, HonorWallUi.HonorWallBg> map2 = ecomInfo.ecomWallBgs;
                if (map2 != null && (honorWallBg3 = map2.get(Integer.valueOf(ecomInfo.getEcomType()))) != null) {
                    str = honorWallBg3.gradientStart;
                } else {
                    str = null;
                }
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
                Map<Integer, HonorWallUi.HonorWallBg> map3 = ecomInfo.ecomWallBgs;
                if (map3 != null && (honorWallBg2 = map3.get(Integer.valueOf(ecomInfo.getEcomType()))) != null) {
                    str2 = honorWallBg2.gradientEnd;
                } else {
                    str2 = null;
                }
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2);
                if (gradientDrawable != null) {
                    gradientDrawable.setColors(new int[]{iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2});
                }
                View view4 = this.LIZLLL;
                if (view4 != null) {
                    view4.setBackground(gradientDrawable);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.pro160", "sesho1ba", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("ProfileShopComponent", "parse background error: " + e.getMessage());
            }
            View view5 = this.LIZLLL;
            if (view5 != null && (hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.v_x_res_0x7f0a919e)) != null && (map = ecomInfo.ecomWallBgs) != null && (honorWallBg = map.get(Integer.valueOf(ecomInfo.getEcomType()))) != null && (iImageModel = honorWallBg.icon) != null) {
                hSImageView.setVisibility(0);
                LayoutParamExtensionsKt.LJIILL(hSImageView, UtilityKotlinExtentionsKt.LJIIJ(iImageModel.getWidth()));
                LayoutParamExtensionsKt.LJIIJ(hSImageView, UtilityKotlinExtentionsKt.LJIIJ(iImageModel.getHeight()));
                ImageLoader.LJFF(hSImageView, iImageModel);
            }
            if (ecomInfo.isShopType()) {
                ShopHeaderInfo shopHeaderInfo = ecomInfo.getShopHeaderInfo();
                if (shopHeaderInfo != null) {
                    jumpGuideInfo2 = shopHeaderInfo.getJumpGuideInfo();
                } else {
                    jumpGuideInfo2 = null;
                }
                this.LJIJI = 0;
                if (jumpGuideInfo2 != null) {
                    iImagePiecesCount2 = jumpGuideInfo2.imagePiecesCount();
                } else {
                    iImagePiecesCount2 = 0;
                }
                this.LJIJ = iImagePiecesCount2;
                C957320auV.LIZ(this.LJIIIIZZ, jumpGuideInfo2, new ImageLoadListener() { // from class: X.0ZSW
                    @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                    public final /* synthetic */ void onFailed(IImageModel iImageModel2, Exception exc) {
                        ImageLoadListener.CC.$default$onFailed(this, iImageModel2, exc);
                    }

                    @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                    public final /* synthetic */ void onFinalImageSet(String str3, ImageInfo imageInfo, Animatable animatable) {
                        ImageLoadListener.CC.$default$onFinalImageSet(this, str3, imageInfo, animatable);
                    }

                    @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                    public final /* synthetic */ void onImageInfo(ImageInfo imageInfo, boolean z3) {
                        ImageLoadListener.CC.$default$onImageInfo(this, imageInfo, z3);
                    }

                    @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                    public final /* synthetic */ void onStarted(IImageModel iImageModel2) {
                        ImageLoadListener.CC.$default$onStarted(iImageModel2, this);
                    }

                    @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                    public final void onSuccess(IImageModel iImageModel2, int i, int i2, boolean z3) {
                        C953710aog c953710aog = this.LIZ;
                        int i3 = c953710aog.LJIJI + 1;
                        c953710aog.LJIJI = i3;
                        if (i3 == c953710aog.LJIJ) {
                            c953710aog.LJIILL.set(true);
                            this.LIZ.LJIIJ();
                            this.LIZ.LJIIJJI();
                        }
                    }
                }, null);
            } else if (ecomInfo.isWindowType()) {
                WindowHeaderInfo windowHeaderInfo = ecomInfo.getWindowHeaderInfo();
                if (windowHeaderInfo != null) {
                    jumpGuideInfo = windowHeaderInfo.getJumpGuideInfo();
                } else {
                    jumpGuideInfo = null;
                }
                this.LJIJI = 0;
                if (jumpGuideInfo != null) {
                    iImagePiecesCount = jumpGuideInfo.imagePiecesCount();
                } else {
                    iImagePiecesCount = 0;
                }
                this.LJIJ = iImagePiecesCount;
                C957320auV.LIZ(this.LJIIIIZZ, jumpGuideInfo, new ImageLoadListener() { // from class: X.0ZSW
                    @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                    public final /* synthetic */ void onFailed(IImageModel iImageModel2, Exception exc) {
                        ImageLoadListener.CC.$default$onFailed(this, iImageModel2, exc);
                    }

                    @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                    public final /* synthetic */ void onFinalImageSet(String str3, ImageInfo imageInfo, Animatable animatable) {
                        ImageLoadListener.CC.$default$onFinalImageSet(this, str3, imageInfo, animatable);
                    }

                    @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                    public final /* synthetic */ void onImageInfo(ImageInfo imageInfo, boolean z3) {
                        ImageLoadListener.CC.$default$onImageInfo(this, imageInfo, z3);
                    }

                    @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                    public final /* synthetic */ void onStarted(IImageModel iImageModel2) {
                        ImageLoadListener.CC.$default$onStarted(iImageModel2, this);
                    }

                    @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                    public final void onSuccess(IImageModel iImageModel2, int i, int i2, boolean z3) {
                        C953710aog c953710aog = this.LIZ;
                        int i3 = c953710aog.LJIJI + 1;
                        c953710aog.LJIJI = i3;
                        if (i3 == c953710aog.LJIJ) {
                            c953710aog.LJIILL.set(true);
                            this.LIZ.LJIIJ();
                            this.LIZ.LJIIJJI();
                        }
                    }
                }, null);
            }
            if (ecomInfo.isWindowType()) {
                if (z2) {
                    TextView textView = this.LJ;
                    if (textView != null) {
                        textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11ac2c));
                    }
                } else {
                    TextView textView2 = this.LJ;
                    if (textView2 != null) {
                        WindowHeaderInfo windowHeaderInfo2 = ecomInfo.getWindowHeaderInfo();
                        if (windowHeaderInfo2 == null || (windowName = windowHeaderInfo2.getWindowName()) == null) {
                            windowName = "推荐橱窗";
                        }
                        textView2.setText(windowName);
                    }
                }
            } else if (ecomInfo.isShopType()) {
                if (z2) {
                    TextView textView3 = this.LJ;
                    if (textView3 != null) {
                        textView3.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11ac11));
                    }
                } else {
                    TextView textView4 = this.LJ;
                    if (textView4 != null) {
                        ShopHeaderInfo shopHeaderInfo2 = ecomInfo.getShopHeaderInfo();
                        if (shopHeaderInfo2 == null || (shopName = shopHeaderInfo2.getShopName()) == null) {
                            shopName = "推荐店铺";
                        }
                        textView4.setText(shopName);
                    }
                }
            }
            ShopHeaderInfo shopHeaderInfo3 = ecomInfo.getShopHeaderInfo();
            if (shopHeaderInfo3 != null && (shopHeaderIconList = shopHeaderInfo3.getShopHeaderIconList()) != null) {
                this.LJIIZILJ = 0;
                this.LJIILLIIL = shopHeaderIconList.size();
                for (ShopHeaderIcon shopHeaderIcon : shopHeaderIconList) {
                    if (shopHeaderIcon != null && (url = shopHeaderIcon.getUrl()) != null && (view = this.LIZLLL) != null && (context = view.getContext()) != null) {
                        HSImageView hSImageView2 = new HSImageView(context);
                        LinearLayout linearLayout = this.LJIIIZ;
                        if (linearLayout != null) {
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(UtilityKotlinExtentionsKt.LJIIJ(url.getWidth()), UtilityKotlinExtentionsKt.LJIIJ(url.getHeight()));
                            layoutParams.gravity = 16;
                            layoutParams.leftMargin = UtilityKotlinExtentionsKt.LJIIJ(4);
                            linearLayout.addView(hSImageView2, layoutParams);
                        }
                        LiveImageUtils.LJIILIIL(hSImageView2, url, new ImageLoadListener() { // from class: X.0ZSX
                            @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                            public final /* synthetic */ void onFailed(IImageModel iImageModel2, Exception exc) {
                                ImageLoadListener.CC.$default$onFailed(this, iImageModel2, exc);
                            }

                            @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                            public final /* synthetic */ void onFinalImageSet(String str3, ImageInfo imageInfo, Animatable animatable) {
                                ImageLoadListener.CC.$default$onFinalImageSet(this, str3, imageInfo, animatable);
                            }

                            @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                            public final /* synthetic */ void onImageInfo(ImageInfo imageInfo, boolean z3) {
                                ImageLoadListener.CC.$default$onImageInfo(this, imageInfo, z3);
                            }

                            @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                            public final /* synthetic */ void onStarted(IImageModel iImageModel2) {
                                ImageLoadListener.CC.$default$onStarted(iImageModel2, this);
                            }

                            @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                            public final void onSuccess(IImageModel iImageModel2, int i, int i2, boolean z3) {
                                C953710aog c953710aog = this.LIZ;
                                int i3 = c953710aog.LJIIZILJ + 1;
                                c953710aog.LJIIZILJ = i3;
                                if (i3 == c953710aog.LJIILLIIL) {
                                    c953710aog.LJIILIIL.set(true);
                                    this.LIZ.LJIIJ();
                                }
                            }
                        });
                    }
                }
            }
            if (ecomInfo.isWindowType()) {
                WindowHeaderInfo windowHeaderInfo3 = ecomInfo.getWindowHeaderInfo();
                if (windowHeaderInfo3 != null) {
                    reputation = windowHeaderInfo3.getReputation();
                } else {
                    reputation = null;
                }
                TextView textView5 = this.LJFF;
                if (textView5 != null) {
                    if (reputation != null) {
                        text2 = reputation.getText();
                    } else {
                        text2 = null;
                    }
                    textView5.setText(text2);
                }
                TextView textView6 = this.LJI;
                if (textView6 != null) {
                    if (reputation != null) {
                        recommendCount = reputation.getRecommendCount();
                    } else {
                        recommendCount = null;
                    }
                    textView6.setText(recommendCount);
                }
                LJIIL();
                this.LJIILJJIL.set(true);
                LJIIJJI();
            } else if (ecomInfo.isShopType()) {
                ShopHeaderInfo shopHeaderInfo4 = ecomInfo.getShopHeaderInfo();
                if (shopHeaderInfo4 != null && shopHeaderInfo4.getHeartDiamondInfo() != null) {
                    TextView textView7 = this.LJFF;
                    if (textView7 != null) {
                        UtilityKotlinExtentionsKt.LJIJJ(textView7);
                    }
                    HSImageView hSImageView3 = this.LJIIL;
                    if (hSImageView3 != null) {
                        UtilityKotlinExtentionsKt.LJIL(hSImageView3);
                    }
                    HSImageView hSImageView4 = this.LJIIL;
                    ShopHeaderInfo shopHeaderInfo5 = ecomInfo.getShopHeaderInfo();
                    if (shopHeaderInfo5 != null && (heartDiamondInfo = shopHeaderInfo5.getHeartDiamondInfo()) != null) {
                        heartDiamondIcon = heartDiamondInfo.getHeartDiamondIcon();
                    } else {
                        heartDiamondIcon = null;
                    }
                    ImageLoader.LJIIIIZZ(hSImageView4, heartDiamondIcon, new ImageLoadListener() { // from class: X.0ZSV
                        @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                        public final /* synthetic */ void onFinalImageSet(String str3, ImageInfo imageInfo, Animatable animatable) {
                            ImageLoadListener.CC.$default$onFinalImageSet(this, str3, imageInfo, animatable);
                        }

                        @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                        public final /* synthetic */ void onImageInfo(ImageInfo imageInfo, boolean z3) {
                            ImageLoadListener.CC.$default$onImageInfo(this, imageInfo, z3);
                        }

                        @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                        public final /* synthetic */ void onStarted(IImageModel iImageModel2) {
                            ImageLoadListener.CC.$default$onStarted(iImageModel2, this);
                        }

                        @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                        public final void onFailed(IImageModel iImageModel2, Exception exc) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("heartDiamondInfo load failed, imageModel is ");
                            sb.append(iImageModel2);
                            ALogger.e("ProfileShopComponent", StringBuilderCache.release(sb));
                        }

                        @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                        public final void onSuccess(IImageModel iImageModel2, int i, int i2, boolean z3) {
                            ViewGroup.LayoutParams layoutParams2;
                            HSImageView hSImageView5 = this.LIZ.LJIIL;
                            if (hSImageView5 != null) {
                                layoutParams2 = hSImageView5.getLayoutParams();
                                if (layoutParams2 != null) {
                                    layoutParams2.width = i;
                                    layoutParams2.height = i2;
                                }
                            } else {
                                layoutParams2 = null;
                            }
                            HSImageView hSImageView6 = this.LIZ.LJIIL;
                            if (hSImageView6 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView6, layoutParams2);
                            }
                            this.LIZ.LJIILJJIL.set(true);
                            this.LIZ.LJIIJJI();
                        }
                    });
                    TextView textView8 = this.LJI;
                    if (textView8 != null) {
                        ShopHeaderInfo shopHeaderInfo6 = ecomInfo.getShopHeaderInfo();
                        if (shopHeaderInfo6 != null && (shopReputation2 = shopHeaderInfo6.getShopReputation()) != null) {
                            sales2 = shopReputation2.getSales();
                        } else {
                            sales2 = null;
                        }
                        textView8.setText(sales2);
                    }
                    LJIIL();
                } else {
                    HSImageView hSImageView5 = this.LJIIL;
                    if (hSImageView5 != null) {
                        UtilityKotlinExtentionsKt.LJIJJ(hSImageView5);
                    }
                    TextView textView9 = this.LJFF;
                    if (textView9 != null) {
                        UtilityKotlinExtentionsKt.LJIL(textView9);
                    }
                    ShopHeaderInfo shopHeaderInfo7 = ecomInfo.getShopHeaderInfo();
                    if (shopHeaderInfo7 != null) {
                        shopReputation = shopHeaderInfo7.getShopReputation();
                    } else {
                        shopReputation = null;
                    }
                    TextView textView10 = this.LJFF;
                    if (textView10 != null) {
                        if (shopReputation != null) {
                            text = shopReputation.getText();
                        } else {
                            text = null;
                        }
                        textView10.setText(text);
                    }
                    TextView textView11 = this.LJI;
                    if (textView11 != null) {
                        if (shopReputation != null) {
                            sales = shopReputation.getSales();
                        } else {
                            sales = null;
                        }
                        textView11.setText(sales);
                    }
                    LJIIL();
                    this.LJIILJJIL.set(true);
                    LJIIJJI();
                }
            }
            if (C955110aqw.LIZ.getValue().LJIIJJI()) {
                C953670aoc.LJ(this.LJ, ecomInfo.titleColor);
                View view6 = this.LIZLLL;
                if (view6 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.ogk);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                }
                C953670aoc.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, ecomInfo.titleColor);
                View view7 = this.LIZLLL;
                if (view7 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.ogj);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                }
                C953670aoc.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, ecomInfo.contentColor);
            }
        }
        long jUptimeMillis2 = (SystemClock.uptimeMillis() - jUptimeMillis) + this.LJIJJLI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("native shop all cost = ");
        sb.append(jUptimeMillis2);
        ALogger.i("TriangleManager", StringBuilderCache.release(sb));
        MiddlewareLiveLogger.inst().sendLog("livesdk_dsl_load_component_card", MapsKt__MapsKt.mapOf(TuplesKt.to("id", "shop_card_slice"), TuplesKt.to("cost", String.valueOf(jUptimeMillis2)), TuplesKt.to("useCache", "0"), TuplesKt.to("is_dsl", "0")), IRoom.class, C274780Aj3.class);
        EcomInfo ecomInfo2 = user.ecomInfo;
        if (ecomInfo2 != null && (numValueOf = Integer.valueOf(ecomInfo2.getEcomType())) != null && (view2 = this.LIZLLL) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ViewOnClickListenerC1274604s1(new ALambdaS495S0200000_22(this, numValueOf, 28), 500L));
        }
    }

    public static float LJI(int i, List list) {
        float fLJIIJ;
        IImageModel url;
        float f = 0.0f;
        for (int i2 = 0; i2 < i; i2++) {
            ShopHeaderIcon shopHeaderIcon = (ShopHeaderIcon) list.get(i2);
            if (shopHeaderIcon != null && (url = shopHeaderIcon.getUrl()) != null) {
                fLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(url.getWidth());
            } else {
                fLJIIJ = 0.0f;
            }
            f += fLJIIJ;
        }
        return f;
    }
}
