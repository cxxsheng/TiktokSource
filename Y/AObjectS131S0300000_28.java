package Y;

import X.AbstractC1320090kLc;
import X.AbstractC1320130kLg;
import X.C08SH;
import X.C0QWN;
import X.C0XH9;
import X.C1077980e37;
import X.C1293090je4;
import X.C1319610kKq;
import X.C1319770kL6;
import X.C1319800kL9;
import X.C1319820kLB;
import X.C1320020kLV;
import X.C1320040kLX;
import X.C1320070kLa;
import X.C1320080kLb;
import X.C1320100kLd;
import X.C1320110kLe;
import X.C1320190kLm;
import X.C1320360kM3;
import X.C1329700kb7;
import X.C1330020kbd;
import X.C1330030kbe;
import X.C1330160kbr;
import X.C1865690yXc;
import X.C1994307ko;
import X.C2226908hE;
import X.C562730LvQ;
import X.C780220UcL;
import X.C831790WdK;
import X.InterfaceC1320150kLi;
import X.InterfaceC2264641Ddj;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.titlebar.DuxContainerTitleBar;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.BackgroundImageWidget;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.commerce.CommerceBackgroundImageWidget;
import com.ss.android.ugc.aweme.challenge.ui.title.TitleBarWithBoxWidget;
import com.ss.android.ugc.aweme.challenge.ui.title.blurview.BlurView;
import com.ss.android.ugc.aweme.challenge.ui.viewholder.ChallengeShareDelegate;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.discover.hotspot.data.HotSpotAwemes;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.discover.model.ShowItemsStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSpotHiddenVideoNode;
import com.ss.android.ugc.aweme.hotspot.utils.HotSpotPageState;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class AObjectS131S0300000_28 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
        }
    }

    public static final void onChanged$5(AObjectS131S0300000_28 aObjectS131S0300000_28, Object obj) {
        Integer num = (Integer) obj;
        if (Intrinsics.areEqual(((C1319610kKq) aObjectS131S0300000_28.l0).a.getValue(), Boolean.TRUE)) {
            C780220UcL value = ((C1319820kLB) aObjectS131S0300000_28.l1).i.c.getValue();
            if (num != null && num.intValue() == 1) {
                C1319800kL9 c1319800kL9 = (C1319800kL9) aObjectS131S0300000_28.l2;
                c1319800kL9.V(c1319800kL9.a, true);
            } else {
                if ((num == null || num.intValue() != 2 || (value != null && value.LIZIZ >= 0.5f)) && (value == null || value.LJFF || value.LIZIZ <= 0.5f)) {
                    return;
                }
                C1319800kL9 c1319800kL92 = (C1319800kL9) aObjectS131S0300000_28.l2;
                c1319800kL92.V(c1319800kL92.a, false);
            }
        }
    }

    public static final void onChanged$0(AObjectS131S0300000_28 aObjectS131S0300000_28, Object obj) {
        boolean z;
        ViewGroup.LayoutParams layoutParams;
        SmartImageView smartImageView;
        final C1329700kb7 c1329700kb7 = (C1329700kb7) obj;
        C2226908hE c2226908hE = c1329700kb7.LIZ;
        boolean z2 = true;
        if (c2226908hE != null) {
            final BackgroundImageWidget backgroundImageWidget = (BackgroundImageWidget) aObjectS131S0300000_28.l2;
            final SmartImageView smartImageView2 = (SmartImageView) aObjectS131S0300000_28.l1;
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hE);
            lightenImageRequestBuilderLoad.callerId(backgroundImageWidget.j);
            lightenImageRequestBuilderLoad.autoPlayAnimations(true);
            lightenImageRequestBuilderLoad.into(smartImageView2);
            lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0kb8
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view, Throwable th) {
                    C2226908hE c2226908hE2 = c1329700kb7.LIZIZ;
                    if (c2226908hE2 != null) {
                        BackgroundImageWidget backgroundImageWidget2 = backgroundImageWidget;
                        SmartImageView smartImageView3 = smartImageView2;
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(c2226908hE2);
                        lightenImageRequestBuilderLoad2.callerId(backgroundImageWidget2.j);
                        lightenImageRequestBuilderLoad2.into(smartImageView3);
                        lightenImageRequestBuilderLoad2.display();
                    }
                }
            });
            z = true;
        } else {
            z = false;
        }
        C2226908hE c2226908hE2 = c1329700kb7.LIZJ;
        if (c2226908hE2 != null) {
            BackgroundImageWidget backgroundImageWidget2 = (BackgroundImageWidget) aObjectS131S0300000_28.l2;
            SmartImageView smartImageView3 = (SmartImageView) aObjectS131S0300000_28.l1;
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(c2226908hE2);
            lightenImageRequestBuilderLoad2.callerId(backgroundImageWidget2.j);
            lightenImageRequestBuilderLoad2.into(smartImageView3);
            lightenImageRequestBuilderLoad2.display();
            z = true;
        }
        String str = c1329700kb7.LIZLLL;
        if (str != null) {
            BackgroundImageWidget backgroundImageWidget3 = (BackgroundImageWidget) aObjectS131S0300000_28.l2;
            SmartImageView smartImageView4 = (SmartImageView) aObjectS131S0300000_28.l1;
            LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(str);
            lightenImageRequestBuilderLoad3.callerId(backgroundImageWidget3.j);
            lightenImageRequestBuilderLoad3.into(smartImageView4);
            lightenImageRequestBuilderLoad3.display();
            z = true;
        }
        Integer num = c1329700kb7.LJ;
        if (num != null) {
            SmartImageView smartImageView5 = (SmartImageView) aObjectS131S0300000_28.l1;
            int iIntValue = num.intValue();
            if (smartImageView5 != null) {
                smartImageView5.setImageResource(iIntValue);
            }
        } else {
            z2 = z;
        }
        ImageView.ScaleType scaleType = c1329700kb7.LJFF;
        if (scaleType != null && (smartImageView = (SmartImageView) aObjectS131S0300000_28.l1) != null) {
            smartImageView.setScaleType(scaleType);
        }
        if (z2) {
            View view = (View) aObjectS131S0300000_28.l0;
            if (view != null) {
                view.setVisibility(0);
            }
            SmartImageView smartImageView6 = (SmartImageView) aObjectS131S0300000_28.l1;
            if (smartImageView6 != null && (layoutParams = smartImageView6.getLayoutParams()) != null) {
                ((BackgroundImageWidget) aObjectS131S0300000_28.l2).getClass();
                layoutParams.height = C08SH.LIZ(BuildConfig.VERSION_CODE);
            }
            ((BackgroundImageWidget) aObjectS131S0300000_28.l2).LJIJI().o.setValue(Boolean.TRUE);
            return;
        }
        View view2 = (View) aObjectS131S0300000_28.l0;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        ((BackgroundImageWidget) aObjectS131S0300000_28.l2).LJIJI().o.setValue(Boolean.FALSE);
    }

    public static final void onChanged$4(AObjectS131S0300000_28 aObjectS131S0300000_28, Object obj) {
        String word;
        Aweme aweme = (Aweme) obj;
        HotSearchItem hotSearchItemLIZJ = C1320190kLm.LIZJ((FragmentActivity) aObjectS131S0300000_28.l0);
        if (hotSearchItemLIZJ != null && TextUtils.equals(aweme.getHotSpot(), hotSearchItemLIZJ.getWord())) {
            aweme.setHiddenVideoInfoClicked(true);
            C1319820kLB c1319820kLB = (C1319820kLB) aObjectS131S0300000_28.l1;
            HotSpotMainViewModel hotSpotMainViewModel = c1319820kLB.f;
            C1319770kL6 c1319770kL6 = (C1319770kL6) aObjectS131S0300000_28.l2;
            hotSpotMainViewModel.z.add(aweme);
            hotSearchItemLIZJ.setHiddenAwemeShown(true);
            C1320070kLa c1320070kLa = c1319820kLB.g;
            c1319770kL6.getClass();
            String word2 = hotSearchItemLIZJ.getWord();
            HotSearchItem parentWord = hotSearchItemLIZJ.getParentWord();
            if (parentWord != null) {
                word = parentWord.getWord();
            } else {
                word = null;
            }
            AbstractC1320090kLc abstractC1320090kLcGl1 = c1320070kLa.gl1(C1320040kLX.LIZ(3, word2, word));
            if (abstractC1320090kLcGl1 != null && abstractC1320090kLcGl1.LIZ.LIZ) {
                Boolean value = c1320070kLa.f.getValue();
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.areEqual(value, bool)) {
                    Disposable disposable = c1320070kLa.h;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    C1320020kLV.LIZ(c1320070kLa.d.getValue(), abstractC1320090kLcGl1);
                }
                C0QWN.LIZIZ(c1320070kLa.f, bool);
                c1320070kLa.g = true;
                C0QWN.LIZIZ(c1320070kLa.d, abstractC1320090kLcGl1);
                if (!(true ^ (abstractC1320090kLcGl1 instanceof HotSpotHiddenVideoNode))) {
                    c1320070kLa.k.add(abstractC1320090kLcGl1);
                }
                c1320070kLa.h = c1320070kLa.ol1(abstractC1320090kLcGl1, 4);
            }
            ((C1319820kLB) aObjectS131S0300000_28.l1).h.f3162t.setValue(Boolean.TRUE);
            aweme.setLastInSpot(false);
            Disposable disposable2 = ((C1319770kL6) aObjectS131S0300000_28.l2).a;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            ((C1319770kL6) aObjectS131S0300000_28.l2).a = Observable.just("").delay(5L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28((C1319820kLB) aObjectS131S0300000_28.l1, 167), 55));
        }
    }

    public static final void onChanged$1(AObjectS131S0300000_28 aObjectS131S0300000_28, Object obj) {
        boolean z;
        ViewGroup.LayoutParams layoutParams;
        SmartImageView smartImageView;
        final C1329700kb7 c1329700kb7 = (C1329700kb7) obj;
        C2226908hE c2226908hE = c1329700kb7.LIZ;
        if (c2226908hE != null) {
            final CommerceBackgroundImageWidget commerceBackgroundImageWidget = (CommerceBackgroundImageWidget) aObjectS131S0300000_28.l1;
            final SmartImageView smartImageView2 = (SmartImageView) aObjectS131S0300000_28.l0;
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hE);
            lightenImageRequestBuilderLoad.callerId(commerceBackgroundImageWidget.j);
            lightenImageRequestBuilderLoad.autoPlayAnimations(true);
            lightenImageRequestBuilderLoad.into(smartImageView2);
            lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0kb9
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view, Throwable th) {
                    C2226908hE c2226908hE2 = c1329700kb7.LIZIZ;
                    if (c2226908hE2 != null) {
                        CommerceBackgroundImageWidget commerceBackgroundImageWidget2 = commerceBackgroundImageWidget;
                        SmartImageView smartImageView3 = smartImageView2;
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(c2226908hE2);
                        lightenImageRequestBuilderLoad2.callerId(commerceBackgroundImageWidget2.j);
                        lightenImageRequestBuilderLoad2.into(smartImageView3);
                        lightenImageRequestBuilderLoad2.display();
                    }
                }
            });
            z = true;
        } else {
            z = false;
        }
        C2226908hE c2226908hE2 = c1329700kb7.LIZJ;
        if (c2226908hE2 != null) {
            CommerceBackgroundImageWidget commerceBackgroundImageWidget2 = (CommerceBackgroundImageWidget) aObjectS131S0300000_28.l1;
            SmartImageView smartImageView3 = (SmartImageView) aObjectS131S0300000_28.l0;
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(c2226908hE2);
            lightenImageRequestBuilderLoad2.callerId(commerceBackgroundImageWidget2.j);
            lightenImageRequestBuilderLoad2.into(smartImageView3);
            lightenImageRequestBuilderLoad2.display();
            z = true;
        }
        String str = c1329700kb7.LIZLLL;
        if (str != null) {
            CommerceBackgroundImageWidget commerceBackgroundImageWidget3 = (CommerceBackgroundImageWidget) aObjectS131S0300000_28.l1;
            SmartImageView smartImageView4 = (SmartImageView) aObjectS131S0300000_28.l0;
            LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(str);
            lightenImageRequestBuilderLoad3.callerId(commerceBackgroundImageWidget3.j);
            lightenImageRequestBuilderLoad3.into(smartImageView4);
            lightenImageRequestBuilderLoad3.display();
            z = true;
        }
        Integer num = c1329700kb7.LJ;
        if (num != null) {
            SmartImageView smartImageView5 = (SmartImageView) aObjectS131S0300000_28.l0;
            int iIntValue = num.intValue();
            if (smartImageView5 != null) {
                smartImageView5.setImageResource(iIntValue);
            }
            z = true;
        }
        ImageView.ScaleType scaleType = c1329700kb7.LJFF;
        if (scaleType != null && (smartImageView = (SmartImageView) aObjectS131S0300000_28.l0) != null) {
            smartImageView.setScaleType(scaleType);
        }
        if (z) {
            SmartImageView smartImageView6 = (SmartImageView) aObjectS131S0300000_28.l0;
            if (smartImageView6 != null && (layoutParams = smartImageView6.getLayoutParams()) != null) {
                ((CommerceBackgroundImageWidget) aObjectS131S0300000_28.l1).getClass();
                layoutParams.height = C08SH.LIZ(BuildConfig.VERSION_CODE);
            }
            ((CommerceBackgroundImageWidget) aObjectS131S0300000_28.l1).LJIJI().o.setValue(Boolean.TRUE);
            View view = (View) aObjectS131S0300000_28.l2;
            if (view != null) {
                CommerceBackgroundImageWidget commerceBackgroundImageWidget4 = (CommerceBackgroundImageWidget) aObjectS131S0300000_28.l1;
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = C08SH.LIZ(41);
                }
                commerceBackgroundImageWidget4.getClass();
                int iLIZ = C08SH.LIZ(BuildConfig.VERSION_CODE) - C08SH.LIZ(41);
                ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                    ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = iLIZ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams3);
                }
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#14000000")}));
                return;
            }
            return;
        }
        ((CommerceBackgroundImageWidget) aObjectS131S0300000_28.l1).LJIJI().o.setValue(Boolean.FALSE);
    }

    public static final void onChanged$3(AObjectS131S0300000_28 aObjectS131S0300000_28, Object obj) {
        C1320360kM3 c1320360kM3;
        HotSpotAwemes hotSpotAwemes;
        String keyword;
        String parentWord;
        String str;
        String str2;
        List<Aweme> list;
        HotSearchItem hotSearchItemLJJLIIIJLLLLLLLZ;
        HotSearchItem hotSearchItem;
        AbstractC1320130kLg abstractC1320130kLg = (AbstractC1320130kLg) obj;
        C1319610kKq c1319610kKq = null;
        Intent intent = null;
        C1319610kKq c1319610kKq2 = null;
        if (abstractC1320130kLg instanceof C1320100kLd) {
            C1320100kLd c1320100kLd = (C1320100kLd) abstractC1320130kLg;
            Object objLIZ = c1320100kLd.LIZLLL.LIZ();
            if (objLIZ instanceof C1320360kM3) {
                c1320360kM3 = (C1320360kM3) objLIZ;
            } else {
                c1320360kM3 = null;
            }
            Object obj2 = c1320100kLd.LJ;
            if (obj2 instanceof HotSpotAwemes) {
                hotSpotAwemes = (HotSpotAwemes) obj2;
            } else {
                hotSpotAwemes = null;
            }
            if (c1320360kM3 != null && (hotSearchItem = c1320360kM3.LIZJ) != null) {
                keyword = hotSearchItem.getWord();
                Intrinsics.checkNotNullExpressionValue(keyword, "getWord(...)");
                HotSearchItem parentWord2 = hotSearchItem.getParentWord();
                if (parentWord2 != null) {
                    parentWord = parentWord2.getWord();
                } else {
                    parentWord = null;
                }
            } else {
                C1320070kLa c1320070kLa = ((C1320080kLb) aObjectS131S0300000_28.l0).b;
                if (c1320070kLa == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fopViewModel");
                    c1320070kLa = null;
                }
                keyword = c1320070kLa.w.getKeyword();
                if (keyword == null) {
                    keyword = "";
                }
                C1320070kLa c1320070kLa2 = ((C1320080kLb) aObjectS131S0300000_28.l0).b;
                if (c1320070kLa2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fopViewModel");
                    c1320070kLa2 = null;
                }
                parentWord = c1320070kLa2.w.getParentWord();
            }
            C1320080kLb c1320080kLb = (C1320080kLb) aObjectS131S0300000_28.l0;
            boolean z = c1320100kLd.LIZJ;
            c1320080kLb.e = z;
            int i = c1320100kLd.LIZIZ;
            if (i == 1) {
                InterfaceC1320150kLi interfaceC1320150kLi = c1320080kLb.d;
                if (interfaceC1320150kLi != null) {
                    C1319610kKq c1319610kKq3 = c1320080kLb.a;
                    if (c1319610kKq3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("stateViewModel");
                        c1319610kKq3 = null;
                    }
                    HashMap<String, String> value = c1319610kKq3.n.getValue();
                    Intrinsics.checkNotNull(value);
                    interfaceC1320150kLi.LJJJLL(value.get(keyword), keyword, parentWord);
                }
                FragmentActivity activity = ((InterfaceC2264641Ddj) aObjectS131S0300000_28.l1).getFragment().getActivity();
                C1320080kLb c1320080kLb2 = (C1320080kLb) aObjectS131S0300000_28.l0;
                c1320080kLb2.getClass();
                if (activity != null) {
                    C1994307ko.b.getClass();
                    if (Intrinsics.areEqual(C562730LvQ.LIZ(activity).getHotEnterMethod(), "push") && c1320080kLb2.inOriginState() && ((list = c1320100kLd.LIZ) == null || list.isEmpty())) {
                        C1320080kLb c1320080kLb3 = (C1320080kLb) aObjectS131S0300000_28.l0;
                        if (hotSpotAwemes != null) {
                            hotSearchItemLJJLIIIJLLLLLLLZ = hotSpotAwemes.LJJLIIIJLLLLLLLZ();
                        } else {
                            hotSearchItemLJJLIIIJLLLLLLLZ = null;
                        }
                        c1320080kLb3.getClass();
                        if (activity != null) {
                            if (hotSearchItemLJJLIIIJLLLLLLLZ != null) {
                                if (hotSearchItemLJJLIIIJLLLLLLLZ.getTopAwemeId() != null) {
                                    Intent intent2 = new Intent(activity, (Class<?>) DetailActivity.class);
                                    intent2.putExtra("id", hotSearchItemLJJLIIIJLLLLLLLZ.getTopAwemeId());
                                    intent2.putExtra("enter_from", "push");
                                    intent2.putExtra("refer", "push");
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent2);
                                    activity.finish();
                                    return;
                                }
                                return;
                            }
                            C1994307ko.b.getClass();
                            if (Intrinsics.areEqual(C562730LvQ.LIZ(activity).getHotEnterMethod(), "push")) {
                                intent = new Intent();
                                intent.putExtra("push_id", "66312345");
                            }
                            C1293090je4.LIZ(activity, intent);
                            activity.finish();
                            return;
                        }
                        return;
                    }
                }
                C1077980e37.LIZ(HotSpotPageState.DATA_SET, false);
                ((C0XH9) aObjectS131S0300000_28.l2).onRefreshResult(c1320100kLd.LIZ, c1320100kLd.LIZJ);
            } else if (i == 4) {
                InterfaceC1320150kLi interfaceC1320150kLi2 = c1320080kLb.d;
                if (interfaceC1320150kLi2 != null) {
                    C1319610kKq c1319610kKq4 = c1320080kLb.a;
                    if (c1319610kKq4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("stateViewModel");
                        c1319610kKq4 = null;
                    }
                    HashMap<String, String> value2 = c1319610kKq4.n.getValue();
                    Intrinsics.checkNotNull(value2);
                    interfaceC1320150kLi2.LJJJLL(value2.get(keyword), keyword, parentWord);
                }
                ((C0XH9) aObjectS131S0300000_28.l2).onLoadMoreResult(c1320100kLd.LIZ, c1320100kLd.LIZJ);
            } else if (i == 2) {
                ((C0XH9) aObjectS131S0300000_28.l2).onLoadLatestResult(c1320100kLd.LIZ, z);
            }
            HotSpotMainViewModel hotSpotMainViewModel = ((C1320080kLb) aObjectS131S0300000_28.l0).c;
            if (hotSpotMainViewModel != null) {
                if (c1320360kM3 != null) {
                    str = c1320360kM3.LIZ;
                    str2 = c1320360kM3.LIZIZ;
                } else {
                    str = null;
                    str2 = null;
                }
                HotSpotMainViewModel.kl1(hotSpotMainViewModel, str, str2);
            }
            if (c1320100kLd.LIZLLL.LJ() != 3) {
                return;
            }
            C1319610kKq c1319610kKq5 = ((C1320080kLb) aObjectS131S0300000_28.l0).a;
            if (c1319610kKq5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateViewModel");
            } else {
                c1319610kKq2 = c1319610kKq5;
            }
            c1319610kKq2.f3162t.setValue(Boolean.FALSE);
            return;
        }
        if (abstractC1320130kLg instanceof C1320110kLe) {
            if (((C1320110kLe) abstractC1320130kLg).LIZIZ.LJ() != 3) {
                return;
            }
            C1319610kKq c1319610kKq6 = ((C1320080kLb) aObjectS131S0300000_28.l0).a;
            if (c1319610kKq6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateViewModel");
            } else {
                c1319610kKq = c1319610kKq6;
            }
            c1319610kKq.f3162t.setValue(Boolean.FALSE);
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final void onChanged$2(AObjectS131S0300000_28 aObjectS131S0300000_28, Object obj) {
        boolean z;
        View view;
        ChallengeShareDelegate challengeShareDelegate;
        Challenge challenge = (Challenge) obj;
        TitleBarWithBoxWidget titleBarWithBoxWidget = (TitleBarWithBoxWidget) aObjectS131S0300000_28.l0;
        Intrinsics.checkNotNull(challenge);
        titleBarWithBoxWidget.v = challenge;
        TitleBarWithBoxWidget titleBarWithBoxWidget2 = (TitleBarWithBoxWidget) aObjectS131S0300000_28.l0;
        titleBarWithBoxWidget2.w = titleBarWithBoxWidget2.LJIJI().b;
        TitleBarWithBoxWidget titleBarWithBoxWidget3 = (TitleBarWithBoxWidget) aObjectS131S0300000_28.l0;
        ChallengeDetailParam challengeDetailParam = titleBarWithBoxWidget3.w;
        if (challengeDetailParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChallengeDetailParam");
            challengeDetailParam = null;
        }
        if (C1330030kbe.LIZJ(challenge, challengeDetailParam) && !challenge.isCommerce()) {
            z = true;
        } else {
            z = false;
        }
        titleBarWithBoxWidget3.G = z;
        TitleBarWithBoxWidget titleBarWithBoxWidget4 = (TitleBarWithBoxWidget) aObjectS131S0300000_28.l0;
        int i = 4;
        if (titleBarWithBoxWidget4.G) {
            View view2 = (View) aObjectS131S0300000_28.l1;
            DuxContainerTitleBar duxContainerTitleBar = titleBarWithBoxWidget4.A;
            if (duxContainerTitleBar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDuxTitleBar");
                duxContainerTitleBar = null;
            }
            duxContainerTitleBar.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.vx1).setVisibility(8);
            DuxContainerTitleBar duxContainerTitleBar2 = titleBarWithBoxWidget4.A;
            if (duxContainerTitleBar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDuxTitleBar");
                duxContainerTitleBar2 = null;
            }
            Drawable drawable = ContextCompat.getDrawable(duxContainerTitleBar2.getContext(), R.drawable.__res_0x7f082ad3);
            Intrinsics.checkNotNull(drawable);
            DrawableCompat.wrap(drawable);
            Drawable drawableMutate = drawable.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            DuxContainerTitleBar duxContainerTitleBar3 = titleBarWithBoxWidget4.A;
            if (duxContainerTitleBar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDuxTitleBar");
                duxContainerTitleBar3 = null;
            }
            DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxContainerTitleBar3.getContext(), R.color.TextPrimary));
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(titleBarWithBoxWidget4.a, R.color.TextPrimary);
            DuxContainerTitleBar duxContainerTitleBar4 = titleBarWithBoxWidget4.A;
            if (duxContainerTitleBar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDuxTitleBar");
                duxContainerTitleBar4 = null;
            }
            duxContainerTitleBar4.k = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
            duxContainerTitleBar4.l = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
            duxContainerTitleBar4.f7520m = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
            duxContainerTitleBar4.n = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
            ImageView imageView = duxContainerTitleBar4.f;
            if (imageView != null) {
                imageView.setColorFilter(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
            ImageView imageView2 = duxContainerTitleBar4.g;
            if (imageView2 != null) {
                imageView2.setColorFilter(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
            ImageView imageView3 = duxContainerTitleBar4.i;
            if (imageView3 != null) {
                imageView3.setColorFilter(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
            DuxContainerTitleBar duxContainerTitleBar5 = titleBarWithBoxWidget4.A;
            if (duxContainerTitleBar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDuxTitleBar");
                duxContainerTitleBar5 = null;
            }
            DuxContainerTitleBar duxContainerTitleBar6 = titleBarWithBoxWidget4.A;
            if (duxContainerTitleBar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDuxTitleBar");
                duxContainerTitleBar6 = null;
            }
            Drawable drawable2 = ContextCompat.getDrawable(duxContainerTitleBar6.getContext(), R.drawable.__res_0x7f0829f6);
            if (drawable2 == null) {
                ImageView imageView4 = duxContainerTitleBar5.f;
                if (imageView4 != null) {
                    imageView4.setVisibility(4);
                }
                ImageView imageView5 = duxContainerTitleBar5.f;
                if (imageView5 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView5, null);
                }
            } else {
                ImageView imageView6 = duxContainerTitleBar5.f;
                if (imageView6 != null) {
                    imageView6.setVisibility(0);
                }
            }
            ImageView imageView7 = duxContainerTitleBar5.f;
            if (imageView7 != null) {
                imageView7.setImageDrawable(drawable2);
            }
            ImageView imageView8 = duxContainerTitleBar5.g;
            if (imageView8 != null) {
                imageView8.setVisibility(4);
            }
            ImageView imageView9 = duxContainerTitleBar5.g;
            if (imageView9 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView9, null);
            }
            ImageView imageView10 = duxContainerTitleBar5.g;
            if (imageView10 != null) {
                imageView10.setImageDrawable(null);
            }
            ImageView imageView11 = duxContainerTitleBar5.i;
            if (imageView11 != null) {
                imageView11.setVisibility(0);
            }
            ImageView imageView12 = duxContainerTitleBar5.i;
            if (imageView12 != null) {
                imageView12.setImageDrawable(drawableMutate);
            }
            DuxContainerTitleBar duxContainerTitleBar7 = titleBarWithBoxWidget4.A;
            if (duxContainerTitleBar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDuxTitleBar");
                duxContainerTitleBar7 = null;
            }
            duxContainerTitleBar7.getTitleView().setLines(1);
            DuxContainerTitleBar duxContainerTitleBar8 = titleBarWithBoxWidget4.A;
            if (duxContainerTitleBar8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDuxTitleBar");
                duxContainerTitleBar8 = null;
            }
            duxContainerTitleBar8.getTitleView().setEllipsize(TextUtils.TruncateAt.END);
            DuxContainerTitleBar duxContainerTitleBar9 = titleBarWithBoxWidget4.A;
            if (duxContainerTitleBar9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDuxTitleBar");
                duxContainerTitleBar9 = null;
            }
            final CheckableImageView checkableImageView = new CheckableImageView(duxContainerTitleBar9.getContext(), null);
            AhaUtil.Companion.getClass();
            int iLIZ = C1865690yXc.LIZ(10.0f);
            DuxContainerTitleBar duxContainerTitleBar10 = titleBarWithBoxWidget4.A;
            if (duxContainerTitleBar10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDuxTitleBar");
                duxContainerTitleBar10 = null;
            }
            FrameLayout endContainer = duxContainerTitleBar10.getEndContainer();
            if (endContainer != null) {
                endContainer.setPadding(iLIZ, iLIZ, iLIZ, iLIZ);
            }
            DuxContainerTitleBar duxContainerTitleBar11 = titleBarWithBoxWidget4.A;
            if (duxContainerTitleBar11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDuxTitleBar");
                duxContainerTitleBar11 = null;
            }
            FrameLayout endContainer2 = duxContainerTitleBar11.getEndContainer();
            if (endContainer2 != null) {
                endContainer2.setVisibility(0);
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            Context context = titleBarWithBoxWidget4.a;
            checkableImageView.setImageDrawable(C831790WdK.LIZ(context, R.drawable.__res_0x7f082f13, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary)));
            DuxContainerTitleBar duxContainerTitleBar12 = titleBarWithBoxWidget4.A;
            if (duxContainerTitleBar12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDuxTitleBar");
                duxContainerTitleBar12 = null;
            }
            FrameLayout endContainer3 = duxContainerTitleBar12.getEndContainer();
            if (endContainer3 != null) {
                endContainer3.addView(checkableImageView, layoutParams);
            }
            DuxContainerTitleBar duxContainerTitleBar13 = titleBarWithBoxWidget4.A;
            if (duxContainerTitleBar13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDuxTitleBar");
                duxContainerTitleBar13 = null;
            }
            final FrameLayout endContainer4 = duxContainerTitleBar13.getEndContainer();
            Intrinsics.checkNotNull(endContainer4);
            final ChallengeDetailParam challengeDetailParam2 = titleBarWithBoxWidget4.LJIJI().b;
            titleBarWithBoxWidget4.C = new C1330160kbr(endContainer4, checkableImageView, challengeDetailParam2) { // from class: X.0kbu
                @Override // X.C1330160kbr
                public final void LJ() {
                    Drawable drawableLIZ;
                    if (this.f3203m) {
                        drawableLIZ = C831790WdK.LIZ(this.a.getContext(), R.drawable.__res_0x7f082f0c, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.getContext(), R.color.Secondary));
                    } else {
                        drawableLIZ = C831790WdK.LIZ(this.a.getContext(), R.drawable.__res_0x7f082f13, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.getContext(), R.color.TextPrimary));
                    }
                    this.b.setImageDrawable(drawableLIZ);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(endContainer4, checkableImageView, null, challengeDetailParam2, 1);
                    Intrinsics.checkNotNullParameter(endContainer4, "container");
                    Intrinsics.checkNotNullParameter(checkableImageView, "collectIv");
                }
            };
            DuxContainerTitleBar duxContainerTitleBar14 = titleBarWithBoxWidget4.A;
            if (duxContainerTitleBar14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDuxTitleBar");
                duxContainerTitleBar14 = null;
            }
            ImageView startButton0 = duxContainerTitleBar14.getStartButton0();
            if (startButton0 != null) {
                startButton0.setContentDescription("返回");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(startButton0, new View.OnClickListener() { // from class: X.04kO
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        ViewEventTracker.onViewClick(view3);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view3);
                        } else {
                            OperateMonitor.onClick(view3, ViewOnClickListenerC1227304kO.class.getName());
                            LIZ(this, view3);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1227304kO viewOnClickListenerC1227304kO, View view3) {
                        viewOnClickListenerC1227304kO.getClass();
                        Context context2 = view3.getContext();
                        if (context2 instanceof Activity) {
                            ((Activity) context2).finish();
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC1227304kO.toString() + ',' + view3.getClass().getSimpleName() + ',' + v2.LIZ());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.ui.tit1.TitleBarWithBoxWidget$initDuxTitleBar$1$1", "com_ss_android_ugc_aweme_challenge_ui_title_TitleBarWithBoxWidget$initDuxTitleBar$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            titleBarWithBoxWidget4.H = new ChallengeShareDelegate(view2, R.id.mxw);
            DuxContainerTitleBar duxContainerTitleBar15 = titleBarWithBoxWidget4.A;
            if (duxContainerTitleBar15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDuxTitleBar");
                duxContainerTitleBar15 = null;
            }
            duxContainerTitleBar15.getTitleView().setVisibility(4);
            DuxContainerTitleBar duxContainerTitleBar16 = titleBarWithBoxWidget4.A;
            if (duxContainerTitleBar16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDuxTitleBar");
                duxContainerTitleBar16 = null;
            }
            FrameLayout endContainer5 = duxContainerTitleBar16.getEndContainer();
            if (endContainer5 != null) {
                endContainer5.setVisibility(4);
            }
        } else {
            DuxContainerTitleBar duxContainerTitleBar17 = titleBarWithBoxWidget4.A;
            if (duxContainerTitleBar17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDuxTitleBar");
                duxContainerTitleBar17 = null;
            }
            duxContainerTitleBar17.setVisibility(8);
            ((TitleBarWithBoxWidget) aObjectS131S0300000_28.l0).H = new ChallengeShareDelegate((View) aObjectS131S0300000_28.l1, -1);
            TitleBarWithBoxWidget titleBarWithBoxWidget5 = (TitleBarWithBoxWidget) aObjectS131S0300000_28.l0;
            final LinearLayout linearLayout = titleBarWithBoxWidget5.B;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTitleBarCollectButtonContainer");
                linearLayout = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aObjectS131S0300000_28.l1, R.id._0m8_res_0x7f0aad78);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            final CheckableImageView checkableImageView2 = (CheckableImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            final ChallengeDetailParam challengeDetailParam3 = ((TitleBarWithBoxWidget) aObjectS131S0300000_28.l0).LJIJI().b;
            titleBarWithBoxWidget5.C = new C1330160kbr(linearLayout, checkableImageView2, challengeDetailParam3) { // from class: X.0kbo
                @Override // X.C1330160kbr
                public final void LJ() {
                    int i2;
                    CheckableImageView checkableImageView3 = this.b;
                    if (this.f3203m) {
                        i2 = R.drawable.__res_0x7f080f80;
                    } else {
                        i2 = R.drawable.__res_0x7f080f7f;
                    }
                    checkableImageView3.setImageResource(i2);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(linearLayout, checkableImageView2, null, challengeDetailParam3, 1);
                    Intrinsics.checkNotNullParameter(linearLayout, "container");
                    Intrinsics.checkNotNullParameter(checkableImageView2, "collectIv");
                }
            };
        }
        ChallengeDetailParam challengeDetailParam4 = ((TitleBarWithBoxWidget) aObjectS131S0300000_28.l0).w;
        if (challengeDetailParam4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChallengeDetailParam");
            challengeDetailParam4 = null;
        }
        if (challengeDetailParam4.getPopUpSharePanel() && (challengeShareDelegate = ((TitleBarWithBoxWidget) aObjectS131S0300000_28.l0).H) != null) {
            challengeShareDelegate.j2();
        }
        BlurView blurView = ((TitleBarWithBoxWidget) aObjectS131S0300000_28.l0).u;
        if (blurView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBlurView");
            blurView = null;
        }
        ChallengeDetailParam challengeDetailParam5 = ((TitleBarWithBoxWidget) aObjectS131S0300000_28.l0).w;
        if (challengeDetailParam5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChallengeDetailParam");
            challengeDetailParam5 = null;
        }
        if (!C1330030kbe.LIZJ(challenge, challengeDetailParam5)) {
            i = 0;
        }
        blurView.setVisibility(i);
        List<ShowItemsStruct> list = challenge.showItems;
        if ((list == null || list.isEmpty()) && (view = (View) aObjectS131S0300000_28.l2) != null) {
            view.setVisibility(0);
        }
        DmtTextView dmtTextView = ((TitleBarWithBoxWidget) aObjectS131S0300000_28.l0).s;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("namedTitleText");
            dmtTextView = null;
        }
        String challengeName = challenge.getChallengeName();
        if (challengeName == null) {
            challengeName = "";
        }
        dmtTextView.setText(challengeName);
        C1330160kbr c1330160kbr = ((TitleBarWithBoxWidget) aObjectS131S0300000_28.l0).C;
        if (c1330160kbr != null) {
            EventBusWrapper.unregister(c1330160kbr);
        }
        C1330160kbr c1330160kbr2 = ((TitleBarWithBoxWidget) aObjectS131S0300000_28.l0).C;
        if (c1330160kbr2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCollectButtonBlock");
            c1330160kbr2 = null;
        }
        EventBusWrapper.register(c1330160kbr2);
        Challenge challenge2 = ((TitleBarWithBoxWidget) aObjectS131S0300000_28.l0).v;
        if (challenge2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChallenge");
            challenge2 = null;
        }
        ChallengeDetailParam challengeDetailParam6 = ((TitleBarWithBoxWidget) aObjectS131S0300000_28.l0).w;
        if (challengeDetailParam6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChallengeDetailParam");
            challengeDetailParam6 = null;
        }
        if (C1330030kbe.LIZJ(challenge2, challengeDetailParam6)) {
            TitleBarWithBoxWidget titleBarWithBoxWidget6 = (TitleBarWithBoxWidget) aObjectS131S0300000_28.l0;
            if (titleBarWithBoxWidget6.G) {
                DuxContainerTitleBar duxContainerTitleBar18 = titleBarWithBoxWidget6.A;
                if (duxContainerTitleBar18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDuxTitleBar");
                    duxContainerTitleBar18 = null;
                }
                TextView titleView = duxContainerTitleBar18.getTitleView();
                if (titleView != null) {
                    titleView.setVisibility(0);
                }
                DuxContainerTitleBar duxContainerTitleBar19 = ((TitleBarWithBoxWidget) aObjectS131S0300000_28.l0).A;
                if (duxContainerTitleBar19 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDuxTitleBar");
                    duxContainerTitleBar19 = null;
                }
                TextView titleView2 = duxContainerTitleBar19.getTitleView();
                if (titleView2 != null) {
                    titleView2.setAlpha(0.0f);
                }
                DuxContainerTitleBar duxContainerTitleBar20 = ((TitleBarWithBoxWidget) aObjectS131S0300000_28.l0).A;
                if (duxContainerTitleBar20 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDuxTitleBar");
                    duxContainerTitleBar20 = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append('#');
                Challenge challenge3 = ((TitleBarWithBoxWidget) aObjectS131S0300000_28.l0).v;
                if (challenge3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mChallenge");
                    challenge3 = null;
                }
                sb.append(challenge3.getChallengeName());
                duxContainerTitleBar20.setTitle(StringBuilderCache.release(sb));
            } else {
                DmtTextView dmtTextView2 = titleBarWithBoxWidget6.x;
                if (dmtTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTitleText");
                    dmtTextView2 = null;
                }
                dmtTextView2.setVisibility(0);
                DmtTextView dmtTextView3 = ((TitleBarWithBoxWidget) aObjectS131S0300000_28.l0).x;
                if (dmtTextView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTitleText");
                    dmtTextView3 = null;
                }
                dmtTextView3.setAlpha(0.0f);
                DmtTextView dmtTextView4 = ((TitleBarWithBoxWidget) aObjectS131S0300000_28.l0).x;
                if (dmtTextView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTitleText");
                    dmtTextView4 = null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('#');
                Challenge challenge4 = ((TitleBarWithBoxWidget) aObjectS131S0300000_28.l0).v;
                if (challenge4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mChallenge");
                    challenge4 = null;
                }
                sb2.append(challenge4.getChallengeName());
                dmtTextView4.setText(StringBuilderCache.release(sb2));
            }
        }
        Challenge challenge5 = ((TitleBarWithBoxWidget) aObjectS131S0300000_28.l0).v;
        if (challenge5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChallenge");
            challenge5 = null;
        }
        ChallengeDetailParam challengeDetailParam7 = ((TitleBarWithBoxWidget) aObjectS131S0300000_28.l0).w;
        if (challengeDetailParam7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChallengeDetailParam");
            challengeDetailParam7 = null;
        }
        if (C1330020kbd.LIZ(challenge5, challengeDetailParam7) && C1330030kbe.LIZIZ(challenge5, challengeDetailParam7)) {
            TitleBarWithBoxWidget titleBarWithBoxWidget7 = (TitleBarWithBoxWidget) aObjectS131S0300000_28.l0;
            if (titleBarWithBoxWidget7.G) {
                DuxContainerTitleBar duxContainerTitleBar21 = titleBarWithBoxWidget7.A;
                if (duxContainerTitleBar21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDuxTitleBar");
                    duxContainerTitleBar21 = null;
                }
                FrameLayout endContainer6 = duxContainerTitleBar21.getEndContainer();
                if (endContainer6 != null) {
                    endContainer6.setVisibility(0);
                }
                DuxContainerTitleBar duxContainerTitleBar22 = ((TitleBarWithBoxWidget) aObjectS131S0300000_28.l0).A;
                if (duxContainerTitleBar22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDuxTitleBar");
                    duxContainerTitleBar22 = null;
                }
                FrameLayout endContainer7 = duxContainerTitleBar22.getEndContainer();
                if (endContainer7 != null) {
                    endContainer7.setAlpha(0.0f);
                }
                DuxContainerTitleBar duxContainerTitleBar23 = ((TitleBarWithBoxWidget) aObjectS131S0300000_28.l0).A;
                if (duxContainerTitleBar23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDuxTitleBar");
                    duxContainerTitleBar23 = null;
                }
                FrameLayout endContainer8 = duxContainerTitleBar23.getEndContainer();
                if (endContainer8 != null) {
                    endContainer8.setClickable(false);
                }
            } else {
                LinearLayout linearLayout2 = titleBarWithBoxWidget7.B;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTitleBarCollectButtonContainer");
                    linearLayout2 = null;
                }
                linearLayout2.setVisibility(0);
                LinearLayout linearLayout3 = ((TitleBarWithBoxWidget) aObjectS131S0300000_28.l0).B;
                if (linearLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTitleBarCollectButtonContainer");
                    linearLayout3 = null;
                }
                linearLayout3.setAlpha(0.0f);
            }
        }
        TitleBarWithBoxWidget titleBarWithBoxWidget8 = (TitleBarWithBoxWidget) aObjectS131S0300000_28.l0;
        View view3 = (View) aObjectS131S0300000_28.l1;
        titleBarWithBoxWidget8.getClass();
        if (challenge.useUpdateVersion().booleanValue()) {
            View view4 = titleBarWithBoxWidget8.y;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNormalSearch");
                view4 = null;
            }
            view4.setVisibility(8);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.c_a_res_0x7f0a19bc);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setContentDescription("搜索");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(titleBarWithBoxWidget8, 1537));
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
            View view5 = titleBarWithBoxWidget8.z;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mShareBtnShadow");
                view5 = null;
            }
            view5.setVisibility(0);
            AppCompatImageView appCompatImageView = titleBarWithBoxWidget8.n;
            if (appCompatImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBackBtn");
                appCompatImageView = null;
            }
            appCompatImageView.setVisibility(8);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.bjp);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setContentDescription("返回");
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, iArr);
                titleBarWithBoxWidget8.LJIJI().x = iArr[1] + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getMeasuredHeight();
            }
            AppCompatImageView appCompatImageView2 = titleBarWithBoxWidget8.o;
            if (appCompatImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mShareBtn");
                appCompatImageView2 = null;
            }
            ViewGroup.LayoutParams layoutParams2 = appCompatImageView2.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = (int) UIUtils.dip2Px(titleBarWithBoxWidget8.a, 26.0f);
                layoutParams2.height = (int) UIUtils.dip2Px(titleBarWithBoxWidget8.a, 26.0f);
            }
            AppCompatImageView appCompatImageView3 = titleBarWithBoxWidget8.o;
            if (appCompatImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mShareBtn");
                appCompatImageView3 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatImageView3, layoutParams2);
            if (titleBarWithBoxWidget8.LJIJI().C) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                AppCompatImageView appCompatImageView4 = titleBarWithBoxWidget8.o;
                if (appCompatImageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mShareBtn");
                    appCompatImageView4 = null;
                }
                appCompatImageView4.setVisibility(8);
                View view6 = titleBarWithBoxWidget8.z;
                if (view6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mShareBtnShadow");
                    view6 = null;
                }
                view6.setVisibility(8);
                return;
            }
            return;
        }
        AppCompatImageView appCompatImageView5 = titleBarWithBoxWidget8.n;
        if (appCompatImageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBackBtn");
            appCompatImageView5 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(appCompatImageView5, R.id.back_btn);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getVisibility() == 0) {
            int[] iArr2 = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, iArr2);
            titleBarWithBoxWidget8.LJIJI().x = iArr2[1] + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getMeasuredHeight();
        }
        if (!titleBarWithBoxWidget8.LJIJI().C) {
            return;
        }
        View view7 = titleBarWithBoxWidget8.y;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNormalSearch");
            view7 = null;
        }
        view7.setVisibility(8);
        AppCompatImageView appCompatImageView6 = titleBarWithBoxWidget8.o;
        if (appCompatImageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mShareBtn");
            appCompatImageView6 = null;
        }
        appCompatImageView6.setVisibility(8);
    }

    public AObjectS131S0300000_28(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
