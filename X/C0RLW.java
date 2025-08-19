package X;

import Y.ACListenerS40S0100000_2;
import Y.AComparatorS69S0000000_16;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.external.IScanExtService;
import com.ss.android.ugc.aweme.services.external.ScanHistory;
import com.ss.android.ugc.aweme.shortvideo.ScanParam;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper;
import com.ss.android.ugc.aweme.shortvideo.scan.record.ScanRecordRootScene;
import com.ss.android.ugc.aweme.shortvideo.scan.record.tag.ScanTagScene;
import com.ss.android.ugc.aweme.shortvideo.scan.record.tag.ScanTagView;
import com.ss.android.ugc.aweme.shortvideo.scan.result.CommonScanItem;
import com.ss.android.ugc.aweme.shortvideo.scan.result.ScanResultModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* renamed from: X.0RLW, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RLW extends UIStateComponent<InterfaceC684470QmI, C698460RLd, C1251204oF> implements InterfaceC684470QmI, InterfaceC680210QfQ, InterfaceC698440RLb {
    public static final /* synthetic */ KProperty<Object>[] r;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final int c;
    public final C0RLW d;
    public final Function0<C698460RLd> e;
    public final Function0<C1251204oF> f;
    public final C680150QfK g;
    public final Lazy h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final C680150QfK k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f2071m;
    public final C680150QfK n;
    public Disposable o;
    public boolean p;
    public Integer q;

    @Override // com.bytedance.als.ui.UIStateComponent, com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.d;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C698460RLd> getDefaultStates() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1251204oF> getSceneActions() {
        return this.f;
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.j.getValue(this, r[2]);
    }

    public final ScanTagScene s0() {
        return (ScanTagScene) this.h.getValue();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ((C0R17) this.g.getValue(this, r[0])).T21(this);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0RLW.class, "scanCoreApiComponent", "getScanCoreApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/scan/base/ScanCoreApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0RLW.class, "scanRepo", "getScanRepo()Lcom/ss/android/ugc/aweme/shortvideo/scan/result/IScanResultRepo;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C0RLW.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C0RLW.class, "scanHistoryRepo", "getScanHistoryRepo()Lcom/ss/android/ugc/aweme/shortvideo/scan/history/IScanHistoryRepo;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C0RLW.class, "scanContext", "getScanContext()Lcom/ss/android/ugc/aweme/shortvideo/scan/IScanBaseContext;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C0RLW.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(C0RLW.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl7);
        r = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    @Override // X.InterfaceC698440RLb
    public final boolean LLLLLLZZ(ScanResultModel resultModel) {
        Intrinsics.checkNotNullParameter(resultModel, "resultModel");
        ArrayList<CommonScanItem> commonScanItems = resultModel.getCommonScanItems();
        ArrayList arrayList = new ArrayList();
        Iterator<CommonScanItem> it = commonScanItems.iterator();
        while (it.hasNext()) {
            CommonScanItem next = it.next();
            String label = next.getLabel();
            if (label != null && label.length() > 0) {
                arrayList.add(next);
            }
        }
        final CommonScanItem commonScanItem = (CommonScanItem) CollectionsKt___CollectionsKt.getOrNull(CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS69S0000000_16(19)), 0);
        View view = s0().getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Qm6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int width;
                    float f;
                    int height;
                    ViewGroup viewGroup;
                    Boolean boolValueOf = null;
                    if (commonScanItem == null) {
                        C0RLW c0rlw = this;
                        c0rlw.q = null;
                        ScanTagView scanTagView = c0rlw.s0().h;
                        if (scanTagView != null) {
                            scanTagView.LIZ();
                        }
                        this.s0().LLJJIJIL();
                        return;
                    }
                    ScanTagScene scanTagSceneS0 = this.s0();
                    CommonScanItem commonScanItem2 = commonScanItem;
                    scanTagSceneS0.getClass();
                    Intrinsics.checkNotNullParameter(commonScanItem2, "commonScanItem");
                    if (!scanTagSceneS0.l) {
                        if (scanTagSceneS0.h == null) {
                            Context context = scanTagSceneS0.getView().getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            scanTagSceneS0.h = new ScanTagView(context);
                            View view2 = scanTagSceneS0.getView();
                            if ((view2 instanceof ViewGroup) && (viewGroup = (ViewGroup) view2) != null) {
                                viewGroup.addView(scanTagSceneS0.h);
                            }
                            ScanTagView scanTagView2 = scanTagSceneS0.h;
                            if (scanTagView2 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(scanTagView2, new ACListenerS40S0100000_2(scanTagSceneS0, 3943));
                            }
                        }
                        float f2 = 0.0f;
                        if (scanTagSceneS0.i == null) {
                            scanTagSceneS0.i = new RectF(UIUtils.dip2Px(scanTagSceneS0.getView().getContext(), 12.0f), 0.0f, scanTagSceneS0.getView().getWidth() - UIUtils.dip2Px(scanTagSceneS0.getView().getContext(), 24.0f), scanTagSceneS0.getView().getHeight() - UIUtils.dip2Px(scanTagSceneS0.getView().getContext(), 251.0f));
                        }
                        Integer num = scanTagSceneS0.j;
                        if (num != null) {
                            width = num.intValue();
                        } else {
                            width = scanTagSceneS0.getView().getWidth();
                        }
                        float f3 = width;
                        PointF center = commonScanItem2.getCenter();
                        if (center != null) {
                            f = center.x;
                        } else {
                            f = 0.0f;
                        }
                        float f4 = f * f3;
                        Integer num2 = scanTagSceneS0.k;
                        if (num2 != null) {
                            height = num2.intValue();
                        } else {
                            height = scanTagSceneS0.getView().getHeight();
                        }
                        float f5 = height;
                        float f6 = 1;
                        PointF center2 = commonScanItem2.getCenter();
                        if (center2 != null) {
                            f2 = center2.y;
                        }
                        float f7 = (f6 - f2) * f5;
                        ScanTagView scanTagView3 = scanTagSceneS0.h;
                        if (scanTagView3 != null) {
                            boolValueOf = Boolean.valueOf(scanTagView3.LIZIZ(f4, f7, scanTagSceneS0.i, commonScanItem2, (C0RLX) scanTagSceneS0.f.getValue(scanTagSceneS0, ScanTagScene.f12531m[4])));
                        }
                        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                            scanTagSceneS0.LLJJIJIIJIL();
                        } else {
                            scanTagSceneS0.LLJJIJIL();
                        }
                    }
                    this.q = Integer.valueOf(commonScanItem.getTrack_id());
                }
            });
        }
        return false;
    }

    @Override // X.InterfaceC684470QmI
    public final void rf(boolean z) throws Resources.NotFoundException {
        if (z) {
            if (!this.a.isAdded(s0())) {
                this.a.add(this.c, s0(), "ScanTagScene");
            }
            this.a.show(s0());
        } else {
            if (this.a.isAdded(s0())) {
                this.a.hide(s0());
                ScanTagView scanTagView = s0().h;
                if (scanTagView != null) {
                    scanTagView.LIZ();
                }
            }
            this.q = null;
        }
    }

    public C0RLW(ObjectContainer diContainer, ScanRecordRootScene parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = R.id.vo9;
        this.d = this;
        this.e = AFLambdaS314S0000000_16.get$arr$(585);
        this.f = new ALambdaS847S0100000_16(this, 634);
        this.g = C680170QfM.LIZ(diContainer, C0R17.class);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 633));
        this.i = C680170QfM.LIZ(diContainer, C0RLX.class);
        this.j = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.k = C680170QfM.LIZ(diContainer, C0RLY.class);
        this.l = C680170QfM.LIZ(diContainer, InterfaceC698430RLa.class);
        this.f2071m = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.n = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.p = true;
    }

    public static final void t0(C0RLW c0rlw, long j, String str, CommonScanItem commonScanItem) {
        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(commonScanItem);
        List<CommonScanItem> listLIZ = ((C0RLX) c0rlw.i.getValue(c0rlw, r[1])).LIZ();
        if (listLIZ != null) {
            CollectionsKt___CollectionsKt.plus((Collection) arrayListArrayListOf, (Iterable) listLIZ);
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListArrayListOf, 10));
        Iterator it = arrayListArrayListOf.iterator();
        while (it.hasNext()) {
            arrayList.add(C698470RLe.LIZ((CommonScanItem) it.next()));
        }
        Activity activity = (Activity) c0rlw.f2071m.getValue(c0rlw, r[5]);
        IScanExtService.Builder builder = new IScanExtService.Builder();
        builder.pageType("result");
        builder.pageRatio(0.6f);
        builder.showBg(1);
        String enterFrom = c0rlw.getShortVideoContext().getEditReportModel().getEnterFrom();
        if (enterFrom.length() <= 0) {
            enterFrom = c0rlw.getShortVideoContext().LJJ().c;
        }
        builder.enterFrom(enterFrom);
        builder.enterFromSecond(c0rlw.getShortVideoContext().LJJ().b);
        builder.qrcodeEnterMethod("scan_cam");
        builder.groupId(c0rlw.getShortVideoContext().m6);
        builder.searchFrom("scan_mode");
        builder.showSelector(1);
        String str2 = c0rlw.getShortVideoContext().LJJ().k;
        if (str2 == null) {
            str2 = "scan";
        }
        builder.scanTabName(str2);
        builder.clickSearchAt(j);
        ScanHistory scanHistory = new ScanHistory("", 0L, str, arrayList, null);
        IScanExtService.MobBuilder mobBuilder = new IScanExtService.MobBuilder();
        mobBuilder.setEnterFrom(ScanMobHelper.LIZIZ());
        mobBuilder.setScanType("auto_scan");
        mobBuilder.setScanId(commonScanItem.getId());
        mobBuilder.setSpecies(commonScanItem.getSpecies());
        mobBuilder.setLabel(commonScanItem.getLabel());
        ShortVideoContext shortVideoContext = c0rlw.getShortVideoContext();
        ScanParam scanParamLJJ = shortVideoContext.LJJ();
        scanParamLJJ.getClass();
        scanParamLJJ.d = "auto_scan";
        ScanParam scanParamLJJ2 = shortVideoContext.LJJ();
        C684050Qlc.LIZ.getClass();
        scanParamLJJ2.LIZIZ(C684050Qlc.LIZIZ);
        C698520RLj.LIZJ(activity, builder, scanHistory, mobBuilder, true);
    }
}
