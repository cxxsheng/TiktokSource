package X;

import Y.ADListenerS721S0100000_40;
import android.graphics.drawable.ColorDrawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelHeader;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.service.IVideoSpeedService;
import com.ss.android.ugc.aweme.feed.service.VideoSpeedService;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.listen.player.PlaySpeedMode;
import com.ss.android.ugc.aweme.listen.utils.ListenAwemeKVUtils;
import com.ss.android.ugc.aweme.listen.v2.experiment.KeepSpeedExperiment;
import com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer;
import com.ss.android.ugc.aweme.listen.v2.util.ListenAwemePanelKt;
import com.ss.android.ugc.aweme.listen.v2.widget.HorizontalSlideView;
import com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* renamed from: X.13uU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20202313uU implements InterfaceC2235051CTc {
    public final QContext LIZ;
    public C0YTK LIZIZ;
    public Runnable LIZJ;
    public final IVideoSpeedService LIZLLL;
    public final Map<Float, Float> LJ;

    @Override // X.InterfaceC2235051CTc
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC2235051CTc
    public final void LIZLLL(float f) {
    }

    public C20202313uU(QContext qContext) {
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        this.LIZ = qContext;
        this.LIZLLL = VideoSpeedService.LJIIL();
        this.LJ = new LinkedHashMap();
    }

    @Override // X.InterfaceC2235051CTc
    public final void LIZJ(float f) {
        if (!this.LJ.isEmpty()) {
            Float f2 = (Float) ((LinkedHashMap) this.LJ).get(Float.valueOf(f));
            if (f2 != null) {
                f = f2.floatValue();
            } else {
                f = 1.0f;
            }
        }
        C0YTK c0ytk = this.LIZIZ;
        if (c0ytk != null) {
            PlaySpeedMode.Companion.getClass();
            c0ytk.LIZIZ(C1CVL.LIZIZ(f));
        }
    }

    /* JADX WARN: Type inference failed for: r0v34, types: [X.13ue] */
    public final void LIZ(PlaySpeedMode currentSpeedChoose, final C0YTI c0yti) {
        View viewLIZLLL;
        Intrinsics.checkNotNullParameter(currentSpeedChoose, "currentSpeedChoose");
        this.LIZIZ = c0yti;
        List<Float> listLIZ = this.LIZLLL.LIZ();
        ((LinkedHashMap) this.LJ).clear();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
        int i = 1;
        int i2 = 0;
        for (Object obj : listLIZ) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            float fFloatValue = ((Number) obj).floatValue();
            if (fFloatValue == currentSpeedChoose.getSpeedValue()) {
                i = i3;
            }
            arrayList.add(this.LJ.put(Float.valueOf(i3), Float.valueOf(fFloatValue)));
            i2 = i3;
        }
        DuxSwitch duxSwitch = null;
        View viewInflate = LayoutInflater.from(this.LIZ.activity()).inflate(R.layout.__res_0x7f0d21d5, (ViewGroup) null);
        if (((Number) KeepSpeedExperiment.LIZ.getValue()).intValue() != 0) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nwl);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            DuxSwitch duxSwitch2 = (DuxSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nwm);
            if (duxSwitch2 != null) {
                ListenAwemeNewPlayer.LJJIJIIJIL.getClass();
                duxSwitch2.setChecked(C20202513uW.LIZ());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(duxSwitch2, new CompoundButton.OnCheckedChangeListener() { // from class: X.13uV
                    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Boolean, java.lang.Object] */
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                        ListenAwemeNewPlayer.LJJIJIIJIL.getClass();
                        C1358350lLK<Boolean> c1358350lLK = ListenAwemeNewPlayer.LJJIJIL;
                        KProperty<Object> property = C20202513uW.LIZ[0];
                        ?? ValueOf = Boolean.valueOf(z);
                        c1358350lLK.getClass();
                        Intrinsics.checkNotNullParameter(property, "property");
                        if (!c1358350lLK.LIZIZ) {
                            c1358350lLK.LIZIZ = true;
                            c1358350lLK.LIZ = null;
                        }
                        c1358350lLK.LIZJ = ValueOf;
                        Keva keva = (Keva) c1358350lLK.LJFF.getValue();
                        Intrinsics.checkNotNullExpressionValue(keva, "<get-repo>(...)");
                        Class<Boolean> type = c1358350lLK.LJ;
                        String keyName = c1358350lLK.LIZLLL;
                        Intrinsics.checkNotNullParameter(type, "type");
                        Intrinsics.checkNotNullParameter(keyName, "keyName");
                        if (Intrinsics.areEqual(type, Integer.TYPE)) {
                            Intrinsics.checkNotNull(ValueOf, "null cannot be cast to non-null type kotlin.Int");
                            keva.storeInt(keyName, ((Integer) ValueOf).intValue());
                        } else if (Intrinsics.areEqual(type, Long.TYPE)) {
                            Intrinsics.checkNotNull(ValueOf, "null cannot be cast to non-null type kotlin.Long");
                            keva.storeLong(keyName, ((Long) ValueOf).longValue());
                        } else if (Intrinsics.areEqual(type, Boolean.TYPE)) {
                            Intrinsics.checkNotNull(ValueOf, "null cannot be cast to non-null type kotlin.Boolean");
                            keva.storeBoolean(keyName, ValueOf.booleanValue());
                        } else if (Intrinsics.areEqual(type, Double.TYPE)) {
                            Intrinsics.checkNotNull(ValueOf, "null cannot be cast to non-null type kotlin.Double");
                            keva.storeDouble(keyName, ((Double) ValueOf).doubleValue());
                        } else if (Intrinsics.areEqual(type, String.class)) {
                            Intrinsics.checkNotNull(ValueOf, "null cannot be cast to non-null type kotlin.String");
                            keva.storeString(keyName, (String) ValueOf);
                        } else if (Intrinsics.areEqual(type, Float.TYPE)) {
                            Intrinsics.checkNotNull(ValueOf, "null cannot be cast to non-null type kotlin.Float");
                            keva.storeFloat(keyName, ((Float) ValueOf).floatValue());
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("not support keva type: ");
                            sb.append(type);
                            throw new IllegalArgumentException(StringBuilderCache.release(sb));
                        }
                        C0YTK c0ytk = c0yti;
                        if (c0ytk != null) {
                            c0ytk.LIZ();
                        }
                    }
                });
                duxSwitch = duxSwitch2;
            }
        }
        HorizontalSlideView horizontalSlideView = (HorizontalSlideView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.yr__res_0x7f0aa1ab);
        if (horizontalSlideView != null) {
            C20202213uT c20202213uT = new C20202213uT(((Number) CollectionsKt___CollectionsKt.first(((LinkedHashMap) this.LJ).keySet())).floatValue(), ((Number) CollectionsKt___CollectionsKt.last(((LinkedHashMap) this.LJ).keySet())).floatValue(), i, 1.0f, CollectionsKt___CollectionsKt.toList(((LinkedHashMap) this.LJ).keySet()), true, new ALambdaS905S0100000_21(this, 135));
            horizontalSlideView.r = c20202213uT;
            horizontalSlideView.f = ((int) ((c20202213uT.LIZIZ - c20202213uT.LIZ) / c20202213uT.LIZLLL)) + 1;
            horizontalSlideView.s = c20202213uT.LIZJ;
            horizontalSlideView.setOnSlideListener(this);
        }
        DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
        Intrinsics.checkNotNull(viewInflate);
        builder.content(viewInflate);
        builder.LJIILL = true;
        DuxBasicPanel duxBasicPanelLIZIZ = ListenAwemePanelKt.LIZIZ(builder, this.LIZ.activity(), "倍速播放");
        C20202813uZ c20202813uZ = C20202813uZ.b;
        final C20202613uX c20202613uX = new C20202613uX(this.LIZ.activity(), duxSwitch, duxBasicPanelLIZIZ);
        c20202813uZ.getClass();
        if (!C20193213t1.LIZ(c20202813uZ) && c20202613uX.LIZIZ != null) {
            Lazy lazy = ListenAwemeKVUtils.LIZ;
            if (!((Boolean) ListenAwemeKVUtils.LIZIZ("la_keep_speed_guide_show", Boolean.FALSE)).booleanValue()) {
                C20202813uZ.c = new Runnable() { // from class: X.13ue
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        DuxPopover duxPopoverLIZ;
                        FragmentActivity fragmentActivity = c20202613uX.LIZ;
                        if (fragmentActivity != null && (!fragmentActivity.isDestroyed()) && (duxPopoverLIZ = C1231210i2G.LIZ(fragmentActivity, ExtKt.LIZIZ(R.string.__res_0x7f1150fa), true)) != null) {
                            C20202613uX c20202613uX2 = c20202613uX;
                            duxPopoverLIZ.setFocusable(true);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(duxPopoverLIZ.getContentView(), 0);
                            duxPopoverLIZ.setBackgroundDrawable(new ColorDrawable(0));
                            int measuredWidth = duxPopoverLIZ.getMeasuredWidth();
                            View view = c20202613uX2.LIZIZ;
                            duxPopoverLIZ.show(view, 48, false, measuredWidth, (view.getWidth() - measuredWidth) + DuxPopoverLayout.C, -MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            C20202813uZ c20202813uZ2 = C20202813uZ.b;
                            c20202813uZ2.getClass();
                            C20193213t1.LIZIZ(c20202813uZ2);
                            Lazy lazy2 = ListenAwemeKVUtils.LIZ;
                            ListenAwemeKVUtils.LIZJ(Boolean.TRUE, "la_keep_speed_guide_show");
                            C20202813uZ.c = null;
                        }
                    }
                };
                c20202613uX.LIZJ.setOnDismissListener(new ADListenerS721S0100000_40(c20202613uX, 0));
                TimonTransmit.android_view_View_postDelayed(c20202613uX.LIZIZ, C20202813uZ.c, 500L);
            }
        }
        BasicPanelHeader panelHeader = duxBasicPanelLIZIZ.getPanelHeader();
        if (panelHeader != null && (viewLIZLLL = panelHeader.LIZLLL()) != null) {
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZ.activity().getResources(), R.color.__res_0x7f060121);
            viewLIZLLL.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            viewInflate.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        }
        duxBasicPanelLIZIZ.show(this.LIZ.activity().getSupportFragmentManager(), "");
    }
}
