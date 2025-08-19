package X;

import Y.AObserverS101S0101000_33;
import Y.AObserverS263S0100000_33;
import Y.AObserverS397S0200000_33;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.horizon.adapter.HorizonPagerAdapter;
import com.bytedance.android.horizon.api.IHorizonView;
import com.bytedance.android.horizon.base.HorizonItemViewModelOwner;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.holder.video.SimpleVideoPlayPresenter;
import com.bytedance.android.horizon.holder.video.VideoHolderAbility;
import com.bytedance.android.horizon.viewmodel.HorizonItemViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0tG3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1662600tG3 extends SimpleVideoPlayPresenter implements HorizonItemViewModelOwner {
    public final C1662030tF8 p;
    public final HorizonItemViewModel q;

    @Override // com.bytedance.android.horizon.base.HorizonItemViewModelOwner
    public final String getUniqueKey() {
        String uniqueKey;
        IHorizonView iHorizonView = this.c.LJIIIZ;
        if (iHorizonView == null || (uniqueKey = iHorizonView.getUniqueKey()) == null) {
            return "";
        }
        return uniqueKey;
    }

    public final String LJI() {
        InterfaceC1662160tFL videoModel;
        InterfaceC20076613aD interfaceC20076613aDLIZ;
        String key;
        HorizonStruct horizonStruct = this.i;
        if (horizonStruct == null || (videoModel = horizonStruct.getVideoModel()) == null || (interfaceC20076613aDLIZ = videoModel.LIZ()) == null || (key = interfaceC20076613aDLIZ.getKey()) == null) {
            return "";
        }
        return key;
    }

    @Override // com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1660690tCy
    public final void onViewHolderUnSelected() {
        InterfaceC1660950tDO interfaceC1660950tDO;
        InterfaceC1660400tCV interfaceC1660400tCVLJIIIIZZ;
        HorizonPagerAdapter.Holder childViewHolder;
        HorizonItemViewModel horizonItemViewModel = this.q;
        if (horizonItemViewModel != null && horizonItemViewModel.cl1() && (interfaceC1660950tDO = this.c.LJIIJ) != null && (interfaceC1660400tCVLJIIIIZZ = interfaceC1660950tDO.LJIIIIZZ()) != null) {
            IHorizonView iHorizonView = this.c.LJIIIZ;
            if (iHorizonView != null) {
                childViewHolder = iHorizonView.getChildViewHolder(this.a);
            } else {
                childViewHolder = null;
            }
            interfaceC1660400tCVLJIIIIZZ.LJJIIZI(childViewHolder);
        }
    }

    @Override // com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1663700tHp
    public final void LIZLLL(boolean z) {
        InterfaceC1662150tFK interfaceC1662150tFK;
        InterfaceC20091213cZ interfaceC20091213cZ = null;
        this.i = null;
        if (z && this.c.LIZIZ().LJJIL && (interfaceC1662150tFK = (InterfaceC1662150tFK) this.f5538m.getValue()) != null) {
            WeakReference<InterfaceC20091213cZ> weakReference = this.n.o;
            if (weakReference != null) {
                interfaceC20091213cZ = weakReference.get();
            }
            interfaceC1662150tFK.LJIIIZ(interfaceC20091213cZ);
        }
    }

    @Override // com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1660690tCy
    public final void onViewHolderSelected(int i) {
        Integer numValueOf;
        boolean z;
        InterfaceC1662150tFK interfaceC1662150tFK;
        InterfaceC20091213cZ interfaceC20091213cZ;
        C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VH-");
        WeakReference<InterfaceC20091213cZ> weakReference = this.n.o;
        InterfaceC20091213cZ interfaceC20091213cZ2 = null;
        if (weakReference != null && (interfaceC20091213cZ = weakReference.get()) != null) {
            numValueOf = Integer.valueOf(interfaceC20091213cZ.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" onViewHolderSelected-");
        sb.append(i);
        sb.append(", hasBind ");
        if (this.i != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        c1664120tIV.LIZ("horizon_video", StringBuilderCache.release(sb));
        HorizonItemViewModel horizonItemViewModel = this.q;
        if (horizonItemViewModel != null && horizonItemViewModel.cl1() && (interfaceC1662150tFK = (InterfaceC1662150tFK) this.f5538m.getValue()) != null) {
            WeakReference<InterfaceC20091213cZ> weakReference2 = this.n.o;
            if (weakReference2 != null) {
                interfaceC20091213cZ2 = weakReference2.get();
            }
            interfaceC1662150tFK.LJJI(interfaceC20091213cZ2);
        }
    }

    @Override // com.bytedance.android.horizon.holder.video.SimpleVideoPlayPresenter, X.InterfaceC1663700tHp
    public final /* bridge */ /* synthetic */ void LIZIZ(Object obj, int i) {
        LJ(i, (HorizonStruct) obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1662600tG3(C1662890tGW vhContext, VideoHolderAbility videoHolderAbility) {
        Object objCreateFailure;
        Object objCreateFailure2;
        super(vhContext, videoHolderAbility);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        HorizonParams horizonParams = this.c;
        try {
            String name = C1662030tF8.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "viewModelClass.java.name");
            String strConcat = name.concat(getUniqueKey());
            C0BRW c0brw = new C0BRW();
            LifecycleOwner lifecycleOwner = horizonParams.LIZ;
            Fragment fragment = (Fragment) (lifecycleOwner instanceof Fragment ? lifecycleOwner : null);
            if (fragment == null || (objCreateFailure = ViewModelProviders.of(fragment, c0brw).get(strConcat, (Class<Object>) C1662030tF8.class)) == null) {
                LifecycleOwner lifecycleOwner2 = horizonParams.LIZ;
                FragmentActivity fragmentActivity = (FragmentActivity) (lifecycleOwner2 instanceof FragmentActivity ? lifecycleOwner2 : null);
                if (fragmentActivity != null) {
                    objCreateFailure = ViewModelProviders.of(fragmentActivity, c0brw).get(strConcat, (Class<Object>) C1662030tF8.class);
                } else {
                    objCreateFailure = null;
                }
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.hor.hol.vi.VideoPlayPresenter", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        this.p = (C1662030tF8) ((ViewModel) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure));
        HorizonParams horizonParams2 = this.c;
        try {
            String name2 = HorizonItemViewModel.class.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "viewModelClass.java.name");
            String strConcat2 = name2.concat(getUniqueKey());
            C0BRW c0brw2 = new C0BRW();
            LifecycleOwner lifecycleOwner3 = horizonParams2.LIZ;
            Fragment fragment2 = (Fragment) (lifecycleOwner3 instanceof Fragment ? lifecycleOwner3 : null);
            if (fragment2 == null || (objCreateFailure2 = ViewModelProviders.of(fragment2, c0brw2).get(strConcat2, (Class<Object>) HorizonItemViewModel.class)) == null) {
                LifecycleOwner lifecycleOwner4 = horizonParams2.LIZ;
                FragmentActivity fragmentActivity2 = (FragmentActivity) (lifecycleOwner4 instanceof FragmentActivity ? lifecycleOwner4 : null);
                if (fragmentActivity2 != null) {
                    objCreateFailure2 = ViewModelProviders.of(fragmentActivity2, c0brw2).get(strConcat2, (Class<Object>) HorizonItemViewModel.class);
                } else {
                    objCreateFailure2 = null;
                }
            }
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.hor.hol.vi.VideoPlayPresenter", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        this.q = (HorizonItemViewModel) ((ViewModel) (Result.m1872isFailureimpl(objCreateFailure2) ? null : objCreateFailure2));
    }

    @Override // com.bytedance.android.horizon.holder.video.SimpleVideoPlayPresenter, com.bytedance.android.horizon.holder.HorizonVHPresenter
    public final void LJ(final int i, HorizonStruct data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.LJ(i, data);
        final C1662030tF8 c1662030tF8 = this.p;
        if (c1662030tF8 != null && LJI().length() > 0) {
            c1662030tF8.a.LIZLLL(this.d, new ALambdaS903S0100000_19(this, 18), new AObserverS101S0101000_33(this, i, 1));
            c1662030tF8.b.LIZLLL(this.d, new ALambdaS903S0100000_19(this, 19), new AObserverS263S0100000_33(this, 11));
            c1662030tF8.c.LIZLLL(this.d, new ALambdaS903S0100000_19(this, 20), new AObserverS263S0100000_33(this, 12));
            c1662030tF8.h.LIZLLL(this.d, new ALambdaS903S0100000_19(this, 21), new AObserverS263S0100000_33(this, 13));
            c1662030tF8.d.LIZLLL(this.d, new ALambdaS903S0100000_19(this, 22), new AObserverS263S0100000_33(this, 7));
            c1662030tF8.j.LIZLLL(this.d, new ALambdaS903S0100000_19(this, 13), new AObserverS263S0100000_33(this, 8));
            c1662030tF8.k.LIZLLL(this.d, new ALambdaS903S0100000_19(this, 14), new AObserverS263S0100000_33(this, 9));
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = 0;
            c1662030tF8.e.LIZLLL(this.d, new ALambdaS903S0100000_19(this, 15), new AObserverS397S0200000_33(this, intRef, 2));
            c1662030tF8.g.LIZLLL(this.d, new ALambdaS903S0100000_19(this, 16), new AObserverS263S0100000_33(this, 10));
            c1662030tF8.i.LIZLLL(this.d, new ALambdaS903S0100000_19(this, 17), new AObserverS101S0101000_33(this, i, 0));
            c1662030tF8.f3591m.LIZ(this.d, new Observer() { // from class: X.0tG4
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    InterfaceC20091213cZ interfaceC20091213cZ;
                    int iHashCode;
                    Integer num = (Integer) obj;
                    if (num != null && num.intValue() == i) {
                        C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("VH-");
                        WeakReference<InterfaceC20091213cZ> weakReference = this.a.n.o;
                        InterfaceC20091213cZ interfaceC20091213cZ2 = null;
                        if (weakReference != null) {
                            interfaceC20091213cZ = weakReference.get();
                        } else {
                            interfaceC20091213cZ = null;
                        }
                        if (interfaceC20091213cZ != null) {
                            iHashCode = interfaceC20091213cZ.hashCode();
                        } else {
                            iHashCode = 0;
                        }
                        sb.append(iHashCode);
                        sb.append(" videoClipVHSelect, position: ");
                        sb.append(num);
                        sb.append(", videoId: ");
                        sb.append(this.a.LJI());
                        c1664120tIV.LIZ("horizon_video", StringBuilderCache.release(sb));
                        InterfaceC1662150tFK interfaceC1662150tFK = (InterfaceC1662150tFK) this.a.f5538m.getValue();
                        if (interfaceC1662150tFK != null) {
                            WeakReference<InterfaceC20091213cZ> weakReference2 = this.a.n.o;
                            if (weakReference2 != null) {
                                interfaceC20091213cZ2 = weakReference2.get();
                            }
                            interfaceC1662150tFK.LJJI(interfaceC20091213cZ2);
                        }
                        C1662030tF8 c1662030tF82 = c1662030tF8;
                        Boolean bool = Boolean.FALSE;
                        c1662030tF82.al1(false, new Triple(0L, bool, bool));
                        c1662030tF8.f3591m.LJI(-1);
                    }
                }
            }, true, AFLambdaS377S0000000_19.get$arr$(33));
        }
    }
}
