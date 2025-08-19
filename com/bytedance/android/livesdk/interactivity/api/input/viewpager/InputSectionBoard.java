package com.bytedance.android.livesdk.interactivity.api.input.viewpager;

import X.AbstractC1019250cWO;
import X.C0XNL;
import X.C1019210cWK;
import X.C1019220cWL;
import X.InterfaceC1019240cWN;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.uikit.viewpager.SSViewPager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS599S0200000_23;
import kotlin.jvm.internal.ALambdaS960S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class InputSectionBoard extends FrameLayout {
    public C1019210cWK a;
    public final C1019220cWL b;
    public final SSViewPager c;
    public final RecyclerView d;
    public final ArrayList<AbstractC1019250cWO> e;

    public int getLayoutId() {
        return R.layout.__res_0x7f0d3fc4;
    }

    public final RecyclerView getSelectionRecycleView() {
        return this.d;
    }

    public final ArrayList<AbstractC1019250cWO> getSelections() {
        return this.e;
    }

    public final SSViewPager getViewpager() {
        return this.c;
    }

    public C1019210cWK LIZIZ() {
        return new C1019210cWK(this.d, this.e);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.api.inp.vie4.InputSectionBoard", "com_bytedance_android_livesdk_interactivity_api_input_viewpager_InputSectionBoard_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(List<InterfaceC1019240cWN> data) throws Resources.NotFoundException {
        LinkedHashSet<Integer> linkedHashSet;
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.isEmpty()) {
            return;
        }
        data.size();
        UtilityKotlinExtentionsKt.LJIL(this.d);
        Iterator<T> it = data.iterator();
        while (it.hasNext()) {
            this.e.add(((InterfaceC1019240cWN) it.next()).LIZIZ());
        }
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), data.size());
        this.a = LIZIZ();
        this.d.setLayoutManager(gridLayoutManager);
        this.d.setAdapter(this.a);
        C1019220cWL c1019220cWL = this.b;
        ALambdaS599S0200000_23 aLambdaS599S0200000_23 = new ALambdaS599S0200000_23(gridLayoutManager, this, 0);
        c1019220cWL.getClass();
        c1019220cWL.c.add(aLambdaS599S0200000_23);
        C1019210cWK c1019210cWK = this.a;
        if (c1019210cWK != null) {
            c1019210cWK.c = new ALambdaS960S0100000_23(this, 1);
        }
        C1019220cWL c1019220cWL2 = this.b;
        c1019220cWL2.getClass();
        ((ArrayList) c1019220cWL2.g).clear();
        ((ArrayList) c1019220cWL2.g).addAll(data);
        c1019220cWL2.f = 0;
        Iterator<T> it2 = data.iterator();
        int i = 0;
        while (it2.hasNext()) {
            it2.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            c1019220cWL2.f++;
            i = i2;
        }
        c1019220cWL2.e = 0;
        c1019220cWL2.notifyDataSetChanged();
        if (!((ArrayList) c1019220cWL2.g).isEmpty()) {
            c1019220cWL2.LJJ(c1019220cWL2.e);
        }
        C1019210cWK c1019210cWK2 = this.a;
        if (c1019210cWK2 != null && (linkedHashSet = c1019210cWK2.e) != null) {
            linkedHashSet.add(0);
        }
        this.b.b.setCurrentItem(0, false);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InputSectionBoard(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputSectionBoard(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = new ArrayList<>();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), getLayoutId(), this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r_6_res_0x7f0a78f4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        SSViewPager sSViewPager = (SSViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.c = sSViewPager;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r___res_0x7f0a78f8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.b = new C1019220cWL(context, sSViewPager);
    }
}
