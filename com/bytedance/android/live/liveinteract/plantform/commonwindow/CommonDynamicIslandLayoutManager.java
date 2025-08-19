package com.bytedance.android.live.liveinteract.plantform.commonwindow;

import X.C01PY;
import X.C0Q5V;
import X.C0Q6W;
import X.C0QGB;
import X.C0QGC;
import X.C1621630sBy;
import X.C902903Ya;
import X.InterfaceC666280Py3;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.LiveLinkmicDynamicIslandLayoutConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS289S0300000_15;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes8.dex */
public final class CommonDynamicIslandLayoutManager extends RecyclerView.LayoutManager implements Observer<KVData>, InterfaceC666280Py3 {
    public final DataCenter a;
    public final boolean b;
    public RecyclerView e;
    public boolean f;
    public Boolean h;
    public Boolean i;
    public final List<Float> k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final double f5914m;
    public Function0<Unit> n;
    public final String c = "CommonDynamicIslandLayoutManager";
    public final CompositeDisposable d = new CompositeDisposable();
    public final Map<Integer, List<C01PY>> g = new LinkedHashMap();
    public boolean j = true;

    @Override // X.InterfaceC666280Py3
    public final void LJ(int i) {
    }

    @Override // X.InterfaceC666280Py3
    public final void LJIILJJIL(LinkWindowLayoutConfig layoutConfig, int i, int i2) {
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
    }

