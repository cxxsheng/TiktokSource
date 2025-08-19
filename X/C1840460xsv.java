package X;

import Y.ASListenerS24S0100000_36;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMVerticalSharePanelLargeModeFixSettings;
import com.ss.android.ugc.aweme.im.sdk.arch.Widget;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectListViewModelWithRecentShare;
import com.ss.android.ugc.aweme.im.sdk.share.panel.adapter.v2.SharePanelHeadAdapterV2;
import com.ss.android.ugc.aweme.im.sdk.share.panel.viewmodel.SharePanelViewModel;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.FilterData;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.ListEntrance;
import com.ss.android.ugc.aweme.im.service.model.ListParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xsv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1840460xsv extends Widget implements InterfaceC1034680cvH {
    public final C1840530xt2 b;
    public final ContactSelectListViewModelWithRecentShare c;
    public final LinkedHashSet<IMContact> d;
    public final SharePackage e;
    public final MutableLiveData<List<IMContact>> f;
    public final Function2<Boolean, IMContact, Unit> g;
    public final C1840770xtQ h;
    public SharePanelViewModel i;
    public View j;
    public RecyclerView k;
    public SharePanelHeadAdapterV2 l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3812m;

    @Override // X.InterfaceC1034680cvH
    public final void checkAndShare(boolean z, IMContact iMContact, int i) {
    }

    @Override // X.InterfaceC1034680cvH
    public final void onDefaultContactSelect(List<IMContact> list) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.arch.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d6  */
    @Override // com.ss.android.ugc.aweme.im.sdk.arch.Widget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDestroy() {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1840460xsv.onDestroy():void");
    }

    @Override // X.InterfaceC1034680cvH
    public final void onRemoveContact(IMContact contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
    }

    @Override // X.InterfaceC1034680cvH
    public final void sendSharePackage(IMContact contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
    }

    @Override // X.InterfaceC1034680cvH
    public final void showFastReplyFragment(IMContact contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x007d, code lost:
    
        r7.add(r4);
     */
    @Override // X.InterfaceC1034680cvH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoadComplete(java.util.List<com.ss.android.ugc.aweme.im.service.model.IMContact> r14) {
        /*
            Method dump skipped, instructions count: 423
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1840460xsv.onLoadComplete(java.util.List):void");
    }

    @Override // X.InterfaceC1034680cvH
    public final boolean onContactSelect(IMContact contact, boolean z, int i) {
        Boolean boolValueOf;
        String str;
        FilterData filterDataUl1;
        InterfaceC1840970xtk interfaceC1840970xtk;
        List<IMContact> value;
        Intrinsics.checkNotNullParameter(contact, "contact");
        C1840770xtQ c1840770xtQ = this.h;
        SharePanelViewModel sharePanelViewModel = null;
        if (c1840770xtQ != null && (interfaceC1840970xtk = c1840770xtQ.LIZIZ) != null) {
            SharePackage sharePackage = this.b.LIZJ;
            Boolean boolValueOf2 = Boolean.valueOf(z);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            SharePanelViewModel sharePanelViewModel2 = this.i;
            if (sharePanelViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                sharePanelViewModel2 = null;
            }
            linkedHashSet.addAll(sharePanelViewModel2.LIZJ());
            ContactSelectListViewModelWithRecentShare contactSelectListViewModelWithRecentShare = this.c;
            if (contactSelectListViewModelWithRecentShare != null) {
                linkedHashSet.addAll(contactSelectListViewModelWithRecentShare.ml1());
            } else {
                MutableLiveData<List<IMContact>> mutableLiveData = this.f;
                if (mutableLiveData != null && (value = mutableLiveData.getValue()) != null) {
                    linkedHashSet.addAll(value);
                }
            }
            boolValueOf = Boolean.valueOf(interfaceC1840970xtk.LIZ(new C1034390cuo(sharePackage, boolValueOf2, CollectionsKt___CollectionsKt.toMutableList((Collection) linkedHashSet))));
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            return false;
        }
        ContactSelectListViewModelWithRecentShare contactSelectListViewModelWithRecentShare2 = this.c;
        if (contactSelectListViewModelWithRecentShare2 == null || (filterDataUl1 = contactSelectListViewModelWithRecentShare2.ul1()) == null || (str = filterDataUl1.LIZJ) == null) {
            str = "";
        }
        contact.putExtra("filter_type", str);
        if (z) {
            C1839930xs4.LJIIIZ(contact, this.b.LIZJ, "parallel_recent_share", true);
            SharePanelViewModel sharePanelViewModel3 = this.i;
            if (sharePanelViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                sharePanelViewModel = sharePanelViewModel3;
            }
            sharePanelViewModel.LIZJ().add(contact);
        } else {
            SharePanelViewModel sharePanelViewModel4 = this.i;
            if (sharePanelViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                sharePanelViewModel = sharePanelViewModel4;
            }
            sharePanelViewModel.LIZJ().remove(contact);
        }
        ContactSelectListViewModelWithRecentShare contactSelectListViewModelWithRecentShare3 = this.c;
        if (contactSelectListViewModelWithRecentShare3 != null) {
            contactSelectListViewModelWithRecentShare3.Bl1(contact, z);
        } else {
            Function2<Boolean, IMContact, Unit> function2 = this.g;
            if (function2 != null) {
                function2.invoke(Boolean.valueOf(z), contact);
                return true;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1840460xsv(C1840530xt2 payload, ContactSelectListViewModelWithRecentShare contactSelectListViewModelWithRecentShare, LinkedHashSet<IMContact> linkedHashSet, SharePackage sharePackage, MutableLiveData<List<IMContact>> mutableLiveData, Function2<? super Boolean, ? super IMContact, Unit> function2) throws Throwable {
        List<? extends ListEntrance> list;
        Integer num;
        MutableLiveData<Pair<String, List<IMContact>>> mutableLiveData2;
        Lifecycle lifecycle;
        Boolean boolValueOf;
        ListParams listParams;
        Boolean boolValueOf2;
        ListParams listParams2;
        Integer num2;
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.b = payload;
        this.c = contactSelectListViewModelWithRecentShare;
        this.d = linkedHashSet;
        this.e = sharePackage;
        this.f = mutableLiveData;
        this.g = function2;
        Context context = payload.LIZ;
        C1840770xtQ c1840770xtQ = payload.LJ;
        this.h = c1840770xtQ;
        SharePanelViewModel sharePanelViewModel = new SharePanelViewModel(payload.LIZJ, "ContactSelectHeadWidget-initViewModel");
        this.i = sharePanelViewModel;
        sharePanelViewModel.d = this;
        LifecycleRegistry lifecycleRegistry = getLifecycleRegistry();
        SharePanelViewModel sharePanelViewModel2 = this.i;
        if (sharePanelViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sharePanelViewModel2 = null;
        }
        lifecycleRegistry.addObserver(sharePanelViewModel2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1a08, null, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        C1840770xtQ c1840770xtQ2 = payload.LJ;
        if (c1840770xtQ2 != null && (num2 = c1840770xtQ2.LIZJ) != null) {
            int iIntValue = num2.intValue();
            View view = this.j;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view = null;
            }
            view.setBackground(ResUtilKt.getDrawable(iIntValue));
        }
        View view2 = this.j;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.vp6);
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.addItemDecoration(new C614380NwX(UnitUtils.dp2px(10.0d), UnitUtils.dp2px(12.0d), UnitUtils.dp2px(10.0d)));
        Context context2 = recyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C1082100e9l c1082100e9l = new C1082100e9l();
        SharePanelViewModel sharePanelViewModel3 = this.i;
        if (sharePanelViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sharePanelViewModel3 = null;
        }
        Intrinsics.checkNotNullParameter(sharePanelViewModel3, "<set-?>");
        c1082100e9l.LIZ = sharePanelViewModel3;
        C1082040e9f c1082040e9f = new C1082040e9f();
        c1082040e9f.LIZ = payload.LIZIZ;
        c1082040e9f.LIZLLL = true;
        if (c1840770xtQ != null) {
            list = c1840770xtQ.LIZ;
        } else {
            list = null;
        }
        c1082040e9f.LIZJ = list;
        c1082040e9f.LJ = payload.LIZLLL;
        C1840770xtQ c1840770xtQ3 = payload.LJ;
        if (c1840770xtQ3 != null) {
            num = c1840770xtQ3.LIZJ;
        } else {
            num = null;
        }
        c1082040e9f.LIZIZ = num;
        C1082030e9e c1082030e9e = new C1082030e9e(c1082040e9f);
        SharePanelViewModel sharePanelViewModel4 = c1082100e9l.LIZ;
        if (sharePanelViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sharePanelViewModel4 = null;
        }
        SharePanelHeadAdapterV2 sharePanelHeadAdapterV2 = new SharePanelHeadAdapterV2(new C1033430ctG(context2, new C1082020e9d(c1082030e9e, sharePanelViewModel4)).LIZ);
        this.l = sharePanelHeadAdapterV2;
        recyclerView.setAdapter(sharePanelHeadAdapterV2);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.addOnScrollListener(new ASListenerS24S0100000_36(this, 3));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "apply(...)");
        this.k = recyclerView;
        if (contactSelectListViewModelWithRecentShare != null) {
            if (((Boolean) IMVerticalSharePanelLargeModeFixSettings.LIZ.getValue()).booleanValue()) {
                ContactParams contactParams = contactSelectListViewModelWithRecentShare.k;
                if (contactParams != null && (listParams2 = contactParams.LJIIIZ) != null) {
                    boolValueOf2 = Boolean.valueOf(listParams2.LJJIII);
                } else {
                    boolValueOf2 = null;
                }
                if (C098S.LIZIZ(boolValueOf2)) {
                    View view3 = this.j;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootView");
                        view3 = null;
                    }
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._23w_res_0x7f0abcc0);
                    if (textView != null) {
                        textView.setTextSize(1, PlatformAbility.LIZIZ.getShare().getBigFontScale() * 13.0f);
                    }
                }
            }
            ContactParams contactParams2 = contactSelectListViewModelWithRecentShare.k;
            if (contactParams2 != null && (listParams = contactParams2.LJIIIZ) != null) {
                boolValueOf = Boolean.valueOf(listParams.LJJII);
            } else {
                boolValueOf = null;
            }
            if (C098S.LIZIZ(boolValueOf)) {
                RecyclerView recyclerView2 = this.k;
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("headRecyclerView");
                    recyclerView2 = null;
                }
                IMViewExtKt.setBottomMargin(recyclerView2, UnitUtils.dp2px(12.0d));
                C1840770xtQ c1840770xtQ4 = payload.LJ;
                if (c1840770xtQ4 == null || c1840770xtQ4.LIZJ == null) {
                    View view4 = this.j;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootView");
                        view4 = null;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.divider);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                    }
                }
            }
        } else {
            if (((Boolean) IMVerticalSharePanelLargeModeFixSettings.LIZ.getValue()).booleanValue()) {
                View view5 = this.j;
                if (view5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    view5 = null;
                }
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._23w_res_0x7f0abcc0);
                if (textView2 != null) {
                    textView2.setTextSize(1, PlatformAbility.LIZIZ.getShare().getBigFontScale() * 13.0f);
                }
            }
            RecyclerView recyclerView3 = this.k;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headRecyclerView");
                recyclerView3 = null;
            }
            IMViewExtKt.setBottomMargin(recyclerView3, UnitUtils.dp2px(12.0d));
            C1840770xtQ c1840770xtQ5 = payload.LJ;
            if (c1840770xtQ5 == null || c1840770xtQ5.LIZJ == null) {
                View view6 = this.j;
                if (view6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    view6 = null;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.divider);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
                }
            }
        }
        if (mutableLiveData != null) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            mutableLiveData.observe((LifecycleOwner) context, new C509610Jrw(new ALambdaS920S0100000_36(this, 400)));
        } else if (contactSelectListViewModelWithRecentShare != null && (mutableLiveData2 = contactSelectListViewModelWithRecentShare.E) != null) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            mutableLiveData2.observe((LifecycleOwner) context, new C509610Jrw(new ALambdaS920S0100000_36(this, 401)));
        }
        SharePanelViewModel sharePanelViewModel5 = this.i;
        if (sharePanelViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sharePanelViewModel5 = null;
        }
        sharePanelViewModel5.LJFF();
        LifecycleOwner lifecycleOwner = payload.LIZIZ;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }
}
