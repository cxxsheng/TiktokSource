package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.xelement.localize.LocalizeAdapter;
import com.bytedance.ies.xelement.picker.view.WheelView;
import com.ss.android.ugc.aweme.R;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.1Ene, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2296271Ene {
    public static final List<String> LJIILIIL = Arrays.asList(ProfileManager.VERSION, "3", "5", "7", "8", "10", "12");
    public static final List<String> LJIILJJIL = Arrays.asList("4", "6", GeckoXAdapter.DEFAULT_BUCKET_ID, "11");
    public final View LIZ;
    public final WheelView LIZIZ;
    public final WheelView LIZJ;
    public final WheelView LIZLLL;
    public int LJ = 1900;
    public int LJFF = 2100;
    public int LJI = 1;
    public int LJII = 12;
    public int LJIIIIZZ = 1;
    public int LJIIIZ = 31;
    public int LJIIJ;
    public int LJIIJJI;
    public int LJIIL;

    public static int LIZ(int i, int i2, int i3) {
        if (LJIILIIL.contains(String.valueOf(i2))) {
            return Math.min(i3, 31);
        }
        if (LJIILJJIL.contains(String.valueOf(i2))) {
            return Math.min(i3, 30);
        }
        if (i % 4 == 0 && i % 100 != 0) {
            return Math.min(i3, 29);
        }
        return Math.min(i3, 28);
    }

    public C2296271Ene(View view, boolean[] zArr, LocalizeAdapter localizeAdapter) {
        int i;
        int i2;
        this.LIZ = view;
        WheelView wheelView = (WheelView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._5g2_res_0x7f0ad519);
        this.LIZIZ = wheelView;
        WheelView wheelView2 = (WheelView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r79);
        this.LIZJ = wheelView2;
        WheelView wheelView3 = (WheelView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d2_);
        this.LIZLLL = wheelView3;
        wheelView.setLocalizeAdapter(localizeAdapter);
        wheelView2.setLocalizeAdapter(localizeAdapter);
        wheelView3.setLocalizeAdapter(localizeAdapter);
        if (zArr.length == 3) {
            if (zArr[0]) {
                i = 0;
            } else {
                i = 8;
            }
            wheelView.setVisibility(i);
            if (zArr[1]) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            wheelView2.setVisibility(i2);
            wheelView3.setVisibility(zArr[2] ? 0 : 8);
            wheelView.setGravity(17);
            wheelView2.setGravity(17);
            wheelView3.setGravity(17);
            float f = 18;
            wheelView3.setTextSize(f);
            wheelView2.setTextSize(f);
            wheelView.setTextSize(f);
            wheelView.setOnItemSelectedListener(new InterfaceC2295001Elb() { // from class: X.1Eng
                @Override // X.InterfaceC2295001Elb
                public final void onItemSelected(int i3) {
                    int i4;
                    int i5;
                    int currentItem = this.LIZ.LIZJ.getCurrentItem();
                    C2296271Ene c2296271Ene = this.LIZ;
                    int i6 = c2296271Ene.LJ;
                    int i7 = i3 + i6;
                    c2296271Ene.LJIIJ = i7;
                    int i8 = c2296271Ene.LJFF;
                    if (i6 == i8) {
                        i4 = c2296271Ene.LJI;
                        i5 = c2296271Ene.LJII;
                    } else {
                        if (i7 == i6) {
                            i4 = c2296271Ene.LJI;
                        } else if (i7 == i8) {
                            i5 = c2296271Ene.LJII;
                            i4 = 1;
                        } else {
                            i4 = 1;
                        }
                        i5 = 12;
                    }
                    c2296271Ene.LIZJ.setAdapter(new C20524415Ct(i4, i5));
                    int iLIZ = this.LIZ.LIZJ.getAdapter().LIZ() - 1;
                    if (currentItem > iLIZ) {
                        this.LIZ.LIZJ.setCurrentIndex(iLIZ);
                        currentItem = iLIZ;
                    }
                    int i9 = i4 + currentItem;
                    C2296271Ene c2296271Ene2 = this.LIZ;
                    c2296271Ene2.LJIIJJI = i9;
                    c2296271Ene2.LIZJ(i7, i9, c2296271Ene2.LJIIL, false);
                    this.LIZ.getClass();
                }
            });
            wheelView2.setOnItemSelectedListener(new InterfaceC2295001Elb() { // from class: X.1Enh
                @Override // X.InterfaceC2295001Elb
                public final void onItemSelected(int i3) {
                    int i4;
                    int i5;
                    C2296271Ene c2296271Ene = this.LIZ;
                    int i6 = c2296271Ene.LJIIJ;
                    int i7 = 1;
                    if (i6 == c2296271Ene.LJ) {
                        i4 = c2296271Ene.LJI;
                    } else {
                        i4 = 1;
                    }
                    int i8 = i4 + i3;
                    c2296271Ene.LJIIJJI = i8;
                    c2296271Ene.LIZJ(i6, i8, c2296271Ene.LJIIL, false);
                    C2296271Ene c2296271Ene2 = this.LIZ;
                    int i9 = c2296271Ene2.LJ;
                    int i10 = c2296271Ene2.LJFF;
                    if (i9 == i10 && c2296271Ene2.LJI == c2296271Ene2.LJII) {
                        i7 = c2296271Ene2.LJIIIIZZ;
                        i5 = c2296271Ene2.LJIIIZ;
                    } else {
                        if (i6 == i9 && i8 == c2296271Ene2.LJI) {
                            i7 = c2296271Ene2.LJIIIIZZ;
                        } else if (i6 == i10 && i8 == c2296271Ene2.LJII) {
                            i5 = c2296271Ene2.LJIIIZ;
                        }
                        i5 = 31;
                    }
                    int iLIZ = C2296271Ene.LIZ(i6, i8, i5);
                    C2296271Ene c2296271Ene3 = this.LIZ;
                    c2296271Ene3.LIZIZ(c2296271Ene3.LIZLLL.getCurrentItem(), i7, iLIZ, false);
                    this.LIZ.getClass();
                }
            });
            wheelView3.setOnItemSelectedListener(new InterfaceC2295001Elb() { // from class: X.1Enm
                @Override // X.InterfaceC2295001Elb
                public final void onItemSelected(int i3) {
                    C2296271Ene c2296271Ene = this.LIZ;
                    if (c2296271Ene.LJIIJ == c2296271Ene.LJ && c2296271Ene.LJIIJJI == c2296271Ene.LJI) {
                        c2296271Ene.LJIIL = i3 + c2296271Ene.LJIIIIZZ;
                    } else {
                        c2296271Ene.LJIIL = i3 + 1;
                    }
                }
            });
            return;
        }
        throw new IllegalArgumentException("type[] length is not 3");
    }

    public final void LIZIZ(int i, int i2, int i3, boolean z) {
        this.LIZLLL.setAdapter(new C20524415Ct(i2, i3));
        if (z) {
            this.LIZLLL.setCurrentIndex(i);
        } else if (i > this.LIZLLL.getAdapter().LIZ() - 1) {
            i = this.LIZLLL.getAdapter().LIZ() - 1;
            this.LIZLLL.setCurrentIndex(i);
        }
        this.LJIIL = i + i2;
    }

    public final void LIZJ(int i, int i2, int i3, boolean z) {
        int i4;
        int i5;
        int currentItem;
        int i6 = this.LJ;
        int i7 = this.LJFF;
        if (i6 == i7 && this.LJI == this.LJII) {
            i4 = this.LJIIIIZZ;
            i5 = this.LJIIIZ;
        } else {
            if (i == i6 && i2 == this.LJI) {
                i4 = this.LJIIIIZZ;
            } else {
                i4 = 1;
                if (i == i7 && i2 == this.LJII) {
                    i5 = this.LJIIIZ;
                }
            }
            i5 = 31;
        }
        int iLIZ = LIZ(i, i2, i5);
        if (z) {
            currentItem = i3 - i4;
        } else {
            currentItem = this.LIZLLL.getCurrentItem();
        }
        LIZIZ(currentItem, i4, iLIZ, z);
    }
}
