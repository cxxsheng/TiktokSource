package X;

import android.graphics.drawable.Drawable;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;

/* renamed from: X.0gch, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1176920gch implements InterfaceC1177200gd9<Boolean> {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public Drawable LIZLLL;
    public Drawable LJ;
    public SearchBackgroundConfig LJFF;
    public FragmentActivity LJI;

    /* JADX WARN: Removed duplicated region for block: B:39:0x00d3  */
    @Override // X.InterfaceC1177200gd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC1177720gdz<java.lang.Boolean> LIZ(X.C1177230gdC r11) {
        /*
            r10 = this;
            java.lang.String r0 = "buildParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            android.content.Context r2 = r11.LIZ
            java.lang.String r0 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            androidx.fragment.app.FragmentActivity r2 = (androidx.fragment.app.FragmentActivity) r2
            java.lang.String r5 = r11.LIZIZ
            r10.LJI = r2
            com.ss.android.ugc.aweme.helper.AmbientBackgroundHelper r3 = X.C893090Yu0.LIZ(r2)
            r1 = 2131099990(0x7f060156, float:1.7812349E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r2, r1)
            r10.LIZJ = r0
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r2, r1)
            r10.LIZ = r0
            androidx.fragment.app.FragmentActivity r0 = r10.LJI
            r1 = 2131100034(0x7f060182, float:1.7812438E38)
            java.lang.Integer r0 = X.C1170870gSw.LIZJ(r0, r1)
            if (r0 == 0) goto L36
            int r0 = r0.intValue()
            r10.LIZIZ = r0
        L36:
            boolean r0 = X.C1167710gNq.LIZJ(r2)
            r6 = 1
            r4 = 0
            if (r0 == 0) goto L6d
            java.util.List<java.lang.String> r0 = X.C1167710gNq.LIZ
            com.ss.android.ugc.aweme.search.abtest.experiment.SearchBarStyleExperiment$Config r0 = X.C1167710gNq.LJII()
            r9 = 0
            if (r0 == 0) goto Ld5
            com.ss.android.ugc.aweme.search.abtest.experiment.SearchButtonConfig r8 = r0.getSearchButtonConfig()
        L4b:
            int r7 = r10.LIZ
            boolean r0 = com.ss.android.ugc.aweme.setting.TiktokSkinHelper.isNightMode()
            if (r0 == 0) goto Lcc
            if (r8 == 0) goto Ld3
            java.lang.String r0 = r8.getTextColorDark()
        L59:
            int r0 = X.C1167710gNq.LJIIJ(r0, r7)
            r10.LIZ = r0
            r0 = 6
            X.04AS r0 = X.C1167710gNq.LJIIIIZZ(r2, r9, r4, r0)
            r10.LIZLLL = r0
            r0 = 2
            X.04AS r0 = X.C1167710gNq.LJIIIIZZ(r2, r9, r6, r0)
            r10.LJ = r0
        L6d:
            boolean r0 = com.ss.android.ugc.aweme.discover.absettings.SearchInputStyleAB.LJ(r5)
            if (r0 == 0) goto L7c
            r0 = 2131107186(0x7f061d72, float:1.7826944E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r2, r0)
            r10.LIZ = r0
        L7c:
            boolean r0 = com.ss.android.ugc.aweme.discover.absettings.SearchInputStyleAB.LIZLLL(r5)
            if (r0 == 0) goto Lb0
            java.lang.Integer r0 = X.C1170870gSw.LIZJ(r2, r1)
            if (r0 == 0) goto L8e
            int r0 = r0.intValue()
            r10.LIZIZ = r0
        L8e:
            boolean r0 = com.ss.android.ugc.aweme.discover.absettings.SearchInputStyleAB.LJ(r5)
            if (r0 == 0) goto L9c
            com.ss.android.ugc.aweme.discover.absettings.SearchBarBorder r0 = com.ss.android.ugc.aweme.discover.absettings.SearchInputStyleConfig.LIZ
            android.graphics.drawable.Drawable r0 = com.ss.android.ugc.aweme.discover.absettings.SearchInputStyleConfig.LIZIZ(r5, r6)
            r10.LIZLLL = r0
        L9c:
            boolean r0 = com.ss.android.ugc.aweme.discover.absettings.SearchInputStyleAB.LJ(r5)
            if (r0 == 0) goto Laa
            com.ss.android.ugc.aweme.discover.absettings.SearchBarBorder r0 = com.ss.android.ugc.aweme.discover.absettings.SearchInputStyleConfig.LIZ
            android.graphics.drawable.Drawable r0 = com.ss.android.ugc.aweme.discover.absettings.SearchInputStyleConfig.LIZIZ(r5, r4)
            r10.LJ = r0
        Laa:
            X.0gcl r0 = new X.0gcl
            r0.<init>()
            return r0
        Lb0:
            boolean r0 = com.ss.android.ugc.aweme.discover.absettings.SearchInputStyleAB.LJ(r5)
            if (r0 == 0) goto Lbb
            int r0 = r10.LIZ
            r10.LIZIZ = r0
            goto L8e
        Lbb:
            boolean r0 = com.ss.android.ugc.aweme.discover.absettings.SearchInputStyleAB.LJFF(r5)
            if (r0 == 0) goto L8e
            r1 = 230(0xe6, float:3.22E-43)
            r0 = 255(0xff, float:3.57E-43)
            int r0 = android.graphics.Color.argb(r1, r0, r0, r0)
            r10.LIZIZ = r0
            goto L8e
        Lcc:
            if (r8 == 0) goto Ld3
            java.lang.String r0 = r8.getTextColorLight()
            goto L59
        Ld3:
            r0 = r9
            goto L59
        Ld5:
            r8 = r9
            goto L4b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1176920gch.LIZ(X.0gdC):X.0gdz");
    }
}
