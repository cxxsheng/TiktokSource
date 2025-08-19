package X;

import X.C194724110d;
import X.InterfaceC19375910kU;
import X.InterfaceC194722110b;
import android.content.DialogInterface;
import android.content.res.Resources;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.ui.AlertDialogHelper;
import com.ss.android.ugc.aweme.familiar.snackbar.RemoveFansSnackBarTitleSetting;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS312S0300000_38;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.110d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194724110d implements InterfaceC2240611Cg4 {
    public final FragmentActivity LIZ;
    public final InterfaceC194722110b LIZIZ;
    public BaseNotice LIZJ;
    public INoticeMobParams LIZLLL;
    public AlertDialog LJ;
    public WeakReference<InterfaceC19375910kU> LJFF;
    public final C194723110c LJI;

    @Override // X.InterfaceC2240611Cg4
    public final void LIZIZ(BaseNotice baseNotice, List list, boolean z) {
    }

    @Override // X.InterfaceC2240611Cg4
    public final String LIZJ() {
        return "mute_strategy_follow";
    }

    @Override // X.InterfaceC2240611Cg4
    public final void LIZLLL() {
        AlertDialog alertDialog = this.LJ;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    public final void LJ() {
        InterfaceC19375910kU interfaceC19375910kU;
        WeakReference<InterfaceC19375910kU> weakReference = this.LJFF;
        if (weakReference != null && (interfaceC19375910kU = weakReference.get()) != null) {
            interfaceC19375910kU.LJ();
        }
        WeakReference<InterfaceC19375910kU> weakReference2 = this.LJFF;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        this.LJFF = null;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDataChange(C2241181Cgz event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJ();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFilterChange(C194725110e event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJ();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.110c] */
    public C194724110d(FragmentActivity activity, C2241321ChD adapter) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.LIZ = activity;
        this.LIZIZ = adapter;
        EventBusWrapper.safeRegisterOnCreate(this, activity);
        this.LJI = new ByteXGenericLifecycleObserver() { // from class: X.110c
            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
            }

            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_PAUSE) {
                    onPause();
                } else if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                this.a.LJ();
            }
        };
    }

    @Override // X.InterfaceC2240611Cg4
    public final void LIZ(final BaseNotice baseNotice, final int i, final INoticeMobParams iNoticeMobParams) throws Resources.NotFoundException {
        C2242301Cin c2242301Cin;
        List<User> listLJJIJL;
        User user;
        Intrinsics.checkNotNullParameter(baseNotice, "baseNotice");
        this.LIZJ = baseNotice;
        this.LIZLLL = iNoticeMobParams;
        final ArrayList arrayList = new ArrayList();
        C2242301Cin c2242301Cin2 = baseNotice.interactiveGeneralNoticeStruct;
        if (c2242301Cin2 != null && c2242301Cin2.LJJIIZ() == 0 && (c2242301Cin = baseNotice.interactiveGeneralNoticeStruct) != null && (listLJJIJL = c2242301Cin.LJJIJL()) != null && (user = listLJJIJL.get(0)) != null && C19315810an.LJIIJ(user)) {
            arrayList.add("移除粉丝");
        }
        String string = this.LIZ.getResources().getString(R.string.__res_0x7f11230c);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        arrayList.add(string);
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: X.110a
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                String nid;
                String nid2;
                long j;
                if (Intrinsics.areEqual(arrayList.get(i2), "移除粉丝")) {
                    final C194724110d c194724110d = this;
                    BaseNotice baseNotice2 = baseNotice;
                    INoticeMobParams iNoticeMobParams2 = iNoticeMobParams;
                    if (baseNotice2 == null) {
                        c194724110d.getClass();
                    } else {
                        int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends BaseNotice>) c194724110d.LIZIZ.getData(), baseNotice2);
                        BaseNotice baseNotice3 = (BaseNotice) CollectionsKt___CollectionsKt.getOrNull(c194724110d.LIZIZ.getData(), iIndexOf - 1);
                        String str = "";
                        if (baseNotice3 == null || (nid = baseNotice3.getNid()) == null) {
                            nid = "";
                        }
                        BaseNotice baseNotice4 = (BaseNotice) CollectionsKt___CollectionsKt.getOrNull(c194724110d.LIZIZ.getData(), iIndexOf + 1);
                        if (baseNotice4 == null || (nid2 = baseNotice4.getNid()) == null) {
                            nid2 = "";
                        }
                        Pair pair = new Pair(nid, nid2);
                        C2264311DdC c2264311DdC = C2264311DdC.LIZIZ;
                        FragmentActivity fragmentActivity = c194724110d.LIZ;
                        C19362210iH c19362210iH = new C19362210iH((String) RemoveFansSnackBarTitleSetting.LIZ.getValue(), null);
                        ALambdaS511S0200000_38 aLambdaS511S0200000_38 = new ALambdaS511S0200000_38(c194724110d, baseNotice2, BalanceExecutionNormalLow.ID);
                        Function4<Integer, String, Object, List<? extends String>, Unit> function4 = new Function4<Integer, String, Object, List<? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.socialnotice.view.mute.FollowNoticeMute$showRemoveFansSnackBar$snackBar$2
                            {
                                super(4);
                            }

                            @Override // kotlin.jvm.functions.Function4
                            public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str2, Object obj, List<? extends String> list) {
                                BaseNotice baseNotice5;
                                String str3;
                                String str4;
                                num.intValue();
                                List<? extends String> list2 = list;
                                C194724110d c194724110d2 = c194724110d;
                                c194724110d2.getClass();
                                if ((obj instanceof BaseNotice) && (baseNotice5 = (BaseNotice) obj) != null) {
                                    InterfaceC194722110b interfaceC194722110b = c194724110d2.LIZIZ;
                                    int i3 = 0;
                                    if (list2 != null) {
                                        str3 = (String) CollectionsKt___CollectionsKt.getOrNull(list2, 0);
                                    } else {
                                        str3 = null;
                                    }
                                    int iLIZ = interfaceC194722110b.LIZ(str3);
                                    InterfaceC194722110b interfaceC194722110b2 = c194724110d2.LIZIZ;
                                    if (list2 != null) {
                                        str4 = (String) CollectionsKt___CollectionsKt.getOrNull(list2, 1);
                                    } else {
                                        str4 = null;
                                    }
                                    int iLIZ2 = interfaceC194722110b2.LIZ(str4);
                                    if (iLIZ >= 0) {
                                        i3 = iLIZ + 1;
                                    } else if (iLIZ2 >= 0) {
                                        i3 = iLIZ2 - 1;
                                    }
                                    c194724110d2.LIZIZ.LJFF(i3, baseNotice5);
                                    WeakReference<InterfaceC19375910kU> weakReference = c194724110d2.LJFF;
                                    if (weakReference != null) {
                                        weakReference.clear();
                                    }
                                    c194724110d2.LJFF = null;
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        ALambdaS312S0300000_38 aLambdaS312S0300000_38 = new ALambdaS312S0300000_38(c194724110d, baseNotice2, iNoticeMobParams2, 20);
                        String nid3 = baseNotice2.getNid();
                        if (nid3 != null) {
                            str = nid3;
                        }
                        InterfaceC19375910kU interfaceC19375910kULJII = c2264311DdC.LJII(new C19362110iG(fragmentActivity, c19362210iH, null, aLambdaS511S0200000_38, function4, aLambdaS312S0300000_38, new C19320510bY(Integer.valueOf(c194724110d.LIZIZ.getData().indexOf(baseNotice2)), baseNotice2, str, CollectionsKt__CollectionsKt.arrayListOf(pair.getFirst(), pair.getSecond()))));
                        WeakReference<InterfaceC19375910kU> weakReference = c194724110d.LJFF;
                        if (weakReference != null && weakReference.get() != null) {
                            j = 800;
                        } else {
                            j = 1;
                        }
                        c194724110d.LJ();
                        MapModeKtxKt.runOnUiThread(c194724110d, j, new ALambdaS869S0100000_38(interfaceC19375910kULJII, 807));
                        c194724110d.LJFF = new WeakReference<>(interfaceC19375910kULJII);
                    }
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
        this.LIZ.getLifecycle().removeObserver(this.LJI);
        this.LIZ.getLifecycle().addObserver(this.LJI);
    }
}
