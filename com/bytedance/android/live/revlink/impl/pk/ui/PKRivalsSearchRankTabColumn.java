package com.bytedance.android.live.revlink.impl.pk.ui;

import X.C0XNL;
import X.InterfaceC287950BAg;
import Y.ACListenerS19S0200000_6;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.link.model.IGroupRivals;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class PKRivalsSearchRankTabColumn extends LinearLayout {
    public static final /* synthetic */ int d = 0;
    public final List<Pair<IGroupRivals.GroupType, TextView>> a;
    public IGroupRivals.GroupType b;
    public InterfaceC287950BAg c;

    public final void setOnPageSelectListener(InterfaceC287950BAg listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.c = listener;
    }

    private final void setupOnClickListener(Pair<? extends IGroupRivals.GroupType, ? extends TextView> pair) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(pair.getSecond(), new ACListenerS19S0200000_6(this, pair, 165));
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.pk.ui.PKRivalsSearchRankTabColumn", "com_bytedance_android_live_revlink_impl_pk_ui_PKRivalsSearchRankTabColumn_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(IGroupRivals.GroupType type) {
        boolean z;
        int i;
        Intrinsics.checkNotNullParameter(type, "type");
        List<Pair<IGroupRivals.GroupType, TextView>> list = this.a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return;
        }
        Iterator<Pair<IGroupRivals.GroupType, TextView>> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().getFirst() == type) {
                if (this.b == type) {
                    return;
                }
                this.b = type;
                for (Pair<IGroupRivals.GroupType, TextView> pair : this.a) {
                    if (pair.getFirst() == type) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Resources resources = getResources();
                    if (z) {
                        i = R.color.__res_0x7f062178;
                    } else {
                        i = R.color.__res_0x7f062179;
                    }
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i);
                    pair.getSecond().setSelected(z);
                    pair.getSecond().setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                }
                InterfaceC287950BAg interfaceC287950BAg = this.c;
                if (interfaceC287950BAg != null) {
                    interfaceC287950BAg.LIZ(type);
                    return;
                }
                return;
            }
        }
    }

    public final void setupTabs(List<? extends IGroupRivals.GroupType> tabTypes) {
        boolean z;
        Intrinsics.checkNotNullParameter(tabTypes, "tabTypes");
        ((ArrayList) this.a).clear();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        for (Object obj : tabTypes) {
            int iLJIIJ = 0;
            if (getChildCount() == 0) {
                z = true;
            } else {
                z = false;
            }
            TextView textView = new TextView(getContext());
            List<Pair<IGroupRivals.GroupType, TextView>> list = this.a;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<Pair<IGroupRivals.GroupType, TextView>> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next().getFirst() == obj) {
                        return;
                    }
                }
            }
            addView(textView);
            Pair<? extends IGroupRivals.GroupType, ? extends TextView> pair = TuplesKt.to(obj, textView);
            ((ArrayList) this.a).add(pair);
            if (!z) {
                iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(16);
            }
            LayoutParamExtensionsKt.LJIIL(textView, iLJIIJ);
            setupOnClickListener(pair);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PKRivalsSearchRankTabColumn(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList();
        setBackgroundResource(R.color.__res_0x7f0623a8);
    }

    public final void LIZIZ(IGroupRivals.GroupType type, String title) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        List<Pair<IGroupRivals.GroupType, TextView>> list = this.a;
        ArrayList arrayList = new ArrayList();
        for (Pair<IGroupRivals.GroupType, TextView> pair : list) {
            if (type == pair.getFirst()) {
                arrayList.add(pair);
            }
        }
        Iterator it = CollectionsKt___CollectionsKt.take(arrayList, 1).iterator();
        while (it.hasNext()) {
            ((TextView) ((Pair) it.next()).getSecond()).setText(title);
        }
    }
}
