package com.bytedance.android.live.broadcast.preview.ui.chooseuser;

import X.AbstractC1441160nUt;
import X.AbstractC1443570nYm;
import X.C1440720nUB;
import X.C1440900nUT;
import X.C1441090nUm;
import X.C1441140nUr;
import X.C1441170nUu;
import X.C1441190nUw;
import X.C1441220nUz;
import X.C1579790r6U;
import X.C1621630sBy;
import X.C635680Opn;
import X.InterfaceC1162204Zt;
import X.InterfaceC1441180nUv;
import X.InterfaceC1441200nUx;
import X.InterfaceC1485280oe3;
import X.InterfaceC1616790s4A;
import X.InterfaceC1830260xcT;
import X.InterfaceC945840abz;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS117S0100000_30;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.LiveGroupData;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.api.StartLiveVisibilityApi;
import com.bytedance.android.live.broadcast.preview.ui.chooseuser.ChooseLimitUserListFragment;
import com.bytedance.android.live.broadcast.preview.ui.chooseuser.ChooseLimitUserRootFragment;
import com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.effect.event.ReleaseSensitivePermissionEvent;
import com.bytedance.android.live.effect.event.ReleaseStatus;
import com.bytedance.android.live.search.api.ILiveSearchService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes25.dex */
public final class ChooseLimitUserRootFragment extends DialogFragment implements SceneInterface {
    public static final C1441190nUw Companion = new C1441190nUw();
    public ChooseLimitUserListFragment chooseLimitUserFragment;
    public boolean isTrial;
    public final Lazy ivClose$delegate;
    public final String logTag;
    public CompositeDisposable mCd;
    public boolean mIsSecretUser;
    public View mRootView;
    public int mType;
    public final Lazy maxSelectCount$delegate;
    public final Lazy rootTitle$delegate;
    public final Lazy searchHeadListContainer$delegate;
    public View searchListHeadView;
    public ILiveSearchService searchService;
    public final C1441140nUr searchStateChangeListener;
    public Fragment searchUserFragment;
    public StartLiveViewModel startLiveViewModel;
    public StartLiveVisibilityContext visibilityContext;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/broadcast/preview/ui/chooseuser/ChooseLimitUserRootFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ChooseLimitUserRootFragment";
    }

    private final View getIvClose() {
        return (View) this.ivClose$delegate.getValue();
    }

    private final TextView getRootTitle() {
        return (TextView) this.rootTitle$delegate.getValue();
    }

    private final FrameLayout getSearchHeadListContainer() {
        return (FrameLayout) this.searchHeadListContainer$delegate.getValue();
    }

    public final Integer getMaxSelectCount() {
        return (Integer) this.maxSelectCount$delegate.getValue();
    }

    public final InterfaceC1441200nUx getSearchHeadListAs() {
        KeyEvent.Callback callback = this.searchListHeadView;
        if (callback instanceof InterfaceC1441200nUx) {
            return (InterfaceC1441200nUx) callback;
        }
        return null;
    }

    public final InterfaceC1441180nUv getSearchUserFragmentAs() {
        ActivityResultCaller activityResultCaller = this.searchUserFragment;
        if (activityResultCaller instanceof InterfaceC1441180nUv) {
            return (InterfaceC1441180nUv) activityResultCaller;
        }
        return null;
    }

    private final void initFragment() {
        C1441170nUu c1441170nUu;
        if (C635680Opn.LIZ().booleanValue() && this.mType == 77) {
            StartLiveVisibilityContext startLiveVisibilityContext = this.visibilityContext;
            if (startLiveVisibilityContext != null) {
                startLiveVisibilityContext.hl1();
            }
            StartLiveVisibilityContext startLiveVisibilityContext2 = this.visibilityContext;
            if (startLiveVisibilityContext2 != null && (c1441170nUu = startLiveVisibilityContext2.H) != null) {
                C1440720nUB c1440720nUB = StartLiveVisibilityApi.LIZ;
                int i = this.mType;
                c1440720nUB.getClass();
                String type = C1440720nUB.LIZ(i);
                Intrinsics.checkNotNullParameter(type, "type");
                c1441170nUu.LIZ = type;
            }
        }
        showListFragment();
    }

    private final void initSearchHeadView() {
        InterfaceC1441200nUx searchHeadListAs;
        ILiveSearchService iLiveSearchService = this.searchService;
        Context context = getContext();
        FrameLayout searchHeadListContainer = getSearchHeadListContainer();
        if (iLiveSearchService != null && context != null && searchHeadListContainer != null) {
            this.searchListHeadView = iLiveSearchService.createSearchUserHeadListView(context, searchHeadListContainer);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(searchHeadListContainer);
            searchHeadListContainer.addView(this.searchListHeadView);
            if ((this.searchListHeadView instanceof InterfaceC1441200nUx) && (searchHeadListAs = getSearchHeadListAs()) != null) {
                searchHeadListAs.setViewListener(new InterfaceC1830260xcT() { // from class: X.0nUs
                    @Override // X.InterfaceC1830260xcT
                    public final void LIZLLL() {
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.InterfaceC1830260xcT
                    public final void LIZJ() {
                        StartLiveVisibilityContext startLiveVisibilityContext = this.LIZ.visibilityContext;
                        if (startLiveVisibilityContext != null && !startLiveVisibilityContext.nl1().getValue().isEmpty()) {
                            Object objLast = CollectionsKt___CollectionsKt.last(startLiveVisibilityContext.nl1().getValue());
                            if (C635680Opn.LIZ().booleanValue()) {
                                startLiveVisibilityContext.nl1().getValue().remove(objLast);
                                startLiveVisibilityContext.jl1().LIZ(objLast);
                            } else {
                                startLiveVisibilityContext.jl1().LIZ(objLast);
                                startLiveVisibilityContext.nl1().getValue().remove(objLast);
                            }
                        }
                        this.LIZ.refreshHeadListView();
                    }

                    @Override // X.InterfaceC1830260xcT
                    public final void LIZ(String str) {
                        InterfaceC1441180nUv searchUserFragmentAs;
                        if (!TextUtils.isEmpty(str)) {
                            this.LIZ.showSearchFragment();
                            if (str != null && (searchUserFragmentAs = this.LIZ.getSearchUserFragmentAs()) != null) {
                                searchUserFragmentAs.search(str);
                                return;
                            }
                            return;
                        }
                        this.LIZ.showListFragment();
                    }

                    @Override // X.InterfaceC1830260xcT
                    public final void LIZIZ(User user) {
                        InterfaceC1485280oe3 interfaceC1485280oe3User;
                        IUser currentUser;
                        Intrinsics.checkNotNullParameter(user, "user");
                        ChooseLimitUserRootFragment chooseLimitUserRootFragment = this.LIZ;
                        StartLiveVisibilityContext startLiveVisibilityContext = chooseLimitUserRootFragment.visibilityContext;
                        if (startLiveVisibilityContext != null) {
                            String idString = null;
                            if (chooseLimitUserRootFragment.isTrial) {
                                IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                                if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUser = interfaceC1485280oe3User.getCurrentUser()) != null) {
                                    idString = currentUser.getIdString();
                                }
                                if (Intrinsics.areEqual(idString, user.getIdStr())) {
                                    return;
                                }
                            }
                            Iterator<T> it = startLiveVisibilityContext.nl1().getValue().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                Object next = it.next();
                                if (Intrinsics.areEqual(((C1441220nUz) next).LIZ.getIdStr(), user.getIdStr())) {
                                    if (next != null) {
                                        startLiveVisibilityContext.nl1().getValue().remove(next);
                                    }
                                }
                            }
                            startLiveVisibilityContext.nl1().getValue().add(new C1441220nUz(user));
                            startLiveVisibilityContext.jl1().LIZ(new C1441220nUz(user));
                        }
                        this.LIZ.refreshHeadListView();
                    }
                });
                return;
            }
            return;
        }
        ALogger.e(this.logTag, "init searchHeadView failed");
    }

    public final void showListFragment() {
        ChooseLimitUserListFragment chooseLimitUserListFragment;
        boolean z;
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag("list_fragment");
        if (!(fragmentFindFragmentByTag instanceof ChooseLimitUserListFragment) || (chooseLimitUserListFragment = (ChooseLimitUserListFragment) fragmentFindFragmentByTag) == null) {
            C1441090nUm c1441090nUm = ChooseLimitUserListFragment.Companion;
            StartLiveVisibilityContext startLiveVisibilityContext = this.visibilityContext;
            int i = this.mType;
            boolean z2 = this.mIsSecretUser;
            StartLiveViewModel startLiveViewModel = this.startLiveViewModel;
            c1441090nUm.getClass();
            chooseLimitUserListFragment = new ChooseLimitUserListFragment();
            chooseLimitUserListFragment.visibilityContext = startLiveVisibilityContext;
            chooseLimitUserListFragment.mType = i;
            chooseLimitUserListFragment.startLiveViewModel = startLiveViewModel;
            chooseLimitUserListFragment.mIsSecretUser = z2;
            if (i == 127) {
                z = true;
            } else {
                z = false;
            }
            chooseLimitUserListFragment.isTrial = z;
        }
        this.chooseLimitUserFragment = chooseLimitUserListFragment;
        showOrReplaceFragment(chooseLimitUserListFragment, "list_fragment");
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0nUr] */
    public ChooseLimitUserRootFragment() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChooseLimitUserRootFragment[");
        sb.append(hashCode());
        sb.append(']');
        this.logTag = StringBuilderCache.release(sb);
        this.mCd = new CompositeDisposable();
        this.mType = 79;
        this.maxSelectCount$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, BuildConfig.VERSION_CODE));
        this.ivClose$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 189));
        this.rootTitle$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 191));
        this.searchHeadListContainer$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 192));
        this.searchStateChangeListener = new InterfaceC945840abz() { // from class: X.0nUr
            @Override // X.InterfaceC945840abz
            public final void LIZIZ(User chooseUser) {
                int i;
                Long lValueOf;
                Intrinsics.checkNotNullParameter(chooseUser, "chooseUser");
                int i2 = this.LIZ.mType;
                if (i2 == 77 || (i2 != 79 && (i2 == 900 || i2 != 901))) {
                    i = R.string.__res_0x7f11b033;
                } else {
                    i = R.string.__res_0x7f11b034;
                }
                ToastUtil.centerToast(i);
                InterfaceC1441200nUx searchHeadListAs = this.LIZ.getSearchHeadListAs();
                if (searchHeadListAs != null) {
                    searchHeadListAs.clearText();
                    searchHeadListAs.reset();
                }
                this.LIZ.showListFragment();
                String str = this.LIZ.logTag;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("select from search not fan :");
                sb2.append(chooseUser.getIdStr());
                sb2.append(" followStatus:");
                FollowInfo followInfo = chooseUser.getFollowInfo();
                if (followInfo != null) {
                    lValueOf = Long.valueOf(followInfo.followStatus);
                } else {
                    lValueOf = null;
                }
                sb2.append(lValueOf);
                sb2.append(", skip");
                ALogger.d(str, StringBuilderCache.release(sb2));
            }

            @Override // X.InterfaceC945840abz
            public final void LIZ(List<? extends User> resultList, List<? extends User> addList, List<? extends User> removeList) {
                int size;
                InterfaceC1162204Zt<Set<C1441220nUz>> interfaceC1162204ZtNl1;
                Intrinsics.checkNotNullParameter(resultList, "resultList");
                Intrinsics.checkNotNullParameter(addList, "addList");
                Intrinsics.checkNotNullParameter(removeList, "removeList");
                String str = this.LIZ.logTag;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onUserSelected: addList size = ");
                sb2.append(((ArrayList) addList).size());
                sb2.append(",removeList size = ");
                sb2.append(((ArrayList) removeList).size());
                ALogger.d(str, StringBuilderCache.release(sb2));
                InterfaceC1441200nUx searchHeadListAs = this.LIZ.getSearchHeadListAs();
                if (searchHeadListAs != null) {
                    searchHeadListAs.clearText();
                    searchHeadListAs.reset();
                }
                if (this.LIZ.mType == 127) {
                    size = ((ArrayList) resultList).size() + 1;
                } else {
                    size = ((ArrayList) resultList).size();
                }
                if (size > this.LIZ.getMaxSelectCount().intValue()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("不可选择超过");
                    sb3.append(this.LIZ.getMaxSelectCount());
                    sb3.append("人，请重新选择");
                    ToastUtil.centerToast(StringBuilderCache.release(sb3));
                } else {
                    StartLiveVisibilityContext startLiveVisibilityContext = this.LIZ.visibilityContext;
                    if (startLiveVisibilityContext != null && (interfaceC1162204ZtNl1 = startLiveVisibilityContext.nl1()) != null) {
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(resultList, 10));
                        Iterator<? extends User> it = resultList.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new C1441220nUz(it.next()));
                        }
                        interfaceC1162204ZtNl1.setValue(CollectionsKt___CollectionsKt.toMutableSet(arrayList));
                    }
                    ChooseLimitUserListFragment chooseLimitUserListFragment = this.LIZ.chooseLimitUserFragment;
                    if (chooseLimitUserListFragment != null) {
                        chooseLimitUserListFragment.setLogTagSearch();
                    }
                }
                this.LIZ.showListFragment();
            }
        };
    }

    public final void refreshHeadListView() {
        InterfaceC1162204Zt<Set<C1441220nUz>> interfaceC1162204ZtNl1;
        Set<C1441220nUz> value;
        StartLiveVisibilityContext startLiveVisibilityContext = this.visibilityContext;
        if (startLiveVisibilityContext != null && (interfaceC1162204ZtNl1 = startLiveVisibilityContext.nl1()) != null && (value = interfaceC1162204ZtNl1.getValue()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                arrayList.add(((C1441220nUz) it.next()).LIZ);
            }
            List<User> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            addAnchorSelfInList(mutableList);
            InterfaceC1441200nUx searchHeadListAs = getSearchHeadListAs();
            if (searchHeadListAs != null) {
                searchHeadListAs.LIZ(CollectionsKt___CollectionsKt.reversed(mutableList));
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        Object next;
        super.onDestroy();
        InterfaceC1441180nUv searchUserFragmentAs = getSearchUserFragmentAs();
        if (searchUserFragmentAs != null) {
            searchUserFragmentAs.hq(this.logTag);
        }
        this.mCd.dispose();
        StartLiveVisibilityContext startLiveVisibilityContext = this.visibilityContext;
        if (startLiveVisibilityContext != null) {
            startLiveVisibilityContext.Pl1(0);
            startLiveVisibilityContext.Ol1(true);
            startLiveVisibilityContext.L = true;
            startLiveVisibilityContext.nl1().getValue().clear();
            ((ArrayList) startLiveVisibilityContext.G).clear();
            for (C1440900nUT c1440900nUT : startLiveVisibilityContext.K) {
                AbstractC1441160nUt abstractC1441160nUt = c1440900nUT.LIZIZ;
                abstractC1441160nUt.LIZJ = true;
                abstractC1441160nUt.LIZLLL = false;
                abstractC1441160nUt.LIZIZ = 0L;
                abstractC1441160nUt.LJFF = true;
                ((ArrayList) abstractC1441160nUt.LJI).clear();
                abstractC1441160nUt.LJII.dispose();
                abstractC1441160nUt.LJII = new CompositeDisposable();
                c1440900nUT.LIZJ.clear();
            }
            if (C635680Opn.LIZ().booleanValue()) {
                Iterator<T> it = startLiveVisibilityContext.K.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((C1440900nUT) next).LIZ == 4) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                TypeIntrinsics.asMutableCollection(startLiveVisibilityContext.K).remove(next);
                C1441170nUu c1441170nUu = startLiveVisibilityContext.H;
                c1441170nUu.getClass();
                c1441170nUu.LIZ = "";
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void showSearchFragment() {
        /*
            r10 = this;
            androidx.fragment.app.FragmentManager r0 = r10.getChildFragmentManager()
            java.lang.String r2 = "search_fragment"
            androidx.fragment.app.Fragment r1 = r0.findFragmentByTag(r2)
            boolean r0 = r1 instanceof androidx.fragment.app.Fragment
            r6 = 0
            if (r0 != 0) goto L10
            r1 = r6
        L10:
            r10.searchUserFragment = r1
            r3 = 0
            if (r1 != 0) goto L2d
            android.content.Context r5 = r10.getContext()
            if (r5 == 0) goto L2b
            com.bytedance.android.live.search.api.ILiveSearchService r4 = r10.searchService
            if (r4 == 0) goto L2b
            X.0aby r8 = new X.0aby
            r8.<init>(r3)
            boolean r9 = r10.isTrial
            r7 = r6
            androidx.fragment.app.Fragment r6 = r4.createSearchUserFragment(r5, r6, r7, r8, r9)
        L2b:
            r10.searchUserFragment = r6
        L2d:
            androidx.fragment.app.Fragment r0 = r10.searchUserFragment
            if (r0 == 0) goto Lb3
            r10.showOrReplaceFragment(r0, r2)
            com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext r4 = r10.visibilityContext
            if (r4 == 0) goto Lb3
            java.lang.Boolean r0 = X.C635680Opn.LIZ()
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L72
            com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext r0 = r10.visibilityContext
            if (r0 == 0) goto L68
            X.04Zt r0 = r0.nl1()
            if (r0 == 0) goto L68
            java.lang.Object r0 = r0.getValue()
            java.util.Set r0 = (java.util.Set) r0
            if (r0 == 0) goto L68
            java.util.Iterator r2 = r0.iterator()
        L58:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L68
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof X.C953180anp
            if (r0 == 0) goto L58
            if (r1 != 0) goto L69
        L68:
            r3 = 1
        L69:
            X.0nUv r0 = r10.getSearchUserFragmentAs()
            if (r0 == 0) goto L72
            r0.gj(r3)
        L72:
            X.0nUv r3 = r10.getSearchUserFragmentAs()
            if (r3 == 0) goto La6
            X.04Zt r0 = r4.nl1()
            java.lang.Object r1 = r0.getValue()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r2.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L91:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto La3
            java.lang.Object r0 = r1.next()
            X.0nUz r0 = (X.C1441220nUz) r0
            com.bytedance.android.live.base.model.user.User r0 = r0.LIZ
            r2.add(r0)
            goto L91
        La3:
            r3.p8(r2)
        La6:
            X.0nUv r2 = r10.getSearchUserFragmentAs()
            if (r2 == 0) goto Lb3
            java.lang.String r1 = r10.logTag
            X.0nUr r0 = r10.searchStateChangeListener
            r2.N9(r1, r0)
        Lb3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.preview.ui.chooseuser.ChooseLimitUserRootFragment.showSearchFragment():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void addAnchorSelfInList(List<User> list) {
        IUserService iUserService;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUser currentUser;
        if (this.isTrial && (iUserService = (IUserService) ServiceManager.getService(IUserService.class)) != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUser = interfaceC1485280oe3User.getCurrentUser()) != null) {
            list.add(0, currentUser);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            window.setAttributes(attributes);
            window.setGravity(80);
            window.setSoftInputMode(32);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        RxBus.LIZJ().LIZ(new ReleaseSensitivePermissionEvent(ReleaseStatus.Start));
        setStyle(1, R.style.__res_0x7f120bb1);
        this.searchService = (ILiveSearchService) ServiceManager.getService(ILiveSearchService.class);
        this.mCd = new CompositeDisposable();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        int i = this.mType;
        if (i != 900 && i != 901) {
            if (Intrinsics.areEqual(new SSettingKey<Boolean>() { // from class: X.0Oo7
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue(), Boolean.FALSE) || this.mType != 999) {
                RxBus.LIZJ().LIZ(new ReleaseSensitivePermissionEvent(ReleaseStatus.End));
            }
        }
    }

    private final void hideFragment(FragmentTransaction fragmentTransaction, Fragment fragment) {
        if (fragment != null) {
            fragmentTransaction.hide(fragment);
        }
    }

    private final void showOrReplaceFragment(Fragment fragment, String str) {
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.fade_in, R.anim.fade_out);
        if (Intrinsics.areEqual(str, "list_fragment")) {
            hideFragment(fragmentTransactionBeginTransaction, this.searchUserFragment);
        } else if (Intrinsics.areEqual(str, "search_fragment")) {
            hideFragment(fragmentTransactionBeginTransaction, this.chooseLimitUserFragment);
        }
        if (fragment.isAdded()) {
            fragmentTransactionBeginTransaction.show(fragment);
        } else {
            fragmentTransactionBeginTransaction.add(R.id.dil, fragment, str);
        }
        fragmentTransactionBeginTransaction.commit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Disposable disposableSubscribe;
        String strLJJIII;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View ivClose = getIvClose();
        if (ivClose != null) {
            ViewCompat.setAccessibilityDelegate(ivClose, new AccessibilityDelegateCompat() { // from class: X.05A9
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setContentDescription(C1621630sBy.LJJIII(R.string.__res_0x7f11b032));
                    info.setClassName(TextView.class.getName());
                }
            });
        }
        View ivClose2 = getIvClose();
        if (ivClose2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(ivClose2, new ACListenerS40S0100000_2(this, 236));
        }
        TextView rootTitle = getRootTitle();
        if (rootTitle != null) {
            int i = this.mType;
            if (i != 77) {
                if (i != 79) {
                    if (i != 127) {
                        if (i != 999) {
                            if (i != 900) {
                                if (i != 901) {
                                    strLJJIII = "";
                                } else {
                                    strLJJIII = "不给谁试看";
                                }
                            } else {
                                strLJJIII = "部分可试看";
                            }
                        } else {
                            strLJJIII = "豁免名单";
                        }
                    } else {
                        strLJJIII = "试播可见范围";
                    }
                } else {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b05a);
                }
            } else {
                strLJJIII = "部分可见";
            }
            rootTitle.setText(strLJJIII);
        }
        initSearchHeadView();
        initFragment();
        StartLiveVisibilityContext startLiveVisibilityContext = this.visibilityContext;
        if (startLiveVisibilityContext != null) {
            Disposable disposableSubscribe2 = startLiveVisibilityContext.nl1().onValueChanged().startWith((Observable<Set<C1441220nUz>>) startLiveVisibilityContext.nl1().getValue()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 222), 125));
            if (disposableSubscribe2 != null) {
                RxUtilKt.LIZIZ(disposableSubscribe2, this.mCd);
            }
            int i2 = this.mType;
            if (i2 != 77) {
                if (i2 != 79) {
                    if (i2 != 127) {
                        if (i2 != 999) {
                            if (i2 != 900) {
                                if (i2 == 901) {
                                    RxUtilKt.LIZIZ(startLiveVisibilityContext.ll1().onValueChanged().startWith((Observable<List<User>>) startLiveVisibilityContext.ll1().getValue()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS906S0100000_22(startLiveVisibilityContext, 62), 125)), this.mCd);
                                }
                            } else {
                                RxUtilKt.LIZIZ(startLiveVisibilityContext.kl1().onValueChanged().startWith((Observable<List<User>>) startLiveVisibilityContext.kl1().getValue()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS906S0100000_22(startLiveVisibilityContext, 61), 125)), this.mCd);
                            }
                        } else {
                            RxUtilKt.LIZIZ(startLiveVisibilityContext.ol1().onValueChanged().startWith((Observable<List<User>>) startLiveVisibilityContext.ol1().getValue()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS906S0100000_22(startLiveVisibilityContext, 63), 125)), this.mCd);
                        }
                    } else {
                        RxUtilKt.LIZIZ(startLiveVisibilityContext.vl1().onValueChanged().startWith((Observable<List<User>>) startLiveVisibilityContext.vl1().getValue()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS906S0100000_22(startLiveVisibilityContext, 60), 125)), this.mCd);
                    }
                } else {
                    RxUtilKt.LIZIZ(startLiveVisibilityContext.tl1().onValueChanged().startWith((Observable<List<User>>) startLiveVisibilityContext.tl1().getValue()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS906S0100000_22(startLiveVisibilityContext, 59), 125)), this.mCd);
                }
            } else {
                RxUtilKt.LIZIZ(startLiveVisibilityContext.rl1().onValueChanged().startWith((Observable<List<User>>) startLiveVisibilityContext.rl1().getValue()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS906S0100000_22(startLiveVisibilityContext, 57), 125)), this.mCd);
                if (C635680Opn.LIZ().booleanValue() && (disposableSubscribe = startLiveVisibilityContext.ql1().onValueChanged().startWith((Observable<AbstractC1443570nYm<List<LiveGroupData>>>) C1579790r6U.LIZ(startLiveVisibilityContext.ql1().getValue())).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS906S0100000_22(startLiveVisibilityContext, 58), 125))) != null) {
                    RxUtilKt.LIZIZ(disposableSubscribe, this.mCd);
                }
            }
            RxUtilKt.LIZIZ(startLiveVisibilityContext.pl1().onEvent().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 223), 125)), this.mCd);
            RxUtilKt.LIZIZ(((InterfaceC1616790s4A) startLiveVisibilityContext.f5635O.LIZ(startLiveVisibilityContext, StartLiveVisibilityContext.T[20])).onEvent().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 220), 125)), this.mCd);
            Disposable disposableSubscribe3 = startLiveVisibilityContext.ml1().onEvent().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 221), 125));
            if (disposableSubscribe3 != null) {
                RxUtilKt.LIZIZ(disposableSubscribe3, this.mCd);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3e3a, viewGroup, false);
        this.mRootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