    @Override // X.InterfaceC666280Py3
    public final boolean isDynamicAnimating() {
        return this.f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // X.InterfaceC666280Py3
    public final void setDynamicAnimatorListener(Function0<Unit> function0) {
        this.n = function0;
    }

    @Override // X.InterfaceC666280Py3
    public final Pair<Integer, Integer> LJIIJ(int i) {
        return new Pair<>(0, 0);
    }

    @Override // X.InterfaceC666280Py3
    public final Pair<Integer, Integer> LJIIIZ(int i) {
        return new Pair<>(Integer.valueOf(C1621630sBy.LIZJ(80.0f)), Integer.valueOf(C1621630sBy.LIZJ(80.0f)));
    }

    public final void LJJI(C0Q5V c0q5v) {
        Map<String, List<C01PY>> mapLIZ;
        Integer numValueOf;
        if (c0q5v != null && (mapLIZ = c0q5v.LIZ()) != null) {
            for (Map.Entry<String, List<C01PY>> entry : mapLIZ.entrySet()) {
                String key = entry.getKey();
                if (key != null) {
                    numValueOf = Integer.valueOf(Integer.parseInt(key));
                } else {
                    numValueOf = null;
                }
                this.g.put(numValueOf, entry.getValue());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAttachedToWindow(RecyclerView recyclerView) {
        DataCenter dataCenter;
        super.onAttachedToWindow(recyclerView);
        this.e = recyclerView;
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observe DATA_DYNAMIC_ISLAND_LAYOUT_ANIMTE animRecyclerView=");
        sb.append(this.b);
        sb.append(", this=");
        sb.append(this);
        sb.append(", dataCenter=");
        sb.append(this.a);
        sb.append(", stack=");
        sb.append(Log.getStackTraceString(new Throwable()));
        ALogger.i(str, StringBuilderCache.release(sb));
        DataCenter dataCenter2 = this.a;
        if (dataCenter2 != null) {
            dataCenter2.observeForever("data_dynamic_island_layout_animte", this);
        }
        if (!this.b && (dataCenter = this.a) != null) {
            dataCenter.observeForever("data_dynamic_island_layout_seat_update", this);
        }
    }

    public final AnimatorSet LJIJI(C0Q5V seatAnimateInfo) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(seatAnimateInfo, "seatAnimateInfo");
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSet.Builder builderPlay = animatorSet.play(ValueAnimator.ofInt(1).setDuration(1L));
        Map<String, List<C01PY>> mapLIZ = seatAnimateInfo.LIZ();
        if (mapLIZ != null) {
            for (Map.Entry<String, List<C01PY>> entry : mapLIZ.entrySet()) {
                String key = entry.getKey();
                if (key != null) {
                    numValueOf = Integer.valueOf(Integer.parseInt(key));
                } else {
                    numValueOf = null;
                }
                List<C01PY> value = entry.getValue();
                Animator animatorLJIJJ = LJIJJ(numValueOf, value, false, true);
                String str = this.c;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("获取一个麦位的动画组 ");
                sb.append(value);
                ALogger.i(str, StringBuilderCache.release(sb));
                Intrinsics.checkNotNull(builderPlay);
                LJJ(builderPlay, animatorLJIJJ);
            }
        }
        C902903Ya.LIZ(animatorSet, new ALambdaS488S0200000_15(seatAnimateInfo, this, 40));
        String str2 = this.c;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("执行灵活布局动画 ");
        sb2.append(animatorSet);
        ALogger.i(str2, StringBuilderCache.release(sb2));
        animatorSet.start();
        this.f = true;
        return animatorSet;
    }

    public final AnimatorSet LJIJJLI(C0Q5V c0q5v) {
        AnimatorSet animatorSetLJIJI;
        if (c0q5v == null) {
            return null;
        }
        try {
            ALogger.i(this.c, "processAnimateInfo, lynxRelative=" + this.i + " nativeRelative=" + this.h + " seatAnimateInfo=" + c0q5v);
            String str = this.c;
            StringBuilder sb = new StringBuilder("processAnimateInfo, stack_track=");
            sb.append(Log.getStackTraceString(new Throwable()));
            ALogger.i(str, sb.toString());
            if (this.i == null) {
                Boolean boolLIZJ = c0q5v.LIZJ();
                if (boolLIZJ == null) {
                    boolLIZJ = Boolean.FALSE;
                }
                this.i = boolLIZJ;
            }
            if (Intrinsics.areEqual(c0q5v.LIZLLL(), "add")) {
                LJJI(c0q5v);
                animatorSetLJIJI = LJIJI(c0q5v);
            } else {
                LJJI(c0q5v);
                animatorSetLJIJI = LJIJI(c0q5v);
            }
            if (getChildCount() != 0) {
                if (this.b) {
                    c0q5v.LJFF = true;
                    return animatorSetLJIJI;
                }
                c0q5v.LJ = true;
            }
            return animatorSetLJIJI;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.com29.com339", "prani4i", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e(this.c, "processAnimateInfo error!", e);
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [T, kotlin.jvm.internal.ALambdaS289S0300000_15] */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        Integer num;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null) {
            int iHashCode = key.hashCode();
            if (iHashCode != -591676989) {
                if (iHashCode == -53645630 && key.equals("data_dynamic_island_layout_animte")) {
                    C0QGB.LJJJI.getClass();
                    C0QGB c0qgbLIZ = C0QGC.LIZ();
                    if (c0qgbLIZ != null && c0qgbLIZ.P3("")) {
                        Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        objectRef.element = new ALambdaS289S0300000_15(this, (CommonDynamicIslandLayoutManager) kVData, (KVData) objectRef, (Ref.ObjectRef<Function0<Unit>>) 9);
                        C0QGB c0qgbLIZ2 = C0QGC.LIZ();
                        if (c0qgbLIZ2 != null) {
                            c0qgbLIZ2.o6((Function0) objectRef.element);
                        }
                        String str = this.c;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("3d兼容-灵活布局动画到来，但3d动画播放中，等待3d动画播完... layoutManager=");
                        sb.append(this);
                        ALogger.i(str, StringBuilderCache.release(sb));
                        return;
                    }
                    LJIJJLI((C0Q5V) kVData.getData());
                    return;
                }
                return;
            }
            if (!key.equals("data_dynamic_island_layout_seat_update")) {
                return;
            }
            Object data = kVData.getData();
            if (!(data instanceof Integer) || (num = (Integer) data) == null) {
                return;
            }
            int iIntValue = num.intValue();
            for (Map.Entry entry : ((LinkedHashMap) this.g).entrySet()) {
                Integer num2 = (Integer) entry.getKey();
                if (num2 != null && iIntValue == num2.intValue()) {
                    List<C01PY> list = (List) entry.getValue();
                    Animator animatorLJIJJ = LJIJJ(Integer.valueOf(iIntValue), list, true, false);
                    String str2 = this.c;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("获取绑定一个麦位的动画组 pos=");
                    sb2.append(iIntValue);
                    sb2.append(", animGroupList=");
                    sb2.append(list);
                    ALogger.i(str2, StringBuilderCache.release(sb2));
                    if (animatorLJIJJ != null) {
                        animatorLJIJJ.setDuration(0L);
                        animatorLJIJJ.start();
                    }
                }
            }
        }
    }

    public static void LJJ(AnimatorSet.Builder builder, Animator animator) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        if (animator != null) {
            builder.with(animator);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAdapterChanged(RecyclerView.Adapter<?> adapter, RecyclerView.Adapter<?> adapter2) {
        super.onAdapterChanged(adapter, adapter2);
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("attach-dettach test, onAdapterChanged newAdapter ");
        sb.append(adapter2);
        ALogger.w(str, StringBuilderCache.release(sb));
    }

    public final Float LJIIZILJ(View view, Float f) {
        if (f != null && view != null) {
            int width = view.getWidth();
            view.getHeight();
            RecyclerView recyclerView = this.e;
            if (recyclerView != null) {
                recyclerView.getY();
            }
            return Float.valueOf(f.floatValue() - (width / 2));
        }
        return null;
    }

    public CommonDynamicIslandLayoutManager(DataCenter dataCenter, boolean z) {
        this.a = dataCenter;
        this.b = z;
        ReadOnlyProperty readOnlyProperty = C0Q6W.K3;
        KProperty<?>[] kPropertyArr = C0Q6W.LIZ;
        List<Float> track = ((LiveLinkmicDynamicIslandLayoutConfig) readOnlyProperty.getValue(null, kPropertyArr[475])).getTrack();
        this.k = track == null ? CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(0.0f), Float.valueOf(0.35f), Float.valueOf(0.39f), Float.valueOf(0.42f)}) : track;
        this.l = ((LiveLinkmicDynamicIslandLayoutConfig) readOnlyProperty.getValue(null, kPropertyArr[475])).getAvatarSize();
        this.f5914m = ((LiveLinkmicDynamicIslandLayoutConfig) readOnlyProperty.getValue(null, kPropertyArr[475])).getScale();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        DataCenter dataCenter;
        super.onDetachedFromWindow(recyclerView, recycler);
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remove DATA_DYNAMIC_ISLAND_LAYOUT_ANIMTE animRecyclerView=");
        sb.append(this.b);
        sb.append(", this=");
        sb.append(this);
        sb.append(", dataCenter=");
        sb.append(this.a);
        sb.append(", stack=");
        sb.append(Log.getStackTraceString(new Throwable()));
        ALogger.i(str, StringBuilderCache.release(sb));
        DataCenter dataCenter2 = this.a;
        if (dataCenter2 != null) {
            dataCenter2.removeObserver(this);
        }
        this.d.clear();
        if (!this.b && (dataCenter = this.a) != null) {
            dataCenter.lambda$put$1("data_dynamic_island_layout_animte", null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00da  */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLayoutChildren(androidx.recyclerview.widget.RecyclerView.Recycler r43, androidx.recyclerview.widget.RecyclerView.State r44) {
        /*
            Method dump skipped, instructions count: 745
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.commonwindow.CommonDynamicIslandLayoutManager.onLayoutChildren(androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State):void");
    }

    public static boolean LJIILLIIL(CommonDynamicIslandLayoutManager commonDynamicIslandLayoutManager, Float f, Float f2) {
        commonDynamicIslandLayoutManager.getClass();
        if (!Intrinsics.areEqual(f, f2) && Math.abs(f.floatValue() - f2.floatValue()) >= 0.001f) {
            return false;
        }
        return true;
    }

    public static Float LJIJ(CommonDynamicIslandLayoutManager commonDynamicIslandLayoutManager, Float f, View view) {
        boolean zBooleanValue;
        Number numberValueOf;
        Boolean bool = commonDynamicIslandLayoutManager.i;
        if (bool != null) {
            Intrinsics.checkNotNull(bool);
            zBooleanValue = bool.booleanValue();
        } else {
            Boolean bool2 = commonDynamicIslandLayoutManager.h;
            if (bool2 != null) {
                Intrinsics.checkNotNull(bool2);
                zBooleanValue = bool2.booleanValue();
            } else {
                zBooleanValue = false;
            }
        }
        boolean z = !zBooleanValue;
        commonDynamicIslandLayoutManager.getClass();
        if (f != null && view != null) {
            view.getWidth();
            int height = view.getHeight();
            RecyclerView recyclerView = commonDynamicIslandLayoutManager.e;
            if (recyclerView != null) {
                numberValueOf = Float.valueOf(recyclerView.getY());
            } else {
                numberValueOf = 0;
            }
            if (z) {
                return Float.valueOf((f.floatValue() - (height / 2)) - numberValueOf.intValue());
            }
            return Float.valueOf(f.floatValue() - (height / 2));
        }
        return null;
    }

    public final Animator LJIJJ(Integer num, List<C01PY> list, boolean z, boolean z2) {
        AnimatorSet animatorSet = null;
        if (num != null) {
            View childAt = getChildAt(num.intValue());
            if (list != null && childAt != null) {
                int iIntValue = num.intValue();
                animatorSet = new AnimatorSet();
                AnimatorSet.Builder builderPlay = animatorSet.play(ValueAnimator.ofInt(1).setDuration(1L));
                for (C01PY c01py : list) {
                    String strLIZIZ = c01py.LIZIZ();
                    if (strLIZIZ != null) {
                        int iHashCode = strLIZIZ.hashCode();
                        if (iHashCode != 3526149) {
                            if (iHashCode != 70690926) {
                                if (iHashCode == 570280488 && strLIZIZ.equals("gift_icon")) {
                                    AnimatorSet animatorSetLJIL = LJIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(childAt, R.id._0_1_res_0x7f0ab171), c01py, z2, Integer.valueOf(iIntValue));
                                    Intrinsics.checkNotNull(builderPlay);
                                    LJJ(builderPlay, animatorSetLJIL);
                                    LJJ(builderPlay, LJIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(childAt, R.id._0_7_res_0x7f0ab177), c01py, z2, Integer.valueOf(iIntValue)));
                                }
                            } else if (strLIZIZ.equals("nickname")) {
                                AnimatorSet animatorSetLJIL2 = LJIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(childAt, R.id._0_e_res_0x7f0ab182), c01py, z2, Integer.valueOf(iIntValue));
                                Intrinsics.checkNotNull(builderPlay);
                                LJJ(builderPlay, animatorSetLJIL2);
                                LJJ(builderPlay, LJIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(childAt, R.id._0___res_0x7f0ab154), c01py, z2, Integer.valueOf(iIntValue)));
                            }
                        } else if (strLIZIZ.equals("seat") && !z) {
                            AnimatorSet animatorSetLJIL3 = LJIL(childAt, c01py, z2, Integer.valueOf(iIntValue));
                            Intrinsics.checkNotNull(builderPlay);
                            LJJ(builderPlay, animatorSetLJIL3);
                        }
                    }
                }
            }
        }
        return animatorSet;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0634  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.animation.AnimatorSet LJIL(final android.view.View r28, X.C01PY r29, boolean r30, java.lang.Integer r31) {
        /*
            Method dump skipped, instructions count: 1944
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.commonwindow.CommonDynamicIslandLayoutManager.LJIL(android.view.View, X.01PY, boolean, java.lang.Integer):android.animation.AnimatorSet");
    }
}
