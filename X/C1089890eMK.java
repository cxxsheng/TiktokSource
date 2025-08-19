package X;

import Y.ACListenerS16S0400000_24;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.ActivityUtil;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.im.infra.utils.ImFrescoUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.SharePlatformServiceImpl;
import com.ss.android.ugc.aweme.im.abtest.IMShareToDailyTrackFixSetting;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.share.abtest.IMAbSharePanelVerticalExp;
import com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.bean.ShareFunctionFontStyle;
import com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.bean.ShareFunctionStyle;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.share.service.IShareFeedService;
import com.ss.android.ugc.aweme.sharefeed.impl.ShareFeedImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0eMK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1089890eMK extends RecyclerView.Adapter<C1089950eMQ> implements InterfaceC1090170eMm {
    public final C1089860eMH a;
    public final C1089740eM5 b;
    public final RecyclerView c;
    public int d = 1;
    public final List<C1089970eMS> e = new ArrayList();
    public InterfaceC1090190eMo f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.e).size();
    }

    public final boolean LLLLIL() {
        if (this.d == 1) {
            C1089740eM5 c1089740eM5 = this.b;
            if (c1089740eM5 == null || c1089740eM5.e) {
                return false;
            }
        } else {
            C1089740eM5 c1089740eM52 = this.b;
            if (c1089740eM52 == null || c1089740eM52.f) {
                return false;
            }
        }
        return true;
    }

    public final void setData(List<C1089970eMS> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ((ArrayList) this.e).clear();
        ((ArrayList) this.e).addAll(data);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        List<String> list;
        SharePackage sharePackage;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder.getAdapterPosition() < ((ArrayList) this.e).size()) {
            C1089970eMS c1089970eMS = (C1089970eMS) ((ArrayList) this.e).get(holder.getAdapterPosition());
            String strLJII = c1089970eMS.LIZ.LJII();
            C1089740eM5 c1089740eM5 = this.b;
            SharePackage sharePackage2 = null;
            if (c1089740eM5 != null) {
                list = c1089740eM5.d;
            } else {
                list = null;
            }
            if (list != null && list.contains(strLJII)) {
                return;
            }
            int adapterPosition = holder.getAdapterPosition() + 1;
            C1089860eMH c1089860eMH = this.a;
            if (c1089860eMH != null && (sharePackage = c1089860eMH.LIZIZ) != null) {
                C1089740eM5 c1089740eM52 = this.b;
                if (c1089740eM52 == null || (str = c1089740eM52.b) == null) {
                    str = "";
                }
                AbstractC1089880eMJ abstractC1089880eMJ = c1089970eMS.LIZ;
                String strLJI = abstractC1089880eMJ.LIZLLL;
                if (strLJI == null) {
                    strLJI = abstractC1089880eMJ.LJI();
                }
                if (this.d == 1) {
                    str2 = "row2";
                } else {
                    str2 = "row3";
                }
                new C1848580y61(sharePackage, str, strLJI, adapterPosition, str2, LLLLIL(), null, 132).report();
            }
            IShareFeedService iShareFeedServiceLJJI = ShareFeedImpl.LJJI();
            C1089860eMH c1089860eMH2 = this.a;
            if (c1089860eMH2 != null) {
                sharePackage2 = c1089860eMH2.LIZIZ;
            }
            iShareFeedServiceLJJI.LJIIJ("show", strLJII, sharePackage2, LLLLIL());
            if (list == null) {
                return;
            }
            list.add(strLJII);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1fb0, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1089950eMQ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a, this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        Context activityIfNecessary;
        Integer numLJFF;
        int i2;
        Integer numValueOf;
        boolean z;
        int i3;
        boolean z2;
        Fragment fragment;
        C1089950eMQ holder = (C1089950eMQ) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1089970eMS item = (C1089970eMS) ((ArrayList) this.e).get(i);
        holder.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        C1089860eMH c1089860eMH = holder.b;
        if (c1089860eMH == null || (fragment = c1089860eMH.LJIJJ) == null || (activityIfNecessary = fragment.getContext()) == null) {
            activityIfNecessary = ActivityUtil.getActivityIfNecessary(holder.a.getContext());
        }
        if (activityIfNecessary instanceof Activity) {
            AbstractC1089880eMJ abstractC1089880eMJ = item.LIZ;
            View view = holder.a;
            Activity activity = (Activity) activityIfNecessary;
            abstractC1089880eMJ.getClass();
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(activity, "activity");
            abstractC1089880eMJ.LJ = SharePlatformServiceImpl.LJIIJJI().LJFF(activity, view, abstractC1089880eMJ.LIZ.LJ);
        }
        C1089860eMH c1089860eMH2 = holder.b;
        if (c1089860eMH2 != null && c1089860eMH2.LJJ) {
            C1089980eMT c1089980eMT = IMAbSharePanelVerticalExp.LIZ;
            if (!IMAbSharePanelVerticalExp.LIZJ(c1089860eMH2.LIZ, c1089860eMH2.LJIIIIZZ)) {
                View view2 = holder.a;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.x05);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.x3a);
                Context context = view2.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                if (!ZoomUtils.LJIIIZ(context)) {
                    if (C20647415k5.LIZIZ.enableElderMode()) {
                        ShareFunctionFontStyle shareFunctionFontStyle = item.LIZJ;
                        if (shareFunctionFontStyle == ShareFunctionFontStyle.NORMAL) {
                            C20647315k4.LIZLLL(view2, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 105, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                            if (textView != null) {
                                C20647315k4.LIZJ(textView, Float.valueOf(18.0f));
                            }
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                            }
                        } else if (shareFunctionFontStyle == ShareFunctionFontStyle.THREE_LINE) {
                            C20647315k4.LIZLLL(view2, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 94, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                            if (textView != null) {
                                C20647315k4.LIZJ(textView, Float.valueOf(16.0f));
                            }
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                            }
                        }
                    } else {
                        float bigFontScale = PlatformAbility.LIZIZ.getShare().getBigFontScale();
                        if (bigFontScale == 1.15f) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            C1089860eMH c1089860eMH3 = holder.b;
                            if (c1089860eMH3 != null && c1089860eMH3.LJIL) {
                                C20647315k4.LIZLLL(view2, null, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                            } else {
                                C20647315k4.LIZLLL(view2, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 76, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 92, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                    C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                                }
                            }
                            if (textView != null) {
                                C20647315k4.LIZJ(textView, Float.valueOf(14.0f));
                            }
                        } else if (bigFontScale == 1.3f) {
                            ShareFunctionFontStyle shareFunctionFontStyle2 = item.LIZJ;
                            if (shareFunctionFontStyle2 == ShareFunctionFontStyle.NORMAL) {
                                C1089860eMH c1089860eMH4 = holder.b;
                                if (c1089860eMH4 != null && c1089860eMH4.LJIL) {
                                    if (textView != null) {
                                        C20647315k4.LIZJ(textView, Float.valueOf(14.0f));
                                    }
                                } else {
                                    C20647315k4.LIZLLL(view2, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 101, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                                    if (textView != null) {
                                        C20647315k4.LIZJ(textView, Float.valueOf(15.0f));
                                    }
                                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                        C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                                    }
                                }
                            } else if (shareFunctionFontStyle2 == ShareFunctionFontStyle.THREE_LINE) {
                                C20647315k4.LIZLLL(view2, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 94, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                                if (textView != null) {
                                    C20647315k4.LIZJ(textView, Float.valueOf(16.0f));
                                }
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                    C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                                }
                            }
                        }
                    }
                }
            }
        }
        ShareFunctionStyle shareFunctionStyle = item.LIZIZ;
        int[] iArr = C1089930eMO.LIZ;
        Integer numValueOf2 = null;
        switch (iArr[shareFunctionStyle.ordinal()]) {
            case 1:
            case 2:
            case 3:
                numLJFF = item.LIZ.LJFF();
                break;
            case 4:
                numLJFF = item.LIZ.LJIIJ();
                break;
            case 5:
                numLJFF = item.LIZ.LJIIIZ();
                break;
            case 6:
                numLJFF = null;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        switch (iArr[item.LIZIZ.ordinal()]) {
            case 1:
            case 4:
                C1089860eMH c1089860eMH5 = holder.b;
                if ((c1089860eMH5 != null && c1089860eMH5.LJII) || TiktokSkinHelper.isNightMode()) {
                    i3 = item.LIZ.LJI;
                } else {
                    i3 = item.LIZ.LJFF;
                }
                numValueOf2 = Integer.valueOf(i3);
                break;
            case 2:
                numValueOf2 = item.LIZ.LJ();
                break;
            case 3:
                numValueOf2 = Integer.valueOf(R.color.white);
                break;
            case 5:
            case 6:
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (numLJFF != null) {
            numLJFF.intValue();
            Drawable drawable = ContextCompat.getDrawable(holder.a.getContext(), numLJFF.intValue());
            if (drawable != null) {
                DrawableCompat.wrap(drawable);
                drawable.mutate();
                if (numValueOf2 != null) {
                    numValueOf2.intValue();
                    DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(holder.a.getContext(), numValueOf2.intValue()));
                }
                holder.d.setImageDrawable(drawable);
            }
        }
        switch (iArr[item.LIZIZ.ordinal()]) {
            case 1:
            case 2:
            case 4:
                C1089860eMH c1089860eMH6 = holder.b;
                if (c1089860eMH6 != null && c1089860eMH6.LJII) {
                    i2 = R.drawable.im_share_function_bg_night;
                } else {
                    i2 = R.drawable.im_share_function_bg;
                }
                numValueOf = Integer.valueOf(i2);
                break;
            case 3:
                numValueOf = item.LIZ.LIZLLL();
                break;
            case 5:
                numValueOf = 0;
                break;
            case 6:
                numValueOf = 0;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (numValueOf != null) {
            holder.d.setBackgroundResource(numValueOf.intValue());
        }
        ShareFunctionStyle shareFunctionStyle2 = item.LIZIZ;
        ShareFunctionStyle shareFunctionStyle3 = ShareFunctionStyle.ONLINE_ICON;
        if (shareFunctionStyle2 == shareFunctionStyle3) {
            C1089860eMH c1089860eMH7 = holder.b;
            if (c1089860eMH7 != null && c1089860eMH7.LJII) {
                z = true;
            } else {
                z = false;
            }
            if (z || TiktokSkinHelper.isNightMode()) {
                ImFrescoUtils.INSTANCE.bindImage(holder.d, item.LIZ.LIZJ, "ShareFunctionViewHolder");
            } else {
                ImFrescoUtils.INSTANCE.bindImage(holder.d, item.LIZ.LIZIZ, "ShareFunctionViewHolder");
            }
        }
        ShareFunctionStyle shareFunctionStyle4 = item.LIZIZ;
        if (shareFunctionStyle4 != ShareFunctionStyle.LOCAL_ICON && shareFunctionStyle4 != shareFunctionStyle3) {
            float f = 14;
            Integer num = 14;
            holder.d.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, num.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        } else {
            holder.d.setPadding(0, 0, 0, 0);
            if (item.LIZIZ == shareFunctionStyle3) {
                GenericDraweeHierarchy hierarchy = holder.d.getHierarchy();
                hierarchy.setRoundingParams(RoundingParams.asCircle());
                holder.d.setHierarchy(hierarchy);
            }
        }
        TextView textView2 = holder.e;
        AbstractC1089880eMJ abstractC1089880eMJ2 = item.LIZ;
        String strLJI = abstractC1089880eMJ2.LIZLLL;
        if (strLJI == null) {
            strLJI = abstractC1089880eMJ2.LJI();
        }
        textView2.setText(strLJI);
        C1089860eMH c1089860eMH8 = holder.b;
        if (c1089860eMH8 != null && c1089860eMH8.LJII) {
            holder.e.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(holder.a.getContext(), R.color.__res_0x7f0610cf));
        }
        if (item.LIZ.LIZJ()) {
            holder.a.setAlpha(1.0f);
        } else {
            holder.a.setAlpha(0.34f);
        }
        View view3 = holder.a;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS16S0400000_24(view3, item, holder, activityIfNecessary, 15));
        TimonTransmit.android_view_View_post(holder.a, new Runnable() { // from class: X.0eMR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LinearLayoutManager linearLayoutManager;
                int iFindLastVisibleItemPosition;
                InterfaceC1090190eMo interfaceC1090190eMo;
                if (C1089900eML.c > 0) {
                    RecyclerView recyclerView = this.a.c;
                    RecyclerView.LayoutManager layoutManager = null;
                    if (recyclerView != null) {
                        layoutManager = recyclerView.getLayoutManager();
                    }
                    if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                        if (linearLayoutManager.getStackFromEnd()) {
                            iFindLastVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                        } else {
                            iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                        }
                        if (iFindLastVisibleItemPosition == i && (interfaceC1090190eMo = this.a.f) != null) {
                            interfaceC1090190eMo.LIZ();
                        }
                    }
                }
            }
        });
    }

    public C1089890eMK(C1089860eMH c1089860eMH, C1089740eM5 c1089740eM5, RecyclerView recyclerView) {
        this.a = c1089860eMH;
        this.b = c1089740eM5;
        this.c = recyclerView;
    }

    @Override // X.InterfaceC1090170eMm
    public final void LLJL(Context context, C1089970eMS data, int i, boolean z) {
        SharePackage sharePackage;
        String strLJII;
        SharePackage sharePackage2;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        AbstractC1089880eMJ abstractC1089880eMJ = data.LIZ;
        String strLJI = abstractC1089880eMJ.LIZLLL;
        if (strLJI == null) {
            strLJI = abstractC1089880eMJ.LJI();
        }
        C1089860eMH c1089860eMH = this.a;
        if (c1089860eMH != null && (sharePackage2 = c1089860eMH.LIZIZ) != null) {
            C1089740eM5 c1089740eM5 = this.b;
            if (c1089740eM5 == null || (str = c1089740eM5.b) == null) {
                str = "";
            }
            int i2 = i + 1;
            if (this.d == 1) {
                str2 = "row2";
            } else {
                str2 = "row3";
            }
            new C1848570y60(sharePackage2, str, strLJI, i2, str2, LLLLIL(), true, "select", null, 516).report();
        }
        C1089860eMH c1089860eMH2 = this.a;
        if (c1089860eMH2 != null && (sharePackage = c1089860eMH2.LIZIZ) != null) {
            if (((Boolean) IMShareToDailyTrackFixSetting.LIZ.getValue()).booleanValue()) {
                strLJII = data.LIZ.LJIIIIZZ();
            } else {
                strLJII = data.LIZ.LJII();
            }
            IImShareCallback iImShareCallback = this.a.LJ;
            if (iImShareCallback != null) {
                iImShareCallback.onChannelShare(strLJII, z, sharePackage, context);
            }
        }
    }
}
