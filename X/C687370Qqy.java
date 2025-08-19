package X;

import android.content.res.Resources;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.android.ug.legacy.api.tile.ITileService;
import com.bytedance.android.ug.legacy.tile.TileServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper;
import com.ss.android.ugc.aweme.shortvideo.scan.record.ScanRecordRootScene;
import com.ss.android.ugc.aweme.shortvideo.widget.TabHost;
import com.ss.android.ugc.gamora.recorder.bottom.TabItemListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Qqy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C687370Qqy extends LogicComponent<InterfaceC684120Qlj> implements InterfaceC684120Qlj, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final List<InterfaceC687330Qqu> c;
    public final C687370Qqy d;
    public final C694510R5y<C686210Qp6> e;
    public final C694510R5y f;
    public final C673910QOs g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final Lazy j;
    public final C680160QfL k;
    public final List<C687440Qr5> l;

    /* renamed from: m, reason: collision with root package name */
    public TabHost f2044m;

    @Override // X.InterfaceC684120Qlj
    public final C694510R5y R0() {
        return this.f;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C687370Qqy.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C687370Qqy.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C687370Qqy.class, "bottomHintApi", "getBottomHintApi()Lcom/ss/android/ugc/aweme/shortvideo/scan/record/ScanBottomHintApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // X.InterfaceC684120Qlj
    public final String P1() {
        String str;
        TabHost tabHost = this.f2044m;
        if (tabHost == null) {
            return "";
        }
        TabHost tabHost2 = this.f2044m;
        if (tabHost2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomTabHost");
            tabHost2 = null;
        }
        Object objLIZ = tabHost.LIZ(tabHost2.getCurrentIndex());
        if (!(objLIZ instanceof String) || (str = (String) objLIZ) == null) {
            return "";
        }
        return str;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        Object next;
        Integer numS0;
        int iIntValue;
        super.onCreate();
        if (!this.a.isAdded(this.g) && this.a.findSceneByTag("ScanBottomTabScene") == null) {
            this.a.add(R.id.vo7, this.g, "ScanBottomTabScene");
        }
        View viewRequireViewById = requireViewById(R.id.b_h_res_0x7f0a1300);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        TabHost tabHost = (TabHost) viewRequireViewById;
        this.f2044m = tabHost;
        TabHost tabHost2 = null;
        if (tabHost == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomTabHost");
            tabHost = null;
        }
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(tabHost, R.id.container);
        for (InterfaceC687330Qqu interfaceC687330Qqu : this.c) {
            interfaceC687330Qqu.initialize();
            C687410Qr2 c687410Qr2LIZIZ = interfaceC687330Qqu.LIZIZ();
            ((ArrayList) this.l).add(new C687440Qr5(c687410Qr2LIZIZ));
            TabHost tabHost3 = this.f2044m;
            if (tabHost3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomTabHost");
                tabHost3 = null;
            }
            C687160Qqd c687160Qqd = new C687160Qqd(tabHost3.getContext(), 0);
            c687160Qqd.setText(c687410Qr2LIZIZ.LIZ);
            c687160Qqd.setTag(c687410Qr2LIZIZ.LIZIZ);
            viewGroup.addView(c687160Qqd, -1);
        }
        TabHost tabHost4 = this.f2044m;
        if (tabHost4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomTabHost");
            tabHost4 = null;
        }
        tabHost4.g.add(new TabHost.OnTabIndexChangedListener() { // from class: X.0Qqz
            @Override // com.ss.android.ugc.aweme.shortvideo.widget.TabHost.OnTabIndexChangedListener
            public final boolean blockSelected(int i, int i2) {
                TabHost tabHost5 = this.LIZ.f2044m;
                if (tabHost5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomTabHost");
                    tabHost5 = null;
                }
                Object objLIZ = tabHost5.LIZ(i2);
                Iterator it = ((ArrayList) this.LIZ.l).iterator();
                while (it.hasNext()) {
                    C687410Qr2 c687410Qr2 = ((C687440Qr5) it.next()).LIZ;
                    Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type kotlin.CharSequence");
                    if (TextUtils.equals((CharSequence) objLIZ, c687410Qr2.LIZIZ)) {
                        TabItemListener tabItemListener = c687410Qr2.LJ;
                        if (tabItemListener == null || !tabItemListener.blockSelected()) {
                            return false;
                        }
                        return true;
                    }
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.widget.TabHost.OnTabIndexChangedListener
            public final void LIZ(int i, int i2, int i3, boolean z) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                String str;
                int iIntValue2;
                String str2;
                ITileService iTileServiceLJIIIZ;
                TabItemListener tabItemListener;
                TabHost tabHost5 = this.LIZ.f2044m;
                String str3 = null;
                if (tabHost5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomTabHost");
                    tabHost5 = null;
                }
                LinearLayout linearLayout = tabHost5.e;
                if (linearLayout == null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout, i2);
                }
                TabHost tabHost6 = this.LIZ.f2044m;
                if (tabHost6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomTabHost");
                    tabHost6 = null;
                }
                Object objLIZ = tabHost6.LIZ(i2);
                if (objLIZ instanceof String) {
                    str = (String) objLIZ;
                } else {
                    str = null;
                }
                if (str == null) {
                    str = "";
                }
                TabHost tabHost7 = this.LIZ.f2044m;
                if (tabHost7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomTabHost");
                    tabHost7 = null;
                }
                Object objLIZ2 = tabHost7.LIZ(i);
                if (objLIZ2 instanceof String) {
                    str3 = (String) objLIZ2;
                }
                Integer numS02 = this.LIZ.s0(str);
                if (numS02 != null) {
                    iIntValue2 = numS02.intValue();
                } else {
                    iIntValue2 = -1;
                }
                Integer numS03 = this.LIZ.s0(str3);
                C687370Qqy c687370Qqy = this.LIZ;
                ((ShortVideoContext) c687370Qqy.h.getValue(c687370Qqy, C687370Qqy.n[0])).LJJ().k = str;
                C684050Qlc.LIZ.getClass();
                C684050Qlc.LIZLLL = str;
                if (z) {
                    C687800Qrf c687800Qrf = C687800Qrf.LIZ;
                    C687800Qrf.LIZJ = str;
                    c687800Qrf.LIZ();
                }
                if (z) {
                    str2 = "default_landing";
                } else {
                    str2 = "click";
                }
                ScanMobHelper.LJIJJ(iIntValue2, str2, numS03, str, str3);
                C686210Qp6 c686210Qp6 = new C686210Qp6(str3, str, i3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                c686210Qp6.LIZJ = z;
                if (!Intrinsics.areEqual(str, "")) {
                    this.LIZ.e.LJI(c686210Qp6);
                }
                C687370Qqy c687370Qqy2 = this.LIZ;
                c687370Qqy2.getClass();
                C686190Qp4 c686190Qp4 = new C686190Qp4(c686210Qp6.LIZJ);
                c686190Qp4.LIZIZ = c686210Qp6;
                List<C687440Qr5> bottomTabModels = c687370Qqy2.l;
                Intrinsics.checkNotNullParameter(bottomTabModels, "bottomTabModels");
                ArrayList arrayList = (ArrayList) bottomTabModels;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C687410Qr2 c687410Qr2 = ((C687440Qr5) it.next()).LIZ;
                    if (TextUtils.equals((CharSequence) c686210Qp6.LJFF, c687410Qr2.LIZIZ) && (tabItemListener = c687410Qr2.LJ) != null) {
                        tabItemListener.LIZ(c687410Qr2, c686190Qp4);
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    C687410Qr2 c687410Qr22 = ((C687440Qr5) it2.next()).LIZ;
                    Object obj = c686210Qp6.LJI;
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.CharSequence");
                    if (TextUtils.equals((CharSequence) obj, c687410Qr22.LIZIZ)) {
                        TabItemListener tabItemListener2 = c687410Qr22.LJ;
                        if (tabItemListener2 != null) {
                            tabItemListener2.LIZIZ(c687410Qr22, c686190Qp4);
                        }
                        InterfaceC684570QmS interfaceC684570QmS = (InterfaceC684570QmS) c687370Qqy2.k.getValue(c687370Qqy2, C687370Qqy.n[2]);
                        if (interfaceC684570QmS != null) {
                            interfaceC684570QmS.setHint(C687680QrT.LIZ(c687410Qr22.LIZIZ));
                        }
                        int i4 = c686210Qp6.LIZ;
                        if (i4 == 1 || i4 == 2) {
                            try {
                                Vibrator vibrator = (Vibrator) c687370Qqy2.j.getValue();
                                if (vibrator != null) {
                                    vibrator.vibrate(30L);
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.sca.rec.tab.sca25", "vib", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                    }
                }
                if (Intrinsics.areEqual(c686210Qp6.LJI, "scan") && (iTileServiceLJIIIZ = TileServiceImpl.LJIIIZ()) != null) {
                    iTileServiceLJIIIZ.LIZJ();
                }
                ScanMobHelper.LJIIIIZZ = System.currentTimeMillis();
            }
        });
        Iterator it = ((ArrayList) this.l).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C687440Qr5) next).LIZ.LIZLLL) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C687440Qr5 c687440Qr5 = (C687440Qr5) next;
        if (c687440Qr5 != null && (numS0 = s0(c687440Qr5.LIZ.LIZIZ)) != null && (iIntValue = numS0.intValue()) >= 0) {
            TabHost tabHost5 = this.f2044m;
            if (tabHost5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomTabHost");
            } else {
                tabHost2 = tabHost5;
            }
            tabHost2.LJFF(iIntValue, 0, true, true);
        }
    }

    public final Integer s0(Object obj) {
        TabHost tabHost = this.f2044m;
        if (tabHost == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomTabHost");
            tabHost = null;
        }
        int tabCount = tabHost.getTabCount();
        for (int i = 0; i < tabCount; i++) {
            TabHost tabHost2 = this.f2044m;
            if (tabHost2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomTabHost");
                tabHost2 = null;
            }
            if (Intrinsics.areEqual(obj, tabHost2.LIZ(i))) {
                return Integer.valueOf(i);
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0QOs] */
    public C687370Qqy(ScanRecordRootScene parentScene, ObjectContainer diContainer, List bottoms) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(bottoms, "bottoms");
        this.a = parentScene;
        this.b = diContainer;
        this.c = bottoms;
        this.d = this;
        C694510R5y<C686210Qp6> c694510R5y = new C694510R5y<>();
        this.e = c694510R5y;
        this.f = c694510R5y;
        this.g = new Scene() { // from class: X.0QOs
            @Override // com.bytedance.scene.Scene
            public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(container, "container");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2d88, container, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
        };
        this.h = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.i = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 632));
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC684570QmS.class);
        this.l = new ArrayList();
    }
}
