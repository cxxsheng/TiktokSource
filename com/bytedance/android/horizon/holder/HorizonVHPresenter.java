package com.bytedance.android.horizon.holder;

import X.C1065520dj1;
import X.C1657430t7i;
import X.C1660260tCH;
import X.C1661000tDT;
import X.C1662890tGW;
import X.InterfaceC1660220tCD;
import X.InterfaceC1660280tCJ;
import X.InterfaceC1660310tCM;
import X.InterfaceC1662780tGL;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.vm.HorizonVHOwner;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public abstract class HorizonVHPresenter implements InterfaceC1662780tGL, InterfaceC1660280tCJ, InterfaceC1660310tCM {
    public final View a;
    public final InterfaceC1660220tCD b;
    public final HorizonParams c;
    public final HorizonVHOwner d;
    public final C1065520dj1 e;
    public final C1657430t7i f;
    public final Context g;
    public int h;
    public HorizonStruct i;
    public final /* synthetic */ C1662890tGW j;

    @Override // X.InterfaceC1660310tCM
    public String getTag() {
        return "HorizonVHPresenter";
    }

    @Override // X.InterfaceC1663610tHg, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
    }

    @Override // X.InterfaceC1663610tHg, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // X.InterfaceC1663610tHg, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
    }

    public void onViewHolderSelected(int i) {
    }

    public void onViewHolderUnSelected() {
    }

    @Override // X.InterfaceC1657510t7q
    public C1657430t7i LJJII() {
        return this.f;
    }

    public final Fragment LJFF() {
        InterfaceC1660220tCD interfaceC1660220tCD = this.j.LIZJ;
        if (interfaceC1660220tCD != null) {
            return ((C1661000tDT) interfaceC1660220tCD).a;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.horizon.vm.HorizonFragmentWrapper");
    }

    @Override // X.InterfaceC1663700tHp
    public void LIZLLL(boolean z) {
        this.i = null;
    }

    public HorizonVHPresenter(C1662890tGW vhContext) {
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.j = vhContext;
        View view = vhContext.LIZIZ;
        this.a = view;
        this.b = vhContext.LIZJ;
        HorizonParams horizonParams = vhContext.LIZLLL;
        this.c = horizonParams;
        this.d = vhContext.LJ;
        this.e = vhContext.LIZ;
        this.f = C1660260tCH.LIZIZ("HV", horizonParams.LJIILL, new ALambdaS917S0100000_33(this, 12));
        this.g = view.getContext();
    }

    public void LJ(int i, HorizonStruct data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.i = data;
        this.h = i;
    }
}
