package X;

import Y.ACListenerS65S0100000_28;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.util.TypedValue;
import android.widget.ImageView;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.dux.infopanel.DuxInfoPanelView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelDoubleBtnActionView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelSingleBtnActionView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.ui.AlertDialogHelper;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1Cfm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2240431Cfm implements InterfaceC2240611Cg4 {
    public final FragmentActivity LIZ;
    public final InterfaceC194722110b LIZIZ;
    public BaseNotice LIZJ;
    public INoticeMobParams LIZLLL;
    public AlertDialog LJ;
    public List<C1324530kSm> LJFF;
    public boolean LJI;
    public DuxBasicPanel LJII;
    public final List<String> LJIIIIZZ;

    @Override // X.InterfaceC2240611Cg4
    public final String LIZJ() {
        return "mute_strategy_for_general_mute";
    }

    @Override // X.InterfaceC2240611Cg4
    public final void LIZLLL() {
        AlertDialog alertDialog = this.LJ;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    public C2240431Cfm(FragmentActivity activity, C2241321ChD adapter) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.LIZ = activity;
        this.LIZIZ = adapter;
        this.LJIIIIZZ = new ArrayList();
    }

    public final void LJ(final List list, final boolean z) {
        Long l;
        if (!NetworkUtils.isNetworkAvailable(this.LIZ)) {
            DmtToast.makeNegativeToast(this.LIZ, R.string.network_unavailable).show();
            return;
        }
        BaseNotice baseNotice = this.LIZJ;
        if (baseNotice != null) {
            l = baseNotice.interactiveBizId;
        } else {
            l = null;
        }
        Single.fromObservable(C158T.b.dispatchAction(7, l, GsonUtil.toJson(new C0US0(Boolean.valueOf(z), list)))).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<C20461814vF>() { // from class: X.1Cfl
            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C819600Vyl.LIZ(this.a.LIZ, e);
            }

            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                this.a.LIZIZ.addDisposable(d);
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(C20461814vF c20461814vF) {
                C20461814vF response = c20461814vF;
                Intrinsics.checkNotNullParameter(response, "response");
                C2240431Cfm c2240431Cfm = this.a;
                BaseNotice baseNotice2 = c2240431Cfm.LIZJ;
                if (baseNotice2 != null) {
                    boolean z2 = z;
                    List<String> list2 = list;
                    List<String> listLIZLLL = response.LIZLLL();
                    if (listLIZLLL != null) {
                        list2 = listLIZLLL;
                    }
                    c2240431Cfm.LIZIZ(baseNotice2, list2, z2);
                }
                if (!z) {
                    FragmentActivity fragmentActivity = this.a.LIZ;
                    DmtToast.makeNegativeToast(fragmentActivity, fragmentActivity.getResources().getString(R.string.__res_0x7f110af6)).show();
                }
            }
        });
    }

    @Override // X.InterfaceC2240611Cg4
    public final void LIZ(final BaseNotice baseNotice, final int i, final INoticeMobParams iNoticeMobParams) throws Resources.NotFoundException {
        List<C1324530kSm> listLIZ;
        int size;
        boolean z;
        boolean zAreEqual;
        int i2;
        Map<String, Object> map;
        Collection<Object> collectionValues;
        C2240411Cfk c2240411CfkLIZIZ;
        Intrinsics.checkNotNullParameter(baseNotice, "baseNotice");
        this.LIZJ = baseNotice;
        this.LIZLLL = iNoticeMobParams;
        C2240441Cfn c2240441Cfn = baseNotice.disableInfo;
        if (c2240441Cfn != null && (c2240411CfkLIZIZ = c2240441Cfn.LIZIZ()) != null) {
            listLIZ = c2240411CfkLIZIZ.LIZ();
        } else {
            listLIZ = null;
        }
        this.LJFF = listLIZ;
        if (listLIZ != null) {
            size = listLIZ.size();
        } else {
            size = 0;
        }
        if (size > 1) {
            z = true;
        } else {
            z = false;
        }
        this.LJI = z;
        final ArrayList arrayList = new ArrayList();
        C2240441Cfn c2240441Cfn2 = baseNotice.disableInfo;
        if (c2240441Cfn2 != null) {
            zAreEqual = Intrinsics.areEqual(c2240441Cfn2.LIZLLL(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual && baseNotice.disableKeysMap != null) {
            BaseNotice baseNotice2 = this.LIZJ;
            if (baseNotice2 != null && (map = baseNotice2.disableKeysMap) != null && (collectionValues = map.values()) != null && collectionValues.contains(1)) {
                String string = this.LIZ.getResources().getString(R.string.__res_0x7f110fad);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                arrayList.add(string);
            } else {
                String string2 = this.LIZ.getResources().getString(R.string.__res_0x7f1160e4);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                arrayList.add(string2);
            }
        }
        Resources resources = this.LIZ.getResources();
        if (C2240661Cg9.LJIIIIZZ(baseNotice)) {
            i2 = R.string.__res_0x7f112315;
        } else {
            i2 = R.string.__res_0x7f11230c;
        }
        String string3 = resources.getString(i2);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        arrayList.add(string3);
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: X.1Cfj
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                String strLIZ;
                C1324530kSm c1324530kSm;
                DuxInfoPanelSingleBtnActionView duxInfoPanelSingleBtnActionView;
                String strLIZJ;
                C2240441Cfn c2240441Cfn3;
                C2240411Cfk c2240411CfkLIZIZ2;
                String strLIZIZ;
                C2240441Cfn c2240441Cfn4;
                C2240411Cfk c2240411CfkLIZIZ3;
                String strLIZ2;
                String strLIZ3;
                C1324530kSm c1324530kSm2;
                C1324530kSm c1324530kSm3;
                if (Intrinsics.areEqual(arrayList.get(i3), this.LIZ.getResources().getString(R.string.__res_0x7f110fad))) {
                    for (String str : baseNotice.disableKeysMap.keySet()) {
                        if (Intrinsics.areEqual(baseNotice.disableKeysMap.get(str), (Object) 1)) {
                            List<String> list = this.LJIIIIZZ;
                            Intrinsics.checkNotNull(str);
                            ((ArrayList) list).add(str);
                        }
                    }
                    C2240431Cfm c2240431Cfm = this;
                    c2240431Cfm.LJ(c2240431Cfm.LJIIIIZZ, false);
                    C2242281Cil.LJ(baseNotice, iNoticeMobParams);
                } else if (Intrinsics.areEqual(arrayList.get(i3), this.LIZ.getResources().getString(R.string.__res_0x7f1160e4))) {
                    C2240431Cfm c2240431Cfm2 = this;
                    ((ArrayList) c2240431Cfm2.LJIIIIZZ).clear();
                    DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
                    builder.LJIILL = true;
                    DuxInfoPanelView duxInfoPanelView = new DuxInfoPanelView(c2240431Cfm2.LIZ, 0);
                    duxInfoPanelView.setMinHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    String str2 = "";
                    if (c2240431Cfm2.LJI) {
                        DuxInfoPanelDoubleBtnActionView duxInfoPanelDoubleBtnActionView = new DuxInfoPanelDoubleBtnActionView(c2240431Cfm2.LIZ, DuxInfoPanelDoubleBtnActionView.Style.PRIMARY_SECONDARY, false, 12);
                        ACListenerS65S0100000_28 aCListenerS65S0100000_28 = new ACListenerS65S0100000_28(c2240431Cfm2, 73);
                        ACListenerS65S0100000_28 aCListenerS65S0100000_282 = new ACListenerS65S0100000_28(c2240431Cfm2, 74);
                        List<C1324530kSm> list2 = c2240431Cfm2.LJFF;
                        if (list2 == null || (c1324530kSm3 = (C1324530kSm) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) == null || (strLIZ2 = c1324530kSm3.LIZ()) == null) {
                            strLIZ2 = "关闭全部通知";
                        }
                        duxInfoPanelDoubleBtnActionView.configLeftBtn(strLIZ2, aCListenerS65S0100000_28);
                        List<C1324530kSm> list3 = c2240431Cfm2.LJFF;
                        if (list3 == null || (c1324530kSm2 = (C1324530kSm) CollectionsKt___CollectionsKt.lastOrNull((List) list3)) == null || (strLIZ3 = c1324530kSm2.LIZ()) == null) {
                            strLIZ3 = "";
                        }
                        duxInfoPanelDoubleBtnActionView.configRightBtn(strLIZ3, aCListenerS65S0100000_282);
                        duxInfoPanelSingleBtnActionView = duxInfoPanelDoubleBtnActionView;
                    } else {
                        DuxInfoPanelSingleBtnActionView duxInfoPanelSingleBtnActionView2 = new DuxInfoPanelSingleBtnActionView(c2240431Cfm2.LIZ, DuxInfoPanelSingleBtnActionView.Style.PRIMARY);
                        List<C1324530kSm> list4 = c2240431Cfm2.LJFF;
                        if (list4 == null || (c1324530kSm = (C1324530kSm) CollectionsKt___CollectionsKt.firstOrNull((List) list4)) == null || (strLIZ = c1324530kSm.LIZ()) == null) {
                            strLIZ = "关闭通知";
                        }
                        duxInfoPanelSingleBtnActionView2.setBtnText(strLIZ);
                        duxInfoPanelSingleBtnActionView2.setBtnOnClickListener(new ACListenerS65S0100000_28(c2240431Cfm2, 75));
                        duxInfoPanelSingleBtnActionView = duxInfoPanelSingleBtnActionView2;
                    }
                    duxInfoPanelView.setBottomActionView(duxInfoPanelSingleBtnActionView, true);
                    ImageView topImgView = duxInfoPanelView.getTopImgView();
                    float f = 80;
                    ViewExtensionFunctionsKt.updateLayoutSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), topImgView);
                    ViewExtensionFunctionsKt.setMargin(topImgView, 0, 0, 0, 0);
                    topImgView.setImageResource(R.drawable.__res_0x7f08093f);
                    BaseNotice baseNotice3 = c2240431Cfm2.LIZJ;
                    if (baseNotice3 == null || (c2240441Cfn4 = baseNotice3.disableInfo) == null || (c2240411CfkLIZIZ3 = c2240441Cfn4.LIZIZ()) == null || (strLIZJ = c2240411CfkLIZIZ3.LIZJ()) == null) {
                        strLIZJ = "";
                    }
                    duxInfoPanelView.setTitle(strLIZJ);
                    BaseNotice baseNotice4 = c2240431Cfm2.LIZJ;
                    if (baseNotice4 != null && (c2240441Cfn3 = baseNotice4.disableInfo) != null && (c2240411CfkLIZIZ2 = c2240441Cfn3.LIZIZ()) != null && (strLIZIZ = c2240411CfkLIZIZ2.LIZIZ()) != null) {
                        str2 = strLIZIZ;
                    }
                    duxInfoPanelView.setDesc(str2);
                    builder.content(duxInfoPanelView);
                    BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(c2240431Cfm2.LIZ, null, null, false, false, 30, null);
                    float f2 = 32;
                    ViewExtensionFunctionsKt.updateLayoutSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), basicPanelDefaultHeader.LJII);
                    basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS65S0100000_28(c2240431Cfm2, 76));
                    basicPanelDefaultHeader.switchToBlackIconStyle();
                    builder.header(basicPanelDefaultHeader);
                    ACListenerS65S0100000_28 aCListenerS65S0100000_283 = new ACListenerS65S0100000_28(c2240431Cfm2, 77);
                    builder.getClass();
                    builder.LJJIIZ = aCListenerS65S0100000_283;
                    builder.allowHeaderFloating(true);
                    DuxBasicPanel duxBasicPanelBuild = builder.build();
                    c2240431Cfm2.LJII = duxBasicPanelBuild;
                    if (duxBasicPanelBuild != null) {
                        duxBasicPanelBuild.show(c2240431Cfm2.LIZ.getSupportFragmentManager(), (String) null);
                    }
                    C2242281Cil.LJIIIIZZ(baseNotice, "click", "all", iNoticeMobParams);
                } else {
                    this.LIZIZ.LIZJ(i, iNoticeMobParams);
                }
                dialogInterface.dismiss();
            }
        };
        AlertDialogHelper alertDialogHelper = new AlertDialogHelper(this.LIZ);
        alertDialogHelper.setAdapter(new C1079080e4t(this.LIZ, (CharSequence[]) arrayList.toArray(new CharSequence[0])), onClickListener);
        AlertDialog alertDialogCreate = alertDialogHelper.LIZ.create();
        this.LJ = alertDialogCreate;
        if (alertDialogCreate != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(alertDialogCreate);
        }
    }

    @Override // X.InterfaceC2240611Cg4
    public final void LIZIZ(BaseNotice baseNotice, List list, boolean z) {
        Map<String, Object> map;
        int i;
        Map<String, Object> map2;
        int i2;
        for (BaseNotice baseNotice2 : this.LIZIZ.getData()) {
            if (baseNotice2.disableInfo != null && (map2 = baseNotice2.disableKeysMap) != null) {
                for (String str : map2.keySet()) {
                    if (list != null && list.contains(str)) {
                        Map<String, Object> disableKeysMap = baseNotice2.disableKeysMap;
                        Intrinsics.checkNotNullExpressionValue(disableKeysMap, "disableKeysMap");
                        if (z) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        disableKeysMap.put(str, Integer.valueOf(i2));
                        C2240441Cfn c2240441Cfn = baseNotice2.disableInfo;
                        if (c2240441Cfn != null) {
                            c2240441Cfn.LJ(GsonUtil.toJson(baseNotice2.disableKeysMap));
                        }
                    }
                }
            }
        }
        for (BaseNotice baseNotice3 : this.LIZIZ.LIZLLL()) {
            if (baseNotice3.disableInfo != null && (map = baseNotice3.disableKeysMap) != null) {
                for (String str2 : map.keySet()) {
                    if (list != null && list.contains(str2)) {
                        Map<String, Object> disableKeysMap2 = baseNotice3.disableKeysMap;
                        Intrinsics.checkNotNullExpressionValue(disableKeysMap2, "disableKeysMap");
                        if (z) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                        disableKeysMap2.put(str2, Integer.valueOf(i));
                        C2240441Cfn c2240441Cfn2 = baseNotice3.disableInfo;
                        if (c2240441Cfn2 != null) {
                            c2240441Cfn2.LJ(GsonUtil.toJson(baseNotice3.disableKeysMap));
                        }
                    }
                }
            }
        }
        this.LIZIZ.notifyDataSetChanged();
        this.LIZIZ.LJI(new C2236401CYh(baseNotice, list, z));
    }
}
