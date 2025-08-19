package com.bytedance.android.live.search.impl.search;

import X.C04YA;
import X.C1441140nUr;
import X.C183P;
import X.C945830aby;
import X.C945850ac0;
import X.C945860ac1;
import X.InterfaceC1162204Zt;
import X.InterfaceC1441180nUv;
import X.InterfaceC1441250nV2;
import X.InterfaceC1485280oe3;
import X.InterfaceC945840abz;
import Y.AConsumerS109S0100000_22;
import Y.ASListenerS7S0200000_22;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.search.impl.search.LiveSearchUserFragment;
import com.bytedance.android.live.search.impl.search.adapter.LiveSearchUserAdapter;
import com.bytedance.android.live.search.impl.search.adapter.LiveSearchUserViewHolder;
import com.bytedance.android.live.search.impl.search.viewmodel.LiveSearchUserViewModel;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.bytedance.android.livesdk.viewmodel.ListViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveSearchUserFragment extends C04YA implements InterfaceC1441180nUv {
    public static final /* synthetic */ int A = 0;
    public final String c;
    public final CompositeDisposable d;
    public boolean e;
    public final List<User> f;
    public final List<String> g;
    public final List<User> h;
    public final List<User> j;
    public LiveSearchUserViewModel k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public RecyclerView f6179m;
    public DouyinLoadingLayout n;
    public View o;
    public ImageView p;
    public TextView q;
    public TextView r;
    public LiveSearchUserAdapter s;

    /* renamed from: t, reason: collision with root package name */
    public C945830aby f6180t;
    public boolean u;
    public boolean v;
    public final Map<String, InterfaceC945840abz> w;
    public final String x;
    public final C945850ac0 y;
    public final C945860ac1 z;

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/search/impl/search/LiveSearchUserFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveSearchUserFragment";
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ALogger.w(this.c, "start onDestroy");
        ((LinkedHashMap) this.w).clear();
        this.d.dispose();
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0ac0] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0ac1] */
    public LiveSearchUserFragment() {
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUser currentUser;
        String idString;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveSearchUserFragment[");
        sb.append(hashCode());
        sb.append(']');
        this.c = StringBuilderCache.release(sb);
        this.d = new CompositeDisposable();
        this.e = true;
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.j = new ArrayList();
        this.f6180t = new C945830aby(0);
        this.u = true;
        this.w = new LinkedHashMap();
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        this.x = (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUser = interfaceC1485280oe3User.getCurrentUser()) == null || (idString = currentUser.getIdString()) == null) ? "0" : idString;
        this.y = new InterfaceC1441250nV2<User>() { // from class: X.0ac0
            @Override // X.InterfaceC1441250nV2
            public final void onLoading() {
                LiveSearchUserFragment liveSearchUserFragment = this.LIZ;
                View view = liveSearchUserFragment.o;
                if (view != null) {
                    UtilityKotlinExtentionsKt.LJIJJ(view);
                }
                DouyinLoadingLayout douyinLoadingLayout = liveSearchUserFragment.n;
                if (douyinLoadingLayout != null) {
                    UtilityKotlinExtentionsKt.LJIL(douyinLoadingLayout);
                    douyinLoadingLayout.LIZIZ();
                }
            }

            @Override // X.InterfaceC1441250nV2
            public final void onError(Throwable th) {
                String value;
                InterfaceC1162204Zt<String> interfaceC1162204ZtHl1;
                String str = this.LIZ.c;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("refreshListener erroe,keyword:");
                LiveSearchUserViewModel liveSearchUserViewModel = this.LIZ.k;
                if (liveSearchUserViewModel != null && (interfaceC1162204ZtHl1 = liveSearchUserViewModel.hl1()) != null) {
                    value = interfaceC1162204ZtHl1.getValue();
                } else {
                    value = null;
                }
                sb2.append(value);
                sb2.append(",e:");
                sb2.append(th);
                ALogger.e(str, StringBuilderCache.release(sb2));
                LiveSearchUserFragment liveSearchUserFragment = this.LIZ;
                DouyinLoadingLayout douyinLoadingLayout = liveSearchUserFragment.n;
                if (douyinLoadingLayout != null) {
                    douyinLoadingLayout.LIZJ();
                }
                DouyinLoadingLayout douyinLoadingLayout2 = liveSearchUserFragment.n;
                if (douyinLoadingLayout2 != null) {
                    UtilityKotlinExtentionsKt.LJIJJ(douyinLoadingLayout2);
                }
                ImageView imageView = liveSearchUserFragment.p;
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.__res_0x7f08631e);
                }
                View view = liveSearchUserFragment.o;
                if (view != null) {
                    UtilityKotlinExtentionsKt.LJIL(view);
                }
                TextView textView = liveSearchUserFragment.q;
                if (textView != null) {
                    textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11aeb0));
                }
                TextView textView2 = liveSearchUserFragment.r;
                if (textView2 != null) {
                    textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11aeb1));
                }
            }

            @Override // X.InterfaceC1441250nV2
            public final void LIZ(List<User> list, boolean z) {
                String value;
                InterfaceC1162204Zt<String> interfaceC1162204ZtHl1;
                LiveSearchUserFragment liveSearchUserFragment = this.LIZ;
                DouyinLoadingLayout douyinLoadingLayout = liveSearchUserFragment.n;
                if (douyinLoadingLayout != null) {
                    douyinLoadingLayout.LIZJ();
                }
                DouyinLoadingLayout douyinLoadingLayout2 = liveSearchUserFragment.n;
                if (douyinLoadingLayout2 != null) {
                    UtilityKotlinExtentionsKt.LJIJJ(douyinLoadingLayout2);
                }
                View view = liveSearchUserFragment.o;
                if (view != null) {
                    UtilityKotlinExtentionsKt.LJIJJ(view);
                }
                if (list != null) {
                    LiveSearchUserFragment liveSearchUserFragment2 = this.LIZ;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        User user = (User) obj;
                        if (liveSearchUserFragment2.v || !Intrinsics.areEqual(user.getIdString(), liveSearchUserFragment2.x)) {
                            arrayList.add(obj);
                        }
                    }
                    List<User> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                    if (mutableList != null) {
                        LiveSearchUserFragment liveSearchUserFragment3 = this.LIZ;
                        LiveSearchUserAdapter liveSearchUserAdapter = liveSearchUserFragment3.s;
                        if (liveSearchUserAdapter != null) {
                            liveSearchUserAdapter.a = mutableList;
                            liveSearchUserAdapter.notifyDataSetChanged();
                        }
                        liveSearchUserFragment3.u = z;
                        String str = liveSearchUserFragment3.c;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("refreshListener set user list to data size:");
                        sb2.append(mutableList.size());
                        sb2.append(",hasMore = ");
                        sb2.append(z);
                        sb2.append(",keyword:");
                        LiveSearchUserViewModel liveSearchUserViewModel = liveSearchUserFragment3.k;
                        if (liveSearchUserViewModel != null && (interfaceC1162204ZtHl1 = liveSearchUserViewModel.hl1()) != null) {
                            value = interfaceC1162204ZtHl1.getValue();
                        } else {
                            value = null;
                        }
                        sb2.append(value);
                        ALogger.d(str, StringBuilderCache.release(sb2));
                        if (mutableList.isEmpty()) {
                            DouyinLoadingLayout douyinLoadingLayout3 = liveSearchUserFragment3.n;
                            if (douyinLoadingLayout3 != null) {
                                douyinLoadingLayout3.LIZJ();
                            }
                            DouyinLoadingLayout douyinLoadingLayout4 = liveSearchUserFragment3.n;
                            if (douyinLoadingLayout4 != null) {
                                UtilityKotlinExtentionsKt.LJIJJ(douyinLoadingLayout4);
                            }
                            View view2 = liveSearchUserFragment3.o;
                            if (view2 != null) {
                                UtilityKotlinExtentionsKt.LJIL(view2);
                            }
                            ImageView imageView = liveSearchUserFragment3.p;
                            if (imageView != null) {
                                imageView.setImageResource(R.drawable.__res_0x7f086780);
                            }
                            TextView textView = liveSearchUserFragment3.q;
                            if (textView != null) {
                                textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11aead));
                            }
                            TextView textView2 = liveSearchUserFragment3.r;
                            if (textView2 != null) {
                                textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11aeae));
                            }
                        }
                    }
                }
            }
        };
        this.z = new InterfaceC1441250nV2<User>() { // from class: X.0ac1
            @Override // X.InterfaceC1441250nV2
            public final void onError(Throwable th) {
            }

            @Override // X.InterfaceC1441250nV2
            public final void onLoading() {
            }

            @Override // X.InterfaceC1441250nV2
            public final void LIZ(List<User> list, boolean z) {
                if (list != null) {
                    LiveSearchUserFragment liveSearchUserFragment = this.LIZ;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        User user = (User) obj;
                        if (liveSearchUserFragment.v || !Intrinsics.areEqual(user.getIdString(), liveSearchUserFragment.x)) {
                            arrayList.add(obj);
                        }
                    }
                    List<User> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                    if (mutableList != null) {
                        LiveSearchUserFragment liveSearchUserFragment2 = this.LIZ;
                        LiveSearchUserAdapter liveSearchUserAdapter = liveSearchUserFragment2.s;
                        if (liveSearchUserAdapter != null) {
                            int size = liveSearchUserAdapter.a.size();
                            liveSearchUserAdapter.a = mutableList;
                            liveSearchUserAdapter.notifyItemRangeInserted(size - 1, liveSearchUserAdapter.getItemCount() - size);
                            liveSearchUserAdapter.notifyItemChanged(liveSearchUserAdapter.getItemCount() - 1);
                        }
                        liveSearchUserFragment2.u = z;
                        String str = liveSearchUserFragment2.c;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("refreshListener set user list to data size:");
                        sb2.append(mutableList.size());
                        ALogger.d(str, StringBuilderCache.release(sb2));
                    }
                }
            }
        };
    }

    @Override // X.InterfaceC1441180nUv
    public final void gj(boolean z) {
        this.e = z;
        LiveSearchUserAdapter liveSearchUserAdapter = this.s;
        if (liveSearchUserAdapter != null) {
            liveSearchUserAdapter.d = z;
            liveSearchUserAdapter.notifyDataSetChanged();
        }
    }

    @Override // X.InterfaceC1441180nUv
    public final void hq(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.w.remove(tag);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        InterfaceC1162204Zt<String> interfaceC1162204ZtHl1;
        super.onCreate(bundle);
        this.k = (LiveSearchUserViewModel) C183P.LIZIZ(this, null).LIZ(LiveSearchUserViewModel.class);
        String str = this.l;
        if (str != null) {
            String str2 = this.c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start add initCacheKeyWord:");
            sb.append(str);
            sb.append(" to viewModel");
            ALogger.d(str2, StringBuilderCache.release(sb));
            LiveSearchUserViewModel liveSearchUserViewModel = this.k;
            if (liveSearchUserViewModel != null && (interfaceC1162204ZtHl1 = liveSearchUserViewModel.hl1()) != null) {
                interfaceC1162204ZtHl1.setValue(str);
            }
            this.l = null;
        }
    }

    @Override // X.InterfaceC1441180nUv
    public final void p8(List<? extends User> userList) {
        Intrinsics.checkNotNullParameter(userList, "userList");
        ((ArrayList) this.f).clear();
        ((ArrayList) this.g).clear();
        ((ArrayList) this.f).addAll(userList);
        ((ArrayList) this.h).clear();
        ((ArrayList) this.j).clear();
    }

    @Override // X.InterfaceC1441180nUv
    public final void search(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        LiveSearchUserViewModel liveSearchUserViewModel = this.k;
        if (liveSearchUserViewModel != null) {
            liveSearchUserViewModel.hl1().setValue(keyword);
            return;
        }
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("liveSearchUserViewModel null, start to cache key word:");
        sb.append(keyword);
        ALogger.d(str, StringBuilderCache.release(sb));
        this.l = keyword;
    }

    @Override // X.InterfaceC1441180nUv
    public final void N9(String tag, C1441140nUr iStateChangeListener) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(iStateChangeListener, "iStateChangeListener");
        this.w.put(tag, iStateChangeListener);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4145, viewGroup, false);
        this.f6179m = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wp6);
        this.n = (DouyinLoadingLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xhx);
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xhw);
        this.p = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mpc);
        this.q = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._28__res_0x7f0abd9a);
        this.r = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._28__res_0x7f0abd9b);
        LiveSearchUserAdapter liveSearchUserAdapter = new LiveSearchUserAdapter();
        liveSearchUserAdapter.c = this.v;
        liveSearchUserAdapter.d = this.e;
        this.s = liveSearchUserAdapter;
        ((ArrayList) this.h).clear();
        ((ArrayList) this.j).clear();
        RecyclerView recyclerView = this.f6179m;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
            recyclerView.setAdapter(this.s);
            recyclerView.addOnScrollListener(new ASListenerS7S0200000_22(this, recyclerView, 0));
        }
        LiveSearchUserAdapter liveSearchUserAdapter2 = this.s;
        if (liveSearchUserAdapter2 != null) {
            liveSearchUserAdapter2.b = new Function3<User, LiveSearchUserViewHolder, Boolean, Unit>() { // from class: com.bytedance.android.live.search.impl.search.LiveSearchUserFragment$onCreateView$3$1
                {
                    super(3);
                }

                /* JADX WARN: Removed duplicated region for block: B:30:0x0094  */
                /* JADX WARN: Removed duplicated region for block: B:39:0x00eb  */
                @Override // kotlin.jvm.functions.Function3
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.bytedance.android.live.base.model.user.User r7, com.bytedance.android.live.search.impl.search.adapter.LiveSearchUserViewHolder r8, java.lang.Boolean r9) {
                    /*
                        r6 = this;
                        com.bytedance.android.live.base.model.user.User r7 = (com.bytedance.android.live.base.model.user.User) r7
                        com.bytedance.android.live.search.impl.search.adapter.LiveSearchUserViewHolder r8 = (com.bytedance.android.live.search.impl.search.adapter.LiveSearchUserViewHolder) r8
                        java.lang.Boolean r9 = (java.lang.Boolean) r9
                        boolean r1 = r9.booleanValue()
                        java.lang.String r0 = "user"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                        java.lang.String r0 = "liveSearchUserViewHolder"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                        java.lang.Boolean r0 = X.C635680Opn.LIZ()
                        boolean r0 = r0.booleanValue()
                        if (r0 == 0) goto L27
                        com.bytedance.android.live.search.impl.search.LiveSearchUserFragment r0 = r6.this$0
                        boolean r0 = r0.e
                        if (r0 != 0) goto L27
                    L24:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L27:
                        com.bytedance.android.live.search.impl.search.LiveSearchUserFragment r0 = r6.this$0
                        X.0aby r0 = r0.f6180t
                        boolean r0 = r0.LIZIZ
                        if (r0 == 0) goto L86
                        if (r1 == 0) goto Ldf
                        java.lang.Class<com.bytedance.android.live.user.IUserService> r0 = com.bytedance.android.live.user.IUserService.class
                        com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
                        com.bytedance.android.live.user.IUserService r0 = (com.bytedance.android.live.user.IUserService) r0
                        r2 = 0
                        if (r0 == 0) goto L88
                        X.0oe3 r0 = r0.user()
                        if (r0 == 0) goto L88
                        com.bytedance.android.live.base.model.user.IUser r0 = r0.getCurrentUser()
                        if (r0 == 0) goto L88
                        int r1 = r0.getSecret()
                        r0 = 1
                        if (r1 != r0) goto L88
                        boolean r0 = X.C945820abx.LIZ(r7)
                        if (r0 != 0) goto L88
                        boolean r0 = X.C945820abx.LIZIZ(r7)
                        if (r0 != 0) goto L88
                        android.widget.ImageView r0 = r8.h2()
                        r0.setSelected(r2)
                        com.bytedance.android.live.search.impl.search.LiveSearchUserFragment r0 = r6.this$0
                        java.util.Map<java.lang.String, X.0abz> r0 = r0.w
                        java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
                        java.util.Set r0 = r0.entrySet()
                        java.util.Iterator r1 = r0.iterator()
                    L70:
                        boolean r0 = r1.hasNext()
                        if (r0 == 0) goto L24
                        java.lang.Object r0 = r1.next()
                        java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                        java.lang.Object r0 = r0.getValue()
                        X.0abz r0 = (X.InterfaceC945840abz) r0
                        r0.LIZIZ(r7)
                        goto L70
                    L86:
                        if (r1 == 0) goto Ldf
                    L88:
                        com.bytedance.android.live.search.impl.search.LiveSearchUserFragment r0 = r6.this$0
                        java.util.List<com.bytedance.android.live.base.model.user.User> r0 = r0.j
                        java.util.ArrayList r0 = (java.util.ArrayList) r0
                        boolean r0 = r0.remove(r7)
                        if (r0 != 0) goto L9d
                        com.bytedance.android.live.search.impl.search.LiveSearchUserFragment r0 = r6.this$0
                        java.util.List<com.bytedance.android.live.base.model.user.User> r0 = r0.h
                        java.util.ArrayList r0 = (java.util.ArrayList) r0
                        r0.add(r7)
                    L9d:
                        com.bytedance.android.live.search.impl.search.LiveSearchUserFragment r5 = r6.this$0
                        X.0aby r0 = r5.f6180t
                        boolean r0 = r0.LIZ
                        if (r0 != 0) goto L24
                        java.util.ArrayList r4 = new java.util.ArrayList
                        r4.<init>()
                        java.util.List<com.bytedance.android.live.base.model.user.User> r0 = r5.f
                        r4.addAll(r0)
                        java.util.List<com.bytedance.android.live.base.model.user.User> r0 = r5.h
                        r4.addAll(r0)
                        java.util.List<com.bytedance.android.live.base.model.user.User> r0 = r5.j
                        r4.removeAll(r0)
                        java.util.Map<java.lang.String, X.0abz> r0 = r5.w
                        java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
                        java.util.Set r0 = r0.entrySet()
                        java.util.Iterator r3 = r0.iterator()
                    Lc5:
                        boolean r0 = r3.hasNext()
                        if (r0 == 0) goto L24
                        java.lang.Object r0 = r3.next()
                        java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                        java.lang.Object r2 = r0.getValue()
                        X.0abz r2 = (X.InterfaceC945840abz) r2
                        java.util.List<com.bytedance.android.live.base.model.user.User> r1 = r5.h
                        java.util.List<com.bytedance.android.live.base.model.user.User> r0 = r5.j
                        r2.LIZ(r4, r1, r0)
                        goto Lc5
                    Ldf:
                        com.bytedance.android.live.search.impl.search.LiveSearchUserFragment r0 = r6.this$0
                        java.util.List<com.bytedance.android.live.base.model.user.User> r0 = r0.h
                        java.util.ArrayList r0 = (java.util.ArrayList) r0
                        boolean r0 = r0.remove(r7)
                        if (r0 != 0) goto L9d
                        com.bytedance.android.live.search.impl.search.LiveSearchUserFragment r0 = r6.this$0
                        java.util.List<com.bytedance.android.live.base.model.user.User> r0 = r0.j
                        java.util.ArrayList r0 = (java.util.ArrayList) r0
                        r0.add(r7)
                        goto L9d
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.search.impl.search.LiveSearchUserFragment$onCreateView$3$1.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
                }
            };
            liveSearchUserAdapter2.f = new ALambdaS906S0100000_22(this, 129);
        }
        LiveSearchUserViewModel liveSearchUserViewModel = this.k;
        if (liveSearchUserViewModel != null) {
            ListViewModel.dl1(liveSearchUserViewModel, this, this.y, this.z);
        }
        LiveSearchUserViewModel liveSearchUserViewModel2 = this.k;
        if (liveSearchUserViewModel2 != null) {
            liveSearchUserViewModel2.hl1().onValueChanged().startWith((Observable<String>) liveSearchUserViewModel2.hl1().getValue()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(liveSearchUserViewModel2, 130), 42));
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
