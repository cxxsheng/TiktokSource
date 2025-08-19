package X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.CloseUtils;
import com.ss.android.ugc.aweme.closefriends.moment.preload.CloseFriendsRelationLoadLifecycleObserver;
import com.ss.android.ugc.aweme.closefriends.moment3.container.route.MomentFeedPageParam;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.CFGroupStruct;
import com.ss.ugc.aweme.CFIdStruct;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mWe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1403810mWe extends AbstractC1403370mVw implements Observer<Pair<? extends String, ? extends InterfaceC1403920mWp<C1402430mUQ>>> {
    public final C1403860mWj e;

    @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDestroy() {
        super.onDestroy();
        LIZ().LJIIL();
    }

    @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onPause() {
        InterfaceC1400690mRc value = LJJLI().Ek0().getValue();
        if (value != null) {
            if (!(value instanceof IMomentPost)) {
                value = null;
            }
            IMomentPost iMomentPost = (IMomentPost) value;
            if (iMomentPost != null) {
                MutableLiveData<Integer> mutableLiveDataLJIILIIL = LIZ().LJIILIIL();
                String strId = iMomentPost.id();
                List list = (List) LIZ().LJIJI().getValue();
                int iIntValue = 0;
                if (list != null) {
                    Iterator it = list.iterator();
                    int i = 0;
                    while (true) {
                        if (it.hasNext()) {
                            if (Intrinsics.areEqual(((C1402430mUQ) it.next()).LJIILL(), strId)) {
                                break;
                            } else {
                                i++;
                            }
                        } else {
                            i = -1;
                            break;
                        }
                    }
                    Integer numValueOf = Integer.valueOf(i);
                    if (numValueOf != null && numValueOf.intValue() >= 0) {
                        iIntValue = numValueOf.intValue();
                    }
                }
                mutableLiveDataLJIILIIL.setValue(Integer.valueOf(iIntValue));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0mWj] */
    public C1403810mWe(C1405340mZ7 mExtHelper) {
        super(mExtHelper);
        Intrinsics.checkNotNullParameter(mExtHelper, "mExtHelper");
        this.e = new Observer<Pair<? extends String, ? extends C1405530mZQ>>() { // from class: X.0mWj
            public boolean a = true;
            public boolean b;

            public final void LIZIZ(final int i) {
                if (!this.b) {
                    this.b = true;
                    Context context = this.c.getContext();
                    if (context != null && context.getString(i) != null && this.c.getContext() != null) {
                        final C1403810mWe c1403810mWe = this.c;
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "MomentPageDataComponent$responseObserver$1_tryToastNotExist");
                        transmitHandler.post(new Runnable() { // from class: X.0mWo
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Context context2 = c1403810mWe.getContext();
                                BrandService brandService = BrandService.INSTANCE;
                                int i2 = i;
                                brandService.getClass();
                                DmtToast.makeNeutralToast(context2, brandService.getString(i2, BrandService.LIZIZ)).show();
                            }
                        });
                    }
                }
            }

            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                Aweme aweme;
                String aid;
                Pair pair = (Pair) obj;
                String aid2 = null;
                if (pair != null) {
                    String str = (String) pair.getFirst();
                    C1405530mZQ c1405530mZQ = (C1405530mZQ) pair.getSecond();
                    if (c1405530mZQ != null) {
                        synchronized (this) {
                            if (this.a) {
                                this.a = false;
                                EventBusWrapper.post(new C347801Gn(5));
                            }
                        }
                        if (TextUtils.equals(str, "TopListDataNode")) {
                            List<Aweme> listLIZ = c1405530mZQ.LIZ();
                            if ((listLIZ == null || listLIZ.isEmpty()) && !c1405530mZQ.LIZIZ()) {
                                if (CloseUtils.LIZJ(this.c.LJIIJ().getEnterFrom(), this.c.LJIIJ().getEnterType()) && StringExtKt.isNotNullOrEmpty(this.c.LJIIJ().getUserId())) {
                                    LIZIZ(R.string.__res_0x7f112d57);
                                    return;
                                }
                                if (this.c.LIZ().LJFF(str) == 1 && !CloseUtils.LIZLLL(this.c.LJIIJ().getEnterFrom()) && !TextUtils.equals(this.c.LJIIJ().getEnterFrom(), "personal_homepage_tab") && !CloseUtils.LJ(this.c.LJIIJ().getEnterFrom()) && !CloseUtils.LIZJ(this.c.LJIIJ().getEnterFrom(), this.c.LJIIJ().getEnterType())) {
                                    LIZIZ(R.string.__res_0x7f112d69);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (TextUtils.equals(str, "FeedListDataNode") && this.c.LIZ().LJFF(str) == 1) {
                            List<Aweme> listLIZ2 = c1405530mZQ.LIZ();
                            if (listLIZ2 != null) {
                                aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(listLIZ2, 0);
                            } else {
                                aweme = null;
                            }
                            if (!TextUtils.isEmpty(this.c.LJIIJ().getInsertedAwemeId())) {
                                List<C1402430mUQ> list = (List) this.c.LIZ().LJIJI().getValue();
                                if (list != null) {
                                    C1403810mWe c1403810mWe = this.c;
                                    if (!(list instanceof Collection) || !list.isEmpty()) {
                                        for (C1402430mUQ c1402430mUQ : list) {
                                            Aweme aweme2 = c1402430mUQ.LIZ;
                                            if (aweme2 == null || !C1403060mVR.LIZJ(aweme2)) {
                                                Aweme aweme3 = c1402430mUQ.LIZ;
                                                if (aweme3 != null) {
                                                    aid = aweme3.getAid();
                                                } else {
                                                    aid = null;
                                                }
                                                if (TextUtils.equals(aid, c1403810mWe.LJIIJ().getInsertedAwemeId()) || LIZ(c1402430mUQ.LIZ, c1403810mWe.LJIIJ().getInsertedAwemeId())) {
                                                    return;
                                                }
                                            }
                                        }
                                    }
                                }
                                String insertedAwemeId = this.c.LJIIJ().getInsertedAwemeId();
                                if (aweme != null) {
                                    aid2 = aweme.getAid();
                                }
                                if (!TextUtils.equals(insertedAwemeId, aid2) && !LIZ(aweme, this.c.LJIIJ().getInsertedAwemeId())) {
                                    if (!TextUtils.equals(this.c.LJIIJ().getEnterFrom(), "personal_homepage_tab") && !CloseUtils.LJ(this.c.LJIIJ().getEnterFrom())) {
                                        LIZIZ(R.string.__res_0x7f112d69);
                                    }
                                    if (StringExtKt.isNotNullOrEmpty(this.c.LJIIJ().getInsertedAwemeId())) {
                                        EventBusWrapper.post(new C1402030mTm(this.c.LJIIJ().getInsertedAwemeId()));
                                    }
                                }
                            }
                        }
                    }
                }
            }

            public static boolean LIZ(Aweme aweme, String str) {
                CFGroupStruct cFGroupStruct;
                List<CFIdStruct> list;
                if (C1404260mXN.LIZLLL(aweme) && aweme != null && (cFGroupStruct = aweme.cfGroup) != null && (list = cFGroupStruct.cfIdList) != null) {
                    for (Object obj : list) {
                        if (Intrinsics.areEqual(((CFIdStruct) obj).id, str)) {
                            if (obj != null) {
                                return true;
                            }
                            return false;
                        }
                    }
                    return false;
                }
                return false;
            }
        };
    }

    @Override // X.AbstractC1403370mVw
    public final void LLI(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        InterfaceC1403840mWh interfaceC1403840mWhLIZ = LIZ();
        interfaceC1403840mWhLIZ.LJIJ().observe(lifecycleOwner, this.e);
        interfaceC1403840mWhLIZ.LJIJJ().observe(lifecycleOwner, this);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        InterfaceC1403920mWp interfaceC1403920mWp;
        Pair pair = (Pair) obj;
        if (pair != null && (interfaceC1403920mWp = (InterfaceC1403920mWp) pair.getSecond()) != null) {
            int i = C1403890mWm.LIZ[interfaceC1403920mWp.getReason().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    C1403690mWS.LIZ("state_cache_load_complete");
                }
            } else {
                C1403690mWS.LIZ("state_data_load_complete");
            }
            interfaceC1403920mWp.getDataList();
            MomentFeedPageParam param = LJIIJ();
            Intrinsics.checkNotNullParameter(param, "param");
        }
    }

    @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onCreate(Bundle bundle) {
        List list;
        InterfaceC1403840mWh interfaceC1403840mWhLIZ = LIZ();
        MomentFeedPageParam momentFeedPageParamLJIIJ = LJIIJ();
        int iIntValue = 0;
        if (Intrinsics.areEqual(momentFeedPageParamLJIIJ.isFromMomentTab(), Boolean.FALSE) || (list = (List) interfaceC1403840mWhLIZ.LJIJI().getValue()) == null || list.size() <= 0) {
            Integer source = momentFeedPageParamLJIIJ.getSource();
            if (source != null) {
                iIntValue = source.intValue();
            }
            interfaceC1403840mWhLIZ.LJIIJ(new C0WG9(iIntValue));
        }
        Integer value = LIZ().LJIILIIL().getValue();
        if (value != null) {
            LJJLI().Sh1().scrollToPosition(value.intValue());
        }
        AppCompatActivity appCompatActivityActivity = activity();
        if ((appCompatActivityActivity instanceof FragmentActivity) && appCompatActivityActivity != null) {
            CloseFriendsRelationLoadLifecycleObserver closeFriendsRelationLoadLifecycleObserver = new CloseFriendsRelationLoadLifecycleObserver(appCompatActivityActivity);
            closeFriendsRelationLoadLifecycleObserver.a.getLifecycle().addObserver(closeFriendsRelationLoadLifecycleObserver);
        }
    }

    @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
    }
}
