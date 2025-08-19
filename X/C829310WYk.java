package X;

import Y.ACListenerS19S0200000_6;
import Y.ACListenerS7S0300000_6;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.GridLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.tab.util.ViewExtKt;
import com.ss.android.ugc.aweme.pad_impl.sidebar.controller.PadSideBarController;
import com.ss.android.ugc.aweme.pad_impl.sidebar.mob.PadSideBarGameShowOrClick;
import com.ss.android.ugc.aweme.pad_impl.sidebar.view.base.BaseSideBarItemView;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WYk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C829310WYk extends BaseSideBarItemView implements InterfaceC828980WXd<C829320WYl> {
    public final C849860XFl d;
    public Map<Integer, View> e;
    public C829320WYl f;
    public View.OnClickListener g;

    @Override // X.InterfaceC828980WXd
    public final void LLI(int i, Integer num) {
    }

    @Override // X.InterfaceC828980WXd
    public final void updateSubTitle(String str) {
    }

    @Override // X.InterfaceC828980WXd
    public final AbstractC829770Wa4 LLJJJ() {
        return C829780Wa5.LIZ;
    }

    @Override // X.InterfaceC828980WXd
    public View getBubbleAnchorView() {
        return C829000WXf.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.sidebar.view.base.BaseSideBarItemView
    public final void D1() {
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2078, this);
    }

    @Override // X.InterfaceC828980WXd
    public final boolean LL(String subTitle) {
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        return false;
    }

    @Override // X.InterfaceC828980WXd
    public void setClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.g = listener;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C829310WYk(C849860XFl sContext) {
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        Context context = sContext.LIZ.getContext();
        Intrinsics.checkNotNull(context);
        super(context, null, 0);
        this.d = sContext;
        this.e = new LinkedHashMap();
    }

    @Override // X.InterfaceC828980WXd
    public final void updateDotTip(boolean z) {
        int i;
        DuxBadgeView duxBadgeView = (DuxBadgeView) H1(R.id.gac);
        if (duxBadgeView != null) {
            duxBadgeView.setMode(1);
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            duxBadgeView.setVisibility(i);
        }
    }

    public final View H1(int i) {
        if (this.e == null) {
            this.e = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.e.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.e.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.sidebar.view.base.BaseSideBarItemView, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.si.v.gam.PadGameCellView", "com_ss_android_ugc_aweme_pad_impl_sidebar_view_game_PadGameCellView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void I1(C829330WYm c829330WYm) {
        String str;
        PadSideBarGameShowOrClick interact = PadSideBarGameShowOrClick.MP_CLICK;
        String strLIZ = c829330WYm.LIZ();
        String strLIZJ = c829330WYm.LIZJ();
        Intrinsics.checkNotNullParameter(interact, "interact");
        int i = C0ULH.LIZ[interact.ordinal()];
        if (i != 1) {
            if (i == 2) {
                str = "mp_show";
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            str = "mp_click";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_game");
        eventMapBuilderNewBuilder.appendParam("mp_id", strLIZ);
        eventMapBuilderNewBuilder.appendParam("mp_name", strLIZJ);
        eventMapBuilderNewBuilder.appendParam("launch_from", "pad_solid_entrance");
        eventMapBuilderNewBuilder.appendParam("location", "game");
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "021042");
        String str2 = "";
        eventMapBuilderNewBuilder.appendParam("mp_gid", "");
        eventMapBuilderNewBuilder.appendParam("group_id", "");
        eventMapBuilderNewBuilder.appendParam("if_dou", 0);
        eventMapBuilderNewBuilder.appendParam("ad_id", "");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.sidebar.mob.PadSideBarMobHelper", "com.ss.android.ugc.aweme.pad_impl.sidebar.mob.PadSideBarMobHelper", "mobMPShowOrClick", "(Lcom/ss/android/ugc/aweme/pad_impl/sidebar/mob/PadSideBarGameShowOrClick;Ljava/lang/String;Ljava/lang/String;)V", "0");
        String strLIZLLL = c829330WYm.LIZLLL();
        if (strLIZLLL != null) {
            str2 = strLIZLLL;
        }
        LJJLIIIJJIZ(null, str2);
    }

    @Override // X.InterfaceC828980WXd
    public final void updateData(C829320WYl c829320WYl) {
        int iLIZJ;
        int size;
        String strLIZJ;
        String strLIZIZ;
        C829320WYl data = c829320WYl;
        Intrinsics.checkNotNullParameter(data, "data");
        this.f = data;
        H1(R.id.sx5);
        C829340WYn c829340WYnLJ = data.LJ();
        if (c829340WYnLJ != null) {
            if (this.d.LIZIZ) {
                strLIZIZ = c829340WYnLJ.LIZ();
            } else {
                strLIZIZ = c829340WYnLJ.LIZIZ();
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) strLIZIZ);
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_XY);
            lightenImageRequestBuilderLoad.callerId(this.d.LIZJ);
            lightenImageRequestBuilderLoad.loadBitmap(new ImageLoadListener() { // from class: X.0WTh
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onProgress(float f) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCanceled() {
                    C109X.LIZIZ("PadGameCellView", "load game background canceled");
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    C1275970jCS.LIZ(bitmap);
                    if (bitmap != null) {
                        C829310WYk c829310WYk = this.a;
                        c829310WYk.setBackground(new BitmapDrawable(c829310WYk.getContext().getResources(), bitmap));
                    }
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    String message;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("load game background failed:");
                    if (th != null) {
                        message = th.getMessage();
                    } else {
                        message = null;
                    }
                    sb.append(message);
                    C109X.LIZIZ("PadGameCellView", StringBuilderCache.release(sb));
                }
            });
        }
        TextView textView = (TextView) H1(R.id.sx6);
        if (textView != null) {
            String strLIZLLL = data.LIZLLL();
            if (strLIZLLL == null) {
                strLIZLLL = "小游戏";
            }
            textView.setText(strLIZLLL);
        }
        TextView textView2 = (TextView) H1(R.id.sx8);
        if (textView2 != null) {
            C831720WdD c831720WdDLJII = data.LJII();
            if (c831720WdDLJII == null || (strLIZJ = c831720WdDLJII.LIZJ()) == null) {
                strLIZJ = "更多";
            }
            textView2.setText(strLIZJ);
        }
        AppCompatImageView appCompatImageView = (AppCompatImageView) H1(R.id.sx7);
        if (appCompatImageView != null) {
            Drawable drawable = ContextCompat.getDrawable(appCompatImageView.getContext(), R.drawable.__res_0x7f082a00);
            if (drawable != null) {
                DrawableCompat.wrap(drawable);
                Drawable drawableMutate = drawable.mutate();
                Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
                DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(appCompatImageView.getContext(), R.color.__res_0x7f060e13));
            }
            appCompatImageView.setImageDrawable(drawable);
        }
        GridLayout gridLayout = (GridLayout) H1(R.id.sx5);
        if (gridLayout != null) {
            gridLayout.setOrientation(0);
            C829350WYo c829350WYoLJI = data.LJI();
            int iLIZ = 4;
            if (c829350WYoLJI != null) {
                iLIZJ = c829350WYoLJI.LIZJ();
            } else {
                iLIZJ = 4;
            }
            ArrayList<C829330WYm> arrayListLJFF = data.LJFF();
            if (arrayListLJFF != null) {
                size = arrayListLJFF.size();
            } else {
                size = 0;
            }
            int iMin = Math.min(iLIZJ, size);
            C829350WYo c829350WYoLJI2 = data.LJI();
            if (c829350WYoLJI2 != null) {
                iLIZ = c829350WYoLJI2.LIZ();
            }
            gridLayout.setRowCount((int) Math.ceil(iMin / iLIZ));
            gridLayout.setColumnCount(iLIZ);
            ArrayList<C829330WYm> arrayListLJFF2 = data.LJFF();
            if (arrayListLJFF2 != null) {
                for (int i = 0; i < iMin; i++) {
                    C829330WYm c829330WYm = arrayListLJFF2.get(i);
                    Intrinsics.checkNotNullExpressionValue(c829330WYm, "get(...)");
                    C829330WYm c829330WYm2 = c829330WYm;
                    final Context context = gridLayout.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    BaseSideBarItemView baseSideBarItemView = new BaseSideBarItemView(context) { // from class: X.0WYR
                        @Override // com.ss.android.ugc.aweme.pad_impl.sidebar.view.base.BaseSideBarItemView
                        public final void D1() throws Throwable {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2079, this, true);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ConstraintLayout.LayoutParams(UnitUtils.dp2px(60.0d), -2));
                            ViewExtKt.setMarginStart(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, UnitUtils.dp2px(4.0d));
                            ViewExtKt.LIZJ(UnitUtils.dp2px(4.0d), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(context, null, 0);
                            Intrinsics.checkNotNullParameter(context, "context");
                        }

                        @Override // com.ss.android.ugc.aweme.pad_impl.sidebar.view.base.BaseSideBarItemView, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
                        public final boolean onTouchEvent(MotionEvent motionEvent) {
                            Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                            if (boolValueOf != null) {
                                boolean zBooleanValue = boolValueOf.booleanValue();
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        v2.LIZJ(zBooleanValue, motionEvent, this);
                                        return zBooleanValue;
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.si.v.gam.PadGameItemView", "com_ss_android_ugc_aweme_pad_impl_sidebar_view_game_PadGameItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                return zBooleanValue;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }
                    };
                    SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(baseSideBarItemView, R.id.sw_);
                    if (smartImageView != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load((Object) c829330WYm2.LIZIZ());
                        lightenImageRequestBuilderLoad2.actualImageScaleType(ScaleType.CENTER_CROP);
                        lightenImageRequestBuilderLoad2.callerId(this.d.LIZJ);
                        lightenImageRequestBuilderLoad2.into(smartImageView);
                        lightenImageRequestBuilderLoad2.display();
                    }
                    TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(baseSideBarItemView, R.id.sw__res_0x7f0a7c9c);
                    if (textView3 != null) {
                        String strLIZJ2 = c829330WYm2.LIZJ();
                        if (strLIZJ2 == null) {
                            strLIZJ2 = "";
                        }
                        textView3.setText(strLIZJ2);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(baseSideBarItemView, new ACListenerS7S0300000_6(baseSideBarItemView, this, c829330WYm2, 62));
                    gridLayout.addView(baseSideBarItemView);
                }
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS19S0200000_6(this, this, 148));
    }

    @Override // X.InterfaceC828980WXd
    public final void LJJLIIIJJIZ(Bundle bundle, String schema) {
        C829300WYj c829300WYjLIZ;
        Intrinsics.checkNotNullParameter(schema, "schema");
        FragmentActivity activity = this.d.LIZ.getActivity();
        if (activity != null) {
            C829320WYl c829320WYl = this.f;
            if (c829320WYl != null && (c829300WYjLIZ = c829320WYl.LIZ()) != null) {
                long jLIZLLL = c829300WYjLIZ.LIZLLL();
                Lazy lazy = PadSideBarController.LIZ;
                String dotVersion = String.valueOf(jLIZLLL);
                Intrinsics.checkNotNullParameter(dotVersion, "dotVersion");
                ((Keva) PadSideBarController.LIZ.getValue()).storeBoolean(dotVersion, true);
            }
            Uri uri = Uri.parse(schema);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(new Pair("bdp_log", "{\"launch_from\":\"pad_solid_entrance\",\"location\":\"game\",\"biz_location\":\"pad_setting_page\"}"), new Pair(Scene.SCENE_SERVICE, "021042"));
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Uri.Builder builderBuildUpon = uri.buildUpon();
            Iterator it = arrayListArrayListOf.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                Pair pair = (Pair) next;
                if (!queryParameterNames.contains(pair.getFirst())) {
                    builderBuildUpon.appendQueryParameter((String) pair.getFirst(), (String) pair.getSecond());
                }
            }
            Uri uriBuild = builderBuildUpon.build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
            String string = uriBuild.buildUpon().build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (bundle == null) {
                bundle = new Bundle();
            }
            E1(activity, bundle, "mini_game", string);
        }
    }
}
